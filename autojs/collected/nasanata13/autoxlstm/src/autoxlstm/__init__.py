"""
autoxlstm: automatic xLSTM architecture configuration.

Analogous to Hugging Face's AutoConfig, but for xLSTM models -- picks the
sLSTM/mLSTM block ratio, head count, and per-head matrix dimension
automatically based on task type and live GPU memory profiling.
"""

from importlib.metadata import PackageNotFoundError, version as _pkg_version

from .engine import AutoXLSTMConfig
from .profiler import GPUProfiler, GPUProfile
from .policies import BlockRatioPolicy, TASK_POLICY
from .exceptions import (
    AutoXLSTMError,
    InvalidArchitectureError,
    UnsupportedTaskTypeError,
    ProfilingError,
)

try:
    # Reads the version straight from installed package metadata, which
    # hatchling derives from [project.version] in pyproject.toml at build
    # time. This keeps pyproject.toml as the single source of truth --
    # no hardcoded string here to drift out of sync on a version bump.
    __version__ = _pkg_version("autoxlstm")
except PackageNotFoundError:
    # Package is being run from source without an editable/normal install
    # (e.g. straight from src/ during local development in Termux).
    __version__ = "0.0.0.dev0"

__all__ = [
    "AutoXLSTMConfig",
    "GPUProfiler",
    "GPUProfile",
    "BlockRatioPolicy",
    "TASK_POLICY",
    "AutoXLSTMError",
    "InvalidArchitectureError",
    "UnsupportedTaskTypeError",
    "ProfilingError",
    "__version__",
]
