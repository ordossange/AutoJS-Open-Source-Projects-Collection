"""Tests for AutoJSON store operations."""

import pytest
import json
import tempfile
import time
from pathlib import Path

from autojson_core.models import FrontendErrorInput, BackendErrorInput, DebugContext
from autojson_core.store import ErrorStore


class TestErrorStore:
    """Test ErrorStore operations."""

    @pytest.fixture
    def temp_store_path(self):
        """Create temporary file path for testing."""
        temp_file = tempfile.NamedTemporaryFile(
            mode='w',
            suffix='.json',
            delete=False
        )
        temp_path = Path(temp_file.name)
        temp_file.close()
        temp_path.unlink()  # Delete so store can create it fresh

        yield temp_path

        # Cleanup
        if temp_path.exists():
            temp_path.unlink()

    @pytest.fixture
    def error_store(self, temp_store_path):
        """Create ErrorStore instance with temp path."""
        return ErrorStore(temp_store_path)

    def test_create_new_store(self, temp_store_path):
        """Store should create new context in memory (file created on first save)."""
        store = ErrorStore(temp_store_path)

        # File not created until first error is added
        assert store.context.frontend_errors == []
        assert store.context.backend_errors == []
        assert store.context.meta.environment == "local"

    def test_load_existing_store(self, temp_store_path):
        """Store should load existing file."""
        # Create existing file
        existing_data = {
            "meta": {
                "environment": "local",
                "last_updated": "2024-01-01T00:00:00Z"
            },
            "frontend_errors": [],
            "backend_errors": [],
            "noise_samples": []
        }

        with open(temp_store_path, 'w') as f:
            json.dump(existing_data, f)

        # Load store
        store = ErrorStore(temp_store_path)

        assert store.context.meta.last_updated == "2024-01-01T00:00:00Z"

    def test_add_frontend_error_new(self, error_store):
        """Adding new frontend error should create record."""
        error = FrontendErrorInput(
            message="TypeError: Cannot read property 'foo'",
            source="/src/components/Button.tsx",
            line=42,
            column=15,
            url="http://localhost:3000/dashboard",
            severity="error"
        )

        error_store.add_frontend_error(error)

        assert len(error_store.context.frontend_errors) == 1
        record = error_store.context.frontend_errors[0]
        assert record.message == error.message
        assert record.source == error.source
        assert record.line == error.line
        assert record.count == 1
        assert record.status == "active"
        assert record.id.startswith("fe_")

    def test_add_frontend_error_duplicate(self, error_store):
        """Adding duplicate frontend error should increment count."""
        error = FrontendErrorInput(
            message="TypeError: Cannot read property 'foo'",
            source="/src/components/Button.tsx",
            line=42,
            url="http://localhost:3000/dashboard",
            severity="error"
        )

        # Add same error twice with a small delay to ensure different timestamps
        error_store.add_frontend_error(error)
        time.sleep(0.001)  # 1ms delay to ensure timestamp difference
        error_store.add_frontend_error(error)

        assert len(error_store.context.frontend_errors) == 1
        record = error_store.context.frontend_errors[0]
        assert record.count == 2
        assert record.first_seen != record.last_seen

    def test_add_backend_error_new(self, error_store):
        """Adding new backend error should create record."""
        error = BackendErrorInput(
            message="ValueError: Invalid input",
            endpoint="/api/items",
            method="POST",
            status_code=500,
            stack="Traceback:\n  File 'app.py', line 42",
            severity="error"
        )

        error_store.add_backend_error(error)

        assert len(error_store.context.backend_errors) == 1
        record = error_store.context.backend_errors[0]
        assert record.message == error.message
        assert record.endpoint == error.endpoint
        assert record.method == error.method
        assert record.status_code == error.status_code
        assert record.count == 1
        assert record.id.startswith("be_")

    def test_add_backend_error_duplicate(self, error_store):
        """Adding duplicate backend error should increment count."""
        error = BackendErrorInput(
            message="ValueError: Invalid input",
            endpoint="/api/items",
            method="POST",
            status_code=500,
            stack="Traceback:\n  File 'app.py', line 42",
            severity="error"
        )

        # Add same error twice with a small delay to ensure different timestamps
        error_store.add_backend_error(error)
        time.sleep(0.001)  # 1ms delay to ensure timestamp difference
        error_store.add_backend_error(error)

        assert len(error_store.context.backend_errors) == 1
        record = error_store.context.backend_errors[0]
        assert record.count == 2

    def test_deduplication_frontend(self, error_store):
        """Frontend errors with same message/source/line should deduplicate."""
        error1 = FrontendErrorInput(
            message="TypeError: foo",
            source="/src/app.tsx",
            line=10,
            url="http://localhost:3000/page1",
            severity="error"
        )

        error2 = FrontendErrorInput(
            message="TypeError: foo",
            source="/src/app.tsx",
            line=10,
            url="http://localhost:3000/page2",  # Different URL
            severity="error"
        )

        error_store.add_frontend_error(error1)
        error_store.add_frontend_error(error2)

        # Should be deduplicated (same message + source + line)
        assert len(error_store.context.frontend_errors) == 1
        assert error_store.context.frontend_errors[0].count == 2

    def test_deduplication_backend(self, error_store):
        """Backend errors with same message/endpoint should deduplicate."""
        error1 = BackendErrorInput(
            message="ValueError: Invalid",
            endpoint="/api/users",
            method="POST",
            status_code=500,
            severity="error"
        )

        error2 = BackendErrorInput(
            message="ValueError: Invalid",
            endpoint="/api/users",
            method="GET",  # Different method
            status_code=500,
            severity="error"
        )

        error_store.add_backend_error(error1)
        error_store.add_backend_error(error2)

        # Should be deduplicated (same message + endpoint)
        assert len(error_store.context.backend_errors) == 1
        assert error_store.context.backend_errors[0].count == 2

    def test_different_errors_not_deduplicated(self, error_store):
        """Different errors should create separate records."""
        error1 = FrontendErrorInput(
            message="TypeError: foo",
            source="/src/app.tsx",
            line=10,
            url="http://localhost:3000/page",
            severity="error"
        )

        error2 = FrontendErrorInput(
            message="ReferenceError: bar",  # Different message
            source="/src/app.tsx",
            line=10,
            url="http://localhost:3000/page",
            severity="error"
        )

        error_store.add_frontend_error(error1)
        error_store.add_frontend_error(error2)

        assert len(error_store.context.frontend_errors) == 2

    def test_stack_trace_truncation(self, error_store):
        """Long stack traces should be truncated."""
        long_stack = "\n".join([f"  at line {i}" for i in range(50)])

        error = BackendErrorInput(
            message="Error with long stack",
            endpoint="/api/test",
            method="GET",
            status_code=500,
            stack=long_stack,
            severity="error"
        )

        error_store.add_backend_error(error)

        record = error_store.context.backend_errors[0]
        assert "..." in record.stack
        assert "more lines" in record.stack

    def test_clear_errors(self, error_store):
        """Clear should remove all errors."""
        error_store.add_frontend_error(FrontendErrorInput(
            message="Test",
            source="/src/test.js",
            line=1,
            url="http://localhost:3000",
            severity="error"
        ))

        error_store.add_backend_error(BackendErrorInput(
            message="Test",
            endpoint="/api/test",
            method="GET",
            status_code=500,
            severity="error"
        ))

        error_store.clear_errors()

        assert len(error_store.context.frontend_errors) == 0
        assert len(error_store.context.backend_errors) == 0

    def test_atomic_write(self, temp_store_path):
        """Store should use atomic writes (temp file + rename)."""
        store = ErrorStore(temp_store_path)

        error = FrontendErrorInput(
            message="Test error",
            source="/src/test.js",
            line=1,
            url="http://localhost:3000",
            severity="error"
        )

        store.add_frontend_error(error)

        # Force flush to write to disk
        store.flush_if_needed(force=True)

        # File should exist and be valid JSON
        assert temp_store_path.exists()
        with open(temp_store_path, 'r') as f:
            data = json.load(f)
            assert len(data['frontend_errors']) == 1

    def test_timestamp_updates(self, error_store):
        """Last updated timestamp should update on save."""
        initial_timestamp = error_store.context.meta.last_updated

        error = FrontendErrorInput(
            message="Test",
            source="/src/test.js",
            line=1,
            url="http://localhost:3000",
            severity="error"
        )

        error_store.add_frontend_error(error)

        # Force flush to update timestamp
        error_store.flush_if_needed(force=True)

        # Timestamp should be updated
        assert error_store.context.meta.last_updated != initial_timestamp

    def test_corrupted_file_fallback(self, temp_store_path):
        """Store should create new context if file is corrupted."""
        # Write corrupted JSON
        with open(temp_store_path, 'w') as f:
            f.write("{ invalid json }")

        # Should fall back to new context
        store = ErrorStore(temp_store_path)

        assert store.context.frontend_errors == []
        assert store.context.backend_errors == []

    def test_auto_resolve_stale_errors(self, error_store, monkeypatch):
        """Stale active errors should be auto-marked as resolved."""
        monkeypatch.setenv("AUTOJSON_AUTO_RESOLVE", "1")
        monkeypatch.setenv("AUTOJSON_AUTO_RESOLVE_SECONDS", "1")

        error_store.add_backend_error(BackendErrorInput(
            message="Stale error",
            endpoint="/api/stale",
            method="GET",
            status_code=500,
            severity="error"
        ))

        record = error_store.context.backend_errors[0]
        record.first_seen = "2000-01-01T00:00:00+00:00"
        record.last_seen = "2000-01-01T00:00:00+00:00"

        resolved_count = error_store.auto_resolve_stale_errors()
        assert resolved_count == 1
        assert record.status == "resolved"
        assert record.resolved_at is not None
        assert record.resolved_reason is not None

        # If the same error happens again, it should become active again.
        error_store.add_backend_error(BackendErrorInput(
            message="Stale error",
            endpoint="/api/stale",
            method="GET",
            status_code=500,
            severity="error"
        ))
        assert record.status == "active"
        assert record.resolved_at is None
        assert record.resolved_reason is None


