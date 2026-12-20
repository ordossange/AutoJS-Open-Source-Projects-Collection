"""
PhoneFlow Web — 接入层HTTP服务
"""
import os, sys, subprocess, re, json, time, logging, queue, secrets
from pathlib import Path
from flask import Flask, request, jsonify, send_file, Response, stream_with_context, session
from web.api_response import ok, err, CODE_PARAM, CODE_NOT_FOUND, CODE_BUSY, CODE_AUTH, CODE_BIZ_FAIL, CODE_INTERNAL
import pathlib as _pl
_ROOT = _pl.Path(__file__).resolve().parent.parent.parent
_PYW = _pl.Path(__file__).resolve().parent.parent
if str(_ROOT) not in sys.path: sys.path.insert(0, str(_ROOT))
if str(_PYW) not in sys.path: sys.path.insert(0, str(_PYW))

app = Flask(__name__)
# 使用服务统一日志（作为线程运行时）
try:
    from service import log as svc_log
    _log = lambda level, msg: getattr(svc_log, level.lower())("WEB", msg)
except:
    _log = lambda level, msg: print(f"[WEB] [{level.upper()}] {msg}")
log = logging.getLogger(__name__)
log.setLevel(logging.INFO)
log.addHandler(logging.StreamHandler(sys.stdout))

def _log_api(level, endpoint, device_id, msg, extra=""):
    """统一 API 日志格式"""
    _log(level, f"{endpoint} | device={device_id} | {msg}{' | '+extra if extra else ''}")

BASE_DIR = Path(__file__).parent.parent.parent.parent
if str(BASE_DIR) not in sys.path: sys.path.insert(0, str(BASE_DIR))
from config import settings


# ─── 权限系统：session 密钥 + 登录守卫（2026-08-30）───
def _secret_key():
    """session 签名密钥：env PHONEFLOW_SECRET_KEY 优先；否则持久化 data/secret_key（gitignore）；否则进程随机"""
    k = os.environ.get("PHONEFLOW_SECRET_KEY", "").strip()
    if k:
        return k
    f = Path(BASE_DIR) / "data" / "secret_key"
    try:
        if f.exists():
            v = f.read_text().strip()
            if v:
                return v
        v = secrets.token_hex(32)
        f.parent.mkdir(parents=True, exist_ok=True)
        f.write_text(v)
        return v
    except Exception:
        return secrets.token_hex(32)


app.secret_key = _secret_key()

# 免登录白名单前缀（登录/设备文件通道/静态——SPA 登录页本身需可加载，登录态由前端路由守卫判定）
_AUTH_PUBLIC_PREFIXES = ("/api/auth/login", "/modeltest/", "/upload-file", "/get-file", "/favicon.ico")


def _unauthorized(msg="未登录或登录已过期"):
    resp = jsonify({"code": CODE_AUTH, "message": msg, "data": None})
    resp.status_code = 401
    return _apply_cors(resp, request.headers.get("Origin", ""))


@app.before_request
def _auth_guard():
    """保护全部 /api/*（放行 OPTIONS + 登录 + 设备文件通道）"""
    if request.method == "OPTIONS":
        return None
    path = request.path
    if not path.startswith("/api/"):
        return None  # 页面/静态/文件服务不拦（SPA 在 /login 处理登录）
    for p in _AUTH_PUBLIC_PREFIXES:
        if path.startswith(p):
            return None
    if not session.get("uid"):
        return _unauthorized()
    return None


# ── 认证 / 用户管理路由 ──

@app.route("/api/auth/login", methods=["POST"])
def api_auth_login():
    """登录 → 写 session cookie"""
    data = request.get_json() or {}
    username = (data.get("username") or "").strip()
    password = data.get("password") or ""
    if not username or not password:
        return err(CODE_PARAM, "缺少用户名或密码")
    try:
        from domain.infrastructure.db import auth_repo
        from werkzeug.security import check_password_hash
    except ImportError:
        return err(CODE_INTERNAL, "认证组件不可用")
    user = auth_repo.get_user_by_username(username)
    if not user or not check_password_hash(user.get("password_hash") or "", password):
        return err(CODE_AUTH, "用户名或密码错误")
    session.clear()
    session["uid"] = user["id"]
    session["username"] = username
    _log_api("INFO", "/api/auth/login", "-", f"登录成功 user={username}")
    return ok({"username": username, "user_id": user["id"]})


