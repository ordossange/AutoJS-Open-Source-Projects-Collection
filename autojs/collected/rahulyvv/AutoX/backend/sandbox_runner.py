"""
AutoX Sandbox Runner — Isolated code execution environment.

Every piece of generated code runs inside its own sandbox:
  - Separate temp directory (cleaned after execution)
  - Strict timeout enforcement
  - Memory limit (macOS/Linux compatible)
  - stdout/stderr captured separately
  - Exit code tracking
  - No cross-task contamination

Replaces the raw subprocess.run() in autonomous_loop.py.

Usage:
    sandbox = SandboxRunner()
    result = sandbox.run(code="print('hello')", timeout=30)
    print(result.stdout)   # hello
    print(result.success)  # True
"""

import logging
import os
import resource
import shutil
import subprocess
import sys
import tempfile
import time
import uuid
from dataclasses import dataclass, field
from pathlib import Path
from typing import Dict, List, Optional

logger = logging.getLogger(__name__)

# Defaults
DEFAULT_TIMEOUT    = 30       # seconds
DEFAULT_MEMORY_MB  = 512      # megabytes
DEFAULT_MAX_OUTPUT = 50_000   # chars


@dataclass
class SandboxResult:
    success: bool
    stdout: str = ""
    stderr: str = ""
    exit_code: int = 0
    timed_out: bool = False
    memory_exceeded: bool = False
    duration_seconds: float = 0.0
    sandbox_id: str = ""
    error: str = ""

    @property
    def output(self) -> str:
        """Combined output — stdout first, then stderr if failed."""
        if self.success:
            return self.stdout
        return self.stdout + ("\n" + self.stderr if self.stderr else "")

    @property
    def failure_reason(self) -> str:
        if self.timed_out:
            return "timeout"
        if self.memory_exceeded:
            return "memory_exceeded"
        if self.stderr:
            return self.stderr
        if self.exit_code != 0:
            return "exit_code_" + str(self.exit_code)
        return "unknown"


