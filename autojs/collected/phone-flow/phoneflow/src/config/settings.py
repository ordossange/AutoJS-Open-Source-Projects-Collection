# -*- coding: utf-8 -*-
"""PhoneFlow 统一配置 — import 时自动加载 env/.env.{mode}，不硬编码私有地址。"""
import os
from pathlib import Path

BASE_DIR = Path(__file__).resolve().parent.parent.parent
ENV_DIR = BASE_DIR / "env"


def _strip_inline_comment(line):
    """剥离行内注释：'#' 且在引号外才视为注释起始。处理 'xxx"  # 注释' 这类。"""
    in_single = in_double = False
    for i, ch in enumerate(line):
        if ch == "'" and not in_double:
            in_single = not in_single
        elif ch == '"' and not in_single:
            in_double = not in_double
        elif ch == "#" and not in_single and not in_double:
            return line[:i]
    return line


def _parse_env(content):
    for line in content.splitlines():
        line = line.strip()
        if not line or line.startswith("#") or "=" not in line:
            continue
        line = line.lstrip("export ")
        line = _strip_inline_comment(line)
        k, _, v = line.partition("=")
        k = k.strip()
        v = os.path.expandvars(v.strip().strip(chr(34)).strip(chr(39)))
        if k:
            os.environ.setdefault(k, v)


def _detect_mode():
    return os.environ.get("PHONEFLOW_MODE", "dev")


def load_dotenv(mode=None):
    mode = mode or _detect_mode()
    f = ENV_DIR / (".env." + mode)
    if f.exists():
        _parse_env(f.read_text(encoding="utf-8"))
    fb = ENV_DIR / ".env"
    if fb.exists():
        _parse_env(fb.read_text(encoding="utf-8"))


load_dotenv()

# 网关配置（默认本地占位；生产通过 .env 注入）
WS_URL = os.environ.get("PHONEFLOW_WS_URL", "ws://127.0.0.1:8889")
WS_TOKEN = os.environ.get("PHONEFLOW_WS_TOKEN", "")
FILE_HOST = os.environ.get("PHONEFLOW_FILE_HOST", "http://127.0.0.1:8889")  # 文件传输地址(截图上传/拉图,设备端执行须公网可达); 默认本地网关,生产通过.env覆盖


def get_file_url(path):
    return FILE_HOST + "/modeltest/get-file?filePath=" + path


def upload_url():
    return FILE_HOST + "/modeltest/upload-file"


# 模型配置（PydanticAI 引擎，OpenAI 兼容）
MODEL = os.environ.get("PHONEFLOW_MODEL", "deepseek-chat")
MODEL_API_KEY = os.environ.get("DEEPSEEK_API_KEY", "")
MODEL_BASE_URL = os.environ.get("MODEL_BASE_URL", "https://api.deepseek.com/v1")

