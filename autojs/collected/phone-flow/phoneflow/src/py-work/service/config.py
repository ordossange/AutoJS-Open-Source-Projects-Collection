"""
PhoneFlow Service 配置
"""
import os, sys
from pathlib import Path

_SRC = Path(__file__).resolve().parent.parent.parent  # = src/
_PYW = Path(__file__).resolve().parent.parent            # = src/py-work/
for _p in [str(_SRC), str(_PYW)]:
    if _p not in sys.path:
        sys.path.insert(0, _p)
try:
    from config import settings
except Exception:
    settings = None

BASE = Path(__file__).resolve().parent.parent.parent.parent  # = 项目根

# 日志（全部 logs/ 下）
LOG_DIR = BASE / "logs"
LOG_LEVEL = "INFO"
LOG_DAYS_KEEP = 30
LOG_FILE = "service.log"

# 服务开关
ENABLE_WEB = True
ENABLE_WS_WATCH = True
ENABLE_DEVICE_MONITOR = True
# Python 开源网关（start.sh --gateway 启用，环境变量注入）
ENABLE_PY_GATEWAY = True  # Python 开源网关：基础设施，始终启动，谁用谁用

# 设备监控轮询间隔（秒）—— 在线检测
DEVICE_MONITOR_INTERVAL = 1

WEB_PORT = int(os.environ.get("PHONEFLOW_WEB_PORT", "5000"))
WS_URL = settings.WS_URL if settings else os.environ.get("PHONEFLOW_WS_URL", "ws://127.0.0.1:8889")
DB_PATH = BASE / "data" / "phoneflow.db"
