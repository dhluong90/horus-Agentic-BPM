#!/usr/bin/env bash
# Production-readiness gate (#665). Prints one row per sign-off item with a status:
#   pass      the evidence is on main and its automatable checks hold
#   pending   work or evidence is still missing
#   decision  waits for a product owner decision
#   fail      a workflow's latest run on main did not succeed
#   deferred  the product owner moved it to a later release
# Needs git, python3 and an authenticated gh (without gh, PR and run checks print "pending").
# Usage: tools/readiness-check.sh [--strict]   (--strict exits 1 unless every item is pass or deferred)
# The checklist with the evidence links is docs/PRODUCTION-READINESS.md; keep both in step.
set -u
cd "$(git rev-parse --show-toplevel)"
STRICT=0; [ "${1:-}" = "--strict" ] && STRICT=1
HAVE_GH=0; command -v gh >/dev/null 2>&1 && gh auth status >/dev/null 2>&1 && HAVE_GH=1
ROWS=""; NPASS=0; NPEND=0; NDEC=0; NDEF=0; NFAIL=0

row() { # id status item note
  case "$2" in pass) NPASS=$((NPASS+1));; pending) NPEND=$((NPEND+1));; decision) NDEC=$((NDEC+1));; deferred) NDEF=$((NDEF+1));; fail) NFAIL=$((NFAIL+1));; esac
  ROWS="${ROWS}$(printf '%-5s | %-8s | %-46s | %s' "$1" "$2" "$3" "$4")
"
}

merged() { [ "$HAVE_GH" = 1 ] && [ "$(gh pr view "$1" --json state -q .state 2>/dev/null)" = "MERGED" ]; }
# prs_state "677 680": prints "all merged" or "open: 692 696"
prs_state() { local open="" p; for p in $1; do merged "$p" || open="$open #$p"; done; [ -z "$open" ] && echo "PRs merged" || echo "not merged:$open"; }
have_files() { local f miss=""; for f in "$@"; do [ -e "$f" ] || miss="$miss $f"; done; [ -z "$miss" ] && return 0; MISSING="$miss"; return 1; }
run_state() { # workflow file -> success | failure | none | unknown (latest run on main)
  [ "$HAVE_GH" = 1 ] || { echo unknown; return; }
  local c; c=$(gh run list --workflow="$1" --branch main --limit 1 --json conclusion -q '.[0].conclusion' 2>/dev/null)
  echo "${c:-none}"
}
# run_after FILE WORKFLOW: the latest main run of WORKFLOW, but only when its commit already contains the commit that
# added FILE: success | failure | cancelled | none | unknown | stale (the run predates the evidence, so it proves nothing)
run_after() {
  [ "$HAVE_GH" = 1 ] || { echo unknown; return; }
  local info c sha add
  info=$(gh run list --workflow="$2" --branch main --limit 1 --json conclusion,headSha -q '.[0] | "\(.conclusion) \(.headSha)"' 2>/dev/null)
  [ -z "$info" ] && { echo none; return; }
  c="${info% *}"; sha="${info#* }"
  add=$(git log --diff-filter=A --format=%H -1 -- "$1")
  if [ -n "$add" ] && git cat-file -e "$sha^{commit}" 2>/dev/null && git merge-base --is-ancestor "$add" "$sha" 2>/dev/null; then
    echo "${c:-none}"
  else echo stale; fi
}
# run_jobs_after FILE WORKFLOW JOB_REGEX: the verdict of the jobs whose name matches JOB_REGEX, not of the whole run.
# Looks at the 10 latest main runs of WORKFLOW, newest first, and skips a run whose commit predates FILE or whose
# matching jobs did not all finish (cancelled by a newer push, still running, skipped). The first run that decides
# wins: failure when any matching job failed or timed out, success when all passed. A job outside the regex (the
# benchmark, the nightly report) can no longer turn the verdict. Prints "success RUN_ID" | "failure RUN_ID" | none | unknown | stale.
run_jobs_after() {
  [ "$HAVE_GH" = 1 ] || { echo unknown; return; }
  local add runs id sha v stale=0
  add=$(git log --diff-filter=A --format=%H -1 -- "$1")
  runs=$(gh run list --workflow="$2" --branch main --limit 10 --json databaseId,headSha -q '.[] | "\(.databaseId) \(.headSha)"' 2>/dev/null)
  [ -z "$runs" ] && { echo none; return; }
  while read -r id sha; do
    if [ -z "$add" ] || ! git cat-file -e "$sha^{commit}" 2>/dev/null || ! git merge-base --is-ancestor "$add" "$sha" 2>/dev/null; then stale=1; continue; fi
    v=$(gh run view "$id" --json jobs -q '.jobs[] | select(.name | test("'"$3"'")) | .conclusion' 2>/dev/null | sort -u | tr '\n' ' ')
    case "$v" in
      "") continue;;
      *failure*|*timed_out*) echo "failure $id"; return;;
      "success ") echo "success $id"; return;;
    esac
  done <<< "$runs"
  if [ "$stale" = 1 ]; then echo stale; else echo none; fi
}
# item ID "label" "PRs" "workflow" "files..." : pass only if PRs merged, files exist and the latest main run succeeded
wf_item() {
  local id="$1" label="$2" prs="$3" wf="$4" extra="$5"; shift 5
  local S R; MISSING=""; S=$(prs_state "$prs"); R=$(run_state "$wf")
  if ! have_files "$@" ".github/workflows/$wf"; then row "$id" pending "$label" "missing:$MISSING"
  elif [ "$S" != "PRs merged" ]; then row "$id" pending "$label" "$S"
  elif [ "$R" = success ]; then row "$id" pass "$label" "$extra; $wf latest main run: success"
  elif [ "$R" = failure ] || [ "$R" = cancelled ] || [ "$R" = timed_out ]; then row "$id" fail "$label" "$wf latest main run: $R"
  else row "$id" pending "$label" "$wf has no run on main yet ($R)"; fi
}

