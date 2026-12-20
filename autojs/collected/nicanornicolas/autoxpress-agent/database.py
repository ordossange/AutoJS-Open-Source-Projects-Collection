import json
import time
import sys
from pathlib import Path
from typing import List, Dict, Optional

# Cross-platform file locking
# fcntl for Unix, msvcrt for Windows
if sys.platform == 'win32':
    import msvcrt
    _has_fcntl = False
else:
    import fcntl
    _has_fcntl = True

DB_PATH = Path(__file__).parent / "mock_db.json"

# Simple in-memory cache with TTL (time-to-live)
_db_cache = None
_cache_timestamp = 0
CACHE_TTL_SECONDS = 60  # Cache database for 60 seconds

def _load_db() -> dict:
    """Internal function to read the JSON file with caching."""
    global _db_cache, _cache_timestamp
    
    current_time = time.time()
    
    # Return cached data if still valid
    if _db_cache is not None and (current_time - _cache_timestamp) < CACHE_TTL_SECONDS:
        return _db_cache
    
    # Check if database file exists before loading
    if not DB_PATH.exists():
        raise FileNotFoundError(f"Database file not found: {DB_PATH}")
    
    # Load fresh data and update cache
    with open(DB_PATH, "r") as f:
        _db_cache = json.load(f)
        _cache_timestamp = current_time
        return _db_cache

def get_technicians_by_make(make: str) -> List[Dict]:
    """Fetch technicians specialized in a specific car make."""
    db = _load_db()
    # Case-insensitive match
    return [
        tech for tech in db.get("technicians", [])
        if tech.get("specialty", "").lower() == make.lower()
    ]

def check_part_inventory(make: str, part_keyword: str) -> List[Dict]:
    """Search for parts matching a keyword and compatible vehicle make."""
    db = _load_db()
    results = []
    
    for part in db.get("inventory",[]):
        # Check if the part matches the keyword and make
        keyword_match = part_keyword.lower() in part.get("name", "").lower()
        make_match = any(m.lower() == make.lower() for m in part.get("compatible_makes",[]))
        
        if keyword_match and make_match:
            results.append(part)
    
    # Debug: Print search results
    print(f"DEBUG: Search for part '{part_keyword}' on '{make}': {len(results)} results")
    return results

def update_technician_status(tech_id: str, new_status: str, new_time: str) -> bool:
    """Updates the database. Returns True if successful.
    
    Uses file locking to prevent race conditions in concurrent access.
    Invalidates cache after update.
    """
    global _db_cache, _cache_timestamp
    
    # Use file locking for thread-safe read-modify-write
    lock_file = DB_PATH.with_suffix('.lock')
    
    # Create lock file if it doesn't exist (required for Windows)
    lock_file.touch(exist_ok=True)
    
    with open(lock_file, 'r+b') as lock:
        try:
            # Cross-platform file locking
            if _has_fcntl:
                # Unix: use fcntl
                fcntl.flock(lock.fileno(), fcntl.LOCK_EX)
            else:
                # Windows: use msvcrt (non-blocking lock)
                msvcrt.locking(lock.fileno(), msvcrt.LK_NBLCK, 1)
            
            db = _load_db()
            for tech in db.get("technicians",[]):
                if tech["id"] == tech_id:
                    tech["status"] = new_status
                    tech["next_available_slot"] = new_time
                    
                    with open(DB_PATH, "w") as f:
                        json.dump(db, f, indent=2)
                    
                    # Invalidate cache after write
                    _db_cache = None
                    _cache_timestamp = 0
                    return True
            return False
        finally:
            # Release lock
            if _has_fcntl:
                fcntl.flock(lock.fileno(), fcntl.LOCK_UN)
            else:
                msvcrt.locking(lock.fileno(), msvcrt.LK_UNLCK, 1)