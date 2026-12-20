# -*- coding: utf-8 -*-
"""网关文件服务：设备截图/文件上传下载（本地磁盘）"""
import os, time, uuid
from aiohttp import web

# 默认存储目录（可 .env 配置）
FILE_DIR = os.environ.get("PHONEFLOW_GATEWAY_FILE_DIR",
                          os.path.join(os.path.dirname(os.path.abspath(__file__)), "files"))


def _ensure_dir():
    os.makedirs(FILE_DIR, exist_ok=True)


async def handle_upload(request):
    """POST /upload-file  multipart: fileName + file  → {data:{filePath}}"""
    _ensure_dir()
    data = b""
    filename = ""
    try:
        reader = await request.multipart()
        while True:
            field = await reader.next()
            if field is None:
                break
            if field.name == "fileName":
                filename = (await field.read()).decode()
            elif field.name == "file":
                data = await field.read()
    except Exception as e:
        return web.json_response({"error": str(e), "ok": False}, status=500)
    if not data:
        return web.json_response({"error": "empty file", "ok": False}, status=400)
    ext = os.path.splitext(filename)[1] if filename else ".bin"
    fname = f"{int(time.time())}_{uuid.uuid4().hex[:8]}{ext}"
    path = os.path.join(FILE_DIR, fname)
    with open(path, "wb") as f:
        f.write(data)
    return web.json_response({"data": {"filePath": path, "ok": True}})


async def handle_get_file(request):
    """GET /get-file?filePath=xxx  → 文件内容"""
    fp = request.query.get("filePath", "")
    if not fp or not os.path.isfile(fp):
        return web.json_response({"error": "not found", "ok": False}, status=404)
    return web.FileResponse(fp)


def build_app():
    app = web.Application()
    app.router.add_post("/upload-file", handle_upload)
    app.router.add_get("/get-file", handle_get_file)
    # 兼容原路径前缀 /modeltest/
    app.router.add_post("/modeltest/upload-file", handle_upload)
    app.router.add_get("/modeltest/get-file", handle_get_file)
    return app