# R1 Load baselines (#656, PR 680): baseline.json must hold three runs and their median
MISSING=""; S=$(prs_state "680")
if ! have_files perf/baseline.json perf/LoadHarness.java perf/check_regression.py .github/workflows/perf-smoke.yml; then row R1 pending "Load baselines (#656, PR 680)" "missing:$MISSING"
elif [ "$S" != "PRs merged" ]; then row R1 pending "Load baselines (#656, PR 680)" "$S"
else
  MED=$(python3 - <<'PY'
# Recompute the median from the three runs and compare it with the recorded one; never trust the "median" key alone.
import json, statistics, subprocess, sys, tempfile
d = json.load(open("perf/baseline.json"))
runs, med = d.get("runs"), (d.get("median") or {}).get("operations")
if not (isinstance(runs, list) and len(runs) == 3 and isinstance(med, dict) and med):
    print("no: needs three runs and a median object"); sys.exit()
names = set(med)
if any(set(r.get("operations", {})) != names for r in runs):
    print("no: the runs do not all measure the operations of the median"); sys.exit()
errors = sum(r["operations"][n]["errors"] for r in runs for n in names)
if errors:
    print("no: %d errors in the recorded runs" % errors); sys.exit()
for n in names:
    for f in ("perSecond", "p50Ms", "p95Ms", "p99Ms"):
        want = statistics.median(r["operations"][n][f] for r in runs)
        if abs(med[n][f] - want) > 0.01 * max(abs(want), 1):
            print("no: median of %s %s is %s, recorded %s" % (n, f, want, med[n][f])); sys.exit()
if d.get("operations") != med:
    print("no: operations (read by check_regression.py) is not the median"); sys.exit()
# the median itself must pass the regression check as a run
with tempfile.NamedTemporaryFile("w", suffix=".json", delete=False) as t:
    json.dump({"threads": d["threads"], "operations": med}, t)
if subprocess.run([sys.executable, "perf/check_regression.py", t.name], capture_output=True).returncode != 0:
    print("no: the median does not pass perf/check_regression.py"); sys.exit()
tp = min(med[n]["perSecond"] for n in names)
print("ok: median of 3 runs recomputed (%d operations, 0 errors); rule.evaluate %s/s p95 %s ms; process.start %s/s p95 %s ms"
      % (len(names), med["rule.evaluate"]["perSecond"], med["rule.evaluate"]["p95Ms"],
         med["process.start"]["perSecond"], med["process.start"]["p95Ms"]))
PY
)
  if [ "${MED%%:*}" = ok ]; then
    R=$(run_state perf-smoke.yml)
    if [ "$R" = success ]; then row R1 pass "Load baselines (#656, PR 680)" "${MED#ok: }; perf-smoke.yml latest main run: success"
    elif [ "$R" = none ] || [ "$R" = unknown ]; then row R1 pending "Load baselines (#656, PR 680)" "${MED#ok: }; perf-smoke.yml has no run on main yet ($R)"
    else row R1 fail "Load baselines (#656, PR 680)" "perf-smoke.yml latest main run: $R"; fi
  else row R1 pending "Load baselines (#656, PR 680)" "baseline.json: ${MED#no: }"; fi
