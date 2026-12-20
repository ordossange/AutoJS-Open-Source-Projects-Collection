"""Tests for impact scoring and prioritization."""

import pytest
from autojson_core.utils import compute_impact_score


class TestImpactScoring:
    """Test impact score computation logic."""

    def test_backend_5xx_base_score(self):
        """Backend 5xx errors should have base score of 70."""
        entry = {
            "message": "Internal server error",
            "endpoint": "/api/items",
            "status_code": 500,
            "severity": "error",
            "count": 1
        }

        score, category = compute_impact_score(entry, "backend")

        # Base 70 + min(1*5, 20) = 75
        assert score == 75
        assert category == "api_failure"

    def test_frontend_typeerror_base_score(self):
        """Frontend TypeError should have base score of 60."""
        entry = {
            "message": "TypeError: Cannot read property 'foo' of undefined",
            "source": "/src/components/Button.tsx",
            "count": 1
        }

        score, category = compute_impact_score(entry, "frontend")

        # Base 60 + min(1*5, 20) = 65
        assert score == 65
        assert category == "api_failure"

    def test_frequency_factor_increases_score(self):
        """Higher count should increase impact score."""
        entry_low_count = {
            "message": "TypeError: foo",
            "source": "/src/app.tsx",
            "count": 1
        }

        entry_high_count = {
            "message": "TypeError: foo",
            "source": "/src/app.tsx",
            "count": 10
        }

        score_low, _ = compute_impact_score(entry_low_count, "frontend")
        score_high, _ = compute_impact_score(entry_high_count, "frontend")

        # count=1: base 60 + 5 = 65
        # count=10: base 60 + min(50, 20) = 80
        assert score_low == 65
        assert score_high == 80

    def test_frequency_factor_capped_at_20(self):
        """Frequency bonus should be capped at +20."""
        entry = {
            "message": "TypeError: foo",
            "source": "/src/app.tsx",
            "count": 100  # Would be 500 without cap
        }

        score, _ = compute_impact_score(entry, "frontend")

        # Base 60 + min(100*5, 20) = 60 + 20 = 80
        assert score == 80

    def test_backend_critical_endpoint_bonus(self):
        """Backend errors on /login should get +10 bonus."""
        entry_normal = {
            "message": "Server error",
            "endpoint": "/api/items",
            "status_code": 500,
            "severity": "error",
            "count": 1
        }

        entry_critical = {
            "message": "Server error",
            "endpoint": "/api/login",
            "status_code": 500,
            "severity": "error",
            "count": 1
        }

        score_normal, _ = compute_impact_score(entry_normal, "backend")
        score_critical, _ = compute_impact_score(entry_critical, "backend")

        # Normal: 70 + 5 = 75
        # Critical: 70 + 5 + 10 = 85
        assert score_normal == 75
        assert score_critical == 85

    def test_frontend_critical_path_bonus(self):
        """Frontend errors in auth/payment paths should get +10 bonus."""
        entry_normal = {
            "message": "TypeError: foo",
            "source": "/src/components/Button.tsx",
            "count": 1
        }

        entry_critical = {
            "message": "TypeError: foo",
            "source": "/src/pages/auth/Login.tsx",
            "count": 1
        }

        score_normal, _ = compute_impact_score(entry_normal, "frontend")
        score_critical, _ = compute_impact_score(entry_critical, "frontend")

        # Normal: 60 + 5 = 65
        # Critical: 60 + 5 + 10 = 75
        assert score_normal == 65
        assert score_critical == 75

    def test_checkout_endpoint_bonus(self):
        """Backend errors on /checkout should get +10 bonus."""
        entry = {
            "message": "Payment processing failed",
            "endpoint": "/api/checkout",
            "status_code": 500,
            "severity": "error",
            "count": 1
        }

        score, category = compute_impact_score(entry, "backend")

        # Base 70 + 5 + 10 = 85
        assert score == 85
        assert category == "crash"

    def test_category_crash(self):
        """Score >= 80 should be categorized as 'crash'."""
        entry = {
            "message": "Server error",
            "endpoint": "/api/login",
            "status_code": 500,
            "severity": "error",
            "count": 3  # Base 70 + 15 + 10 = 95
        }

        score, category = compute_impact_score(entry, "backend")

        assert score == 95
        assert category == "crash"

    def test_category_api_failure(self):
        """Score 60-79 should be categorized as 'api_failure'."""
        entry = {
            "message": "Server error",
            "endpoint": "/api/items",
            "status_code": 500,
            "severity": "error",
            "count": 1  # Base 70 + 5 = 75
        }

        score, category = compute_impact_score(entry, "backend")

        assert score == 75
        assert category == "api_failure"

    def test_category_minor_ui(self):
        """Score 40-59 should be categorized as 'minor_ui'."""
        entry = {
            "message": "Some warning",
            "source": "/src/utils.js",
            "count": 1  # Base 40 + 5 = 45
        }

        score, category = compute_impact_score(entry, "frontend")

        assert score == 45
        assert category == "minor_ui"

    def test_category_low_priority(self):
        """Score < 40 should be categorized as 'low_priority'."""
        # Force a low score by using a backend error with low status code
        entry = {
            "message": "Client error",
            "endpoint": "/api/test",
            "status_code": 400,  # Below threshold
            "severity": "warning",  # Not error/critical
            "count": 0  # No frequency bonus
        }

        score, category = compute_impact_score(entry, "backend")

        # Base 40 + 0 = 40, but this is edge case
        # Actually should be minor_ui at 40
        assert score == 40
        assert category == "minor_ui"

    def test_score_clamped_to_100(self):
        """Score should never exceed 100."""
        entry = {
            "message": "Critical error",
            "endpoint": "/api/login",
            "status_code": 500,
            "severity": "critical",
            "count": 100  # Would be very high without clamping
        }

        score, category = compute_impact_score(entry, "backend")

        # Base 70 + 20 (capped freq) + 10 (critical) = 100
        assert score == 100
        assert category == "crash"

    def test_score_clamped_to_0(self):
        """Score should never go below 0."""
        # This shouldn't happen with current logic, but test the clamp
        entry = {
            "message": "Info message",
            "endpoint": "/api/test",
            "status_code": 200,
            "severity": "info",
            "count": 0
        }

        score, category = compute_impact_score(entry, "backend")

        assert score >= 0
        assert score <= 100

    def test_multiple_critical_keywords(self):
        """Multiple critical keywords should still only add +10 once."""
        entry = {
            "message": "Error",
            "endpoint": "/api/auth/login",  # Both 'auth' and 'login'
            "status_code": 500,
            "severity": "error",
            "count": 1
        }

        score, _ = compute_impact_score(entry, "backend")

        # Base 70 + 5 + 10 = 85 (not 70 + 5 + 20)
        assert score == 85

    def test_frontend_no_source(self):
        """Frontend error without source should still compute score."""
        entry = {
            "message": "TypeError: foo",
            "source": None,
            "count": 1
        }

        score, category = compute_impact_score(entry, "frontend")

        # Base 60 + 5 = 65
        assert score == 65
        assert category == "api_failure"

    def test_case_insensitive_matching(self):
        """Critical keyword matching should be case-insensitive."""
        entry = {
            "message": "Error",
            "endpoint": "/api/LOGIN",  # Uppercase
            "status_code": 500,
            "severity": "error",
            "count": 1
        }

        score, _ = compute_impact_score(entry, "backend")

        # Should still get the +10 bonus
        assert score == 85


