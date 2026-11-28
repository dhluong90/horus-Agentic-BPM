#!/usr/bin/env python3
"""Fold three load runs into perf/baseline.json: each run, and the median of them (#656, #665 R1).

  python3 perf/record_baseline.py run1.json run2.json run3.json --commit <sha> --machine "<text>" [--out perf/baseline.json]

Each run is a file written by `perf/smoke.sh --baseline` (perf/results/baseline-run.json). The output keeps the keys
check_regression.py reads (`threads`, `operations`, `regression`) with `operations` set to the median, and adds
  runs    the three runs, each with its start time and its operations;
  median  {"of": 3, "operations": {...}} where every figure of an operation is the median of that figure over the runs.
  coldStart  with --cold: the median and the three runs taken without the harness's ANALYZE (PERF_NO_ANALYZE=1), the figure of a
          new database in its first minute under load; kept from the old file when --cold is not given.
The median is taken figure by figure (the p95 of the median row can come from another run than its throughput), which is
what a reader comparing a later run against "typical" wants. `tools/readiness-check.sh` recomputes it from `runs`.
Exit code 2 when the runs disagree on the load shape (threads, duration, warm-up, operations).
"""
import argparse
import json
import statistics
import sys
from pathlib import Path

FIGURES = ("count", "errors", "perSecond", "p50Ms", "p95Ms", "p99Ms", "maxMs", "meanMs")
INTEGERS = ("count", "errors")


def median_operations(runs):
    ops = {}
    for name in runs[0]["operations"]:
        row = {}
        for figure in FIGURES:
            m = statistics.median(r["operations"][name][figure] for r in runs)
            row[figure] = int(m) if figure in INTEGERS else round(m, 2 if figure != "perSecond" else 1)
        errors = [r["operations"][name].get("firstError") for r in runs if r["operations"][name].get("firstError")]
        row["firstError"] = errors[0] if errors else None
        ops[name] = row
    return ops


def main() -> int:
    ap = argparse.ArgumentParser()
    ap.add_argument("runs", nargs=3)
    ap.add_argument("--commit", required=True)
    ap.add_argument("--machine", required=True)
    ap.add_argument("--cold", nargs=3, metavar="RUN", help="three runs taken with PERF_NO_ANALYZE=1 (no planner statistics)")
    ap.add_argument("--out", default=str(Path(__file__).with_name("baseline.json")))
    args = ap.parse_args()
    runs = [json.loads(Path(p).read_text()) for p in args.runs]
    shape = {(r["threads"], r["durationSeconds"], r["warmupSeconds"], tuple(sorted(r["operations"]))) for r in runs}
    if len(shape) != 1:
        print("the runs differ in threads, duration, warm-up or operations", file=sys.stderr)
        return 2
    old = json.loads(Path(args.out).read_text()) if Path(args.out).exists() else {}
    first = runs[0]
    out = {
        "schemaVersion": 2,
        "mode": "baseline",
        "startedAt": first["startedAt"],
        "threads": first["threads"],
        "durationSeconds": first["durationSeconds"],
        "warmupSeconds": first["warmupSeconds"],
        "client": first["client"],
        "machine": args.machine,
        "scenarios": first["scenarios"],
        "operations": median_operations(runs),
        "median": {"of": 3, "operations": median_operations(runs)},
        "runs": [{"startedAt": r["startedAt"], "operations": r["operations"]} for r in runs],
        **({"coldStart": {"of": 3, "note": "perf/smoke.sh with PERF_NO_ANALYZE=1: a new database before autovacuum's first "
                          "analyze; see perf/README.md, Cold database",
                          "operations": median_operations([json.loads(Path(p).read_text()) for p in args.cold]),
                          "runs": [{"startedAt": r["startedAt"], "operations": r["operations"]}
                                   for r in (json.loads(Path(p).read_text()) for p in args.cold)]}}
           if args.cold else {k: old[k] for k in ("coldStart",) if k in old}),
        "regression": old.get("regression", {"maxErrorRate": 0.01, "p95Factor": 5.0, "p95FloorMs": 100.0,
                                             "throughputFactor": 10.0}),
        "stack": old.get("stack", ""),
        "commit": args.commit,
    }
    Path(args.out).write_text(json.dumps(out, indent=2) + "\n")
    print(f"wrote {args.out}: {len(out['operations'])} operations, median of {len(runs)} runs")
    return 0


if __name__ == "__main__":
    sys.exit(main())
