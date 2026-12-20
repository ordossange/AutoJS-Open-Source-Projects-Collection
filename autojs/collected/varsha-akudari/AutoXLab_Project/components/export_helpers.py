"""
Export and File Management Helpers for AutoXLab.
Provides utility functions to read files as bytes for Streamlit download buttons,
format human-readable file sizes, and handle clean file streams.
"""

import os
from typing import Optional


def get_file_bytes(filepath: str) -> Optional[bytes]:
    """Read binary file bytes safely."""
    if filepath and os.path.exists(filepath):
        with open(filepath, "rb") as f:
            return f.read()
    return None


def get_file_size_str(filepath: str) -> str:
    """Return formatted file size in KB or MB."""
    if filepath and os.path.exists(filepath):
        bytes_size = os.path.getsize(filepath)
        if bytes_size < 1024 * 1024:
            return f"{bytes_size / 1024:.1f} KB"
        return f"{bytes_size / (1024 * 1024):.2f} MB"
    return "0 KB"
