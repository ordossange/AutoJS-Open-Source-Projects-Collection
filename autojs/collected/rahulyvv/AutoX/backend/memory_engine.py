"""
AutoX Memory Engine — Persistent SQLite-backed agent memory.

Stores task history, code artifacts, session context, fix attempts,
and success/failure metadata. Acts as long-term episodic memory
for the autonomous agent loop.

Schema:
  sessions        — top-level agent sessions (one per goal)
  memory_records  — individual task/fix attempts within sessions
  code_artifacts  — generated files attached to memory records
  error_patterns  — learned error signatures to accelerate self-healing
"""

import sqlite3
import json
import time
import uuid
import logging
from contextlib import contextmanager
from dataclasses import dataclass, asdict, field
from pathlib import Path
from typing import Optional, List, Dict, Any

logger = logging.getLogger(__name__)

MEMORY_DB_PATH = Path("memory/autox_memory.db")


# ─────────────────────────────────────────────
#  Data Models
# ─────────────────────────────────────────────

@dataclass
class MemoryRecord:
    task: str
    id: str = field(default_factory=lambda: str(uuid.uuid4()))
    session_id: str = ""
    plan: str = ""
    code: str = ""
    result: str = ""
    success: bool = False
    error: Optional[str] = None
    fix_attempts: int = 0
    timestamp: float = field(default_factory=time.time)
    tags: List[str] = field(default_factory=list)
    metadata: Dict[str, Any] = field(default_factory=dict)


@dataclass
class CodeArtifact:
    record_id: str
    filename: str
    content: str
    language: str = "python"
    id: str = field(default_factory=lambda: str(uuid.uuid4()))
    created_at: float = field(default_factory=time.time)


@dataclass
class ErrorPattern:
    error_signature: str
    fix_applied: str
    success_rate: float = 0.0
    occurrences: int = 1
    id: str = field(default_factory=lambda: str(uuid.uuid4()))
    last_seen: float = field(default_factory=time.time)


# ─────────────────────────────────────────────
#  Memory Engine
# ─────────────────────────────────────────────

