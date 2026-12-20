"""
profiler.py

Hardware profiling utilities for autoxlstm. Determines, empirically, the
largest mLSTM matrix-memory head dimension that fits in the GPU's
available VRAM without triggering an Out-Of-Memory (OOM) error.
"""

import gc
import math
from dataclasses import dataclass

import torch

from .constants import (
    SAFETY_MARGIN_RATIO,
    CONTEXT_RESERVE_BYTES,
    MIN_HEAD_DIM,
    HEAD_DIM_STEP,
    DEFAULT_CANDIDATE_NUM_HEADS,
    CPU_FALLBACK_HEAD_DIM,
    CPU_FALLBACK_NUM_HEADS,
    CPU_FALLBACK_MATRIX_DIM,
)
from .exceptions import ProfilingError


@dataclass
class GPUProfile:
    device_name: str
    total_vram_bytes: int
    free_vram_bytes: int
    compute_capability: tuple
    supports_cuda: bool
    safe_matrix_dim: int
    safe_num_heads: int
    safe_head_dim: int


class GPUProfiler:
    """
    Inspects the available GPU (if any) and empirically determines the
    largest mLSTM matrix-memory configuration that fits without OOM.

    Why an empirical stress-test instead of a pure formula?
    ---------------------------------------------------------
    A closed-form memory estimate for a full training step is unreliable
    because it must account for optimizer state (Adam keeps ~2x param
    memory), activation memory scaling with batch/context length, CUDA
    allocator fragmentation, and cuBLAS/cuDNN workspace buffers. Instead
    of guessing all of that, we allocate a "sacrificial" tensor shaped
    like the peak mLSTM matrix-memory state and let CUDA itself decide
    whether it fits, backing off the size on failure. This gives a
    *measured* ceiling instead of a *theoretical* one.
    """

    def __init__(self, device_index: int = 0):
        self.device_index = device_index
        try:
            self.cuda_available = torch.cuda.is_available()
        except Exception as exc:
            raise ProfilingError(f"Failed to query CUDA availability: {exc}") from exc

    def get_device_info(self) -> dict:
        if not self.cuda_available:
            return {
                "supports_cuda": False,
                "device_name": "cpu",
                "total_vram_bytes": 0,
                "free_vram_bytes": 0,
                "compute_capability": (0, 0),
            }

        try:
            props = torch.cuda.get_device_properties(self.device_index)
            free_bytes, total_bytes = torch.cuda.mem_get_info(self.device_index)
        except Exception as exc:
            raise ProfilingError(
                f"Failed to query CUDA device {self.device_index}: {exc}"
            ) from exc

        return {
            "supports_cuda": True,
            "device_name": props.name,
            "total_vram_bytes": total_bytes,
            "free_vram_bytes": free_bytes,
            "compute_capability": (props.major, props.minor),
        }

    def estimate_safe_head_dim(
        self,
        batch_size: int,
        num_heads: int,
        free_vram_bytes: int,
        dtype_bytes: int = 4,
    ) -> int:
        """
        Closed-form upper bound on head_dim, used only as a *starting
        point* before the real stress-test.

        The mLSTM matrix-memory state C has shape (head_dim x head_dim)
        per head, per batch item. Adding normalizer/query/key/value
        auxiliary vectors (~head_dim elements each) and a x2 multiplier
        for autograd's backward-pass buffers gives:

            budget >= 2 * dtype_bytes * batch * num_heads *
                       (head_dim^2 + 4*head_dim)

        Solved as a quadratic in head_dim, then rounded down to a
        multiple of 8 for tensor-core-friendly alignment.
        """
        usable_budget = free_vram_bytes * SAFETY_MARGIN_RATIO
        usable_budget = max(usable_budget - CONTEXT_RESERVE_BYTES, 0)
        if usable_budget <= 0 or num_heads <= 0:
            return MIN_HEAD_DIM

        c = usable_budget / (2 * dtype_bytes * batch_size * num_heads)
        head_dim = (-4 + math.sqrt(16 + 4 * c)) / 2
        head_dim = max(int(head_dim), MIN_HEAD_DIM)
        return (head_dim // 8) * 8 or MIN_HEAD_DIM

    def stress_test(
        self,
        batch_size: int,
        num_heads: int,
        head_dim: int,
        dtype: torch.dtype = torch.float32,
        min_head_dim: int = MIN_HEAD_DIM,
        step: int = HEAD_DIM_STEP,
    ) -> int:
        """
        Empirically verifies (and shrinks if needed) head_dim by
        allocating a sacrificial tensor shaped like the mLSTM matrix
        state, letting CUDA's allocator itself decide if it fits.

        On torch.cuda.OutOfMemoryError:
          1. Drop the reference to the sacrificial tensor.
          2. gc.collect() to release any lingering Python references.
          3. torch.cuda.empty_cache() to return cached blocks to the
             driver.
          4. Shrink head_dim by `step` and retry.

        Stops at a stable allocation or at `min_head_dim`, the hard floor
        for a numerically meaningful xLSTM head.
        """
        if not self.cuda_available:
            return head_dim

        current_dim = head_dim
        while current_dim >= min_head_dim:
            sacrificial = None
            try:
                # Shape mirrors the real peak allocation: matrix state
                # (head_dim x head_dim) per head/batch item, doubled to
                # emulate the backward-pass twin buffer.
                sacrificial = torch.empty(
                    (2, batch_size, num_heads, current_dim, current_dim),
                    dtype=dtype,
                    device=f"cuda:{self.device_index}",
                )
                # Force physical page commit instead of a lazy/virtual
                # allocation, so this actually tests real memory pressure.
                sacrificial.fill_(0.0)
                torch.cuda.synchronize(self.device_index)
                return current_dim
            except torch.cuda.OutOfMemoryError:
                gc.collect()
                torch.cuda.empty_cache()
                current_dim -= step
            finally:
                if sacrificial is not None:
                    del sacrificial

        return min_head_dim

    def profile(
        self,
        batch_size: int = 1,
        candidate_num_heads: int = DEFAULT_CANDIDATE_NUM_HEADS,
        dtype: torch.dtype = torch.float32,
    ) -> GPUProfile:
        info = self.get_device_info()
        dtype_bytes = torch.tensor([], dtype=dtype).element_size()

        if not info["supports_cuda"]:
            # CPU fallback: fixed conservative defaults, no VRAM ceiling
            # to stress-test against.
            return GPUProfile(
                device_name=info["device_name"],
                total_vram_bytes=0,
                free_vram_bytes=0,
                compute_capability=info["compute_capability"],
                supports_cuda=False,
                safe_matrix_dim=CPU_FALLBACK_MATRIX_DIM,
                safe_num_heads=CPU_FALLBACK_NUM_HEADS,
                safe_head_dim=CPU_FALLBACK_HEAD_DIM,
            )

        estimated_head_dim = self.estimate_safe_head_dim(
            batch_size, candidate_num_heads, info["free_vram_bytes"], dtype_bytes
        )
        verified_head_dim = self.stress_test(
            batch_size, candidate_num_heads, estimated_head_dim, dtype=dtype
        )

        return GPUProfile(
            device_name=info["device_name"],
            total_vram_bytes=info["total_vram_bytes"],
            free_vram_bytes=info["free_vram_bytes"],
            compute_capability=info["compute_capability"],
            supports_cuda=True,
            safe_matrix_dim=verified_head_dim,
            safe_num_heads=candidate_num_heads,
            safe_head_dim=verified_head_dim,
        )
