"""Paliers de vitesse + contrôleur adaptatif (démarre à « medium »)."""

from __future__ import annotations

import logging
import threading
from collections import deque
from dataclasses import dataclass
from typing import Any

from bot.config import Config
from bot.state.persistence import JsonStore

log = logging.getLogger("bot.speed")


@dataclass(frozen=True)
class SpeedTier:
    name: str
    label: str
    wave_size: int
    cell_to_key_ms: tuple[float, float]
    between_moves_ms: tuple[float, float]
    jitter: float
    settle_ms: float
    verify_every: int
    humanize_scale: float

    @staticmethod
    def from_dict(name: str, d: dict[str, Any]) -> "SpeedTier":
        return SpeedTier(
            name=name, label=str(d.get("label", name)), wave_size=max(1, int(d["wave_size"])),
            cell_to_key_ms=(float(d["cell_to_key_ms"][0]), float(d["cell_to_key_ms"][1])),
            between_moves_ms=(float(d["between_moves_ms"][0]), float(d["between_moves_ms"][1])),
            jitter=float(d["jitter"]), settle_ms=float(d["settle_ms"]),
            verify_every=max(1, int(d["verify_every"])), humanize_scale=float(d.get("humanize_scale", 1.0)),
        )


@dataclass(frozen=True)
class WaveOutcome:
    """Mesures d'une vague vérifiée."""

    planned: int
    placement_failures: int   # case restée vide : l'émulateur n'a pas suivi
    misreads: int             # valeur différente : erreur de saisie ou de lecture
    adb_latency_p90_ms: float
    settle_ms: float          # capture + analyse
    cpu_percent: float

    @property
    def failure_rate(self) -> float:
        return (self.placement_failures + self.misreads) / self.planned if self.planned else 0.0


_cpu_prev: tuple[int, int] | None = None
_cpu_lock = threading.Lock()


def cpu_percent() -> float:
    """Charge CPU hôte depuis le dernier appel (lecture /proc/stat ; 0 si indisponible)."""
    global _cpu_prev
    try:
        with open("/proc/stat", "r", encoding="ascii") as fh:
            parts = [int(x) for x in fh.readline().split()[1:]]
    except (OSError, ValueError):
        return 0.0
    idle = parts[3] + (parts[4] if len(parts) > 4 else 0)
    total = sum(parts)
    with _cpu_lock:
        prev, _cpu_prev = _cpu_prev, (idle, total)
    if prev is None or total == prev[1]:
        return 0.0
    return max(0.0, min(100.0, 100.0 * (1.0 - (idle - prev[0]) / (total - prev[1]))))


class SpeedController:
    """Choix du palier (manuel ou adaptatif), modifiable à chaud et persistant."""

    def __init__(self, cfg: Config, store: JsonStore | None = None) -> None:
        self.cfg = cfg
        self.store = store
        self._lock = threading.Lock()
        saved: dict[str, Any] = store.read("speed", {}) if store else {}
        order = self.order()
        self.mode: str = saved.get("mode") if saved.get("mode") in ("adaptive", *order) else cfg.s("speed.default")
        start = cfg.s("speed.start_tier")
        self.adaptive_tier: str = saved.get("adaptive_tier") if saved.get("adaptive_tier") in order else start
        self.history: deque[WaveOutcome] = deque(maxlen=50)
        self._since_change = 0
        self._consecutive_failed = 0

    def order(self) -> list[str]:
        return [str(x) for x in self.cfg.get("speed.order")]

    def set_mode(self, mode: str) -> bool:
        with self._lock:
            if mode != "adaptive" and mode not in self.order():
                return False
            self.mode = mode
            if mode == "adaptive":
                self.adaptive_tier = self.cfg.s("speed.start_tier")
            self._since_change = 0
            self._persist()
            log.info("Vitesse : %s", mode)
            return True

    @property
    def tier_name(self) -> str:
        return self.adaptive_tier if self.mode == "adaptive" else self.mode

    def tier(self) -> SpeedTier:
        name = self.tier_name
        tiers = self.cfg.get("speed.tiers")
        if name not in tiers:
            name = self.cfg.s("speed.start_tier")
        return SpeedTier.from_dict(name, tiers[name])

    def report(self, outcome: WaveOutcome) -> str | None:
        """Met à jour l'historique ; en mode adaptatif renvoie 'up', 'down' ou None."""
        with self._lock:
            self.history.append(outcome)
            self._since_change += 1
            self._consecutive_failed = self._consecutive_failed + 1 if outcome.placement_failures > 0 else 0
            if self.mode != "adaptive":
                return None
            a = self.cfg.section("speed.adaptive")
            order = self.order()
            lo = order.index(a["min_tier"])
            hi = order.index(a["max_tier"])
            cur = order.index(self.adaptive_tier) if self.adaptive_tier in order else lo
            window = list(self.history)[-int(a["window"]):]
            planned = sum(o.planned for o in window) or 1
            placement_rate = sum(o.placement_failures for o in window) / planned
            change: str | None = None
            # Descente immédiate : l'émulateur ne suit pas (cases restées vides)
            if (outcome.placement_failures / max(outcome.planned, 1) > float(a["demote_failure_rate"])
                    or self._consecutive_failed >= 2) and cur > lo:
                cur -= 1
                change = "down"
            elif (cur < hi and self._since_change >= int(a["cooldown_waves"]) and len(window) >= int(a["window"])
                  and placement_rate == 0.0
                  and max(o.adb_latency_p90_ms for o in window) < float(a["promote_latency_ms"])
                  and max(o.settle_ms for o in window) < float(a["promote_settle_ms"])
                  and max(o.cpu_percent for o in window) < float(a["promote_cpu_max"])):
                cur += 1
                change = "up"
            if change:
                self.adaptive_tier = order[cur]
                self._since_change = 0
                self._consecutive_failed = 0
                self._persist()
                log.info("Adaptatif : palier %s (%s)", self.adaptive_tier, change)
            return change

    def _persist(self) -> None:
        if self.store:
            self.store.write("speed", {"mode": self.mode, "adaptive_tier": self.adaptive_tier})

    def snapshot(self) -> dict[str, Any]:
        t = self.tier()
        return {"mode": self.mode, "tier": t.name, "label": t.label, "choices": ["adaptive", *self.order()]}
