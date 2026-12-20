# -*- coding: utf-8 -*-
"""PhoneFlow 开源网关 — 主入口
同时启动：WS 中继（管理端⇄设备端）+ HTTP 文件服务（upload-file/get-file）
"""
import asyncio, os, sys
from pathlib import Path

_BASE = Path(__file__).resolve().parent.parent
if str(_BASE) not in sys.path:
    sys.path.insert(0, str(_BASE))

from gateway.server import Gateway, GATEWAY_HOST, GATEWAY_PORT, run_gateway



async def main():
    gateway = Gateway()
    print(f"[gateway] ws 中继 on {GATEWAY_HOST}:{GATEWAY_PORT} (token: {gateway.token or 'NONE'})")
    # 文件上传下载走主 Web 服务(app.py /modeltest/upload-file, /modeltest/get-file)
    # 本网关仅提供 WS 中继(设备连接/命令下发/日志转发)
    await run_gateway(gateway)


def main_entry():
    try:
        asyncio.run(main())
    except KeyboardInterrupt:
        print("[gateway] stopped")


if __name__ == "__main__":
    main_entry()