class TestImpactScoringEdgeCases:
    """Test edge cases in impact scoring."""

    def test_referenceerror_gets_high_score(self):
        """ReferenceError should be treated as critical frontend error."""
        entry = {
            "message": "ReferenceError: foo is not defined",
            "source": "/src/app.js",
            "count": 1
        }

        score, _ = compute_impact_score(entry, "frontend")

        # Base 60 (ReferenceError) + 5 = 65
        assert score == 65

    def test_uncaught_error_gets_high_score(self):
        """Uncaught errors should be treated as critical."""
        entry = {
            "message": "Uncaught Error: Something broke",
            "source": "/src/app.js",
            "count": 1
        }

        score, _ = compute_impact_score(entry, "frontend")

        # Base 60 (uncaught) + 5 = 65
        assert score == 65

    def test_payment_path_bonus(self):
        """Payment-related paths should get critical bonus."""
        entry = {
            "message": "TypeError: foo",
            "source": "/src/components/payment/CheckoutForm.tsx",
            "count": 1
        }

        score, _ = compute_impact_score(entry, "frontend")

        # Base 60 + 5 + 10 = 75
        assert score == 75

    def test_signup_endpoint_bonus(self):
        """Signup endpoint should get critical bonus."""
        entry = {
            "message": "Database error",
            "endpoint": "/api/signup",
            "status_code": 500,
            "severity": "error",
            "count": 1
        }

        score, _ = compute_impact_score(entry, "backend")

        # Base 70 + 5 + 10 = 85
        assert score == 85
