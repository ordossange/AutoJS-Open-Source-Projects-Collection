"""Time-travel debugging with automatic archiving."""

import json
import shutil
import logging
from pathlib import Path
from datetime import datetime, timedelta
from typing import Optional, Dict, List, Tuple

logger = logging.getLogger(__name__)


class TimeTravelArchive:
    """Automatic error archiving for time-travel debugging.
    
    Automatically creates snapshots on every save, making time-travel
    debugging completely transparent to users.
    """
    
    def __init__(self, history_dir: Optional[Path] = None):
        """Initialize time-travel archive.
        
        Args:
            history_dir: Directory for storing archives. Defaults to .autojson_history
        """
        if history_dir is None:
            history_dir = Path.cwd() / ".autojson_history"
        
        self.history_dir = history_dir
        self.history_dir.mkdir(exist_ok=True)
        
        # Ensure .gitignore
        self._ensure_gitignore()
    
    def _ensure_gitignore(self):
        """Ensure .autojson_history is in .gitignore."""
        gitignore = Path.cwd() / ".gitignore"
        
        if gitignore.exists():
            content = gitignore.read_text()
            if ".autojson_history" not in content:
                with open(gitignore, 'a') as f:
                    f.write("\n# AutoJSON time-travel archives\n.autojson_history/\n")
        else:
            gitignore.write_text("# AutoJSON time-travel archives\n.autojson_history/\n")
    
    def archive_snapshot(self, context_file: Path) -> Optional[Path]:
        """Create a timestamped snapshot of the current error context.
        
        Args:
            context_file: Path to .autojson_debug_context.json
            
        Returns:
            Path to archive file, or None if no snapshot was created
        """
        if not context_file.exists():
            return None
        
        # Generate filename with date and time for uniqueness
        now = datetime.now()
        timestamp = now.strftime("%Y-%m-%d_%H-%M-%S")
        archive_path = self.history_dir / f"{timestamp}.json"
        
        # Copy current context to archive
        try:
            shutil.copy2(context_file, archive_path)
            logger.debug(f"Archived snapshot to {archive_path}")
            return archive_path
        except Exception as e:
            logger.error(f"Failed to create archive: {e}")
            return None
    
    def get_latest_archive(self) -> Optional[Path]:
        """Get the most recent archive file.
        
        Returns:
            Path to latest archive, or None if no archives exist
        """
        archives = sorted(self.history_dir.glob("*.json"), reverse=True)
        return archives[0] if archives else None
    
    def get_archive_before(self, minutes: int = 60) -> Optional[Path]:
        """Get an archive from before specified minutes ago.
        
        Args:
            minutes: How many minutes ago to look for
            
        Returns:
            Path to archive, or None if none found
        """
        cutoff = datetime.now() - timedelta(minutes=minutes)
        
        for archive in sorted(self.history_dir.glob("*.json"), reverse=True):
            try:
                # Parse timestamp from filename (YYYY-MM-DD_HH-MM-SS.json)
                timestamp_str = archive.stem
                file_time = datetime.strptime(timestamp_str, "%Y-%m-%d_%H-%M-%S")
                
                if file_time <= cutoff:
                    return archive
            except ValueError:
                continue
        
        return None
    
    def compare_archives(self, before_file: Path, after_file: Path) -> Dict:
        """Compare two archive files.
        
        Args:
            before_file: Earlier archive
            after_file: Later archive or current context
            
        Returns:
            Dictionary with comparison results
        """
        try:
            with open(before_file, 'r') as f:
                before_data = json.load(f)
            
            with open(after_file, 'r') as f:
                after_data = json.load(f)
            
            # Extract errors by ID
            before_errors = self._extract_errors(before_data)
            after_errors = self._extract_errors(after_data)

            def _is_active(entry: dict) -> bool:
                return (entry.get("status") or "active").lower() == "active"

            before_ids = set(before_errors.keys())
            after_ids = set(after_errors.keys())

            before_active_ids = {eid for eid, e in before_errors.items() if _is_active(e)}
            after_active_ids = {eid for eid, e in after_errors.items() if _is_active(e)}

            # Fixed means: previously active, now not active (either missing or resolved).
            fixed_ids = before_active_ids - after_active_ids

            # New means: currently active, previously not active (either missing or resolved).
            new_ids = after_active_ids - before_active_ids

            before_resolved_ids = before_ids - before_active_ids
            reopened_ids = new_ids & before_resolved_ids

            # Persisting active errors are candidates for "worse/better" checks.
            persisting_active_ids = before_active_ids & after_active_ids

            worse: list[dict] = []
            better: list[dict] = []
            for error_id in persisting_active_ids:
                before_count = int(before_errors[error_id].get("count", 0) or 0)
                after_count = int(after_errors[error_id].get("count", 0) or 0)
                if after_count > before_count:
                    worse.append({
                        "id": error_id,
                        "message": after_errors[error_id].get("message", "Unknown"),
                        "before_count": before_count,
                        "after_count": after_count,
                        "impact_score": after_errors[error_id].get("impact_score", 0),
                    })
                elif after_count < before_count:
                    better.append({
                        "id": error_id,
                        "message": after_errors[error_id].get("message", "Unknown"),
                        "before_count": before_count,
                        "after_count": after_count,
                    })

            fixed = []
            for eid in fixed_ids:
                payload = {"id": eid, **before_errors[eid]}
                after_entry = after_errors.get(eid)
                if after_entry is not None:
                    payload["after_status"] = after_entry.get("status")
                    payload["resolved_at"] = after_entry.get("resolved_at")
                    payload["resolved_reason"] = after_entry.get("resolved_reason")
                fixed.append(payload)

            new = []
            for eid in new_ids:
                payload = {"id": eid, **after_errors[eid]}
                if eid in reopened_ids:
                    payload["reopened"] = True
                new.append(payload)

            return {
                "fixed": fixed,
                "new": new,
                "worse": worse,
                "better": better,
                # Treat totals as "active errors" because resolved items are historical noise.
                "total_before": len(before_active_ids),
                "total_after": len(after_active_ids),
                "reopened_count": len(reopened_ids),
            }
        except Exception as e:
            logger.error(f"Failed to compare archives: {e}")
            return {
                'fixed': [],
                'new': [],
                'worse': [],
                'better': [],
                'total_before': 0,
                'total_after': 0,
                'error': str(e)
            }
    
    def _extract_errors(self, data: dict) -> Dict:
        """Extract errors from context data into a dictionary by ID."""
        errors = {}
        for fe in data.get('frontend_errors', []):
            errors[fe['id']] = fe
        for be in data.get('backend_errors', []):
            errors[be['id']] = be
        return errors
    
    def cleanup_old_archives(self, keep_days: int = 7) -> int:
        """Remove archives older than specified days.
        
        Args:
            keep_days: Number of days to keep
            
        Returns:
            Number of archives removed
        """
        cutoff = datetime.now() - timedelta(days=keep_days)
        removed = 0
        
        for archive in self.history_dir.glob("*.json"):
            try:
                timestamp_str = archive.stem
                file_time = datetime.strptime(timestamp_str, "%Y-%m-%d_%H-%M-%S")
                
                if file_time < cutoff:
                    archive.unlink()
                    removed += 1
                    logger.debug(f"Removed old archive: {archive.name}")
            except (ValueError, OSError) as e:
                logger.warning(f"Could not process {archive.name}: {e}")
        
        return removed
    
    def get_summary(self) -> str:
        """Get a human-readable summary of archives."""
        archives = list(self.history_dir.glob("*.json"))
        if not archives:
            return "No archives yet. Archives are created automatically when errors are saved."
        
        archives.sort(reverse=True)
        latest = archives[0]
        oldest = archives[-1]
        
        try:
            latest_time = datetime.strptime(latest.stem, "%Y-%m-%d_%H-%M-%S")
            oldest_time = datetime.strptime(oldest.stem, "%Y-%m-%d_%H-%M-%S")
            
            summary = "Time-Travel Archives\n"
            summary += f"   Total: {len(archives)} snapshots\n"
            summary += f"   Latest: {latest_time.strftime('%Y-%m-%d %H:%M:%S')}\n"
            summary += f"   Oldest: {oldest_time.strftime('%Y-%m-%d %H:%M:%S')}\n"
            summary += f"   Location: {self.history_dir}\n"
            
            return summary
        except ValueError:
            return f"Time-Travel Archives: {len(archives)} snapshots in {self.history_dir}"