@app.route("/api/auth/logout", methods=["POST"])
def api_auth_logout():
    session.clear()
    return ok({"logged_out": True})


@app.route("/api/auth/me")
def api_auth_me():
    uid = session.get("uid")
    if not uid:
        return _unauthorized()
    return ok({"username": session.get("username", ""), "user_id": uid})


@app.route("/api/users")
def api_users_list():
    from domain.infrastructure.db import auth_repo
    return ok({"users": auth_repo.list_users()})


@app.route("/api/users", methods=["POST"])
def api_users_create():
    data = request.get_json() or {}
    username = (data.get("username") or "").strip()
    password = data.get("password") or ""
    if not username or not password or len(password) < 6:
        return err(CODE_PARAM, "用户名必填，密码至少 6 位")
    try:
        from domain.infrastructure.db import auth_repo
        from werkzeug.security import generate_password_hash
        uid = auth_repo.create_user(username, generate_password_hash(password))
    except ValueError as e:
        return err(CODE_PARAM, str(e))
    _log_api("INFO", "/api/users", "-", f"新建账号 user={username}")
    return ok({"user_id": uid, "username": username})


@app.route("/api/users/<int:user_id>/password", methods=["PUT"])
def api_users_reset_password(user_id):
    data = request.get_json() or {}
    password = data.get("password") or ""
    if not password or len(password) < 6:
        return err(CODE_PARAM, "新密码至少 6 位")
    try:
        from domain.infrastructure.db import auth_repo
        from werkzeug.security import generate_password_hash
    except ImportError:
        return err(CODE_INTERNAL, "认证组件不可用")
    if not auth_repo.update_user_password(user_id, generate_password_hash(password)):
        return err(CODE_NOT_FOUND, "用户不存在")
    _log_api("INFO", f"/api/users/{user_id}/password", "-", "重置密码")
    return ok({"updated": True})


@app.route("/api/users/<int:user_id>", methods=["DELETE"])
def api_users_delete(user_id):
    if user_id == session.get("uid"):
        return err(CODE_PARAM, "不能删除当前登录账号")
    try:
        from domain.infrastructure.db import auth_repo
    except ImportError:
        return err(CODE_INTERNAL, "认证组件不可用")
    if auth_repo.count_users() <= 1:
        return err(CODE_PARAM, "至少保留一个账号")
    if not auth_repo.delete_user(user_id):
        return err(CODE_NOT_FOUND, "用户不存在")
    _log_api("INFO", f"/api/users/{user_id}", "-", "删除账号")
    return ok({"deleted": True})

# ─── 路由 ───
# AntD 前端托管：web-ui/dist 已构建 → 服务 SPA（未构建则 404，需 npm run build 或 Docker）


def _spa_index_file():
    return str(BASE_DIR / "web-ui" / "dist" / "index.html")


@app.route("/")
def index():
    return send_file(_spa_index_file())


@app.route("/explore")
def explore():
    """AI探索页：AntD dist 构建产物"""
    return send_file(_spa_index_file())


@app.route("/<path:path>")
def _spa_fallback(path=""):
    """SPA fallback：AntD 前端子路由（/execute /apps /devices 等）。dist 缺失 → 404。
    具体 /api/* /modeltest/* 等显式路由优先级更高，不会被此兜底命中。"""
    _f = BASE_DIR / "web-ui" / "dist" / path
    if _f.is_file():
        return send_file(str(_f))
    return send_file(_spa_index_file())

