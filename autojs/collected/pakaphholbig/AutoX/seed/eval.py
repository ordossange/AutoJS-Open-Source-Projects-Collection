"""PROTECTED: the two-function evaluation contract (AX spec Section 5).

run()   executes the candidate (train.py) and produces an INERT artifact.
        Candidate code runs here, in the run phase, with no access to val/test.
score() reloads the artifact with PROTECTED code only, in a separate clean
        process, and computes the metric. Candidate code never runs here.
"""
import json
import sys
from pathlib import Path

import torch
from safetensors import safe_open
from safetensors.torch import load_file

from model import GPT, GPTConfig
from prepare import load_bin, val_bpb


def _device() -> str:
    return "mps" if torch.backends.mps.is_available() else "cpu"


def run(workspace, train_data) -> str:
    """Run the candidate's train.py -> out/model.safetensors. Returns artifact path."""
    sys.path.insert(0, str(workspace))
    import train as candidate  # candidate code executes HERE (run phase only)

    out = Path(workspace) / "out" / "model.safetensors"
    return candidate.train(str(train_data), str(out), _device())


def score(artifact, val_data) -> float:
    """Compute val_bpb from the artifact using only protected code."""
    with safe_open(artifact, framework="pt", device="cpu") as f:
        cfg = GPTConfig(**json.loads(f.metadata()["config"]))
    model = GPT(cfg)
    model.load_state_dict(load_file(artifact, device="cpu"))
    return val_bpb(model, load_bin(val_data), cfg.block_size, "cpu")
