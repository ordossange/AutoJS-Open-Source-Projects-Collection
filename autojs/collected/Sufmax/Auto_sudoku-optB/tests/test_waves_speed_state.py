"""Vagues, contrôleur de vitesse, humanisation, machine à états, persistance, configuration."""

from __future__ import annotations

import asyncio
import json
import random
from pathlib import Path

import pytest

from bot.adb.humanize import Humanizer, TouchExecutor, truncated_gauss
from bot.config import Config, ConfigError
from bot.control import read_inbox, send_cli_command
from bot.input.waves import Move, WaveExecutor, WavePlanner, WaveSizer, diff_against_solution
from bot.models import CellKind, GridGeometry, KeypadLayout, Rect
from bot.speed.tiers import SpeedController, WaveOutcome
from bot.state.machine import BotState, GameContext, IllegalTransition, StateMachine
from bot.state.persistence import JsonStore

SOL = [[1, 2, 3, 4], [3, 4, 1, 2], [2, 1, 4, 3], [4, 3, 2, 1]]
GIV = [[1, 0, 0, 4], [0, 4, 0, 0], [0, 0, 4, 0], [4, 0, 0, 1]]


def kinds_for(values: list[list[int]]) -> list[list[CellKind]]:
    return [[CellKind.GIVEN if GIV[r][c] else (CellKind.USER if values[r][c] else CellKind.EMPTY)
             for c in range(4)] for r in range(4)]


# ------------------------------------------------------------------ diff
def test_diff_classifies_cells() -> None:
    values = [row[:] for row in GIV]
    values[0][1] = 2      # correct
    values[0][2] = 1      # faux
    d = diff_against_solution(values, kinds_for(values), GIV, SOL)
    assert Move(0, 1, 2) in d.correct
    assert (Move(0, 2, 3), 1) in d.wrong
    assert Move(1, 0, 3) in d.missing
    assert not d.given_violations and not d.complete


def test_diff_never_targets_givens_and_flags_violation() -> None:
    values = [row[:] for row in SOL]
    values[0][0] = 2  # donnée altérée
    d = diff_against_solution(values, kinds_for(values), GIV, SOL)
    assert d.given_violations == [(0, 0)]
    assert all(not GIV[m.row][m.col] for m in d.pending)


def test_diff_complete_and_error_marked() -> None:
    values = [row[:] for row in SOL]
    k = kinds_for(values)
    assert diff_against_solution(values, k, GIV, SOL).complete
    k[1][0] = CellKind.ERROR
    d = diff_against_solution(values, k, GIV, SOL)
    assert d.error_marked == [Move(1, 0, 3)] and not d.complete


# ------------------------------------------------------------------ vagues
def test_wave_sizer_shrinks_and_grows(cfg: Config) -> None:
    ctrl = SpeedController(cfg)
    tier = ctrl.tier()  # medium : 6
    s = WaveSizer(1, 0.2, 0.5, 1)
    assert s.size(tier) == 6
    assert s.update(0.5, tier) == 3
    assert s.update(0.5, tier) == 1
    assert s.update(0.0, tier) == 2
    for _ in range(10):
        s.update(0.0, tier)
    assert s.size(tier) == 6


def test_planner_orders_by_candidates() -> None:
    planner = WavePlanner("candidates", 0.0, random.Random(1))
    moves = [Move(r, c, SOL[r][c]) for r in range(4) for c in range(4) if not GIV[r][c]]
    planned = planner.plan(moves, GIV, 2, 2)
    assert sorted(planned, key=lambda m: (m.row, m.col)) == sorted(moves, key=lambda m: (m.row, m.col))
    assert WavePlanner("row", 0, random.Random()).plan(moves, GIV, 2, 2)[0] == Move(0, 1, 2)


class RecordingDevice:
    def __init__(self) -> None:
        self.taps: list[tuple[int, int]] = []

    async def tap(self, x: int, y: int, press_ms: int, end: tuple[int, int] | None = None) -> float:
        self.taps.append((x, y))
        return 5.0


