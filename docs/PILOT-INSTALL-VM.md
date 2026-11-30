# Pilot install on a VM with Docker Compose

How to install the engines for the pilot on a virtual machine with Docker Compose, and how to run, back up, restore and upgrade them there. Decided on 2026-11-30: the pilot runs on Docker Compose on VMs; Helm charts come later.

This page is for the person who installs and runs the pilot at the bank. It assumes you can use `ssh`, `docker`, `psql` and a reverse proxy. It links to the existing guides for detail instead of repeating them.

Read [DEPLOYING.md](DEPLOYING.md) first if you have not run the stack before: it explains each service on your own machine. This page covers what changes on a shared VM.

## What the pilot runs

One VM runs the compose file in the repository root, `docker-compose.yml`, with a small override file. A reverse proxy on the same VM terminates TLS. Nothing else is published.

```mermaid
flowchart LR
    user["Bank users and callers"] -- "HTTPS 443" --> proxy["Reverse proxy<br/>on the VM, TLS ends here"]
    idp["Bank identity provider"] -. "token issuer, keys" .-> host
    subgraph vm["Pilot VM, docker compose project horus-bpm"]
        proxy -- "HTTP 127.0.0.1:8080" --> host["host<br/>example host image<br/>both engines and cockpit"]
        migrate["migrate<br/>runs as horus_owner,<br/>ends when done"] --> pg
        host -- "as horus, compose network only" --> pg[("postgres 16<br/>volume pgdata")]
        pg -- "WAL segments" --> wal["/srv/horus/wal<br/>on the VM"]
    end
    wal -- "copied every minute" --> offsite["Storage outside the VM"]
    base["Nightly base backup"] --> offsite
```

