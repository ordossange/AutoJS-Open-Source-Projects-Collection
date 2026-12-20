"""Helper utilities for AutoJSON."""

from datetime import datetime, timezone
from urllib.parse import urlparse
from typing import Literal, Optional
import hashlib


def get_iso_timestamp() -> str:
    """Return current UTC timestamp in ISO8601 format."""
    return datetime.now(timezone.utc).isoformat()

def parse_iso_timestamp(value: Optional[str]) -> Optional[datetime]:
    """Parse an ISO8601 timestamp string into a timezone-aware UTC datetime.

    Accepts timestamps with trailing 'Z' and timestamps without timezone (assumed UTC).
    Returns None on parse failure.
    """
    if not value:
        return None

    text = value.strip()
    if not text:
        return None

    # Handle common 'Z' suffix
    if text.endswith("Z"):
        text = text[:-1] + "+00:00"

    # Python's datetime.fromisoformat only supports up to 6 digits of fractional seconds.
    # Some sources may emit 7+ digits (e.g., ".1234567+00:00"). Normalize to microseconds.
    if "." in text:
        # Split out timezone part (if any) without being confused by the date dashes.
        tz_index = -1
        t_pos = text.find("T")
        if t_pos != -1:
            plus = text.find("+", t_pos)
            minus = text.find("-", t_pos)
            candidates = [i for i in (plus, minus) if i != -1]
            if candidates:
                tz_index = min(candidates)

        if tz_index != -1:
            main = text[:tz_index]
            tz = text[tz_index:]
        else:
            main = text
            tz = ""

        if "." in main:
            base, frac = main.split(".", 1)
            # Keep only digits in the fractional section (defensive).
            frac_digits = "".join(ch for ch in frac if ch.isdigit())
            if frac_digits:
                frac6 = (frac_digits + "000000")[:6]
                text = f"{base}.{frac6}{tz}"
            else:
                text = f"{base}{tz}"

    try:
        dt = datetime.fromisoformat(text)
    except ValueError:
        return None

    if dt.tzinfo is None:
        dt = dt.replace(tzinfo=timezone.utc)

    return dt.astimezone(timezone.utc)


def parse_domain_from_url(url: str) -> str:
    """Extract domain:port from URL.

    Args:
        url: Full URL string

    Returns:
        Domain with port (e.g., 'localhost:3000')
    """
    parsed = urlparse(url)
    if parsed.port:
        return f"{parsed.hostname}:{parsed.port}"
    return parsed.hostname or ""


def generate_error_signature(components: list[str]) -> str:
    """Generate unique signature for error grouping.

    Args:
        components: List of strings to hash together

    Returns:
        Short hash string for error ID
    """
    combined = "|".join(str(c) for c in components if c)
    hash_obj = hashlib.md5(combined.encode())
    return hash_obj.hexdigest()[:12]


def truncate_stack(stack: Optional[str], max_lines: int = 10) -> Optional[str]:
    """Truncate stack trace to reasonable length.

    Args:
        stack: Full stack trace string
        max_lines: Maximum number of lines to keep

    Returns:
        Truncated stack trace or None
    """
    if not stack:
        return None

    lines = stack.split("\n")
    if len(lines) <= max_lines:
        return stack

    return "\n".join(lines[:max_lines]) + f"\n... ({len(lines) - max_lines} more lines)"


