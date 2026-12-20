"""Chargement, validation, surcouche et rechargement à chaud de la configuration."""

from __future__ import annotations

import copy
import os
import threading
from pathlib import Path
from typing import Any

import yaml

PROJECT_ROOT: Path = Path(__file__).resolve().parent.parent
DEFAULT_CONFIG_PATH: Path = PROJECT_ROOT / "config" / "config.yaml"

#: Sections relues à chaud.
HOT_RELOADABLE: tuple[str, ...] = (
    "logging", "game", "ocr", "grid", "digits", "keypad", "buttons", "reading",
    "labels", "screens", "timing", "humanize", "speed", "waves", "input", "dashboard",
)
#: Sections nécessitant un redémarrage.
RESTART_REQUIRED: tuple[str, ...] = ("machine", "emulator", "adb")

_REQUIRED_SECTIONS: tuple[str, ...] = HOT_RELOADABLE + RESTART_REQUIRED


class ConfigError(Exception):
    """Configuration absente, illisible ou invalide."""


def deep_merge(base: dict[str, Any], patch: dict[str, Any]) -> dict[str, Any]:
    """Fusion profonde : renvoie une nouvelle structure ; les listes sont remplacées."""
    out = copy.deepcopy(base)
    for key, value in patch.items():
        if isinstance(value, dict) and isinstance(out.get(key), dict):
            out[key] = deep_merge(out[key], value)
        else:
            out[key] = copy.deepcopy(value)
    return out


def _read_yaml(path: Path) -> dict[str, Any]:
    try:
        with path.open("r", encoding="utf-8") as fh:
            data = yaml.safe_load(fh)
    except FileNotFoundError as exc:
        raise ConfigError(f"Fichier de configuration introuvable : {path}") from exc
    except yaml.YAMLError as exc:
        raise ConfigError(f"YAML invalide dans {path} : {exc}") from exc
    if data is None:
        return {}
    if not isinstance(data, dict):
        raise ConfigError(f"{path} doit contenir un dictionnaire à la racine")
    return data


def validate(data: dict[str, Any]) -> None:
    """Contrôles de cohérence structurels ; lève ConfigError avec un message explicite."""
    missing = [s for s in _REQUIRED_SECTIONS if not isinstance(data.get(s), dict) and s != "screens"]
    if missing:
        raise ConfigError(f"Sections manquantes : {', '.join(missing)}")
    if not isinstance(data.get("screens"), list):
        raise ConfigError("'screens' doit être une liste")
    speed = data["speed"]
    order = speed.get("order")
    tiers = speed.get("tiers")
    if not isinstance(order, list) or not isinstance(tiers, dict) or not order:
        raise ConfigError("speed.order (liste) et speed.tiers (dict) sont obligatoires")
    for name in order:
        tier = tiers.get(name)
        if not isinstance(tier, dict):
            raise ConfigError(f"Palier '{name}' absent de speed.tiers")
        for key in ("wave_size", "cell_to_key_ms", "between_moves_ms", "jitter", "settle_ms", "verify_every"):
            if key not in tier:
                raise ConfigError(f"speed.tiers.{name}.{key} manquant")
        if int(tier["wave_size"]) < 1:
            raise ConfigError(f"speed.tiers.{name}.wave_size doit être >= 1")
    if speed.get("start_tier") not in order:
        raise ConfigError("speed.start_tier doit appartenir à speed.order")
    if speed.get("default") not in ("adaptive", *order):
        raise ConfigError("speed.default doit valoir 'adaptive' ou un palier")
    adaptive = speed.get("adaptive", {})
    for key in ("min_tier", "max_tier"):
        if adaptive.get(key) not in order:
            raise ConfigError(f"speed.adaptive.{key} doit appartenir à speed.order")
    for i, entry in enumerate(data["screens"]):
        if not isinstance(entry, dict) or "id" not in entry or "kind" not in entry:
            raise ConfigError(f"screens[{i}] doit avoir 'id' et 'kind'")
        if entry["kind"] not in ("ad", "popup", "end", "menu", "transition"):
            raise ConfigError(f"screens[{i}].kind invalide : {entry['kind']}")
        if "match_any" not in entry:
            raise ConfigError(f"screens[{i}].match_any manquant")
    for size in data["grid"].get("allowed_sizes", []):
        if not isinstance(size, int) or size < 2:
            raise ConfigError("grid.allowed_sizes doit contenir des entiers >= 2")


