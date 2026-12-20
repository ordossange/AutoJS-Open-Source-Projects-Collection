"""
AutoX Repo Scanner — Project structure awareness.

Scans a project directory and builds a complete map of:
  - All source files with content
  - Project type detection (Flask, Django, FastAPI, CLI, etc.)
  - Dependency analysis (imports, requirements.txt)
  - File relationships (what imports what)
  - Entry points

This feeds directly into the LLM prompt so AutoX understands
the existing codebase before generating or modifying code.
"""

import ast
import json
import logging
import os
from dataclasses import dataclass, field
from pathlib import Path
from typing import Dict, List, Optional, Set

logger = logging.getLogger(__name__)

# Files to always skip
IGNORE_DIRS = {
    ".git", "__pycache__", ".venv", "venv", "env", "node_modules",
    ".idea", ".vscode", "dist", "build", ".eggs", "*.egg-info",
    "sandbox", "memory", ".mypy_cache", ".pytest_cache",
}

IGNORE_EXTENSIONS = {
    ".pyc", ".pyo", ".pyd", ".so", ".dll", ".dylib",
    ".jpg", ".jpeg", ".png", ".gif", ".ico", ".svg",
    ".mp3", ".mp4", ".zip", ".tar", ".gz", ".db",
    ".sqlite", ".sqlite3",
}

# Max file size to read (bytes)
MAX_FILE_SIZE = 50_000


@dataclass
class FileInfo:
    path: str           # relative path from project root
    abs_path: str       # absolute path
    extension: str
    size: int
    content: str = ""
    imports: List[str] = field(default_factory=list)
    functions: List[str] = field(default_factory=list)
    classes: List[str] = field(default_factory=list)
    is_entry_point: bool = False


@dataclass
class ProjectMap:
    root: str
    project_type: str           # flask, django, fastapi, cli, library, unknown
    files: List[FileInfo] = field(default_factory=list)
    entry_points: List[str] = field(default_factory=list)
    dependencies: List[str] = field(default_factory=list)
    structure_summary: str = ""
    total_files: int = 0
    total_lines: int = 0

    def get_file(self, path: str) -> Optional[FileInfo]:
        for f in self.files:
            if f.path == path or f.path.endswith(path):
                return f
        return None

    def python_files(self) -> List[FileInfo]:
        return [f for f in self.files if f.extension == ".py"]

    def get_context_for_llm(self, max_chars: int = 8000) -> str:
        """Build a compact project context string for LLM injection."""
        lines = [
            "=== PROJECT CONTEXT ===",
            "Type: " + self.project_type,
            "Root: " + self.root,
            "Files: " + str(self.total_files) + " | Lines: " + str(self.total_lines),
            "",
            "STRUCTURE:",
            self.structure_summary,
            "",
        ]

        if self.dependencies:
            lines.append("DEPENDENCIES: " + ", ".join(self.dependencies[:20]))
            lines.append("")

        if self.entry_points:
            lines.append("ENTRY POINTS: " + ", ".join(self.entry_points))
            lines.append("")

        lines.append("FILE CONTENTS:")
        used = sum(len(l) for l in lines)

        for f in self.files:
            if not f.content:
                continue
            header = "\n--- " + f.path + " ---\n"
            content = f.content[:3000]
            chunk = header + content + "\n"
            if used + len(chunk) > max_chars:
                lines.append("\n[... " + str(len(self.files)) + " files total, truncated for context ...]")
                break
            lines.append(chunk)
            used += len(chunk)

        lines.append("=== END PROJECT CONTEXT ===")
        return "\n".join(lines)