def _zero_delay_humanizer(cfg: Config) -> Humanizer:
    settings = cfg.section("humanize")
    settings.update({"pause_prob": 0, "hesitation_prob": 0})
    return Humanizer(lambda: settings, random.Random(3))


def test_executor_taps_cell_then_key_inside_targets(cfg: Config) -> None:
    geom = GridGeometry(rect=Rect(0, 0, 400, 400), n=4, box_rows=2, box_cols=2,
                        xs=[0, 100, 200, 300, 400], ys=[0, 100, 200, 300, 400], confidence=1)
    keypad = KeypadLayout(keys={v: Rect(v * 100 - 100, 500, 90, 80) for v in range(1, 5)}, confidence=1)
    dev = RecordingDevice()
    h = _zero_delay_humanizer(cfg)
    ex = WaveExecutor(TouchExecutor(dev, h), h, 0.72)
    tier = SpeedController(cfg).tier()
    tier = tier.__class__(**{**tier.__dict__, "cell_to_key_ms": (0, 0), "between_moves_ms": (0, 0)})
    moves = [Move(0, 1, 2), Move(3, 2, 2)]
    done = asyncio.run(ex.place(moves, geom, keypad, tier, 1080, 2000, lambda: False))
    assert done == moves and len(dev.taps) == 4
    (cx, cy), (kx, ky) = dev.taps[0], dev.taps[1]
    assert 100 < cx < 200 and 0 < cy < 100
    assert keypad.keys[2].contains(kx, ky)


def test_executor_stops_between_moves(cfg: Config) -> None:
    geom = GridGeometry(rect=Rect(0, 0, 400, 400), n=4, box_rows=2, box_cols=2,
                        xs=[0, 100, 200, 300, 400], ys=[0, 100, 200, 300, 400], confidence=1)
    keypad = KeypadLayout(keys={v: Rect(v * 100, 500, 90, 80) for v in range(1, 5)}, confidence=1)
    dev = RecordingDevice()
    h = _zero_delay_humanizer(cfg)
    ex = WaveExecutor(TouchExecutor(dev, h), h, 0.72)
    tier = SpeedController(cfg).tier()
    tier = tier.__class__(**{**tier.__dict__, "cell_to_key_ms": (0, 0), "between_moves_ms": (0, 0)})
    calls = {"n": 0}

    def stop() -> bool:
        calls["n"] += 1
        return calls["n"] > 1

    done = asyncio.run(ex.place([Move(0, 1, 2), Move(0, 2, 3)], geom, keypad, tier, 1080, 2000, stop))
    assert len(done) == 1 and len(dev.taps) == 2  # jamais une case sans son chiffre


# ------------------------------------------------------------------ humanisation
def test_truncated_gauss_has_no_mass_on_bounds() -> None:
    rng = random.Random(0)
    values = [truncated_gauss(rng, 0, 1.0, -0.5, 0.5) for _ in range(5000)]
    assert all(-0.5 <= v <= 0.5 for v in values)
    on_bounds = sum(1 for v in values if abs(abs(v) - 0.5) < 1e-9)
    assert on_bounds == 0


def test_points_stay_inside_and_avoid_exact_center(cfg: Config) -> None:
    h = Humanizer(lambda: cfg.section("humanize"), random.Random(1))
    rect = Rect(100, 100, 80, 60)
    pts = [h.point_in(rect) for _ in range(2000)]
    assert all(rect.contains(x, y) for x, y in pts)
    assert sum(1 for x, y in pts if (x, y) == (rect.cx, rect.cy)) == 0
    p = cfg.section("humanize")["press_ms"]
    assert all(p["min"] <= h.press_ms() <= p["max"] for _ in range(500))


# ------------------------------------------------------------------ vitesse
def _ok(latency: float = 50) -> WaveOutcome:
    return WaveOutcome(6, 0, 0, latency, 400, 30)


def test_adaptive_starts_medium_promotes_and_demotes(cfg: Config) -> None:
    ctrl = SpeedController(cfg)
    assert ctrl.mode == "adaptive" and ctrl.tier_name == "medium"
    for _ in range(6):
        ctrl.report(_ok())
    assert ctrl.tier_name == "fast"
    assert ctrl.report(WaveOutcome(6, 3, 0, 50, 400, 30)) == "down"
    assert ctrl.tier_name == "medium"