| Part | Pilot choice | Why |
|---|---|---|
| Orchestration | Docker Compose on one VM (decision D1) | Fewest moving parts for a pilot. Helm comes after the pilot |
| Example host | `rule-and-process`: both engines and the cockpit | The pilot uses rules and processes |
| Database | The `postgres` service of the compose file, PostgreSQL 16 | Same image the project tests. A managed PostgreSQL 16 also works: see [Use your own PostgreSQL](#use-your-own-postgresql) |
| Authentication | Bearer tokens from the bank's identity provider, `dev` profile off | The demo users share one password and are for a laptop only |
| TLS | Reverse proxy on the VM | The host serves plain HTTP on 127.0.0.1 only |

## Pilot service levels

Decided on 2026-11-30 (D2).

| Measure | Target |
|---|---|
| Rule evaluation | 2,000 a second at p95 under 20 ms |
| Process start | 100 a second at p95 under 250 ms |
| Recovery point (RPO) | 1 minute |
| Recovery time (RTO) | 5 minutes |
| History | The pilot keeps all history. Retention settings come in 1.2 |

### What the figures are measured on

- The load harness [`perf/LoadHarness.java`](../perf/README.md), closed loop, 16 client threads, warm-up discarded, latency measured at the client in milliseconds.
- Rule evaluation is the `rule.evaluate` scenario: `POST /decisions/card-fee:evaluate`, and every call writes its decision log row, so the time includes the write.
- Process start is the `process.start` scenario: one call stores the application, starts the process, evaluates a rule set and runs it to its end in one transaction.
- The reference run on a laptop with the compose limits (host 2 CPUs and 1 GiB, PostgreSQL 1 CPU and 512 MiB) gave about 3,957 evaluations a second at p95 8.6 ms and 279 process starts a second at p95 113 ms ([perf/README.md](../perf/README.md), "Baseline"). Both clear the targets with room. A run on 28 November with the same limits and a different load mix gave 2,795 evaluations at p95 18.0 ms and 140 starts at p95 294.6 ms, which misses the process start target. The limits in the base compose file are therefore too small for the pilot: use the sizes below.
- The harness signs in with the demo users, so it cannot run against the pilot instance, which has them off. Run it against a staging copy of the same VM size with `SPRING_PROFILES_ACTIVE=dev`, before the pilot starts. The pilot instance is checked with the smoke test, not with load.

A figure is met when `python3 perf/check_regression.py` passes on your VM and the two scenarios above are inside the targets. Record the run in the [rehearsal log](../wiki/Operations-Runbook.md#rehearsal-log).

RPO and RTO are not properties of the engines: they inherit them from the database ([DISASTER-RECOVERY.md](DISASTER-RECOVERY.md)). This page sets up the database so that 1 minute and 5 minutes are reachable, and the restore rehearsal proves it.

## VM sizing

A starting point for the targets above, to be confirmed by the staging run.

| Resource | Size | Notes |
|---|---|---|
| VM | 8 vCPU, 16 GiB RAM | One VM for the host, the database and the reverse proxy |
| Host container | 4 CPUs, 4 GiB | Set in the override file below. The base file's 2 CPUs and 1 GiB are for evaluation |
| PostgreSQL container | 3 CPUs, 6 GiB | Writes dominate: each rule evaluation and process start commits rows. Add database CPU before adding hosts ([Load baselines](../wiki/Operations-Runbook.md#load-baselines)) |
| Data disk | SSD, 200 GiB to start, a separate mount for `/var/lib/docker` volumes | The pilot keeps all history, so size for growth. Check the sizes with the query in [Backups](#backups-and-point-in-time-recovery) every week |
| WAL disk | 50 GiB, a different device from the data disk | A full WAL disk stops the database |
| Operating system | A supported Linux with Docker Engine 27 or later and the Compose plugin v2.30 or later | |

If the staging run misses a target, raise database CPU first, then host CPU. Keep headroom: size so that the target load uses about half of the CPUs.

## Install

Run these steps as an administrator on the VM, in the order shown.

### 1. Get the code and the settings

```bash
git clone https://github.com/dhluong90/horus-Agentic-BPM.git
cd horus-Agentic-BPM
git checkout <release tag>
cp .env.example .env
```

Use a release tag, never a moving branch. In `.env` set:

```bash
HORUS_EXAMPLE=rule-and-process
SPRING_PROFILES_ACTIVE=
```

`SPRING_PROFILES_ACTIVE` stays empty: that keeps the demo users off.

### 2. Create the secrets

```bash
deploy/create-secrets.sh
```

It writes random values to `secrets/` and never prints them. See [Secrets and keyrings](#secrets-and-keyrings) for what each file is and where to keep the copies.

### 3. Write the override file

Create `docker-compose.override.yml` next to `docker-compose.yml`. Compose reads it on its own, and git ignores it. Replace the issuer and the audience with the bank's.

```yaml
services:
  postgres:
    command:
      - postgres
      - -c
      - wal_level=replica
      - -c
      - archive_mode=on
      - -c
      - archive_timeout=60
      - -c
      - archive_command=test ! -f /wal/%f && cp %p /wal/%f
      - -c
      - max_connections=200
      - -c
      - shared_buffers=2GB
    volumes:
      - /srv/horus/wal:/wal
    deploy:
      resources:
        limits:
          cpus: "3.0"
          memory: 6G
          pids: 256

  host:
    environment:
      SPRING_SECURITY_OAUTH2_RESOURCESERVER_JWT_ISSUER_URI: https://idp.bank.example/realms/bank
      SPRING_SECURITY_OAUTH2_RESOURCESERVER_JWT_AUDIENCES: horus-bpm
      SERVER_FORWARDHEADERSSTRATEGY: framework
      JAVA_TOOL_OPTIONS: -XX:MaxRAMPercentage=70
    deploy:
      resources:
        limits:
          cpus: "4.0"
          memory: 4G
          pids: 512
```

Create the WAL folder first, owned by the user the database runs as (uid 70 in the Alpine image):

```bash
sudo install -d -o 70 -g 70 -m 0700 /srv/horus/wal
```

`archive_timeout=60` makes PostgreSQL close a WAL segment at least every 60 seconds, which is what bounds the recovery point. See [Backups](#backups-and-point-in-time-recovery).

The host refuses to start with an issuer and no audience, and it refuses the `dev` profile with an issuer that is not on the machine ([DEPLOYING.md](DEPLOYING.md#run-without-demo-users)).

### 4. Check the configuration

```bash
docker compose config --quiet && echo OK
```

Expected: `OK`, and no message about a missing file. If compose names a missing secret file, run `deploy/create-secrets.sh` again.

### 5. Start

```bash
docker compose up --build --wait
```

The `postgres` service starts and creates the two roles on its first start. The `migrate` service then runs as the owner and ends, and the `host` starts after it. Expected: the command returns with `postgres` and `host` healthy and `migrate` exited with code 0.

```bash
docker compose ps -a
```

## PostgreSQL and its two roles

The compose file runs the production shape: two roles, neither a superuser (issue #704).

| Role | Does | Cannot |
|---|---|---|
| `horus_owner` | Owns the database and its tables. Runs the migrations of the host and both engines and the decision log partition step, in the `migrate` service, which ends when done | Serve a request |
| `horus` | The application role. Serves every request | Own a table, `ALTER`, `DROP` or `TRUNCATE` one, hold `TRIGGER`, or touch a trigger |
| `postgres` | The superuser. Used by the init script and, in this guide, by the backup commands | Never given to the host |

The split matters because a table owner can switch off the append-only audit triggers and the approval seal. The application role cannot. The full explanation is in [DEPLOYING.md](DEPLOYING.md#two-database-roles) and [Database roles](../wiki/Operations-Runbook.md#database-roles).

Confirm the split after the first start:

```bash
docker compose exec postgres psql -U horus_owner -d horus -Atc "SELECT tableowner, count(*) FROM pg_tables WHERE schemaname = 'public' GROUP BY 1"
docker compose exec postgres psql -U horus -d horus -c "ALTER TABLE pre_history DISABLE TRIGGER pre_history_no_change"
```

Expected: the first prints one line, `horus_owner|<number of tables>`. The second prints `ERROR:  must be owner of table pre_history`. If the second succeeds, stop: the host is running with a role that owns the tables, which the host refuses outside the `dev` profile (`HORUS-DB-ROLE-001`).

Rules for the pilot:

- The `host` service never gets the owner's password. Do not add it.
- Leave `HORUS_BPM_RULES_DATABASE_ROLE_CHECK` and `HORUS_BPM_PROCESSES_DATABASE_ROLE_CHECK` on `enforce`. Setting them to `warn` or `off` logs `HORUS-DB-ROLE-002` at ERROR on every start.
- PostgreSQL keeps the role passwords from its first start. To change one, `ALTER ROLE` in the database and replace the secret file, then restart what uses it.
- Run `docker compose run --rm migrate` at least every few months, so the decision log has partitions for the coming months. The serving host cannot create them. An upgrade runs it for you.

### Use your own PostgreSQL

If the bank provides PostgreSQL 16, create the two roles with [`deploy/postgres/initdb/10-application-role.sh`](../deploy/postgres/initdb/10-application-role.sh) (the command is in its header), drop the `postgres` service from the override with a profile, and point `HORUS_DB_URL` of `host` and `migrate` at it. Backups then belong to the bank's database team: the targets in [Pilot service levels](#pilot-service-levels) apply to their set-up, and the restore rehearsal still has to prove them.

## Secrets and keyrings

Nothing secret goes in git, in `.env`, in an image or in the override file. Passwords reach the containers as files under `/run/secrets`, so `docker inspect` and `/proc/<pid>/environ` show none. The full list is in [SECRETS-AND-KEY-ROTATION.md](SECRETS-AND-KEY-ROTATION.md).

| Secret | Where it lives | Notes |
|---|---|---|
| `secrets/db_admin_password`, `db_password`, `db_owner_password` | Files made by `deploy/create-secrets.sh`; directory `0700` | Copy them into the bank's vault when you create them. A lost password is reset with `ALTER ROLE` |
| `secrets/demo_password` | Same | Mounted but unused while the `dev` profile is off. Leave it |
| `secrets/grafana_admin_password` | Same | Read only by the optional observability profile |
| Token issuer and audience | `docker-compose.override.yml` | Not secret, but specific to the bank |
| Seal key (optional) | The bank's vault, injected as a secret file | At least 32 bytes. [Seal key custody](../wiki/Operations-Runbook.md#seal-key-custody) |
| Variable-encryption keyring (optional, see [the kickoff checklist](#variable-encryption-kickoff-checklist)) | The bank's vault, injected as secret files | [Variable encryption key custody](../wiki/Operations-Runbook.md#variable-encryption-key-custody) |
| List-cursor keys (`cursor.keys`) | The bank's vault | Without them the host logs a WARN and signs cursors with a key in its own database. Set them for the pilot |
| Masking key (`masking.hmac-key`) | The bank's vault | Needed when a rule input is masked |

Rules for keys:

1. Generate each key outside the host with `openssl rand -base64 32`. Give it an id.
2. Keep the live copy in the bank's vault and two sealed offline copies in two places.
3. Keep the keys under different owners from the database backup. One breach must not give both.
4. Back up a key when you create it, before anything is sealed or encrypted with it.
5. Test a key backup by starting a scratch host with it and serving one decision.

To pass a key as a file, add it to the override file and let Spring Boot read it from `/run/secrets` (the host already imports that folder with `SPRING_CONFIG_IMPORT=configtree:/run/secrets/`; each file becomes a property named after it):

```yaml
services:
  host:
    secrets:
      - source: variable_key_k1
        target: horus.bpm.processes.variable-encryption.keys.k1
      - source: variable_active_key
        target: horus.bpm.processes.variable-encryption.active-key-id
secrets:
  variable_key_k1:
    file: ./secrets/variable_key_k1
  variable_active_key:
    file: ./secrets/variable_active_key
```

The host checks the keys when it starts: a key that is not Base64 of exactly 32 bytes stops it and names the property. Confirm in the start-up check that the host started with the keyring you expect (see the checklist) before you rely on it.

Every replica must get the same keys. The pilot has one host, so this matters at the first scale-out.

## TLS behind a reverse proxy

The host serves plain HTTP on `127.0.0.1:8080` only. The reverse proxy on the VM terminates TLS and is the only thing that listens on a public address. Use the bank's proxy of choice; this is a working example for nginx.

```nginx
server {
    listen 443 ssl http2;
    server_name bpm.bank.example;

    ssl_certificate     /etc/ssl/bank/bpm.crt;
    ssl_certificate_key /etc/ssl/bank/bpm.key;
    ssl_protocols       TLSv1.2 TLSv1.3;

    # The management port and /actuator are never exposed here.
    location /actuator/ { return 404; }

    location / {
        proxy_pass         http://127.0.0.1:8080;
        proxy_set_header   Host              $host;
        proxy_set_header   X-Forwarded-Proto https;
        proxy_set_header   X-Forwarded-For   $proxy_add_x_forwarded_for;
        proxy_read_timeout 60s;
        client_max_body_size 10m;
    }
}
server { listen 80; server_name bpm.bank.example; return 301 https://$host$request_uri; }
```

Points to hold:

- Set `SERVER_FORWARDHEADERSSTRATEGY=framework` on the host (done in the override above) so it trusts the proxy's forwarded headers. Only the proxy may reach port 8080: it is bound to 127.0.0.1 in the compose file. Keep it so.
- Do not publish the management port. Prometheus reaches it on the compose network.
- The host applies no rate limit and no account lockout. Put request rate limits per client and per route in the proxy, and sign-in limits in the identity provider ([DEPLOYING.md](DEPLOYING.md#rate-limits-and-account-lockout)).
- Every response under `/api/bpm/**` carries `Cache-Control: no-store`. Do not override it in the proxy.
- Renew the certificate before it expires and reload the proxy. Put the expiry date in the bank's calendar.
- Firewall: inbound 443 from the bank's networks, 22 from the administration network, nothing else.

Check from another machine:

```bash
curl -sS -o /dev/null -w '%{http_code}\n' https://bpm.bank.example/api/bpm/meta
```

Expected: `401`, because no token was sent. A TLS error here means the certificate or the proxy is wrong.

## Backups and point-in-time recovery

The engines keep all state in the database. A backup of the database is a backup of the engines. The only thing outside it is any seal key or variable-encryption key, which is backed up separately ([Secrets and keyrings](#secrets-and-keyrings)).

A nightly `pg_dump` has a recovery point of up to 24 hours, which misses the 1 minute target. The pilot therefore uses a base backup plus WAL archiving, the method [DISASTER-RECOVERY.md](DISASTER-RECOVERY.md#choose-a-backup-method) names for production.

```mermaid
flowchart LR
    pg[("PostgreSQL")] -- "closes a WAL segment<br/>at least every 60 s" --> local["/srv/horus/wal"]
    local -- "copy every minute" --> off["Storage outside the VM"]
    pg -- "base backup, nightly" --> off
    off --> restore["Restore: base backup + WAL<br/>up to the chosen time"]
```

The recovery point is the time since the last WAL segment reached storage outside the VM: up to 60 seconds for the segment, plus the copy interval. Copy every 30 seconds to stay inside 1 minute in the common case, and alert when the newest copied segment is more than 90 seconds old. A VM that is lost with its local WAL folder loses only what was not yet copied.

### Copy WAL off the VM

A cron entry or systemd timer every 30 seconds, using the bank's tool of choice (`rsync`, an object-store client). Example with `rsync`:

```bash
rsync -a --ignore-existing /srv/horus/wal/ backup-host:/backups/horus/wal/
```

Remove local segments older than two days only after the copy has them.

### Nightly base backup

```bash
docker compose exec -T postgres pg_basebackup -U postgres -D - -Ft -z -X none \
  > /srv/horus/base/horus-$(date -u +%Y%m%dT%H%M%SZ).tar.gz
```

Copy it off the VM and keep at least seven. The pilot keeps all history, so also watch growth every week:

```sql
SELECT pg_size_pretty(pg_database_size(current_database())) AS database,
       pg_size_pretty(pg_total_relation_size('rle_decision')) AS decision_log,
       pg_size_pretty(pg_total_relation_size('pre_history')) AS process_history;
```

Run it with `docker compose exec postgres psql -U horus_owner -d horus`.

### Restore

Restore-from-backup is also the rollback policy: see [Upgrade and rollback](#upgrade-and-rollback). Rehearse this before the pilot starts and again after any change of VM size or storage.

1. Stop the host: `docker compose stop host`.
2. Keep the failed data: `docker compose stop postgres`, then rename the volume copy or the folder, so nothing is lost while the cause is unknown.
3. Create an empty data volume and unpack the newest base backup into it. With the compose volume `horus-bpm_pgdata`:

```bash
docker volume create horus-bpm_pgdata_restore
docker run --rm -v horus-bpm_pgdata_restore:/var/lib/postgresql/data \
  -v /srv/horus/base:/base:ro --entrypoint sh postgres:16-alpine \
  -c 'tar -xzf /base/<newest>.tar.gz -C /var/lib/postgresql/data && chown -R 70:70 /var/lib/postgresql/data && chmod 700 /var/lib/postgresql/data'
```

4. Tell PostgreSQL to replay the WAL up to the wanted time and then stop. Use the time just before the failure, or `latest` to replay everything:

```bash
docker run --rm -v horus-bpm_pgdata_restore:/var/lib/postgresql/data --entrypoint sh postgres:16-alpine -c '
  cat >> /var/lib/postgresql/data/postgresql.auto.conf <<EOF
restore_command = '"'"'cp /wal/%f %p'"'"'
recovery_target_time = '"'"'2026-12-01 09:30:00+00'"'"'
recovery_target_action = '"'"'promote'"'"'
EOF
  touch /var/lib/postgresql/data/recovery.signal && chown 70:70 /var/lib/postgresql/data/recovery.signal'
```

Omit `recovery_target_time` to replay all archived WAL. The WAL folder `/srv/horus/wal` (copied back from the storage outside the VM if the VM is new) is mounted at `/wal` by the override file.

5. Point the compose project at the restored volume (rename it to `horus-bpm_pgdata`, or edit the volume name in the override), start `postgres`, and watch the log until it reports that it accepts connections.
6. Start the host: `docker compose up -d host`. The init scripts do not run again, because the data directory is not empty: the roles come back with the data.
7. Run the checks in [After a restore](../wiki/Operations-Runbook.md#after-a-restore): evaluate one decision per rule set, compare open instances, and reconcile side effects.

Time every step in a rehearsal. The RTO of 5 minutes is the sum of: the time to decide, provisioning, unpacking the base backup, replaying WAL, starting the host and serving the first decision. Unpacking grows with the database; measure it with the method in [Size your recovery time](../wiki/Operations-Runbook.md#size-your-recovery-time). If your measured restore does not fit in 5 minutes, say so to the product owner before the pilot starts: the options are a streaming standby on a second VM, or a smaller data set.

The scripted drill proves that seals, the audit trail, running instances and timers survive a restore: `deploy/dr/drill.sh`. It uses its own compose project and port, and it does not touch the pilot stack.

## Upgrade and rollback

Migrations only go forward. There is no down script. So the rollback policy for the pilot is one rule: **to go back, restore from the backup taken before the upgrade.** Do not point an older image at a migrated database.

```mermaid
flowchart TD
    a["Read the release notes"] --> b["Base backup, then check it restores"]
    b --> c["git checkout new tag"]
    c --> d["docker compose up --build --wait<br/>migrate runs first as horus_owner"]
    d --> e{"Healthy and checks pass?"}
    e -- "yes" --> f["Done. Keep the backup"]
    e -- "no" --> g["Stop the new release<br/>restore the backup, start the old tag"]
```

### Steps

1. Read the release notes for the target tag. They list every migration.
2. Take a base backup (above) and note the time. This is the way back, and the recovery point of a rollback is that time. Check that you can restore it.
3. Tell the pilot users the time window. Work written after the backup is lost if you roll back.
4. Fetch and switch to the new tag:

```bash
git fetch --tags
git checkout <new release tag>
```

5. Build and start. The `migrate` service runs first with the new image as `horus_owner`, then the host starts:

```bash
docker compose up --build --wait
```

6. Run the checks in [Check the result](../wiki/Operations-Runbook.md#check-the-result), then the [smoke test](#smoke-test).

The pilot has one host, so there is a short outage while it restarts. With more than one host, stop every old copy before the first new one starts: the upgrade test does not cover old and new copies running together.

### HORUS-SCHEMA-NEWER

An engine build refuses to start on a database whose schema is newer than the build ships. Both engines compare the highest applied migration in their history table (`rle_schema_history`, `pre_schema_history`) with the highest in the build, and stop with `HORUS-SCHEMA-NEWER`. The message names both versions. There is no setting to turn the check off.

You see it when an older image is started on a database a newer release already migrated, for example after `git checkout` of the old tag without restoring. Do not look for a way around it. Restore the backup from step 2 into an empty database, start the old tag on it, and run [After a restore](../wiki/Operations-Runbook.md#after-a-restore). Keep the failed release's database until the cause is known.

### If the upgrade fails

A failed migration leaves a failed row in the history table and the host does not start. Restore the backup from step 2 and report the failure with `docker compose logs migrate host`. Do not edit the history table to continue.

## Variable-encryption kickoff checklist

The engine can encrypt named process variables at rest (AES-256-GCM, keys held outside the database). It is off until you name variables. The product owner has accepted the residual risks below for the pilot (decision D5). **The pilot kickoff reviews with the bank which variables to encrypt.** Do this before the first process runs, because a variable stored in the clear before the rule is set stays in the clear.

### Residual risks the bank accepts

- **Some fields are not sealed, because queries read them.** The engine does not encrypt the business key, message correlation keys, event names, the request hash of an idempotent call, and the free text of an error. Do not put secrets or personal data in them. Use a reference number as the business key.
- **Events leave the engine.** Events you publish go to whatever consumes them, outside the engine's encryption. Check what each event carries, and protect the consumers and the channel.
- **Database and disk encryption stay on.** Encrypted variables are one layer, not a replacement for disk encryption, encrypted backups and TLS.
- **Old ciphertext stays readable with an old key.** After a key leak, the old ciphertext in backups can be read with the leaked key. Rotation protects new data only.
- **Masking is not encryption.** A variable marked `mask: true` shows as `***` to readers but is stored as written unless it is also named for encryption.

The source for these notes is [Multi-Tenancy and Security](../wiki/Multi-Tenancy-and-Security.md), rows "Process variables at rest" and "Key custody for variable encryption".

### Checklist for the kickoff meeting

| # | Decide or confirm | Owner at the bank | Record |
|---|---|---|---|
| 1 | List every process variable that holds personal data, account numbers, balances or credentials. For each: encrypt, or keep in the clear and why | Data owner | The list |
| 2 | Choose the setting: `variable-encryption.variables` (every definition) or `variable-encryption.definitions.<key>` (`*` is every variable of that definition) | Pilot lead | The setting |
| 3 | Confirm that no secret or personal data is in a business key, correlation key, event name or error text | Process designer | Yes or no, per process |
| 4 | Review every event the pilot publishes and its consumers: what leaves the engine, and where it goes | Integration owner | The list |
| 5 | Choose where the keys live (vault) and who holds them. Different people from those who read the database backup | Security owner | The names |
| 6 | Generate the first key, back it up (two sealed offline copies in two places), and test the backup on a scratch host | Security owner | Date, key id, holders. Not the value |
| 7 | Set the rotation schedule: at least yearly, and at once after a suspected leak | Security owner | The date |
| 8 | Confirm database encryption at rest, encrypted backups and TLS between the proxy and clients | Infrastructure owner | Yes or no |
| 9 | Confirm that the bank accepts the residual risks above | Risk owner | Signed note |
| 10 | After the first start, start one process that sets an encrypted variable and check the stored value is ciphertext, with the query below | Pilot lead | Query output |

Check for item 10. The stored value must not show the clear text:

```sql
SELECT left(variables::text, 120) FROM pre_instance ORDER BY created_at DESC LIMIT 1;
```

Run it as `horus_owner` with `docker compose exec postgres psql -U horus_owner -d horus`. Expected: ciphertext with a key id, not the value you sent. If you see the value, the variable is not named in the setting: stop and fix the setting.

Rules to hold during the pilot:

- A variable stays in `variable-encryption.*` while any instance holds it encrypted. Taking it out is refused with `VARIABLE_ENCRYPTION_RULE_REMOVED`, and nothing is decrypted.
- A database restore without its keys leaves every protected value unreadable (`VARIABLE_KEY_UNAVAILABLE`). Test a key restore with the database restore rehearsal.
- To rotate, add the new key, make it active, keep the old one listed, roll the host, run the re-encryption sweep per tenant until it reports nothing left, then remove the old key ([Variable encryption key custody](../wiki/Operations-Runbook.md#variable-encryption-key-custody)).

## Smoke test

The script [`deploy/smoke-test.sh`](../deploy/smoke-test.sh) needs the demo users, so it is for staging, not for the pilot instance. On the pilot, run these checks after every start and upgrade.

1. The containers are healthy and `migrate` exited with 0:

```bash
docker compose ps -a
```

2. The host is up (on the VM):

```bash
curl -fsS http://127.0.0.1:8080/actuator/health
```

Expected: `{"status":"UP", ...}`. When the schema is behind the code, the `ruleEngine` health contributor reports `DOWN`: run `docker compose run --rm migrate` and restart.

3. Through the proxy, no token means no access:

```bash
curl -sS -o /dev/null -w '%{http_code}\n' https://bpm.bank.example/api/bpm/meta
```

Expected: `401`.

4. With a token from the bank's identity provider, the host answers and names itself:

```bash
curl -sS -H "Authorization: Bearer $TOKEN" https://bpm.bank.example/api/bpm/meta
```

Expected: `200` with the host id and the engines it serves.

5. Evaluate one decision per rule set you use, as in [DEPLOYING.md](DEPLOYING.md#4-import-approve-and-evaluate-a-rule-set), using a token that holds `rules:evaluate`. Expected: `200` and the outcome you expect.
6. The database roles are split (the two `psql` commands in [PostgreSQL and its two roles](#postgresql-and-its-two-roles)).
7. The newest WAL segment copied off the VM is less than 90 seconds old.

A failure at any step stops the handover. Collect `docker compose logs --no-color host migrate postgres` before changing anything.

## Operate

- Day-to-day commands, logs and troubleshooting: [DEPLOYING.md](DEPLOYING.md#day-to-day-commands).
- What to watch and what to do when an alert fires: [Operations runbook](../wiki/Operations-Runbook.md). Start the optional metrics stack with `docker compose --env-file .env --env-file deploy/observability/observability.env --profile observability up --wait` ([OBSERVABILITY.md](OBSERVABILITY.md)).
- Secrets and key rotation: [SECRETS-AND-KEY-ROTATION.md](SECRETS-AND-KEY-ROTATION.md).
- Retention: the pilot keeps all history. Leave the decision log retention at `keep-forever`; the process history setting arrives in 1.2 ([AUDIT-AND-RETENTION.md](AUDIT-AND-RETENTION.md)).
- Image scan and the vulnerability gate: [DEPLOYING.md](DEPLOYING.md#7-check-the-image). One reviewed exception, for a Tomcat finding with no fix on Maven Central, runs to 2027-01-10 (pilot; upgrade after pilot, product owner decision 2026-11-30). It is listed in [`.grype.yaml`](../.grype.yaml).
