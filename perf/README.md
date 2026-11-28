# Performance and load baselines

Measured numbers for sizing a deployment (#656). The harness is in this folder, so every figure here can be reproduced.

- `LoadHarness.java`: a closed-loop load generator for the JDK alone (`java perf/LoadHarness.java`, Java 21 or later).
  Each thread sends its next request when the last one answered. It signs in once per demo user with the host's form, as the
  cockpit does, then sends the session cookie and the CSRF header, so the numbers do not include the demo user store's password
  hashing (about 55 ms for each request with HTTP Basic). Latency is measured at the client, in milliseconds, after a warm-up
  that is discarded. A non-2xx answer counts as an error and is never dropped.
- `baseline.json`: the numbers below, and the limits `check_regression.py` applies.
- `check_regression.py`: compares a run with the baseline and exits 1 when it is much worse.
- `smoke.sh`: builds the compose stack, runs the short smoke load, runs the check and removes the stack. It gives the harness an `ANALYZE` command; `PERF_NO_ANALYZE=1` leaves it out.
- [`soak/`](soak/README.md): the HA soak test (#655), three copies behind a balancer and a pooler with kills, restarts and a paused database.
- `.github/workflows/perf-smoke.yml`: runs `smoke.sh` nightly, on demand and for a pull request that touches `perf/`.

## What is measured

The stack is `docker compose` as in [`docs/DEPLOYING.md`](../docs/DEPLOYING.md): the example host `examples/rule-and-process`
(Spring Boot 4, Temurin 21, dev profile, both engines and the cockpit) on PostgreSQL 16, each in its own container with the
compose limits (host 2 CPUs and 1 GiB, PostgreSQL 1 CPU and 512 MiB). Five scenarios run one after the other, each for
30 s after an 8 s warm-up, with 16 client threads (the cockpit lists use half as many):

| Scenario | What each iteration does |
|---|---|
| `rule-evaluate` | `POST /decisions/card-fee:evaluate`; each call writes a row in the decision log |
| `process-start` | `POST /api/cards/applications` for a gold customer: stores the application, starts `card-fee-review`, loads the profile, evaluates the rule set and approves, all in one transaction |
| `task-flow` | the same for a standard customer, which stops at the officer's task; then read the instance, claim the task and complete it as a second user (four eyes) |
| `message-flow` | start `order-payment`, which waits for a payment; then `POST /messages:correlate` delivers it and the instance completes |
| `cockpit-lists` | the list reads of the cockpit, one page of 50 each, over the data the earlier scenarios created |

## Baseline

Three runs of `perf/smoke.sh --baseline` on 2026-11-29 (UTC), each on a freshly built stack with the planner statistics refreshed (see "Cold database"), and their median (`perf/record_baseline.py`; `baseline.json` keeps the three `runs`, the `median` and, in `operations`, the median that `check_regression.py` reads). The median is taken figure by figure. The table is the median.

Machine: Apple M5, 10 cores, 24 GB, macOS 26 (Darwin 25.6), Docker Desktop; host container limited to 2 CPUs and 1 GiB, PostgreSQL 16 container to 1 CPU and 512 MiB (docker-compose.yml). The load generator ran on the same machine, outside the containers (Mac OS X aarch64, Java 25.0.4.1, 10 CPUs), so the figures are a
floor for a dedicated server, not a ceiling. Each run started from an empty database; the list figures are measured over the data the earlier scenarios of the same run created.

| Operation | Id | per second | p50 ms | p95 ms | p99 ms | errors |
|---|---|---:|---:|---:|---:|---:|
| Rule evaluate (card-fee, logged) | `rule.evaluate` | 3957 | 1.88 | 8.64 | 61.89 | 0 |
| Process start, runs to its end (card application, gold customer) | `process.start` | 279 | 67.33 | 113.2 | 294.44 | 0 |
| Process start, stops at a user task | `process.start.to-user-task` | 130 | 11.33 | 93.55 | 104.96 | 0 |
| Instance read | `instance.read` | 130 | 4.37 | 82.63 | 91.36 | 0 |
| Task claim | `task.claim` | 130 | 7.68 | 89.64 | 99.46 | 0 |
| Task complete (runs on to the end) | `task.complete` | 130 | 12.49 | 94.5 | 106.47 | 0 |
| Process start, stops at a message wait | `process.start.to-wait-state` | 214 | 11.37 | 92.9 | 101.5 | 0 |
| Message correlation (delivered, instance completes) | `message.correlate` | 215 | 10.74 | 92.72 | 100.65 | 0 |
| List instances, 50 per page | `list.instances` | 298 | 1.11 | 3.17 | 58.45 | 0 |
| List completed instances | `list.instances-completed` | 298 | 1.35 | 3.64 | 58.47 | 0 |
| List tasks of the caller | `list.tasks` | 298 | 3.05 | 56.62 | 69.49 | 0 |
| List process definitions | `list.definitions` | 298 | 1.53 | 5.16 | 62.33 | 0 |
| List incidents | `list.incidents` | 298 | 1.02 | 2.73 | 52.72 | 0 |
| List rule sets | `list.rule-sets` | 298 | 1.12 | 3.07 | 57.4 | 0 |
| List decision log, one rule set, last day | `list.decisions` | 298 | 1.92 | 5.08 | 62.6 | 0 |

What to read from it:

- A rule evaluation that writes its decision log row has a p50 of about 2 ms and runs at about 4,000 a second with 16 threads.
- Starting a process and completing a task each commit a handful of rows (instance, tokens, history, decision, host table). A start
  that runs to its end sustained 279 a second and a start that stops at a user task 130 a second, each followed by three reads and
  writes of the same instance. Those figures are with 16 threads on a database limited to one CPU, so the latencies are mostly
  queueing: p50 is about the thread count divided by the throughput. The first minute of a new database is slower: see "Cold database".
- The list reads have a p50 of 1 to 3 ms and a p95 of 3 to 5 ms, except the task list (p95 about 57 ms). Every list shows a p99 of about 55 ms while the other scenarios are quiet, which is not explained here.
- No request failed in 663046 measured requests (the three runs).
- The write figures vary between runs on a laptop. The three runs of the same commit gave 279.2, 279.1, 300.7 process starts a second (p50 67.33, 70.79, 16.77 ms) and the same shape everywhere else; `baseline.json` keeps all three. The regression limits (below) are five times wider than that spread.

## Cold database

A database that has just been created has no planner statistics for its tables until autovacuum analyzes them for the first
time (its naptime is a minute). Until then the cached plans of the engine's statements on `pre_token` and `pre_instance` are
poor: a lookup of the tokens of an instance took 4 ms instead of 0.01 ms and the database used its whole CPU. A single
`ANALYZE` ends it. The effect reaches only the first minute under load on a new database; it is not a regression of any build
(the build of #680 behaves the same way when measured the same way).

The harness runs `ANALYZE` after sign-in and in the last second of each warm-up when it is given `--analyze-command` (`smoke.sh`
does that), so the table above is the steady state. The same three runs taken without it (`PERF_NO_ANALYZE=1 perf/smoke.sh --baseline`) are in `baseline.json` under
`coldStart` (the three runs and their median):

| Operation | steady state per second (p95 ms) | cold first minute per second (p95 ms) |
|---|---:|---:|
| Process start, runs to its end | 279 (113.2) | 89 (408.09) |
| Process start, stops at a user task | 130 (93.55) | 94 (96.57) |
| Task complete | 130 (94.5) | 94 (100.05) |
| Rule evaluate | 3957 (8.64) | 4025 (6.88) |

Is the drop a regression of the build? No. The build of #680 (250318ff7, where the first baseline was taken), built and run the same way on the same machine on 2026-11-29, one scenario after another on a fresh stack (`rule-evaluate`, then `process-start`):

| Build and condition | process starts per second | p95 ms |
|---|---:|---:|
| #680, cold (no `ANALYZE`) | 60, 61, 65 | 500 to 502 |
| #680, cold, 120 s pause between the two scenarios | 97 | 399 |
| #680, `process-start` alone on a fresh stack | 324 | 98 |
| #680, `ANALYZE` of `pre_token` and `pre_instance` 12 s into the slow phase | 256 | 193 |
| this build, cold (the three runs above) | 87 to 92 | 408 |
| this build, with `ANALYZE` | 279 to 301 | 107 to 115 |

These paired runs used `rule-evaluate` and `process-start` only, with a patched copy of the harness; they are evidence for the cause, not baselines. The machine was shared with other Postgres containers, so compare the rows, not their last digit.

Read the cold column as what a bank sees if it starts an empty database and sends full load at once. An existing database does
not show it. Do not size a deployment from the cold column, and do not compare a run against the baseline unless both were
taken the same way.

## Run it

Reproduce the baseline (about five minutes after the first image build):

```bash
perf/smoke.sh --baseline          # builds and starts the stack, runs the full load, tears the stack down
```

or against a stack you already run, such as the one in `docs/DEPLOYING.md` with the `dev` profile and `HORUS_EXAMPLE=rule-and-process`:

```bash
java perf/LoadHarness.java --base http://127.0.0.1:8080 --password-file secrets/demo_password --mode baseline --out perf/results/run.json
```

`--threads`, `--duration` and `--warmup` change the load; `--mode smoke` is 4 threads for 5 s after a 2 s warm-up.

## The regression check

```bash
perf/smoke.sh                      # smoke load, then check_regression.py against perf/baseline.json
python3 perf/check_regression.py perf/results/run.json     # compare a run you already have
```

For every operation in the baseline a run must have an error rate of at most 1%, a p95 of at most five times the baseline p95
(never less than 100 ms) and a throughput of at least a tenth of the baseline, scaled by the ratio of threads. The limits are in `baseline.json`
under `regression`. They are wide because a smoke run is short, starts on a new database and shares a CI runner; they catch a large regression
(a lost index, a lock held across a call), not a few percent. To move a baseline, run `perf/smoke.sh --baseline` on a quiet machine,
run it three times (and three times with `PERF_NO_ANALYZE=1` for the cold figures) and fold the runs with `perf/record_baseline.py` (`--cold` takes the second three), and give the machine and the commit in the pull request.
