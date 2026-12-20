import asyncio
import logging
import os
import time

from fastapi import HTTPException, WebSocket

from .auth import get_auth_service

logger = logging.getLogger(__name__)


class FrameBroadcastHub:
    def __init__(self, name: str = "default"):
        self.name = name
        self._clients: set[WebSocket] = set()
        self._lock = asyncio.Lock()
        # Last frame received from device (ingest timestamp).
        self._last_frame_at_ms = 0
        self._last_broadcast_at_ms = 0
        self._min_broadcast_interval_ms = max(0, int(os.getenv("LIVE_FEED_MIN_INTERVAL_MS", "1000")))
        self._send_timeout_sec = max(0.2, float(os.getenv("LIVE_FEED_SEND_TIMEOUT_SEC", "2.5")))

    async def connect(self, websocket: WebSocket):
        await websocket.accept()
        async with self._lock:
            self._clients.add(websocket)

    async def disconnect(self, websocket: WebSocket):
        async with self._lock:
            self._clients.discard(websocket)

    async def broadcast_frame(
        self,
        image_base64: str,
        *,
        package_name: str | None = None,
        activity_name: str | None = None,
    ):
        now_ms = int(time.time() * 1000)
        self._last_frame_at_ms = now_ms
        if not image_base64:
            return False
        if (
            self._min_broadcast_interval_ms > 0
            and (now_ms - self._last_broadcast_at_ms) < self._min_broadcast_interval_ms
        ):
            return False

        payload = {
            "type": "frame",
            "ts": now_ms,
            "content_type": "image/jpeg",
            "image_base64": image_base64,
            "package_name": package_name,
            "activity_name": activity_name,
        }

        async with self._lock:
            clients = list(self._clients)

        if not clients:
            return False

        async def _send(ws: WebSocket):
            try:
                await asyncio.wait_for(ws.send_json(payload), timeout=self._send_timeout_sec)
                return None
            except Exception:
                return ws

        results = await asyncio.gather(*[_send(ws) for ws in clients])
        dead_clients = [ws for ws in results if ws]

        if dead_clients:
            async with self._lock:
                for ws in dead_clients:
                    self._clients.discard(ws)

        self._last_broadcast_at_ms = now_ms
        return True

    async def send_meta(self, websocket: WebSocket):
        try:
            await websocket.send_json(
                {
                    "type": "meta",
                    "mode": "ws_live_feed",
                    "ts": int(time.time() * 1000),
                    "connected_clients": self.client_count,
                    "last_frame_at_ms": self._last_frame_at_ms,
                }
            )
        except Exception:
            pass

    @property
    def client_count(self) -> int:
        return len(self._clients)

    @property
    def last_frame_at_ms(self) -> int:
        return self._last_frame_at_ms


def validate_ws_user_from_token(token: str | None) -> dict:
    auth = get_auth_service()
    raw_token = auth.extract_token(None, token)
    payload = auth.verify_access_token(raw_token)
    user = auth.get_user_by_id(payload.get("sub", ""))
    if not user:
        raise HTTPException(status_code=401, detail="用户不存在。")
    if user.get("status") != "approved":
        raise HTTPException(status_code=403, detail="账号不可用。")
    return user