fi

# R2 Upgrade from 1.0.0 (#658, PR 683) with the legacy seal scope (PR 692)
wf_item R2 "Upgrade from 1.0.0 (#658, PRs 683, 692)" "683 692" upgrade-test.yml "PRs merged"

# R3 Backup and DR drill (#657, PR 690): RPO and RTO are read from the recorded report, never typed here
MISSING=""; S=$(prs_state "690")
FIG=$(python3 - <<'PY'
import glob, json, re
for f in ["dr-report.json", "deploy/dr/dr-report.json"] + glob.glob("docs/**/dr-report*.json", recursive=True):
    try:
        d = json.load(open(f)); print("RPO %s s, RTO %s s (%s)" % (d["rpoSeconds"], d["rtoSeconds"], f)); raise SystemExit
    except (OSError, KeyError, ValueError): pass
t = open("docs/DISASTER-RECOVERY.md").read()
m = re.search(r"RPO[^0-9\n]{0,20}([0-9.]+) ?s[^\n]{0,40}RTO[^0-9\n]{0,20}([0-9.]+) ?s", t)
if m: print("RPO %s s, RTO %s s (docs/DISASTER-RECOVERY.md)" % m.groups())
PY
)
if [ -z "$FIG" ]; then row R3 pending "Backup and DR drill (#657, PR 690)" "RPO and RTO not recorded in a report or in docs/DISASTER-RECOVERY.md; cannot verify"
else wf_item R3 "Backup and DR drill (#657, PR 690)" "690" dr-drill.yml "$FIG" deploy/dr/drill.sh docs/DISASTER-RECOVERY.md; fi

# R4 Metrics, alerts, dashboards (#659, PR 681)
wf_item R4 "Metrics, alerts, dashboards (#659, PR 681)" "681" observability.yml "PRs merged" docs/OBSERVABILITY.md deploy/observability/check.sh

# R5 HA soak, short CI mode (#655, PR 695) and deterministic timer re-lease (PR 698)
wf_item R5 "HA soak, CI mode (#655, PRs 695, 698)" "695 698" soak-nightly.yml "PRs merged" perf/soak

# R6 72-hour soak on pilot infrastructure
row R6 pending "72-hour soak on pilot infrastructure" "environment decided (D1, PD-154: Docker Compose on VMs, docs/PILOT-INSTALL-VM.md); the 72-hour run is still to do"

# R7 Runbook (#661, PR 697) and support policy (#662, PR 696): document existence, no workflow
MISSING=""; S=$(prs_state "697 696")
if ! have_files wiki/Operations-Runbook.md wiki/Support-and-Versioning-Policy.md; then row R7 pending "Runbook and support policy (#661, #662)" "$S; missing:$MISSING"
elif [ "$S" != "PRs merged" ]; then row R7 pending "Runbook and support policy (#661, #662)" "$S"
else row R7 pass "Runbook and support policy (#661, #662)" "PRs 697, 696 merged; files exist"; fi

# R8 Release gate: SBOM and signature (PR 677). Checks the merge, the files and the latest main run of release.yml
wf_item R8 "Release gate: SBOM and signature (#664)" "677" release.yml "PR 677 merged; scripts exist (the attestations themselves are verified by the release job)" tools/release/verify-release-attestations.sh tools/release/release-sbom.py

# R9 Penetration test, moved to 1.2 after the pilot (owner decision, 28 Nov)
row R9 deferred "Penetration test" "deferred by owner to 1.2, after the pilot (28 Nov)"

# R10 Tomcat CVE exception (owner decision D3, PD-156): extended to 2027-01-10; the expiry is read from .grype.yaml
LIMIT=2027-01-10
EXP=$(grep -E '^ *\{"vulnerability"' .grype.yaml 2>/dev/null | grep -oE 'expires [0-9]{4}-[0-9]{2}-[0-9]{2}' | head -1 | cut -d' ' -f2)
if [ -z "$EXP" ]; then row R10 pass "Tomcat CVE exception (D3)" "no exception in .grype.yaml"
else
  DAYS=$(python3 -c "import datetime,sys;print((datetime.date.fromisoformat(sys.argv[1])-datetime.date.today()).days)" "$EXP")
  if [ "$DAYS" -lt 0 ]; then row R10 fail "Tomcat CVE exception (D3)" "EXPIRED $EXP"
  elif [ "$EXP" \> "$LIMIT" ]; then row R10 pending "Tomcat CVE exception (D3)" "expires $EXP, later than the $LIMIT the owner approved"
  elif [ "$EXP" \< "$LIMIT" ]; then row R10 pending "Tomcat CVE exception (D3)" "expires $EXP; the owner extended it to $LIMIT, .grype.yaml not yet updated"
  else row R10 pass "Tomcat CVE exception (D3)" "extended to $EXP by the owner (PD-156); upgrade due before then (#653)"; fi
