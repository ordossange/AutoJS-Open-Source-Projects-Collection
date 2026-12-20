"""PhoneFlow 基础设施脚本统一引导（bootstrap）

每个 infrastructure/ 下脚本的开头引入本模块，统一收敛「路径定位 + 日志 + 配置」：

    import os, sys
    sys.path.insert(0, os.path.dirname(os.path.dirname(os.path.abspath(__file__))))
    from bootstrap import PROJECT_ROOT, INFRA_DIR, infra_script, log_info, log_warn, log_error, settings

提供：
  1. PROJECT_ROOT   项目根绝对路径（环境变量 PHONEFLOW_PROJECT_DIR 优先 → 向上找 pyproject.toml）
  2. INFRA_DIR      src/py-work/scripte 绝对路径(命令层)
  3. infra_script   跨脚本路径 helper：infra_script("device", "cmd_action.py") → 绝对路径
  4. log_info/...   业务日志（util_log，内部含 src.service 兜底 print）
  5. settings       统一配置（from config import settings，import 时自动 load env/.env.{mode}）
"""
import os
import sys

# ── 1. 命令层目录（本文件 = src/py-work/scripte/bootstrap.py）──
INFRA_DIR = os.path.dirname(os.path.abspath(__file__))  # = src/py-work/scripte/


def _find_project_root():
    """定位项目根：环境变量优先 → 向上找 pyproject.toml → 候选路径兜底。"""
    env = os.environ.get("PHONEFLOW_PROJECT_DIR")
    if env and os.path.exists(env):
        return env
    p = INFRA_DIR
    for _ in range(10):
        if os.path.exists(os.path.join(p, "pyproject.toml")):
            return p
        p = os.path.dirname(p)
    for cand in [os.path.expanduser("~/phoneflow")]:
        if os.path.exists(cand):
            return cand
    return os.path.expanduser("~")


PROJECT_ROOT = _find_project_root()


def infra_script(sub, name):
    """返回 src/py-work/scripte/<sub>/<name> 的绝对路径（跨脚本调用用）。"""
    return os.path.join(INFRA_DIR, sub, name)


# ── 2. 日志（util_log 无第三方依赖，安全引入）──
_LOG_DIR = os.path.join(INFRA_DIR, "log")
if _LOG_DIR not in sys.path:
    sys.path.insert(0, _LOG_DIR)
from util_log import log_info, log_warn, log_error  # noqa: E402

# ── 3. 配置 ──
if PROJECT_ROOT and PROJECT_ROOT not in sys.path:
    sys.path.insert(0, PROJECT_ROOT)
try:
    # config 在 src/config/, service 在 src/py-work/service/
    _PYW = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))  # = src/py-work/
    _SRC = os.path.join(PROJECT_ROOT, 'src')
    for _p in [PROJECT_ROOT, _PYW, _SRC]:
        if _p not in sys.path:
            sys.path.insert(0, _p)
    from config import settings  # noqa: E402
except Exception:
    settings = None