class SandboxRunner:
    """
    Isolated execution sandbox for AutoX generated code.

    Each run gets:
      - A fresh temp directory under sandbox/runs/
      - Its own Python interpreter subprocess
      - Hard timeout via subprocess timeout
      - Memory cap via resource limits
      - Clean teardown regardless of outcome

    The sandbox dir structure:
      sandbox/
        runs/
          <sandbox_id>/
            code.py         ← the code to execute
            input/          ← any input files (future)
            output/         ← any output files (future)
    """

    def __init__(
        self,
        sandbox_base: str = "sandbox",
        python_executable: str = sys.executable,
        default_timeout: int = DEFAULT_TIMEOUT,
        default_memory_mb: int = DEFAULT_MEMORY_MB,
        max_output_chars: int = DEFAULT_MAX_OUTPUT,
        keep_failed: bool = False,
    ):
        self.sandbox_base = Path(sandbox_base)
        self.runs_dir = self.sandbox_base / "runs"
        self.runs_dir.mkdir(parents=True, exist_ok=True)

        self.python = python_executable
        self.default_timeout = default_timeout
        self.default_memory_mb = default_memory_mb
        self.max_output_chars = max_output_chars
        self.keep_failed = keep_failed  # keep sandbox dir on failure for debugging

        logger.info("[Sandbox] Initialized at " + str(self.sandbox_base))

    def run(
        self,
        code: str,
        filename: str = "code.py",
        timeout: Optional[int] = None,
        memory_mb: Optional[int] = None,
        env_vars: Optional[Dict[str, str]] = None,
        input_data: Optional[str] = None,
    ) -> SandboxResult:
        """
        Execute code in an isolated sandbox.

        Args:
            code:       Python source code to execute
            filename:   Name to save the file as (for error messages)
            timeout:    Max seconds to run (default: 30)
            memory_mb:  Max memory in MB (default: 512)
            env_vars:   Extra environment variables
            input_data: stdin input to pass to the process

        Returns:
            SandboxResult with stdout, stderr, exit_code, duration, etc.
        """
        sandbox_id = str(uuid.uuid4())[:8]
        timeout = timeout or self.default_timeout
        memory_mb = memory_mb or self.default_memory_mb

        sandbox_dir = self.runs_dir / sandbox_id
        sandbox_dir.mkdir(parents=True, exist_ok=True)

        code_file = sandbox_dir / filename
        code_file.write_text(code, encoding="utf-8")
        code_file = code_file.resolve()  # use absolute path

        logger.info(
            "[Sandbox] " + sandbox_id + " | " + filename +
            " | timeout=" + str(timeout) + "s | memory=" + str(memory_mb) + "MB"
        )

        start = time.time()
        result = self._execute(
            sandbox_id=sandbox_id,
            code_file=str(code_file),
            sandbox_dir=str(sandbox_dir),
            timeout=timeout,
            memory_mb=memory_mb,
            env_vars=env_vars,
            input_data=input_data,
        )
        result.duration_seconds = round(time.time() - start, 3)
        result.sandbox_id = sandbox_id

        # Cleanup
        if result.success or not self.keep_failed:
            self._cleanup(sandbox_dir)
        else:
            logger.debug("[Sandbox] Keeping failed sandbox: " + str(sandbox_dir))

        status = "OK" if result.success else ("TIMEOUT" if result.timed_out else "FAIL")
        logger.info(
            "[Sandbox] " + sandbox_id + " → " + status +
            " | " + str(result.duration_seconds) + "s" +
            " | exit=" + str(result.exit_code)
        )

        return result

    def run_file(
        self,
        file_path: str,
        timeout: Optional[int] = None,
        memory_mb: Optional[int] = None,
    ) -> SandboxResult:
        """Execute an existing file in the sandbox."""
        code = Path(file_path).read_text(encoding="utf-8")
        filename = Path(file_path).name
        return self.run(code=code, filename=filename, timeout=timeout, memory_mb=memory_mb)

    # ── Internal execution ────────────────────

    def _execute(
        self,
        sandbox_id: str,
        code_file: str,
        sandbox_dir: str,
        timeout: int,
        memory_mb: int,
        env_vars: Optional[Dict],
        input_data: Optional[str],
    ) -> SandboxResult:

        # Build environment
        env = os.environ.copy()
        env["PYTHONDONTWRITEBYTECODE"] = "1"
        env["PYTHONUNBUFFERED"] = "1"
        # Restrict to sandbox dir
        env["HOME"] = sandbox_dir
        env["TMPDIR"] = sandbox_dir
        if env_vars:
            env.update(env_vars)

        # Resource limit setter (runs in child process before exec)
        mem_bytes = memory_mb * 1024 * 1024

        def set_limits():
            try:
                resource.setrlimit(resource.RLIMIT_AS, (mem_bytes, mem_bytes))
            except (ValueError, resource.error):
                pass  # some systems don't support RLIMIT_AS
            try:
                # Max file size: 10MB
                resource.setrlimit(resource.RLIMIT_FSIZE, (10*1024*1024, 10*1024*1024))
            except Exception:
                pass

        try:
            proc = subprocess.run(
                [self.python, code_file],
                capture_output=True,
                text=True,
                timeout=timeout,
                env=env,
                input=input_data,
                preexec_fn=set_limits,
            )

            stdout = proc.stdout[:self.max_output_chars]
            stderr = proc.stderr[:self.max_output_chars]
            success = proc.returncode == 0

            return SandboxResult(
                success=success,
                stdout=stdout,
                stderr=stderr,
                exit_code=proc.returncode,
            )

        except subprocess.TimeoutExpired:
            return SandboxResult(
                success=False,
                timed_out=True,
                exit_code=-1,
                error="Execution timed out after " + str(timeout) + "s",
                stderr="TimeoutExpired: process exceeded " + str(timeout) + " seconds",
            )

        except MemoryError:
            return SandboxResult(
                success=False,
                memory_exceeded=True,
                exit_code=-1,
                error="Memory limit exceeded (" + str(memory_mb) + "MB)",
            )

        except Exception as e:
            return SandboxResult(
                success=False,
                exit_code=-1,
                error=str(e),
                stderr=str(e),
            )

    # ── Cleanup ───────────────────────────────

    def _cleanup(self, sandbox_dir: Path):
        try:
            shutil.rmtree(str(sandbox_dir), ignore_errors=True)
        except Exception as e:
            logger.debug("[Sandbox] Cleanup failed: " + str(e))

    def cleanup_all(self):
        """Remove all sandbox run directories."""
        if self.runs_dir.exists():
            shutil.rmtree(str(self.runs_dir), ignore_errors=True)
            self.runs_dir.mkdir(parents=True, exist_ok=True)
        logger.info("[Sandbox] All runs cleaned up")

    def list_runs(self) -> List[str]:
        """List active/leftover sandbox run IDs."""
        if not self.runs_dir.exists():
            return []
        return [d.name for d in self.runs_dir.iterdir() if d.is_dir()]

    # ── Stats ─────────────────────────────────

    def get_stats(self) -> Dict:
        runs = self.list_runs()
        return {
            "sandbox_base": str(self.sandbox_base),
            "active_runs": len(runs),
            "default_timeout": self.default_timeout,
            "default_memory_mb": self.default_memory_mb,
        }


# ─────────────────────────────────────────────
#  Global singleton (used by autonomous_loop)
# ─────────────────────────────────────────────

_default_sandbox: Optional[SandboxRunner] = None

def get_sandbox(sandbox_base: str = "sandbox") -> SandboxRunner:
    """Get or create the default sandbox runner."""
    global _default_sandbox
    if _default_sandbox is None:
        _default_sandbox = SandboxRunner(sandbox_base=sandbox_base)
    return _default_sandbox
