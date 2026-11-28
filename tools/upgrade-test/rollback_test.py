#!/usr/bin/env python3
"""Rollback drill: a bad release is backed out to the previous release (#665, R13).

  python3 tools/upgrade-test/rollback_test.py --old-jar OLD.jar --new-jar NEW.jar [--logs DIR]

OLD.jar is the previous release (v1.0.0), NEW.jar the build under test, both the example host
examples/rule-and-process (tools/upgrade-test/run.sh --rollback builds them). The migrations are forward-only, so the
supported way back is the one in docs/DISASTER-RECOVERY.md: restore the backup taken before the upgrade. The drill

  1. seeds the previous release's database, as upgrade_test.py does, and takes a backup with pg_dump -Fc;
  2. upgrades to the build under test, which runs the new migrations, and lets it write some new work;
  3. tries the naive rollback: the previous release's host on the upgraded database. It must not damage anything:
     either it refuses to start (the expected, fail-closed answer) or every row stays as it was;
  4. restores the backup into a fresh database and starts the previous release on it;
  5. asserts the restored data is exactly the pre-upgrade data (every audit and decision row, the migration history
     without the new versions), is readable through the API, and that the in-flight work completes (tasks,
     messages, timers, a pending approval). The work done on the build under test after the backup is gone, as designed.

Standard library only; needs Docker, Java 21 or later and python 3.9 or later. It stops only what it started.
Exit code 0 when every check passes, 1 when a check fails, 2 when the setup fails.
"""
import argparse
import os
import signal
import subprocess
import sys
import time
import urllib.error
import urllib.request

import upgrade_test as ut
from upgrade_test import PROCESSES, RULES, ROW_QUERIES, Run, Setup