fi

# R11 DB application role must not own the tables (issue #700)
MISSING=""; S=$(prs_state "704")
if ! have_files examples/rule-and-process/src/test/java/io/github/dhluong90/bpm/examples/ruleandprocess/TwoRoleDatabaseIT.java deploy/postgres/app-role-grants.sql; then row R11 pending "DB app role does not own the tables (#700, PR 704)" "missing:$MISSING"
else row R11 "$([ "$S" = "PRs merged" ] && echo pass || echo pending)" "DB app role does not own the tables (#700, PR 704)" "$S; TwoRoleDatabaseIT and app-role-grants.sql exist"; fi

# R12 Secrets and key rotation: the page exists, its PRs are merged, and every link it makes to a file or anchor resolves
R12D=docs/SECRETS-AND-KEY-ROTATION.md; R12P="644 692 703 704"; MISSING=""
if ! have_files "$R12D" wiki/Operations-Runbook.md; then row R12 pending "Secrets and key rotation" "missing:$MISSING"
else
  BAD=$(python3 - <<'PY'
import re, os
doc = open("docs/SECRETS-AND-KEY-ROTATION.md").read()
bad = []
def slugs(path):
    out = set()
    for l in open(path, encoding="utf8"):
        m = re.match(r"#{1,6}\s+(.*)", l)
        if m:
            out.add(re.sub(r"[^\w\- ]", "", m.group(1).strip().lower()).replace(" ", "-"))
    return out
for target, anchor in re.findall(r"\]\(([^)#\s]+)(?:#([^)\s]*))?\)", doc):
    if target.startswith("http"): continue
    path = os.path.normpath(os.path.join("docs", target))
    if not os.path.exists(path): bad.append(target); continue
    if anchor and anchor not in slugs(path): bad.append(target + "#" + anchor)
print(" ".join(bad))
PY
)
  S=$(prs_state "$R12P")
  if [ -n "$BAD" ]; then row R12 pending "Secrets and key rotation" "broken links in $R12D: $BAD"
  elif [ "$S" != "PRs merged" ]; then row R12 pending "Secrets and key rotation" "$S"
  else row R12 pass "Secrets and key rotation" "$R12D; PRs $R12P merged; every link and anchor resolves"; fi
fi

# R13 Rollback of a bad release (#665): forward-only migrations, so the drill upgrades, tries the naive rollback and restores the backup
MISSING=""; LBL="Rollback of a bad release (#665)"
CHK=$(python3 - <<'PY'
import re
t = open("tools/upgrade-test/rollback_test.py").read()
ids = sorted(set(re.findall(r"RB-\d\d", t)))
doc = open("docs/DISASTER-RECOVERY.md").read()
sec = doc.split("## Roll back a bad release", 1)
missing = [i for i in ids if len(sec) < 2 or i not in sec[1]]
wf = open(".github/workflows/upgrade-test.yml").read()
if len(sec) < 2: print("no: docs/DISASTER-RECOVERY.md has no section \"Roll back a bad release\"")
elif missing: print("no: the section does not describe " + ", ".join(missing))
elif "run.sh --rollback" not in wf: print("no: upgrade-test.yml does not run the drill")
else: print("ok: rollback_test.py (%d checks, %s to %s) run by upgrade-test.yml, outcome documented" % (len(ids), ids[0], ids[-1]))
PY
)
if ! have_files tools/upgrade-test/rollback_test.py tools/upgrade-test/run.sh docs/DISASTER-RECOVERY.md .github/workflows/upgrade-test.yml; then row R13 pending "$LBL" "missing:$MISSING"
elif [ "${CHK%%:*}" != ok ]; then row R13 pending "$LBL" "${CHK#no: }"
else
  R=$(run_after tools/upgrade-test/rollback_test.py upgrade-test.yml)
  case "$R" in
    success) row R13 pass "$LBL" "${CHK#ok: }; upgrade-test.yml latest main run: success";;
    failure|cancelled|timed_out) row R13 fail "$LBL" "upgrade-test.yml latest main run: $R";;
    *) row R13 pending "$LBL" "${CHK#ok: }; no main run of upgrade-test.yml since the drill was added ($R)";;
  esac
