"""
validators.py

Fail-fast input validation. Runs before any GPU profiling or config
building happens, so invalid parameters never silently produce a broken
xLSTMBlockStackConfig after several seconds of wasted stress-testing.
"""

from .constants import MIN_HEAD_DIM
from .exceptions import InvalidArchitectureError, UnsupportedTaskTypeError

VALID_TASK_TYPES = {"coding", "math", "text-generation", "time-series", "general"}


def validate_task_type(task_type: str) -> None:
    if task_type not in VALID_TASK_TYPES:
        raise UnsupportedTaskTypeError(
            f"Unknown task_type '{task_type}'. Valid options: {sorted(VALID_TASK_TYPES)}"
        )


def validate_architecture_params(
    context_length: int, embedding_dim: int, num_blocks: int, batch_size: int
) -> None:
    if context_length <= 0:
        raise InvalidArchitectureError(
            f"context_length must be > 0, got {context_length}"
        )
    if embedding_dim < MIN_HEAD_DIM:
        # Below MIN_HEAD_DIM, even a single-head model would have a
        # matrix-memory state smaller than what xLSTM's stabilization
        # (exponential gating + normalization) was validated on.
        raise InvalidArchitectureError(
            f"embedding_dim must be >= {MIN_HEAD_DIM} (smallest viable "
            f"head_dim), got {embedding_dim}"
        )
    if num_blocks < 1:
        raise InvalidArchitectureError(f"num_blocks must be >= 1, got {num_blocks}")
    if batch_size < 1:
        raise InvalidArchitectureError(f"batch_size must be >= 1, got {batch_size}")