class TestErrorStoreIntegration:
    """Integration tests for ErrorStore."""

    @pytest.fixture
    def temp_store_path(self):
        """Create temporary file path for testing."""
        temp_file = tempfile.NamedTemporaryFile(
            mode='w',
            suffix='.json',
            delete=False
        )
        temp_path = Path(temp_file.name)
        temp_file.close()
        temp_path.unlink()

        yield temp_path

        if temp_path.exists():
            temp_path.unlink()

    def test_multiple_errors_workflow(self, temp_store_path):
        """Test realistic workflow with multiple errors."""
        store = ErrorStore(temp_store_path)

        # Add various frontend errors
        store.add_frontend_error(FrontendErrorInput(
            message="TypeError: Cannot read property",
            source="/src/Button.tsx",
            line=42,
            url="http://localhost:3000/dashboard",
            severity="error"
        ))

        store.add_frontend_error(FrontendErrorInput(
            message="ReferenceError: foo is not defined",
            source="/src/App.tsx",
            line=100,
            url="http://localhost:3000/home",
            severity="error"
        ))

        # Add duplicate
        store.add_frontend_error(FrontendErrorInput(
            message="TypeError: Cannot read property",
            source="/src/Button.tsx",
            line=42,
            url="http://localhost:3000/settings",
            severity="error"
        ))

        # Add backend errors
        store.add_backend_error(BackendErrorInput(
            message="ValueError: Invalid ID",
            endpoint="/api/users",
            method="GET",
            status_code=500,
            severity="error"
        ))

        # Verify counts
        assert len(store.context.frontend_errors) == 2
        assert len(store.context.backend_errors) == 1
        assert store.context.frontend_errors[0].count == 2

        # Force flush to write to disk before reload
        store.flush_if_needed(force=True)

        # Reload from disk
        store2 = ErrorStore(temp_store_path)
        assert len(store2.context.frontend_errors) == 2
        assert len(store2.context.backend_errors) == 1
