# Backup, restore and disaster recovery

The engines keep all their state in your PostgreSQL database and nowhere else: no files, no queue, no cache that matters. A backup of the database is a backup of the engines. They have no recovery point or recovery time of their own; they inherit those of your database, and after a restore they need no engine-specific step.

| You own | The engines do |
|---|---|
| Backups, point-in-time recovery, replication, retention | Start against a restored database with no extra step and add at most a few seconds to start-up |
| Reconciling side effects after a restore | Reclaim jobs and leases left from before the restore by themselves |
| Idempotent adapters (keyed by `attemptId`) and event consumers that tolerate events for state the restore removed | Re-run a step whose result was lost, with the same `attemptId` |

## Run the drill

The drill proves the claim above on the compose stack, with the `rule-and-process` example host.

```bash
deploy/dr/drill.sh
```

It needs Docker Compose, Python 3 and OpenSSL, and takes about 6 minutes the first time (the image build) and about 2 minutes after. It uses its own compose project, `horus-dr`, on port 18080, so it does not touch a stack you run for yourself, and it removes what it created. `DR_NO_BUILD=1` reuses an existing image.

```mermaid
sequenceDiagram
    participant D as drill.sh
    participant H as Host
    participant P as PostgreSQL
    D->>H: seed decisions, applications, a payment review waiting at a timer
    D->>P: fingerprint seals and audit trail
    D->>P: pg_dump -Fc
    D->>H: more decisions after the backup
    D->>H: failure: remove host and database volume
    D->>P: new PostgreSQL, pg_restore
    D->>H: start host
    D->>P: fingerprints equal the ones before the backup
    D->>H: serve a decision, resume the work, wait for the timer
    D-->>D: RPO, RTO, dr-report.json
```

What it checks after the restore, each of which fails the drill:

| Check | How |
|---|---|
| Seals verify | The five approval seals read from `rle_version` are byte for byte those from before the backup, and the restored host serves `card-fee` from a cold cache, which verifies the seal on load |
| Audit trail intact | The count and a digest of every row of `rle_version_history` and `pre_history` equal the values before the backup |
| In-flight instances resume | The 5 running instances are there; one waiting at a user task is completed and moves on |
| Timers fire | A payment review that waited at its timer when the backup was taken completes after the restore (the dev profile sets that timer to one minute) |
| Decisions are served | `card-fee` evaluates over HTTP |

The result is written to `dr-report.json` (`DR_REPORT` sets the path). The `DR drill` workflow runs it every night and on demand and attaches the report; `.github/workflows/dr-drill.yml`.

## What was measured

**Latest drill: RPO 11.3 s, RTO 14.9 s** (28 November 2026, `deploy/dr/drill.sh`, restore as the owner role, host as the application role). The drill writes both figures to `dr-report.json`, and `tools/readiness-check.sh` reads them from this line.

