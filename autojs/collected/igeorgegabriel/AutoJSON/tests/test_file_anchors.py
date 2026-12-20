"""Tests for file anchor extraction and normalization."""

import pytest
from autojson_core.utils import (
    normalize_file_path,
    extract_primary_file_and_line_from_traceback
)
from autojson_core.models import FrontendErrorInput, BackendErrorInput
from autojson_core.store import ErrorStore
from pathlib import Path
import tempfile


class TestFilePathNormalization:
    """Test file path normalization."""

    def test_normalize_removes_leading_slash(self):
        """Leading slash should be removed."""
        assert normalize_file_path("/src/components/Button.tsx") == "src/components/Button.tsx"

    def test_normalize_removes_multiple_leading_slashes(self):
        """Multiple leading slashes should be removed."""
        assert normalize_file_path("///src/app.tsx") == "src/app.tsx"

    def test_normalize_converts_backslashes(self):
        """Backslashes should be converted to forward slashes."""
        assert normalize_file_path("src\\components\\Button.tsx") == "src/components/Button.tsx"

    def test_normalize_removes_leading_backslash(self):
        """Leading backslash should be removed."""
        assert normalize_file_path("\\src\\app.tsx") == "src/app.tsx"

    def test_normalize_handles_mixed_slashes(self):
        """Mixed slashes should be normalized."""
        assert normalize_file_path("/src\\components/Button.tsx") == "src/components/Button.tsx"

    def test_normalize_handles_empty_string(self):
        """Empty string should be returned as-is."""
        assert normalize_file_path("") == ""

    def test_normalize_handles_none(self):
        """None should be returned as-is."""
        assert normalize_file_path(None) == None


class TestTracebackExtraction:
    """Test extraction of file and line from tracebacks."""

    def test_extract_from_simple_traceback(self):
        """Extract from simple Python traceback."""
        traceback = '''Traceback (most recent call last):
  File "/app/routes/users.py", line 88, in get_user
    user = db.get(user_id)
ValueError: Invalid user ID'''

        file_path, line_num = extract_primary_file_and_line_from_traceback(traceback)

        assert file_path == "app/routes/users.py"
        assert line_num == 88

    def test_extract_from_multi_frame_traceback(self):
        """Extract from traceback with multiple frames, prefer deepest project frame."""
        traceback = '''Traceback (most recent call last):
  File "/usr/lib/python3.9/threading.py", line 973, in _bootstrap_inner
    self.run()
  File "/app/main.py", line 42, in run
    process_request()
  File "/app/services/processor.py", line 120, in process_request
    validate_data(data)
ValueError: Invalid data'''

        file_path, line_num = extract_primary_file_and_line_from_traceback(traceback)

        # Should pick the deepest /app/ frame
        assert file_path == "app/services/processor.py"
        assert line_num == 120

    def test_extract_from_src_path(self):
        """Extract from /src/ path."""
        traceback = '''Traceback (most recent call last):
  File "/src/api/endpoints.py", line 55, in create_item
    item = Item(**data)
KeyError: 'name' '''

        file_path, line_num = extract_primary_file_and_line_from_traceback(traceback)

        assert file_path == "src/api/endpoints.py"
        assert line_num == 55

    def test_extract_with_windows_paths(self):
        """Extract from Windows-style traceback."""
        traceback = '''Traceback (most recent call last):
  File "C:\\app\\routes\\items.py", line 123, in delete_item
    db.delete(id)
RuntimeError: Item not found'''

        file_path, line_num = extract_primary_file_and_line_from_traceback(traceback)

        assert file_path == "app/routes/items.py"
        assert line_num == 123

    def test_extract_returns_none_for_no_project_code(self):
        """Return None if no project code found in traceback."""
        traceback = '''Traceback (most recent call last):
  File "/usr/lib/python3.9/socket.py", line 123, in connect
    self._connect()
ConnectionError: Connection refused'''

        file_path, line_num = extract_primary_file_and_line_from_traceback(traceback)

        assert file_path is None
        assert line_num is None

    def test_extract_returns_none_for_empty_traceback(self):
        """Return None for empty traceback."""
        file_path, line_num = extract_primary_file_and_line_from_traceback("")

        assert file_path is None
        assert line_num is None

    def test_extract_returns_none_for_none(self):
        """Return None for None traceback."""
        file_path, line_num = extract_primary_file_and_line_from_traceback(None)

        assert file_path is None
        assert line_num is None

    def test_extract_handles_traceback_without_line_numbers(self):
        """Handle traceback missing line numbers gracefully."""
        traceback = '''Traceback (most recent call last):
  File "/app/main.py", in process
    do_something()
ValueError: Error'''

        file_path, line_num = extract_primary_file_and_line_from_traceback(traceback)

        assert file_path == "app/main.py"
        assert line_num is None

    def test_extract_prefers_routes_over_library(self):
        """Prefer /routes/ path over library code."""
        traceback = '''Traceback (most recent call last):
  File "/usr/lib/python3.9/json.py", line 123, in loads
    return decoder.decode(s)
  File "/app/routes/api.py", line 77, in parse_json
    data = json.loads(text)
JSONDecodeError: Invalid JSON'''

        file_path, line_num = extract_primary_file_and_line_from_traceback(traceback)

        assert file_path == "app/routes/api.py"
        assert line_num == 77

    def test_extract_handles_module_syntax(self):
        """Handle module.function syntax in paths."""
        traceback = '''Traceback (most recent call last):
  File "app.main", line 10, in startup
    initialize()
RuntimeError: Initialization failed'''

        file_path, line_num = extract_primary_file_and_line_from_traceback(traceback)

        # Should match on "app." pattern
        assert "main" in file_path
        assert line_num == 10


