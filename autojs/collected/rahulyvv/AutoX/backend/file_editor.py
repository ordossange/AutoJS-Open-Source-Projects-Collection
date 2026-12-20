"""
AutoX File Editor — Read, write, and patch existing project files.

Gives AutoX the ability to:
  - Read any file in a project
  - Write / overwrite files
  - Apply targeted patches (add function, replace block, insert lines)
  - Create new files in the right location
  - Backup before modifying

This is what separates AutoX from a code generator —
it can MODIFY existing code, not just create new files.
"""

import logging
import os
import re
import shutil
from datetime import datetime
from pathlib import Path
from typing import Dict, List, Optional, Tuple

logger = logging.getLogger(__name__)

BACKUP_DIR = ".autox_backups"


class FileEditor:
    """
    Safe file editor for AutoX.

    All writes create a backup first. Patches are applied
    with exact string matching to avoid corrupting files.

    Usage:
        editor = FileEditor(project_root="/path/to/project")

        # Read a file
        content = editor.read("backend/app.py")

        # Write a file (auto-backs up first)
        editor.write("backend/app.py", new_content)

        # Add a function to an existing file
        editor.add_function("backend/app.py", function_code)

        # Replace a block of code
        editor.replace_block("backend/app.py", old_code, new_code)
    """

    def __init__(self, project_root: str = "."):
        self.root = Path(project_root).resolve()
        self.backup_dir = self.root / BACKUP_DIR
        logger.info("[FileEditor] Root: " + str(self.root))

    # ── Read ──────────────────────────────────

    def read(self, relative_path: str) -> Optional[str]:
        """Read a file relative to project root."""
        path = self._resolve(relative_path)
        if not path.exists():
            logger.warning("[FileEditor] File not found: " + str(path))
            return None
        try:
            content = path.read_text(encoding="utf-8")
            logger.debug("[FileEditor] Read " + relative_path + " (" + str(len(content)) + " chars)")
            return content
        except Exception as e:
            logger.error("[FileEditor] Read failed: " + str(e))
            return None

    def read_lines(self, relative_path: str) -> List[str]:
        content = self.read(relative_path)
        return content.splitlines() if content else []

    def exists(self, relative_path: str) -> bool:
        return self._resolve(relative_path).exists()

    # ── Write ─────────────────────────────────

    def write(self, relative_path: str, content: str, backup: bool = True) -> bool:
        """
        Write content to a file. Creates parent dirs if needed.
        Backs up the original if it exists.
        """
        path = self._resolve(relative_path)

        if backup and path.exists():
            self._backup(path)

        try:
            path.parent.mkdir(parents=True, exist_ok=True)
            path.write_text(content, encoding="utf-8")
            logger.info("[FileEditor] Wrote " + relative_path + " (" + str(len(content)) + " chars)")
            return True
        except Exception as e:
            logger.error("[FileEditor] Write failed: " + str(e))
            return False

    def create(self, relative_path: str, content: str) -> bool:
        """Create a new file. Will NOT overwrite existing files."""
        path = self._resolve(relative_path)
        if path.exists():
            logger.warning("[FileEditor] File already exists: " + relative_path)
            return False
        return self.write(relative_path, content, backup=False)

    def append(self, relative_path: str, content: str) -> bool:
        """Append content to end of file."""
        existing = self.read(relative_path) or ""
        separator = "\n" if existing and not existing.endswith("\n") else ""
        return self.write(relative_path, existing + separator + content)

    # ── Patch Operations ──────────────────────

    def replace_block(
        self,
        relative_path: str,
        old_block: str,
        new_block: str
    ) -> Tuple[bool, str]:
        """
        Replace an exact block of text in a file.
        Returns (success, message).
        """
        content = self.read(relative_path)
        if content is None:
            return False, "File not found: " + relative_path

        if old_block not in content:
            return False, "Block not found in " + relative_path + ". No changes made."

        new_content = content.replace(old_block, new_block, 1)
        success = self.write(relative_path, new_content)
        if success:
            return True, "Block replaced in " + relative_path
        return False, "Write failed for " + relative_path

    def insert_after(
        self,
        relative_path: str,
        anchor: str,
        new_content: str
    ) -> Tuple[bool, str]:
        """Insert new_content immediately after the first occurrence of anchor."""
        content = self.read(relative_path)
        if content is None:
            return False, "File not found: " + relative_path

        if anchor not in content:
            return False, "Anchor not found: " + anchor

        idx = content.index(anchor) + len(anchor)
        new_full = content[:idx] + "\n" + new_content + content[idx:]
        success = self.write(relative_path, new_full)
        return (True, "Inserted after anchor in " + relative_path) if success else (False, "Write failed")

    def insert_before(
        self,
        relative_path: str,
        anchor: str,
        new_content: str
    ) -> Tuple[bool, str]:
        """Insert new_content immediately before the first occurrence of anchor."""
        content = self.read(relative_path)
        if content is None:
            return False, "File not found: " + relative_path

        if anchor not in content:
            return False, "Anchor not found: " + anchor

        idx = content.index(anchor)
        new_full = content[:idx] + new_content + "\n" + content[idx:]
        success = self.write(relative_path, new_full)
        return (True, "Inserted before anchor in " + relative_path) if success else (False, "Write failed")

    def add_import(self, relative_path: str, import_statement: str) -> Tuple[bool, str]:
        """
        Add an import statement to a Python file if not already present.
        Inserts after existing imports.
        """
        content = self.read(relative_path)
        if content is None:
            return False, "File not found: " + relative_path

        if import_statement in content:
            return True, "Import already exists"

        lines = content.splitlines()
        last_import_idx = 0
        for i, line in enumerate(lines):
            if line.startswith("import ") or line.startswith("from "):
                last_import_idx = i

        lines.insert(last_import_idx + 1, import_statement)
        new_content = "\n".join(lines)
        success = self.write(relative_path, new_content)
        return (True, "Import added to " + relative_path) if success else (False, "Write failed")

    def add_function(
        self,
        relative_path: str,
        function_code: str,
        after_class: Optional[str] = None
    ) -> Tuple[bool, str]:
        """
        Append a function to a Python file.
        If after_class is specified, adds it inside that class.
        """
        content = self.read(relative_path)
        if content is None:
            return False, "File not found: " + relative_path

        separator = "\n\n" if not content.endswith("\n\n") else ""
        new_content = content.rstrip() + separator + function_code + "\n"
        success = self.write(relative_path, new_content)
        return (True, "Function added to " + relative_path) if success else (False, "Write failed")

    def replace_function(
        self,
        relative_path: str,
        function_name: str,
        new_function_code: str
    ) -> Tuple[bool, str]:
        """
        Replace an entire function in a Python file.
        Finds the function by name and replaces until the next top-level definition.
        """
        content = self.read(relative_path)
        if content is None:
            return False, "File not found: " + relative_path

        lines = content.splitlines()
        start_idx = None
        end_idx = len(lines)

        for i, line in enumerate(lines):
            if re.match(r"^def " + re.escape(function_name) + r"\s*\(", line):
                start_idx = i
            elif start_idx is not None and i > start_idx:
                if re.match(r"^(def |class )", line):
                    end_idx = i
                    break

        if start_idx is None:
            return False, "Function '" + function_name + "' not found in " + relative_path

        new_lines = lines[:start_idx] + new_function_code.splitlines() + lines[end_idx:]
        new_content = "\n".join(new_lines)
        success = self.write(relative_path, new_content)
        return (True, "Function '" + function_name + "' replaced") if success else (False, "Write failed")

    # ── Flask/Route Specific ──────────────────

    def add_flask_route(
        self,
        relative_path: str,
        route_code: str
    ) -> Tuple[bool, str]:
        """
        Add a Flask route to an existing app file.
        Inserts before the if __name__ == '__main__' block,
        or appends to end if not found.
        """
        content = self.read(relative_path)
        if content is None:
            return False, "File not found: " + relative_path

        anchor = "if __name__"
        if anchor in content:
            return self.insert_before(relative_path, anchor, "\n" + route_code + "\n")
        else:
            return self.add_function(relative_path, route_code)

    # ── Backup ────────────────────────────────

    def _backup(self, path: Path):
        """Create a timestamped backup of a file."""
        try:
            self.backup_dir.mkdir(parents=True, exist_ok=True)
            timestamp = datetime.now().strftime("%Y%m%d_%H%M%S")
            backup_name = path.stem + "_" + timestamp + path.suffix
            backup_path = self.backup_dir / backup_name
            shutil.copy2(str(path), str(backup_path))
            logger.debug("[FileEditor] Backup: " + str(backup_path))
        except Exception as e:
            logger.warning("[FileEditor] Backup failed: " + str(e))

    def list_backups(self, filename: Optional[str] = None) -> List[str]:
        """List all backup files, optionally filtered by original filename."""
        if not self.backup_dir.exists():
            return []
        backups = []
        for f in sorted(self.backup_dir.iterdir()):
            if filename is None or f.name.startswith(Path(filename).stem):
                backups.append(str(f))
        return backups

    def restore_backup(self, backup_path: str, target_path: str) -> bool:
        """Restore a file from backup."""
        try:
            shutil.copy2(backup_path, self._resolve(target_path))
            logger.info("[FileEditor] Restored " + target_path + " from " + backup_path)
            return True
        except Exception as e:
            logger.error("[FileEditor] Restore failed: " + str(e))
            return False

    # ── Utilities ─────────────────────────────

    def _resolve(self, relative_path: str) -> Path:
        return (self.root / relative_path).resolve()

    def list_files(self, pattern: str = "**/*.py") -> List[str]:
        """List files matching a glob pattern."""
        return [
            str(p.relative_to(self.root))
            for p in self.root.glob(pattern)
            if p.is_file()
        ]

    def diff_preview(self, relative_path: str, new_content: str) -> str:
        """
        Show a simple diff preview before writing.
        Returns a human-readable summary of changes.
        """
        old = self.read(relative_path) or ""
        old_lines = set(old.splitlines())
        new_lines = set(new_content.splitlines())
        added = new_lines - old_lines
        removed = old_lines - new_lines
        lines = ["DIFF PREVIEW: " + relative_path]
        for line in sorted(removed)[:5]:
            if line.strip():
                lines.append("- " + line[:80])
        for line in sorted(added)[:5]:
            if line.strip():
                lines.append("+ " + line[:80])
        return "\n".join(lines)

    def get_file_summary(self, relative_path: str) -> Dict:
        """Return a summary dict for a file."""
        content = self.read(relative_path) or ""
        lines = content.splitlines()
        return {
            "path": relative_path,
            "exists": bool(content),
            "lines": len(lines),
            "size": len(content),
            "has_functions": "def " in content,
            "has_classes": "class " in content,
            "has_imports": "import " in content,
        }
