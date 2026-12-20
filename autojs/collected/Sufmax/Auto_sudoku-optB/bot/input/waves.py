"""Planification, exécution et vérification des vagues de saisie."""

from __future__ import annotations

import asyncio
import random
from dataclasses import dataclass, field
from typing import Awaitable, Callable

from bot.adb.humanize import Humanizer, TouchExecutor
from bot.models import CellKind, GridGeometry, KeypadLayout, Rect
from bot.solver.sudoku import candidate_counts
from bot.speed.tiers import SpeedTier


class WaveAbort(Exception):
    """Vague interrompue proprement (pause/arrêt) entre deux couples case→chiffre."""


@dataclass(frozen=True)
class Move:
    row: int
    col: int
    value: int


@dataclass
class WaveDiff:
    """Comparaison grille lue ↔ solution attendue."""

    correct: list[Move] = field(default_factory=list)
    missing: list[Move] = field(default_factory=list)           # case vide
    wrong: list[tuple[Move, int]] = field(default_factory=list)  # (attendu, lu)
    unreadable: list[Move] = field(default_factory=list)
    given_violations: list[tuple[int, int]] = field(default_factory=list)
    error_marked: list[Move] = field(default_factory=list)      # valeur attendue mais affichée en rouge

    @property
    def pending(self) -> list[Move]:
        return self.missing + [m for m, _ in self.wrong] + self.unreadable

    @property
    def complete(self) -> bool:
        return not self.pending and not self.given_violations and not self.error_marked


def diff_against_solution(values: list[list[int]], kinds: list[list[CellKind]], givens: list[list[int]],
                          solution: list[list[int]]) -> WaveDiff:
    """Classe chaque case non donnée selon l'écart à la solution. Les données ne sont jamais à saisir."""
    d = WaveDiff()
    n = len(solution)
    for r in range(n):
        for c in range(n):
            expected = solution[r][c]
            if givens[r][c]:
                if values[r][c] != givens[r][c] and kinds[r][c] != CellKind.UNKNOWN:
                    d.given_violations.append((r, c))
                continue
            move = Move(r, c, expected)
            got, kind = values[r][c], kinds[r][c]
            if kind == CellKind.UNKNOWN:
                d.unreadable.append(move)
            elif got == 0:
                d.missing.append(move)
            elif got != expected:
                d.wrong.append((move, got))
            elif kind == CellKind.ERROR:
                d.error_marked.append(move)
            else:
                d.correct.append(move)
    return d


class WavePlanner:
    """Ordonne les coups : peu de candidats d'abord (comme un humain), légèrement mélangé."""

    def __init__(self, order: str, shuffle_strength: float, rng: random.Random | None = None) -> None:
        self.order = order
        self.shuffle = max(0.0, shuffle_strength)
        self.rng = rng or random.Random()

    def plan(self, moves: list[Move], givens: list[list[int]], box_rows: int, box_cols: int) -> list[Move]:
        if self.order == "row":
            return sorted(moves, key=lambda m: (m.row, m.col))
        if self.order == "random":
            out = list(moves)
            self.rng.shuffle(out)
            return out
        counts = candidate_counts(givens, box_rows, box_cols)
        n = len(givens)
        return sorted(moves, key=lambda m: counts.get((m.row, m.col), n) + self.rng.uniform(0, self.shuffle * 3))


class WaveSizer:
    """Taille de vague dynamique, bornée par le palier courant."""

    def __init__(self, min_size: int, shrink_rate: float, shrink_factor: float, grow_step: int) -> None:
        self.min_size = max(1, min_size)
        self.shrink_rate = shrink_rate
        self.shrink_factor = shrink_factor
        self.grow_step = max(1, grow_step)
        self.current: int | None = None

    def size(self, tier: SpeedTier) -> int:
        if self.current is None or self.current > tier.wave_size:
            self.current = tier.wave_size
        return max(self.min_size, self.current)

    def update(self, failure_rate: float, tier: SpeedTier) -> int:
        cur = self.size(tier)
        if failure_rate > self.shrink_rate:
            cur = max(self.min_size, int(cur * self.shrink_factor))
        elif failure_rate == 0.0:
            cur = min(tier.wave_size, cur + self.grow_step)
        self.current = cur
        return cur


class WaveExecutor:
    """Place une vague : appui case puis appui chiffre, pour chaque coup."""

    def __init__(self, touch: TouchExecutor, humanizer: Humanizer, cell_target_frac: float) -> None:
        self.touch = touch
        self.h = humanizer
        self.cell_target_frac = cell_target_frac

    async def place(self, moves: list[Move], geom: GridGeometry, keypad: KeypadLayout, tier: SpeedTier,
                    screen_w: int, screen_h: int, should_stop: Callable[[], bool],
                    erase_rect: Rect | None = None, overwrite: set[tuple[int, int]] | None = None,
                    on_move: Callable[[Move], Awaitable[None]] | None = None) -> list[Move]:
        """Renvoie les coups effectivement injectés. Interruption seulement ENTRE deux coups."""
        done: list[Move] = []
        for move in moves:
            if should_stop():
                break
            key = keypad.keys.get(move.value)
            if key is None:
                continue
            cell = geom.cell_rect(move.row, move.col).scaled_about_center(self.cell_target_frac)
            await self.touch.tap_rect(cell, screen_w, screen_h, tier.humanize_scale)
            await asyncio.sleep(self.h.delay_s(tier.cell_to_key_ms, tier.jitter))
            if erase_rect is not None and overwrite and (move.row, move.col) in overwrite:
                await self.touch.tap_rect(erase_rect, screen_w, screen_h, tier.humanize_scale)
                await asyncio.sleep(self.h.delay_s(tier.cell_to_key_ms, tier.jitter))
            await self.touch.tap_rect(key, screen_w, screen_h, tier.humanize_scale)
            done.append(move)
            if on_move:
                await on_move(move)
            await asyncio.sleep(self.h.delay_s(tier.between_moves_ms, tier.jitter) + self.h.occasional_pause_s())
        return done
