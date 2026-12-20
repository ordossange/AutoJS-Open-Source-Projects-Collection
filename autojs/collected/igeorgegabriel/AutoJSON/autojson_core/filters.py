"""Error filtering logic for AutoJSON."""

import re
import logging
from typing import Optional

from .models import FrontendErrorInput, BackendErrorInput
from .utils import parse_domain_from_url

logger = logging.getLogger(__name__)


class ErrorFilter:
    """Applies filter rules to determine if errors should be kept."""

    def __init__(self, frontend_config: dict, backend_config: dict):
        """Initialize error filter with configuration.

        Args:
            frontend_config: Frontend filter rules
            backend_config: Backend filter rules
        """
        self.frontend_config = frontend_config
        self.backend_config = backend_config

        # Compile regex patterns for performance
        self._frontend_message_patterns = [
            re.compile(pattern) for pattern in frontend_config.get("message_blacklist_regex", [])
        ]
        self._backend_message_patterns = [
            re.compile(pattern) for pattern in backend_config.get("message_blacklist_regex", [])
        ]

    def should_keep_frontend_error(self, error: FrontendErrorInput) -> bool:
        """Determine if a frontend error should be kept.

        Rules (ALL must pass):
        1. URL domain is in whitelist
        2. Source file contains at least one whitelisted path substring
        3. Severity level is in allowed list
        4. Message does NOT match any blacklist regex

        Args:
            error: Frontend error input

        Returns:
            True if error should be kept, False otherwise
        """
        # Rule 1: Domain whitelist
        domain = parse_domain_from_url(error.url)
        domains_whitelist = self.frontend_config.get("domains_whitelist", [])
        if not any(allowed in domain for allowed in domains_whitelist):
            logger.debug(f"Frontend error dropped: domain '{domain}' not in whitelist")
            return False

        # Rule 2: Path whitelist (source file)
        if error.source:
            path_whitelist = self.frontend_config.get("path_whitelist_substrings", [])
            if path_whitelist and not any(substr in error.source for substr in path_whitelist):
                logger.debug(f"Frontend error dropped: source '{error.source}' not in path whitelist")
                return False

        # Rule 3: Severity level
        levels_allowed = self.frontend_config.get("levels_allowed", ["error"])
        if error.severity not in levels_allowed:
            logger.debug(f"Frontend error dropped: severity '{error.severity}' not allowed")
            return False

        # Rule 4: Message blacklist regex
        for pattern in self._frontend_message_patterns:
            if pattern.search(error.message):
                logger.debug(f"Frontend error dropped: message matches blacklist pattern")
                return False

        return True

    def should_keep_backend_error(self, error: BackendErrorInput) -> bool:
        """Determine if a backend error should be kept.

        Rules (ALL must pass):
        1. Status code >= threshold OR severity in {error, critical}
        2. Endpoint starts with at least one whitelisted prefix
        3. Endpoint does NOT start with any blacklisted prefix
        4. Stack trace contains at least one whitelisted module substring
        5. Message does NOT match any blacklist regex

        Args:
            error: Backend error input

        Returns:
            True if error should be kept, False otherwise
        """
        # Rule 1: Status code or severity
        status_min = self.backend_config.get("status_code_min", 500)
        if error.status_code < status_min and error.severity not in ["error", "critical"]:
            logger.debug(f"Backend error dropped: status {error.status_code}, severity '{error.severity}'")
            return False

        # Rule 2: Endpoint whitelist
        endpoint_whitelist = self.backend_config.get("endpoint_whitelist_prefixes", [])
        if endpoint_whitelist and not any(error.endpoint.startswith(prefix) for prefix in endpoint_whitelist):
            logger.debug(f"Backend error dropped: endpoint '{error.endpoint}' not in whitelist")
            return False

        # Rule 3: Endpoint blacklist
        endpoint_blacklist = self.backend_config.get("endpoint_blacklist_prefixes", [])
        if any(error.endpoint.startswith(prefix) for prefix in endpoint_blacklist):
            logger.debug(f"Backend error dropped: endpoint '{error.endpoint}' in blacklist")
            return False

        # Rule 4: Module whitelist (check stack trace)
        if error.stack:
            module_whitelist = self.backend_config.get("module_whitelist_substrings", [])
            if module_whitelist and not any(substr in error.stack for substr in module_whitelist):
                logger.debug(f"Backend error dropped: stack trace doesn't contain whitelisted modules")
                return False

        # Rule 5: Message blacklist regex
        for pattern in self._backend_message_patterns:
            if pattern.search(error.message):
                logger.debug(f"Backend error dropped: message matches blacklist pattern")
                return False

        return True
