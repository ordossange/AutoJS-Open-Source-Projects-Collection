from __future__ import annotations

import os
from pathlib import Path

from . import config as _config  # noqa: F401 - ensures server/.env is loaded before path resolution.

PROJECT_ROOT = Path(__file__).resolve().parents[2]
RUNTIME_DIR = PROJECT_ROOT / "runtime"
RUNTIME_DATA_DIR = RUNTIME_DIR / "data"


def project_path(path: str | os.PathLike[str]) -> Path:
    candidate = Path(path)
    if candidate.is_absolute():
        return candidate
    return PROJECT_ROOT / candidate


def runtime_data_path(env_name: str, default_filename: str) -> str:
    configured = os.getenv(env_name, "").strip()
    if configured:
        return str(project_path(configured))
    return str(RUNTIME_DATA_DIR / default_filename)
