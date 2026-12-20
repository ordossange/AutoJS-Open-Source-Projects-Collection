"""
AutoX File Tools — File system operations.

Gives AutoX ability to manage files and directories:
  - Read, write, copy, move, delete
  - Search for files by pattern
  - Check file existence and size
  - Create directory structures
"""

import logging
import os
import shutil
from dataclasses import dataclass
from pathlib import Path
from typing import List, Optional

logger = logging.getLogger(__name__)


@dataclass
class FileResult:
    success: bool
    output: str = ""
    error: str = ""
    data: Optional[str] = None


class FileTools:
    """File system tools for AutoX."""

    def __init__(self, base_dir: str = "."):
        self.base = Path(base_dir).resolve()

    def read(self, path: str) -> FileResult:
        try:
            content = (self.base / path).read_text(encoding="utf-8")
            return FileResult(success=True, data=content, output=str(len(content)) + " chars")
        except Exception as e:
            return FileResult(success=False, error=str(e))

    def write(self, path: str, content: str) -> FileResult:
        try:
            full = self.base / path
            full.parent.mkdir(parents=True, exist_ok=True)
            full.write_text(content, encoding="utf-8")
            return FileResult(success=True, output="Written: " + str(full))
        except Exception as e:
            return FileResult(success=False, error=str(e))

    def delete(self, path: str) -> FileResult:
        try:
            full = self.base / path
            if full.is_dir():
                shutil.rmtree(str(full))
            else:
                full.unlink()
            return FileResult(success=True, output="Deleted: " + path)
        except Exception as e:
            return FileResult(success=False, error=str(e))

    def copy(self, src: str, dst: str) -> FileResult:
        try:
            shutil.copy2(str(self.base / src), str(self.base / dst))
            return FileResult(success=True, output="Copied: " + src + " → " + dst)
        except Exception as e:
            return FileResult(success=False, error=str(e))

    def move(self, src: str, dst: str) -> FileResult:
        try:
            shutil.move(str(self.base / src), str(self.base / dst))
            return FileResult(success=True, output="Moved: " + src + " → " + dst)
        except Exception as e:
            return FileResult(success=False, error=str(e))

    def exists(self, path: str) -> bool:
        return (self.base / path).exists()

    def list_dir(self, path: str = ".") -> List[str]:
        try:
            return [str(p.relative_to(self.base)) for p in (self.base / path).iterdir()]
        except Exception:
            return []

    def find(self, pattern: str) -> List[str]:
        try:
            return [str(p.relative_to(self.base)) for p in self.base.rglob(pattern)]
        except Exception:
            return []

    def mkdir(self, path: str) -> FileResult:
        try:
            (self.base / path).mkdir(parents=True, exist_ok=True)
            return FileResult(success=True, output="Created: " + path)
        except Exception as e:
            return FileResult(success=False, error=str(e))

    def size(self, path: str) -> int:
        try:
            return (self.base / path).stat().st_size
        except Exception:
            return 0
