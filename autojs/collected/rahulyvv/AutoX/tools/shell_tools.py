"""
AutoX Shell Tools — Terminal command execution.

Lets AutoX run shell commands safely:
  - Whitelisted commands only
  - Timeout enforced
  - Working directory controlled
  - Output captured

Usage:
    shell = ShellTools(cwd="/path/to/project")
    result = shell.run("pip install flask")
    result = shell.run("ls -la")
"""

import logging
import subprocess
from dataclasses import dataclass
from pathlib import Path
from typing import Dict, List, Optional

logger = logging.getLogger(__name__)

# Safe commands AutoX is allowed to run
ALLOWED_COMMANDS = {
    "ls", "cat", "head", "tail", "wc", "grep", "find",
    "pip", "pip3", "python", "python3",
    "git", "mkdir", "cp", "mv", "rm",
    "echo", "pwd", "which", "env",
    "curl", "wget",
    "pytest", "python -m pytest",
    "npm", "node",
}

BLOCKED_PATTERNS = [
    "sudo", "rm -rf /", "dd if=", "> /dev/",
    "chmod 777 /", "curl | bash", "wget | bash",
]


@dataclass
class ShellResult:
    success: bool
    stdout: str = ""
    stderr: str = ""
    exit_code: int = 0
    timed_out: bool = False
    command: str = ""
    blocked: bool = False


class ShellTools:
    """Safe shell command executor for AutoX."""

    def __init__(
        self,
        cwd: str = ".",
        timeout: int = 30,
        allow_all: bool = False,
    ):
        self.cwd = Path(cwd).resolve()
        self.timeout = timeout
        self.allow_all = allow_all

    def run(self, command: str, cwd: Optional[str] = None) -> ShellResult:
        """Run a shell command safely."""
        work_dir = str(Path(cwd).resolve() if cwd else self.cwd)

        # Safety check
        if not self.allow_all:
            blocked, reason = self._is_blocked(command)
            if blocked:
                logger.warning("[ShellTools] Blocked: " + command + " | " + reason)
                return ShellResult(
                    success=False,
                    blocked=True,
                    command=command,
                    stderr="Command blocked: " + reason,
                )

        logger.info("[ShellTools] Running: " + command)
        try:
            result = subprocess.run(
                command,
                shell=True,
                capture_output=True,
                text=True,
                cwd=work_dir,
                timeout=self.timeout,
            )
            return ShellResult(
                success=result.returncode == 0,
                stdout=result.stdout[:10000],
                stderr=result.stderr[:2000],
                exit_code=result.returncode,
                command=command,
            )
        except subprocess.TimeoutExpired:
            return ShellResult(
                success=False,
                timed_out=True,
                command=command,
                stderr="Command timed out after " + str(self.timeout) + "s",
            )
        except Exception as e:
            return ShellResult(success=False, command=command, stderr=str(e))

    def pip_install(self, package: str) -> ShellResult:
        return self.run("pip3 install " + package)

    def list_files(self, path: str = ".") -> ShellResult:
        return self.run("ls -la " + path)

    def read_file(self, path: str) -> ShellResult:
        return self.run("cat " + path)

    def run_python(self, script: str, cwd: Optional[str] = None) -> ShellResult:
        return self.run("python3 " + script, cwd=cwd)

    def _is_blocked(self, command: str) -> tuple:
        cmd_lower = command.lower().strip()
        for pattern in BLOCKED_PATTERNS:
            if pattern in cmd_lower:
                return True, "matches blocked pattern: " + pattern
        first_word = cmd_lower.split()[0] if cmd_lower.split() else ""
        if first_word and first_word not in ALLOWED_COMMANDS:
            # Allow if it starts with allowed prefix
            allowed = any(cmd_lower.startswith(a) for a in ALLOWED_COMMANDS)
            if not allowed:
                return True, "command not in allowlist: " + first_word
        return False, ""
