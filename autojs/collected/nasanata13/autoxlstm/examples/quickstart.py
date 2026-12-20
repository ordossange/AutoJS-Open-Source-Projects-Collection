"""
quickstart.py

Minimal end-to-end usage of autoxlstm: profile the host GPU, auto-select
an xLSTM architecture for a given task, then build and inspect the real
xLSTMBlockStack model from it.

Run with:
    python examples/quickstart.py
"""

import torch

from autoxlstm import AutoXLSTMConfig
from xlstm import xLSTMBlockStack


def build_and_report(task_type: str, context_length: int, embedding_dim: int, num_blocks: int):
    """
    Builds a config for the given task, prints the decisions autoxlstm
    made, then instantiates the real xLSTMBlockStack to confirm the
    config is actually valid and usable end-to-end.
    """
    engine = AutoXLSTMConfig()
    config = engine.create(
        task_type=task_type,
        context_length=context_length,
        embedding_dim=embedding_dim,
        num_blocks=num_blocks,
    )

    profile = engine.last_profile
    print(f"\n=== task_type='{task_type}' ===")
    print(f"Device:          {profile.device_name} (CUDA: {profile.supports_cuda})")
    print(f"Safe head_dim:   {profile.safe_head_dim}")
    print(f"Chosen num_heads:{engine.last_num_heads}")
    print(f"Chosen head_dim: {engine.last_head_dim}")
    print(f"sLSTM at blocks: {engine.last_slstm_at} (of {num_blocks} total blocks)")

    # Build the real model to prove the config is structurally valid.
    model = xLSTMBlockStack(config)
    total_params = sum(p.numel() for p in model.parameters())
    print(f"Model built OK — {total_params:,} parameters")

    # Sanity-check a forward pass with a dummy batch.
    device = "cuda" if profile.supports_cuda else "cpu"
    model = model.to(device)
    dummy_input = torch.randn(1, context_length, embedding_dim, device=device)
    output = model(dummy_input)
    assert output.shape == dummy_input.shape, "Output shape must match input shape"
    print(f"Forward pass OK — output shape {tuple(output.shape)}")

    return config


if __name__ == "__main__":
    # coding/math: interleaved sLSTM (xlstm[3:1]) for sequential state tracking.
    build_and_report(
        task_type="coding", context_length=512, embedding_dim=256, num_blocks=8
    )

    # text-generation/time-series: pure mLSTM (xlstm[1:0]) for throughput.
    build_and_report(
        task_type="text-generation", context_length=512, embedding_dim=256, num_blocks=8
    )

    # general: light interleave (xlstm[7:1]) as a balanced default.
    build_and_report(
        task_type="general", context_length=512, embedding_dim=256, num_blocks=8
    )
