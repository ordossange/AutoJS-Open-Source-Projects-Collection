"""Tests for AutoJSON filter logic."""

import pytest
from autojson_core.models import FrontendErrorInput, BackendErrorInput
from autojson_core.filters import ErrorFilter


class TestFrontendFilters:
    """Test frontend error filtering logic."""

    @pytest.fixture
    def frontend_config(self):
        """Standard frontend filter configuration."""
        return {
            "domains_whitelist": ["localhost:3000", "localhost:5173"],
            "path_whitelist_substrings": ["/src/", "/app/", "/components/"],
            "levels_allowed": ["error"],
            "message_blacklist_regex": [
                ".*favicon\\.ico.*",
                ".*ResizeObserver.*",
                ".*chrome-extension://.*"
            ]
        }

    @pytest.fixture
    def backend_config(self):
        """Standard backend filter configuration."""
        return {
            "status_code_min": 500,
            "endpoint_whitelist_prefixes": ["/api/"],
            "endpoint_blacklist_prefixes": ["/health", "/metrics"],
            "module_whitelist_substrings": ["app.", "src."],
            "message_blacklist_regex": [
                ".*ConnectionResetError.*",
                ".*ClientDisconnected.*"
            ]
        }

    @pytest.fixture
    def error_filter(self, frontend_config, backend_config):
        """Create ErrorFilter instance."""
        return ErrorFilter(frontend_config, backend_config)

    def test_frontend_error_passes_all_filters(self, error_filter):
        """Valid frontend error should pass all filters."""
        error = FrontendErrorInput(
            message="TypeError: Cannot read property 'foo' of undefined",
            source="/src/components/Button.tsx",
            line=42,
            column=15,
            url="http://localhost:3000/dashboard",
            severity="error"
        )

        assert error_filter.should_keep_frontend_error(error) is True

    def test_frontend_error_fails_domain_whitelist(self, error_filter):
        """Error from non-whitelisted domain should be dropped."""
        error = FrontendErrorInput(
            message="TypeError: Something broke",
            source="/src/components/Button.tsx",
            line=42,
            url="http://example.com/page",
            severity="error"
        )

        assert error_filter.should_keep_frontend_error(error) is False

    def test_frontend_error_fails_path_whitelist(self, error_filter):
        """Error from non-whitelisted path should be dropped."""
        error = FrontendErrorInput(
            message="TypeError: Something broke",
            source="/node_modules/some-lib/index.js",
            line=42,
            url="http://localhost:3000/page",
            severity="error"
        )

        assert error_filter.should_keep_frontend_error(error) is False

    def test_frontend_error_fails_severity_check(self, error_filter):
        """Error with non-allowed severity should be dropped."""
        error = FrontendErrorInput(
            message="Something happened",
            source="/src/components/Button.tsx",
            line=42,
            url="http://localhost:3000/page",
            severity="warning"
        )

        assert error_filter.should_keep_frontend_error(error) is False

    def test_frontend_error_fails_message_blacklist(self, error_filter):
        """Error matching blacklist regex should be dropped."""
        error = FrontendErrorInput(
            message="GET http://localhost:3000/favicon.ico 404 (Not Found)",
            source="/src/app.tsx",
            line=1,
            url="http://localhost:3000/page",
            severity="error"
        )

        assert error_filter.should_keep_frontend_error(error) is False

    def test_frontend_error_resizeobserver_filtered(self, error_filter):
        """ResizeObserver errors should be filtered."""
        error = FrontendErrorInput(
            message="ResizeObserver loop limit exceeded",
            source="/src/components/Chart.tsx",
            line=100,
            url="http://localhost:3000/dashboard",
            severity="error"
        )

        assert error_filter.should_keep_frontend_error(error) is False

    def test_frontend_error_chrome_extension_filtered(self, error_filter):
        """Chrome extension errors should be filtered."""
        error = FrontendErrorInput(
            message="Error in chrome-extension://abcdef/script.js",
            source="/src/app.tsx",
            line=1,
            url="http://localhost:3000/page",
            severity="error"
        )

        assert error_filter.should_keep_frontend_error(error) is False