class Config:
    """Configuration courante : fichier de base + surcouche (dashboard), thread-safe."""

    def __init__(self, path: Path | None = None, override_path: Path | None = None) -> None:
        env_path = os.environ.get("BOT_CONFIG")
        self.path: Path = Path(env_path) if env_path else (path or DEFAULT_CONFIG_PATH)
        base = _read_yaml(self.path)
        data_dir = PROJECT_ROOT / str(base.get("machine", {}).get("data_dir", "data"))
        self.override_path: Path = override_path or (data_dir / "config.override.yaml")
        self._lock = threading.RLock()
        self._data: dict[str, Any] = {}
        self._mtimes: tuple[float, float] = (0.0, 0.0)
        self.version: int = 0
        self.load()

    # ------------------------------------------------------------------ chargement
    def _current_mtimes(self) -> tuple[float, float]:
        base = self.path.stat().st_mtime if self.path.exists() else 0.0
        over = self.override_path.stat().st_mtime if self.override_path.exists() else 0.0
        return base, over

    def load(self) -> None:
        """Charge et valide ; en cas d'erreur l'ancienne configuration est conservée."""
        base = _read_yaml(self.path)
        override = _read_yaml(self.override_path) if self.override_path.exists() else {}
        merged = deep_merge(base, override)
        validate(merged)
        with self._lock:
            self._data = merged
            self._mtimes = self._current_mtimes()
            self.version += 1

    def reload_if_changed(self) -> bool:
        """Recharge si un des fichiers a changé. Renvoie True si rechargé."""
        try:
            if self._current_mtimes() == self._mtimes:
                return False
        except OSError:
            return False
        self.load()
        return True

    # ------------------------------------------------------------------ accès
    def get(self, dotted: str) -> Any:
        """Valeur par chemin pointé (`speed.tiers.medium`) ; lève ConfigError si absente."""
        with self._lock:
            node: Any = self._data
            for part in dotted.split("."):
                if isinstance(node, dict) and part in node:
                    node = node[part]
                else:
                    raise ConfigError(f"Clé de configuration absente : {dotted}")
            return copy.deepcopy(node)

    def get_or(self, dotted: str, default: Any) -> Any:
        try:
            return self.get(dotted)
        except ConfigError:
            return default

    def f(self, dotted: str) -> float:
        return float(self.get(dotted))

    def i(self, dotted: str) -> int:
        return int(self.get(dotted))

    def s(self, dotted: str) -> str:
        return str(self.get(dotted))

    def b(self, dotted: str) -> bool:
        return bool(self.get(dotted))

    def range_f(self, dotted: str) -> tuple[float, float]:
        value = self.get(dotted)
        if not isinstance(value, (list, tuple)) or len(value) != 2:
            raise ConfigError(f"{dotted} doit être une paire [min, max]")
        lo, hi = float(value[0]), float(value[1])
        return (min(lo, hi), max(lo, hi))

    def section(self, name: str) -> dict[str, Any]:
        value = self.get(name)
        if not isinstance(value, dict):
            raise ConfigError(f"{name} n'est pas une section")
        return value

    def labels(self, ref: Any) -> list[str]:
        """Résout une liste de libellés ou une référence `@clé` vers `labels.clé`."""
        if isinstance(ref, str) and ref.startswith("@"):
            value = self.get(f"labels.{ref[1:]}")
        else:
            value = ref
        if isinstance(value, str):
            return [value]
        if not isinstance(value, list):
            raise ConfigError(f"Libellés invalides : {ref!r}")
        return [str(v) for v in value]

    @property
    def data(self) -> dict[str, Any]:
        with self._lock:
            return copy.deepcopy(self._data)

    def resolve_path(self, rel: str) -> Path:
        p = Path(rel)
        return p if p.is_absolute() else PROJECT_ROOT / p

    @property
    def data_dir(self) -> Path:
        path = self.resolve_path(self.s("machine.data_dir"))
        path.mkdir(parents=True, exist_ok=True)
        return path

    # ------------------------------------------------------------------ écriture
    def apply_patch(self, patch: dict[str, Any]) -> list[str]:
        """Fusionne `patch` dans la surcouche, valide, recharge.

        Renvoie la liste des sections modifiées nécessitant un redémarrage.
        """
        if not isinstance(patch, dict):
            raise ConfigError("Le patch de configuration doit être un dictionnaire")
        current_override = _read_yaml(self.override_path) if self.override_path.exists() else {}
        new_override = deep_merge(current_override, patch)
        candidate = deep_merge(_read_yaml(self.path), new_override)
        validate(candidate)
        self.override_path.parent.mkdir(parents=True, exist_ok=True)
        tmp = self.override_path.with_suffix(".tmp")
        with tmp.open("w", encoding="utf-8") as fh:
            yaml.safe_dump(new_override, fh, allow_unicode=True, sort_keys=False)
        os.replace(tmp, self.override_path)
        self.load()
        return [k for k in patch if k in RESTART_REQUIRED]