class RepoScanner:
    """
    Scans a project directory and returns a ProjectMap.

    Usage:
        scanner = RepoScanner()
        project = scanner.scan("/path/to/project")
        context = project.get_context_for_llm()
        # Inject context into LLM prompt
    """

    def __init__(self, max_file_size: int = MAX_FILE_SIZE):
        self.max_file_size = max_file_size

    def scan(self, root_path: str, focus_extensions: Optional[List[str]] = None) -> ProjectMap:
        """
        Scan a project directory and return a complete ProjectMap.

        Args:
            root_path: Absolute path to the project root
            focus_extensions: If set, only scan these extensions (e.g. ['.py'])
        """
        root = Path(root_path).resolve()
        if not root.exists():
            logger.error("[RepoScanner] Path does not exist: " + str(root))
            return ProjectMap(root=str(root), project_type="unknown")

        logger.info("[RepoScanner] Scanning: " + str(root))

        files = self._collect_files(root, focus_extensions)
        dependencies = self._read_dependencies(root)
        project_type = self._detect_project_type(root, files, dependencies)
        entry_points = self._find_entry_points(files, project_type)
        structure_summary = self._build_structure(root, files)

        total_lines = sum(
            f.content.count("\n") for f in files if f.content
        )

        project = ProjectMap(
            root=str(root),
            project_type=project_type,
            files=files,
            entry_points=entry_points,
            dependencies=dependencies,
            structure_summary=structure_summary,
            total_files=len(files),
            total_lines=total_lines,
        )

        logger.info(
            "[RepoScanner] Done: " + str(len(files)) + " files | " +
            str(total_lines) + " lines | type=" + project_type
        )
        return project

    def scan_file(self, file_path: str) -> Optional[FileInfo]:
        """Scan a single file and return its FileInfo."""
        path = Path(file_path).resolve()
        if not path.exists():
            return None
        return self._read_file(path, path.parent)

    # ── File Collection ───────────────────────

    def _collect_files(
        self,
        root: Path,
        focus_extensions: Optional[List[str]] = None
    ) -> List[FileInfo]:
        files = []
        for abs_path in sorted(root.rglob("*")):
            if not abs_path.is_file():
                continue
            if self._should_skip(abs_path, root):
                continue
            ext = abs_path.suffix.lower()
            if focus_extensions and ext not in focus_extensions:
                continue
            if ext in IGNORE_EXTENSIONS:
                continue
            info = self._read_file(abs_path, root)
            if info:
                files.append(info)
        return files

    def _should_skip(self, path: Path, root: Path) -> bool:
        for part in path.parts:
            if part in IGNORE_DIRS:
                return True
            if part.endswith(".egg-info"):
                return True
        return False

    def _read_file(self, abs_path: Path, root: Path) -> Optional[FileInfo]:
        try:
            size = abs_path.stat().st_size
            if size > self.max_file_size:
                content = "[file too large: " + str(size) + " bytes]"
            else:
                content = abs_path.read_text(encoding="utf-8", errors="ignore")

            rel_path = str(abs_path.relative_to(root))
            ext = abs_path.suffix.lower()

            info = FileInfo(
                path=rel_path,
                abs_path=str(abs_path),
                extension=ext,
                size=size,
                content=content,
            )

            if ext == ".py" and size <= self.max_file_size:
                self._analyze_python(info, content)

            return info
        except Exception as e:
            logger.debug("[RepoScanner] Could not read " + str(abs_path) + ": " + str(e))
            return None

    # ── Python Analysis ───────────────────────

    def _analyze_python(self, info: FileInfo, content: str):
        """Extract imports, functions, classes from Python source."""
        try:
            tree = ast.parse(content)
            for node in ast.walk(tree):
                if isinstance(node, ast.Import):
                    for alias in node.names:
                        info.imports.append(alias.name)
                elif isinstance(node, ast.ImportFrom):
                    if node.module:
                        info.imports.append(node.module)
                elif isinstance(node, ast.FunctionDef):
                    if node.col_offset == 0:  # top-level only
                        info.functions.append(node.name)
                elif isinstance(node, ast.ClassDef):
                    info.classes.append(node.name)

            # Check if entry point
            if "__main__" in content or "app.run" in content or "if __name__" in content:
                info.is_entry_point = True

        except SyntaxError:
            pass
        except Exception as e:
            logger.debug("[RepoScanner] AST analysis failed for " + info.path + ": " + str(e))

    # ── Project Type Detection ────────────────

    def _detect_project_type(
        self,
        root: Path,
        files: List[FileInfo],
        dependencies: List[str]
    ) -> str:
        all_imports: Set[str] = set()
        all_content = ""
        for f in files:
            if f.extension == ".py":
                all_imports.update(f.imports)
                all_content += f.content[:500]

        deps_lower = [d.lower() for d in dependencies]
        imports_lower = {i.lower() for i in all_imports}

        if "flask" in deps_lower or "flask" in imports_lower:
            return "flask"
        if "django" in deps_lower or "django" in imports_lower:
            return "django"
        if "fastapi" in deps_lower or "fastapi" in imports_lower:
            return "fastapi"
        if "streamlit" in deps_lower or "streamlit" in imports_lower:
            return "streamlit"
        if "pygame" in deps_lower or "pygame" in imports_lower:
            return "pygame"
        if (root / "setup.py").exists() or (root / "pyproject.toml").exists():
            return "library"
        if any(f.is_entry_point for f in files):
            return "cli"
        return "python"

    # ── Dependencies ──────────────────────────

    def _read_dependencies(self, root: Path) -> List[str]:
        deps = []

        req_file = root / "requirements.txt"
        if req_file.exists():
            try:
                content = req_file.read_text(encoding="utf-8")
                for line in content.splitlines():
                    line = line.strip()
                    if line and not line.startswith("#"):
                        pkg = line.split("==")[0].split(">=")[0].split("<=")[0].strip()
                        if pkg:
                            deps.append(pkg)
            except Exception:
                pass

        pyproject = root / "pyproject.toml"
        if pyproject.exists():
            try:
                content = pyproject.read_text(encoding="utf-8")
                for line in content.splitlines():
                    if "dependencies" in line.lower() and "=" in line:
                        pass
            except Exception:
                pass

        return deps

    # ── Entry Points ──────────────────────────

    def _find_entry_points(self, files: List[FileInfo], project_type: str) -> List[str]:
        entry_points = []
        priority_names = {"main.py", "app.py", "run.py", "server.py", "manage.py", "cli.py"}

        for f in files:
            if f.extension != ".py":
                continue
            filename = Path(f.path).name
            if filename in priority_names or f.is_entry_point:
                entry_points.append(f.path)

        return entry_points

    # ── Structure Summary ─────────────────────

    def _build_structure(self, root: Path, files: List[FileInfo]) -> str:
        """Build a tree-like structure summary."""
        lines = []
        dirs_seen = set()

        for f in files:
            parts = Path(f.path).parts
            for i in range(len(parts) - 1):
                dir_path = "/".join(parts[:i+1])
                if dir_path not in dirs_seen:
                    dirs_seen.add(dir_path)
                    lines.append("  " * i + parts[i] + "/")
            indent = "  " * (len(parts) - 1)
            filename = parts[-1]
            extra = ""
            if f.extension == ".py":
                info = f
                if info.classes:
                    extra += " [" + ", ".join(info.classes[:2]) + "]"
                elif info.functions:
                    extra += " (" + ", ".join(info.functions[:3]) + ")"
            lines.append(indent + filename + extra)

        return "\n".join(lines)


# ── Convenience Functions ─────────────────────

def scan_project(path: str) -> ProjectMap:
    """Quick scan of a project directory."""
    return RepoScanner().scan(path)


def get_project_context(path: str, max_chars: int = 8000) -> str:
    """Scan and return LLM-ready context string."""
    project = RepoScanner().scan(path)
    return project.get_context_for_llm(max_chars=max_chars)


def find_file_in_project(project: ProjectMap, filename: str) -> Optional[FileInfo]:
    """Find a file by name within a scanned project."""
    for f in project.files:
        if Path(f.path).name == filename:
            return f
    return None
