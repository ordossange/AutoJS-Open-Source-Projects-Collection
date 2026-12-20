"""行为状态持久化：SQLite（独立于 Postgres 记忆库，坏了自己吞掉，不影响聊天）。"""

from __future__ import annotations

import asyncio
import sqlite3
import threading
import time
from pathlib import Path
from typing import Any

import structlog

from .affect import AffectState
from .state import Diary, EmotionState

log = structlog.get_logger(__name__)

_SCHEMA = """
CREATE TABLE IF NOT EXISTS state (
  key TEXT PRIMARY KEY,
  value TEXT NOT NULL,
  updated_at REAL NOT NULL
);
CREATE TABLE IF NOT EXISTS emotion (
  id INTEGER PRIMARY KEY AUTOINCREMENT,
  mood TEXT NOT NULL,
  energy REAL NOT NULL,
  reason TEXT,
  created_at REAL NOT NULL
);
CREATE TABLE IF NOT EXISTS diary (
  id INTEGER PRIMARY KEY AUTOINCREMENT,
  day TEXT UNIQUE NOT NULL,
  content TEXT NOT NULL,
  created_at REAL NOT NULL
);
CREATE TABLE IF NOT EXISTS proactive_log (
  id INTEGER PRIMARY KEY AUTOINCREMENT,
  kind TEXT NOT NULL,
  text TEXT NOT NULL,
  created_at REAL NOT NULL
);
CREATE TABLE IF NOT EXISTS affect_state (
  id INTEGER PRIMARY KEY CHECK (id = 1),
  energy REAL NOT NULL DEFAULT 0.65,
  valence REAL NOT NULL DEFAULT 0.0,
  arousal REAL NOT NULL DEFAULT 0.35,
  affection REAL NOT NULL DEFAULT 0.55,
  trust REAL NOT NULL DEFAULT 0.65,
  irritation REAL NOT NULL DEFAULT 0.0,
  mood TEXT NOT NULL DEFAULT '平静',
  updated_at REAL NOT NULL,
  version INTEGER NOT NULL DEFAULT 0
);
CREATE TABLE IF NOT EXISTS affect_events (
  id INTEGER PRIMARY KEY AUTOINCREMENT,
  session_id TEXT NOT NULL DEFAULT '',
  created_at REAL NOT NULL,
  source TEXT NOT NULL DEFAULT '',
  kind TEXT NOT NULL DEFAULT '',
  delta_json TEXT NOT NULL DEFAULT '{}',
  note TEXT NOT NULL DEFAULT ''
);
CREATE INDEX IF NOT EXISTS idx_affect_events_time
  ON affect_events(created_at DESC);
CREATE TABLE IF NOT EXISTS diary_reflections (
  id INTEGER PRIMARY KEY AUTOINCREMENT,
  day TEXT NOT NULL,
  theme TEXT NOT NULL,
  weight REAL NOT NULL DEFAULT 0.5,
  created_at REAL NOT NULL,
  UNIQUE(day, theme)
);
"""


