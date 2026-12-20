"""Orchestrateur : capturer → identifier → vérifier les préconditions → agir → re-capturer → confirmer."""

from __future__ import annotations

import asyncio
import base64
import json
import logging
import os
import random
import signal
import time
from pathlib import Path
from typing import Any

import cv2

from bot import __version__
from bot.adb.client import AdbClient, AdbError, find_adb
from bot.adb.humanize import Humanizer, TouchExecutor
from bot.config import PROJECT_ROOT, Config, ConfigError
from bot.control import ControlState, read_inbox
from bot.input.waves import Move, WaveExecutor, WavePlanner, WaveSizer, diff_against_solution
from bot.models import CellKind, GridReading, Image, ScreenAnalysis, ScreenKind
from bot.ocr.engine import OcrError, create_engine
from bot.solver.sudoku import find_conflicts, solve
from bot.speed.tiers import SpeedController, WaveOutcome, cpu_percent
from bot.state.machine import BotState, GameContext, IllegalTransition, StateMachine, givens_signature
from bot.state.persistence import JsonStore
from bot.telemetry.link import TelemetryHub
from bot.telemetry.logs import set_console_level, setup_logging
from bot.telemetry.metrics import Metrics
from bot.vision.buttons import find_button, region_is_active
from bot.vision.digits import DigitParams, read_grid
from bot.vision.screens import ScreenAnalyzer

log = logging.getLogger("bot.runner")
B = BotState