class TestFileAnchorsInStore:
    """Test file anchor extraction when storing errors."""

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

    def test_frontend_error_sets_file_anchors(self, temp_store_path):
        """Frontend error should set primary_file and approx_line from source."""
        store = ErrorStore(temp_store_path)

        error = FrontendErrorInput(
            message="TypeError: foo",
            source="/src/components/Foo.tsx",
            line=42,
            column=15,
            url="http://localhost:3000/dashboard"
        )

        store.add_frontend_error(error)

        # Check stored record
        assert len(store.context.frontend_errors) == 1
        record = store.context.frontend_errors[0]

        assert record.primary_file == "src/components/Foo.tsx"
        assert record.approx_line == 42

    def test_frontend_error_without_source_has_no_anchors(self, temp_store_path):
        """Frontend error without source should have None anchors."""
        store = ErrorStore(temp_store_path)

        error = FrontendErrorInput(
            message="Script error.",
            source=None,
            line=None,
            url="http://localhost:3000"
        )

        store.add_frontend_error(error)

        record = store.context.frontend_errors[0]
        assert record.primary_file is None
        assert record.approx_line is None

    def test_backend_error_extracts_file_from_traceback(self, temp_store_path):
        """Backend error should extract file and line from traceback."""
        store = ErrorStore(temp_store_path)

        traceback = '''Traceback (most recent call last):
  File "/app/routes/users.py", line 88, in get_user
    user = db.get(user_id)
ValueError: Invalid user ID'''

        error = BackendErrorInput(
            message="ValueError: Invalid user ID",
            endpoint="/api/users",
            method="GET",
            status_code=500,
            stack=traceback
        )

        store.add_backend_error(error)

        record = store.context.backend_errors[0]
        assert record.primary_file == "app/routes/users.py"
        assert record.approx_line == 88

    def test_backend_error_without_stack_has_no_anchors(self, temp_store_path):
        """Backend error without stack should have None anchors."""
        store = ErrorStore(temp_store_path)

        error = BackendErrorInput(
            message="Server error",
            endpoint="/api/test",
            method="GET",
            status_code=500,
            stack=None
        )

        store.add_backend_error(error)

        record = store.context.backend_errors[0]
        assert record.primary_file is None
        assert record.approx_line is None

    def test_frontend_error_normalizes_windows_paths(self, temp_store_path):
        """Frontend error with Windows paths should be normalized."""
        store = ErrorStore(temp_store_path)

        error = FrontendErrorInput(
            message="Error",
            source="C:\\src\\app\\main.tsx",
            line=10,
            url="http://localhost:3000"
        )

        store.add_frontend_error(error)

        record = store.context.frontend_errors[0]
        assert record.primary_file == "src/app/main.tsx"
        assert record.approx_line == 10

    def test_backend_error_handles_multi_frame_traceback(self, temp_store_path):
        """Backend error should extract deepest project frame."""
        store = ErrorStore(temp_store_path)

        traceback = '''Traceback (most recent call last):
  File "/usr/lib/python3.9/threading.py", line 973, in _bootstrap_inner
    self.run()
  File "/app/main.py", line 42, in run
    process_request()
  File "/app/services/processor.py", line 120, in process_request
    validate_data(data)
ValueError: Invalid data'''

        error = BackendErrorInput(
            message="ValueError: Invalid data",
            endpoint="/api/process",
            method="POST",
            status_code=500,
            stack=traceback
        )

        store.add_backend_error(error)

        record = store.context.backend_errors[0]
        # Should pick deepest project frame
        assert record.primary_file == "app/services/processor.py"
        assert record.approx_line == 120
