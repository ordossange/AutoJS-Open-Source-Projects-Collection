import json
import logging
import os

logger = logging.getLogger(__name__)

STATE_PATH = os.environ.get("STATE_PATH", "/config/state.json")


def load_state(path: str = STATE_PATH) -> dict:
    """Load state from JSON file. Returns empty dict if file doesn't exist."""
    if not os.path.exists(path):
        return {}
    try:
        with open(path, "r") as f:
            return json.load(f)
    except (json.JSONDecodeError, OSError) as e:
        logger.error(f"Failed to load state from {path}: {e}")
        return {}


def save_state(state: dict, path: str = STATE_PATH) -> None:
    """Save state dict to JSON file."""
    os.makedirs(os.path.dirname(path) if os.path.dirname(path) else ".", exist_ok=True)
    try:
        with open(path, "w") as f:
            json.dump(state, f, indent=2)
    except OSError as e:
        logger.error(f"Failed to save state to {path}: {e}")


def get_new_registrants(event_id: str, current_registrants: list, state: dict) -> list:
    """Return registrants not previously seen for this event."""
    seen_ids = set(state.get(event_id, []))
    return [r for r in current_registrants if r["id"] not in seen_ids]
