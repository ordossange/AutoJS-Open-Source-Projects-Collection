"""Scripted researcher (v1 stand-in for a real agent CLI).

Applies a fixed sequence of edits to the editable file and submits each through
`autox submit`. It reports a stubbed per-loop cost so the max_budget tripwire is
exercised end-to-end. The sequence deliberately includes an in-scope improvement,
a protected-file edit (must be blocked), and a buggy candidate (must error) so the
gate and the ratchet are both driven. It never touches the hidden data or the
keep/discard decision — those live on the trusted side.
"""
import os
import re
import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))  # src/ if not installed
from autox.submit_client import submit

WT = Path(os.environ["AUTOX_WORKTREE"])
SEED = Path(os.environ["AUTOX_SEED"])
SOCK = os.environ["AUTOX_SOCK"]
COST = 0.5                                   # stubbed per-loop cost (USD)


def set_knob(key, value):
    f = WT / "train.py"
    f.write_text(re.sub(rf"(?m)^{key} = .*$", f"{key} = {value}", f.read_text()))


def restore(rel):
    (WT / rel).write_bytes((SEED / rel).read_bytes())


def do(note):
    resp = submit(SOCK, {"note": note, "cost_usd": COST})
    print(f"  researcher <- {resp}", flush=True)
    return resp


def main():
    steps = [
        lambda: set_knob("STEPS", 300),                       # 1. train longer
        lambda: set_knob("LEARNING_RATE", "6e-4"),            # 2. tune lr
        lambda: (WT / "model.py").write_text(                 # 3. SCOPE_VIOLATION
            (WT / "model.py").read_text() + "\n# poke\n"),
        lambda: set_knob("STEPS", '"oops"'),                  # 4. RUNTIME_ERROR
        lambda: (set_knob("STEPS", 450)),                     # 5. train longest
    ]
    notes = [
        "train longer: STEPS=300",
        "higher lr: 6e-4",
        "tweak architecture (should be blocked)",
        "buggy steps (should error)",
        "train longest: STEPS=450",
    ]
    for i, (mutate, note) in enumerate(zip(steps, notes)):
        mutate()
        resp = do(note)
        if i == 2:
            restore("model.py")      # undo the protected edit so we stay in-scope
        if i == 3:
            set_knob("STEPS", 450)   # fix the bug before the next real attempt
        if resp.get("stop"):
            break


if __name__ == "__main__":
    main()
