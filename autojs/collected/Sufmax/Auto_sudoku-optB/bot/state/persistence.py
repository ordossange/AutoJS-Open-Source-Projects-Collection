"""Stockage JSON atomique (tmp + fsync + rename) résistant aux coupures."""

from __future__ import annotations

import json
import logging
import os
import time
from pathlib import Path
from typing import Any

log = logging.getLogger("bot.state")


class JsonStore:
    """Fichiers JSON nommés dans un répertoire persistant."""

    def __init__(self, root: Path) -> None:
        self.root = root
        self.root.mkdir(parents=True, exist_ok=True)

    def path(self, name: str) -> Path:
        return self.root / f"{name}.json"

    def read(self, name: str, default: Any) -> Any:
        """Lit `name` ; fichier vide/corrompu ⇒ mis de côté (`.corrupt-<ts>`) et `default` renvoyé."""
        p = self.path(name)
        if not p.exists():
            return default
        try:
            with p.open("r", encoding="utf-8") as fh:
                return json.load(fh)
        except (json.JSONDecodeError, UnicodeDecodeError, OSError) as exc:
            backup = p.with_suffix(f".corrupt-{int(time.time())}")
            try:
                os.replace(p, backup)
            except OSError:
                pass
            log.error("Fichier d'état illisible %s (%s) — mis de côté en %s", p.name, exc, backup.name)
            return default

    def write(self, name: str, data: Any) -> None:
        p = self.path(name)
        tmp = p.with_suffix(".tmp")
        with tmp.open("w", encoding="utf-8") as fh:
            json.dump(data, fh, ensure_ascii=False, indent=1)
            fh.flush()
            os.fsync(fh.fileno())
        os.replace(tmp, p)
