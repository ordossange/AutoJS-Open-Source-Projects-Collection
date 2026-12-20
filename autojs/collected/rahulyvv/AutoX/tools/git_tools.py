"""
AutoX Git Tools — Version control for the agent.

Lets AutoX commit its own work, create branches,
check status, and manage the project history.

Usage:
    git = GitTools(repo_path="/path/to/project")
    git.add_all()
    git.commit("add Flask API with users endpoint")
    git.status()
"""

import logging
import subprocess
from dataclasses import dataclass
from pathlib import Path
from typing import List, Optional

logger = logging.getLogger(__name__)


@dataclass
class GitResult:
    success: bool
    output: str = ""
    error: str = ""
    command: str = ""


class GitTools:
    """Git operations for AutoX."""

    def __init__(self, repo_path: str = "."):
        self.repo = Path(repo_path).resolve()
        logger.info("[GitTools] Repo: " + str(self.repo))

    def _run(self, *args) -> GitResult:
        cmd = ["git"] + list(args)
        cmd_str = " ".join(cmd)
        try:
            result = subprocess.run(
                cmd, capture_output=True, text=True,
                cwd=str(self.repo), timeout=30
            )
            success = result.returncode == 0
            output = (result.stdout or "").strip()
            error  = (result.stderr or "").strip()
            if not success:
                logger.warning("[GitTools] " + cmd_str + " → " + error[:100])
            else:
                logger.info("[GitTools] " + cmd_str + " → OK")
            return GitResult(success=success, output=output, error=error, command=cmd_str)
        except subprocess.TimeoutExpired:
            return GitResult(success=False, error="Git command timed out", command=cmd_str)
        except FileNotFoundError:
            return GitResult(success=False, error="Git not installed", command=cmd_str)
        except Exception as e:
            return GitResult(success=False, error=str(e), command=cmd_str)

    def status(self) -> GitResult:
        return self._run("status", "--short")

    def add(self, *files) -> GitResult:
        return self._run("add", *files)

    def add_all(self) -> GitResult:
        return self._run("add", "-A")

    def commit(self, message: str, author: str = "AutoX <autox@local>") -> GitResult:
        return self._run("commit", "--author=" + author, "-m", message)

    def add_and_commit(self, message: str) -> GitResult:
        self.add_all()
        return self.commit(message)

    def log(self, n: int = 5) -> GitResult:
        return self._run("log", "--oneline", "-" + str(n))

    def diff(self, file: Optional[str] = None) -> GitResult:
        if file:
            return self._run("diff", file)
        return self._run("diff", "--stat")

    def branch(self) -> GitResult:
        return self._run("branch", "-a")

    def create_branch(self, name: str) -> GitResult:
        return self._run("checkout", "-b", name)

    def checkout(self, branch: str) -> GitResult:
        return self._run("checkout", branch)

    def is_repo(self) -> bool:
        return self._run("rev-parse", "--git-dir").success

    def init(self) -> GitResult:
        return self._run("init")

    def get_current_branch(self) -> str:
        result = self._run("branch", "--show-current")
        return result.output if result.success else "unknown"

    def has_changes(self) -> bool:
        result = self.status()
        return bool(result.output.strip())

    def auto_commit(self, task: str) -> GitResult:
        """
        Auto-commit all changes with a descriptive message.
        Called by AutoX after successful task completion.
        """
        if not self.has_changes():
            return GitResult(success=True, output="Nothing to commit")
        self.add_all()
        message = "autox: " + task[:60]
        return self.commit(message)
