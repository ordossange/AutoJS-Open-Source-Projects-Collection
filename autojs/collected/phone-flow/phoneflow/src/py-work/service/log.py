"""
PhoneFlow Service 日志 — 统一日志，按日切分
"""
import sys, os, time, logging
from pathlib import Path
from . import config


def _get_logger():
    """获取或创建按日切分的 logger"""
    logger = logging.getLogger("phoneflow_service")
    if logger.handlers:
        return logger

    logger.setLevel(config.LOG_LEVEL)
    config.LOG_DIR.mkdir(parents=True, exist_ok=True)

    # 按日切分的文件 handler
    from logging.handlers import TimedRotatingFileHandler
    fh = TimedRotatingFileHandler(
        filename=config.LOG_DIR / config.LOG_FILE,
        when="midnight",
        interval=1,
        backupCount=config.LOG_DAYS_KEEP,
        encoding="utf-8",
    )
    fmt = logging.Formatter("[%(asctime)s] [%(levelname)s] [%(name)s] %(message)s", datefmt="%Y-%m-%d %H:%M:%S")
    fh.setFormatter(fmt)
    logger.addHandler(fh)

    # 控制台辅助输出走 stderr(避免污染调用方 stdout 的 JSON 契约, 主日志已写 service.log 文件)
    ch = logging.StreamHandler(sys.stderr)
    ch.setFormatter(fmt)
    logger.addHandler(ch)

    return logger


def _log(level, module, msg):
    _get_logger().log(level, "[%s] %s", module, msg)


def info(module, msg):
    _log(logging.INFO, module, msg)


def warn(module, msg):
    _log(logging.WARN, module, msg)


def error(module, msg):
    _log(logging.ERROR, module, msg)


def debug(module, msg):
    _log(logging.DEBUG, module, msg)
