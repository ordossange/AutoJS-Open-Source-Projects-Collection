"""
constants.py

Single source of truth for every tunable default in autoxlstm. Nothing
in profiler.py, policies.py, or dims.py should hardcode a magic number --
it should live here so tuning the profiler's aggressiveness or the xLSTM
reference defaults never requires touching logic files.
"""

# --- GPU profiling safety constants ---
# Only try to use a fraction of *free* VRAM; the rest is implicitly
# reserved for activations, optimizer state, and allocator overhead that
# the profiler does not simulate directly.
SAFETY_MARGIN_RATIO = 0.75

# CUDA context + cuBLAS/cuDNN handles alone can consume several hundred
# MB before a single training tensor is allocated.
CONTEXT_RESERVE_BYTES = 512 * 1024 * 1024

# Hard floor for head_dim: below this, xLSTM's matrix memory is no longer
# numerically meaningful (too little state capacity per head).
MIN_HEAD_DIM = 8
HEAD_DIM_STEP = 8
DEFAULT_CANDIDATE_NUM_HEADS = 8

# --- CPU fallback defaults (no VRAM to stress-test against) ---
CPU_FALLBACK_HEAD_DIM = 16
CPU_FALLBACK_NUM_HEADS = 4
CPU_FALLBACK_MATRIX_DIM = 64

# --- xLSTM reference defaults (mirrors NX-AI's official example configs) ---
DEFAULT_CONV1D_KERNEL_SIZE = 4
DEFAULT_QKV_PROJ_BLOCKSIZE = 4
DEFAULT_FEEDFORWARD_PROJ_FACTOR = 1.3
DEFAULT_ACT_FN = "gelu"
DEFAULT_BIAS_INIT = "powerlaw_blockdependent"
DEFAULT_NUM_BLOCKS = 8
