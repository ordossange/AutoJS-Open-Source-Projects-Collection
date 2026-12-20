"""
AutoX Learning Engine — Self-improvement from past mistakes.

Every time AutoX fixes an error, it learns:
  - What the error looked like (signature)
  - What fix worked
  - How often that fix works (success rate)

Next time the same error appears:
  Stage 0: Check learned fixes first (no LLM needed)
  Stage 1: If confidence > 80%, apply directly
  Stage 2: If confidence 50-80%, inject as LLM hint
  Stage 3: New error — learn from scratch

This makes AutoX get faster and smarter over time.
"""

import json
import logging
import re
import sqlite3
import time
import uuid
from dataclasses import dataclass, field
from pathlib import Path
from typing import Dict, List, Optional, Tuple

logger = logging.getLogger(__name__)

DB_PATH = "memory/autox_memory.db"

# Confidence thresholds
APPLY_DIRECTLY_THRESHOLD = 0.80   # >80% → apply without LLM
HINT_THRESHOLD           = 0.50   # >50% → inject as LLM hint
MIN_OCCURRENCES          = 2      # need at least 2 samples to trust


@dataclass
class LearnedFix:
    error_signature: str
    fix_code: str           # actual Python fix (if stored)
    fix_strategy: str       # strategy name
    fix_hint: str           # human-readable hint for LLM
    success_rate: float
    occurrences: int
    last_seen: float
    id: str = field(default_factory=lambda: str(uuid.uuid4()))

    @property
    def confidence(self) -> str:
        if self.success_rate >= APPLY_DIRECTLY_THRESHOLD:
            return "HIGH"
        elif self.success_rate >= HINT_THRESHOLD:
            return "MEDIUM"
        return "LOW"

    @property
    def is_reliable(self) -> bool:
        return (
            self.success_rate >= APPLY_DIRECTLY_THRESHOLD
            and self.occurrences >= MIN_OCCURRENCES
        )


@dataclass
class LearningResult:
    found: bool
    fix: Optional[LearnedFix] = None
    apply_directly: bool = False
    hint: str = ""
    confidence: float = 0.0