def compute_impact_score(entry: dict, kind: Literal["frontend", "backend"]) -> tuple[int, str]:
    """Compute impact score and category for an error entry.

    Scoring logic:
    - Base score depends on error type and severity
    - Frequency factor: min(count * 5, 20) for up to +20 points
    - Critical path bonus: +10 for auth/payment/checkout endpoints
    - Final score clamped to [0, 100]

    Category mapping:
    - impact_score >= 80 → "crash"
    - impact_score >= 60 → "api_failure"
    - impact_score >= 40 → "minor_ui"
    - else → "low_priority"

    Args:
        entry: Error record dict with fields like message, count, endpoint/source, etc.
        kind: "frontend" or "backend"

    Returns:
        Tuple of (impact_score, category)
    """
    score = 0

    # Base score
    if kind == "backend":
        status_code = entry.get("status_code", 0)
        severity = entry.get("severity", "").lower()

        if status_code >= 500 or severity in ["error", "critical"]:
            score = 70
        else:
            score = 40

    elif kind == "frontend":
        message = entry.get("message", "").lower()

        # Check for critical frontend errors
        if any(keyword in message for keyword in ["typeerror", "referenceerror", "uncaught"]):
            score = 60
        else:
            score = 40

    # Frequency factor: add up to +20 based on count
    count = entry.get("count", 1)
    frequency_bonus = min(count * 5, 20)
    score += frequency_bonus

    # Critical path bonus: +10 for auth/payment/checkout
    critical_keywords = ["login", "auth", "checkout", "payment", "signup", "register"]

    if kind == "backend":
        endpoint = entry.get("endpoint", "").lower()
        if any(keyword in endpoint for keyword in critical_keywords):
            score += 10

    elif kind == "frontend":
        source = entry.get("source", "").lower() if entry.get("source") else ""
        if any(keyword in source for keyword in critical_keywords):
            score += 10

    # Clamp to [0, 100]
    score = max(0, min(100, score))

    # Determine category
    if score >= 80:
        category = "crash"
    elif score >= 60:
        category = "api_failure"
    elif score >= 40:
        category = "minor_ui"
    else:
        category = "low_priority"

    return score, category


def normalize_file_path(file_path: str) -> str:
    """Normalize file path to repo-relative format.

    Removes leading slashes, backslashes, and Windows drive letters.
    Converts to forward slashes.

    Args:
        file_path: Raw file path from error

    Returns:
        Normalized repo-relative path
    """
    if not file_path:
        return file_path

    # Convert backslashes to forward slashes
    normalized = file_path.replace("\\", "/")

    # Remove Windows drive letter (e.g., "C:/")
    if len(normalized) >= 2 and normalized[1] == ":":
        normalized = normalized[2:]

    # Remove leading slash if present
    while normalized.startswith("/"):
        normalized = normalized[1:]

    return normalized


def extract_primary_file_and_line_from_traceback(stack: str) -> tuple[Optional[str], Optional[int]]:
    """Extract primary file and line number from a traceback string.

    Finds the deepest frame that appears to be in the current project
    (e.g., contains /app/, /src/, or similar patterns).

    Args:
        stack: Traceback string (Python format)

    Returns:
        Tuple of (file_path, line_number) or (None, None) if not found
    """
    if not stack:
        return None, None

    # Project path indicators (in order of priority)
    project_indicators = [
        "/app/", "\\app\\",
        "/src/", "\\src\\",
        "/routes/", "\\routes\\",
        "/services/", "\\services\\",
        "/api/", "\\api\\",
        "/main.", "\\main.",
        "app.", "src.", "routes.", "services."
    ]

    lines = stack.split("\n")
    best_match = None
    best_match_line = None

    # Parse traceback lines looking for file references
    # Python traceback format: '  File "/path/to/file.py", line 42, in function_name'
    for i, line in enumerate(lines):
        line_stripped = line.strip()

        # Look for Python traceback format
        if line_stripped.startswith("File "):
            # Extract file path and line number
            # Format: File "/path/to/file.py", line 42, in function_name
            parts = line_stripped.split('"')
            if len(parts) >= 3:
                file_path = parts[1]

                # Extract line number
                line_num = None
                if "line" in line_stripped:
                    try:
                        # Find the part after the file path
                        after_file = line_stripped.split('"')[2]
                        if "line" in after_file:
                            line_part = after_file.split("line")[1].strip()
                            line_num = int(line_part.split(",")[0].strip())
                    except (IndexError, ValueError):
                        pass

                # Check if this file looks like project code
                for indicator in project_indicators:
                    if indicator in file_path or indicator.replace("/", "\\") in file_path:
                        # Prefer deeper frames (later in traceback)
                        best_match = file_path
                        best_match_line = line_num
                        break

    # Normalize the path if found
    if best_match:
        return normalize_file_path(best_match), best_match_line

    return None, None
