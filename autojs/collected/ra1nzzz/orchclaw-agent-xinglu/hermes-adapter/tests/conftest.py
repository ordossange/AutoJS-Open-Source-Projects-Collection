"""
Shared pytest configuration and fixtures for hermes_adapter tests.
"""
import asyncio
import os
import sys
from unittest.mock import AsyncMock, MagicMock, call, patch

import pytest

# ── Ensure the project root is importable ────────────────────────
PROJECT_ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
if PROJECT_ROOT not in sys.path:
    sys.path.insert(0, PROJECT_ROOT)


# ══════════════════════════════════════════════════════════════════
# Core fixture: a fully initialised HermesAdapter (no hermes binary)
# ══════════════════════════════════════════════════════════════════

@pytest.fixture
def adapter():
    """Return a HermesAdapter with hermes_cmd pointing to a fake binary."""
    from hermes_adapter import HermesAdapter

    with patch("hermes_adapter.shutil.which", return_value="/fake/hermes"):
        adapter = HermesAdapter(
            hub_url="ws://localhost:3009/ws",
            agent_id="test-agent",
            token="test-token",
            hermes_cmd="fake-hermes",
            hermes_timeout=30,
            work_dir="/tmp/test-work",
        )
    yield adapter


# ══════════════════════════════════════════════════════════════════
# Helper: stub subprocess.run for _call_hermes / _detect_cli_mode
# ══════════════════════════════════════════════════════════════════

@pytest.fixture
def stub_hermes_cli():
    """Return a context-manager that patches subprocess.run."""
    from hermes_adapter import HermesAdapter

    class Stub:
        def __init__(self):
            self.last_args = None

        def __enter__(self):
            self._orig_run = HermesAdapter._detect_cli_mode

            def fake_detect(self):
                self._attr = getattr(self, "_attr", "run")
                return self._attr

            HermesAdapter._detect_cli_mode = fake_detect
            self._patcher = patch("subprocess.run", side_effect=self._fake_run)
            self.mock_run = self._patcher.start()
            return self

        def _fake_run(self, args, **kwargs):
            self.last_args = args
            if "--help" in args:
                result = MagicMock(returncode=0, stdout="", stderr="")
            else:
                result = MagicMock(
                    returncode=0,
                    stdout="Hello from Hermes!",
                    stderr='{"usage": {"input_tokens": 10, "output_tokens": 20, "total_tokens": 30}}\n',
                )
            return result

        def __exit__(self, *exc):
            HermesAdapter._detect_cli_mode = self._orig_run
            self._patcher.stop()

    return Stub()
