from __future__ import annotations

import os
from pathlib import Path

from dotenv import load_dotenv

load_dotenv(Path(__file__).resolve().parents[1] / ".env")


def env_int(name: str, default: int) -> int:
    raw = os.getenv(name)
    if raw is None:
        return default
    try:
        return int(raw.strip())
    except (TypeError, ValueError):
        return default


def env_bool(name: str, default: bool) -> bool:
    raw = os.getenv(name)
    if raw is None:
        return default
    return raw.strip().lower() in {"1", "true", "yes", "on"}


DEVICE_HEARTBEAT_TIMEOUT_SEC = max(10, env_int("DEVICE_HEARTBEAT_TIMEOUT_SEC", 45))
DEVICE_API_TOKEN = os.getenv("DEVICE_API_TOKEN", "").strip()
COMMAND_CENTER_PACKAGE_PREFIXES = tuple(
    prefix.strip()
    for prefix in os.getenv("COMMAND_CENTER_PACKAGE_PREFIXES", "com.codefield.tiktokauto.control").split(",")
    if prefix.strip()
)
