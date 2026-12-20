"""Machine à états du bot + contexte de partie persistant (reprise après coupure)."""

from __future__ import annotations

import hashlib
import json
import logging
import time
from dataclasses import dataclass, field
from enum import Enum
from typing import Any, Callable

from bot.state.persistence import JsonStore

log = logging.getLogger("bot.state")


class BotState(str, Enum):
    BOOT = "BOOT"
    WAIT_READY = "WAIT_READY"
    NAVIGATE = "NAVIGATE"
    TRANSITION = "TRANSITION"
    READ_GRID = "READ_GRID"
    SOLVE = "SOLVE"
    PLAY_WAVE = "PLAY_WAVE"
    VERIFY_WAVE = "VERIFY_WAVE"
    GAME_END = "GAME_END"
    RECOVER = "RECOVER"
    PAUSED = "PAUSED"
    STOPPED = "STOPPED"


S = BotState
#: États atteignables depuis n'importe quel état actif.
UNIVERSAL: frozenset[BotState] = frozenset({S.PAUSED, S.RECOVER, S.STOPPED, S.NAVIGATE, S.TRANSITION, S.WAIT_READY})
#: Prédécesseurs autorisés pour les états du flux de jeu.
PREDECESSORS: dict[BotState, frozenset[BotState]] = {
    S.READ_GRID: frozenset({S.BOOT, S.WAIT_READY, S.NAVIGATE, S.TRANSITION, S.READ_GRID, S.SOLVE,
                            S.VERIFY_WAVE, S.GAME_END, S.RECOVER}),
    S.SOLVE: frozenset({S.READ_GRID}),
    S.PLAY_WAVE: frozenset({S.SOLVE, S.VERIFY_WAVE, S.PLAY_WAVE}),
    S.VERIFY_WAVE: frozenset({S.PLAY_WAVE, S.SOLVE}),
    S.GAME_END: frozenset({S.VERIFY_WAVE, S.NAVIGATE, S.GAME_END, S.READ_GRID, S.SOLVE}),
    S.BOOT: frozenset(),
}


class IllegalTransition(Exception):
    """Transition non prévue : erreur de programmation, jamais un état normal."""


def givens_signature(givens: list[list[int]]) -> str:
    return hashlib.sha1(json.dumps(givens).encode()).hexdigest()[:16]


@dataclass
class GameContext:
    """Partie en cours, sauvegardée après chaque vague."""

    signature: str
    n: int
    box_rows: int
    box_cols: int
    givens: list[list[int]]
    solution: list[list[int]]
    started_at: float = field(default_factory=time.time)
    waves: int = 0
    wave_failures: int = 0
    corrections: int = 0
    digits_placed: int = 0
    attempts: dict[str, int] = field(default_factory=dict)
    banned: dict[str, list[int]] = field(default_factory=dict)

    def matches(self, values: list[list[int]], n: int, box_rows: int, box_cols: int) -> bool:
        """Vrai si la grille lue est compatible : même géométrie et chiffres donnés intacts."""
        if (n, box_rows, box_cols) != (self.n, self.box_rows, self.box_cols) or len(values) != n:
            return False
        for r in range(n):
            for c in range(n):
                g = self.givens[r][c]
                if g and values[r][c] != g:
                    return False
        return True

    def is_given(self, r: int, c: int) -> bool:
        return self.givens[r][c] != 0

    def to_dict(self) -> dict[str, Any]:
        return {k: getattr(self, k) for k in self.__dataclass_fields__}

    @staticmethod
    def from_dict(d: dict[str, Any]) -> "GameContext":
        return GameContext(**{k: d[k] for k in GameContext.__dataclass_fields__ if k in d})


class StateMachine:
    """États validés + persistance de l'état et du contexte de partie."""

    def __init__(self, store: JsonStore, on_change: Callable[[BotState, BotState, str], None] | None = None) -> None:
        self.store = store
        self.state: BotState = BotState.BOOT
        self.previous: BotState = BotState.BOOT
        self.resume_to: BotState = BotState.NAVIGATE
        self.since: float = time.monotonic()
        self.reason: str = "démarrage"
        self.game: GameContext | None = None
        self._on_change = on_change

    def can_transition(self, new: BotState) -> bool:
        if self.state == BotState.STOPPED:
            return False
        if new in UNIVERSAL:
            return True
        if self.state == BotState.PAUSED:
            return new == self.resume_to or new in UNIVERSAL
        allowed = PREDECESSORS.get(new)
        return allowed is not None and self.state in allowed

    def transition(self, new: BotState, reason: str = "") -> None:
        if new == self.state:
            self.reason = reason or self.reason
            return
        if not self.can_transition(new):
            raise IllegalTransition(f"{self.state.value} → {new.value} ({reason})")
        old = self.state
        self.previous, self.state = old, new
        self.since = time.monotonic()
        self.reason = reason
        log.debug("État %s → %s : %s", old.value, new.value, reason)
        if self._on_change:
            self._on_change(old, new, reason)
        self.save()

    def pause(self) -> None:
        if self.state not in (BotState.PAUSED, BotState.STOPPED):
            self.resume_to = self.state if self.state not in (BotState.PLAY_WAVE,) else BotState.READ_GRID
            self.transition(BotState.PAUSED, "pause demandée")

    def resume(self) -> None:
        if self.state == BotState.PAUSED:
            # Après une pause on ne fait confiance à rien : retour à l'identification d'écran
            self.transition(BotState.NAVIGATE, "reprise")

    def set_game(self, ctx: GameContext | None) -> None:
        self.game = ctx
        self.save()

    def save(self) -> None:
        self.store.write("state", {
            "state": self.state.value, "previous": self.previous.value, "reason": self.reason,
            "saved_at": time.time(), "game": self.game.to_dict() if self.game else None,
        })

    def load(self) -> None:
        """Restaure le contexte de partie ; l'état repart TOUJOURS de BOOT (jamais de confiance aveugle)."""
        data = self.store.read("state", None)
        if not isinstance(data, dict):
            return
        game = data.get("game")
        if isinstance(game, dict):
            try:
                self.game = GameContext.from_dict(game)
                log.info("Contexte de partie restauré (empreinte %s)", self.game.signature)
            except (TypeError, KeyError) as exc:
                log.warning("Contexte de partie ignoré : %s", exc)
                self.game = None
