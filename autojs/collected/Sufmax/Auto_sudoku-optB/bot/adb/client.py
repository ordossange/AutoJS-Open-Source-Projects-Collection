"""Client ADB asynchrone : commandes, shell persistant d'injection, capture, reconnexion."""

from __future__ import annotations

import asyncio
import logging
import re
import shlex
import shutil
import statistics
import time
from collections import deque
from pathlib import Path
from typing import Any

import cv2
import numpy as np

from bot.config import PROJECT_ROOT
from bot.models import Image

log = logging.getLogger("bot.adb")


class AdbError(Exception):
    """Échec d'une commande ADB."""


class AdbDisconnected(AdbError):
    """Aucun appareil utilisable."""


def find_adb(configured: str) -> str:
    """Chemin d'adb : configuré, SDK persistant, puis PATH."""
    candidates = [configured] if configured else []
    candidates.append(str(PROJECT_ROOT / ".persist" / "android-sdk" / "platform-tools" / "adb"))
    for cand in candidates:
        if cand and Path(cand).exists():
            return cand
    found = shutil.which("adb")
    if found:
        return found
    raise AdbError("adb introuvable : lancez ./run.sh (installe platform-tools) ou renseignez adb.path")


class AdbClient:
    """Pilote un appareil Android unique via adb."""

    def __init__(self, adb_path: str, serial: str, command_timeout_s: float,
                 screencap_timeout_s: float, reconnect_attempts: int, reconnect_delay_s: float) -> None:
        self.adb = adb_path
        self.configured_serial = serial
        self.serial: str = serial
        self.command_timeout = command_timeout_s
        self.screencap_timeout = screencap_timeout_s
        self.reconnect_attempts = reconnect_attempts
        self.reconnect_delay = reconnect_delay_s
        self._input_proc: asyncio.subprocess.Process | None = None
        self._input_lock = asyncio.Lock()
        self._marker = 0
        self.input_latencies_ms: deque[float] = deque(maxlen=50)
        self.screencap_ms: deque[float] = deque(maxlen=50)
        self.screen_size: tuple[int, int] | None = None

    # ------------------------------------------------------------------ bas niveau
    async def _exec(self, *args: str, timeout: float | None = None, with_serial: bool = True) -> bytes:
        cmd = [self.adb]
        if with_serial and self.serial:
            cmd += ["-s", self.serial]
        cmd += list(args)
        proc = await asyncio.create_subprocess_exec(
            *cmd, stdout=asyncio.subprocess.PIPE, stderr=asyncio.subprocess.PIPE)
        try:
            out, err = await asyncio.wait_for(proc.communicate(), timeout or self.command_timeout)
        except asyncio.TimeoutError as exc:
            proc.kill()
            await proc.wait()
            raise AdbError(f"timeout : {' '.join(args[:4])}") from exc
        if proc.returncode != 0:
            message = err.decode(errors="replace").strip() or out.decode(errors="replace").strip()
            if "not found" in message or "offline" in message or "no devices" in message:
                raise AdbDisconnected(message)
            raise AdbError(f"adb {' '.join(args[:3])} → {message}")
        return out

    async def shell(self, command: str, timeout: float | None = None) -> str:
        out = await self._exec("shell", command, timeout=timeout)
        return out.decode(errors="replace")

    # ------------------------------------------------------------------ connexion
    async def devices(self) -> list[tuple[str, str]]:
        out = (await self._exec("devices", with_serial=False)).decode(errors="replace")
        result: list[tuple[str, str]] = []
        for line in out.splitlines()[1:]:
            parts = line.split()
            if len(parts) >= 2:
                result.append((parts[0], parts[1]))
        return result

    async def _resolve_serial(self) -> None:
        if self.configured_serial and ":" in self.configured_serial:
            await self._exec("connect", self.configured_serial, with_serial=False, timeout=10)
            self.serial = self.configured_serial
            return
        if self.configured_serial:
            self.serial = self.configured_serial
            return
        devices = [d for d in await self.devices() if d[1] == "device"]
        if not devices:
            raise AdbDisconnected("aucun appareil en état 'device'")
        devices.sort(key=lambda d: (not d[0].startswith("emulator-"), d[0]))
        self.serial = devices[0][0]

    async def state(self) -> str:
        try:
            out = await self._exec("get-state", timeout=5)
            return out.decode().strip()
        except AdbError as exc:
            return f"unavailable ({exc})"

    async def ensure_connected(self) -> None:
        """Garantit un appareil `device` ; tente reconnexions puis redémarrage du serveur adb."""
        last: Exception | None = None
        for attempt in range(1, self.reconnect_attempts + 1):
            try:
                await self._resolve_serial()
                if (await self.state()) == "device":
                    return
            except AdbError as exc:
                last = exc
            log.warning("ADB indisponible (tentative %d/%d)", attempt, self.reconnect_attempts)
            await self._close_input()
            try:
                if attempt == self.reconnect_attempts - 1:
                    await self._exec("kill-server", with_serial=False, timeout=10)
                    await self._exec("start-server", with_serial=False, timeout=20)
                else:
                    await self._exec("reconnect", with_serial=False, timeout=10)
            except AdbError as exc:
                last = exc
            await asyncio.sleep(self.reconnect_delay * attempt)
        raise AdbDisconnected(f"appareil injoignable après {self.reconnect_attempts} tentatives : {last}")

    async def wait_boot_completed(self, timeout_s: float) -> None:
        deadline = time.monotonic() + timeout_s
        while time.monotonic() < deadline:
            try:
                if (await self.shell("getprop sys.boot_completed", timeout=5)).strip() == "1":
                    return
            except AdbError:
                pass
            await asyncio.sleep(2)
        raise AdbError("démarrage Android non terminé dans le délai")

    # ------------------------------------------------------------------ capture
    async def screencap(self) -> Image:
        """Capture PNG via exec-out, décodée en BGR."""
        t0 = time.monotonic()
        data = await self._exec("exec-out", "screencap", "-p", timeout=self.screencap_timeout)
        if len(data) < 100:
            raise AdbError("capture vide")
        arr = np.frombuffer(data, dtype=np.uint8)
        img = cv2.imdecode(arr, cv2.IMREAD_COLOR)
        if img is None:
            raise AdbError("capture illisible (PNG corrompu)")
        self.screencap_ms.append((time.monotonic() - t0) * 1000.0)
        self.screen_size = (int(img.shape[1]), int(img.shape[0]))
        return img

    # ------------------------------------------------------------------ injection
    async def _ensure_input_shell(self) -> asyncio.subprocess.Process:
        if self._input_proc is None or self._input_proc.returncode is not None:
            cmd = [self.adb] + (["-s", self.serial] if self.serial else []) + ["shell"]
            self._input_proc = await asyncio.create_subprocess_exec(
                *cmd, stdin=asyncio.subprocess.PIPE, stdout=asyncio.subprocess.PIPE,
                stderr=asyncio.subprocess.STDOUT)
        return self._input_proc

    async def _close_input(self) -> None:
        proc, self._input_proc = self._input_proc, None
        if proc is not None and proc.returncode is None:
            try:
                proc.kill()
                await proc.wait()
            except ProcessLookupError:
                pass

    async def run_input(self, command: str) -> float:
        """Exécute une commande dans le shell persistant et attend sa fin (marqueur).

        Renvoie la latence en ms. Ne rejoue JAMAIS la commande en cas d'erreur :
        l'appelant re-capture et vérifie (correction du double appui historique).
        """
        async with self._input_lock:
            proc = await self._ensure_input_shell()
            assert proc.stdin is not None and proc.stdout is not None
            self._marker += 1
            marker = f"__SA_DONE_{self._marker}__"
            t0 = time.monotonic()
            try:
                proc.stdin.write(f"{command}; echo {marker}\n".encode())
                await proc.stdin.drain()
                while True:
                    line = await asyncio.wait_for(proc.stdout.readline(), self.command_timeout)
                    if not line:
                        raise AdbDisconnected("shell d'injection fermé")
                    if marker.encode() in line:
                        break
            except (asyncio.TimeoutError, ConnectionError, BrokenPipeError) as exc:
                await self._close_input()
                raise AdbError(f"injection échouée : {command}") from exc
            latency = (time.monotonic() - t0) * 1000.0
            self.input_latencies_ms.append(latency)
            return latency

    async def tap(self, x: int, y: int, press_ms: int, end: tuple[int, int] | None = None) -> float:
        """Appui à (x, y) d'une durée `press_ms` ; `end` permet un micro-glissement."""
        ex, ey = end if end else (x, y)
        if press_ms <= 0 and end is None:
            return await self.run_input(f"input tap {x} {y}")
        return await self.run_input(f"input swipe {x} {y} {ex} {ey} {max(1, press_ms)}")

    async def swipe(self, x1: int, y1: int, x2: int, y2: int, ms: int) -> float:
        return await self.run_input(f"input swipe {x1} {y1} {x2} {y2} {max(1, ms)}")

    async def keyevent(self, key: str) -> float:
        code = key if key.startswith("KEYCODE_") else f"KEYCODE_{key.upper()}"
        if not re.fullmatch(r"KEYCODE_[A-Z0-9_]+", code):
            raise AdbError(f"touche invalide : {key}")
        return await self.run_input(f"input keyevent {code}")

    async def text(self, value: str) -> float:
        escaped = value.replace(" ", "%s")
        return await self.run_input(f"input text {shlex.quote(escaped)}")

    # ------------------------------------------------------------------ informations
    async def foreground_package(self) -> str | None:
        out = await self.shell("dumpsys activity activities | grep -E 'topResumedActivity|mResumedActivity'")
        match = re.search(r"u0 ([\w.]+)/", out)
        return match.group(1) if match else None

    async def launch_package(self, package: str) -> None:
        if not re.fullmatch(r"[\w.]+", package):
            raise AdbError(f"nom de paquet invalide : {package}")
        await self.shell(f"monkey -p {package} -c android.intent.category.LAUNCHER 1")

    async def emu(self, *args: str) -> str:
        """Commande console émulateur (`adb emu ...`), uniquement pour emulator-*."""
        if not self.serial.startswith("emulator-"):
            raise AdbError("commande émulateur indisponible pour ce backend")
        return (await self._exec("emu", *args, timeout=120)).decode(errors="replace")

    async def device_info(self) -> dict[str, Any]:
        info: dict[str, Any] = {"serial": self.serial, "adb_state": await self.state()}
        if info["adb_state"] != "device":
            info["emulator_state"] = "unreachable"
            return info
        props = await self.shell(
            "getprop ro.product.model; getprop ro.build.version.release; getprop ro.build.version.sdk;"
            " getprop sys.boot_completed; wm size; wm density; grep MemTotal /proc/meminfo;"
            " dumpsys battery | grep level")
        lines = [ln.strip() for ln in props.splitlines()]
        info["model"] = lines[0] if lines else ""
        info["android"] = lines[1] if len(lines) > 1 else ""
        info["sdk"] = int(lines[2]) if len(lines) > 2 and lines[2].isdigit() else None
        info["emulator_state"] = "booted" if len(lines) > 3 and lines[3] == "1" else "booting"
        text = "\n".join(lines)
        size = re.findall(r"(\d+)x(\d+)", text)
        if size:
            w, h = size[-1]
            info["resolution"] = [int(w), int(h)]
        dens = re.findall(r"density: (\d+)", text)
        info["dpi"] = int(dens[-1]) if dens else None
        mem = re.search(r"MemTotal:\s+(\d+)", text)
        info["ram_mb"] = int(mem.group(1)) // 1024 if mem else None
        bat = re.search(r"level: (\d+)", text)
        info["battery"] = int(bat.group(1)) if bat else None
        info["input_latency_p50_ms"] = self.latency_p(50)
        info["screencap_p50_ms"] = round(statistics.median(self.screencap_ms), 1) if self.screencap_ms else None
        return info

    def latency_p(self, pct: int) -> float | None:
        if not self.input_latencies_ms:
            return None
        values = sorted(self.input_latencies_ms)
        idx = min(len(values) - 1, int(round(pct / 100.0 * (len(values) - 1))))
        return round(values[idx], 1)

    async def close(self) -> None:
        await self._close_input()
