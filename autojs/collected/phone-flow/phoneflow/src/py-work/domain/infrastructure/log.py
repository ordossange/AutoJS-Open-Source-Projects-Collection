"""infrastructure/log — 领域日志（直连 service.log，无脚本层）

业务层直接 log.info(module, msg, **ctx)。module 约定:
  PLANNING / EXECUTE / DIAGNOSE-DECISION（编排）/ EXPLORE / ACTION（命令层）
"""

import os
import sys

_PYW = os.path.dirname(os.path.dirname(os.path.dirname(os.path.abspath(__file__))))  # = src/py-work
if _PYW not in sys.path:
    sys.path.insert(0, _PYW)

try:
    from service import log as _svc_log
    _available = True
except Exception:
    _available = False


def _fmt(msg, ctx):
    if ctx:
        suffix = " " + " ".join(f"{k}={v}" for k, v in ctx.items())
        return f"{msg}{suffix}"
    return msg


def info(module, msg, **ctx):
    _svc_log.info(module, _fmt(msg, ctx)) if _available else print(f"[INFO] [{module}] {_fmt(msg, ctx)}")


def warn(module, msg, **ctx):
    _svc_log.warn(module, _fmt(msg, ctx)) if _available else print(f"[WARN] [{module}] {_fmt(msg, ctx)}")


def error(module, msg, **ctx):
    _svc_log.error(module, _fmt(msg, ctx)) if _available else print(f"[ERROR] [{module}] {_fmt(msg, ctx)}")


def debug(module, msg, **ctx):
    _svc_log.debug(module, _fmt(msg, ctx)) if _available else print(f"[DEBUG] [{module}] {_fmt(msg, ctx)}")


# 业务编排日志别名（对齐 cmd_log 语义）
def log_planning(msg, **ctx):
    info("PLANNING", msg, **ctx)


def log_execute(msg, **ctx):
    info("EXECUTE", msg, **ctx)


def log_decision(msg, **ctx):
    info("DIAGNOSE-DECISION", msg, **ctx)


# re-export（模块级 log_info 兼容）
log_info = info
log_warn = warn
log_error = error