fi

# R14 Multi-tenant isolation (#665): each named test must exist in its file; the new REST test spans rules, decisions, processes, tasks and incidents
MISSING=""; LBL="Multi-tenant isolation test result (#665)"
IT=examples/rule-and-process/src/test/java/io/github/dhluong90/bpm/examples/ruleandprocess
RP=rule-engine/rule-engine-postgres/src/test/java/io/github/dhluong90/bpm/rules/postgres
CHK=$(python3 - <<PY
import os
evidence = """
$IT/TenantIsolationRestIT.java::TR_TEN_01_rules_bank_b_cannot_read_evaluate_request_approve_or_retire_a_bank_a_rule_set
$IT/TenantIsolationRestIT.java::TR_TEN_01_decisions_bank_b_cannot_read_explain_replay_or_search_a_bank_a_decision
$IT/TenantIsolationRestIT.java::TR_TEN_01_processes_bank_b_cannot_read_cancel_or_correlate_into_a_bank_a_instance
$IT/TenantIsolationRestIT.java::TR_TEN_01_tasks_bank_b_cannot_list_read_claim_reassign_or_complete_a_bank_a_task
$IT/TenantIsolationRestIT.java::TR_TEN_01_incidents_bank_b_cannot_list_read_retry_or_resolve_a_bank_a_incident
$IT/TenantIsolationRestIT.java::TR_TEN_01_bank_a_cannot_see_bank_bs_rule_set_decision_or_definition
$IT/TenantIsolationRestIT.java::TR_TEN_01_a_tenant_header_naming_the_other_tenant_is_403_on_every_surface
$IT/TenantIsolationRestIT.java::TR_TEN_01_control_bank_a_reads_its_own_objects_so_an_empty_answer_for_bank_b_means_isolation
$IT/ProcessRestApiIT.java::TR_TEN_01_another_tenant_cannot_read_list_or_cancel_an_instance_and_nothing_is_written
$IT/TaskLifecycleIT.java::PRE_051_another_tenant_cannot_read_claim_unclaim_or_complete_a_task_and_nothing_is_written
$IT/TenantSwitchIsolationIT.java::PRE_038_after_a_switch_to_bank_b_the_bank_a_instance_is_404_and_nothing_is_written
$IT/TenantSwitchIsolationIT.java::RLE_018_after_a_switch_to_bank_b_the_bank_a_rule_set_is_404_and_nothing_is_written
$IT/EmbeddedEntryPointIsolationIT.java::TR_TEN_01_the_process_engine_claimed_the_entry_point_at_start_up_and_a_host_is_refused
$RP/RuleEnginePostgresIT.java::TR_TEN_01_another_tenant_neither_sees_nor_evaluates_the_rule_set
$RP/RuleEnginePostgresIT.java::RLE_016_a_version_of_another_tenant_is_404_version_not_found
$RP/EffectiveDatesAndReplayPostgresIT.java::RLE_008_replay_of_another_tenants_decision_is_not_found_and_writes_nothing
bpm-host-metadata/src/test/java/io/github/dhluong90/bpm/host/autoconfigure/TenantSwitchingTest.java::
cockpit/web/src/app/tenant/tenantFetch.test.ts::CKP_022_a_selected_tenant_is_sent_as_x_tenant_id_and_none_sends_no_header
cockpit/web/src/app/tenant/tenantFetch.test.ts::CKP_022_tenant_switcher_allowed_tenants_only_a_refusal_is_reported_with_its_reference
""".split()
bad = []
for e in evidence:
    path, name = e.split("::")
    try: ok = name in open(path).read()
    except OSError: ok = False
    if not ok: bad.append(os.path.basename(path) + (("::" + name) if name else ""))
if bad: print("no: not found: " + ", ".join(bad))
else: print("ok: %d named tests found in %d files (rules, decisions, processes, tasks, incidents, tenant switch, cockpit)" % (len(evidence), len({e.split('::')[0] for e in evidence})))
PY
)
# The file existing is not enough: ci.yml must run it. The step that runs the Spring Boot 4.x tests must be an
# unrestricted `verify` (no -pl, -Dit.test, -Dtest, -DskipITs, -DskipTests, -Dgroups), and the poms must put the
# module that holds the test in the reactor and not skip its integration tests.
if [ "${CHK%%:*}" = ok ]; then
  WIRE=$(python3 - <<'WIREPY'
import re
ci = open(".github/workflows/ci.yml").read()
m = re.search(r"- name: Build, unit and ArchUnit tests, Testcontainers integration tests[^\n]*\n(?:[ ]+if:[^\n]*\n)?[ ]+run:[ ]*([^\n]*)", ci)
if not m: print("no: ci.yml has no step that runs the Spring Boot 4.x tests"); raise SystemExit
cmd = m.group(1)
if not re.search(r"\bverify\b", cmd) or re.search(r"-pl\b|-Dit\.test|-Dtest\b|-DskipITs|-DskipTests|-Dgroups|failsafe\.skip|-Dit\.skip", cmd):
    print("no: the ci.yml verify step is restricted (" + cmd.strip() + "), so TenantIsolationRestIT may not run"); raise SystemExit
root = open("pom.xml").read(); ex = open("examples/pom.xml").read(); mod = open("examples/rule-and-process/pom.xml").read()
if "<module>examples</module>" not in root or "<module>rule-and-process</module>" not in ex:
    print("no: the module of TenantIsolationRestIT is not in the reactor that ci.yml verifies"); raise SystemExit
if re.search(r"skipITs|failsafe\.skip|<skip>true", mod):
    print("no: examples/rule-and-process/pom.xml skips integration tests"); raise SystemExit
print("ok: ci.yml runs an unrestricted mvn verify over a reactor that contains the test")
WIREPY
)
  case "$WIRE" in ok:*) CHK="$CHK; ${WIRE#ok: }";; *) CHK="$WIRE";; esac