class LearningEngine:
    """
    AutoX self-learning system.

    Tracks error→fix mappings and replays them automatically.
    Integrates with the existing MemoryEngine SQLite database.

    Usage:
        learner = LearningEngine()

        # Before calling LLM for a fix:
        result = learner.lookup(error_text, code)
        if result.apply_directly:
            return result.fix.fix_code  # use stored fix directly
        elif result.hint:
            prompt = base_prompt + result.hint  # inject as context

        # After a fix succeeds:
        learner.record_success(error_text, fixed_code, strategy)

        # After a fix fails:
        learner.record_failure(error_text, strategy)
    """

    def __init__(self, db_path: str = DB_PATH):
        self.db_path = db_path
        self._ensure_schema()
        logger.info("[LearningEngine] Initialized at " + db_path)

    def _conn(self):
        conn = sqlite3.connect(self.db_path, timeout=10)
        conn.row_factory = sqlite3.Row
        conn.execute("PRAGMA journal_mode=WAL")
        return conn

    def _ensure_schema(self):
        """Add learning columns to error_patterns if not present."""
        try:
            with self._conn() as conn:
                # Check if fix_code column exists
                cols = [row[1] for row in conn.execute("PRAGMA table_info(error_patterns)")]
                if "fix_code" not in cols:
                    conn.execute("ALTER TABLE error_patterns ADD COLUMN fix_code TEXT DEFAULT ''")
                    logger.info("[LearningEngine] Added fix_code column to error_patterns")
                if "fix_hint" not in cols:
                    conn.execute("ALTER TABLE error_patterns ADD COLUMN fix_hint TEXT DEFAULT ''")
                    logger.info("[LearningEngine] Added fix_hint column to error_patterns")
                conn.commit()
        except Exception as e:
            logger.warning("[LearningEngine] Schema update failed: " + str(e))

    # ── Lookup ────────────────────────────────

    def lookup(self, error_text: str, code: str = "") -> LearningResult:
        """
        Look up a fix for the given error.
        Returns what to do: apply directly, use as hint, or nothing.
        """
        sig = self._extract_sig(error_text)
        fix = self._find_fix(sig)

        if not fix:
            # Try fuzzy match
            fix = self._fuzzy_find(error_text)

        if not fix:
            return LearningResult(found=False)

        logger.info(
            "[LearningEngine] Found pattern: sig='" + sig[:50] + "' "
            "rate=" + str(fix.success_rate) + " n=" + str(fix.occurrences)
        )

        # High confidence → apply directly (no LLM needed)
        if fix.is_reliable and fix.fix_code:
            logger.info("[LearningEngine] Applying fix directly (confidence=HIGH)")
            return LearningResult(
                found=True,
                fix=fix,
                apply_directly=True,
                confidence=fix.success_rate,
                hint="",
            )

        # Medium confidence → inject as LLM hint
        if fix.success_rate >= HINT_THRESHOLD and fix.fix_hint:
            hint = self._build_hint(fix)
            return LearningResult(
                found=True,
                fix=fix,
                apply_directly=False,
                confidence=fix.success_rate,
                hint=hint,
            )

        return LearningResult(found=True, fix=fix, confidence=fix.success_rate)

    def _build_hint(self, fix: LearnedFix) -> str:
        """Build an LLM-injectable hint from a learned fix."""
        lines = [
            "=== LEARNED FIX (from past experience) ===",
            "Similar error occurred " + str(fix.occurrences) + " times before.",
            "Success rate: " + str(round(fix.success_rate * 100)) + "%",
        ]
        if fix.fix_hint:
            lines.append("What worked: " + fix.fix_hint)
        if fix.fix_code:
            lines.append("Example fix snippet:")
            lines.append(fix.fix_code[:400])
        lines.append("=== END LEARNED FIX ===")
        return "\n".join(lines)

    # ── Record ────────────────────────────────

    def record_success(
        self,
        error_text: str,
        fixed_code: str,
        strategy: str,
        hint: str = "",
    ):
        """Record that a fix succeeded."""
        sig = self._extract_sig(error_text)
        fix_hint = hint or self._infer_hint(error_text, strategy)
        # Store only a snippet of the fix code for reuse
        fix_snippet = self._extract_fix_snippet(fixed_code)
        self._upsert(sig, fix_snippet, strategy, fix_hint, succeeded=True)
        logger.info("[LearningEngine] Recorded SUCCESS: sig='" + sig[:50] + "'")

    def record_failure(self, error_text: str, strategy: str):
        """Record that a fix attempt failed."""
        sig = self._extract_sig(error_text)
        self._upsert(sig, "", strategy, "", succeeded=False)
        logger.debug("[LearningEngine] Recorded FAILURE: sig='" + sig[:50] + "'")

    # ── Stats / Reports ───────────────────────

    def get_report(self) -> Dict:
        """Full learning report — what AutoX has learned."""
        try:
            with self._conn() as conn:
                total = conn.execute("SELECT COUNT(*) FROM error_patterns").fetchone()[0]
                reliable = conn.execute(
                    "SELECT COUNT(*) FROM error_patterns WHERE success_rate >= ? AND occurrences >= ?",
                    (APPLY_DIRECTLY_THRESHOLD, MIN_OCCURRENCES)
                ).fetchone()[0]
                avg_rate = conn.execute(
                    "SELECT AVG(success_rate) FROM error_patterns WHERE occurrences >= 1"
                ).fetchone()[0] or 0
                top_patterns = conn.execute(
                    """SELECT error_signature, fix_applied as fix_strategy, success_rate, occurrences, fix_hint
                       FROM error_patterns
                       ORDER BY occurrences DESC, success_rate DESC
                       LIMIT 10"""
                ).fetchall()

            return {
                "total_patterns": total,
                "reliable_patterns": reliable,
                "avg_success_rate": round(avg_rate * 100, 1),
                "top_patterns": [
                    {
                        "error": row["error_signature"][:80],
                        "strategy": row["fix_strategy"],
                        "success_rate": round(row["success_rate"] * 100),
                        "seen": row["occurrences"],
                        "hint": row["fix_hint"][:80] if row["fix_hint"] else "",
                    }
                    for row in top_patterns
                ],
                "status": "AutoX has learned " + str(total) + " error patterns. "
                         + str(reliable) + " can be applied automatically."
            }
        except Exception as e:
            return {"error": str(e)}

    def get_lessons_for_task(self, task: str, error: str = "") -> str:
        """
        Get all relevant lessons for a task — injected into generation prompt.
        Combines error patterns + task-level lessons.
        """
        lessons = []

        # Error-specific lessons
        if error:
            result = self.lookup(error)
            if result.found and result.hint:
                lessons.append(result.hint)

        # General lessons from past similar tasks
        try:
            with self._conn() as conn:
                patterns = conn.execute(
                    """SELECT error_signature, fix_hint, success_rate
                       FROM error_patterns
                       WHERE success_rate > 0.5 AND fix_hint != ''
                       ORDER BY occurrences DESC LIMIT 5"""
                ).fetchall()
            if patterns:
                lessons.append("=== LESSONS LEARNED FROM PAST ERRORS ===")
                for p in patterns:
                    lessons.append(
                        "• [" + str(round(p["success_rate"]*100)) + "% success] " + (p["fix_hint"] or "")[:100]
                    )
                lessons.append("=== END LESSONS ===")
        except Exception:
            pass

        return "\n".join(lessons) if lessons else ""

    # ── Database ──────────────────────────────

    def _upsert(self, sig: str, fix_code: str, strategy: str, hint: str, succeeded: bool):
        try:
            with self._conn() as conn:
                existing = conn.execute(
                    "SELECT * FROM error_patterns WHERE error_signature=?", (sig,)
                ).fetchone()
                if existing:
                    old_n = existing["occurrences"]
                    old_rate = existing["success_rate"]
                    new_n = old_n + 1
                    new_rate = ((old_rate * old_n) + int(succeeded)) / new_n
                    new_code = fix_code if (succeeded and fix_code) else (existing["fix_code"] or "")
                    new_hint = hint if (succeeded and hint) else (existing["fix_hint"] or hint or "")
                    conn.execute(
                        """UPDATE error_patterns
                           SET success_rate=?, occurrences=?, last_seen=?,
                               fix_applied=?, fix_code=?, fix_hint=?
                           WHERE error_signature=?""",
                        (new_rate, new_n, time.time(), strategy, new_code, new_hint, sig)
                    )
                else:
                    conn.execute(
                        """INSERT INTO error_patterns
                           (id, error_signature, fix_applied, success_rate, occurrences, last_seen, fix_code, fix_hint)
                           VALUES (?,?,?,?,?,?,?,?)""",
                        (str(uuid.uuid4()), sig, strategy, float(succeeded), 1, time.time(), fix_code, hint)
                    )
                conn.commit()
        except Exception as e:
            logger.error("[LearningEngine] DB upsert failed: " + str(e))

    def _find_fix(self, sig: str) -> Optional[LearnedFix]:
        try:
            with self._conn() as conn:
                row = conn.execute(
                    "SELECT * FROM error_patterns WHERE error_signature=? AND occurrences >= 1",
                    (sig,)
                ).fetchone()
            if not row:
                return None
            return self._row_to_fix(row)
        except Exception:
            return None

    def _fuzzy_find(self, error_text: str) -> Optional[LearnedFix]:
        """Find a fix by partial error text match."""
        key_parts = self._key_parts(error_text)
        if not key_parts:
            return None
        try:
            with self._conn() as conn:
                rows = conn.execute(
                    "SELECT * FROM error_patterns WHERE success_rate > 0.5 ORDER BY occurrences DESC LIMIT 20"
                ).fetchall()
            for row in rows:
                stored_sig = row["error_signature"].lower()
                if any(part.lower() in stored_sig for part in key_parts if len(part) > 4):
                    return self._row_to_fix(row)
        except Exception:
            pass
        return None

    def _row_to_fix(self, row) -> LearnedFix:
        return LearnedFix(
            id=row["id"],
            error_signature=row["error_signature"],
            fix_code=row["fix_code"] if "fix_code" in row.keys() else "",
            fix_strategy=row["fix_applied"] if "fix_applied" in row.keys() else "",
            fix_hint=row["fix_hint"] if "fix_hint" in row.keys() else "",
            success_rate=row["success_rate"],
            occurrences=row["occurrences"],
            last_seen=row["last_seen"],
        )

    # ── Utilities ─────────────────────────────

    @staticmethod
    def _extract_sig(error_text: str, max_len: int = 120) -> str:
        lines = error_text.strip().splitlines()
        meaningful = [l.strip() for l in lines if l.strip() and not l.strip().startswith("File ")]
        sig = " | ".join(meaningful[-2:]) if meaningful else error_text
        sig = re.sub(r"0x[0-9a-fA-F]+", "0xADDR", sig)
        sig = re.sub(r"line \d+", "line N", sig)
        sig = re.sub(r"'[^']{20,}'", "'...'", sig)  # shorten long strings
        return sig[:max_len]

    @staticmethod
    def _key_parts(error_text: str) -> List[str]:
        """Extract key identifiers from error text."""
        parts = []
        # Module names
        modules = re.findall(r"No module named '([^']+)'", error_text)
        parts.extend(modules)
        # Error class names
        classes = re.findall(r"((?:Syntax|Import|Name|Type|Attribute|Indentation)Error)", error_text)
        parts.extend(classes)
        # Function names
        funcs = re.findall(r"'([a-zA-Z_]\w+)' is not defined", error_text)
        parts.extend(funcs)
        return parts

    @staticmethod
    def _extract_fix_snippet(fixed_code: str, max_lines: int = 15) -> str:
        """Extract a representative snippet from fixed code."""
        if not fixed_code:
            return ""
        lines = fixed_code.strip().splitlines()
        # Get imports + first meaningful function/class
        snippet_lines = []
        for line in lines[:max_lines]:
            snippet_lines.append(line)
        return "\n".join(snippet_lines)

    @staticmethod
    def _infer_hint(error_text: str, strategy: str) -> str:
        """Generate a human-readable hint from error + strategy."""
        hints = {
            "deterministic": "Clean the code output (remove markdown, fix indentation)",
            "llm_fix_IMPORT_ERROR": "Add missing import statements at the top of the file",
            "llm_fix_SYNTAX_ERROR": "Fix syntax errors — check colons, brackets, indentation",
            "llm_fix_NAME_ERROR": "Define all variables before use",
            "llm_fix_TYPE_ERROR": "Fix function argument types and counts",
            "llm_fix_ATTRIBUTE_ERROR": "Verify attribute names and object types",
            "llm_fix_INDENTATION_ERROR": "Use 4 spaces consistently, no tabs",
            "llm_regenerate": "Regenerate from scratch when partial fixes fail",
        }
        if strategy in hints:
            return hints[strategy]
        # Try to infer from error text
        if "No module named" in error_text:
            module = re.findall(r"No module named '([^']+)'", error_text)
            if module:
                return "Add 'import " + module[0] + "' or install with pip"
        if "SyntaxError" in error_text:
            return "Fix Python syntax — check for missing colons, brackets, or indentation"
        if "is not defined" in error_text:
            names = re.findall(r"name '([^']+)' is not defined", error_text)
            if names:
                return "Define '" + names[0] + "' before using it"
        return "Fix the error shown in the traceback"


# ── Global instance ───────────────────────────

_engine: Optional[LearningEngine] = None

def get_learning_engine(db_path: str = DB_PATH) -> LearningEngine:
    global _engine
    if _engine is None:
        _engine = LearningEngine(db_path=db_path)
    return _engine