class BehaviorStore:
    def __init__(self, path: str | Path) -> None:
        self.path = Path(path)
        self.path.parent.mkdir(parents=True, exist_ok=True)
        self._lock = threading.Lock()
        self._init_schema()

    # ------------------------------------------------------------------ 基础
    def _connect(self) -> sqlite3.Connection:
        conn = sqlite3.connect(self.path, timeout=5)
        conn.row_factory = sqlite3.Row
        return conn

    def _init_schema(self) -> None:
        with self._lock, self._connect() as conn:
            conn.executescript(_SCHEMA)
            conn.execute("PRAGMA journal_mode=WAL")
            conn.execute("PRAGMA busy_timeout=5000")
            # 旧 emotion 表迁移到 affect_state（只取最新一行，失败也不影响聊天）
            try:
                row = conn.execute("SELECT COUNT(*) AS n FROM affect_state").fetchone()
                if row and int(row["n"]) == 0:
                    latest = conn.execute(
                        "SELECT mood, energy, created_at FROM emotion ORDER BY id DESC LIMIT 1"
                    ).fetchone()
                    mood = latest["mood"] if latest else "平静"
                    energy = float(latest["energy"]) if latest else 0.65
                    created = float(latest["created_at"]) if latest else time.time()
                    conn.execute(
                        "INSERT INTO affect_state(id, energy, valence, arousal, affection, "
                        "trust, irritation, mood, updated_at, version) "
                        "VALUES(1, ?, 0, 0.35, 0.55, 0.65, 0, ?, ?, 0)",
                        (energy, mood, created),
                    )
            except Exception as exc:  # noqa: BLE001
                log.warning("affect_migrate_failed", error=str(exc))

    async def _run(self, fn, *args):
        try:
            return await asyncio.to_thread(fn, *args)
        except Exception as exc:  # 行为库坏了绝不影响主对话
            log.warning("behavior_store_failed", error=str(exc))
            return None

    # ------------------------------------------------------------------ state
    def _get_state_sync(self) -> dict[str, Any]:
        with self._lock, self._connect() as conn:
            rows = conn.execute("SELECT key, value FROM state").fetchall()
        return {row["key"]: row["value"] for row in rows}

    async def get_state(self) -> dict[str, Any]:
        return await self._run(self._get_state_sync) or {}

    def _set_state_sync(self, values: dict[str, Any]) -> None:
        now = time.time()
        with self._lock, self._connect() as conn:
            for key, value in values.items():
                conn.execute(
                    "INSERT INTO state(key, value, updated_at) VALUES(?, ?, ?) "
                    "ON CONFLICT(key) DO UPDATE SET "
                    "value=excluded.value, updated_at=excluded.updated_at",
                    (key, str(value), now),
                )

    async def set_state(self, **values: Any) -> None:
        await self._run(self._set_state_sync, values)

    def _get_value_sync(self, key: str, default: str = "") -> str:
        with self._lock, self._connect() as conn:
            row = conn.execute("SELECT value FROM state WHERE key=?", (key,)).fetchone()
        return row["value"] if row else default

    async def get_value(self, key: str, default: str = "") -> str:
        return (await self._run(self._get_value_sync, key, default)) or default

    # ------------------------------------------------------------------ emotion
    def _latest_emotion_sync(self) -> EmotionState:
        with self._lock, self._connect() as conn:
            row = conn.execute(
                "SELECT mood, energy, reason, created_at FROM emotion ORDER BY id DESC LIMIT 1"
            ).fetchone()
        if not row:
            return EmotionState()
        return EmotionState(
            mood=row["mood"],
            energy=float(row["energy"]),
            reason=row["reason"] or "",
            updated_at=float(row["created_at"]),
        )

    async def get_emotion(self) -> EmotionState:
        return await self._run(self._latest_emotion_sync) or EmotionState()

    def _set_emotion_sync(self, mood: str, energy: float, reason: str) -> None:
        with self._lock, self._connect() as conn:
            conn.execute(
                "INSERT INTO emotion(mood, energy, reason, created_at) VALUES(?, ?, ?, ?)",
                (mood, float(energy), reason, time.time()),
            )

    async def set_emotion(self, mood: str, energy: float, reason: str = "") -> None:
        await self._run(self._set_emotion_sync, mood, energy, reason)

    # ------------------------------------------------------------------ affect
    def _get_affect_sync(self) -> AffectState:
        with self._lock, self._connect() as conn:
            row = conn.execute(
                "SELECT energy, valence, arousal, affection, trust, irritation, "
                "mood, updated_at, version FROM affect_state WHERE id=1"
            ).fetchone()
        if not row:
            return AffectState()
        return AffectState(
            energy=float(row["energy"]),
            valence=float(row["valence"]),
            arousal=float(row["arousal"]),
            affection=float(row["affection"]),
            trust=float(row["trust"]),
            irritation=float(row["irritation"]),
            mood=row["mood"] or "平静",
            updated_at=float(row["updated_at"]),
            version=int(row["version"]),
        )

    async def get_affect(self) -> AffectState:
        return await self._run(self._get_affect_sync) or AffectState()

    def _save_affect_sync(self, state: AffectState) -> bool:
        with self._lock, self._connect() as conn:
            cur = conn.execute(
                "UPDATE affect_state SET energy=?, valence=?, arousal=?, affection=?, "
                "trust=?, irritation=?, mood=?, updated_at=?, version=version+1 "
                "WHERE id=1 AND version=?",
                (
                    float(state.energy),
                    float(state.valence),
                    float(state.arousal),
                    float(state.affection),
                    float(state.trust),
                    float(state.irritation),
                    state.mood,
                    float(state.updated_at),
                    int(state.version),
                ),
            )
            if cur.rowcount:
                return True
            # 没有行/版本冲突：如果还没有行就插一条，否则让调用方重读重试
            exists = conn.execute("SELECT COUNT(*) AS n FROM affect_state").fetchone()
            if exists and int(exists["n"]) == 0:
                conn.execute(
                    "INSERT INTO affect_state(id, energy, valence, arousal, affection, "
                    "trust, irritation, mood, updated_at, version) "
                    "VALUES(1, ?, ?, ?, ?, ?, ?, ?, ?, 1)",
                    (
                        state.energy,
                        state.valence,
                        state.arousal,
                        state.affection,
                        state.trust,
                        state.irritation,
                        state.mood,
                        state.updated_at,
                    ),
                )
                return True
            return False

    async def save_affect(self, state: AffectState) -> bool:
        """CAS 保存；冲突返回 False，调用方重读即可。"""
        return bool(await self._run(self._save_affect_sync, state))

    def _log_affect_event_sync(
        self, session_id: str, source: str, kind: str, delta_json: str, note: str
    ) -> None:
        with self._lock, self._connect() as conn:
            conn.execute(
                "INSERT INTO affect_events(session_id, created_at, source, kind, delta_json, note) "
                "VALUES(?, ?, ?, ?, ?, ?)",
                (session_id, time.time(), source, kind, delta_json, note),
            )

    async def log_affect_event(
        self,
        session_id: str,
        source: str,
        kind: str,
        delta_json: str = "{}",
        note: str = "",
    ) -> None:
        await self._run(self._log_affect_event_sync, session_id, source, kind, delta_json, note)

    # ------------------------------------------------------------------ diary
    def _add_diary_sync(self, day: str, content: str) -> None:
        with self._lock, self._connect() as conn:
            conn.execute(
                "INSERT INTO diary(day, content, created_at) VALUES(?, ?, ?) "
                "ON CONFLICT(day) DO UPDATE SET content=excluded.content",
                (day, content, time.time()),
            )

    async def add_diary(self, day: str, content: str) -> None:
        await self._run(self._add_diary_sync, day, content)

    def _recent_diaries_sync(self, limit: int) -> list[Diary]:
        with self._lock, self._connect() as conn:
            rows = conn.execute(
                "SELECT day, content, created_at FROM diary ORDER BY day DESC LIMIT ?", (limit,)
            ).fetchall()
        return [
            Diary(day=row["day"], content=row["content"], created_at=float(row["created_at"]))
            for row in rows
        ]

    async def recent_diaries(self, limit: int = 3) -> list[Diary]:
        return await self._run(self._recent_diaries_sync, limit) or []

    # ------------------------------------------------------------------ reflection
    def _add_reflections_sync(self, day: str, themes: list[str]) -> None:
        with self._lock, self._connect() as conn:
            for theme in themes:
                conn.execute(
                    "INSERT INTO diary_reflections(day, theme, weight, created_at) "
                    "VALUES(?, ?, 0.5, ?) ON CONFLICT(day, theme) DO NOTHING",
                    (day, theme, time.time()),
                )

    async def add_reflections(self, day: str, themes: list[str]) -> None:
        await self._run(self._add_reflections_sync, day, themes)

    def _recent_reflections_sync(self, days: int) -> list[tuple[str, str]]:
        with self._lock, self._connect() as conn:
            rows = conn.execute(
                "SELECT day, theme FROM diary_reflections ORDER BY day DESC, id DESC LIMIT ?",
                (max(1, days * 4),),
            ).fetchall()
        return [(row["day"], row["theme"]) for row in rows]

    async def recent_reflections(self, days: int = 3) -> list[tuple[str, str]]:
        return await self._run(self._recent_reflections_sync, days) or []

    # ------------------------------------------------------------------ proactive log
    def _log_proactive_sync(self, kind: str, text: str) -> None:
        with self._lock, self._connect() as conn:
            conn.execute(
                "INSERT INTO proactive_log(kind, text, created_at) VALUES(?, ?, ?)",
                (kind, text, time.time()),
            )

    async def log_proactive(self, kind: str, text: str) -> None:
        await self._run(self._log_proactive_sync, kind, text)

    def _count_today_sync(self, kind: str | None = None) -> int:
        start = time.mktime(time.localtime()[:3] + (0, 0, 0, 0, 0, -1))
        with self._lock, self._connect() as conn:
            if kind:
                row = conn.execute(
                    "SELECT COUNT(*) AS n FROM proactive_log WHERE created_at>=? AND kind=?",
                    (start, kind),
                ).fetchone()
            else:
                row = conn.execute(
                    "SELECT COUNT(*) AS n FROM proactive_log WHERE created_at>=?", (start,)
                ).fetchone()
        return int(row["n"]) if row else 0

    async def count_proactive_today(self, kind: str | None = None) -> int:
        return int(await self._run(self._count_today_sync, kind) or 0)

    def _last_proactive_sync(self, kind: str) -> float:
        with self._lock, self._connect() as conn:
            row = conn.execute(
                "SELECT created_at FROM proactive_log WHERE kind=? ORDER BY id DESC LIMIT 1",
                (kind,),
            ).fetchone()
        return float(row["created_at"]) if row else 0.0

    async def last_proactive_at(self, kind: str) -> float:
        return float(await self._run(self._last_proactive_sync, kind) or 0.0)

    async def aclose(self) -> None:
        return None
