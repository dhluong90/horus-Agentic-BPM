# Production-readiness gate

The pilot goes live only when every item below is `pass` or `deferred`, each with its evidence, and the product owner has signed the list (the script reads the sign-off row at the end of this page). This page is the checklist; `tools/readiness-check.sh` checks what can be checked from the repository and GitHub, and prints the same table.

```
tools/readiness-check.sh            # prints the table, exits 0
tools/readiness-check.sh --strict   # exits 1 while any item is pending or waits for a decision
```

The script needs `git`, `python3` and an authenticated `gh`. It checks that the pull requests are merged, that the files and workflows exist, the latest run of each workflow on `main`, and the expiry date in `.grype.yaml`.

A workflow-backed item passes only if its latest run on `main` has conclusion `success`: a failed run makes it **fail**, no run leaves it **pending**. R1 passes only when `perf/baseline.json` holds three `runs` and a `median` that the script recomputes. R13 and R14 name their tests and check that each exists (for R14 also that `ci.yml` runs an unrestricted `mvn verify` over the module that holds the test), and pass only when the latest `main` run of the workflow that executes them is newer than the evidence. R3 shows RPO and RTO only if they are recorded in a drill report or in `DISASTER-RECOVERY.md`; the latest drill, 11.3 s and 14.9 s, is recorded there. R3 still needs a successful run of `dr-drill.yml` on `main`. R12 passes when [SECRETS-AND-KEY-ROTATION.md](SECRETS-AND-KEY-ROTATION.md) is present; R15 stays `decision` while the retention figures in [AUDIT-AND-RETENTION.md](AUDIT-AND-RETENTION.md) wait for D2.

Statuses: **pass** (evidence on `main`), **pending** (work or evidence missing), **fail** (the latest workflow run on `main` did not succeed), **decision** (waits for the product owner), **deferred** (the product owner moved it to a later release).

## Items

| Id | Item | Evidence | Status on 30 Nov 2026 |
|---|---|---|---|
| R1 | Load baselines (#656) | PR #680, `perf/baseline.json`, workflow `perf-smoke.yml`. `perf/baseline.json` holds three runs and their median; the gate recomputes the median and checks it against `perf/check_regression.py` | pending until `perf-smoke.yml` has a run on `main` |
| R2 | Upgrade from 1.0.0 (#658) | PR #683, workflow `upgrade-test.yml`; legacy seal scope in PR #692 | pending until #692 is merged |
| R3 | Backup and DR drill (#657) | PR #690, [DISASTER-RECOVERY.md](DISASTER-RECOVERY.md), workflow `dr-drill.yml`. Latest drill (28 Nov 2026, after #704): RPO 11.3 s, RTO 14.9 s, recorded in the doc; needs a `dr-drill.yml` run on `main` | pending |
| R4 | Metrics, alerts, dashboards (#659) | PR #681, [OBSERVABILITY.md](OBSERVABILITY.md), workflow `observability.yml` | pass if the latest main run succeeded |
| R5 | HA soak, short CI mode (#655) | PR #695, workflow `soak-nightly.yml`, `perf/soak/`; deterministic timer re-lease test in PR #698 | pending until #698 is merged |
| R6 | 72-hour soak on pilot infrastructure | Environment decided (D1): Docker Compose on VMs, see [PILOT-INSTALL-VM.md](PILOT-INSTALL-VM.md). The 72-hour run is still to do | pending |
| R7 | Operations runbook (#661) and support policy (#662) | PR #697 (`wiki/Operations-Runbook.md`), PR #696 (`wiki/Support-and-Versioning-Policy.md`) | pending until both are merged |
| R8 | Release gate: SBOM and signature | PR #677, `tools/release/verify-release-attestations.sh`, workflow `release.yml`; the script checks the files and the latest run, the release job verifies the attestations | pending until `release.yml` has a run on `main` |
| R9 | Penetration test | Moved to 1.2, after the pilot (owner decision, 28 Nov 2026) | deferred |
| R10 | Tomcat CVE exception (decision D3) | Owner extended the exception 30 days, to 2027-01-10 (D3); the Tomcat and Spring Boot upgrade follows the pilot and lands before that date (#653). The row passes when `.grype.yaml` expires on 2027-01-10 | pending until `.grype.yaml` shows 2027-01-10 |
| R11 | The database application role does not own the tables (#700) | PR #704: `TwoRoleDatabaseIT`, `deploy/postgres/app-role-grants.sql`, [Operations-Runbook](../wiki/Operations-Runbook.md#database-roles). The role check refuses the start outside dev (`HORUS-DB-ROLE-001`); the owner password goes only to the migration step | pending until #704 is merged |
| R12 | Secrets and key rotation | [SECRETS-AND-KEY-ROTATION.md](SECRETS-AND-KEY-ROTATION.md): seal keyring (#644, #692), variable-encryption keyring (#703), database owner and application credentials (#704), OTLP endpoint credentials | pass |
| R13 | Rollback of a bad release | Forward-only migrations, so the drill restores the backup taken before the upgrade: `tools/upgrade-test/rollback_test.py`, run by `upgrade-test.yml`; outcome in [DISASTER-RECOVERY.md](DISASTER-RECOVERY.md#roll-back-a-bad-release) (the old images on an upgraded database start but cannot approve) | pending until `upgrade-test.yml` has run on `main` since the drill was added |
| R14 | Multi-tenant isolation test result | `TenantIsolationRestIT` (rules, decisions, processes, tasks, incidents, both directions, tenant header), plus the engine, host and cockpit tests the gate lists and checks by name; no isolation gap found | pending until `ci.yml` has run on `main` since the test was added |
| R15 | Audit and retention configuration | [AUDIT-AND-RETENTION.md](AUDIT-AND-RETENTION.md): what is audited, immutability, retention options, the drop procedure. The pilot keeps all history; the `history.retention` setting is built in 1.2 (D2) | pass |

## Owner decisions

| Id | Decision (30 Nov 2026) | Gates | Status |
|---|---|---|---|
| D1 | The pilot deploys with Docker Compose on VMs; Helm comes with a production customer ([PILOT-INSTALL-VM.md](PILOT-INSTALL-VM.md)) | R6 | decided |
| D2 | Pilot SLA at about half of the measurements: rule evaluation 2,000/s at p95 under 20 ms; process start 100/s at p95 under 250 ms; RPO 1 minute, RTO 5 minutes. The pilot keeps all history | R7, R15 | decided |
| D3 | Tomcat exception extended to 2027-01-10; upgrade after the pilot, before that date | R10 (the same item, counted once) | decided |

The other decisions of 30 Nov (D4 to D7) are in [decisions.md](product/decisions.md) (PD-157 to PD-159): the tag v1.1.0 only when the gate reads ready and on the owner's explicit order; the encryption residual risks accepted for the pilot, with a variable review at kickoff; six follow-up issues; sign-off conditional on the gate. The sign-off row below stays empty until the owner orders the tag.

## Sign-off

| Role | Name | Date |
|---|---|---|
| Product owner | | |

Update the table above and the script together when an item changes. The owner's decisions D1 to D7 are recorded in [decisions.md](product/decisions.md).
