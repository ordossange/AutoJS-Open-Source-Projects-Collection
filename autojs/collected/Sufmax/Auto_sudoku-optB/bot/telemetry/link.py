"""Liens sortants vers les dashboards : HTTP (Next.js local) et WebSocket (Cloudflare Worker).

Connexions toujours SORTANTES (aucun port entrant requis sur le VPS), backoff exponentiel
avec jitter, files bornées (les entrées les plus anciennes sont abandonnées en premier).
"""

from __future__ import annotations

import asyncio
import json
import logging
import os
import random
import socket
import time
from collections import deque
from typing import Any, Awaitable, Callable

import httpx

from bot import __version__
from bot.config import Config

log = logging.getLogger("bot.link")

CommandHandler = Callable[[dict[str, Any]], Awaitable[tuple[bool, str | None]]]
LATEST_TYPES: tuple[str, ...] = ("status", "stats", "device", "config", "screenshot")


class _Channel:
    """File d'un transport : événements (logs, acks) + dernières valeurs coalescées."""

    def __init__(self, maxlen: int) -> None:
        self.events: deque[dict[str, Any]] = deque(maxlen=maxlen)
        self.latest: dict[str, dict[str, Any]] = {}
        self.sent_versions: dict[str, int] = {}


class TelemetryHub:
    def __init__(self, cfg: Config, on_command: CommandHandler, backend: str) -> None:
        self.cfg = cfg
        self.machine_id = cfg.s("machine.id")
        self.on_command = on_command
        self.backend = backend
        self._seq = 0
        self._versions: dict[str, int] = {}
        self._latest: dict[str, dict[str, Any]] = {}
        transports = [str(t) for t in cfg.get("dashboard.transports")]
        maxlen = cfg.i("dashboard.queue_max")
        self.channels: dict[str, _Channel] = {t: _Channel(maxlen) for t in transports if t in ("http", "ws")}
        self.token = os.environ.get(cfg.s("dashboard.token_env"), "")
        self.connected: dict[str, bool] = {t: False for t in self.channels}
        self.screenshot_interval_hint: float | None = None

    # ------------------------------------------------------------------ émission
    def _envelope(self, mtype: str, data: dict[str, Any]) -> dict[str, Any]:
        self._seq += 1
        return {"v": 1, "type": mtype, "machine_id": self.machine_id, "ts": time.time(), "seq": self._seq, "data": data}

    def emit(self, mtype: str, data: dict[str, Any]) -> None:
        env = self._envelope(mtype, data)
        for ch in self.channels.values():
            ch.events.append(env)

    def emit_log(self, entry: dict[str, Any]) -> None:
        if entry.get("logger", "").startswith("bot.link"):
            return  # évite les boucles de télémétrie
        self.emit("log", entry)

    def set_latest(self, mtype: str, data: dict[str, Any]) -> None:
        self._versions[mtype] = self._versions.get(mtype, 0) + 1
        self._latest[mtype] = data

    def _drain(self, ch: _Channel, limit: int = 200) -> list[dict[str, Any]]:
        batch: list[dict[str, Any]] = []
        for mtype in LATEST_TYPES:
            ver = self._versions.get(mtype, 0)
            if ver and ch.sent_versions.get(mtype) != ver:
                batch.append(self._envelope(mtype, self._latest[mtype]))
                ch.sent_versions[mtype] = ver
        while ch.events and len(batch) < limit:
            batch.append(ch.events.popleft())
        return batch

    def _hello(self) -> dict[str, Any]:
        return self._envelope("hello", {
            "version": __version__, "hostname": socket.gethostname(), "backend": self.backend,
            "capabilities": ["tap", "swipe", "key", "text", "snapshot"],
        })

    async def _dispatch(self, ch_name: str, command: dict[str, Any]) -> None:
        cid = str(command.get("id", ""))
        try:
            ok, err = await self.on_command(command)
        except Exception as exc:  # la commande échoue, pas le lien
            log.exception("Commande %s en échec", command.get("type"))
            ok, err = False, str(exc)
        env = self._envelope("ack", {"command_id": cid, "ok": ok, "error": err})
        self.channels[ch_name].events.append(env)

    # ------------------------------------------------------------------ transports
    async def run(self) -> None:
        tasks = []
        if "http" in self.channels:
            tasks.append(asyncio.create_task(self._http_loop()))
        if "ws" in self.channels:
            if not self.cfg.s("dashboard.ws_url"):
                log.warning("Transport ws activé mais dashboard.ws_url est vide : ignoré")
            else:
                tasks.append(asyncio.create_task(self._ws_loop()))
        if not tasks:
            return
        await asyncio.gather(*tasks)

    def _headers(self) -> dict[str, str]:
        return {"Authorization": f"Bearer {self.token}"} if self.token else {}

    async def _http_loop(self) -> None:
        ch = self.channels["http"]
        url = self.cfg.s("dashboard.http_url").rstrip("/") + "/api/bot/sync"
        backoff = 1.0
        first = True
        async with httpx.AsyncClient(timeout=10.0) as client:
            while True:
                batch = self._drain(ch)
                if first:
                    batch.insert(0, self._hello())
                try:
                    resp = await client.post(url, json={"machine_id": self.machine_id, "messages": batch},
                                             headers=self._headers())
                    if resp.status_code == 401:
                        raise RuntimeError("401 : BOT_TOKEN refusé par le dashboard")
                    resp.raise_for_status()
                    data = resp.json()
                    first = False
                    if not self.connected["http"]:
                        log.info("Lien HTTP établi : %s", url)
                    self.connected["http"] = True
                    backoff = 1.0
                    interval = data.get("screenshot_interval")
                    if isinstance(interval, (int, float)):
                        self.screenshot_interval_hint = float(interval)
                    for command in data.get("commands", []):
                        await self._dispatch("http", command)
                    await asyncio.sleep(self.cfg.f("dashboard.sync_interval_s"))
                except Exception as exc:
                    # Remise en file des événements non livrés (dans la limite de la file)
                    for env in reversed([b for b in batch if b["type"] in ("log", "ack")]):
                        ch.events.appendleft(env)
                    ch.sent_versions.clear()
                    if self.connected["http"]:
                        log.warning("Lien HTTP perdu : %s", exc)
                    self.connected["http"] = False
                    first = True
                    await asyncio.sleep(backoff * random.uniform(0.8, 1.2))
                    backoff = min(60.0, backoff * 2)

    async def _ws_loop(self) -> None:
        ch = self.channels["ws"]
        try:
            from websockets.asyncio.client import connect as ws_connect  # websockets >= 13
            header_kw = "additional_headers"
        except ImportError:  # pragma: no cover - ancienne API
            from websockets.client import connect as ws_connect  # type: ignore[no-redef]
            header_kw = "extra_headers"
        base = self.cfg.s("dashboard.ws_url")
        url = f"{base}{'&' if '?' in base else '?'}machine={self.machine_id}"
        backoff = 1.0
        while True:
            try:
                async with ws_connect(url, **{header_kw: self._headers()}, max_size=8 * 1024 * 1024,
                                      ping_interval=20, ping_timeout=20) as ws:
                    log.info("Lien WebSocket établi : %s", base)
                    self.connected["ws"] = True
                    backoff = 1.0
                    ch.sent_versions.clear()
                    await ws.send(json.dumps(self._hello()))

                    async def sender() -> None:
                        while True:
                            for env in self._drain(ch):
                                await ws.send(json.dumps(env, default=str))
                            await asyncio.sleep(0.25)

                    async def receiver() -> None:
                        async for raw in ws:
                            msg = json.loads(raw)
                            if msg.get("type") == "command" and isinstance(msg.get("command"), dict):
                                await self._dispatch("ws", msg["command"])

                    done, pending = await asyncio.wait(
                        [asyncio.create_task(sender()), asyncio.create_task(receiver())],
                        return_when=asyncio.FIRST_EXCEPTION)
                    for task in pending:
                        task.cancel()
                    for task in done:
                        exc = task.exception()
                        if exc:
                            raise exc
            except asyncio.CancelledError:
                raise
            except Exception as exc:
                if self.connected["ws"]:
                    log.warning("Lien WebSocket perdu : %s", exc)
                self.connected["ws"] = False
                await asyncio.sleep(backoff * random.uniform(0.8, 1.2))
                backoff = min(60.0, backoff * 2)
