import subprocess

from autox import control, gitutil
from autox.ledger import Ledger
from autox.ratchet import improves
from autox.runner import RunResult


def test_improves_rule():
    assert improves(3.0, None, "min", 0.0005)         # first valid score accepts
    assert improves(2.999, 3.0, "min", 0.0005)
    assert not improves(2.9997, 3.0, "min", 0.0005)   # within epsilon
    assert not improves(3.0, 3.0, "min", 0.0005)      # tie
    assert not improves(3.1, 3.0, "min", 0.0005)      # worse
    assert improves(3.1, 3.0, "max", 0.0005)          # max is symmetric
    assert not improves(3.0, 3.0, "max", 0.0005)


def _project(tmp_path):
    canon = tmp_path / "canonical"
    canon.mkdir()
    (canon / "train.py").write_text("V = 0\n")
    (canon / "model.py").write_text("ARCH = 1\n")
    (canon / "eval.py").write_text("# protected\n")
    (canon / ".gitignore").write_text("out/\n")
    gitutil.init_canonical(canon)
    gitutil.commit_all(canon, "seed")
    wt = tmp_path / "worktree"
    gitutil.export_worktree(canon, wt)
    return canon, wt


def test_ratchet_keeps_only_real_improvements(tmp_path, make_cfg):
    canon, wt = _project(tmp_path)
    ledger = Ledger(tmp_path / "state", run_id="r1")
    scores = iter([3.0, 3.5, 2.9994, 2.9994, 2.5])   # acc, rej, acc, rej(tie), acc
    cp = control.ControlPlane(
        make_cfg(), canonical=canon, worktree=wt, ledger=ledger,
        workdir=tmp_path / "work", train_path="x", val_path="y",
        evaluator=lambda: RunResult(True, score=next(scores)),
    )

    verdicts, head_after = [], []
    for i in range(1, 6):
        (wt / "train.py").write_text(f"V = {i}\n")
        verdicts.append(cp.step({"note": f"try {i}"})["verdict"])
        head_after.append(gitutil.rev_parse(canon))

    assert verdicts == ["accept", "reject", "accept", "reject", "accept"]
    # incumbent held over rejects; advances only on accepts (3 distinct heads)
    assert head_after[0] == head_after[1]
    assert head_after[2] == head_after[3]
    assert len(set(head_after)) == 3
    # best is the argmax (min) over the ledger, not "whatever HEAD points at"
    assert ledger.best()["score"] == 2.5
    rows = ledger.rows()
    assert [r["verdict"] for r in rows] == \
        ["accept", "reject", "accept", "reject", "accept"]
    assert [r["is_best"] for r in rows] == [True, False, True, False, True]


def test_commit_binds_to_scored_tree(tmp_path, make_cfg):
    # The candidate tree is frozen at gate time. Even if the agent swaps the
    # worktree DURING scoring, the committed content is the tree that was scored
    # — not whatever the live worktree holds at commit time (TOCTOU closed).
    canon, wt = _project(tmp_path)
    ledger = Ledger(tmp_path / "state", run_id="toctou")

    def racing_evaluator():
        (wt / "train.py").write_text("V = 999\n")   # swap after the gate froze it
        return RunResult(True, score=1.0)

    cp = control.ControlPlane(
        make_cfg(), canonical=canon, worktree=wt, ledger=ledger,
        workdir=tmp_path / "work", train_path="x", val_path="y",
        evaluator=racing_evaluator,
    )
    (wt / "train.py").write_text("V = 42\n")         # the candidate that got scored
    assert cp.step({"note": "swap"})["verdict"] == "accept"
    committed = subprocess.run(["git", "show", "HEAD:train.py"], cwd=canon,
                               capture_output=True, text=True).stdout
    assert "V = 42" in committed and "999" not in committed


def test_bit_feedback_hides_scalar(tmp_path, make_cfg):
    canon, wt = _project(tmp_path)
    ledger = Ledger(tmp_path / "state", run_id="r2")
    cp = control.ControlPlane(
        make_cfg(feedback="bit"), canonical=canon, worktree=wt, ledger=ledger,
        workdir=tmp_path / "work", train_path="x", val_path="y",
        evaluator=lambda: RunResult(True, score=2.0),
    )
    (wt / "train.py").write_text("V = 1\n")
    out = cp.step({"note": "x"})
    assert out["verdict"] == "accept" and "score" not in out
    # ...but the true score is still recorded control-side in the ledger
    assert ledger.rows()[0]["score"] == 2.0