@app.route("/api/meta-tree")
def api_meta_tree():
    """返回 App 元信息树：App → 页面L1(含功能L2) + 弹窗。供探索页中间列展示"""
    import sqlite3 as _sql
    app_id = (request.args.get("app") or "").strip()
    if not app_id:
        return err(CODE_PARAM, "缺少 app 参数")
    t1 = time.time()
    try:
        conn = _sql.connect(os.environ.get("PHONEFLOW_DB_PATH", str(BASE_DIR / "data" / "phoneflow.db")))
        conn.row_factory = _sql.Row
        app_row = conn.execute("SELECT * FROM meta_app WHERE app_id=?", (app_id,)).fetchone()
        pages = conn.execute("SELECT * FROM meta_page WHERE app_id=? ORDER BY l1_name", (app_id,)).fetchall()
        funs = conn.execute("SELECT * FROM meta_fun WHERE app_id=? ORDER BY fun_id", (app_id,)).fetchall()
        popup_rows = conn.execute("SELECT * FROM meta_popup WHERE app_id=? ORDER BY popup_id", (app_id,)).fetchall()
        conn.close()
        if not app_row:
            return err(CODE_NOT_FOUND, f"App {app_id} 无元信息")
        app = {
            "app_id": app_row["app_id"], "l1_name": app_row["l1_name"],
            "l2_package": app_row["l2_package"], "explore_status": app_row["l2_explore_status"],
        }
        fun_by_page = {}
        app_funs = []
        for f in funs:
            item = {
                "fun_id": f["fun_id"], "l1_name": f["l1_name"],
                "fun_type": f["fun_type"], "action": f["l2_action"],
                "target_page": f["l2_target_page"],
                "test_status": f["l2_explore_status"],
            }
            if f["page_id"] in ("__app__", "__popup__"):
                # App级功能 / 弹窗级功能：单独归入 App 节点，不进页面树
                app_funs.append(item)
            else:
                fun_by_page.setdefault(f["page_id"], []).append(item)
        pages_out = []
        for p2 in pages:
            pages_out.append({
                "page_id": p2["page_id"], "l1_name": p2["l1_name"],
                "description": p2["l1_description"], "verified": p2["l2_explore_status"],
                "funs": fun_by_page.get(p2["page_id"], []),
            })
        popups = [{"popup_id": r["popup_id"], "name": r["name"], "scope_type": r["scope_type"],
                   "trigger_fun_id": r["trigger_fun_id"], "description": r["description"]} for r in popup_rows]
        _log_api("INFO", "/api/meta-tree", "-", f"App={app_id} 页面{len(pages_out)} 功能{len(funs)} 弹窗{len(popups)}", f"耗时={time.time()-t1:.2f}s")
        return ok({"app": app, "pages": pages_out, "popups": popups, "app_funs": app_funs})
    except Exception as e:
        _log_api("ERROR", "/api/meta-tree", "-", str(e)[:80])
        return err(CODE_INTERNAL, str(e))


@app.route("/api/apps")
def api_apps():
    """返回已探索的 App 列表（供元信息选择下拉框）"""
    import sqlite3 as _sql
    try:
        conn = _sql.connect(os.environ.get("PHONEFLOW_DB_PATH", str(BASE_DIR / "data" / "phoneflow.db")))
        conn.row_factory = _sql.Row
        rows = conn.execute("SELECT app_id, l1_name, l2_package, l2_explore_status FROM meta_app ORDER BY app_id").fetchall()
        conn.close()
        apps = [{"app_id": r["app_id"], "l1_name": r["l1_name"], "l2_package": r["l2_package"],
                 "explore_status": r["l2_explore_status"]} for r in rows]
        return ok({"apps": apps})
    except Exception as e:
        _log_api("ERROR", "/api/apps", "-", str(e)[:80])
        return err(CODE_INTERNAL, str(e))


@app.route("/api/devices")
def api_devices():
    """返回设备列表（从 device_info 表 + 锁状态）"""
    t1 = time.time()
    try:
        import sqlite3 as _sql
        from domain.infrastructure import device as _dev
        _conn = _sql.connect(os.environ.get("PHONEFLOW_DB_PATH", str(BASE_DIR / "data" / "phoneflow.db")))
        _conn.row_factory = _sql.Row
        _rows = _conn.execute("SELECT device_id, state FROM device_info ORDER BY device_id").fetchall()
        _conn.close()
        devices = []
        for r in _rows:
            dev = {"id": r["device_id"], "device_id": r["device_id"], "name": r["device_id"],
                   "state": r["state"], "online": r["state"] == "online"}
            try:
                dev["lock"] = _dev.get_lock_status(r["device_id"])
            except Exception:
                dev["lock"] = {"locked": False}
            devices.append(dev)
        online = sum(1 for d in devices if d["online"])
        _log_api("INFO", "/api/devices", "-", f"{len(devices)}台设备, {online}台在线", f"耗时={time.time()-t1:.2f}s")
        return ok(devices)
    except Exception as e:
        _log_api("ERROR", "/api/devices", "-", str(e)[:80])
        return err(CODE_INTERNAL, str(e))


