import textwrap

import pytest

from autox import config


@pytest.fixture
def make_cfg(tmp_path):
    """Factory for a valid Config; override any field via kwargs."""
    def _make(**over):
        d = {
            "editable": '["train.py"]',
            "protected": '["model.py", "eval.py"]',
            "direction": "min",
            "epsilon": 0.0005,
            "session_wall": "30m",
            "max_cost_usd": 100.0,
            "max_loops": 50,
            "train_seconds": 120,
            "feedback": "score",
        }
        d.update(over)
        body = f"""
        [project]
        tier = 1
        editable = {d["editable"]}
        protected = {d["protected"]}
        [eval]
        module = "eval"
        metric = "val_bpb"
        direction = "{d["direction"]}"
        artifact = "out/model.safetensors"
        epsilon = {d["epsilon"]}
        [budget.exploration]
        session_wall = "{d["session_wall"]}"
        max_cost_usd = {d["max_cost_usd"]}
        max_loops = {d["max_loops"]}
        [budget.eval]
        train_seconds = {d["train_seconds"]}
        [feedback]
        level = "{d["feedback"]}"
        """
        p = tmp_path / f"autox_{abs(hash(str(d)))}.toml"
        p.write_text(textwrap.dedent(body))
        return config.load(p)
    return _make
