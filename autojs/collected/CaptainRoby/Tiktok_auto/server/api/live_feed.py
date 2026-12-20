from __future__ import annotations

from fastapi import APIRouter, HTTPException, WebSocket, WebSocketDisconnect

from ..core.frame_stream import validate_ws_user_from_token
from ..core.runtime import frame_hub

router = APIRouter()


@router.websocket("/ws/live-feed")
async def ws_live_feed(websocket: WebSocket, token: str | None = None):
    try:
        _ = validate_ws_user_from_token(token)
    except HTTPException as exc:
        code = 4401 if exc.status_code == 401 else 4403
        await websocket.close(code=code, reason=str(exc.detail))
        return

    await frame_hub.connect(websocket)
    await frame_hub.send_meta(websocket)
    try:
        while True:
            # Client may send keepalive ping frames; ignore payload.
            await websocket.receive_text()
    except WebSocketDisconnect:
        pass
    finally:
        await frame_hub.disconnect(websocket)