@app.route("/api/devices/<device_id>/unlock", methods=["POST"])
def api_device_force_unlock(device_id):
    """强制释放设备锁（管理级，无视 owner）。设备被遗留 session 锁死时的兜底。"""
    try:
        from domain.infrastructure import device as _dev
        n = _dev.force_unlock(device_id)
        _log_api("INFO", f"/api/devices/{device_id}/unlock", device_id, f"强制释放 {n} 个锁")
        return ok({"released": n})
    except Exception as e:
        _log_api("ERROR", f"/api/devices/{device_id}/unlock", device_id, str(e)[:80])
        return err(CODE_INTERNAL, str(e))

# ── 引擎：Python 领域编排（ChatService 意图路由 + 异步任务分派）──


def _engine_chat(payload):
    """调对话引擎，返回结构化回复（按意图类型分流）
    business_goal 走 TaskManager 异步执行（事件推送进度），非执行意图 LLM 对话。
    返回: {type:'text', content} | {type:'task', task_id, goal, session_id}
    """
    msg = payload.get("message", "")
    sid = payload.get("session_id", "")
    d = payload.get("device_id", "")
    app_id = payload.get("app_id", "")
    mode = payload.get("mode", "execute")

    from domain.application.chat_service import get_chat_service
    r = get_chat_service().handle(msg, mode=mode, device_id=d, app_id=app_id, session_id=sid)
    r["session_id"] = sid or r.get("session_id", "")
    return r


# ── ：任务化 API（Web 表单交互，前端提交/查询/中止任务 + session 锁 + 业务 WS）──

def _get_task_manager():
    from domain.application.task_manager import get_task_manager
    return get_task_manager()


@app.route("/api/sessions", methods=["POST"])
def api_create_session():
    """建设备会话（session=设备会话，前端打开页面/选设备时调用）
    绑定当前登录用户（uid）：同用户+设备已锁会话复用（幂等），否则新建。"""
    data = request.get_json() or {}
    device_id = (data.get("device_id") or "").strip()
    if not device_id:
        return err(CODE_PARAM, "缺少 device_id")
    try:
        from domain.entities.process.session import Session
        uid = str(session.get("uid") or "")
        s = Session.get_or_create(uid, device_id) if uid else Session.create(device_id)
        _log_api("INFO", "/api/sessions", device_id, "建/复用会话", f"sid={s.session_id}")
        return ok({"session_id": s.session_id})
    except Exception as e:
        _log_api("ERROR", "/api/sessions", device_id, str(e)[:80])
        return err(CODE_INTERNAL, str(e))


@app.route("/api/sessions/<session_id>/lock", methods=["POST"])
def api_session_lock(session_id):
    """获取设备锁（自动获取；device_busy 明确汇报占用者/到期）"""
    data = request.get_json() or {}
    device_id = (data.get("device_id") or "").strip()
    if not device_id:
        return err(CODE_PARAM, "缺少 device_id")
    try:
        from domain.entities.process.session import Session
        session = Session(session_id)
        gate = session.lock(device_id, data.get("goal", ""))
        _log_api("INFO", f"/api/sessions/{session_id}/lock", device_id, "加锁成功", f"gate={gate}")
        return ok({"gate_id": gate})
    except RuntimeError as e:
        # device_busy：明确汇报占用者（code=2001，前端统一弹窗提示）
        _log_api("WARN", f"/api/sessions/{session_id}/lock", device_id, str(e))
        return err(CODE_BUSY, str(e))
    except Exception as e:
        _log_api("ERROR", f"/api/sessions/{session_id}/lock", device_id, str(e)[:80])
        return err(CODE_INTERNAL, str(e))


