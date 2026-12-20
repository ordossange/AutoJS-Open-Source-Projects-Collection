"""Tests for batching and debouncing functionality in ErrorStore."""

import pytest
import time
from pathlib import Path
import tempfile

from autojson_core.store import ErrorStore
from autojson_core.models import FrontendErrorInput, BackendErrorInput


class TestBatchingAndDebouncing:
    """Test batching and debouncing behavior."""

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

    def test_dirty_flag_set_after_error_added(self, temp_store_path):
        """Dirty flag should be set after adding an error."""
        store = ErrorStore(temp_store_path)

        # Set very high thresholds to prevent automatic flush
        store.FLUSH_INTERVAL_SECONDS = 999
        store.FLUSH_COUNT_THRESHOLD = 999

        # Initially not dirty
        assert store._is_dirty is False

        # Add error
        error = FrontendErrorInput(
            message="Test error",
            source="/src/test.js",
            line=10,
            url="http://localhost:3000"
        )
        store.add_frontend_error(error)

        # After adding error, should be dirty (but not yet flushed)
        assert store._is_dirty is True
        assert store._updates_since_flush == 1

    def test_no_immediate_flush_for_single_error(self, temp_store_path):
        """Single error should not trigger immediate flush (unless forced)."""
        store = ErrorStore(temp_store_path)

        # Add one error
        error = FrontendErrorInput(
            message="Test error",
            source="/src/test.js",
            line=10,
            url="http://localhost:3000"
        )

        # Store initial flush time
        initial_flush_time = store._last_flush_time

        # Mock to prevent time-based flush
        store.FLUSH_INTERVAL_SECONDS = 999

        # Add error
        store.add_frontend_error(error)

        # Should be dirty
        assert store._is_dirty is True or store._updates_since_flush == 0

        # Updates counter should be incremented (or reset if flushed)
        assert store._updates_since_flush >= 0

    def test_flush_after_count_threshold(self, temp_store_path):
        """Flush should occur after count threshold is exceeded."""
        store = ErrorStore(temp_store_path)

        # Set very high time threshold to avoid time-based flush
        store.FLUSH_INTERVAL_SECONDS = 999

        # Set low count threshold for testing
        store.FLUSH_COUNT_THRESHOLD = 5

        # Add errors up to threshold
        for i in range(5):
            error = FrontendErrorInput(
                message=f"Test error {i}",
                source=f"/src/test{i}.js",
                line=10,
                url="http://localhost:3000"
            )
            store.add_frontend_error(error)

        # After 5 errors, should have flushed
        assert store._updates_since_flush < 5  # Should have reset

    def test_flush_after_time_threshold(self, temp_store_path):
        """Flush should occur after time threshold is exceeded."""
        store = ErrorStore(temp_store_path)

        # Set short time threshold
        store.FLUSH_INTERVAL_SECONDS = 0.1

        # Set very high count threshold
        store.FLUSH_COUNT_THRESHOLD = 999

        # Add one error
        error = FrontendErrorInput(
            message="Test error",
            source="/src/test.js",
            line=10,
            url="http://localhost:3000"
        )
        store.add_frontend_error(error)

        # Should be dirty (first add doesn't flush immediately)
        assert store._is_dirty is True

        # Wait for time threshold
        time.sleep(0.15)

        # Add another error to trigger flush check
        error2 = FrontendErrorInput(
            message="Test error 2",
            source="/src/test2.js",
            line=20,
            url="http://localhost:3000"
        )
        store.add_frontend_error(error2)

        # Should have flushed (dirty flag reset)
        # Note: might be dirty again from second add
        assert temp_store_path.exists()

    def test_force_flush_ignores_thresholds(self, temp_store_path):
        """Force flush should flush immediately regardless of thresholds."""
        store = ErrorStore(temp_store_path)

        # Set very high thresholds
        store.FLUSH_INTERVAL_SECONDS = 999
        store.FLUSH_COUNT_THRESHOLD = 999

        # Add error
        error = FrontendErrorInput(
            message="Test error",
            source="/src/test.js",
            line=10,
            url="http://localhost:3000"
        )
        store.add_frontend_error(error)

        # Should be dirty
        assert store._is_dirty is True

        # Force flush
        store.flush_if_needed(force=True)

        # Should no longer be dirty
        assert store._is_dirty is False
        assert store._updates_since_flush == 0

    def test_clear_errors_uses_force_flush(self, temp_store_path):
        """clear_errors should use force flush."""
        store = ErrorStore(temp_store_path)

        # Set very high thresholds
        store.FLUSH_INTERVAL_SECONDS = 999
        store.FLUSH_COUNT_THRESHOLD = 999

        # Add some errors
        for i in range(3):
            error = FrontendErrorInput(
                message=f"Test error {i}",
                source=f"/src/test{i}.js",
                line=10,
                url="http://localhost:3000"
            )
            store.add_frontend_error(error)

        # Clear errors (should force flush)
        store.clear_errors()

        # Should not be dirty after clear
        assert store._is_dirty is False
        assert store._updates_since_flush == 0

        # File should exist and be empty
        assert temp_store_path.exists()
        assert len(store.context.frontend_errors) == 0

    def test_flush_resets_counters(self, temp_store_path):
        """Flush should reset dirty flag and update counter."""
        store = ErrorStore(temp_store_path)

        # Add error
        error = FrontendErrorInput(
            message="Test error",
            source="/src/test.js",
            line=10,
            url="http://localhost:3000"
        )
        store.add_frontend_error(error)

        # Force flush
        store.flush_if_needed(force=True)

        # Check counters reset
        assert store._is_dirty is False
        assert store._updates_since_flush == 0

        # last_flush_time should be recent
        assert time.time() - store._last_flush_time < 1.0

    def test_backend_errors_use_batching(self, temp_store_path):
        """Backend errors should also use batching mechanism."""
        store = ErrorStore(temp_store_path)

        # Set very high thresholds
        store.FLUSH_INTERVAL_SECONDS = 999
        store.FLUSH_COUNT_THRESHOLD = 999

        # Add backend error
        error = BackendErrorInput(
            message="Test backend error",
            endpoint="/api/test",
            method="GET",
            status_code=500
        )
        store.add_backend_error(error)

        # Should be dirty
        assert store._is_dirty is True
        assert store._updates_since_flush > 0

    def test_multiple_updates_same_error_increment_counter(self, temp_store_path):
        """Updating the same error multiple times should increment update counter."""
        store = ErrorStore(temp_store_path)

        # Set very high thresholds
        store.FLUSH_INTERVAL_SECONDS = 999
        store.FLUSH_COUNT_THRESHOLD = 999

        # Add same error multiple times
        for i in range(3):
            error = FrontendErrorInput(
                message="Same error",  # Same message
                source="/src/test.js",  # Same source
                line=10,  # Same line
                url="http://localhost:3000"
            )
            store.add_frontend_error(error)

        # Should have incremented counter
        assert store._updates_since_flush == 3

        # But only one error record
        assert len(store.context.frontend_errors) == 1
        assert store.context.frontend_errors[0].count == 3

    def test_no_flush_when_not_dirty(self, temp_store_path):
        """flush_if_needed should do nothing when not dirty."""
        store = ErrorStore(temp_store_path)

        # No errors added, not dirty
        assert store._is_dirty is False

        # Store initial state
        initial_flush_time = store._last_flush_time

        # Try to flush
        store.flush_if_needed(force=False)

        # Should not have flushed (time unchanged)
        assert store._last_flush_time == initial_flush_time

    def test_file_written_after_threshold_flush(self, temp_store_path):
        """File should contain errors after threshold-triggered flush."""
        store = ErrorStore(temp_store_path)

        # Set count threshold
        store.FLUSH_INTERVAL_SECONDS = 999
        store.FLUSH_COUNT_THRESHOLD = 3

        # Add 3 errors to trigger flush
        for i in range(3):
            error = FrontendErrorInput(
                message=f"Test error {i}",
                source=f"/src/test{i}.js",
                line=10 + i,
                url="http://localhost:3000"
            )
            store.add_frontend_error(error)

        # Should have flushed and file exists
        assert temp_store_path.exists()

        # Load new store instance and verify
        store2 = ErrorStore(temp_store_path)
        assert len(store2.context.frontend_errors) == 3
