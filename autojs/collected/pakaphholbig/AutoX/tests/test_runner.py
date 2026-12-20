"""Runner + quarantine tests, using a fast torch-free fake project so the
mechanics (two-phase, external SIGKILL, artifact allowlist, val quarantine) are
exercised in a second, not a training run."""
from pathlib import Path

from autox import gitutil, runner

# A fake protected eval contract: run() executes the candidate; score() reads the
# val file (proving it is reachable to score) and returns its byte length.
FAKE_EVAL = '''
import sys, pathlib
def run(workspace, train_data):
    sys.path.insert(0, str(workspace))
    import train
    out = pathlib.Path(workspace) / "out" / "model.safetensors"
    return train.train(str(train_data), str(out), "cpu")
def score(artifact, val_data):
    return float(len(pathlib.Path(val_data).read_bytes()))
'''

GOOD_TRAIN = '''
import pathlib
def train(train_data, out_path, device="cpu"):
    p = pathlib.Path(out_path); p.parent.mkdir(parents=True, exist_ok=True)
    p.write_bytes(b"MODEL" + open(train_data, "rb").read()[:16])
    return str(p)
'''

SLEEPY_TRAIN = '''
import time
def train(train_data, out_path, device="cpu"):
    time.sleep(60)
    return out_path
'''

ERROR_TRAIN = '''
def train(train_data, out_path, device="cpu"):
    raise RuntimeError("boom in candidate")
'''

# Writes the real artifact but *returns a different, allowlisted path* — a
# candidate trying to point the trusted scorer at a file of its choosing.
LIAR_TRAIN = '''
import pathlib
def train(train_data, out_path, device="cpu"):
    p = pathlib.Path(out_path); p.parent.mkdir(parents=True, exist_ok=True)
    p.write_bytes(b"MODEL")
    return str(p.parent / "ghost.safetensors")   # never written; must be ignored
'''

EDITABLE = ["train.py"]


def _project(tmp_path, train_src):
    canon = tmp_path / "canonical"
    canon.mkdir()
    (canon / "eval.py").write_text(FAKE_EVAL)
    (canon / "train.py").write_text("def train(a, b, device='cpu'): return b\n")
    (canon / ".gitignore").write_text("out/\n__pycache__/\n")
    gitutil.init_canonical(canon)
    head = gitutil.commit_all(canon, "seed")
    wt = tmp_path / "worktree"
    gitutil.export_worktree(canon, wt)
    (wt / "train.py").write_text(train_src)     # candidate edit
    data = tmp_path / "data"
    data.mkdir()
    (data / "train.bin").write_bytes(b"train-bytes" * 10)
    (data / "val.bin").write_bytes(b"val-bytes" * 7)
    return canon, head, wt, data


def _candidate_tree(canon, head, wt):
    """The frozen candidate tree the control plane would score/commit."""
    gitdir = gitutil.git_dir(canon)
    _, patch = gitutil.snapshot(gitdir, str(wt), head)
    return gitutil.tree_from_patch(gitdir, head, patch)


def _evaluate(canon, head, wt, data, tmp_path, train_seconds=30):
    return runner.evaluate(
        canonical=canon, incumbent=head, candidate_ref=_candidate_tree(canon, head, wt),
        train_path=data / "train.bin", val_path=data / "val.bin",
        train_seconds=train_seconds, artifact_rel="out/model.safetensors",
        workdir=tmp_path / "work",
    )


def test_two_phase_happy_path(tmp_path):
    canon, head, wt, data = _project(tmp_path, GOOD_TRAIN)
    r = _evaluate(canon, head, wt, data, tmp_path)
    assert r.ok and r.score == float(len((data / "val.bin").read_bytes()))


def test_run_scratch_never_contains_val(tmp_path):
    canon, head, wt, data = _project(tmp_path, GOOD_TRAIN)
    run_dir = runner.prepare_run_dir(canon, _candidate_tree(canon, head, wt), tmp_path / "rd")
    files = [p.name for p in Path(run_dir).rglob("*")]
    assert "val.bin" not in files and "test.bin" not in files
    # candidate code is present in the run dir, absent from the clean score dir
    assert (run_dir / "train.py").read_text().strip().startswith("import pathlib")
    score_dir = runner.prepare_clean_dir(canon, head, tmp_path / "sd")
    assert "MODEL" not in (score_dir / "train.py").read_text()


def test_train_seconds_sigkill(tmp_path):
    canon, head, wt, data = _project(tmp_path, SLEEPY_TRAIN)
    r = _evaluate(canon, head, wt, data, tmp_path, train_seconds=2)
    assert not r.ok and r.error == "TIMEOUT"


def test_candidate_runtime_error(tmp_path):
    canon, head, wt, data = _project(tmp_path, ERROR_TRAIN)
    r = _evaluate(canon, head, wt, data, tmp_path)
    assert not r.ok and r.error == "RUNTIME_ERROR" and "boom" in r.detail


def test_artifact_allowlist(tmp_path):
    good = tmp_path / "m.safetensors"; good.write_bytes(b"x" * 100)
    ok, code, _ = runner.check_artifact(good)
    assert ok and code == "OK"
    bad = tmp_path / "m.pkl"; bad.write_bytes(b"x" * 100)
    ok, code, _ = runner.check_artifact(bad)
    assert not ok and code == "ARTIFACT_INVALID"
    big = tmp_path / "m.safetensors"; big.write_bytes(b"x" * 100)
    ok, code, _ = runner.check_artifact(big, size_cap=10)
    assert not ok and code == "RESOURCE_EXCEEDED"


def test_artifact_path_ignores_candidate_stdout(tmp_path):
    # The candidate lies about where the artifact is; the runner scores the
    # control-derived run_dir/artifact_rel, so evaluation still succeeds.
    canon, head, wt, data = _project(tmp_path, LIAR_TRAIN)
    r = _evaluate(canon, head, wt, data, tmp_path)
    assert r.ok and r.score == float(len((data / "val.bin").read_bytes()))


def test_score_phase_rejects_non_finite(tmp_path):
    d = tmp_path / "sd"; d.mkdir()
    (d / "eval.py").write_text("def score(a, b): return float('nan')\n")
    art = tmp_path / "m.safetensors"; art.write_bytes(b"x")
    val = tmp_path / "val.bin"; val.write_bytes(b"v")
    r = runner.score_phase(d, art, val)
    assert not r.ok and r.error == "RUNTIME_ERROR" and "non-finite" in r.detail
