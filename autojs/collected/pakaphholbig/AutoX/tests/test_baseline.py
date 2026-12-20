"""Seed-baseline regression (AX Section 9).

Scoring the untouched seed at run start gives the ratchet a floor: the first
submission must actually beat the seed, and a regression from it is rejected
rather than auto-accepted. Uses a fast torch-free fake eval whose score is just
the value of `V` in train.py, so the real two-phase runner is exercised in a
moment.
"""
from autox import control, gitutil
from autox.ledger import Ledger

EVAL = '''
import sys, pathlib
def run(workspace, train_data):
    sys.path.insert(0, str(workspace)); import train
    out = pathlib.Path(workspace) / "out" / "model.safetensors"
    out.parent.mkdir(parents=True, exist_ok=True)
    out.write_text(str(train.V))
    return str(out)
def score(artifact, val_data):
    return float(pathlib.Path(artifact).read_text())
'''


def _project(tmp_path, seed_v):
    canon = tmp_path / "canonical"
    canon.mkdir()
    (canon / "eval.py").write_text(EVAL)
    (canon / "train.py").write_text(f"V = {seed_v}\n")
    (canon / ".gitignore").write_text("out/\n__pycache__/\n")
    gitutil.init_canonical(canon)
    gitutil.commit_all(canon, "seed")
    wt = tmp_path / "worktree"
    gitutil.export_worktree(canon, wt)
    data = tmp_path / "data"
    data.mkdir()
    for n in ("train", "val", "test"):
        (data / f"{n}.bin").write_bytes(b"x")
    return canon, wt, data


def _cp(tmp_path, make_cfg, seed_v):
    canon, wt, data = _project(tmp_path, seed_v)
    ledger = Ledger(tmp_path / "state", run_id="base")
    cp = control.ControlPlane(
        make_cfg(), canonical=canon, worktree=wt, ledger=ledger,
        workdir=tmp_path / "work", train_path=data / "train.bin",
        val_path=data / "val.bin", test_path=data / "test.bin",
    )
    return cp, wt, ledger


def test_baseline_sets_best_to_seed_score(tmp_path, make_cfg):
    cp, _, ledger = _cp(tmp_path, make_cfg, seed_v=5)
    r = cp.score_baseline()
    assert r.ok and r.score == 5.0
    assert ledger.best() == {"commit_sha": cp.incumbent, "score": 5.0, "sub_id": "seed"}


def test_first_submission_must_beat_seed(tmp_path, make_cfg):
    cp, wt, ledger = _cp(tmp_path, make_cfg, seed_v=5)   # min: lower V is better
    assert cp.score_baseline().ok

    (wt / "train.py").write_text("V = 7\n")              # worse than the seed
    assert cp.step({"note": "regress"})["verdict"] == "reject"
    assert ledger.best()["score"] == 5.0                # floor held, nothing committed

    (wt / "train.py").write_text("V = 3\n")             # actually better
    assert cp.step({"note": "improve"})["verdict"] == "accept"
    assert ledger.best()["score"] == 3.0
