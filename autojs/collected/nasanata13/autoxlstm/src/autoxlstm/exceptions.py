"""
exceptions.py

Custom exception hierarchy for autoxlstm. Callers should be able to catch
specific failure modes (bad task type vs. bad architecture params vs.
GPU driver issues) instead of a bare ValueError/Exception.
"""


class AutoXLSTMError(Exception):
    """Base class for all autoxlstm-specific errors."""


class InvalidArchitectureError(AutoXLSTMError):
    """
    Raised when requested architecture parameters are structurally
    invalid -- e.g. embedding_dim too small to form even one valid head,
    or num_blocks < 1.
    """


class UnsupportedTaskTypeError(AutoXLSTMError):
    """Raised when an unknown task_type is passed with no fallback policy."""


class ProfilingError(AutoXLSTMError):
    """
    Raised when GPU profiling fails in a way that is NOT a normal OOM
    back-off (e.g. CUDA driver/context initialization failure). A normal
    OOM during the stress-test is handled internally by profiler.py and
    should never surface as this error.
    """
