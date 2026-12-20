"""
policies.py

Task -> block-ratio policy. Converts the "xlstm[N:1]" mental model into
the explicit `slstm_at: List[int]` that xLSTMBlockStackConfig actually
accepts (the official config has no ratio notation of its own).
"""

from dataclasses import dataclass
from typing import List

from .exceptions import UnsupportedTaskTypeError
from .validators import VALID_TASK_TYPES


# -----------------------------------------------------------------------
# Why this ratio, for these tasks
# -----------------------------------------------------------------------
# The xLSTM paper's own ablations (Parity task, Multi-Query Associative
# Recall) show sLSTM's scalar *recurrent* memory is what lets it track
# state changes step-by-step over long sequences (e.g. matching nested
# brackets, tracking a running proof/variable state) -- something mLSTM's
# matrix memory sacrifices for parallelism (its recurrence is factorized
# into a chunkwise-parallel form: fast, but loses strict sequential state
# tracking).
#
#   - coding / math:              need state tracking -> interleave sLSTM.
#                                  xlstm[3:1] = 1 sLSTM per 3 mLSTM blocks.
#   - text-generation/time-series: throughput-dominated; mLSTM's
#                                  chunkwise-parallel form gives near
#                                  linear-attention speed.
#                                  xlstm[1:0] = 100% mLSTM, no sLSTM.
#   - general:                    light touch, xlstm[7:1] -- mostly
#                                  speed, with occasional state
#                                  consolidation for safety.
@dataclass(frozen=True)
class BlockRatioPolicy:
    mlstm_per_slstm: int  # the N in "xlstm[N:1]"; 0 means no sLSTM at all


TASK_POLICY = {
    "coding": BlockRatioPolicy(mlstm_per_slstm=3),           # xlstm[3:1]
    "math": BlockRatioPolicy(mlstm_per_slstm=3),             # xlstm[3:1]
    "text-generation": BlockRatioPolicy(mlstm_per_slstm=0),  # xlstm[1:0]
    "time-series": BlockRatioPolicy(mlstm_per_slstm=0),      # xlstm[1:0]
    "general": BlockRatioPolicy(mlstm_per_slstm=7),          # xlstm[7:1]
}


def get_policy(task_type: str) -> BlockRatioPolicy:
    if task_type not in VALID_TASK_TYPES:
        raise UnsupportedTaskTypeError(
            f"Unknown task_type '{task_type}'. Valid options: {sorted(VALID_TASK_TYPES)}"
        )
    return TASK_POLICY[task_type]


def resolve_slstm_positions(num_blocks: int, mlstm_per_slstm: int) -> List[int]:
    """
    Converts a "xlstm[N:1]" ratio into the explicit block-index list that
    xLSTMBlockStackConfig.slstm_at expects.

    Placement rule: put each group's sLSTM block at the END of the group
    (index N, 2N+1, ... within 0-based blocks), not the start. Rationale:
    mLSTM blocks below it do fast parallel feature extraction; the sLSTM
    block then consolidates that into a precise sequential state update.
    This mirrors how NX-AI's own reference configs place slstm_at deep in
    the stack rather than shallow.
    """
    if mlstm_per_slstm <= 0:
        return []  # pure mLSTM: xlstm[1:0]

    group_size = mlstm_per_slstm + 1
    return list(range(group_size - 1, num_blocks, group_size))
