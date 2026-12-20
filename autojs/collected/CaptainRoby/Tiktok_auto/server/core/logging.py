import logging
import os


def _env_bool(name: str, default: bool) -> bool:
    raw = os.getenv(name)
    if raw is None:
        return default
    return raw.strip().lower() in {"1", "true", "yes", "on"}


def _env_log_level(name: str, default: str = "INFO") -> int:
    raw = os.getenv(name, default).strip().upper()
    return getattr(logging, raw, logging.INFO)


def configure_app_logging():
    """Ensure project loggers keep INFO-level visibility across launch modes."""
    level = _env_log_level("APP_LOG_LEVEL", "INFO")
    root = logging.getLogger()
    root.setLevel(level)
    if not root.handlers:
        handler = logging.StreamHandler()
        handler.setFormatter(logging.Formatter("%(asctime)s %(levelname)s:%(name)s:%(message)s"))
        root.addHandler(handler)

    for name in (
        "server",
        "server.main",
        "server.api",
        "server.agent",
        "server.vision",
        "server.core.frame_stream",
    ):
        lg = logging.getLogger(name)
        lg.setLevel(level)
        lg.propagate = True


class _AccessPathSuppressFilter(logging.Filter):
    def __init__(self, paths: list[str]):
        super().__init__()
        self.paths = tuple(paths)

    def filter(self, record: logging.LogRecord) -> bool:
        msg = record.getMessage()
        for path in self.paths:
            if path and path in msg:
                return False
        return True


_INSTALLED = False


def install_access_log_filter():
    global _INSTALLED
    if _INSTALLED:
        return

    if not _env_bool("ACCESS_LOG_FILTER_ENABLED", True):
        return

    raw = os.getenv("ACCESS_LOG_SILENT_PATHS", "/status,/screenshot,/leads,/ws/live-feed")
    paths = [p.strip() for p in raw.split(",") if p.strip()]
    if not paths:
        return

    logging.getLogger("uvicorn.access").addFilter(_AccessPathSuppressFilter(paths))
    _INSTALLED = True
