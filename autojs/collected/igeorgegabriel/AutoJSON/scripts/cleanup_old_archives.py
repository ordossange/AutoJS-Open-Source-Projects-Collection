#!/usr/bin/env python3
"""Clean up old error archives (keep last 30 days)."""

from pathlib import Path
from datetime import datetime, timedelta

def cleanup_archives(keep_days=30):
    """Remove archives older than keep_days."""
    history_dir = Path(".autojson_history")
    
    if not history_dir.exists():
        print("No history directory found.")
        return
    
    cutoff_date = datetime.now() - timedelta(days=keep_days)
    removed = 0
    
    for archive in history_dir.glob("*.json"):
        # Extract date from filename (YYYY-MM-DD.json)
        try:
            date_str = archive.stem  # Remove .json
            file_date = datetime.strptime(date_str, "%Y-%m-%d")
            
            if file_date < cutoff_date:
                archive.unlink()
                removed += 1
                print(f"Removed old archive: {archive.name}")
        except ValueError:
            # Skip files that don't match date format
            pass
    
    print(f"\n✅ Cleanup complete: Removed {removed} archives older than {keep_days} days")

if __name__ == "__main__":
    cleanup_archives(keep_days=30)