class TestBackendFilters:
    """Test backend error filtering logic."""

    @pytest.fixture
    def frontend_config(self):
        """Standard frontend filter configuration."""
        return {
            "domains_whitelist": ["localhost:3000"],
            "path_whitelist_substrings": ["/src/"],
            "levels_allowed": ["error"],
            "message_blacklist_regex": []
        }

    @pytest.fixture
    def backend_config(self):
        """Standard backend filter configuration."""
        return {
            "status_code_min": 500,
            "endpoint_whitelist_prefixes": ["/api/"],
            "endpoint_blacklist_prefixes": ["/health", "/metrics"],
            "module_whitelist_substrings": ["app.", "src."],
            "message_blacklist_regex": [
                ".*ConnectionResetError.*",
                ".*ClientDisconnected.*"
            ]
        }

    @pytest.fixture
    def error_filter(self, frontend_config, backend_config):
        """Create ErrorFilter instance."""
        return ErrorFilter(frontend_config, backend_config)

    def test_backend_error_passes_all_filters(self, error_filter):
        """Valid backend error should pass all filters."""
        error = BackendErrorInput(
            message="ValueError: Invalid input",
            endpoint="/api/items",
            method="POST",
            status_code=500,
            stack="Traceback:\n  File 'app.main.py', line 42",
            severity="error"
        )

        assert error_filter.should_keep_backend_error(error) is True

    def test_backend_error_fails_status_code(self, error_filter):
        """Error with low status code and non-critical severity should be dropped."""
        error = BackendErrorInput(
            message="Bad request",
            endpoint="/api/items",
            method="POST",
            status_code=400,
            stack="Traceback:\n  File 'app.main.py', line 42",
            severity="warning"
        )

        assert error_filter.should_keep_backend_error(error) is False

    def test_backend_error_passes_with_critical_severity(self, error_filter):
        """Error with critical severity should pass even with low status code."""
        error = BackendErrorInput(
            message="Critical database issue",
            endpoint="/api/items",
            method="GET",
            status_code=200,
            stack="Traceback:\n  File 'app.main.py', line 42",
            severity="critical"
        )

        assert error_filter.should_keep_backend_error(error) is True

    def test_backend_error_fails_endpoint_whitelist(self, error_filter):
        """Error from non-whitelisted endpoint should be dropped."""
        error = BackendErrorInput(
            message="Server error",
            endpoint="/admin/users",
            method="GET",
            status_code=500,
            stack="Traceback:\n  File 'app.main.py', line 42",
            severity="error"
        )

        assert error_filter.should_keep_backend_error(error) is False

    def test_backend_error_fails_endpoint_blacklist(self, error_filter):
        """Error from blacklisted endpoint should be dropped."""
        error = BackendErrorInput(
            message="Health check failed",
            endpoint="/health",
            method="GET",
            status_code=500,
            stack="Traceback:\n  File 'app.main.py', line 42",
            severity="error"
        )

        assert error_filter.should_keep_backend_error(error) is False

    def test_backend_error_fails_module_whitelist(self, error_filter):
        """Error without whitelisted module in stack should be dropped."""
        error = BackendErrorInput(
            message="Library error",
            endpoint="/api/items",
            method="GET",
            status_code=500,
            stack="Traceback:\n  File 'uvicorn/server.py', line 100",
            severity="error"
        )

        assert error_filter.should_keep_backend_error(error) is False

    def test_backend_error_fails_message_blacklist(self, error_filter):
        """Error matching blacklist regex should be dropped."""
        error = BackendErrorInput(
            message="ConnectionResetError: Connection reset by peer",
            endpoint="/api/items",
            method="GET",
            status_code=500,
            stack="Traceback:\n  File 'app.main.py', line 42",
            severity="error"
        )

        assert error_filter.should_keep_backend_error(error) is False

    def test_backend_error_client_disconnected_filtered(self, error_filter):
        """ClientDisconnected errors should be filtered."""
        error = BackendErrorInput(
            message="ClientDisconnected: Client closed connection",
            endpoint="/api/stream",
            method="GET",
            status_code=500,
            stack="Traceback:\n  File 'app.routes.py', line 99",
            severity="error"
        )

        assert error_filter.should_keep_backend_error(error) is False


class TestEdgeCases:
    """Test edge cases and boundary conditions."""

    @pytest.fixture
    def error_filter(self):
        """Create ErrorFilter with minimal config."""
        return ErrorFilter(
            frontend_config={
                "domains_whitelist": ["localhost:3000"],
                "path_whitelist_substrings": [],
                "levels_allowed": ["error"],
                "message_blacklist_regex": []
            },
            backend_config={
                "status_code_min": 500,
                "endpoint_whitelist_prefixes": [],
                "endpoint_blacklist_prefixes": [],
                "module_whitelist_substrings": [],
                "message_blacklist_regex": []
            }
        )

    def test_frontend_error_with_no_source(self, error_filter):
        """Frontend error without source should pass if other filters allow."""
        error = FrontendErrorInput(
            message="Script error.",
            source=None,
            line=None,
            url="http://localhost:3000/page",
            severity="error"
        )

        # Should pass because path_whitelist_substrings is empty
        assert error_filter.should_keep_frontend_error(error) is True

    def test_frontend_error_with_empty_path_whitelist(self, error_filter):
        """Empty path whitelist should allow any path."""
        error = FrontendErrorInput(
            message="Error occurred",
            source="/node_modules/lib.js",
            line=1,
            url="http://localhost:3000/page",
            severity="error"
        )

        assert error_filter.should_keep_frontend_error(error) is True

    def test_backend_error_with_empty_module_whitelist(self, error_filter):
        """Empty module whitelist should allow any module."""
        error = BackendErrorInput(
            message="Error",
            endpoint="/anything",
            method="GET",
            status_code=500,
            stack="Traceback:\n  File 'library/code.py'",
            severity="error"
        )

        # Should pass because module_whitelist_substrings is empty
        assert error_filter.should_keep_backend_error(error) is True
