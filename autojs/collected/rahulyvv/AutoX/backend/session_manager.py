"""
AutoX Session Manager — Thread-safe multi-user run tracking.

Manages up to MAX_CONCURRENT simultaneous autonomous agent runs.
Each run gets an isolated RunState with its own event queue for SSE streaming.
"""

import queue
import threading
import time
import uuid
from dataclasses import dataclass, field
from typing import Any, Dict, List, Optional

MAX_CONCURRENT = 3
RUN_TTL = 3600  # seconds before completed runs are purged from memory


@dataclass
class RunState:
    run_id: str
    goal: str
    user_id: str
    status: str          # queued | planning | running | retrying | done | failed
    started_at: float
    events: queue.Queue = field(default_factory=queue.Queue)
    result: Optional[Any] = None
    tasks_total: int = 0
    tasks_done: int = 0
    tasks_failed: int = 0
    current_task: str = ""
    error: str = ""
    continuous: bool = False


class SessionManager:
    """
    Thread-safe registry of active and recent autonomous agent runs.

    Allows up to MAX_CONCURRENT runs simultaneously. Each run is
    identified by a short run_id and carries its own SSE event queue
    so the streaming endpoint can read progress without shared state.
    """

    def __init__(self):
        self._runs: Dict[str, RunState] = {}
        self._lock = threading.Lock()

    # ── Capacity ──────────────────────────────

    def active_count(self) -> int:
        with self._lock:
            return sum(
                1 for r in self._runs.values()
                if r.status in ("queued", "planning", "running", "retrying")
            )

    def can_accept(self) -> bool:
        return self.active_count() < MAX_CONCURRENT

    # ── Lifecycle ─────────────────────────────

    def create_run(self, goal: str, user_id: str = "user", continuous: bool = False) -> RunState:
        if not self.can_accept():
            raise RuntimeError(
                f"Max concurrent runs ({MAX_CONCURRENT}) reached — try again shortly"
            )
        run_id = uuid.uuid4().hex[:8]
        state = RunState(
            run_id=run_id,
            goal=goal,
            user_id=user_id,
            status="queued",
            started_at=time.time(),
            continuous=continuous,
        )
        with self._lock:
            self._runs[run_id] = state
        return state

    def get_run(self, run_id: str) -> Optional[RunState]:
        return self._runs.get(run_id)

    # ── Listing ───────────────────────────────

    def list_runs(self, include_done: bool = True) -> List[Dict]:
        self._cleanup()
        with self._lock:
            runs = list(self._runs.values())
        runs.sort(key=lambda r: r.started_at, reverse=True)
        result = []
        for r in runs:
            if not include_done and r.status in ("done", "failed"):
                continue
            result.append({
                "run_id": r.run_id,
                "goal": r.goal[:80],
                "user_id": r.user_id,
                "status": r.status,
                "started_at": r.started_at,
                "tasks_total": r.tasks_total,
                "tasks_done": r.tasks_done,
                "tasks_failed": r.tasks_failed,
                "current_task": r.current_task,
                "continuous": r.continuous,
                "elapsed": round(time.time() - r.started_at, 1),
            })
        return result

    def get_run_status(self, run_id: str) -> Optional[Dict]:
        state = self.get_run(run_id)
        if not state:
            return None
        return {
            "run_id": state.run_id,
            "goal": state.goal,
            "user_id": state.user_id,
            "status": state.status,
            "tasks_total": state.tasks_total,
            "tasks_done": state.tasks_done,
            "tasks_failed": state.tasks_failed,
            "current_task": state.current_task,
            "continuous": state.continuous,
            "elapsed": round(time.time() - state.started_at, 1),
            "error": state.error,
        }

    # ── Cleanup ───────────────────────────────

    def _cleanup(self):
        now = time.time()
        with self._lock:
            stale = [
                rid for rid, r in self._runs.items()
                if r.status in ("done", "failed") and now - r.started_at > RUN_TTL
            ]
            for rid in stale:
                del self._runs[rid]


# ─────────────────────────────────────────────
#  Singleton
# ─────────────────────────────────────────────

_manager: Optional[SessionManager] = None


def get_session_manager() -> SessionManager:
    global _manager
    if _manager is None:
        _manager = SessionManager()
    return _manager
