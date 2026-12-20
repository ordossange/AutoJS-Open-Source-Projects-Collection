import textwrap

import pytest

from autox import config

SEED_TOML = "seed/autox.toml"


def test_load_seed_config():
    cfg = config.load(SEED_TOML)
    assert cfg.tier == 1
    assert cfg.editable == ["train.py"]
    assert cfg.direction == "min"
    assert cfg.epsilon == 0.0005
    assert cfg.session_wall_s == 1800.0        # "30m"
    assert cfg.train_seconds == 120.0
    assert cfg.max_loops == 50
    assert cfg.feedback == "score"


def _write(tmp_path, body):
    p = tmp_path / "autox.toml"
    p.write_text(textwrap.dedent(body))
    return str(p)


BASE = """
    [project]
    tier = 1
    editable = ["train.py"]
    protected = ["model.py"]
    [eval]
    module = "eval"
    metric = "val_bpb"
    direction = "min"
    artifact = "out/model.safetensors"
    epsilon = {epsilon}
    [budget.exploration]
    session_wall = "30m"
    max_cost_usd = 10
    max_loops = 5
    [budget.eval]
    train_seconds = 60
"""


def test_epsilon_must_be_positive(tmp_path):
    with pytest.raises(config.ConfigError, match="epsilon"):
        config.load(_write(tmp_path, BASE.format(epsilon="0.0")))


def test_editable_protected_overlap_rejected(tmp_path):
    body = BASE.format(epsilon="0.001").replace(
        'protected = ["model.py"]', 'protected = ["train.py"]'
    )
    with pytest.raises(config.ConfigError, match="overlap"):
        config.load(_write(tmp_path, body))


def test_non_inert_artifact_rejected(tmp_path):
    body = BASE.format(epsilon="0.001").replace(
        'artifact = "out/model.safetensors"', 'artifact = "out/model.pt"'
    )
    with pytest.raises(config.ConfigError, match="allowlist"):
        config.load(_write(tmp_path, body))