def test_adaptive_ignores_misreads_for_demotion(cfg: Config) -> None:
    ctrl = SpeedController(cfg)
    assert ctrl.report(WaveOutcome(6, 0, 2, 50, 400, 30)) is None
    assert ctrl.tier_name == "medium"


def test_slow_latency_blocks_promotion(cfg: Config) -> None:
    ctrl = SpeedController(cfg)
    for _ in range(12):
        ctrl.report(_ok(latency=900))
    assert ctrl.tier_name == "medium"


def test_manual_mode_and_persistence(cfg: Config, tmp_path: Path) -> None:
    store = JsonStore(tmp_path / "st")
    ctrl = SpeedController(cfg, store)
    assert ctrl.set_mode("very_fast") and ctrl.tier().wave_size == 24
    assert not ctrl.set_mode("warp")
    assert SpeedController(cfg, store).mode == "very_fast"


# ------------------------------------------------------------------ machine à états
def test_state_machine_transitions(tmp_path: Path) -> None:
    sm = StateMachine(JsonStore(tmp_path))
    sm.transition(BotState.WAIT_READY)
    sm.transition(BotState.NAVIGATE)
    with pytest.raises(IllegalTransition):
        sm.transition(BotState.PLAY_WAVE)
    sm.transition(BotState.READ_GRID)
    sm.transition(BotState.SOLVE)
    sm.transition(BotState.PLAY_WAVE)
    sm.transition(BotState.VERIFY_WAVE)
    sm.transition(BotState.GAME_END)
    sm.pause()
    assert sm.state == BotState.PAUSED
    sm.resume()
    assert sm.state == BotState.NAVIGATE
    sm.transition(BotState.STOPPED)
    assert not sm.can_transition(BotState.NAVIGATE)


def test_resume_after_crash_keeps_context_not_state(tmp_path: Path) -> None:
    store = JsonStore(tmp_path)
    sm = StateMachine(store)
    ctx = GameContext(signature="abc", n=4, box_rows=2, box_cols=2, givens=GIV, solution=SOL)
    sm.set_game(ctx)
    sm.transition(BotState.READ_GRID)
    sm2 = StateMachine(store)
    sm2.load()
    assert sm2.state == BotState.BOOT
    assert sm2.game is not None and sm2.game.solution == SOL
    values = [row[:] for row in GIV]
    values[0][1] = 2
    assert sm2.game.matches(values, 4, 2, 2)
    values[0][0] = 3
    assert not sm2.game.matches(values, 4, 2, 2)
    assert not sm2.game.matches(GIV, 4, 1, 4)


def test_corrupted_state_file_is_quarantined(tmp_path: Path) -> None:
    store = JsonStore(tmp_path)
    store.path("state").write_text("", encoding="utf-8")  # fichier vide, comme l'ancien perf.json
    assert store.read("state", {"x": 1}) == {"x": 1}
    assert list(tmp_path.glob("state.corrupt-*"))


# ------------------------------------------------------------------ configuration et contrôle
def test_config_patch_validation_and_hot_reload(cfg: Config) -> None:
    assert cfg.apply_patch({"waves": {"min_size": 2}}) == []
    assert cfg.i("waves.min_size") == 2
    assert cfg.apply_patch({"emulator": {"ram_mb": 3072}}) == ["emulator"]
    with pytest.raises(ConfigError):
        cfg.apply_patch({"speed": {"start_tier": "warp"}})
    assert cfg.s("speed.start_tier") == "medium"
    assert cfg.labels("@new_game")[0] == "Nouvelle partie"


def test_cli_inbox_roundtrip(tmp_path: Path) -> None:
    send_cli_command(tmp_path, "ready")
    send_cli_command(tmp_path, "set_speed", {"tier": "fast"})
    cmds = read_inbox(tmp_path)
    assert [c["type"] for c in cmds] == ["ready", "set_speed"]
    assert read_inbox(tmp_path) == []
    with pytest.raises(ValueError):
        send_cli_command(tmp_path, "format_disk")
    assert json.dumps(cmds)