@app.route("/api/sessions/<session_id>/unlock", methods=["POST"])
def api_session_unlock(session_id):
    """释放设备锁（手动释放/关闭页面/切换设备）
    device_id 可省略：从 session_record 反查（修复前端 release/卸载 sendBeacon 空 device_id 导致解锁失败）"""
    data = request.get_json() or {}
    device_id = (data.get("device_id") or "").strip()
    try:
        from domain.entities.process.session import Session
        if not device_id:
            from domain.infrastructure.db import process_repo
            device_id = (process_repo.read_session(session_id).get("device_id") or "").strip()
        if not device_id:
            return err(CODE_PARAM, "缺少 device_id")
        s = Session(session_id)
        unlocked = s.unlock(device_id)
        _log_api("INFO", f"/api/sessions/{session_id}/unlock", device_id, f"释放锁 ok={unlocked}")
        return ok({"unlocked": unlocked})
    except Exception as e:
        _log_api("ERROR", f"/api/sessions/{session_id}/unlock", device_id, str(e)[:80])
        return err(CODE_INTERNAL, str(e))


@app.route("/api/tasks", methods=["POST"])
def api_submit_task():
    """提交任务（任务=mission，异步执行 + WS 进度推送）"""
    data = request.get_json() or {}
    mode = (data.get("mode") or "execute").strip()
    device_id = (data.get("device_id") or "").strip()
    app_id = (data.get("app_id") or "").strip()
    goal = (data.get("goal") or "").strip()
    session_id = (data.get("session_id") or "").strip()
    if mode not in ("execute", "explore"):
        return err(CODE_PARAM, f"mode 不合法: {mode}")
    params = {"mode": mode, "device_id": device_id, "app_id": app_id, "goal": goal,
              "session_id": session_id}
    try:
        r = _get_task_manager().submit(params)
        if not r.get("ok"):
            return err(CODE_PARAM, r.get("error", "参数错误"))
        return ok({"task_id": r.get("task_id"), "session_id": r.get("session_id")})
    except Exception as e:
        _log_api("ERROR", "/api/tasks", device_id, str(e)[:120])
        return err(CODE_INTERNAL, str(e))


@app.route("/api/tasks", methods=["GET"])
def api_list_tasks():
    """任务列表（历史）"""
    mode = request.args.get("mode", "")
    status = request.args.get("status", "")
    try:
        r = _get_task_manager().list(mode=mode, status=status)
        return ok(r.get("tasks", []) if r.get("ok") else [])
    except Exception as e:
        _log_api("ERROR", "/api/tasks", "-", str(e)[:80])
        return err(CODE_INTERNAL, str(e))


@app.route("/api/tasks/<int:task_id>", methods=["GET"])
def api_get_task(task_id):
    """任务详情（状态/里程碑/事件/report）"""
    try:
        r = _get_task_manager().query(task_id)
        if not r.get("ok"):
            return err(CODE_NOT_FOUND, r.get("error", f"任务 {task_id} 不存在"))
        return ok(r.get("task"))
    except Exception as e:
        _log_api("ERROR", f"/api/tasks/{task_id}", "-", str(e)[:80])
        return err(CODE_INTERNAL, str(e))


@app.route("/api/tasks/<int:task_id>/abort", methods=["POST"])
def api_abort_task(task_id):
    """中止任务"""
    try:
        r = _get_task_manager().abort(task_id)
        return ok({"task_id": task_id})
    except Exception as e:
        _log_api("ERROR", f"/api/tasks/{task_id}/abort", "-", str(e)[:80])
        return err(CODE_INTERNAL, str(e))


@app.route("/api/tasks/<int:task_id>/retry", methods=["POST"])
def api_retry_task(task_id):
    """重试任务（取原参数重提）"""
    try:
        r = _get_task_manager().retry(task_id)
        if not r.get("ok"):
            return err(CODE_NOT_FOUND, r.get("error", f"任务 {task_id} 不存在"))
        return ok({"task_id": r.get("task_id"), "session_id": r.get("session_id")})
    except Exception as e:
        _log_api("ERROR", f"/api/tasks/{task_id}/retry", "-", str(e)[:80])
        return err(CODE_INTERNAL, str(e))


