"""
dims.py

Pure math: resolves num_heads / head_dim for an xLSTM layer given
embedding_dim and a safe head_dim ceiling from the profiler. Contains no
torch.cuda calls, so it is fully unit-testable without a GPU.
"""

from .constants import MIN_HEAD_DIM
from .exceptions import InvalidArchitectureError


def resolve_num_heads(embedding_dim: int, max_safe_head_dim: int) -> int:
    """
    num_heads must divide embedding_dim exactly, since each head's output
    is concatenated back to embedding_dim -- xLSTM (like multi-head
    attention) has no padding mechanism for a remainder head.

    Strategy: start from the *minimum* number of heads that keeps
    head_dim under max_safe_head_dim (more heads -> smaller head_dim ->
    less memory per head), then walk upward until embedding_dim divides
    evenly. This avoids silently picking a head_dim that overshoots the
    profiler's measured safe ceiling.
    """
    if max_safe_head_dim <= 0:
        max_safe_head_dim = MIN_HEAD_DIM

    min_heads_for_safety = max(embedding_dim // max_safe_head_dim, 1)

    candidate = min_heads_for_safety
    while candidate < embedding_dim and embedding_dim % candidate != 0:
        candidate += 1

    if embedding_dim % candidate != 0:
        # Should not happen since candidate == embedding_dim always
        # divides evenly as a last resort, but guard explicitly rather
        # than silently returning a broken head count.
        raise InvalidArchitectureError(
            f"Could not find a valid num_heads for embedding_dim={embedding_dim}"
        )

    return max(min(candidate, embedding_dim), 1)


def resolve_head_dim(embedding_dim: int, num_heads: int) -> int:
    """
    Given a validated num_heads (already known to divide embedding_dim),
    returns the resulting per-head matrix dimension.
    """
    if num_heads <= 0:
        raise InvalidArchitectureError(f"num_heads must be > 0, got {num_heads}")
    if embedding_dim % num_heads != 0:
        raise InvalidArchitectureError(
            f"embedding_dim ({embedding_dim}) is not divisible by "
            f"num_heads ({num_heads})"
        )
    return embedding_dim // num_heads