class MemoryEngine:
    """
    Persistent agent memory backed by SQLite.

    Usage:
        mem = MemoryEngine()
        session_id = mem.create_session("Build a REST API")
        record = MemoryRecord(task="Generate models.py", session_id=session_id)
        mem.store(record)
        mem.store_artifact(record.id, "models.py", code_content)
        mem.update_result(record.id, output, success=True)
    """

    def __init__(self, db_path: Path = MEMORY_DB_PATH):
        self.db_path = db_path
        self.db_path.parent.mkdir(parents=True, exist_ok=True)
        self._init_db()
        logger.info(f"[MemoryEngine] Initialized at {self.db_path}")

    @contextmanager
    def _conn(self):
        conn = sqlite3.connect(str(self.db_path), timeout=10)
        conn.row_factory = sqlite3.Row
        conn.execute("PRAGMA journal_mode=WAL")
        conn.execute("PRAGMA foreign_keys=ON")
        try:
            yield conn
            conn.commit()
        except Exception:
            conn.rollback()
            raise
        finally:
            conn.close()

    def _init_db(self):
        with self._conn() as conn:
            conn.executescript("""
                               CREATE TABLE IF NOT EXISTS sessions (
                                                                       id          TEXT PRIMARY KEY,
                                                                       created_at  REAL NOT NULL,
                                                                       updated_at  REAL NOT NULL,
                                                                       goal        TEXT NOT NULL,
                                                                       status      TEXT DEFAULT 'active'
                               );

                               CREATE TABLE IF NOT EXISTS memory_records (
                                                                             id           TEXT PRIMARY KEY,
                                                                             session_id   TEXT,
                                                                             task         TEXT NOT NULL,
                                                                             plan         TEXT DEFAULT '',
                                                                             code         TEXT DEFAULT '',
                                                                             result       TEXT DEFAULT '',
                                                                             success      INTEGER DEFAULT 0,
                                                                             error        TEXT,
                                                                             fix_attempts INTEGER DEFAULT 0,
                                                                             timestamp    REAL NOT NULL,
                                                                             tags         TEXT DEFAULT '[]',
                                                                             metadata     TEXT DEFAULT '{}',
                                                                             FOREIGN KEY (session_id) REFERENCES sessions(id)
                                   );

                               CREATE TABLE IF NOT EXISTS code_artifacts (
                                                                             id         TEXT PRIMARY KEY,
                                                                             record_id  TEXT NOT NULL,
                                                                             filename   TEXT NOT NULL,
                                                                             content    TEXT NOT NULL,
                                                                             language   TEXT DEFAULT 'python',
                                                                             created_at REAL NOT NULL,
                                                                             FOREIGN KEY (record_id) REFERENCES memory_records(id)
                                   );

                               CREATE TABLE IF NOT EXISTS error_patterns (
                                                                             id              TEXT PRIMARY KEY,
                                                                             error_signature TEXT NOT NULL UNIQUE,
                                                                             fix_applied     TEXT NOT NULL,
                                                                             success_rate    REAL DEFAULT 0.0,
                                                                             occurrences     INTEGER DEFAULT 1,
                                                                             last_seen       REAL NOT NULL
                               );

                               CREATE INDEX IF NOT EXISTS idx_records_session   ON memory_records(session_id);
                               CREATE INDEX IF NOT EXISTS idx_records_success   ON memory_records(success);
                               CREATE INDEX IF NOT EXISTS idx_records_timestamp ON memory_records(timestamp DESC);
                               CREATE INDEX IF NOT EXISTS idx_records_task      ON memory_records(task);
                               CREATE INDEX IF NOT EXISTS idx_artifacts_record  ON code_artifacts(record_id);
                               CREATE INDEX IF NOT EXISTS idx_error_signature   ON error_patterns(error_signature);
                               """)

    # ── Sessions ─────────────────────────────

    def create_session(self, goal: str) -> str:
        session_id = str(uuid.uuid4())
        now = time.time()
        with self._conn() as conn:
            conn.execute(
                "INSERT INTO sessions VALUES (?, ?, ?, ?, ?)",
                (session_id, now, now, goal, "active")
            )
        logger.info(f"[MemoryEngine] Session created: {session_id[:8]}… goal='{goal[:60]}'")
        return session_id

    def close_session(self, session_id: str, status: str = "completed"):
        with self._conn() as conn:
            conn.execute(
                "UPDATE sessions SET status=?, updated_at=? WHERE id=?",
                (status, time.time(), session_id)
            )

    def get_session(self, session_id: str) -> Optional[Dict]:
        with self._conn() as conn:
            row = conn.execute(
                "SELECT * FROM sessions WHERE id=?", (session_id,)
            ).fetchone()
        return dict(row) if row else None

    def list_sessions(self, limit: int = 20) -> List[Dict]:
        with self._conn() as conn:
            rows = conn.execute(
                "SELECT * FROM sessions ORDER BY created_at DESC LIMIT ?", (limit,)
            ).fetchall()
        return [dict(r) for r in rows]

    # ── Memory Records ────────────────────────

    def store(self, record: MemoryRecord) -> str:
        with self._conn() as conn:
            conn.execute(
                """INSERT OR REPLACE INTO memory_records
                   (id, session_id, task, plan, code, result,
                    success, error, fix_attempts, timestamp, tags, metadata)
                   VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)""",
                (
                    record.id, record.session_id, record.task,
                    record.plan, record.code, record.result,
                    int(record.success), record.error, record.fix_attempts,
                    record.timestamp, json.dumps(record.tags),
                    json.dumps(record.metadata)
                )
            )
        logger.debug(f"[MemoryEngine] Stored record {record.id[:8]}… task='{record.task[:50]}'")
        return record.id

    def update_result(
            self,
            record_id: str,
            result: str,
            success: bool,
            error: Optional[str] = None,
            fix_attempts: int = 0
    ):
        with self._conn() as conn:
            conn.execute(
                """UPDATE memory_records
                   SET result=?, success=?, error=?, fix_attempts=?
                   WHERE id=?""",
                (result, int(success), error, fix_attempts, record_id)
            )

    def update_code(self, record_id: str, code: str):
        with self._conn() as conn:
            conn.execute(
                "UPDATE memory_records SET code=? WHERE id=?",
                (code, record_id)
            )

    def get_record(self, record_id: str) -> Optional[MemoryRecord]:
        with self._conn() as conn:
            row = conn.execute(
                "SELECT * FROM memory_records WHERE id=?", (record_id,)
            ).fetchone()
        return self._row_to_record(row) if row else None

    def get_recent(self, limit: int = 10, success_only: bool = False) -> List[MemoryRecord]:
        query = "SELECT * FROM memory_records"
        params: List = []
        if success_only:
            query += " WHERE success = 1"
        query += " ORDER BY timestamp DESC LIMIT ?"
        params.append(limit)
        with self._conn() as conn:
            rows = conn.execute(query, params).fetchall()
        return [self._row_to_record(r) for r in rows]

    def search_by_task(self, keyword: str, limit: int = 5) -> List[MemoryRecord]:
        with self._conn() as conn:
            rows = conn.execute(
                """SELECT * FROM memory_records
                   WHERE task LIKE ?
                   ORDER BY success DESC, timestamp DESC
                       LIMIT ?""",
                (f"%{keyword}%", limit)
            ).fetchall()
        return [self._row_to_record(r) for r in rows]

    def get_session_history(self, session_id: str) -> List[MemoryRecord]:
        with self._conn() as conn:
            rows = conn.execute(
                """SELECT * FROM memory_records
                   WHERE session_id=?
                   ORDER BY timestamp ASC""",
                (session_id,)
            ).fetchall()
        return [self._row_to_record(r) for r in rows]

    def get_successful_examples(self, task_keyword: str, limit: int = 3) -> List[MemoryRecord]:
        """Pull past successful solutions for similar tasks — feeds into prompt context."""
        with self._conn() as conn:
            rows = conn.execute(
                """SELECT * FROM memory_records
                   WHERE success=1 AND task LIKE ?
                   ORDER BY timestamp DESC
                       LIMIT ?""",
                (f"%{task_keyword}%", limit)
            ).fetchall()
        return [self._row_to_record(r) for r in rows]

    # ── Code Artifacts ────────────────────────

    def store_artifact(
            self,
            record_id: str,
            filename: str,
            content: str,
            language: str = "python"
    ) -> str:
        artifact_id = str(uuid.uuid4())
        with self._conn() as conn:
            conn.execute(
                "INSERT INTO code_artifacts VALUES (?, ?, ?, ?, ?, ?)",
                (artifact_id, record_id, filename, content, language, time.time())
            )
        logger.debug(f"[MemoryEngine] Artifact stored: {filename} → record {record_id[:8]}…")
        return artifact_id

    def get_artifacts(self, record_id: str) -> List[CodeArtifact]:
        with self._conn() as conn:
            rows = conn.execute(
                "SELECT * FROM code_artifacts WHERE record_id=?", (record_id,)
            ).fetchall()
        return [
            CodeArtifact(
                id=r["id"], record_id=r["record_id"], filename=r["filename"],
                content=r["content"], language=r["language"], created_at=r["created_at"]
            )
            for r in rows
        ]

    def get_artifact_by_filename(self, filename: str) -> Optional[CodeArtifact]:
        with self._conn() as conn:
            row = conn.execute(
                """SELECT * FROM code_artifacts
                   ORDER BY created_at DESC
                       WHERE filename=?
                   LIMIT 1""",
                (filename,)
            ).fetchone()
        if not row:
            return None
        return CodeArtifact(
            id=row["id"], record_id=row["record_id"], filename=row["filename"],
            content=row["content"], language=row["language"], created_at=row["created_at"]
        )

    # ── Error Patterns (learned healing) ─────

    def record_error_pattern(self, error_signature: str, fix_applied: str, succeeded: bool):
        """
        Accumulate error→fix mappings. The self-heal engine queries this
        before asking the LLM, enabling fast deterministic fixes for known errors.
        """
        with self._conn() as conn:
            existing = conn.execute(
                "SELECT * FROM error_patterns WHERE error_signature=?",
                (error_signature,)
            ).fetchone()

            if existing:
                old_rate = existing["success_rate"]
                old_n = existing["occurrences"]
                new_n = old_n + 1
                new_rate = ((old_rate * old_n) + int(succeeded)) / new_n
                conn.execute(
                    """UPDATE error_patterns
                       SET fix_applied=?, success_rate=?, occurrences=?, last_seen=?
                       WHERE error_signature=?""",
                    (fix_applied, new_rate, new_n, time.time(), error_signature)
                )
            else:
                conn.execute(
                    "INSERT INTO error_patterns VALUES (?, ?, ?, ?, ?, ?)",
                    (str(uuid.uuid4()), error_signature, fix_applied,
                     float(succeeded), 1, time.time())
                )

    def lookup_error_pattern(self, error_signature: str) -> Optional[ErrorPattern]:
        with self._conn() as conn:
            row = conn.execute(
                """SELECT * FROM error_patterns
                   WHERE error_signature=? AND success_rate > 0.5
                   ORDER BY success_rate DESC
                       LIMIT 1""",
                (error_signature,)
            ).fetchone()
        if not row:
            return None
        return ErrorPattern(
            id=row["id"], error_signature=row["error_signature"],
            fix_applied=row["fix_applied"], success_rate=row["success_rate"],
            occurrences=row["occurrences"], last_seen=row["last_seen"]
        )

    def get_top_error_patterns(self, limit: int = 10) -> List[ErrorPattern]:
        with self._conn() as conn:
            rows = conn.execute(
                """SELECT * FROM error_patterns
                   ORDER BY occurrences DESC, success_rate DESC
                       LIMIT ?""",
                (limit,)
            ).fetchall()
        return [
            ErrorPattern(
                id=r["id"], error_signature=r["error_signature"],
                fix_applied=r["fix_applied"], success_rate=r["success_rate"],
                occurrences=r["occurrences"], last_seen=r["last_seen"]
            )
            for r in rows
        ]

    # ── Stats / Introspection ─────────────────

    def get_stats(self) -> Dict[str, Any]:
        with self._conn() as conn:
            total = conn.execute("SELECT COUNT(*) FROM memory_records").fetchone()[0]
            successful = conn.execute(
                "SELECT COUNT(*) FROM memory_records WHERE success=1"
            ).fetchone()[0]
            sessions = conn.execute("SELECT COUNT(*) FROM sessions").fetchone()[0]
            avg_fixes = conn.execute(
                "SELECT AVG(fix_attempts) FROM memory_records"
            ).fetchone()[0]
            artifacts = conn.execute("SELECT COUNT(*) FROM code_artifacts").fetchone()[0]
            error_patterns = conn.execute("SELECT COUNT(*) FROM error_patterns").fetchone()[0]

        return {
            "total_tasks": total,
            "successful_tasks": successful,
            "failed_tasks": total - successful,
            "success_rate": round(successful / total * 100, 2) if total > 0 else 0.0,
            "total_sessions": sessions,
            "avg_fix_attempts": round(avg_fixes or 0, 2),
            "total_artifacts": artifacts,
            "learned_error_patterns": error_patterns,
        }

    def build_context_summary(self, session_id: str) -> str:
        """
        Produce a human-readable context block for injection into LLM prompts.
        Summarizes recent session history for the agent to reason about.
        """
        history = self.get_session_history(session_id)
        if not history:
            return "No prior session history."

        lines = ["=== Session History ==="]
        for rec in history[-5:]:  # last 5 records
            status = "✓ SUCCESS" if rec.success else f"✗ FAILED (attempt {rec.fix_attempts})"
            lines.append(f"[{status}] {rec.task}")
            if rec.error:
                lines.append(f"  Error: {rec.error[:120]}")
        lines.append("=" * 22)
        return "\n".join(lines)

    # ── Internal ──────────────────────────────

    def _row_to_record(self, row) -> MemoryRecord:
        return MemoryRecord(
            id=row["id"],
            session_id=row["session_id"] or "",
            task=row["task"],
            plan=row["plan"] or "",
            code=row["code"] or "",
            result=row["result"] or "",
            success=bool(row["success"]),
            error=row["error"],
            fix_attempts=row["fix_attempts"],
            timestamp=row["timestamp"],
            tags=json.loads(row["tags"] or "[]"),
            metadata=json.loads(row["metadata"] or "{}"),
        )