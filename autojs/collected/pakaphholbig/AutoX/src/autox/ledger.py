"""Append-only run ledger + best record (AX spec Section 6.3).

Both live in the control-plane state_dir, run-id-keyed, outside any
agent-reachable repo. Git stores the *diff*; the ledger stores the *score* as
structured, queryable, tamper-evident data. `best` is the authoritative
best-so-far pointer and is advanced only by the acceptance rule.
"""
import json
import time
from pathlib import Path

# One row per scored submission.
LEDGER_FIELDS = (
    "sub_id", "ts", "commit_sha", "parent_sha",
    "score", "verdict", "is_best", "note",
)


class Ledger:
    def __init__(self, state_dir, run_id):
        self.run_id = run_id
        self.dir = Path(state_dir) / run_id
        self.dir.mkdir(parents=True, exist_ok=True)
        self.ledger_path = self.dir / "ledger.jsonl"
        self.best_path = self.dir / "best.json"

    def append(self, *, sub_id, verdict, score=None, commit_sha=None,
               parent_sha=None, is_best=False, note="") -> dict:
        row = {
            "sub_id": sub_id,
            "ts": time.time(),
            "commit_sha": commit_sha,
            "parent_sha": parent_sha,
            "score": score,
            "verdict": verdict,
            "is_best": is_best,
            "note": note,
        }
        with open(self.ledger_path, "a") as f:
            f.write(json.dumps(row) + "\n")
        return row

    def rows(self) -> list:
        if not self.ledger_path.exists():
            return []
        return [
            json.loads(line)
            for line in self.ledger_path.read_text().splitlines()
            if line.strip()
        ]

    def best(self) -> dict | None:
        if self.best_path.exists():
            return json.loads(self.best_path.read_text())
        return None

    def set_best(self, *, commit_sha, score, sub_id) -> dict:
        rec = {"commit_sha": commit_sha, "score": score, "sub_id": sub_id}
        self.best_path.write_text(json.dumps(rec))
        return rec
