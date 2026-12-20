"""Canal de contrôle local (CLI) : une commande = un fichier JSON atomique dans data/control/inbox."""

from __future__ import annotations

import json
import os
import time
import uuid
from dataclasses import dataclass
from pathlib import Path
from typing import Any

COMMAND_TYPES: frozenset[str] = frozenset({
    "ready", "pause", "resume", "set_speed", "set_config", "set_screenshot_interval", "request_screenshot",
    "tap", "swipe", "key", "text", "save_snapshot",
})


@dataclass
class ControlState:
    """PRÊT et pause ne sont PAS persistés : chaque lancement exige un nouvel appui sur PRÊT."""

    ready: bool = False
    paused: bool = False


def inbox_dir(data_dir: Path) -> Path:
    path = data_dir / "control" / "inbox"
    path.mkdir(parents=True, exist_ok=True)
    return path


def send_cli_command(data_dir: Path, ctype: str, payload: dict[str, Any] | None = None) -> Path:
    if ctype not in COMMAND_TYPES:
        raise ValueError(f"commande inconnue : {ctype}")
    folder = inbox_dir(data_dir)
    cid = f"cli-{time.time_ns():020d}-{uuid.uuid4().hex[:6]}"
    tmp = folder / f".{cid}.tmp"
    final = folder / f"{cid}.json"
    tmp.write_text(json.dumps({"id": cid, "type": ctype, "payload": payload or {}}), encoding="utf-8")
    os.replace(tmp, final)
    return final


def read_inbox(data_dir: Path) -> list[dict[str, Any]]:
    """Consomme les commandes en attente (ordre d'arrivée) ; les fichiers invalides sont supprimés."""
    out: list[dict[str, Any]] = []
    for path in sorted(inbox_dir(data_dir).glob("*.json")):
        try:
            data = json.loads(path.read_text(encoding="utf-8"))
            if isinstance(data, dict) and data.get("type") in COMMAND_TYPES:
                out.append(data)
        except (OSError, json.JSONDecodeError):
            pass
        finally:
            try:
                path.unlink()
            except OSError:
                pass
    return out
