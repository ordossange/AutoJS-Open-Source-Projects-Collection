"""
AutoX Tool Registry — Central tool management.

Registers all available tools and exposes them to:
  - The autonomous loop (for agent use)
  - The API gateway (for external calls)
  - The LLM context (so agent knows what tools exist)

Adding a new tool = add it here. That's it.
"""

import logging
from typing import Any, Callable, Dict, List, Optional

logger = logging.getLogger(__name__)


class ToolRegistry:
    """
    Central registry for all AutoX tools.

    Usage:
        registry = ToolRegistry(project_root="/path/to/project")
        result = registry.call("web_search", query="flask tutorial")
        result = registry.call("git_commit", message="add users API")
        context = registry.tools_context()  # inject into LLM
    """

    def __init__(self, project_root: str = "."):
        self.project_root = project_root
        self._tools: Dict[str, Dict] = {}
        self._instances: Dict[str, Any] = {}
        self._register_all()

    def _register_all(self):
        """Register all available tools."""

        # Web Search
        self._register(
            name="web_search",
            description="Search the internet for information, documentation, code examples",
            parameters={"query": "search query string", "max_results": "number of results (default 5)"},
            handler=self._handle_web_search,
        )

        # Git
        self._register(
            name="git_status",
            description="Check git repository status — what files changed",
            parameters={},
            handler=self._handle_git_status,
        )
        self._register(
            name="git_commit",
            description="Commit all changes to git with a message",
            parameters={"message": "commit message"},
            handler=self._handle_git_commit,
        )
        self._register(
            name="git_log",
            description="Show recent git commit history",
            parameters={"n": "number of commits to show (default 5)"},
            handler=self._handle_git_log,
        )

        # Shell
        self._register(
            name="shell_run",
            description="Run a terminal command (whitelisted commands only)",
            parameters={"command": "shell command to run", "cwd": "working directory (optional)"},
            handler=self._handle_shell_run,
        )
        self._register(
            name="pip_install",
            description="Install a Python package with pip",
            parameters={"package": "package name to install"},
            handler=self._handle_pip_install,
        )

        # File
        self._register(
            name="file_read",
            description="Read the contents of a file",
            parameters={"path": "file path relative to project root"},
            handler=self._handle_file_read,
        )
        self._register(
            name="file_write",
            description="Write content to a file (creates if not exists)",
            parameters={"path": "file path", "content": "content to write"},
            handler=self._handle_file_write,
        )
        self._register(
            name="file_list",
            description="List files in a directory",
            parameters={"path": "directory path (default: project root)"},
            handler=self._handle_file_list,
        )
        self._register(
            name="file_find",
            description="Find files matching a pattern",
            parameters={"pattern": "glob pattern e.g. *.py"},
            handler=self._handle_file_find,
        )

        logger.info("[ToolRegistry] " + str(len(self._tools)) + " tools registered")

    def _register(self, name: str, description: str, parameters: Dict, handler: Callable):
        self._tools[name] = {
            "name": name,
            "description": description,
            "parameters": parameters,
            "handler": handler,
        }

    def call(self, tool_name: str, **kwargs) -> Dict:
        """Call a tool by name with keyword arguments."""
        if tool_name not in self._tools:
            return {"success": False, "error": "Unknown tool: " + tool_name}
        try:
            handler = self._tools[tool_name]["handler"]
            result = handler(**kwargs)
            logger.info("[ToolRegistry] " + tool_name + " → " + ("OK" if result.get("success") else "FAIL"))
            return result
        except Exception as e:
            logger.error("[ToolRegistry] " + tool_name + " error: " + str(e))
            return {"success": False, "error": str(e)}

    def list_tools(self) -> List[Dict]:
        """List all registered tools."""
        return [
            {"name": t["name"], "description": t["description"], "parameters": t["parameters"]}
            for t in self._tools.values()
        ]

    def tools_context(self) -> str:
        """Generate LLM-ready tool list for injection into prompts."""
        lines = ["=== AVAILABLE TOOLS ==="]
        for tool in self._tools.values():
            lines.append("\nTOOL: " + tool["name"])
            lines.append("USE: " + tool["description"])
            if tool["parameters"]:
                for param, desc in tool["parameters"].items():
                    lines.append("  " + param + ": " + desc)
        lines.append("\n=== END TOOLS ===")
        return "\n".join(lines)

    # ── Lazy instance getters ─────────────────

    def _get_search(self):
        if "search" not in self._instances:
            from tools.web_search import WebSearch
            self._instances["search"] = WebSearch()
        return self._instances["search"]

    def _get_git(self):
        if "git" not in self._instances:
            from tools.git_tools import GitTools
            self._instances["git"] = GitTools(repo_path=self.project_root)
        return self._instances["git"]

    def _get_shell(self):
        if "shell" not in self._instances:
            from tools.shell_tools import ShellTools
            self._instances["shell"] = ShellTools(cwd=self.project_root)
        return self._instances["shell"]

    def _get_files(self):
        if "files" not in self._instances:
            from tools.file_tools import FileTools
            self._instances["files"] = FileTools(base_dir=self.project_root)
        return self._instances["files"]

    # ── Handlers ──────────────────────────────

    def _handle_web_search(self, query: str, max_results: int = 5) -> Dict:
        r = self._get_search().search(query, max_results)
        return {
            "success": r.success,
            "query": r.query,
            "answer": r.answer,
            "results": [res.to_dict() for res in r.results],
            "context": r.to_context(),
        }

    def _handle_git_status(self) -> Dict:
        r = self._get_git().status()
        return {"success": r.success, "output": r.output, "error": r.error}

    def _handle_git_commit(self, message: str) -> Dict:
        r = self._get_git().add_and_commit(message)
        return {"success": r.success, "output": r.output, "error": r.error}

    def _handle_git_log(self, n: int = 5) -> Dict:
        r = self._get_git().log(n)
        return {"success": r.success, "output": r.output}

    def _handle_shell_run(self, command: str, cwd: Optional[str] = None) -> Dict:
        r = self._get_shell().run(command, cwd=cwd)
        return {
            "success": r.success,
            "stdout": r.stdout,
            "stderr": r.stderr,
            "blocked": r.blocked,
            "timed_out": r.timed_out,
        }

    def _handle_pip_install(self, package: str) -> Dict:
        r = self._get_shell().pip_install(package)
        return {"success": r.success, "stdout": r.stdout, "stderr": r.stderr}

    def _handle_file_read(self, path: str) -> Dict:
        r = self._get_files().read(path)
        return {"success": r.success, "content": r.data, "error": r.error}

    def _handle_file_write(self, path: str, content: str) -> Dict:
        r = self._get_files().write(path, content)
        return {"success": r.success, "output": r.output, "error": r.error}

    def _handle_file_list(self, path: str = ".") -> Dict:
        files = self._get_files().list_dir(path)
        return {"success": True, "files": files, "count": len(files)}

    def _handle_file_find(self, pattern: str) -> Dict:
        files = self._get_files().find(pattern)
        return {"success": True, "files": files, "count": len(files)}


# ── Global instance ───────────────────────────

_registry: Optional[ToolRegistry] = None

def get_registry(project_root: str = ".") -> ToolRegistry:
    global _registry
    if _registry is None:
        _registry = ToolRegistry(project_root=project_root)
    return _registry