@app.route("/api/profile/generate", methods=["POST"])
def api_profile_generate():
    """AI 生成 app-profile（探索页「AI生成」按钮）"""
    data = request.get_json() or {}
    app = (data.get("app") or "").strip()
    if not app:
        return err(CODE_PARAM, "缺少 app")
    try:
        from domain.application.execute_app import ExecuteApp
        llm = ExecuteApp._make_llm()
        r = llm.call("[#PlanService].[!plan]", {"mode": "profile_gen", "goal": f"为 {app} 生成 profile",
                                                "current_page": None, "nav_map": "", "profile": None})
        profile = r.get("profile") or r.get("goal_model", {}).get("description", "") or f"{app} 的语义画像"
        return ok({"profile": str(profile)[:500]})
    except Exception as e:
        _log_api("ERROR", "/api/profile/generate", "-", str(e)[:120])
        return err(CODE_INTERNAL, str(e))


@app.route("/api/chat", methods=["POST", "OPTIONS"])
def api_chat():
    """对话入口（chat 全量 SSE 化，请求即流）。
    客户端 Accept: text/event-stream → 返回 SSE（一次请求 = 一次会话/任务的完整回复）；
    否则保持原 JSON envelope（兼容既有调用/测试）。

    CORS：dev 下前端 :8000 直连 :5000 绕过 dev 代理 gzip 缓冲（代理会压缩 SSE 整流缓冲），
    生产同源不需要。
    """
    origin = request.headers.get("Origin", "")
    if request.method == "OPTIONS":
        resp = app.make_response("")
        return _apply_cors(resp, origin)

    data = request.get_json() or {}
    d, msg, sid = data.get("device_id","test5"), data.get("message",""), data.get("session_id","")
    app_id = data.get("app_id", "")
    mode = data.get("mode", "")
    payload = {"message": msg, "session_id": sid, "device_id": d, "app_id": app_id, "mode": mode}
    _log_api("INFO", "/api/chat", d, f"msg={msg[:50]}", f"sid={sid}" if sid else "")

    # SSE 协商：Accept 含 text/event-stream → 流式回复
    if "text/event-stream" in (request.headers.get("Accept") or ""):
        resp = Response(stream_with_context(_chat_stream(payload)), mimetype="text/event-stream")
        resp.headers["Cache-Control"] = "no-cache"
        resp.headers["X-Accel-Buffering"] = "no"
        resp.headers["Connection"] = "keep-alive"
        return _apply_cors(resp, origin)

    t1 = time.time()
    try:
        r = _engine_chat(payload)
        cost = time.time() - t1
        _log_api("INFO", "/api/chat", d, f"完成 type={r.get('type')}", f"耗时={cost:.1f}s sid={r.get('session_id')}")
        return _apply_cors(ok(r), origin)
    except Exception as e:
        _log_api("ERROR", "/api/chat", d, str(e)[:80])
        return _apply_cors(err(CODE_INTERNAL, str(e)), origin)


_DEV_ORIGINS = {"http://localhost:8000", "http://127.0.0.1:8000",
                "http://localhost:8001", "http://127.0.0.1:8001"}


def _apply_cors(resp, origin: str):
    """dev 下前端 :8000 直连 :5000 的 CORS（绕过 dev 代理 gzip 缓冲）；含 credentials（登录 cookie 跨端口）"""
    if origin in _DEV_ORIGINS:
        resp.headers["Access-Control-Allow-Origin"] = origin
        resp.headers["Access-Control-Allow-Methods"] = "GET, POST, PUT, DELETE, OPTIONS"
        resp.headers["Access-Control-Allow-Headers"] = "Content-Type, Accept"
        resp.headers["Access-Control-Allow-Credentials"] = "true"
        resp.headers["Access-Control-Expose-Headers"] = "Cache-Control, X-Accel-Buffering"
    return resp


