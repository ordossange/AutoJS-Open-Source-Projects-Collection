"""JSON store manager for AutoJSON debug context."""

import json
import logging
import os
from pathlib import Path
from typing import Optional
import tempfile
import shutil
import time
from datetime import datetime, timezone, timedelta

from .models import (
    DebugContext,
    ErrorRecord,
    FrontendErrorInput,
    BackendErrorInput,
    MetaInfo,
)
from .utils import (
    get_iso_timestamp,
    parse_iso_timestamp,
    generate_error_signature,
    truncate_stack,
    compute_impact_score,
    normalize_file_path,
    extract_primary_file_and_line_from_traceback
)

try:
    from .time_travel import TimeTravelArchive
    TIME_TRAVEL_AVAILABLE = True
except ImportError:
    TIME_TRAVEL_AVAILABLE = False

logger = logging.getLogger(__name__)


class ErrorStore:
    """Manages the .autojson_debug_context.json file with atomic operations.

    Includes in-memory batching and debouncing to minimize disk writes.
    """

    DEFAULT_AUTO_RESOLVE_SECONDS = 15 * 60  # 15 minutes

    # Flush thresholds
    FLUSH_INTERVAL_SECONDS = 1.0  # Flush if 1+ seconds since last flush
    FLUSH_COUNT_THRESHOLD = 20     # Flush if 20+ updates since last flush

    def __init__(self, store_path: Optional[Path] = None, enable_time_travel: bool = True):
        """Initialize error store.

        Args:
            store_path: Path to .autojson_debug_context.json. Defaults to current working directory.
            enable_time_travel: Enable automatic time-travel archiving (default: True)
        """
        if store_path is None:
            store_path = Path.cwd() / ".autojson_debug_context.json"

        self.store_path = store_path
        self.context = self._load_or_create()

        # In-memory buffer state
        self._is_dirty = False
        self._last_flush_time = time.time()
        self._updates_since_flush = 0
        
        # Time-travel archiving (automatic, transparent)
        self.time_travel = None
        if enable_time_travel and TIME_TRAVEL_AVAILABLE:
            try:
                self.time_travel = TimeTravelArchive()
                logger.info("Time-travel debugging enabled (automatic archiving)")
            except Exception as e:
                logger.warning(f"Could not enable time-travel: {e}")
                self.time_travel = None

    def _load_or_create(self) -> DebugContext:
        """Load existing debug context or create new one.

        Returns:
            DebugContext instance
        """
        if not self.store_path.exists():
            logger.info(f"Creating new debug context at {self.store_path}")
            return DebugContext(
                meta=MetaInfo(last_updated=get_iso_timestamp())
            )

        try:
            with open(self.store_path, "r", encoding="utf-8") as f:
                data = json.load(f)
                logger.info(f"Loaded existing debug context from {self.store_path}")
                return DebugContext(**data)
        except Exception as e:
            logger.error(f"Failed to load debug context: {e}")
            logger.warning("Creating new debug context")
            return DebugContext(
                meta=MetaInfo(last_updated=get_iso_timestamp())
            )

    def _save(self) -> None:
        """Save debug context to file atomically using temp file + rename.

        Also sorts errors by impact_score in descending order before saving.
        This is the actual disk write operation.
        """
        try:
            # Update derived meta status (helps dashboard + LLM understand "healthy" state)
            active_frontend = [e for e in self.context.frontend_errors if e.status == "active"]
            active_backend = [e for e in self.context.backend_errors if e.status == "active"]
            active_crashes = [
                e for e in [*active_frontend, *active_backend]
                if (e.category or "").lower() == "crash"
            ]

            self.context.meta.active_frontend_errors = len(active_frontend)
            self.context.meta.active_backend_errors = len(active_backend)
            self.context.meta.active_crashes = len(active_crashes)
            self.context.meta.healthy = (len(active_frontend) + len(active_backend)) == 0

            last_active = None
            for e in [*active_frontend, *active_backend]:
                dt = parse_iso_timestamp(e.last_seen or e.first_seen)
                if dt and (last_active is None or dt > last_active):
                    last_active = dt
            self.context.meta.last_error_at = last_active.isoformat() if last_active else None

            # Update timestamp
            prev_last_updated = self.context.meta.last_updated
            next_last_updated = get_iso_timestamp()
            if next_last_updated == prev_last_updated:
                parsed = parse_iso_timestamp(next_last_updated)
                if parsed is not None:
                    next_last_updated = (parsed + timedelta(microseconds=1)).isoformat()
            self.context.meta.last_updated = next_last_updated

            # Sort errors: active first, then resolved, within groups by impact_score (descending)
            self.context.frontend_errors.sort(
                key=lambda e: (0 if e.status == "active" else 1, -int(e.impact_score or 0))
            )
            self.context.backend_errors.sort(
                key=lambda e: (0 if e.status == "active" else 1, -int(e.impact_score or 0))
            )

            # Write to temporary file first
            temp_fd, temp_path = tempfile.mkstemp(
                dir=self.store_path.parent,
                prefix=".autojson_tmp_",
                suffix=".json"
            )

            try:
                with open(temp_fd, "w", encoding="utf-8") as f:
                    json.dump(
                        self.context.model_dump(),
                        f,
                        indent=2,
                        ensure_ascii=False
                    )

                # Atomic rename
                shutil.move(temp_path, self.store_path)
                logger.debug(f"Saved debug context to {self.store_path}")
                
                # Automatic time-travel archiving (transparent to user)
                if self.time_travel is not None:
                    try:
                        self.time_travel.archive_snapshot(self.store_path)
                    except Exception as e:
                        logger.warning(f"Time-travel archiving failed: {e}")

                # Reset dirty flag and counters
                self._is_dirty = False
                self._last_flush_time = time.time()
                self._updates_since_flush = 0

            except Exception as e:
                # Clean up temp file on error
                Path(temp_path).unlink(missing_ok=True)
                raise e

        except Exception as e:
            logger.error(f"Failed to save debug context: {e}")

    def flush_if_needed(self, force: bool = False) -> None:
        """Flush in-memory context to disk if needed.

        Args:
            force: If True, flush immediately regardless of thresholds.
                  If False, flush only if time/count thresholds are exceeded.
        """
        if not self._is_dirty:
            return

        if force:
            # Force immediate flush
            logger.debug("Force flushing debug context")
            self._save()
            return

        # Check thresholds
        time_since_flush = time.time() - self._last_flush_time
        should_flush = (
            time_since_flush >= self.FLUSH_INTERVAL_SECONDS or
            self._updates_since_flush >= self.FLUSH_COUNT_THRESHOLD
        )

        if should_flush:
            logger.debug(
                f"Flushing debug context (time: {time_since_flush:.2f}s, "
                f"updates: {self._updates_since_flush})"
            )
            self._save()

    def _mark_dirty(self) -> None:
        """Mark the context as dirty (needs to be flushed)."""
        self._is_dirty = True
        self._updates_since_flush += 1

    def add_frontend_error(self, error: FrontendErrorInput) -> None:
        """Add or update a frontend error record.

        Args:
            error: Frontend error input
        """
        # Generate signature for deduplication
        signature_components = [
            error.message,
            error.source or "",
            str(error.line or "")
        ]
        signature = generate_error_signature(signature_components)
        error_id = f"fe_{signature}"

        # Check if error already exists
        existing = next(
            (e for e in self.context.frontend_errors if e.id == error_id),
            None
        )

        if existing:
            # Update existing error
            existing.last_seen = error.timestamp or get_iso_timestamp()
            existing.count += 1
            if existing.status != "active":
                existing.status = "active"
                existing.resolved_at = None
                existing.resolved_reason = None

            # Recompute impact score after count update
            entry_dict = existing.model_dump()
            impact_score, category = compute_impact_score(entry_dict, "frontend")
            existing.impact_score = impact_score
            existing.category = category

            logger.debug(f"Updated frontend error {error_id}, count: {existing.count}, impact: {impact_score}")
        else:
            # Create new error record
            now = error.timestamp or get_iso_timestamp()
            record = ErrorRecord(
                id=error_id,
                message=error.message,
                source=error.source,
                line=error.line,
                column=error.column,
                url=error.url,
                stack=truncate_stack(error.stack),
                severity=error.severity,
                confidence="high",
                first_seen=now,
                last_seen=now,
                count=1,
                status="active"
            )

            # Set file anchors for LLM navigation
            if error.source:
                record.primary_file = normalize_file_path(error.source)
                record.approx_line = error.line

            # Compute initial impact score
            entry_dict = record.model_dump()
            impact_score, category = compute_impact_score(entry_dict, "frontend")
            record.impact_score = impact_score
            record.category = category

            self.context.frontend_errors.append(record)
            logger.info(f"Added new frontend error {error_id}, impact: {impact_score}")

        self._mark_dirty()
        self.flush_if_needed(force=False)

    def add_backend_error(self, error: BackendErrorInput) -> None:
        """Add or update a backend error record.

        Args:
            error: Backend error input
        """
        # Generate signature for deduplication
        signature_components = [
            error.message,
            error.endpoint
        ]
        signature = generate_error_signature(signature_components)
        error_id = f"be_{signature}"

        # Check if error already exists
        existing = next(
            (e for e in self.context.backend_errors if e.id == error_id),
            None
        )

        if existing:
            # Update existing error
            existing.last_seen = error.timestamp or get_iso_timestamp()
            existing.count += 1
            if existing.status != "active":
                existing.status = "active"
                existing.resolved_at = None
                existing.resolved_reason = None

            # Recompute impact score after count update
            entry_dict = existing.model_dump()
            impact_score, category = compute_impact_score(entry_dict, "backend")
            existing.impact_score = impact_score
            existing.category = category

            logger.debug(f"Updated backend error {error_id}, count: {existing.count}, impact: {impact_score}")
        else:
            # Create new error record
            now = error.timestamp or get_iso_timestamp()
            record = ErrorRecord(
                id=error_id,
                message=error.message,
                endpoint=error.endpoint,
                method=error.method,
                status_code=error.status_code,
                stack=truncate_stack(error.stack),
                severity=error.severity,
                confidence="high",
                first_seen=now,
                last_seen=now,
                count=1,
                status="active"
            )

            # Set file anchors for LLM navigation (extract from traceback)
            if error.stack:
                primary_file, approx_line = extract_primary_file_and_line_from_traceback(error.stack)
                record.primary_file = primary_file
                record.approx_line = approx_line

            # Compute initial impact score
            entry_dict = record.model_dump()
            impact_score, category = compute_impact_score(entry_dict, "backend")
            record.impact_score = impact_score
            record.category = category

            self.context.backend_errors.append(record)
            logger.info(f"Added new backend error {error_id}, impact: {impact_score}")

        self._mark_dirty()
        self.flush_if_needed(force=False)

    def get_context(self) -> DebugContext:
        """Get current debug context.

        Returns:
            Current DebugContext
        """
        self.auto_resolve_stale_errors()
        return self.context

    def get_context_view(self, include_resolved: bool = False) -> DebugContext:
        """Get a view of the current debug context.

        Args:
            include_resolved: If False, only return active errors. This reduces LLM time
                spent on outdated logs while keeping resolved history on disk.
        """
        self.auto_resolve_stale_errors()
        if include_resolved:
            return self.context

        return DebugContext(
            meta=self.context.meta,
            frontend_errors=[e for e in self.context.frontend_errors if e.status == "active"],
            backend_errors=[e for e in self.context.backend_errors if e.status == "active"],
            noise_samples=self.context.noise_samples,
        )

    def auto_resolve_stale_errors(self) -> int:
        """Mark stale active errors as resolved once they haven't been seen for a period.

        Controlled by:
          - AUTOJSON_AUTO_RESOLVE (default: "1")
          - AUTOJSON_AUTO_RESOLVE_SECONDS (default: 900)

        Returns:
            Number of errors transitioned to resolved.
        """
        enabled = os.environ.get("AUTOJSON_AUTO_RESOLVE", "1").strip().lower() not in {"0", "false", "no"}
        if not enabled:
            return 0

        try:
            threshold_seconds = int(os.environ.get("AUTOJSON_AUTO_RESOLVE_SECONDS", str(self.DEFAULT_AUTO_RESOLVE_SECONDS)))
        except ValueError:
            threshold_seconds = self.DEFAULT_AUTO_RESOLVE_SECONDS

        if threshold_seconds <= 0:
            return 0

        now = datetime.now(timezone.utc)
        resolved_count = 0

        def _maybe_resolve(record: ErrorRecord) -> bool:
            nonlocal resolved_count
            if record.status != "active":
                return False
            last_dt = parse_iso_timestamp(record.last_seen) or parse_iso_timestamp(record.first_seen)
            if not last_dt:
                return False
            if (now - last_dt).total_seconds() < threshold_seconds:
                return False

            record.status = "resolved"
            record.resolved_at = get_iso_timestamp()
            record.resolved_reason = f"auto_stale_{threshold_seconds}s"
            resolved_count += 1
            return True

        changed = False
        for r in self.context.frontend_errors:
            changed = _maybe_resolve(r) or changed
        for r in self.context.backend_errors:
            changed = _maybe_resolve(r) or changed

        if changed:
            self._mark_dirty()
            # Force flush so disk context stays in sync even if no new errors arrive.
            self.flush_if_needed(force=True)

        return resolved_count

    def clear_errors(self) -> None:
        """Clear all error records (useful for testing/reset)."""
        self.context.frontend_errors.clear()
        self.context.backend_errors.clear()
        self.context.noise_samples.clear()
        self._mark_dirty()
        self.flush_if_needed(force=True)
        logger.info("Cleared all error records")
