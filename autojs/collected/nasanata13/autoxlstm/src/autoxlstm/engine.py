"""
engine.py

AutoXLSTMConfig: the main orchestrator. Combines task-driven block-ratio
policy (policies.py), profiler-driven safe dimensions (profiler.py, dims.py),
and input validation (validators.py) to build a real, importable
xLSTMBlockStackConfig from the official NX-AI `xlstm` package.
"""

from typing import Literal, Optional

import torch

from xlstm import (
    xLSTMBlockStackConfig,
    mLSTMBlockConfig,
    mLSTMLayerConfig,
    sLSTMBlockConfig,
    sLSTMLayerConfig,
    FeedForwardConfig,
)

from .constants import (
    DEFAULT_CANDIDATE_NUM_HEADS,
    DEFAULT_CONV1D_KERNEL_SIZE,
    DEFAULT_QKV_PROJ_BLOCKSIZE,
    DEFAULT_FEEDFORWARD_PROJ_FACTOR,
    DEFAULT_ACT_FN,
    DEFAULT_BIAS_INIT,
    DEFAULT_NUM_BLOCKS,
)
from .dims import resolve_num_heads, resolve_head_dim
from .policies import get_policy, resolve_slstm_positions
from .profiler import GPUProfiler, GPUProfile
from .validators import validate_task_type, validate_architecture_params

TaskType = Literal["coding", "math", "text-generation", "time-series", "general"]


class AutoXLSTMConfig:
    """
    Hugging Face AutoConfig-style factory for xLSTM: picks the sLSTM/mLSTM
    block ratio, head count, and per-head matrix dimension automatically,
    combining the task's algorithmic requirements with the host GPU's
    *measured* safe-memory ceiling from GPUProfiler.
    """

    def __init__(self, profiler: Optional[GPUProfiler] = None):
        self.profiler = profiler or GPUProfiler()
        self.last_profile: Optional[GPUProfile] = None
        self.last_num_heads: Optional[int] = None
        self.last_head_dim: Optional[int] = None
        self.last_slstm_at: Optional[list] = None

    def create(
        self,
        task_type: TaskType,
        context_length: int,
        embedding_dim: int,
        num_blocks: int = DEFAULT_NUM_BLOCKS,
        batch_size: int = 1,
        dtype: torch.dtype = torch.float32,
    ) -> xLSTMBlockStackConfig:
        # 1. Fail fast: catch bad inputs before spending time profiling.
        validate_task_type(task_type)
        validate_architecture_params(context_length, embedding_dim, num_blocks, batch_size)

        # 2. Profile the machine: how large can a matrix-memory head
        #    actually be before training risks an OOM?
        profile = self.profiler.profile(
            batch_size=batch_size,
            candidate_num_heads=DEFAULT_CANDIDATE_NUM_HEADS,
            dtype=dtype,
        )
        self.last_profile = profile

        # 3. Derive num_heads/head_dim from embedding_dim, bounded by the
        #    profiler's *measured* safe head_dim. This is the step that
        #    actually prevents OOM, rather than a fixed theoretical guess.
        safe_head_dim = max(min(profile.safe_head_dim, embedding_dim), 1)
        num_heads = resolve_num_heads(embedding_dim, safe_head_dim)
        head_dim = resolve_head_dim(embedding_dim, num_heads)

        # 4. Resolve the sLSTM/mLSTM interleave pattern for this task.
        policy = get_policy(task_type)
        slstm_at = resolve_slstm_positions(num_blocks, policy.mlstm_per_slstm)

        # 5. Build the block configs. conv1d_kernel_size and
        #    qkv_proj_blocksize are the NX-AI reference defaults; they are
        #    small local convolutions/block-diagonal projections that
        #    don't materially change peak memory compared to the
        #    O(head_dim^2) matrix state, so we keep them fixed and only
        #    vary what actually drives OOM risk: num_heads/head_dim.
        mlstm_block = mLSTMBlockConfig(
            mlstm=mLSTMLayerConfig(
                conv1d_kernel_size=DEFAULT_CONV1D_KERNEL_SIZE,
                qkv_proj_blocksize=DEFAULT_QKV_PROJ_BLOCKSIZE,
                num_heads=num_heads,
            )
        )

        slstm_block = sLSTMBlockConfig(
            slstm=sLSTMLayerConfig(
                backend="cuda" if profile.supports_cuda else "vanilla",
                num_heads=num_heads,
                conv1d_kernel_size=DEFAULT_CONV1D_KERNEL_SIZE,
                bias_init=DEFAULT_BIAS_INIT,
            ),
            feedforward=FeedForwardConfig(
                proj_factor=DEFAULT_FEEDFORWARD_PROJ_FACTOR, act_fn=DEFAULT_ACT_FN
            ),
        )

        stack_config = xLSTMBlockStackConfig(
            mlstm_block=mlstm_block,
            slstm_block=slstm_block,
            context_length=context_length,
            num_blocks=num_blocks,
            embedding_dim=embedding_dim,
            slstm_at=slstm_at,
        )

        # Kept for introspection/debugging by the caller.
        self.last_num_heads = num_heads
        self.last_head_dim = head_dim
        self.last_slstm_at = slstm_at

        return stack_config