def _sse(name: str, data: dict) -> str:
    """SSE 帧: event: <name>\ndata: <json>\n\n"""
    return f"event: {name}\ndata: {json.dumps(data, ensure_ascii=False)}\n\n"


def _chat_stream(payload: dict):
    """SSE 生成器：一次请求 = 一次会话/任务的完整回复。

    greeting/非执行意图 → event:message → 关流
    business_goal      → event:task（建卡片）→ 任务事件流（读 TaskState.queue）→ task.done/failed 关流
    """
    try:
        r = _engine_chat(payload)
    except Exception as e:
        yield _sse("message", {"content": f"请求失败: {e}", "session_id": payload.get("session_id", "")})
        return

    rtype = r.get("type")
    if rtype == "text":
        yield _sse("message", {"content": r.get("content", ""), "session_id": r.get("session_id", "")})
        return

    if rtype == "task":
        tid = r.get("task_id")
        yield _sse("task", {"task_id": tid, "goal": r.get("goal", ""),
                            "session_id": r.get("session_id", "")})
        q = _get_task_manager().get_queue(tid)
        if not q:
            yield _sse("task.failed", {"reason": "任务事件队列不存在"})
            return
        while True:
            try:
                env = q.get(timeout=15)
            except queue.Empty:
                yield ": ping\n\n"   # 心跳注释帧，防超时/缓冲
                continue
            yield _sse(env.get("event", "task.status"),
                       {"task_id": env.get("task_id"), "ts": env.get("ts"),
                        "data": env.get("data", {})})
            if env.get("event") in ("task.done", "task.failed", "task.aborted"):
                break
        return

    yield _sse("message", {"content": "（无回复）", "session_id": payload.get("session_id", "")})



# WS 截图脚本: 参考 probe-plane 的 WS 提交模式 + AutoJS 截图上传网关文件服务
_SCREENSHOT_JS = r""""use auto";
function uploadFile(path){
  var url = "{UPLOAD_URL}";
  var res = http.postMultipart(url, {fileType: "png", fileName: "capture.png", file: open(path)});
  var result = JSON.parse(res.body.string());
  return result.data.filePath;
}
try {
  var tmpImg = "/sdcard/test/capture.png";
  files.remove(tmpImg);
  images.requestScreenCapture();
  images.captureScreen(tmpImg);
  var packagePath = uploadFile(tmpImg);   // 直接上传PNG, 不压缩不打包, 返回网关文件服务唯一路径
  files.remove(tmpImg);
  $p.__result__ = {status: "success", data: {packagePath: packagePath,
      screenW: device.width, screenH: device.height}};
} catch(e) {
  $p.__result__ = {status: "error", error: (e.message || String(e))};
}"""
_SCREENSHOT_JS = _SCREENSHOT_JS.replace("{UPLOAD_URL}", settings.upload_url())


@app.route("/api/screenshot")
def api_screenshot():
    """获取设备截图URL: WS提交AutoJS截图, AutoJS直传PNG到网关文件服务, 返回图片URL给前端"""
    import os as _os, sqlite3 as _sqlite3
    device = request.args.get("device", "test5")
    _log_api("INFO", "/api/screenshot", device, "开始")
    t1 = time.time()
    cmd_action = str(BASE_DIR / "src" / "py-work" / "scripte" / "device" / "cmd_action.py")
    try:
        # 截图是只读探针: cmd_action 已对 probe_type=screenshot 免锁, 无需业务锁
        _owner = "probe_check"
        params = json.dumps({"inject": {"probe_type": "screenshot"}}, ensure_ascii=False)
        r = subprocess.run(
            ["python3", cmd_action, "run", device, _SCREENSHOT_JS, _owner, params],
            capture_output=True, text=True, timeout=40,
            env={**_os.environ, "PHONEFLOW_DB_PATH": str(BASE_DIR / "data" / "phoneflow.db")}
        )
        cost = time.time() - t1
        # 解析 Result: 中的 JSON, 取 packagePath(网关文件服务唯一图片路径)
        # 注意: cmd_action.py stdout 是 JSON 转义过的, 需先 json.loads 取 result.raw 得到真实设备日志
        package_path = ""
        try:
            _out = json.loads(r.stdout or "{}")
            raw = _out.get("result", {}).get("raw", "") or ""
        except Exception:
            raw = r.stdout or ""
        m = re.search(r'Result:\s*(\{[\s\S]*\})', raw)
        if m:
            try:
                rd = json.loads(m.group(1))
                package_path = rd.get("data", {}).get("packagePath", "") or rd.get("data", {}).get("zipPath", "")
            except Exception:
                pass
        if not package_path:
            _log_api("WARN", "/api/screenshot", device, "未取到packagePath", f"耗时={cost:.1f}s raw={raw[:150]}")
            return err(CODE_BIZ_FAIL, "未取到packagePath")
        # 返回图片URL给前端自行加载
        url = settings.get_file_url(package_path)
        _log_api("INFO", "/api/screenshot", device, "成功", f"耗时={cost:.1f}s url={url}")
        return ok({"url": url})
    except Exception as e:
        _log_api("ERROR", "/api/screenshot", device, str(e)[:120])
        return err(CODE_INTERNAL, str(e))


