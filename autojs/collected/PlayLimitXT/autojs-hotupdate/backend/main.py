"""
PLXT - 版本控制服务端
FastAPI 实现
"""
from fastapi import FastAPI, HTTPException, Request, UploadFile, File, Form
from fastapi.middleware.cors import CORSMiddleware
from fastapi.staticfiles import StaticFiles
from fastapi.responses import FileResponse, JSONResponse
from typing import Optional
import time
import os
import hashlib
from database import init_database, get_connection, get_config
from models import VersionInfo, VersionResponse, AdminVersionUpdate, GenericResponse

# 脚本存储目录
SCRIPTS_DIR = os.path.join(os.path.dirname(__file__), "scripts")
if not os.path.exists(SCRIPTS_DIR):
    os.makedirs(SCRIPTS_DIR)

app = FastAPI(title="PLXT Version Control API", version="1.0.0")

# CORS 配置
app.add_middleware(
    CORSMiddleware,
    allow_origins=["*"],
    allow_credentials=True,
    allow_methods=["*"],
    allow_headers=["*"],
)

# 挂载静态文件
STATIC_DIR = os.path.join(os.path.dirname(__file__), "static")
if os.path.exists(STATIC_DIR):
    app.mount("/static", StaticFiles(directory=STATIC_DIR), name="static")

# ==================== 工具函数 ====================
def verify_admin(password: str) -> bool:
    """验证管理员密码"""
    config = get_config()
    return password == config.get('admin_password')

# ==================== 启动事件 ====================
@app.on_event("startup")
async def startup():
    init_database()
    print("Database initialized successfully")

# ==================== 版本控制 API ====================
@app.get("/api/version", response_model=VersionResponse)
async def get_version(client_version: Optional[str] = None):
    """获取版本信息"""
    with get_connection() as conn:
        cursor = conn.cursor()
        cursor.execute('''
            SELECT version, download_path, force_update
            FROM versions
            ORDER BY created_at DESC
            LIMIT 1
        ''')
        row = cursor.fetchone()
        if not row:
            return VersionResponse(success=False, data=None)
        return VersionResponse(
            success=True,
            data=VersionInfo(
                version=row['version'],
                download_path=row['download_path'],
                force_update=bool(row['force_update'])
            )
        )

@app.put("/api/admin/version", response_model=GenericResponse)
async def admin_update_version(password: str, data: AdminVersionUpdate):
    """更新版本信息（管理员）"""
    if not verify_admin(password):
        return GenericResponse(success=False, message="认证失败")
    with get_connection() as conn:
        cursor = conn.cursor()
        cursor.execute('''
            INSERT INTO versions (version, download_path, force_update)
            VALUES (?, ?, ?)
        ''', (data.version, data.download_path, 1 if data.force_update else 0))
        conn.commit()
        return GenericResponse(success=True, message="版本已更新")

# ==================== 脚本热更新 ====================
@app.get("/api/script/download/{filename}")
async def download_script(filename: str):
    """下载脚本文件"""
    if ".." in filename or "/" in filename or "\\" in filename:
        raise HTTPException(status_code=400, detail="无效的文件名")

    filepath = os.path.join(SCRIPTS_DIR, filename)
    if not os.path.exists(filepath):
        raise HTTPException(status_code=404, detail="文件不存在")

    return FileResponse(
        path=filepath,
        filename=filename,
        media_type="application/javascript"
    )

@app.post("/api/admin/script/upload")
async def admin_upload_script(
    file: UploadFile = File(...),
    password: str = Form(...),
    version: str = Form(...),
    force_update: bool = Form(False)
):
    """上传脚本文件（管理员）"""
    if not verify_admin(password):
        return JSONResponse({"success": False, "message": "认证失败"}, status_code=401)

    if not file.filename.endswith('.js'):
        return JSONResponse({"success": False, "message": "只支持 .js 文件"}, status_code=400)

    filename = f"main_v{version}.js"
    filepath = os.path.join(SCRIPTS_DIR, filename)

    try:
        with open(filepath, "wb") as buffer:
            content = await file.read()
            buffer.write(content)
    except Exception as e:
        return JSONResponse({"success": False, "message": f"文件保存失败: {str(e)}"}, status_code=500)

    file_size = os.path.getsize(filepath)
    with open(filepath, "rb") as f:
        file_md5 = hashlib.md5(f.read()).hexdigest()

    script_url = f"/api/script/download/{filename}"

    with get_connection() as conn:
        cursor = conn.cursor()
        cursor.execute('''
            INSERT INTO script_versions (version, script_url, script_size, script_md5, force_update)
            VALUES (?, ?, ?, ?, ?)
        ''', (version, script_url, file_size, file_md5, 1 if force_update else 0))
        conn.commit()

    return JSONResponse({
        "success": True,
        "message": "脚本上传成功",
        "data": {
            "version": version,
            "filename": filename,
            "size": file_size,
            "md5": file_md5,
            "url": script_url
        }
    })

@app.get("/api/admin/scripts")
async def admin_list_scripts(password: str):
    """列出所有已上传的脚本文件（管理员）"""
    if not verify_admin(password):
        return JSONResponse({"success": False, "data": []}, status_code=401)

    scripts = []
    if os.path.exists(SCRIPTS_DIR):
        for filename in os.listdir(SCRIPTS_DIR):
            if filename.endswith('.js'):
                filepath = os.path.join(SCRIPTS_DIR, filename)
                file_size = os.path.getsize(filepath)
                with open(filepath, "rb") as f:
                    file_md5 = hashlib.md5(f.read()).hexdigest()
                scripts.append({
                    "filename": filename,
                    "size": file_size,
                    "md5": file_md5,
                    "url": f"/api/script/download/{filename}"
                })

    return {"success": True, "data": scripts}

@app.delete("/api/admin/scripts/{filename}")
async def admin_delete_script(filename: str, password: str):
    """删除脚本文件（管理员）"""
    if not verify_admin(password):
        return JSONResponse({"success": False, "message": "认证失败"}, status_code=401)

    if ".." in filename or "/" in filename or "\\" in filename:
        return JSONResponse({"success": False, "message": "无效的文件名"}, status_code=400)

    filepath = os.path.join(SCRIPTS_DIR, filename)
    if not os.path.exists(filepath):
        return JSONResponse({"success": False, "message": "文件不存在"}, status_code=404)

    try:
        os.remove(filepath)
        return JSONResponse({"success": True, "message": "脚本文件已删除"})
    except Exception as e:
        return JSONResponse({"success": False, "message": f"删除失败: {str(e)}"}, status_code=500)

# ==================== 管理面板路由 ====================
@app.get("/admin")
async def admin_panel():
    """管理面板入口"""
    admin_path = os.path.join(STATIC_DIR, "admin.html")
    if os.path.exists(admin_path):
        return FileResponse(admin_path, media_type="text/html")
    return {"error": "Admin panel not found"}

# ==================== 健康检查 ====================
@app.get("/api/health")
async def health_check():
    """健康检查"""
    return {"status": "ok", "timestamp": time.time()}

if __name__ == "__main__":
    import uvicorn
    config = get_config()
    uvicorn.run(
        app,
        host=config.get('server_host', '0.0.0.0'),
        port=config.get('server_port', 8000)
    )
