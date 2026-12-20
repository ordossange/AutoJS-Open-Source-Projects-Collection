"""Métriques cumulées, persistées sur disque (survivent aux redémarrages)."""

from __future__ import annotations

import threading
import time
from typing import Any

from bot.state.persistence import JsonStore

COUNTERS: tuple[str, ...] = (
    "games_started", "games_completed", "games_failed", "digits_placed", "corrections", "rereads",
    "waves", "wave_failures", "errors", "recoveries", "adb_reconnects",
)


class Metrics:
    def __init__(self, store: JsonStore) -> None:
        self.store = store
        self._lock = threading.Lock()
        saved: dict[str, Any] = store.read("stats", {})
        self.counters: dict[str, int] = {k: int(saved.get(k, 0)) for k in COUNTERS}
        self.total_game_s: float = float(saved.get("total_game_s", 0.0))
        self.total_runtime_before: float = float(saved.get("total_runtime_s", 0.0))
        self.last_game_s: float | None = saved.get("last_game_s")
        self.session_start = time.monotonic()
        self.first_seen: float = float(saved.get("first_seen", time.time()))

    def inc(self, name: str, k: int = 1) -> None:
        with self._lock:
            self.counters[name] = self.counters.get(name, 0) + k

    def game_started(self) -> None:
        self.inc("games_started")

    def game_finished(self, success: bool, duration_s: float) -> None:
        with self._lock:
            self.counters["games_completed" if success else "games_failed"] += 1
            if success:
                self.total_game_s += duration_s
                self.last_game_s = round(duration_s, 1)

    @property
    def uptime_s(self) -> float:
        return time.monotonic() - self.session_start

    def snapshot(self) -> dict[str, Any]:
        with self._lock:
            c = dict(self.counters)
            done = c["games_completed"]
            placed = c["digits_placed"]
            return {
                **c,
                "total_game_s": round(self.total_game_s, 1),
                "avg_game_s": round(self.total_game_s / done, 1) if done else None,
                "last_game_s": self.last_game_s,
                "avg_digit_ms": round(1000.0 * self.total_game_s / placed, 0) if placed and done else None,
                "correction_rate": round(c["corrections"] / placed, 4) if placed else 0.0,
                "wave_failure_rate": round(c["wave_failures"] / c["waves"], 4) if c["waves"] else 0.0,
                "uptime_s": round(self.uptime_s, 0),
                "total_runtime_s": round(self.total_runtime_before + self.uptime_s, 0),
                "first_seen": self.first_seen,
            }

    def save(self) -> None:
        snap = self.snapshot()
        snap["total_runtime_s"] = self.total_runtime_before + self.uptime_s
        self.store.write("stats", snap)
