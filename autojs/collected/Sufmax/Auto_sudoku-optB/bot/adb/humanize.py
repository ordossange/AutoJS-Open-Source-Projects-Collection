"""Humanisation : point de contact, durée d'appui, délais, pauses, hésitations."""

from __future__ import annotations

import asyncio
import math
import random
from dataclasses import dataclass
from typing import Any, Callable, Protocol

from bot.models import Rect


class InputDevice(Protocol):
    async def tap(self, x: int, y: int, press_ms: int, end: tuple[int, int] | None = None) -> float: ...


def truncated_gauss(rng: random.Random, mu: float, sd: float, lo: float, hi: float) -> float:
    """Gaussienne tronquée par REJET (pas de clamp : aucune accumulation sur les bornes)."""
    if hi <= lo:
        return lo
    if sd <= 0:
        return min(hi, max(lo, mu))
    for _ in range(64):
        v = rng.gauss(mu, sd)
        if lo <= v <= hi:
            return v
    return rng.uniform(lo, hi)


@dataclass(frozen=True)
class TapResult:
    x: int
    y: int
    press_ms: int
    latency_ms: float


class Humanizer:
    """Génère des paramètres d'appui humains, relus à chaud depuis la configuration."""

    def __init__(self, settings: Callable[[], dict[str, Any]], rng: random.Random | None = None) -> None:
        self._settings = settings
        self.rng = rng or random.Random()

    def point_in(self, rect: Rect, scale: float = 1.0) -> tuple[float, float]:
        """Point centré mais jamais exactement au centre, toujours dans la cible."""
        s = self._settings()
        sigma = float(s["point_sigma_frac"]) * scale
        bound = min(0.48, float(s["point_max_frac"]))
        dx = truncated_gauss(self.rng, 0.0, sigma * rect.w, -bound * rect.w, bound * rect.w)
        dy = truncated_gauss(self.rng, 0.0, sigma * rect.h, -bound * rect.h, bound * rect.h)
        return rect.cx + dx, rect.cy + dy

    def press_ms(self, scale: float = 1.0) -> int:
        p = self._settings()["press_ms"]
        return int(round(truncated_gauss(self.rng, float(p["mean"]) * scale, float(p["sd"]),
                                         float(p["min"]), float(p["max"]))))

    def micro_swipe(self) -> tuple[int, int] | None:
        s = self._settings()
        if self.rng.random() >= float(s["micro_swipe_prob"]):
            return None
        amp = max(1, int(s["micro_swipe_max_px"]))
        angle = self.rng.uniform(0, 2 * math.pi)
        r = self.rng.uniform(1, amp)
        return int(round(r * math.cos(angle))), int(round(r * math.sin(angle)))

    def delay_s(self, range_ms: tuple[float, float] | list[float], jitter: float, scale: float = 1.0) -> float:
        """Délai triangulaire centré sur le milieu de la plage, multiplié par un bruit (1 ± jitter)."""
        lo, hi = float(range_ms[0]), float(range_ms[1])
        base = self.rng.triangular(lo, hi, (lo + hi) / 2.0)
        noise = truncated_gauss(self.rng, 1.0, max(0.0, jitter) / 2.0, 1.0 - jitter, 1.0 + jitter)
        return max(0.0, base * noise * scale) / 1000.0

    def occasional_pause_s(self) -> float:
        s = self._settings()
        if self.rng.random() < float(s["pause_prob"]):
            lo, hi = s["pause_s"]
            return self.rng.uniform(float(lo), float(hi))
        return 0.0

    def hesitation_s(self) -> float:
        s = self._settings()
        if self.rng.random() < float(s["hesitation_prob"]):
            lo, hi = s["hesitation_s"]
            return self.rng.uniform(float(lo), float(hi))
        return 0.0


class TouchExecutor:
    """Traduit une cible (rectangle) en appui humanisé sur l'appareil."""

    def __init__(self, device: InputDevice, humanizer: Humanizer) -> None:
        self.device = device
        self.h = humanizer

    async def tap_rect(self, rect: Rect, screen_w: int, screen_h: int, scale: float = 1.0) -> TapResult:
        hesitate = self.h.hesitation_s()
        if hesitate > 0:
            await asyncio.sleep(hesitate)
        px, py = self.h.point_in(rect, scale)
        x = int(min(max(0, round(px)), screen_w - 1))
        y = int(min(max(0, round(py)), screen_h - 1))
        press = self.h.press_ms(scale)
        offset = self.h.micro_swipe()
        end = None
        if offset is not None:
            end = (int(min(max(0, x + offset[0]), screen_w - 1)), int(min(max(0, y + offset[1]), screen_h - 1)))
        latency = await self.device.tap(x, y, press, end)
        return TapResult(x=x, y=y, press_ms=press, latency_ms=latency)
