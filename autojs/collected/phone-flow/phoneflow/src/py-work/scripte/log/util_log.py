"""共享业务日志工具 — 执行层脚本统一写 service.log

用法（任意执行层脚本）:
    sys.path.insert(0, os.path.dirname(os.path.dirname(os.path.abspath(__file__))))  # 到 scripts/ 父
    from util_log import log_info, log_warn, log_error

    log_info("NAV", "导航规划 device=58 从home到novel", device_id="58")
    log_warn("NAV", "导航假阴性，等待重试")

说明:
  - 复用 src/service/log.py 的 service.log（按日切分）
  - module 用业务模块名（如 NAV/ACTION/META/BO），方便 service.log 里按模块过滤
  - 若 src.service 不可用（独立运行/无项目上下文），兜底 print 到 stdout，不崩溃
"""
import os, sys, logging

def _project_root():
    """从本文件所在目录向上找项目根（pyproject.toml 或 src/service 存在）"""
    _p = os.path.dirname(os.path.abspath(__file__))
    for _ in range(8):
        if os.path.exists(os.path.join(_p, "pyproject.toml")) or os.path.exists(os.path.join(_p, "src", "service", "log.py")):
            return _p
        _p = os.path.dirname(_p)
    return None

_root = _project_root()
if _root and _root not in sys.path:
    sys.path.insert(0, _root)
_pyw = os.path.dirname(os.path.dirname(os.path.dirname(os.path.abspath(__file__))))
if _pyw not in sys.path:
    sys.path.insert(0, _pyw)

try:
    from service import log as _svc_log
    _svc_available = True
except Exception:
    _svc_available = False

def log_info(module, msg, **ctx):
    """写 INFO 日志。ctx 为附加键值，如 device_id/session_id。svc_log 会自动带 [module] 前缀。"""
    line = _append_ctx(msg, ctx)
    if _svc_available:
        _svc_log.info(module, line)
    else:
        print(f"[INFO] [{module}] {line}")

def log_warn(module, msg, **ctx):
    line = _append_ctx(msg, ctx)
    if _svc_available:
        _svc_log.warn(module, line)
    else:
        print(f"[WARN] [{module}] {line}")

def log_error(module, msg, **ctx):
    line = _append_ctx(msg, ctx)
    if _svc_available:
        _svc_log.error(module, line)
    else:
        print(f"[ERROR] [{module}] {line}")

def _append_ctx(msg, ctx):
    if ctx:
        kv = " ".join(f"{k}={v}" for k, v in ctx.items())
        return f"{msg} {kv}"
    return msg
