"""PROTECTED: byte-level data prep, the dataloader, and the val_bpb eval util.

Executed only from the clean checkout by the runner. The hidden val/test shards
are never mounted in the agent worktree; only the trusted score process reads
them (AX spec Sections 3, 5).
"""
import math
from pathlib import Path

import numpy as np
import torch
import torch.nn.functional as F

# Reuse the on-disk TinyStories corpus if present; otherwise a tiny fallback so
# the pipeline still runs anywhere.
DEFAULT_CORPUS = (
    "/Users/biggu/Desktop/llm_from_scartch/assignment1-basics/data/"
    "TinyStoriesV2-GPT4-valid.txt"
)
_SAMPLE = "Once upon a time there was a little cat who liked to nap. " * 4000


def _load_corpus(corpus_path=None) -> bytes:
    p = Path(corpus_path or DEFAULT_CORPUS)
    return p.read_bytes() if p.exists() else _SAMPLE.encode()


def carve(out_dir, corpus_path=None, max_bytes=2_000_000,
          fractions=(0.80, 0.05, 0.10, 0.05)):
    """Carve deterministic train / proxy / val / test byte shards to out_dir."""
    out = Path(out_dir)
    out.mkdir(parents=True, exist_ok=True)
    arr = np.frombuffer(_load_corpus(corpus_path)[:max_bytes], dtype=np.uint8)
    n = len(arr)
    tr, pr, va = (int(n * f) for f in fractions[:3])
    splits = {
        "train": arr[:tr],
        "proxy": arr[tr:tr + pr],
        "val": arr[tr + pr:tr + pr + va],
        "test": arr[tr + pr + va:],
    }
    paths = {}
    for name, a in splits.items():
        fp = out / f"{name}.bin"
        a.tofile(fp)
        paths[name] = str(fp)
    return paths


def load_bin(path) -> np.ndarray:
    return np.fromfile(path, dtype=np.uint8)


def get_batch(data: np.ndarray, batch_size, block_size, device):
    ix = torch.randint(len(data) - block_size - 1, (batch_size,))
    x = torch.stack([torch.from_numpy(data[i:i + block_size].astype(np.int64)) for i in ix])
    y = torch.stack([torch.from_numpy(data[i + 1:i + 1 + block_size].astype(np.int64)) for i in ix])
    return x.to(device), y.to(device)


@torch.no_grad()
def val_bpb(model, data: np.ndarray, block_size, device, max_blocks=64) -> float:
    """Bits per byte over sequential non-overlapping blocks (lower is better)."""
    model.eval()
    n_blocks = min(max_blocks, (len(data) - 1) // block_size)
    total_nll, total_tokens = 0.0, 0
    for b in range(n_blocks):
        i = b * block_size
        x = torch.from_numpy(data[i:i + block_size].astype(np.int64))[None].to(device)
        y = torch.from_numpy(data[i + 1:i + 1 + block_size].astype(np.int64))[None].to(device)
        logits = model(x)
        nll = F.cross_entropy(
            logits.view(-1, logits.size(-1)), y.view(-1), reduction="sum"
        )
        total_nll += nll.item()
        total_tokens += y.numel()
    return (total_nll / total_tokens) / math.log(2)
