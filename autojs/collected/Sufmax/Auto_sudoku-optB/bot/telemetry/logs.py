"""Journalisation : fichier JSON (rotation), console lisible, transfert au dashboard."""

from __future__ import annotations

import json
import logging
import logging.handlers
import sys
import time
from typing import Any, Callable

from bot.config import Config

_RESERVED = set(vars(logging.LogRecord("", 0, "", 0, "", None, None)).keys()) | {"message", "asctime"}


def record_extra(record: logging.LogRecord) -> dict[str, Any]:
    return {k: v for k, v in vars(record).items() if k not in _RESERVED and not k.startswith("_")}


class JsonFormatter(logging.Formatter):
    def format(self, record: logging.LogRecord) -> str:
        payload: dict[str, Any] = {
            "ts": round(record.created, 3), "level": record.levelname, "logger": record.name,
            "msg": record.getMessage(),
        }
        extra = record_extra(record)
        if extra:
            payload["extra"] = extra
        if record.exc_info:
            payload["exc"] = self.formatException(record.exc_info)
        return json.dumps(payload, ensure_ascii=False, default=str)


class ConsoleFormatter(logging.Formatter):
    COLORS = {"DEBUG": "\033[90m", "INFO": "\033[0m", "WARNING": "\033[33m", "ERROR": "\033[31m", "CRITICAL": "\033[41m"}

    def format(self, record: logging.LogRecord) -> str:
        t = time.strftime("%H:%M:%S", time.localtime(record.created))
        color = self.COLORS.get(record.levelname, "") if sys.stderr.isatty() else ""
        reset = "\033[0m" if color else ""
        line = f"{t} {color}{record.levelname:<7}{reset} {record.name:<14} │ {record.getMessage()}"
        if record.exc_info:
            line += "\n" + self.formatException(record.exc_info)
        return line


class ForwardHandler(logging.Handler):
    """Transmet chaque entrée au dashboard (non bloquant)."""

    def __init__(self, sink: Callable[[dict[str, Any]], None], level: int) -> None:
        super().__init__(level)
        self.sink = sink

    def emit(self, record: logging.LogRecord) -> None:
        try:
            self.sink({"level": record.levelname, "logger": record.name, "msg": record.getMessage(),
                       "ts": record.created, "extra": record_extra(record)})
        except Exception:  # un échec de télémétrie ne doit jamais casser le bot
            self.handleError(record)


def setup_logging(cfg: Config, forward: Callable[[dict[str, Any]], None] | None = None) -> None:
    root = logging.getLogger()
    for h in list(root.handlers):
        root.removeHandler(h)
    level = getattr(logging, cfg.s("logging.level").upper(), logging.INFO)
    root.setLevel(logging.DEBUG)
    console = logging.StreamHandler(sys.stderr)
    console.setLevel(level)
    console.setFormatter(ConsoleFormatter())
    root.addHandler(console)
    path = cfg.resolve_path(cfg.s("logging.json_file"))
    path.parent.mkdir(parents=True, exist_ok=True)
    fileh = logging.handlers.RotatingFileHandler(path, maxBytes=cfg.i("logging.max_file_mb") * 1024 * 1024,
                                                 backupCount=cfg.i("logging.backups"), encoding="utf-8")
    fileh.setLevel(logging.DEBUG)
    fileh.setFormatter(JsonFormatter())
    root.addHandler(fileh)
    if forward is not None:
        flevel = getattr(logging, cfg.s("dashboard.log_level").upper(), logging.INFO)
        root.addHandler(ForwardHandler(forward, flevel))
    for noisy in ("httpx", "httpcore", "websockets"):
        logging.getLogger(noisy).setLevel(logging.WARNING)


def set_console_level(cfg: Config) -> None:
    level = getattr(logging, cfg.s("logging.level").upper(), logging.INFO)
    for h in logging.getLogger().handlers:
        if isinstance(h, logging.StreamHandler) and not isinstance(h, logging.FileHandler):
            h.setLevel(level)
