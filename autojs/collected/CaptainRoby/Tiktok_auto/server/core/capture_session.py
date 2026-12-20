import os
import time

from .paths import project_path


def _env_bool(name: str, default: bool) -> bool:
    raw = os.getenv(name)
    if raw is None:
        return default
    return raw.strip().lower() in {"1", "true", "yes", "on"}


class CaptureSessionManager:
    def __init__(self):
        self.root_dir = str(project_path(os.getenv("CAPTURE_ROOT_DIR", "runtime/capture_sessions")))
        self.require_manual_start = _env_bool("MANUAL_START_REQUIRED", True)
        self.latest_image_path = os.path.join(self.root_dir, "latest.jpg")

        self.current_session_id: str | None = None
        self.current_session_dir: str | None = None
        self.current_session_started_at_ms: int = 0
        self.run_enabled: bool = not self.require_manual_start

        os.makedirs(self.root_dir, exist_ok=True)

    def _build_session_id(self, now_ms: int) -> str:
        head = time.strftime("%Y%m%d_%H%M%S", time.localtime(now_ms / 1000))
        return f"{head}_{now_ms % 1000:03d}"

    def begin_new_session(self, now_ms: int | None = None) -> str:
        ts = int(now_ms or (time.time() * 1000))
        session_id = self._build_session_id(ts)
        session_dir = os.path.join(self.root_dir, session_id)
        os.makedirs(session_dir, exist_ok=True)

        self.current_session_id = session_id
        self.current_session_dir = session_dir
        self.current_session_started_at_ms = ts
        # Session rollover (e.g. reconnect) should not implicitly stop/start task execution.
        # run_enabled is controlled by explicit /control/start and /control/stop only.
        return session_id

    def ensure_session(self, now_ms: int | None = None) -> str:
        if not self.current_session_id or not self.current_session_dir:
            return self.begin_new_session(now_ms=now_ms)
        return self.current_session_id

    def set_run_enabled(self, enabled: bool):
        self.run_enabled = bool(enabled)

    def save_frame_bytes(self, img_bytes: bytes, now_ms: int | None = None) -> str:
        ts = int(now_ms or (time.time() * 1000))
        self.ensure_session(now_ms=ts)
        assert self.current_session_dir is not None

        frame_path = os.path.join(self.current_session_dir, f"{ts}.jpg")
        session_latest = os.path.join(self.current_session_dir, "latest.jpg")
        with open(frame_path, "wb") as f:
            f.write(img_bytes)
        with open(session_latest, "wb") as f:
            f.write(img_bytes)
        with open(self.latest_image_path, "wb") as f:
            f.write(img_bytes)
        return frame_path

    def status(self) -> dict:
        started_at = (
            time.strftime("%Y-%m-%d %H:%M:%S", time.localtime(self.current_session_started_at_ms / 1000))
            if self.current_session_started_at_ms > 0
            else None
        )
        return {
            "run_enabled": self.run_enabled,
            "awaiting_start": not self.run_enabled,
            "session_id": self.current_session_id,
            "session_started_at": started_at,
            "session_dir": self.current_session_dir,
            "capture_root_dir": self.root_dir,
        }
