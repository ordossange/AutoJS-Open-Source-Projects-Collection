"""EDITABLE — this is the only file the researcher may change.

You control the model's size/shape (via GPTConfig) and everything about training:
optimizer, learning rate, steps, batch size, init, schedule, etc. The block and
attention implementation lives in the protected model.py so the scorer can reload
your trained weights without running your code (AX spec Section 5).

Contract: expose train(train_data, out_path, device) -> writes an inert
safetensors artifact and returns its path. Do not hold your own training clock;
the harness enforces the training-time budget externally.
"""
import json
from dataclasses import asdict
from pathlib import Path

import torch
import torch.nn.functional as F
from safetensors.torch import save_file

from model import GPT, GPTConfig
from prepare import get_batch, load_bin

# --- knobs you may tune ---
CONFIG = GPTConfig(n_layer=4, n_head=4, n_embd=128, block_size=256)
STEPS = 200
BATCH_SIZE = 16
LEARNING_RATE = 3e-4
WEIGHT_DECAY = 0.1


def train(train_data, out_path, device="cpu"):
    torch.manual_seed(1337)
    data = load_bin(train_data)
    model = GPT(CONFIG).to(device)
    opt = torch.optim.AdamW(
        model.parameters(), lr=LEARNING_RATE, weight_decay=WEIGHT_DECAY
    )
    model.train()
    for _ in range(STEPS):
        x, y = get_batch(data, BATCH_SIZE, CONFIG.block_size, device)
        logits = model(x)
        loss = F.cross_entropy(logits.view(-1, logits.size(-1)), y.view(-1))
        opt.zero_grad(set_to_none=True)
        loss.backward()
        opt.step()

    out_path = Path(out_path)
    out_path.parent.mkdir(parents=True, exist_ok=True)
    state = {k: v.contiguous().cpu() for k, v in model.state_dict().items()}
    save_file(state, str(out_path), metadata={"config": json.dumps(asdict(CONFIG))})
    return str(out_path)