fi
if [ "${CHK%%:*}" != ok ]; then row R14 pending "$LBL" "${CHK#no: }"
else
  # The isolation tests run in the Java matrix legs (job "verify"), so judge those jobs and not the whole run, whose
  # conclusion also carries the nightly-only benchmark job.
  R=$(run_jobs_after $IT/TenantIsolationRestIT.java ci.yml '^Java ')
  case "$R" in
    success*) row R14 pass "$LBL" "${CHK#ok: }; ci.yml Java matrix legs, main run ${R#success }: success";;
    failure*) row R14 fail "$LBL" "ci.yml Java matrix leg failed, main run ${R#failure }";;
    *) row R14 pending "$LBL" "${CHK#ok: }; no completed Java matrix legs on a main run of ci.yml since the test was added ($R)";;
  esac
fi

# R15 Audit and retention configuration: documented; D2 (PD-155): the pilot keeps all history, history.retention comes in 1.2
if have_files docs/AUDIT-AND-RETENTION.md; then row R15 pass "Audit and retention configuration" "docs/AUDIT-AND-RETENTION.md; pilot keeps all history, history.retention built in 1.2 (D2)"
else row R15 pending "Audit and retention configuration" "missing:$MISSING"; fi

# Owner decisions that are not an item above (D3 is R10 and is not counted twice)
row D1 pass "Pilot infrastructure (D1)" "Docker Compose on VMs (PD-154); Helm later; docs/PILOT-INSTALL-VM.md"
row D2 pass "SLA, LTS and retention in the policy (D2)" "owner set the pilot figures (PD-155); see docs/PILOT-INSTALL-VM.md"

# Sign-off: the doc's sign-off table must have a name and a date
SIGNED=$(python3 - <<'PY'
import re
t = open("docs/PRODUCTION-READINESS.md").read()
m = re.search(r"\|\s*Product owner\s*\|([^|]*)\|([^|]*)\|", t)
print("yes" if m and m.group(1).strip() and m.group(2).strip() else "no")
PY
)

printf '%-5s | %-8s | %-46s | %s\n' ID STATUS ITEM EVIDENCE
printf '%s\n' "------+----------+------------------------------------------------+---------"
printf '%s' "$ROWS"
echo
echo "pass: $NPASS  pending: $NPEND  decision: $NDEC  fail: $NFAIL  deferred: $NDEF  (D3 is R10)"
echo "product owner sign-off recorded: $SIGNED"
if [ $((NPEND+NDEC+NFAIL)) -gt 0 ] || [ "$SIGNED" != yes ]; then
  echo "gate: NOT READY"; [ "$STRICT" = 1 ] && exit 1; exit 0
fi
echo "gate: ready"
exit 0
