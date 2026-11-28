# Performance and load baselines

Measured numbers for sizing a deployment (#656). The harness is in this folder, so every figure here can be reproduced.

- `LoadHarness.java`: a closed-loop load generator for the JDK alone (`java perf/LoadHarness.java`, Java 21 or later).
  Each thread sends its next request when the last one answered. It signs in once per demo user with the host's form, as the
  cockpit does, then sends the session cookie and the CSRF header, so the numbers do not include the demo user store's password
  hashing (about 55 ms for each request with HTTP Basic). Latency is measured at the client, in milliseconds, after a warm-up
  that is discarded. A non-2xx answer counts as an error and is never dropped.
- `baseline.json`: the numbers below, and the limits `check_regression.py` applies.
- `check_regression.py`: compares a run with the baseline and exits 1 when it is much worse.
- `smoke.sh`: builds the compose stack, runs the short smoke load, runs the check and removes the stack.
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

Three runs of `perf/smoke.sh --baseline` on 2026-11-28 (UTC), each on a freshly built stack, and their median (`perf/record_baseline.py`; `baseline.json` keeps the three `runs`, the `median` and, in `operations`, the median that `check_regression.py` reads). The median is taken figure by figure. The table is the median.

Machine: Apple M5, 10 cores, 24 GB, macOS 26 (Darwin 25.6), Docker Desktop; host container limited to 2 CPUs and 1 GiB, PostgreSQL 16 container to 1 CPU and 512 MiB (docker-compose.yml). The load generator ran on the same machine, outside the containers (Mac OS X aarch64, Java 25.0.4.1, 10 CPUs), so the figures are a
floor for a dedicated server, not a ceiling. Each run started from an empty database; the list figures are measured over the data the earlier scenarios of the same run created.

| Operation | Id | per second | p50 ms | p95 ms | p99 ms | errors |
|---|---|---:|---:|---:|---:|---:|
| Rule evaluate (card-fee, logged) | `rule.evaluate` | 4052 | 1.88 | 6.11 | 60.4 | 0 |
| Process start, runs to its end (card application, gold customer) | `process.start` | 88 | 192.1 | 403.58 | 586.37 | 0 |
| Process start, stops at a user task | `process.start.to-user-task` | 93 | 16.14 | 97.99 | 106.54 | 0 |
| Instance read | `instance.read` | 93 | 5.15 | 88.81 | 96.08 | 0 |
| Task claim | `task.claim` | 93 | 12.69 | 97.11 | 105.2 | 0 |
| Task complete (runs on to the end) | `task.complete` | 94 | 82.48 | 101.41 | 109.3 | 0 |
| Process start, stops at a message wait | `process.start.to-wait-state` | 241 | 9.22 | 89.84 | 96.71 | 0 |
| Message correlation (delivered, instance completes) | `message.correlate` | 242 | 8.91 | 89.58 | 95.78 | 0 |
| List instances, 50 per page | `list.instances` | 344 | 1.05 | 2.74 | 54.87 | 0 |
| List completed instances | `list.instances-completed` | 344 | 1.29 | 3.14 | 55.54 | 0 |
| List tasks of the caller | `list.tasks` | 344 | 2.91 | 51.11 | 63.85 | 0 |
| List process definitions | `list.definitions` | 344 | 1.21 | 2.94 | 54.4 | 0 |
| List incidents | `list.incidents` | 344 | 0.98 | 2.45 | 50.74 | 0 |
| List rule sets | `list.rule-sets` | 344 | 1.11 | 2.73 | 53.98 | 0 |
| List decision log, one rule set, last day | `list.decisions` | 344 | 1.81 | 4.33 | 58.47 | 0 |

What to read from it:

- A rule evaluation that writes its decision log row has a p50 of about 2 ms and runs at about 4,000 a second with 16 threads.
- Starting a process and completing a task each commit a handful of rows (instance, tokens, history, decision, host table). A start
  that runs to its end sustained 88 a second and a start that stops at a user task 93 a second, each followed by three reads and
  writes of the same instance. Those figures are with 16 threads on a database limited to one CPU, so the latencies are mostly
  queueing: p50 is about the thread count divided by the throughput. The causes of the limit were not profiled in this run.
- The list reads have a p50 of 1 to 3 ms and a p95 of 2 to 5 ms, except the task list (p95 about 51 ms). Every list shows a p99 of about 55 ms while the other scenarios are quiet, which is not explained here.
- No request failed in 665928 measured requests (the three runs).
- The write figures vary between runs on a laptop. The three runs of the same commit gave 100, 87, 88 process starts a second (p50 109, 195, 192 ms) and the same shape everywhere else; `baseline.json` keeps all three. The regression limits (below) are five times wider than that spread.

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
under `regression`. They are wide because a smoke run is short, starts cold and shares a CI runner; they catch a large regression
(a lost index, a lock held across a call), not a few percent. To move a baseline, run `perf/smoke.sh --baseline` on a quiet machine,
run it three times and fold the runs with `perf/record_baseline.py`, and give the machine and the commit in the pull request.