class Rollback(Run):
    def dump(self, path):
        with open(path, "wb") as out:
            r = subprocess.run(["docker", "exec", self.container, "pg_dump", "-U", "horus", "-Fc", "horus"], stdout=out,
                               stderr=subprocess.PIPE)
        if r.returncode != 0:
            raise Setup(f"pg_dump failed: {r.stderr.decode()[:300]}")

    def restore(self, path):
        admin = ["docker", "exec", self.container, "psql", "-U", "horus", "-d", "postgres", "-v", "ON_ERROR_STOP=1", "-c"]
        self.sh(*admin, "DROP DATABASE horus WITH (FORCE)")
        self.sh(*admin, "CREATE DATABASE horus")
        with open(path, "rb") as dump:
            r = subprocess.run(["docker", "exec", "-i", self.container, "pg_restore", "-U", "horus", "-d", "horus",
                                "--no-owner", "--exit-on-error"], stdin=dump, capture_output=True)
        if r.returncode != 0:
            raise Setup(f"pg_restore failed: {r.stderr.decode()[:300]}")

    def try_host(self, jar, label, seconds=90, while_up=None):
        """Start a host and report 'refused' (exit code and the log's reason) or 'started'; while it is up, run while_up().
        Stops it again."""
        env = dict(os.environ, SPRING_PROFILES_ACTIVE="dev", HORUS_DEMO_PASSWORD=ut.PASSWORD, HORUS_DB_PASSWORD=ut.DB_PASSWORD,
                   HORUS_DB_URL=f"jdbc:postgresql://127.0.0.1:{self.pg_port}/horus", PORT=str(self.http_port))
        log_path = self.logs / f"host-{label}.log"
        proc = subprocess.Popen(["java", "-jar", str(jar)], env=env, stdout=open(log_path, "wb"), stderr=subprocess.STDOUT)
        deadline = time.time() + seconds
        try:
            while time.time() < deadline:
                if proc.poll() is not None:
                    reasons = [l.strip() for l in log_path.read_text(errors="replace").splitlines()
                               if "FlywayValidateException" in l or "Detected applied migration" in l or "Validate failed" in l]
                    return "refused", f"exit {proc.returncode}: {(reasons or ['see the log'])[0][:220]}"
                try:
                    with urllib.request.urlopen(f"http://127.0.0.1:{self.http_port}/actuator/health", timeout=2) as r:
                        if b"UP" in r.read():
                            if while_up:
                                while_up()
                            return "started", "healthy"
                except (urllib.error.URLError, ConnectionError, OSError):
                    pass
                time.sleep(1)
            return "timeout", f"neither healthy nor exited in {seconds} s"
        finally:
            if proc.poll() is None:
                proc.send_signal(signal.SIGTERM)
                try:
                    proc.wait(timeout=60)
                except subprocess.TimeoutExpired:
                    proc.kill()
                    proc.wait()

    def naive_reads(self, upgraded):
        """The previous release serving the upgraded database: reads of old and new rows, then two writes as a probe."""
        bad = []
        try:
            self.ok("lan", "GET", f"{RULES}/rule-sets/upg-fee/versions/1")
            for did, *_ in self.state["decisions"]:
                self.ok("minh", "GET", f"{RULES}/decisions/{did}")
            for did in [k for k in upgraded["rle_decision"] if k not in {d[0] for d in self.state["decisions"]}][:5]:
                self.ok("minh", "GET", f"{RULES}/decisions/{did}")
            self.ok("an", "GET", f"{PROCESSES}/tasks/{self.state['tasks'][0]['task']}")
        except Setup as e:
            bad.append(str(e)[:200])
        self.reads_ok, self.reads_detail = not bad, "; ".join(bad)
        mid = self.snapshot()  # before any write of the probe
        self.mid_damaged = [(t, k) for t in ROW_QUERIES for k, v in upgraded[t].items() if mid[t].get(k) != v]
        # probe writes; what they do is printed, and the seal invariant is asserted
        st, js, _ = self.api("tuan", "POST", f"{RULES}/decisions/upg-fee:evaluate", {"inputs": {"tier": "GOLD"}})
        print(f"  probe: evaluate on the upgraded database by the previous release answered {st}")
        try:
            self.approve(3, self.state["v3_requested"], "naive rollback probe")
            print("  probe: approving the pending version answered 200")
        except Setup as e:
            print(f"  probe: approving the pending version was refused: {str(e)[:160]}")
        seals = self.sql("SELECT id, approval_seal FROM rle_version WHERE approved_at IS NOT NULL")
        missing = [r[0] for r in seals if len(r) < 2 or not r[1]]
        print(f"  probe: approved versions without a seal afterwards: {len(missing)}")
        self.seal_after_write_ok, self.seal_detail = not missing, f"no seal on {missing}"

    # ---- checks -------------------------------------------------------------------------------------------------

    def run(self):
        dump = self.logs / "before-upgrade.dump"
        try:
            print(f"PostgreSQL on {self.pg_port}, host on {self.http_port}, logs in {self.logs}")
            self.start_postgres()
            print(f"Starting the previous release ({self.old_jar.name}) and seeding")
            self.start_host(self.old_jar, "old")
            self.seed()
            self.seed_timers()
            before = self.snapshot()
            print(f"Seeded: {len(before['rle_version'])} rule set versions, {len(before['rle_decision'])} decisions, "
                  f"{len(before['instances'])} instances, {len(before['pre_history'])} history rows")
            self.stop_host()
            self.dump(dump)
            print(f"Backup taken: {dump.stat().st_size} bytes")

            print(f"Upgrading to the build under test ({self.new_jar.name})")
            self.start_host(self.new_jar, "new")
            for tier in ("GOLD", "SILVER", "BRONZE"):
                self.ok("tuan", "POST", f"{RULES}/decisions/upg-fee:evaluate", {"inputs": {"tier": tier}})
            self.ok("tuan", "POST", "/api/cards/applications", {"applicationId": "UPG-AFTER-BACKUP", "customerId": "C-002"})
            self.stop_host()
            upgraded = self.snapshot()
            print(f"Upgraded database: {len(upgraded['rle_decision'])} decisions, Flyway {upgraded['flyway']}")

            print("\nNaive rollback: the previous release on the upgraded database")
            self.reads_ok, self.reads_detail, self.mid_damaged = None, "", []
            outcome, detail = self.try_host(self.old_jar, "old-on-upgraded", while_up=lambda: self.naive_reads(upgraded))
            print(f"  outcome: {outcome} ({detail})")
            after_naive = self.snapshot()
            damaged = self.mid_damaged if outcome == "started" else \
                [(t, k) for t in ROW_QUERIES for k, v in upgraded[t].items() if after_naive[t].get(k) != v]
            self.check("RB-01 the previous release on the upgraded database either refuses to start or leaves every row as it was",
                       outcome in ("refused", "started") and not damaged, f"{outcome} {detail}; changed {damaged[:3]}")
            if outcome == "started":
                self.check("RB-01 if it starts, it reads the old and the new data without error", self.reads_ok, self.reads_detail)
                self.check("RB-01 a write by it never leaves an approved version without its seal", self.seal_after_write_ok,
                           self.seal_detail)
            self.check("RB-01 the upgraded migration history is untouched by the attempt",
                       after_naive["flyway"] == upgraded["flyway"], str(after_naive["flyway"]))
            self.naive_outcome = (outcome, detail)

            print("\nRestore the backup and start the previous release")
            self.restore(dump)
            restored = self.snapshot()
            for t in ROW_QUERIES:
                self.check(f"RB-02 {t}: the {len(before[t])} rows are exactly those of the backup, no extra row",
                           restored[t] == before[t], f"{len(restored[t])} rows vs {len(before[t])}")
            for t in ("instances", "tasks"):
                self.check(f"RB-02 {t}: identical to the backup", restored[t] == before[t])
            self.check("RB-02 the migration history is the previous release's: the new versions are gone",
                       restored["flyway"] == before["flyway"], str(restored["flyway"]))
            self.check("RB-02 the work written after the backup is gone, as designed (no decision, no UPG-AFTER-BACKUP)",
                       len(restored["rle_decision"]) == len(before["rle_decision"])
                       and not self.sql("SELECT 1 FROM card_application WHERE application_id = 'UPG-AFTER-BACKUP'"))
            self.start_host(self.old_jar, "old-restored")
            self.verify_restored(before)
        except Setup as e:
            print(f"SETUP FAILED: {e}", file=sys.stderr)
            return 2
        finally:
            self.stop_host()
            subprocess.run(["docker", "rm", "-f", "-v", self.container], capture_output=True)
            dump.unlink(missing_ok=True)
        failed = [c for c in self.checks if not c[1]]
        print(f"\n{len(self.checks) - len(failed)} of {len(self.checks)} checks passed")
        for name, _, detail in failed:
            print(f"FAILED {name}: {detail}")
        return 1 if failed else 0

    def verify_restored(self, before):
        s = self.state
        print("\nThe restored data is readable and the work continues")
        vs = self.ok("lan", "GET", f"{RULES}/rule-sets/upg-fee/versions/1")
        self.check("RB-03 version 1 reads with its approver and hash", vs["approvedBy"] == "minh" and len(vs["canonicalHash"]) == 64,
                   str(vs)[:200])
        bad = []
        for did, version, outcome, matched, outputs in s["decisions"]:
            logged = self.ok("minh", "GET", f"{RULES}/decisions/{did}")
            if not (logged["outputs"] == outputs and logged["version"] == version and logged["outcome"] == "OK"):
                bad.append((did, logged.get("outputs"), outputs))
        self.check(f"RB-03 all {len(s['decisions'])} logged decisions read back with the outputs they had", not bad, str(bad[:2]))
        d = self.ok("tuan", "POST", f"{RULES}/decisions/upg-fee:evaluate", {"inputs": {"tier": "SILVER"}})
        self.check("RB-03 the version in force serves a new decision", d["version"] == 2 and d["outputs"]["fee"]["amount"] == 35000,
                   str(d))
        self.approve(3, s["v3_requested"], "after the rollback")
        d = self.ok("tuan", "POST", f"{RULES}/decisions/upg-fee:evaluate", {"inputs": {"tier": "SILVER"}})
        self.check("RB-04 the approval that was pending at the backup completes and version 3 is served",
                   d["version"] == 3 and d["outputs"]["fee"]["amount"] == 40000, str(d))
        for i, t in enumerate(s["tasks"]):
            view = self.ok("an", "GET", f"{PROCESSES}/tasks/{t['task']}")
            if i > 0:
                view = self.ok("an", "POST", f"{PROCESSES}/tasks/{t['task']}:claim",
                               headers={"If-Match": f'"{view["lockVersion"]}"', "Idempotency-Key": f"rb-claim-{i}"})
            res = self.ok("an", "POST", f"{PROCESSES}/tasks/{t['task']}:complete", {"result": {"approved": True}},
                          headers={"If-Match": f'"{view["lockVersion"]}"', "Idempotency-Key": f"rb-complete-{i}"})
            decided = self.sql(f"SELECT status FROM card_application WHERE application_id = '{t['app']}'")
            self.check(f"RB-05 task {i}: completes and the application is APPROVED",
                       res["status"] == "COMPLETED" and decided == [["APPROVED"]], f"{res['status']} {decided}")
        for o in s["orders"]:
            res = self.ok("hung", "POST", f"{PROCESSES}/messages:correlate",
                          {"messageName": "payment-received", "correlationKey": o["order"], "payload": {"reference": "TT-1"}},
                          headers={"Idempotency-Key": f"rb-msg-{o['order']}"})
            inst = self.ok("tuan", "GET", f"{PROCESSES}/instances/{o['instance']}")
            self.check(f"RB-06 {o['order']}: the message is delivered and the instance completes",
                       res["outcome"] == "DELIVERED" and inst["status"] == "COMPLETED", f"{res} {inst['status']}")
        deadline = time.time() + 240
        pending = list(s["timers"])
        while pending and time.time() < deadline:
            pending = [i for i in pending if self.ok("tuan", "GET", f"{PROCESSES}/instances/{i}")["status"] != "COMPLETED"]
            if pending:
                time.sleep(3)
        self.check("RB-07 the timers pending at the backup fire and their instances complete", not pending, str(pending))
        end = self.snapshot()
        for t in ("rle_version_history", "pre_history", "rle_decision", "pre_definition_history"):
            self.check(f"RB-08 {t}: the {len(before[t])} rows of the backup are unchanged and the trail only grew",
                       all(end[t].get(k) == v for k, v in before[t].items()) and len(end[t]) >= len(before[t]))
        incomplete = self.sql("SELECT count(*) FROM pre_instance WHERE business_key LIKE 'UPG-%' AND status <> 'COMPLETED'")[0][0]
        self.check("RB-08 every seeded instance ends COMPLETED", incomplete == "0", incomplete)


def main():
    ap = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    ap.add_argument("--old-jar", required=True)
    ap.add_argument("--new-jar", required=True)
    ap.add_argument("--logs")
    return Rollback(ap.parse_args()).run()


if __name__ == "__main__":
    sys.exit(main())
