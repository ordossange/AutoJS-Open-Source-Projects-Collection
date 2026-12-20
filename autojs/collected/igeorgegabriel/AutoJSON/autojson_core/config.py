"""Configuration loader for AutoJSON filter settings."""

import json
import logging
from pathlib import Path
from typing import Any, Optional

logger = logging.getLogger(__name__)


class FilterConfig:
    """Manages loading and accessing filter configuration."""

    DEFAULT_CONFIG = {
        "frontend": {
            "domains_whitelist": ["localhost:3000"],
            "path_whitelist_substrings": ["/src/", "/app/", "/components/"],
            "levels_allowed": ["error"],
            "message_blacklist_regex": [
                ".*favicon\\.ico.*",
                ".*ResizeObserver.*",
                ".*ERR_BLOCKED_BY_CLIENT.*",
                ".*chrome-extension://.*"
            ]
        },
        "backend": {
            "status_code_min": 500,
            "endpoint_whitelist_prefixes": ["/api/"],
            "endpoint_blacklist_prefixes": ["/health", "/metrics"],
            "module_whitelist_substrings": ["app.", "src.", "myproject."],
            "message_blacklist_regex": [
                ".*ConnectionResetError.*",
                ".*ClientDisconnected.*"
            ]
        }
    }

    def __init__(self, config_path: Optional[Path] = None):
        """Initialize filter config.

        Args:
            config_path: Path to .autojson_filters.json. Defaults to current working directory.
        """
        if config_path is None:
            config_path = Path.cwd() / ".autojson_filters.json"

        self.config_path = config_path
        self.config = self._load_config()

    def _load_config(self) -> dict[str, Any]:
        """Load filter config from file or use defaults.

        Returns:
            Configuration dictionary
        """
        if not self.config_path.exists():
            logger.warning(
                f"Config file not found at {self.config_path}. Using default config. "
                "Most errors will be dropped."
            )
            return self.DEFAULT_CONFIG.copy()

        try:
            with open(self.config_path, "r", encoding="utf-8") as f:
                config = json.load(f)
                logger.info(f"Loaded filter config from {self.config_path}")
                return config
        except Exception as e:
            logger.error(f"Failed to load config from {self.config_path}: {e}")
            logger.warning("Falling back to default config")
            return self.DEFAULT_CONFIG.copy()

    def get_frontend_config(self) -> dict[str, Any]:
        """Get frontend filter configuration."""
        return self.config.get("frontend", {})

    def get_backend_config(self) -> dict[str, Any]:
        """Get backend filter configuration."""
        return self.config.get("backend", {})

    def reload(self) -> None:
        """Reload configuration from file."""
        self.config = self._load_config()
