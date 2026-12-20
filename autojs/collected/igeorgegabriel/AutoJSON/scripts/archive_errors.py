#!/usr/bin/env python3
"""Archive AutoJSON debug context for time-travel debugging."""

import json
import shutil
from pathlib import Path
from datetime import datetime

def archive_errors():
    """Archive current error state with timestamp."""
    # Paths
    current_context = Path(".autojson_debug_context.json")
    history_dir = Path(".autojson_history")
    
    # Create history directory if needed
    history_dir.mkdir(exist_ok=True)
    
    # Check if current context exists
    if not current_context.exists():
        print("No .autojson_debug_context.json found. Nothing to archive.")
        return
    
    # Generate archive filename with date
    today = datetime.now().strftime("%Y-%m-%d")
    archive_path = history_dir / f"{today}.json"
    
    # Copy current context to archive
    shutil.copy2(current_context, archive_path)
    
    # Load and print summary
    with open(current_context, 'r') as f:
        data = json.load(f)
    
    fe_count = len(data.get('frontend_errors', []))
    be_count = len(data.get('backend_errors', []))
    total = fe_count + be_count
    
    print(f"✅ Archived {total} errors to {archive_path}")
    print(f"   - Frontend: {fe_count}")
    print(f"   - Backend: {be_count}")

if __name__ == "__main__":
    archive_errors()