Three drills on a laptop (Docker Desktop, PostgreSQL 16, a database of about 230 KB dumped), all on 28 November 2026, backup with `pg_dump -Fc` taken 10 seconds before the failure. Drill 3 is the re-run after the restore moved to the owner role (#704); the command is the same, `deploy/dr/drill.sh`.

| | Drill 1 | Drill 2 | Drill 3 (#704) |
|---|---|---|---|
| Recovery point (failure minus the last decision that survived) | not recorded (the report step had a bug, fixed before drill 2) | 11.6 s; 5 decisions written after the backup were lost, as designed | 11.3 s; the same 5 decisions lost |
| Fresh PostgreSQL up | 5.8 s | 5.7 s | 5.8 s |
| `pg_restore` | 0.3 s | 0.3 s | 0.4 s |
| Host start until healthy | 6.2 s | 6.2 s | 6.3 s |
| First decision served after the failure (recovery time) | not recorded | 14.6 s | 14.9 s |
| Timer fired after the first decision | 34.0 s | 33.8 s | 36.2 s |
| Seals, audit trail, in-flight instances | all match | all match | all match |

Read these numbers as follows.

- **RPO** is the time since the last backup that survived, not a property of the engines. With a nightly `pg_dump` it is up to 24 hours. The drill shows the loss is exactly the work after the backup and nothing else.
- **RTO** is dominated by how long your database takes to restore. The drill database is tiny, so restore is 0.4 s; the engines' own part (host start) is 6.3 s. The figure for your data is not the drill's: size it as below.
- The timer fires about 34 s after the first decision because it was due a minute after it was set, and the restore was quick. A timer that came due while the database was down fires on the first scan after the restore.

## Roll back a bad release

The migrations only go forward: there is no down script, and a release that has run its migrations cannot be undone by starting the earlier images. The supported way back is the one above: take a backup before every upgrade and, if the release is bad, restore it and start the previous release's images on the restored database. Work written after the backup is lost, so the recovery point of a rollback is the time of that backup.

`tools/upgrade-test/run.sh --rollback` drills it (about nine minutes, nightly in `upgrade-test.yml`; it needs Docker, Maven, Java 21 and Python 3). It seeds the previous release (v1.0.0), takes a `pg_dump -Fc`, upgrades to the build under test and writes new work, tries the naive rollback, then restores the backup and starts the previous release on it. Result on 29 November 2026, v1.0.0 and the build at `a8bd9a817`, 32 of 32 checks:

| Id | What is checked | Result |
|---|---|---|
| RB-01 | The previous release started on the upgraded database changes no row and reads the old and the new data | It starts and reads. A decision evaluates. Approving a rule set version fails with `500`: the database refuses the write (`rle_version_approval_seal_check`), so nothing is corrupted, but the release cannot work normally. Do not run the old images on an upgraded database |
| RB-02 | After the restore, every audit and decision row, the instances, the tasks and the migration history equal those of the backup | Equal; the new migration versions are gone; the work done after the backup is gone |
| RB-03 | The restored data is readable through the API | 14 logged decisions read back with the outputs they had; the version in force serves |
| RB-04 | An approval pending at the backup completes | It does, with the previous release's rules |
| RB-05 | Tasks waiting at the backup complete (one was claimed) | They do, and the host's records follow |
| RB-06 | Orders waiting for a message at the backup receive it | They do and complete |
| RB-07 | Timers pending at the backup fire | They do |
| RB-08 | The audit trail of the backup is unchanged and only grew; every seeded instance ends `COMPLETED` | Yes |

Rollback by restore runs in the order: stop the new release, restore the backup into an empty database (`pg_restore --no-owner`), start the previous images, run the checks in [After a restore](#after-a-restore). Keep the failed release's database until the cause is known; its rows are the only record of what the bad release did.

### Size RTO for a larger database

RTO is five steps added up: detect and decide, start a database server, restore the data, start one host, serve the first decision. Only the restore depends on your data. In the drill the other steps (server 5.8 s, host 6.3 s, first decision 0.6 s) add up to about 13 s.

1. Read the size to restore: `SELECT pg_size_pretty(pg_database_size(current_database()));`
2. Restore your latest real backup into a scratch server of production size and time it: `time pg_restore -d horus_scratch -j 4 --no-owner latest.dump`. For a base backup, time the unpacking and add the WAL replay.
3. Divide the size by the seconds to get throughput in GB per minute. Divide any target size by it, and add 20% for growth.
4. RTO is that restore time plus about 13 s plus your detection delay. If it is above the target, move to base backup with WAL archiving and replicas, or shorten what must be restored with [retention](AUDIT-AND-RETENTION.md).

The worked method, with an illustration, is in the [operations runbook](../wiki/Operations-Runbook.md#size-your-recovery-time). Record your own date and result in its rehearsal log.

## Choose a backup method

| Method | Recovery point | Use when |
|---|---|---|
| `pg_dump -Fc` (the drill) | Time since the last dump | Evaluation, small databases, a nightly safety net, moving data between environments |
| Base backup plus WAL archiving (`pg_basebackup`, `archive_command`) | Seconds, and any point in time with `recovery_target_time` | Production. The right choice when losing a minute of decisions or process steps is not acceptable |
| A managed database's own snapshots and point-in-time restore | As the provider states | Production on a managed service |

For WAL archiving, set `wal_level = replica`, `archive_mode = on` and an `archive_command` that copies each segment to storage outside the database host. Take a base backup with `pg_basebackup -D <dir> -Ft -z -X none` on a schedule. To recover, unpack the base backup into an empty data directory, set `restore_command` and `recovery_target_time` in `postgresql.conf`, create `recovery.signal` and start PostgreSQL. Then run the checks below. Repeat the drill with this method on your own infrastructure before go-live: the scripted drill uses `pg_dump` because it needs no infrastructure beyond the compose stack.

## After a restore

1. Start one host and wait for `/actuator/health` to report `UP`. The engines run their schema check; no migration is needed when the restored schema matches the image.
2. Evaluate one decision per rule set you use. A refusal that names an integrity check means a seal does not match: stop and restore from an earlier backup.
3. Compare the open instances and incidents in the cockpit with what you expect from the time of the restore.
4. Reconcile side effects. Calls your adapters made after the restore point left no trace in the database: an adapter that is idempotent by `attemptId` is safe to re-run. Consumers of the events the engines published must tolerate an event for state the restore removed.
5. Start the other replicas.

The meters and alerts of the observability pack show jobs left over from before the restore as an old `horus.pre.jobs.due.oldest.age` that falls back to 0 within a minute.
