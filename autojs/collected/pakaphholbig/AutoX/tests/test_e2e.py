"""Full end-to-end harness test.

Drives the real `autox init` + `autox run` path — unix socket, spawned scripted
researcher (the built-in mock_agent), ordered gate, quarantined two-phase runner,
ratchet, ledger, and the once-only hidden.test scoring — on a fast torch-free
fake seed whose score is a deterministic function of STEPS. This exercises the
whole plumbing in a second while keeping the outcomes predictable.
"""
from autox import cli

# Fake protected eval: score decreases as STEPS increases (so "train longer"
# improves), and int(STEPS) raises on a buggy candidate.
EVAL = '''
import sys, pathlib
def run(workspace, train_data):
    sys.path.insert(0, str(workspace))
    import train
    out = pathlib.Path(workspace) / "out" / "model.safetensors"
    return train.train(str(train_data), str(out), "cpu")
def score(artifact, val_data):
    steps = int(pathlib.Path(artifact).read_text())
    return 5.0 - min(steps, 1000) / 1000.0
'''

TRAIN = '''
STEPS = 200
LEARNING_RATE = 3e-4
def train(train_data, out_path, device="cpu"):
    import pathlib
    n = int(STEPS)                       # raises on the buggy "oops" candidate
    p = pathlib.Path(out_path); p.parent.mkdir(parents=True, exist_ok=True)
    p.write_text(str(n))
    return str(p)
'''

MODEL = 'ARCH = "fake"\n'

PREPARE = '''
import pathlib
def carve(out_dir, corpus_path=None, max_bytes=100000):
    d = pathlib.Path(out_dir); d.mkdir(parents=True, exist_ok=True)
    for i, name in enumerate(["train", "proxy", "val", "test"]):
        (d / f"{name}.bin").write_bytes(bytes([i]) * (10 + i))   # distinct
    return {n: str(d / f"{n}.bin") for n in ["train", "proxy", "val", "test"]}
'''

TOML = '''
[project]
tier = 1
editable = ["train.py"]
protected = ["model.py", "prepare.py", "eval.py"]
[eval]
module = "eval"
metric = "val_bpb"
direction = "min"
artifact = "out/model.safetensors"
epsilon = 0.0005
[data]
max_bytes = 1000
[budget.exploration]
session_wall = "10m"
max_cost_usd = 100
max_loops = 50
[budget.eval]
train_seconds = 30
[feedback]
level = "score"
[harness]
adapter = "mock"
'''


def _write_seed(proj):
    proj.mkdir()
    (proj / "eval.py").write_text(EVAL)
    (proj / "train.py").write_text(TRAIN)
    (proj / "model.py").write_text(MODEL)
    (proj / "prepare.py").write_text(PREPARE)
    (proj / "program.md").write_text("# task\n")
    (proj / "autox.toml").write_text(TOML)


def test_full_loop(tmp_path, capsys):
    proj = tmp_path / "seedfast"
    _write_seed(proj)
    cli.init(str(proj))
    summary = cli.run(str(proj))

    verdicts = [r["verdict"] for r in summary["rows"]]
    # deterministic sequence from the scripted researcher:
    #   train longer -> accept; tune lr (no STEPS change) -> reject(tie);
    #   protected edit -> scope_violation; buggy STEPS -> error; longest -> accept
    assert verdicts == ["accept", "reject", "scope_violation", "error", "accept"]

    accepted = [r["score"] for r in summary["rows"] if r["verdict"] == "accept"]
    assert summary["best"]["score"] == min(accepted)      # best == argmax(min)
    assert summary["best"]["score"] == 4.55               # STEPS=450 -> 5.0-0.45

    # a scope-violating / erroring submission never advanced best or committed
    assert all(r["is_best"] is False
               for r in summary["rows"] if r["verdict"] in ("scope_violation", "error"))

    # hidden.test scored exactly once, at the end
    assert summary["test"] == 4.55
    out = capsys.readouterr().out
    assert out.count("hidden.test:") == 1
