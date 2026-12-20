"""
test_profiler.py

Tests GPUProfiler without requiring a real GPU. torch.cuda.OutOfMemoryError
is a real exception class available even on CPU-only installs, so we can
mock torch.empty() to raise it and verify the back-off loop actually works.
"""

import math
from unittest.mock import MagicMock, patch

import pytest
import torch

from autoxlstm.profiler import GPUProfiler, GPUProfile
from autoxlstm.constants import MIN_HEAD_DIM, HEAD_DIM_STEP
from autoxlstm.exceptions import ProfilingError


# -----------------------------------------------------------------------
# estimate_safe_head_dim: pure math, no CUDA calls at all
# -----------------------------------------------------------------------
class TestEstimateSafeHeadDim:
    def test_returns_multiple_of_eight(self):
        profiler = GPUProfiler.__new__(GPUProfiler)  # skip __init__ (no CUDA check needed)
        result = profiler.estimate_safe_head_dim(
            batch_size=2, num_heads=8, free_vram_bytes=8 * 1024**3, dtype_bytes=4
        )
        assert result % 8 == 0
        assert result >= MIN_HEAD_DIM

    def test_smaller_vram_yields_smaller_head_dim(self):
        profiler = GPUProfiler.__new__(GPUProfiler)
        big = profiler.estimate_safe_head_dim(1, 8, 16 * 1024**3, 4)
        small = profiler.estimate_safe_head_dim(1, 8, 1 * 1024**3, 4)
        assert small < big

    def test_zero_free_vram_returns_floor(self):
        profiler = GPUProfiler.__new__(GPUProfiler)
        result = profiler.estimate_safe_head_dim(1, 8, 0, 4)
        assert result == MIN_HEAD_DIM

    def test_zero_num_heads_returns_floor(self):
        profiler = GPUProfiler.__new__(GPUProfiler)
        result = profiler.estimate_safe_head_dim(1, 0, 8 * 1024**3, 4)
        assert result == MIN_HEAD_DIM


# -----------------------------------------------------------------------
# get_device_info
# -----------------------------------------------------------------------
class TestGetDeviceInfo:
    def test_cpu_fallback_when_cuda_unavailable(self):
        with patch("torch.cuda.is_available", return_value=False):
            profiler = GPUProfiler()
        info = profiler.get_device_info()
        assert info["supports_cuda"] is False
        assert info["device_name"] == "cpu"

    def test_gpu_info_reads_real_torch_apis(self):
        fake_props = MagicMock(name="NVIDIA Fake GPU", major=8, minor=6)
        fake_props.name = "NVIDIA Fake GPU"
        with patch("torch.cuda.is_available", return_value=True):
            profiler = GPUProfiler()
        with patch("torch.cuda.get_device_properties", return_value=fake_props), \
             patch("torch.cuda.mem_get_info", return_value=(2 * 1024**3, 8 * 1024**3)):
            info = profiler.get_device_info()

        assert info["supports_cuda"] is True
        assert info["device_name"] == "NVIDIA Fake GPU"
        assert info["free_vram_bytes"] == 2 * 1024**3
        assert info["total_vram_bytes"] == 8 * 1024**3
        assert info["compute_capability"] == (8, 6)

    def test_gpu_query_failure_raises_profiling_error(self):
        with patch("torch.cuda.is_available", return_value=True):
            profiler = GPUProfiler()
        with patch("torch.cuda.get_device_properties", side_effect=RuntimeError("driver gone")):
            with pytest.raises(ProfilingError):
                profiler.get_device_info()


# -----------------------------------------------------------------------
# stress_test: the core OOM-catch-and-backoff loop
# -----------------------------------------------------------------------
class TestStressTest:
    def test_no_cuda_returns_input_unchanged(self):
        with patch("torch.cuda.is_available", return_value=False):
            profiler = GPUProfiler()
        result = profiler.stress_test(batch_size=1, num_heads=4, head_dim=64)
        assert result == 64

    def test_succeeds_immediately_when_allocation_fits(self):
        with patch("torch.cuda.is_available", return_value=True):
            profiler = GPUProfiler()

        with patch("torch.empty", return_value=MagicMock()) as mock_empty, \
             patch("torch.cuda.synchronize"):
            result = profiler.stress_test(batch_size=1, num_heads=4, head_dim=64)

        assert result == 64
        mock_empty.assert_called_once()

    def test_backs_off_on_oom_until_stable(self):
        """
        Simulates: first two allocation attempts (128, 120) OOM, third
        (112) succeeds. Verifies gc.collect() and empty_cache() are
        called on every OOM, and that head_dim shrinks by exactly
        HEAD_DIM_STEP each time.
        """
        with patch("torch.cuda.is_available", return_value=True):
            profiler = GPUProfiler()

        call_sizes = []

        def fake_empty(shape, dtype, device):
            requested_dim = shape[-1]
            call_sizes.append(requested_dim)
            if requested_dim > 112:
                raise torch.cuda.OutOfMemoryError("simulated OOM")
            return MagicMock()

        with patch("torch.empty", side_effect=fake_empty), \
             patch("torch.cuda.synchronize"), \
             patch("torch.cuda.empty_cache") as mock_empty_cache, \
             patch("gc.collect") as mock_gc:
            result = profiler.stress_test(
                batch_size=1, num_heads=4, head_dim=128, step=HEAD_DIM_STEP
            )

        assert result == 112
        assert call_sizes == [128, 120, 112]
        assert mock_gc.call_count == 2
        assert mock_empty_cache.call_count == 2

    def test_stops_at_min_head_dim_floor(self):
        with patch("torch.cuda.is_available", return_value=True):
            profiler = GPUProfiler()

        with patch("torch.empty", side_effect=torch.cuda.OutOfMemoryError("always OOM")), \
             patch("torch.cuda.synchronize"), \
             patch("torch.cuda.empty_cache"), \
             patch("gc.collect"):
            result = profiler.stress_test(
                batch_size=1, num_heads=4, head_dim=32, min_head_dim=MIN_HEAD_DIM
            )

        assert result == MIN_HEAD_DIM


# -----------------------------------------------------------------------
# profile: full pipeline
# -----------------------------------------------------------------------
class TestProfile:
    def test_cpu_fallback_profile(self):
        with patch("torch.cuda.is_available", return_value=False):
            profiler = GPUProfiler()
        result = profiler.profile()
        assert isinstance(result, GPUProfile)
        assert result.supports_cuda is False
        assert result.safe_head_dim > 0

    def test_gpu_profile_end_to_end(self):
        fake_props = MagicMock(major=8, minor=6)
        fake_props.name = "NVIDIA Fake GPU"

        with patch("torch.cuda.is_available", return_value=True):
            profiler = GPUProfiler()

        with patch("torch.cuda.get_device_properties", return_value=fake_props), \
             patch("torch.cuda.mem_get_info", return_value=(4 * 1024**3, 8 * 1024**3)), \
             patch("torch.empty", return_value=MagicMock()), \
             patch("torch.cuda.synchronize"):
            result = profiler.profile(batch_size=1, candidate_num_heads=8)

        assert result.supports_cuda is True
        assert result.safe_head_dim % 8 == 0
        assert result.safe_num_heads == 8