class BotRunner:
    def __init__(self, cfg: Config, first_launch: bool) -> None:
        self.cfg = cfg
        self.first_launch = first_launch
        self.data_dir = cfg.data_dir
        self.store = JsonStore(self.data_dir / "state")
        self.backend = os.environ.get("ANDROID_BACKEND_RESOLVED", cfg.s("emulator.backend"))
        self.hub = TelemetryHub(cfg, self._handle_command, self.backend)
        setup_logging(cfg, forward=self.hub.emit_log)
        self.metrics = Metrics(self.store)
        self.control = ControlState()
        self.machine = StateMachine(self.store)
        self.speed = SpeedController(cfg, self.store)
        self.humanizer = Humanizer(lambda: self.cfg.section("humanize"))
        serial = os.environ.get("ANDROID_SERIAL") or cfg.s("emulator.serial")
        self.adb = AdbClient(find_adb(cfg.s("adb.path")), serial, cfg.f("adb.command_timeout_s"),
                             cfg.f("adb.screencap_timeout_s"), cfg.i("adb.reconnect_attempts"),
                             cfg.f("adb.reconnect_delay_s"))
        self.touch = TouchExecutor(self.adb, self.humanizer)
        self.executor = WaveExecutor(self.touch, self.humanizer, cfg.f("input.cell_target_frac"))
        self.ocr = create_engine(cfg.s("ocr.engine"), cfg.s("ocr.tesseract_lang"))
        self.analyzer = ScreenAnalyzer(cfg, self.ocr)
        self._build_wave_tools()
        self._stopping = False
        self._stop_event: asyncio.Event | None = None
        self.last_frame: Image | None = None
        self.last_frame_at = 0.0
        self.last_analysis: ScreenAnalysis | None = None
        self.screen = "unknown"
        self.action = "initialisation"
        self.progress: dict[str, Any] = {"filled": 0, "total": 0, "n": 0, "box": [0, 0]}
        self._same_action: tuple[str, int] = ("", 0)
        self._unknown_count = 0
        self._last_back = 0.0
        self._transition_since: float | None = None
        self._last_snapshot = time.monotonic()
        self._screenshot_interval = cfg.f("dashboard.screenshot_interval_s")
        self._want_screenshot = False
        self._toggles_done_for: str | None = None
        self._consecutive_errors = 0

    # ================================================================== cycle de vie
    def _build_wave_tools(self) -> None:
        w = self.cfg.section("waves")
        self.planner = WavePlanner(str(w["order"]), float(w["shuffle_strength"]))
        self.sizer = WaveSizer(int(w["min_size"]), float(w["shrink_failure_rate"]),
                               float(w["shrink_factor"]), int(w["grow_step"]))

    def request_stop(self) -> None:
        if not self._stopping:
            log.info("Arrêt demandé : fin propre après le coup en cours")
        self._stopping = True
        if self._stop_event:
            self._stop_event.set()

    async def run(self) -> None:
        self._stop_event = asyncio.Event()
        loop = asyncio.get_running_loop()
        for sig in (signal.SIGINT, signal.SIGTERM):
            try:
                loop.add_signal_handler(sig, self.request_stop)
            except (NotImplementedError, RuntimeError):
                pass
        self.machine.load()
        self.hub.set_latest("config", self._config_payload())
        tasks = [asyncio.create_task(self.hub.run()), asyncio.create_task(self._telemetry_loop()),
                 asyncio.create_task(self._screenshot_loop()), asyncio.create_task(self._device_loop())]
        try:
            await self.adb.ensure_connected()
            self.machine.transition(B.WAIT_READY, "attente de l'utilisateur")
            self._print_banner()
            await self._main_loop()
        finally:
            try:
                self.machine.transition(B.STOPPED, "arrêt")
            except IllegalTransition:
                pass
            self.metrics.save()
            self.hub.set_latest("status", {**self._status(), "status": "offline"})
            await asyncio.sleep(1.2)  # laisse partir le dernier statut
            for t in tasks:
                t.cancel()
            await asyncio.gather(*tasks, return_exceptions=True)
            await self.adb.close()
            log.info("Bot arrêté proprement")

    async def _sleep(self, seconds: float) -> None:
        if seconds <= 0 or self._stop_event is None:
            return
        try:
            await asyncio.wait_for(self._stop_event.wait(), timeout=seconds)
        except asyncio.TimeoutError:
            pass

    def _print_banner(self) -> None:
        url = self.cfg.s("dashboard.http_url")
        lines = [
            "", "═" * 66,
            f"  SUDOKU AUTOMATE {__version__} — {'PREMIER LANCEMENT' if self.first_launch else 'RELANCEMENT'}",
            "═" * 66,
            f"  Écran distant : dashboard → {url} (aperçu CodeSandbox du port 3000)",
        ]
        if self.cfg.s("emulator.remote_screen") == "novnc":
            lines.append(f"  noVNC         : port {self.cfg.i('emulator.novnc_port')} (aperçu CodeSandbox) /vnc.html")
        if self.first_launch:
            lines += ["  1. Connectez-vous à votre compte Google (Play Store)",
                      "  2. Installez le jeu de Sudoku", "  3. Ouvrez-le et réglez-le"]
        else:
            lines += ["  Ouvrez le jeu et ajustez vos réglages."]
        lines += ["  Puis : bouton PRÊT du dashboard  ou  ./run.sh ready", "═" * 66, ""]
        print("\n".join(lines), flush=True)

    # ================================================================== boucle
    async def _main_loop(self) -> None:
        while not self._stopping:
            self._reload_config()
            for cmd in read_inbox(self.data_dir):
                ok, err = await self._handle_command(cmd)
                log.info("Commande CLI %s : %s", cmd.get("type"), "ok" if ok else err)
            if not self.control.ready:
                self._safe_transition(B.WAIT_READY, "attente de PRÊT")
                self.action = "en attente de PRÊT"
                await self._sleep(self.cfg.f("timing.ready_poll_s"))
                continue
            if self.control.paused:
                self.machine.pause()
                self.action = "en pause"
                await self._sleep(0.3)
                continue
            if self.machine.state == B.PAUSED:
                self.machine.resume()
            try:
                await self._tick()
                self._consecutive_errors = 0
            except AdbError as exc:
                self._consecutive_errors += 1
                self.metrics.inc("errors")
                log.error("Erreur ADB : %s", exc)
                self._safe_transition(B.RECOVER, f"adb : {exc}")
                await self._recover_adb()
            except (OcrError, ConfigError) as exc:
                self._consecutive_errors += 1
                self.metrics.inc("errors")
                log.error("Erreur %s : %s", type(exc).__name__, exc)
                await self._sleep(self._backoff())
            except IllegalTransition as exc:
                self.metrics.inc("errors")
                log.error("Transition illégale (bug) : %s", exc)
                self._safe_transition(B.RECOVER, "transition illégale")
            except Exception as exc:
                self._consecutive_errors += 1
                self.metrics.inc("errors")
                log.exception("Erreur inattendue : %s", exc)
                self._save_failure("exception", {"error": repr(exc)})
                self._safe_transition(B.RECOVER, "exception")
                await self._sleep(self._backoff())

    def _backoff(self) -> float:
        lo, hi = self.cfg.range_f("timing.error_backoff_s")
        return min(hi, lo * (2 ** min(self._consecutive_errors, 8)))

    def _safe_transition(self, state: BotState, reason: str) -> None:
        if self.machine.state == state:
            return
        if self.machine.can_transition(state):
            self.machine.transition(state, reason)
        else:
            self.machine.transition(B.NAVIGATE, f"réalignement avant {state.value}")
            if self.machine.can_transition(state):
                self.machine.transition(state, reason)

    def _should_interrupt(self) -> bool:
        return self._stopping or self.control.paused or not self.control.ready

    async def _capture(self) -> Image:
        frame = await self.adb.screencap()
        self.last_frame, self.last_frame_at = frame, time.monotonic()
        return frame

    async def _analyze(self, frame: Image) -> ScreenAnalysis:
        analysis = await asyncio.to_thread(self.analyzer.analyze, frame)
        self.last_analysis = analysis
        self.screen = analysis.screen_id
        return analysis

    async def _tick(self) -> None:
        frame = await self._capture()
        analysis = await self._analyze(frame)
        if analysis.kind != ScreenKind.UNKNOWN:
            self._unknown_count = 0
        if analysis.kind != ScreenKind.TRANSITION:
            self._transition_since = None
        if analysis.kind == ScreenKind.GAME:
            await self._play_game(frame, analysis)
        elif analysis.kind in (ScreenKind.MENU, ScreenKind.POPUP, ScreenKind.END, ScreenKind.AD):
            await self._handle_screen(frame, analysis)
        elif analysis.kind == ScreenKind.TRANSITION:
            await self._handle_transition(analysis)
        else:
            await self._handle_unknown(frame, analysis)

    # ================================================================== écrans
    async def _handle_screen(self, frame: Image, analysis: ScreenAnalysis) -> None:
        if analysis.confidence < self.cfg.f("reading.min_screen_confidence"):
            self.metrics.inc("rereads")
            await self._sleep(self.cfg.f("reading.reread_delay_ms") / 1000.0)
            return
        if analysis.kind == ScreenKind.END:
            self._safe_transition(B.GAME_END, analysis.screen_id)
            self._finish_game(success=analysis.screen_id != "loss")
            await self._maybe_snapshot()
        else:
            self._safe_transition(B.NAVIGATE, analysis.screen_id)
        action = analysis.action or {"type": "wait"}
        atype = str(action.get("type", "wait"))
        if atype == "wait":
            self.action = f"attente ({analysis.screen_id})"
            await self._sleep(self.cfg.f("timing.transition_poll_s"))
            return
        if atype == "back":
            await self._guarded_back(f"écran {analysis.screen_id}")
            return
        labels = self.cfg.labels(action.get("labels", []))
        button = self._find_button(frame, analysis, labels)
        if button is None:
            fallback = str(action.get("fallback", "wait"))
            self.action = f"bouton introuvable ({analysis.screen_id}) → {fallback}"
            log.info("Aucun bouton fiable sur « %s » (%s) : %s", analysis.screen_id, labels[:3], fallback)
            if fallback == "back":
                await self._guarded_back(f"repli {analysis.screen_id}")
            else:
                await self._sleep(self.cfg.f("timing.unknown_wait_s"))
            return
        signature = analysis.signature()
        key = f"{signature}|{button.label}"
        count = self._same_action[1] + 1 if self._same_action[0] == key else 1
        self._same_action = (key, count)
        if count > self.cfg.i("timing.same_action_max"):
            log.warning("Action « %s » répétée sans effet sur %s : récupération", button.label, analysis.screen_id)
            self._same_action = ("", 0)
            await self._recover(frame, analysis, "action sans effet")
            return
        self.action = f"appui « {button.label} » ({analysis.screen_id})"
        log.info("Écran %s → appui « %s » (score %.2f)", analysis.screen_id, button.label, button.score)
        await self.touch.tap_rect(button.rect, analysis.width, analysis.height)
        await self._wait_screen_change(signature)
        lo, hi = self.cfg.range_f("timing.after_menu_tap_s")
        await self._sleep(random.uniform(lo, hi))

    def _find_button(self, frame: Image, analysis: ScreenAnalysis, labels: list[str]):  # type: ignore[no-untyped-def]
        b = self.cfg.section("buttons")
        return find_button(frame, analysis.tokens, labels, [str(x) for x in b["blacklist"]],
                           self.cfg.f("ocr.label_match_threshold"), bool(b["refine_with_color"]),
                           int(b["color_tolerance"]), float(b["max_expand_frac"]), float(b["pad_frac"]))

    async def _wait_screen_change(self, signature: str) -> bool:
        deadline = time.monotonic() + self.cfg.f("timing.screen_change_timeout_s")
        while time.monotonic() < deadline and not self._stopping:
            await self._sleep(self.cfg.f("timing.screen_change_poll_s"))
            frame = await self._capture()
            analysis = await self._analyze(frame)
            if analysis.signature() != signature:
                return True
        return False

    async def _handle_transition(self, analysis: ScreenAnalysis) -> None:
        self._safe_transition(B.TRANSITION, analysis.screen_id)
        now = time.monotonic()
        if self._transition_since is None:
            self._transition_since = now
        self.action = f"attente de la fin de transition ({analysis.screen_id})"
        if now - self._transition_since > self.cfg.f("timing.transition_timeout_s"):
            log.warning("Transition trop longue (%s)", analysis.screen_id)
            self._transition_since = None
            if self.last_frame is not None:
                await self._recover(self.last_frame, analysis, "transition bloquée")
            return
        await self._sleep(self.cfg.f("timing.transition_poll_s"))

    async def _handle_unknown(self, frame: Image, analysis: ScreenAnalysis) -> None:
        self._unknown_count += 1
        self.action = f"écran inconnu ({self._unknown_count})"
        if self._unknown_count <= self.cfg.i("timing.unknown_max"):
            await self._sleep(self.cfg.f("timing.unknown_wait_s"))
            return
        self._unknown_count = 0
        await self._recover(frame, analysis, "écran inconnu persistant")

    async def _recover(self, frame: Image, analysis: ScreenAnalysis, reason: str) -> None:
        """Récupération bornée : bouton de fermeture → relance du jeu → Retour (avec délai de garde)."""
        self.metrics.inc("recoveries")
        self._safe_transition(B.RECOVER, reason)
        self._save_failure(reason.replace(" ", "_"), analysis.to_dict(), frame)
        button = self._find_button(frame, analysis, self.cfg.labels("@close"))
        if button is not None:
            log.info("Récupération (%s) : appui « %s »", reason, button.label)
            await self.touch.tap_rect(button.rect, analysis.width, analysis.height)
            await self._sleep(1.0)
            return
        package = self.cfg.s("game.package")
        if self.cfg.b("game.relaunch_if_foreground_differs") and package:
            try:
                fg = await self.adb.foreground_package()
            except AdbError:
                fg = None
            if fg and fg != package:
                log.warning("Application au premier plan : %s → relance de %s", fg, package)
                await self.adb.launch_package(package)
                await self._sleep(self.cfg.f("game.launch_wait_s"))
                return
        await self._guarded_back(reason)

    async def _guarded_back(self, reason: str) -> None:
        now = time.monotonic()
        if now - self._last_back < self.cfg.f("timing.back_cooldown_s"):
            await self._sleep(self.cfg.f("timing.unknown_wait_s"))
            return
        self._last_back = now
        log.info("Touche Retour (%s)", reason)
        await self.adb.keyevent("BACK")
        await self._sleep(1.0)

    # ================================================================== partie
    def _digit_params(self) -> DigitParams:
        return DigitParams.from_dict(self.cfg.section("digits"))

    async def _read_stable(self, frame: Image, analysis: ScreenAnalysis) -> tuple[GridReading, ScreenAnalysis] | None:
        threshold = self.cfg.f("digits.min_digit_confidence")
        for attempt in range(self.cfg.i("reading.max_rereads") + 1):
            if attempt:
                self.metrics.inc("rereads")
                await self._sleep(self.cfg.f("reading.reread_delay_ms") / 1000.0)
                frame = await self._capture()
                analysis = await self._analyze(frame)
                if analysis.kind != ScreenKind.GAME:
                    return None
            assert analysis.grid is not None
            reading = await asyncio.to_thread(read_grid, frame, analysis.grid, self.ocr, self._digit_params())
            low = reading.low_confidence(threshold)
            if low:
                log.debug("Lecture %d : %d case(s) incertaine(s)", attempt + 1, len(low))
                continue
            g = reading.geometry
            givens_only = [[c.value if c.kind == CellKind.GIVEN else 0 for c in row] for row in reading.cells]
            if find_conflicts(givens_only, g.box_rows, g.box_cols):
                log.info("Lecture %d incohérente (doublons) : relecture", attempt + 1)
                continue
            return reading, analysis
        self._save_failure("lecture_instable", analysis.to_dict(), frame)
        log.warning("Grille illisible après relectures")
        return None

    async def _new_context(self, reading: GridReading) -> GameContext | None:
        g = reading.geometry
        has_user = any(c.kind in (CellKind.USER, CellKind.ERROR) for row in reading.cells for c in row)
        givens = [[c.value if (c.kind == CellKind.GIVEN or not has_user) else 0 for c in row] for row in reading.cells]
        if find_conflicts(givens, g.box_rows, g.box_cols):
            self.metrics.inc("rereads")
            return None
        result = await asyncio.to_thread(solve, givens, g.box_rows, g.box_cols, 2, 5.0)
        if result.solution is None:
            log.warning("Aucune solution pour la grille lue (%s) : relecture", "délai" if result.timed_out else "incohérente")
            self.metrics.inc("rereads")
            return None
        if not result.unique:
            log.warning("Solution non unique : les erreurs signalées par le jeu affineront la solution")
        ctx = GameContext(signature=givens_signature(givens), n=g.n, box_rows=g.box_rows, box_cols=g.box_cols,
                          givens=givens, solution=result.solution)
        self.machine.set_game(ctx)
        self.metrics.game_started()
        self.sizer.current = None
        log.info("Nouvelle partie %d×%d (blocs %d×%d), %d chiffres donnés", g.n, g.n, g.box_rows, g.box_cols,
                 sum(1 for row in givens for v in row if v))
        return ctx

    async def _resolve_with_bans(self, ctx: GameContext, marked: list[Move]) -> bool:
        for m in marked:
            ctx.banned.setdefault(f"{m.row},{m.col}", [])
            if m.value not in ctx.banned[f"{m.row},{m.col}"]:
                ctx.banned[f"{m.row},{m.col}"].append(m.value)
        banned = {(int(k.split(",")[0]), int(k.split(",")[1])): set(v) for k, v in ctx.banned.items()}
        result = await asyncio.to_thread(solve, ctx.givens, ctx.box_rows, ctx.box_cols, 1, 5.0, banned)
        if result.solution is None:
            return False
        ctx.solution = result.solution
        self.machine.set_game(ctx)
        log.info("Solution réajustée après %d erreur(s) signalée(s) par le jeu", len(marked))
        return True

    def _update_progress(self, reading: GridReading) -> None:
        g = reading.geometry
        self.progress = {"filled": reading.filled_count(), "total": g.n * g.n, "n": g.n, "box": [g.box_rows, g.box_cols]}

    async def _ensure_toggles_off(self, frame: Image, analysis: ScreenAnalysis, signature: str) -> None:
        if self._toggles_done_for == signature:
            return
        self._toggles_done_for = signature
        sat = self.cfg.f("digits.colored_min_saturation")
        for label in self.cfg.labels("@toggles_must_be_off"):
            button = self._find_button(frame, analysis, [label])
            if button is not None and region_is_active(frame, button.rect, sat):
                log.info("Désactivation de « %s »", button.label)
                await self.touch.tap_rect(button.rect, analysis.width, analysis.height)
                await self._sleep(0.6)

    async def _play_game(self, frame: Image, analysis: ScreenAnalysis) -> None:
        self._safe_transition(B.READ_GRID, "grille détectée")
        self.action = "lecture de la grille"
        stable = await self._read_stable(frame, analysis)
        if stable is None:
            return
        reading, analysis = stable
        g = reading.geometry
        self._update_progress(reading)
        ctx = self.machine.game
        if ctx is None or not ctx.matches(reading.values(), g.n, g.box_rows, g.box_cols):
            ctx = await self._new_context(reading)
            if ctx is None:
                return
        self._safe_transition(B.SOLVE, "solution disponible")
        diff = diff_against_solution(reading.values(), reading.kinds(), ctx.givens, ctx.solution)
        if diff.given_violations:
            log.error("Chiffre initial différent de l'attendu en %s : arrêt de la partie", diff.given_violations[:3])
            self.machine.set_game(None)
            await self._recover(frame, analysis, "chiffre initial modifié")
            return
        if diff.error_marked:
            if not await self._resolve_with_bans(ctx, diff.error_marked):
                self.machine.set_game(None)
            return
        if diff.complete:
            self.action = "grille complète — attente de l'écran de fin"
            self._safe_transition(B.GAME_END, "grille complète")
            await self._sleep(self.cfg.f("timing.game_end_wait_s"))
            return
        await self._ensure_toggles_off(frame, analysis, ctx.signature)
        await self._wave_loop(ctx, reading, analysis, diff.pending, {(m.row, m.col) for m, _ in diff.wrong})

    async def _wave_loop(self, ctx: GameContext, reading: GridReading, analysis: ScreenAnalysis,
                         pending_moves: list[Move], wrong_cells: set[tuple[int, int]]) -> None:
        geom = reading.geometry
        keypad = analysis.keypad
        assert keypad is not None
        pending = self.planner.plan(pending_moves, ctx.givens, ctx.box_rows, ctx.box_cols)
        max_attempts = self.cfg.i("waves.max_attempts_per_cell")
        threshold = self.cfg.f("digits.min_digit_confidence")
        since_verify = 0
        while pending and not self._should_interrupt():
            missing_keys = {m.value for m in pending} - set(keypad.keys)
            if missing_keys:
                log.warning("Touches absentes du pavé : %s — re-détection", sorted(missing_keys))
                return
            erase_rect = None
            if wrong_cells and self.cfg.b("input.erase_before_overwrite") and self.last_frame is not None:
                btn = self._find_button(self.last_frame, analysis, self.cfg.labels("@erase"))
                erase_rect = btn.rect if btn else None
            tier = self.speed.tier()
            size = self.sizer.size(tier)
            wave, pending = pending[:size], pending[size:]
            for m in wave:
                key = f"{m.row},{m.col}"
                ctx.attempts[key] = ctx.attempts.get(key, 0) + 1
                if ctx.attempts[key] > max_attempts:
                    log.error("Case %s : %d tentatives sans succès — récupération", key, ctx.attempts[key] - 1)
                    ctx.attempts[key] = 0
                    self.machine.set_game(ctx)
                    if self.last_frame is not None:
                        await self._recover(self.last_frame, analysis, "case impossible à remplir")
                    return
            self._safe_transition(B.PLAY_WAVE, f"vague de {len(wave)}")
            self.action = f"vague {ctx.waves + 1} : {len(wave)} chiffre(s) — palier {tier.label}"
            done = await self.executor.place(wave, geom, keypad, tier, analysis.width, analysis.height,
                                             self._should_interrupt, erase_rect, wrong_cells)
            ctx.digits_placed += len(done)
            ctx.waves += 1
            self.metrics.inc("digits_placed", len(done))
            since_verify += 1
            if pending and since_verify < tier.verify_every and not self._should_interrupt():
                continue
            since_verify = 0
            # ---------------------------------------------------- vérification
            self._safe_transition(B.VERIFY_WAVE, "vérification")
            await asyncio.sleep(tier.settle_ms / 1000.0)
            t0 = time.monotonic()
            frame2 = await self._capture()
            analysis2 = await self._analyze(frame2)
            if analysis2.kind != ScreenKind.GAME or analysis2.grid is None:
                self.machine.set_game(ctx)
                return  # fin de partie ou pop-up : géré au tour suivant
            reading2 = await asyncio.to_thread(read_grid, frame2, analysis2.grid, self.ocr, self._digit_params())
            settle_ms = (time.monotonic() - t0) * 1000.0 + tier.settle_ms
            values2 = reading2.values()
            kinds2 = [[CellKind.UNKNOWN if c.confidence < threshold else c.kind for c in row] for row in reading2.cells]
            g2 = reading2.geometry
            if not ctx.matches(values2, g2.n, g2.box_rows, g2.box_cols):
                log.warning("La grille relue ne correspond plus au contexte : relecture complète")
                self.machine.set_game(ctx)
                return
            diff2 = diff_against_solution(values2, kinds2, ctx.givens, ctx.solution)
            wave_cells = {(m.row, m.col) for m in done}
            placement_failures = sum(1 for m in diff2.missing if (m.row, m.col) in wave_cells)
            misreads = sum(1 for m, _ in diff2.wrong if (m.row, m.col) in wave_cells)
            misreads += sum(1 for m in diff2.error_marked if (m.row, m.col) in wave_cells)
            outcome = WaveOutcome(planned=max(1, len(done)), placement_failures=placement_failures,
                                  misreads=misreads, adb_latency_p90_ms=self.adb.latency_p(90) or 0.0,
                                  settle_ms=settle_ms, cpu_percent=cpu_percent())
            self.metrics.inc("waves")
            if placement_failures or misreads:
                self.metrics.inc("wave_failures")
                ctx.wave_failures += 1
            if diff2.wrong:
                self.metrics.inc("corrections", len(diff2.wrong))
                ctx.corrections += len(diff2.wrong)
            self.speed.report(outcome)
            self.sizer.update(outcome.failure_rate, self.speed.tier())
            self._update_progress(reading2)
            self.machine.set_game(ctx)
            if diff2.given_violations:
                log.error("Chiffre initial altéré détecté : arrêt de sécurité de la partie")
                self.machine.set_game(None)
                await self._recover(frame2, analysis2, "chiffre initial altéré")
                return
            if diff2.error_marked:
                await self._resolve_with_bans(ctx, diff2.error_marked)
                return
            geom = g2
            keypad = analysis2.keypad or keypad
            analysis = analysis2
            wrong_cells = {(m.row, m.col) for m, _ in diff2.wrong}
            pending = self.planner.plan(diff2.pending, ctx.givens, ctx.box_rows, ctx.box_cols)
        if not pending and not self._should_interrupt():
            self.action = "grille remplie — attente de l'écran de fin"
            self._safe_transition(B.GAME_END, "grille remplie")
            await self._sleep(self.cfg.f("timing.game_end_wait_s"))

    def _finish_game(self, success: bool) -> None:
        ctx = self.machine.game
        if ctx is None:
            return
        duration = time.time() - ctx.started_at
        self.metrics.game_finished(success, duration)
        self.metrics.save()
        log.info("Partie %s en %.1f s (%d vagues, %d corrections)", "réussie" if success else "perdue",
                 duration, ctx.waves, ctx.corrections)
        self.machine.set_game(None)
        self.progress = {"filled": 0, "total": 0, "n": 0, "box": [0, 0]}

    # ================================================================== récupération ADB / émulateur
    async def _recover_adb(self) -> None:
        self.metrics.inc("adb_reconnects")
        try:
            await self.adb.ensure_connected()
            return
        except AdbError as exc:
            log.error("Reconnexion ADB impossible : %s", exc)
        if (self._consecutive_errors >= self.cfg.i("adb.restart_emulator_after_failures")
                and self.backend == "emulator"):
            log.warning("Redémarrage de l'émulateur (dernier recours)")
            proc = await asyncio.create_subprocess_exec("bash", str(PROJECT_ROOT / "scripts" / "start_emulator.sh"),
                                                        "--restart", cwd=str(PROJECT_ROOT))
            try:
                await asyncio.wait_for(proc.wait(), self.cfg.f("emulator.boot_timeout_s") + 60)
            except asyncio.TimeoutError:
                proc.kill()
            self._consecutive_errors = 0
        await self._sleep(self._backoff())

    async def _maybe_snapshot(self, force: bool = False) -> bool:
        every = self.cfg.f("emulator.snapshot_every_min")
        if not force and (every <= 0 or time.monotonic() - self._last_snapshot < every * 60):
            return False
        if not self.adb.serial.startswith("emulator-"):
            return False
        name = self.cfg.s("emulator.snapshot_name")
        log.info("Sauvegarde du snapshot émulateur « %s »", name)
        await self.adb.emu("avd", "snapshot", "save", name)
        self._last_snapshot = time.monotonic()
        return True

    # ================================================================== commandes
    def _remote_allowed(self) -> bool:
        return not self.control.ready or self.control.paused

    async def _handle_command(self, cmd: dict[str, Any]) -> tuple[bool, str | None]:
        ctype = str(cmd.get("type", ""))
        payload = cmd.get("payload") or {}
        if ctype == "ready":
            self.control.ready = True
            self.control.paused = False
            self.store.write("ready_once", {"at": time.time()})
            log.info("PRÊT reçu : le bot prend la main")
            return True, None
        if ctype == "pause":
            self.control.paused = True
            log.info("Pause demandée")
            return True, None
        if ctype == "resume":
            self.control.paused = False
            log.info("Reprise demandée")
            return True, None
        if ctype == "set_speed":
            ok = self.speed.set_mode(str(payload.get("tier", "")))
            self.sizer.current = None
            return ok, None if ok else "palier inconnu"
        if ctype == "set_config":
            patch = payload.get("patch")
            if not isinstance(patch, dict):
                return False, "patch manquant"
            try:
                restart = self.cfg.apply_patch(patch)
            except ConfigError as exc:
                return False, str(exc)
            self._after_reload()
            return True, (f"redémarrage requis pour : {', '.join(restart)}" if restart else None)
        if ctype == "set_screenshot_interval":
            self._screenshot_interval = max(0.0, float(payload.get("seconds", 2.0)))
            return True, None
        if ctype == "request_screenshot":
            self._want_screenshot = True
            return True, None
        if ctype == "save_snapshot":
            try:
                return await self._maybe_snapshot(force=True), None
            except AdbError as exc:
                return False, str(exc)
        if ctype in ("tap", "swipe", "key", "text"):
            if not self._remote_allowed():
                return False, "écran distant désactivé pendant que le bot joue (mettre en pause)"
            size = self.adb.screen_size
            if size is None:
                await self._capture()
                size = self.adb.screen_size
            assert size is not None
            w, h = size
            if ctype == "tap":
                await self.adb.tap(int(float(payload["x"]) * w), int(float(payload["y"]) * h), 60)
            elif ctype == "swipe":
                await self.adb.swipe(int(float(payload["x1"]) * w), int(float(payload["y1"]) * h),
                                     int(float(payload["x2"]) * w), int(float(payload["y2"]) * h),
                                     int(payload.get("ms", 300)))
            elif ctype == "key":
                await self.adb.keyevent(str(payload.get("key", "BACK")))
            else:
                await self.adb.text(str(payload.get("text", ""))[:500])
            self._want_screenshot = True
            return True, None
        return False, f"commande inconnue : {ctype}"

    def _reload_config(self) -> None:
        try:
            if self.cfg.reload_if_changed():
                log.info("Configuration rechargée à chaud (v%d)", self.cfg.version)
                self._after_reload()
        except ConfigError as exc:
            log.error("Configuration invalide, ancienne conservée : %s", exc)

    def _after_reload(self) -> None:
        current = self.sizer.current
        self._build_wave_tools()
        self.sizer.current = current
        set_console_level(self.cfg)
        self.hub.set_latest("config", self._config_payload())

    def _config_payload(self) -> dict[str, Any]:
        from bot.config import HOT_RELOADABLE
        return {"effective": self.cfg.data, "hot_reloadable": list(HOT_RELOADABLE)}

    # ================================================================== télémétrie
    def _status(self) -> dict[str, Any]:
        if not self.control.ready:
            status = "waiting_ready"
        elif self.control.paused:
            status = "paused"
        elif self.machine.state == B.RECOVER:
            status = "recovering"
        else:
            status = "running"
        return {
            "status": status, "state": self.machine.state.value, "reason": self.machine.reason,
            "screen": self.screen, "action": self.action, "progress": self.progress,
            "speed": {**self.speed.snapshot(), "wave_size": self.sizer.current},
            "ready": self.control.ready, "paused": self.control.paused, "first_launch": self.first_launch,
            "links": dict(self.hub.connected),
        }

    async def _telemetry_loop(self) -> None:
        last_stats = 0.0
        last_save = time.monotonic()
        while True:
            status = self._status()
            self.hub.set_latest("status", status)
            now = time.monotonic()
            if now - last_stats > 5:
                self.hub.set_latest("stats", self.metrics.snapshot())
                last_stats = now
                self.store.write("status", {**status, "stats": self.metrics.snapshot(), "at": time.time()})
            if now - last_save > 30:
                self.metrics.save()
                last_save = now
            await asyncio.sleep(self.cfg.f("dashboard.sync_interval_s"))

    async def _device_loop(self) -> None:
        while True:
            try:
                info = await self.adb.device_info()
                info["backend"] = self.backend
                self.hub.set_latest("device", info)
            except AdbError as exc:
                self.hub.set_latest("device", {"adb_state": f"erreur : {exc}", "backend": self.backend})
            await asyncio.sleep(30)

    async def _screenshot_loop(self) -> None:
        while True:
            interval = self._screenshot_interval
            if self.hub.screenshot_interval_hint is not None:
                interval = self.hub.screenshot_interval_hint
            if interval <= 0 and not self._want_screenshot:
                await asyncio.sleep(1.0)
                continue
            try:
                playing = self.control.ready and not self.control.paused
                stale = time.monotonic() - self.last_frame_at > max(interval, 0.5)
                if self.last_frame is None or (stale and not playing) or self._want_screenshot:
                    await self._capture()
                self._want_screenshot = False
                if self.last_frame is not None:
                    self.hub.set_latest("screenshot", self._encode(self.last_frame))
            except AdbError as exc:
                log.debug("Capture pour le dashboard impossible : %s", exc)
            await asyncio.sleep(max(0.3, interval) if interval > 0 else 0.5)

    def _encode(self, frame: Image) -> dict[str, Any]:
        h, w = frame.shape[:2]
        max_w = self.cfg.i("dashboard.screenshot_max_width")
        k = min(1.0, max_w / float(w))
        small = cv2.resize(frame, (int(w * k), int(h * k)), interpolation=cv2.INTER_AREA) if k < 1 else frame
        ok, buf = cv2.imencode(".jpg", small, [cv2.IMWRITE_JPEG_QUALITY, self.cfg.i("dashboard.screenshot_jpeg_quality")])
        if not ok:
            raise AdbError("encodage JPEG impossible")
        return {"mime": "image/jpeg", "w": small.shape[1], "h": small.shape[0], "src_w": w, "src_h": h,
                "b64": base64.b64encode(buf.tobytes()).decode("ascii")}

    def _save_failure(self, reason: str, details: dict[str, Any], frame: Image | None = None) -> None:
        if not self.cfg.b("logging.save_failure_screens"):
            return
        folder: Path = self.cfg.resolve_path(self.cfg.s("logging.failure_screens_dir"))
        folder.mkdir(parents=True, exist_ok=True)
        stamp = time.strftime("%Y%m%d-%H%M%S")
        base = folder / f"{stamp}-{reason[:40]}"
        img = frame if frame is not None else self.last_frame
        try:
            if img is not None:
                cv2.imwrite(str(base.with_suffix(".png")), img)
            base.with_suffix(".json").write_text(json.dumps(details, ensure_ascii=False, default=str, indent=1),
                                                 encoding="utf-8")
            files = sorted(folder.glob("*"), key=lambda p: p.stat().st_mtime)
            excess = len(files) - 2 * self.cfg.i("logging.failure_screens_max")
            for p in files[:max(0, excess)]:
                p.unlink(missing_ok=True)
        except OSError as exc:
            log.warning("Capture d'échec non enregistrée : %s", exc)