@app.route("/api/session/<session_id>/history")
def api_session_history(session_id):
    """读取 Pi 引擎会话历史（engine_sessions.db 的 messages），原样返回不清洗"""
    import json as _json
    import urllib.request as _ur
    try:
        req = _ur.Request(_engine_base() + "/history?session_id=" + _ur.quote(session_id))
        with _ur.urlopen(req, timeout=10) as resp:
            data = _json.loads(resp.read().decode())
        if not data.get("ok"):
            return err(CODE_NOT_FOUND, data.get("error", "无历史"))
        # 原样返回所有 messages，不做清洗
        return ok({"session_id": session_id, "messages": data.get("messages", [])})
    except Exception as e:
        return err(CODE_INTERNAL, str(e))




# ─── 文件服务（方案A：网关HTTP并入Web）───
import os as _fos
GATEWAY_FILE_DIR = _fos.environ.get(
    "PHONEFLOW_GATEWAY_FILE_DIR",
    str(BASE_DIR / "src" / "py-work" / "gateway" / "files"))


def _gw_save_upload():
    """通用：保存上传文件，返回 filePath"""
    f = request.files.get("file")
    if not f:
        return None, jsonify({"error": "no file", "ok": False}), 400
    fname = request.form.get("fileName", "") or (f.filename or "upload.bin")
    _fos.makedirs(GATEWAY_FILE_DIR, exist_ok=True)
    ext = _fos.path.splitext(fname)[1]
    import uuid as _uuid
    path = _fos.path.join(GATEWAY_FILE_DIR, f"{int(time.time())}_{_uuid.uuid4().hex[:8]}{ext}")
    f.save(path)
    return path, None, 200


@app.route("/upload-file", methods=["POST"])
def upload_file():
    path, err, code = _gw_save_upload()
    if err:
        return err
    return jsonify({"data": {"filePath": path, "ok": True}})


@app.route("/get-file")
def get_file():
    fp = request.args.get("filePath", "")
    if not fp or not _fos.path.isfile(fp):
        return jsonify({"error": "not found", "ok": False}), 404
    return send_file(fp)


# 兼容原 /modeltest/ 前缀
@app.route("/modeltest/upload-file", methods=["POST"])
def upload_file_modeltest():
    path, err, code = _gw_save_upload()
    if err:
        return err
    return jsonify({"data": {"filePath": path, "ok": True}})


@app.route("/modeltest/get-file")
def get_file_modeltest():
    return get_file()


@app.route("/favicon.ico")
def favicon():
    return "", 204


# ── 未捕获异常兜底：HTTP 500 + {code:9999}（统一接口规范）──
@app.errorhandler(Exception)
def _handle_uncaught(e):
    _log_api("ERROR", "uncaught", "-", str(e)[:200])
    return jsonify({"code": CODE_INTERNAL, "message": f"服务端异常: {e}", "data": None}), 500


if __name__ == "__main__":
    port = int(os.environ.get("PORT", 5000))
    app.run(host="0.0.0.0", port=port, threaded=True)
