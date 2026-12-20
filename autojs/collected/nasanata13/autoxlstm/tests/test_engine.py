"""
test_engine.py

Tests AutoXLSTMConfig end-to-end by injecting a fake GPUProfiler (no real
GPU or CUDA calls involved), and tests the pure-logic modules
(policies.py, dims.py, validators.py) directly.
"""

from unittest.mock import MagicMock

import pytest

from autoxlstm.engine import AutoXLSTMConfig
from autoxlstm.profiler import GPUProfile
from autoxlstm.policies import resolve_slstm_positions, get_policy
from autoxlstm.dims import resolve_num_heads, resolve_head_dim
from autoxlstm.exceptions import (
    InvalidArchitectureError,
    UnsupportedTaskTypeError,
)


def make_fake_profiler(safe_head_dim: int = 64, supports_cuda: bool = True) -> MagicMock:
    fake_profile = GPUProfile(
        device_name="Fake GPU",
        total_vram_bytes=8 * 1024**3,
        free_vram_bytes=4 * 1024**3,
        compute_capability=(8, 6),
        supports_cuda=supports_cuda,
        safe_matrix_dim=safe_head_dim,
        safe_num_heads=8,
        safe_head_dim=safe_head_dim,
    )
    fake_profiler = MagicMock()
    fake_profiler.profile.return_value = fake_profile
    return fake_profiler


# -----------------------------------------------------------------------
# policies.py
# -----------------------------------------------------------------------
class TestPolicies:
    def test_coding_uses_3_to_1_ratio(self):
        policy = get_policy("coding")
        assert policy.mlstm_per_slstm == 3

    def test_text_generation_is_pure_mlstm(self):
        policy = get_policy("text-generation")
        assert policy.mlstm_per_slstm == 0

    def test_unknown_task_type_raises(self):
        with pytest.raises(UnsupportedTaskTypeError):
            get_policy("not-a-real-task")

    def test_resolve_slstm_positions_ratio_3_to_1(self):
        # group_size = 4 -> sLSTM at the end of every group of 4: indices 3, 7, 11
        positions = resolve_slstm_positions(num_blocks=12, mlstm_per_slstm=3)
        assert positions == [3, 7, 11]

    def test_resolve_slstm_positions_pure_mlstm(self):
        positions = resolve_slstm_positions(num_blocks=12, mlstm_per_slstm=0)
        assert positions == []

    def test_resolve_slstm_positions_ratio_7_to_1(self):
        # group_size = 8 -> sLSTM at index 7 only, within 8 blocks
        positions = resolve_slstm_positions(num_blocks=8, mlstm_per_slstm=7)
        assert positions == [7]


# -----------------------------------------------------------------------
# dims.py
# -----------------------------------------------------------------------
class TestDims:
    def test_resolve_num_heads_divides_evenly(self):
        num_heads = resolve_num_heads(embedding_dim=512, max_safe_head_dim=64)
        assert 512 % num_heads == 0

    def test_resolve_num_heads_respects_safety_ceiling(self):
        num_heads = resolve_num_heads(embedding_dim=512, max_safe_head_dim=64)
        implied_head_dim = 512 // num_heads
        assert implied_head_dim <= 64

    def test_resolve_head_dim_matches_expected(self):
        assert resolve_head_dim(embedding_dim=512, num_heads=8) == 64

    def test_resolve_head_dim_rejects_uneven_division(self):
        with pytest.raises(InvalidArchitectureError):
            resolve_head_dim(embedding_dim=513, num_heads=8)

    def test_resolve_head_dim_rejects_zero_heads(self):
        with pytest.raises(InvalidArchitectureError):
            resolve_head_dim(embedding_dim=512, num_heads=0)


# -----------------------------------------------------------------------
# AutoXLSTMConfig.create: full orchestration
# -----------------------------------------------------------------------
class TestAutoXLSTMConfigCreate:
    def test_coding_task_produces_interleaved_slstm(self):
        engine = AutoXLSTMConfig(profiler=make_fake_profiler(safe_head_dim=64))
        config = engine.create(
            task_type="coding", context_length=2048, embedding_dim=512, num_blocks=8
        )
        assert config.slstm_at == [3, 7]
        assert config.embedding_dim == 512
        assert config.num_blocks == 8
        assert config.context_length == 2048

    def test_text_generation_produces_no_slstm(self):
        engine = AutoXLSTMConfig(profiler=make_fake_profiler(safe_head_dim=64))
        config = engine.create(
            task_type="text-generation", context_length=1024, embedding_dim=256, num_blocks=6
        )
        assert config.slstm_at == []

    def test_num_heads_divides_embedding_dim(self):
        engine = AutoXLSTMConfig(profiler=make_fake_profiler(safe_head_dim=48))
        engine.create(task_type="math", context_length=512, embedding_dim=384, num_blocks=8)
        assert 384 % engine.last_num_heads == 0
        assert engine.last_head_dim == 384 // engine.last_num_heads

    def test_head_dim_never_exceeds_profiler_ceiling(self):
        engine = AutoXLSTMConfig(profiler=make_fake_profiler(safe_head_dim=32))
        engine.create(task_type="general", context_length=512, embedding_dim=512, num_blocks=8)
        assert engine.last_head_dim <= 32

    def test_cpu_fallback_uses_vanilla_slstm_backend(self):
        engine = AutoXLSTMConfig(
            profiler=make_fake_profiler(safe_head_dim=16, supports_cuda=False)
        )
        config = engine.create(
            task_type="coding", context_length=512, embedding_dim=128, num_blocks=4
        )
        assert config.slstm_block.slstm.backend == "vanilla"

    def test_invalid_task_type_raises_before_profiling(self):
        fake_profiler = make_fake_profiler()
        engine = AutoXLSTMConfig(profiler=fake_profiler)
        with pytest.raises(UnsupportedTaskTypeError):
            engine.create(task_type="bogus", context_length=512, embedding_dim=128)
        # Fail-fast: profiler should never even be called.
        fake_profiler.profile.assert_not_called()

    def test_invalid_context_length_raises(self):
        engine = AutoXLSTMConfig(profiler=make_fake_profiler())
        with pytest.raises(InvalidArchitectureError):
            engine.create(task_type="coding", context_length=0, embedding_dim=128)

    def test_embedding_dim_too_small_raises(self):
        engine = AutoXLSTMConfig(profiler=make_fake_profiler())
        with pytest.raises(InvalidArchitectureError):
            engine.create(task_type="coding", context_length=512, embedding_dim=4)
