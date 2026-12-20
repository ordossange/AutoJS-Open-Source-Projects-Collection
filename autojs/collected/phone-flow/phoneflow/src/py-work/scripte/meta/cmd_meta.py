"""
元信息管理脚本 — DB版(L1/L2)->meta_app/page/fun, L3文件系统
用法: python3 cmd_meta.py {命令} [参数...]
"""
import sys, json, os, sqlite3, time, subprocess, importlib.util
from datetime import datetime
from pathlib import Path

# 业务日志 + 配置（统一引导，见 bootstrap）
_INFRA = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
if _INFRA not in sys.path:
    sys.path.insert(0, _INFRA)
from bootstrap import PROJECT_ROOT as _PR, infra_script, log_info, log_warn, log_error, settings
import pathlib as _pl
PROJECT_ROOT = _pl.Path(_PR)
KNOWLEDGE = os.environ.get("PHONEFLOW_KNOWLEDGE_DIR", str(PROJECT_ROOT / "data" / "knowledge"))
DB_PATH = os.environ.get("PHONEFLOW_DB_PATH", str(PROJECT_ROOT / "data" / "phoneflow.db"))


def _get_db():
    conn = sqlite3.connect(str(DB_PATH), timeout=30)
    conn.execute("PRAGMA busy_timeout=30000")
    conn.row_factory = sqlite3.Row
    return conn


def _changelog(app, layer, action, target_id="", detail="{}", session_id="", conn=None):
    # 🚫 审计日志默认关闭（2026-08-12）：不写入 meta_changelog，减少 DB 写入
    #    需要时设环境变量 PHONEFLOW_CHANGELOG=1 恢复
    if os.environ.get("PHONEFLOW_CHANGELOG", "0") != "1":
        return
    own_conn = conn is None
    if own_conn:
        conn = _get_db()
    conn.execute("CREATE TABLE IF NOT EXISTS meta_changelog (id INTEGER PRIMARY KEY AUTOINCREMENT,"
                 "app TEXT,layer TEXT,action TEXT,target_id TEXT,detail TEXT DEFAULT '{}',"
                 "session_id TEXT,created_at TEXT DEFAULT (datetime('now','localtime')))")
    conn.execute(
        "INSERT INTO meta_changelog(app,layer,action,target_id,detail,session_id) VALUES(?,?,?,?,?,?)",
        (app, layer, action, target_id, detail, session_id))
    if own_conn:
        conn.commit()
        conn.close()


# ═══════════════════════════════════════════════
# regenerate_nav_map — L2 meta_fun → L1 nav_map + l1_funs_desc
# ═══════════════════════════════════════════════


def _params_label(l2_params):
    """参数化 fun 标注: 从 l2_params 生成 '[参数: name=desc]'，无参数返回空"""
    try:
        plist = json.loads(l2_params) if l2_params and l2_params not in ("[]", "") else []
    except Exception:
        plist = []
    if not plist:
        return ""
    labels = [f"{p.get('name','')}={p.get('desc','')}" for p in plist if p.get("name")]
    return f" [参数: {', '.join(labels)}]" if labels else ""


def _regenerate_nav_map(app_id, conn=None):
    """生成层级语义导航图（L1 nav_map），供LLM做任务规划使用"""
    close = conn is None
    if close:
        conn = _get_db()
    app = conn.execute("SELECT l1_name, l1_description, l2_package, l2_default_page_id FROM meta_app WHERE app_id=?", (app_id,)).fetchone()
    if not app:
        if close: conn.close()
        return
    pages_raw = conn.execute("SELECT page_id, l1_name, l2_explore_status FROM meta_page WHERE app_id=? ORDER BY page_id", (app_id,)).fetchall()
    funs_raw = conn.execute("SELECT fun_id, page_id, app_id, fun_type, l1_name, l1_description, l2_target_page, l2_explore_status, l2_params FROM meta_fun ORDER BY fun_id").fetchall()
    pages = {r["page_id"]: r for r in pages_raw}
    funs = [dict(r) for r in funs_raw]
    page_funs = {}
    for f in funs:
        page_funs.setdefault(f["page_id"], []).append(f)
    popups = conn.execute(
        "SELECT popup_id, name, description, scope_type, page_id FROM meta_popup WHERE app_id=?", (app_id,)).fetchall()
    popup_map = {r["name"]: {"name": r["name"], "description": r["description"] or "", "scope_type": r["scope_type"], "page_id": r["page_id"]} for r in popups}
    lines = []
    lines.append(f"{app['l1_name']} ({app['l2_package']}) \u2014 {app['l1_description']}")
    lines.append("")
    # App级能力：app_open/app_close 或 page_id 空的 fun（启动/关闭应用等，不挂真实页面，app级=page_id空+app_id非空）
    app_funs = [f for f in funs if f.get("app_id") == app_id and (f["fun_type"] in ("app_open", "app_close") or not f.get("page_id"))]
    default_page = app["l2_default_page_id"] if app and "l2_default_page_id" in app.keys() else None
    default_pname = pages[default_page]["l1_name"] if default_page and default_page in pages else (default_page or "")
    if app_funs:
        lines.append("■ App级能力")
        for f in app_funs:
            if f["fun_type"] in ("operation", "app_open", "app_close"):
                v = "" if f["l2_explore_status"] == "verified" else "(未验证)"
                line = f"    · 功能: [FUN:{f['fun_id']}] {f['l1_name']} {v}" + (f" — {f['l1_description']}" if f.get('l1_description') else '') + _params_label(f.get("l2_params") or "")
                # 打开 app 的 fun 标注默认落地页(打开类=app_open 或 l1_name含"打开")
                if (f["fun_type"] in ("app_open") or "打开" in f["l1_name"]) and default_pname:
                    line += f" → 落地 [{default_pname}]"
                lines.append(line)
        lines.append("")
    # 按页面分组（浓缩格式）：每个页面下挂自己的 fun（功能/跳转），App级能力单独成块
    for pid in sorted(pages.keys()):
        p = pages[pid]
        if not pid:  # app级 fun 无页面，不在此展示
            continue
        lines.append(f"■ 页面: {p['l1_name']} [PAGE:{pid}|{p['l2_explore_status']}]")
        # 页面下只显示本页的 fun，app_open/app_close 已在 App级能力 块显示，不重复
        f_list = [f for f in page_funs.get(pid, []) if f.get("app_id") == app_id and f["fun_type"] not in ("app_open", "app_close")]
        for f in f_list:
            if f["fun_type"] == "navigation" and f.get("l2_target_page") and f["l2_target_page"] != pid:
                tp = pages.get(f["l2_target_page"])
                tname = tp["l1_name"] if tp else f["l2_target_page"]
                # 跳转行保留目标页 PAGE 标识, 但去掉 |状态 (页面状态在页面自己行体现)
                lines.append(f"    · 跳转: [FUN:{f['fun_id']}] {f['l1_name']} → {tname} [PAGE:{f['l2_target_page']}]" + (f" — {f['l1_description']}" if f.get('l1_description') else '') + _params_label(f.get("l2_params") or ""))
            elif f["fun_type"] in ("operation", "app_open", "app_close"):
                v = "" if f["l2_explore_status"] == "verified" else "(未验证)"
                lines.append(f"    · 功能: [FUN:{f['fun_id']}] {f['l1_name']} {v}" + (f" — {f['l1_description']}" if f.get('l1_description') else '') + _params_label(f.get("l2_params") or ""))
        for pname, pop in popup_map.items():
            scope = pop.get("scope_type", "")
            ppid = pop.get("page_id", "")
            if scope == "app" or (scope == "page" and ppid == pid):
                desc = pop.get("description", "") or ""
                lines.append(f"    ⚠ 弹窗: {pname} — {desc}")
        lines.append("")

    nav_text = "\n".join(lines)
    for pid, p_data in pages.items():
        fun_lines = []
        for f in page_funs.get(pid, []):
            if f["fun_type"] == "operation" or (f["fun_type"] == "navigation" and f.get("l2_target_page") and f["l2_target_page"] != pid):
                fun_lines.append(f"[FUN:{f['fun_id']}] {f['l1_name']}")
        conn.execute("UPDATE meta_page SET l1_funs_desc=?, updated_at=datetime('now','localtime') WHERE page_id=?", ("\n".join(fun_lines), pid))
    conn.execute("UPDATE meta_app SET l1_nav_map=?, updated_at=datetime('now','localtime') WHERE app_id=?", (nav_text, app_id))
    conn.commit()
    if close:
        conn.close()

def cmd_get_pages(app="高德地图"):
    conn = _get_db()
    rows = conn.execute("SELECT page_id, l1_name, l1_funs_desc FROM meta_page WHERE app_id=? ORDER BY page_id", (app,)).fetchall()
    conn.close()
    print(json.dumps([{"id": r["page_id"], "name": r["l1_name"], "function": r["l1_funs_desc"] or ""} for r in rows],
                     ensure_ascii=False))




def cmd_get_apps():
    """获取所有已注册 App 列表（用于从列表中确认目标 app 的规范 app_id）。
    用法: get-apps  → [{app_id, name, package}]"""
    conn = _get_db()
    rows = conn.execute("SELECT app_id, l1_name, l2_package FROM meta_app ORDER BY app_id").fetchall()
    conn.close()
    print(json.dumps([{"app_id": r["app_id"], "name": r["l1_name"], "package": r["l2_package"] or ""} for r in rows],
                     ensure_ascii=False))


def cmd_get_app(app_id):
    """获取单个 App 认知状态（[@App:xxx].get 底层, 契约补全 ）。
    用法: get-app {app_id} → {app_id, name, description, package, default_page_id, profile, explore_status}"""
    conn = _get_db()
    r = conn.execute("""
        SELECT app_id, l1_name, l1_description, l2_package,
               l2_default_page_id, l1_profile, l1_nav_map, l2_explore_status, l2_app_probe
        FROM meta_app WHERE app_id=?
    """, (app_id,)).fetchone()
    conn.close()
    if not r:
        print(json.dumps({}))
        return
    result = dict(r)
    result["default_page_id"] = r["l2_default_page_id"]
    result["profile"] = r["l1_profile"]
    result["explore_status"] = r["l2_explore_status"]
    result["app_probe"] = r["l2_app_probe"]
    print(json.dumps(result, ensure_ascii=False))


def cmd_add_app(app_json, session_id=""):
    """注册新 App（meta_app 新增）。全新 app 探索的第一步。
    用法: add-app '{json}'  → {app_id, name, description, package}"""
    data = json.loads(app_json)
    app_id = data.get("app_id") or data.get("id")
    if not app_id:
        print(json.dumps({"ok": False, "error": "add-app requires app_id/id"}))
        return
    conn = _get_db()
    exists = conn.execute("SELECT app_id FROM meta_app WHERE app_id=?", (app_id,)).fetchone()
    if exists:
        print(json.dumps({"ok": True, "app_id": app_id, "existed": True}))
        conn.close()
        return
    conn.execute("""INSERT INTO meta_app (app_id, l1_name, l1_description, l2_package,
                    l2_default_page_id, l2_explore_status, l1_profile)
                    VALUES (?,?,?,?,?,?,?)""",
                 (app_id, data.get("name", app_id), data.get("description", ""),
                  data.get("package", ""), data.get("default_page_id"),
                  data.get("explore_status", "created"),
                  data.get("profile", data.get("prior"))))
    _changelog(app_id, "L1", "add_app", app_id,
               json.dumps({"app_name": data.get("name")}, ensure_ascii=False), session_id, conn=conn)
    conn.commit()
    conn.close()
    print(json.dumps({"ok": True, "app_id": app_id}))


def cmd_set_app_default_page(app_id, page_id, session_id=""):
    """设置 app 启动默认落地页(meta_app.l2_default_page_id)"""
    conn = _get_db()
    r = conn.execute("SELECT app_id FROM meta_app WHERE app_id=?", (app_id,)).fetchone()
    if not r:
        print(json.dumps({"ok": False, "error": f"app {app_id} 不存在"}))
        conn.close()
        return
    conn.execute("UPDATE meta_app SET l2_default_page_id=?, updated_at=datetime('now','localtime') WHERE app_id=?",
                 (page_id, app_id))
    # 先提交释放写锁，避免 _changelog 新连接写同库时 database locked
    conn.commit()
    _changelog(app_id, "L1", "set_app_default_page", app_id,
               json.dumps({"default_page_id": page_id}, ensure_ascii=False), session_id)
    _regenerate_nav_map(app_id, conn)
    conn.close()
    print(json.dumps({"ok": True, "app_id": app_id, "default_page_id": page_id}))



def cmd_set_app_desc(app_id, desc, session_id=""):
    """更新 app 详细描述(meta_app.l1_description)。
    用法: set-app-desc '{app_id}' '{desc}'"""
    conn = _get_db()
    r = conn.execute("SELECT app_id FROM meta_app WHERE app_id=?", (app_id,)).fetchone()
    if not r:
        print(json.dumps({"ok": False, "error": f"app {app_id} 不存在, 先 add-app"}))
        conn.close()
        return
    conn.execute("UPDATE meta_app SET l1_description=?, updated_at=datetime('now','localtime') WHERE app_id=?", (desc, app_id))
    _changelog(app_id, "L1", "set_app_desc", app_id, json.dumps({"desc": desc[:50]}, ensure_ascii=False), session_id, conn=conn)
    conn.commit()
    _regenerate_nav_map(app_id, conn)
    conn.close()
    print(json.dumps({"ok": True, "app_id": app_id, "description": desc}))

def cmd_set_profile(app_id, profile_text, session_id=""):
    """写入 App 语义画像(纯文字) + 置状态 profile_confirmed（含人工确认标记）。
    用法: set-profile '{app_id}' '{画像文字}'"""
    conn = _get_db()
    r = conn.execute("SELECT app_id, l2_explore_status FROM meta_app WHERE app_id=?", (app_id,)).fetchone()
    if not r:
        print(json.dumps({"ok": False, "error": f"app {app_id} 不存在, 先 add-app"}))
        conn.close()
        return
    conn.execute("UPDATE meta_app SET l1_profile=?, l2_explore_status='profile_confirmed', updated_at=datetime('now','localtime') WHERE app_id=?",
                 (profile_text.strip(), app_id))
    conn.commit()
    _changelog(app_id, "L1", "set_profile", app_id,
               json.dumps({"from": r["l2_explore_status"], "to": "profile_confirmed"}, ensure_ascii=False), session_id)
    conn.close()
    log_info("EXPLORE", "画像确认", app_id=app_id, to_status="profile_confirmed")
    print(json.dumps({"ok": True, "app_id": app_id, "status": "profile_confirmed"}))


def cmd_get_profile(app_id):
    """读取 App 语义画像 JSON。用法: get-profile '{app_id}'"""
    conn = _get_db()
    r = conn.execute("SELECT l1_profile FROM meta_app WHERE app_id=?", (app_id,)).fetchone()
    conn.close()
    if not r or not r["l1_profile"]:
        print(json.dumps({"ok": True, "app_id": app_id, "profile": None}))
        return
    print(json.dumps({"ok": True, "app_id": app_id, "profile": r["l1_profile"]}, ensure_ascii=False))


def cmd_set_app_stage(app_id, stage, session_id=""):
    """推进 App 探索生命周期状态(created/profile_pending/profile_confirmed/exploring/done)。
    用法: set-app-stage '{app_id}' {stage}"""
    valid = {"created", "profile_pending", "profile_confirmed", "exploring", "done"}
    if stage not in valid:
        print(json.dumps({"ok": False, "error": f"非法阶段 {stage}, 允许: {sorted(valid)}"}))
        return
    conn = _get_db()
    r = conn.execute("SELECT l2_explore_status FROM meta_app WHERE app_id=?", (app_id,)).fetchone()
    if not r:
        print(json.dumps({"ok": False, "error": f"app {app_id} 不存在"}))
        conn.close()
        return
    old = r["l2_explore_status"]
    conn.execute("UPDATE meta_app SET l2_explore_status=?, updated_at=datetime('now','localtime') WHERE app_id=?",
                 (stage, app_id))
    conn.commit()
    _changelog(app_id, "L1", "set_app_stage", app_id,
               json.dumps({"from": old, "to": stage}, ensure_ascii=False), session_id)
    conn.close()
    log_info("EXPLORE", "App生命周期状态变更", app_id=app_id, from_status=old, to_status=stage)
    print(json.dumps({"ok": True, "app_id": app_id, "status": stage}))




def cmd_add_page(page_json, session_id=""):
    data = json.loads(page_json)
    app_id = data.get("app_id", "")
    if not app_id:
        # 不允许静默错归app; 缺省时尝试从page_id前缀推断, 否则报错
        conn0 = _get_db()
        infer = conn0.execute("SELECT app_id FROM meta_page WHERE page_id=? OR page_id LIKE ?", (data.get("id",""), data.get("id","")+"%")).fetchone()
        if infer:
            app_id = infer[0]
        else:
            print(json.dumps({"ok": False, "error": "add-page 需显式传 app_id (禁止默认高德地图)"}))
            return
        conn0.close()
    conn = _get_db()
    exists = conn.execute("SELECT page_id FROM meta_page WHERE page_id=? AND app_id=?", (data["id"], app_id)).fetchone()
    if exists:
        print(json.dumps({"ok": True, "page_id": data["id"], "existed": True}))
        conn.close()
        return
    conn.execute("""INSERT INTO meta_page (page_id, app_id, l1_name, l1_description, l1_funs_desc,
                    l2_explore_status)
                    VALUES (?,?,?,?,?,?)""",
                 (data["id"], app_id, data.get("name", ""), data.get("desc", ""),
                  " / ".join(data.get("function", [])),
                  data.get("explore_status", "discovered")))
    _changelog(app_id, "L1", "add_page", data["id"],
               json.dumps({"page_name": data.get("name")}, ensure_ascii=False), session_id, conn=conn)
    _regenerate_nav_map(app_id, conn)
    conn.commit()
    conn.close()
    print(json.dumps({"ok": True, "page_id": data["id"]}))


# ═══════════════════════════════════════════════
# L2 查询/新增/更新
# ═══════════════════════════════════════════════

def cmd_get_funs(query_type, target=None):
    """get-funs <queryType> <id> — queryType: fun|page|app
    旧用法兼容: 单参数 cmd_get_funs <fun_id|page_id> 自动识别（数字=fun_id）"""
    conn = _get_db()
    if target is None:
        if str(query_type).isdigit():
            query_type, target = "fun", query_type
        else:
            query_type, target = "page", query_type
    sel = """SELECT fun_id, page_id, app_id, l1_name, fun_type, l2_action, l2_speed_time, l2_target_page, l2_steps, l2_params, l2_return_schema
            FROM meta_fun WHERE %s=? ORDER BY fun_id"""
    if query_type == "fun":
        rows = conn.execute(sel % "fun_id", (int(target),)).fetchall()
    elif query_type == "app":
        rows = conn.execute(sel % "app_id", (target,)).fetchall()
    else:  # page
        rows = conn.execute(sel % "page_id", (target,)).fetchall()
    conn.close()
    result = []
    for r in rows:
        # 同时返回标准字段(fun_type/l2_action/l2_params)与短字段, 保证 cap_fun_execute 等消费者读 fun_type/l2_action 不失效
        item = {"fun_id": r["fun_id"], "name": r["l1_name"], "type": r["fun_type"], "fun_type": r["fun_type"]}
        if r["page_id"]: item["page_id"] = r["page_id"]
        if r["app_id"]: item["app_id"] = r["app_id"]
        if r["l2_action"]:
            item["action"] = r["l2_action"]; item["l2_action"] = r["l2_action"]
        if r["l2_speed_time"]: item["speed_time"] = r["l2_speed_time"]
        if r["l2_target_page"]: item["target_page"] = r["l2_target_page"]
        if r["l2_params"]:
            try:
                item["params"] = json.loads(r["l2_params"]) if r["l2_params"] not in ("[]", "") else []
            except Exception:
                item["params"] = []
        if r["l2_return_schema"]:
            try:
                item["return_schema"] = json.loads(r["l2_return_schema"]) if r["l2_return_schema"] not in ("[]", "") else []
            except Exception:
                item["return_schema"] = []
        result.append(item)
    print(json.dumps(result, ensure_ascii=False))


def cmd_get_reachable(page_id):
    conn = _get_db()
    rows = conn.execute("SELECT fun_id, l1_name, l2_speed_time, l2_target_page FROM meta_fun "
                        "WHERE page_id=? AND fun_type='navigation' ORDER BY fun_id", (page_id,)).fetchall()
    conn.close()
    result = [{"topage": r["l2_target_page"], "by": r["l1_name"], "speed_time": r["l2_speed_time"]} for r in rows]
    print(json.dumps(result, ensure_ascii=False))


def cmd_get_elements(page_id):
    conn = _get_db()
    rows = conn.execute("SELECT element_id, text, bounds, priority, type, path FROM meta_element WHERE page_id=?", (page_id,)).fetchall()
    conn.close()
    result = []
    for r in rows:
        result.append({"id": r["element_id"], "text": r["text"], "bounds": r["bounds"],
                        "priority": r["priority"], "type": r["type"], "path": r["path"]})
    print(json.dumps(result, ensure_ascii=False))


def cmd_get_page(page_id):
    conn = _get_db()
    r = conn.execute("""
        SELECT page_id, l1_name, l1_description, l1_funs_desc,
               l2_explore_status, l2_ui_elements, l2_page_popups
        FROM meta_page WHERE page_id=?
    """, (page_id,)).fetchone()
    conn.close()
    if not r:
        print(json.dumps({}))
        return
    result = dict(r)
    result["ui_elements"] = json.loads(r["l2_ui_elements"] or "[]")
    result["popups"] = json.loads(r["l2_page_popups"] or "[]")
    print(json.dumps(result, ensure_ascii=False))


def cmd_get_nav_map(app="高德地图"):
    _regenerate_nav_map(app)
    conn = _get_db()
    r = conn.execute("SELECT l1_nav_map FROM meta_app WHERE app_id=?", (app,)).fetchone()
    conn.close()
    print(r["l1_nav_map"] if r and r["l1_nav_map"] else "{}")


def cmd_get_explore_status(app="高德地图"):
    conn = _get_db()
    rows = conn.execute("""SELECT p.page_id, p.l1_name, p.l2_explore_status,
                           (SELECT count(*) FROM meta_fun WHERE page_id=p.page_id) as fun_count
                           FROM meta_page p WHERE p.app_id=? ORDER BY p.page_id""",
                        (app,)).fetchall()
    conn.close()
    result = {}
    for r in rows:
        result[r["page_id"]] = {"name": r["l1_name"], "status": r["l2_explore_status"],
                                "fun_count": r["fun_count"]}
    print(json.dumps(result, ensure_ascii=False))


def cmd_add_fun(page_id, fun_json, session_id=""):
    fun = json.loads(fun_json)
    conn = _get_db()
    test_status = fun.get("explore_status", "discovered")
    # app_id 解析: 页面级(page_id非空)从页面反查; app级(page_id空=打开/关闭等)必须用 fun.app_id
    if page_id:
        page_app = conn.execute("SELECT app_id FROM meta_page WHERE page_id=?", (page_id,)).fetchone()
        app_id = page_app[0] if page_app and page_app[0] else (fun.get("app_id") or "")
    else:
        # app 级 fun: page_id 为空, 必须带 app_id(标识属于哪个app), 否则无法归属
        app_id = fun.get("app_id") or ""
    conn.execute("""INSERT INTO meta_fun (page_id, app_id, l1_name, l1_description, fun_type, l2_action,
                    l2_speed_time, l2_target_page, l2_steps, l2_params, l2_return_schema,
                    l2_explore_status, l2_last_verified_at)
                    VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)""",
                 (page_id, app_id, fun.get("name"), fun.get("description") or fun.get("name"), fun.get("fun_type", "operation"),
                  fun.get("action"), fun.get("speed_time", 3),
                  fun.get("target_page"),
                  json.dumps(fun.get("steps", []), ensure_ascii=False),
                  json.dumps(fun.get("params", []), ensure_ascii=False),
                  json.dumps(fun.get("return_schema") or [], ensure_ascii=False),
                  test_status,
                  datetime.now().strftime("%Y-%m-%d %H:%M:%S") if test_status == "verified" else None))
    app = conn.execute("SELECT app_id FROM meta_page WHERE page_id=?", (page_id,)).fetchone()
    # 🚫 修复(2026-08-12): 必须在 INSERT fun 后立即取 fun_id，避免后续 _changelog INSERT 污染 last_insert_rowid
    #   原 bug: last_insert_rowid() 在 _changelog 之后执行，返回的是 changelog 表 id 而非 fun_id
    fun_id = conn.execute("SELECT last_insert_rowid()").fetchone()[0]
    if app:
        _changelog(app["app_id"], "L2", "add_fun", page_id,
                   json.dumps({"fun_name": fun.get("name")}, ensure_ascii=False), session_id, conn=conn)
        _regenerate_nav_map(app["app_id"], conn)
    conn.commit()
    conn.close()
    # 探索核心产出日志
    log_info("EXPLORE", "生成fun", app_id=app_id, page_id=page_id, fun_id=fun_id,
             name=fun.get("name"), fun_type=fun.get("fun_type", "operation"),
             params=(fun.get("params") or []))
    print(json.dumps({"ok": True, "fun_id": fun_id}))


def cmd_set_fun_test_status(fun_id_str, test_status):
    """更新操作的测试状态。status: pending / done / failed"""
    # datetime now used from global import
    conn = _get_db()
    now = datetime.now().strftime("%Y-%m-%d %H:%M:%S")
    conn.execute("UPDATE meta_fun SET l2_explore_status=?, l2_last_verified_at=?, updated_at=? WHERE fun_id=?",
                 (test_status, now, now, int(fun_id_str)))
    app_id = conn.execute("SELECT p.app_id FROM meta_fun f JOIN meta_page p ON f.page_id=p.page_id WHERE f.fun_id=?",
                          (int(fun_id_str),)).fetchone()
    if app_id:
        _changelog(app_id["app_id"], "L2", "set_fun_test_status", fun_id_str,
                   json.dumps({"status": test_status}), "", conn=conn)
    conn.commit()
    conn.close()
    log_info("EXPLORE", "fun状态变更", fun_id=int(fun_id_str), to_status=test_status)
    print(json.dumps({"ok": True, "fun_id": int(fun_id_str), "test_status": test_status}))


def cmd_add_element(page_id, element_json, session_id=""):
    elem = json.loads(element_json)
    element_id = elem.get("id", "")
    txt = elem.get("text", "")
    bounds = elem.get("bounds", "")
    priority = elem.get("priority", "")
    etype = elem.get("type", "")
    path = elem.get("path", "")
    rid = elem.get("resource_id", "")
    conn = _get_db()
    # 🚫 判重改 (page_id, element_id)（2026-08-12）：element_id 是 LLM 生成的唯一业务标识
    #   resource_id 不再当判重键 —— XML 的 resource-id 是"控件类型"会共享（如底部Tab同 tab_name_v2），
    #   用它判重会把同类型的多个元素误判重复而丢失；resource_id 仅作元素属性存档供定位参考
    if element_id:
        dup = conn.execute("SELECT element_id FROM meta_element WHERE page_id=? AND element_id=?", (page_id, element_id)).fetchone()
        if dup:
            conn.close()
            log_info("EXPLORE", "元素已存在(跳过)", page_id=page_id, element_id=dup["element_id"], text=txt)
            print(json.dumps({"ok": True, "element_id": dup["element_id"], "existed": True}))
            return
    conn.execute("""INSERT INTO meta_element
        (element_id, page_id, text, bounds, priority, type, path, resource_id, created_at)
        VALUES (?, ?, ?, ?, ?, ?, ?, ?, datetime('now','localtime'))""",
        (element_id, page_id, txt, bounds, priority, etype, path, rid))
    conn.commit()
    conn.close()
    log_info("EXPLORE", "元素入库", page_id=page_id, element_id=element_id, text=txt, priority=priority)
    print(json.dumps({"ok": True}))


def cmd_update_element(page_id, element_json, session_id=""):
    elem = json.loads(element_json)
    element_id = elem.get("id", "")
    if not element_id:
        print(json.dumps({"ok": False, "error": "element_id required"}))
        return
    txt = elem.get("text", "")
    bounds = elem.get("bounds", "")
    priority = elem.get("priority", "")
    etype = elem.get("type", "")
    path = elem.get("path", "")
    conn = _get_db()
    r = conn.execute("SELECT element_id FROM meta_element WHERE element_id=? AND page_id=?", (element_id, page_id)).fetchone()
    if not r:
        conn.close()
        print(json.dumps({"ok": False, "error": f"element {element_id} not found in page {page_id}"}))
        return
    conn.execute("""UPDATE meta_element SET text=?, bounds=?, priority=?, type=?, path=?, created_at=datetime('now','localtime')
                     WHERE element_id=? AND page_id=?""",
                 (txt, bounds, priority, etype, path, element_id, page_id))
    conn.commit()
    conn.close()
    print(json.dumps({"ok": True}))


def cmd_set_explore_status(page_id, status, session_id=""):
    conn = _get_db()
    r = conn.execute("SELECT l2_explore_status, app_id FROM meta_page WHERE page_id=?", (page_id,)).fetchone()
    old = r["l2_explore_status"] if r else "none"
    conn.execute("UPDATE meta_page SET l2_explore_status=?, updated_at=datetime('now','localtime') WHERE page_id=?",
                 (status, page_id))
    # 先提交 UPDATE 释放写锁，避免 _changelog 新连接写同库时 database locked
    conn.commit()
    if r:
        _changelog(r["app_id"], "L2", "set_explore_status", page_id,
                   json.dumps({"from": old, "to": status}, ensure_ascii=False), session_id)
    conn.close()
    log_info("EXPLORE", "页面状态变更", page_id=page_id, from_status=old, to_status=status)
    print(json.dumps({"ok": True, "page_id": page_id, "status": status}))


def cmd_add_reachable(page_id, target_page, by_desc, session_id=""):
    conn = _get_db()
    # 去重
    exists = conn.execute("SELECT fun_id FROM meta_fun WHERE page_id=? AND fun_type='navigation' AND l2_target_page=?",
                          (page_id, target_page)).fetchone()
    if exists:
        print(json.dumps({"ok": True, "existed": True}))
        conn.close()
        return
    conn.execute("""INSERT INTO meta_fun (page_id, l1_name, fun_type, l2_target_page)
                    VALUES (?,?, 'navigation', ?)""", (page_id, by_desc, target_page))
    app = conn.execute("SELECT app_id FROM meta_page WHERE page_id=?", (page_id,)).fetchone()
    if app:
        _changelog(app["app_id"], "L2", "add_reachable", page_id,
                   json.dumps({"to": target_page, "by": by_desc}, ensure_ascii=False), session_id, conn=conn)
        _regenerate_nav_map(app["app_id"], conn)
    conn.commit()
    conn.close()
    print(json.dumps({"ok": True}))


# ═══════════════════════════════════════════════
# L3 文件系统 (不变)
# ═══════════════════════════════════════════════

def cmd_get_l3_dir(page_id, app="高德地图"):
    conn = _get_db()
    r = conn.execute("SELECT l2_sample_dir FROM meta_page WHERE page_id=?", (page_id,)).fetchone()
    conn.close()
    d = r["l2_sample_dir"] if r and r["l2_sample_dir"] else f"l3/{page_id}/"
    print(str(Path(KNOWLEDGE) / app / d))


def cmd_set_probe(probe_type, target_id, probe_script, session_id=""):
    """写入探针
    probe_type: page / app
    target_id: page_id 或 app_id
    probe_script: AutoJS脚本内容
    """
    conn = _get_db()
    if probe_type == "page":
        conn.execute("UPDATE meta_page SET l2_probe=?, updated_at=datetime('now','localtime') WHERE page_id=?",
                     (probe_script, target_id))
        app = conn.execute("SELECT app_id FROM meta_page WHERE page_id=?", (target_id,)).fetchone()
    elif probe_type == "app":
        conn.execute("UPDATE meta_app SET l2_app_probe=?, updated_at=datetime('now','localtime') WHERE app_id=?",
                     (probe_script, target_id))
        app = {"app_id": target_id}
    else:
        print(json.dumps({"ok": False, "error": f"unknown probe type: {probe_type}"}))
        return
    if app:
        _changelog(app["app_id"], "L2", f"set_probe_{probe_type}", str(target_id),
                   json.dumps({"has_probe": bool(probe_script.strip())}, ensure_ascii=False), session_id, conn=conn)
    conn.commit()
    conn.close()
    log_info("EXPLORE", f"写入探针[{probe_type}]", probe_id=str(target_id), has_probe=bool(probe_script.strip()))
    print(json.dumps({"ok": True, "type": probe_type, "id": target_id}))


def cmd_get_probe(probe_type, target_id):
    """读取探针"""
    conn = _get_db()
    if probe_type == "page":
        r = conn.execute("SELECT l2_probe FROM meta_page WHERE page_id=?", (target_id,)).fetchone()
    elif probe_type == "app":
        r = conn.execute("SELECT l2_app_probe FROM meta_app WHERE app_id=?", (target_id,)).fetchone()
    else:
        print(json.dumps({"ok": False, "error": f"unknown probe type: {probe_type}"}))
        return
    conn.close()
    if r and r[0]:
        print(json.dumps({"ok": True, "type": probe_type, "id": target_id, "probe": r[0]}, ensure_ascii=False))
    else:
        print(json.dumps({"ok": True, "type": probe_type, "id": target_id, "probe": None}))


def cmd_run_probe(device_id, probe_type, target_id):
    """提交探针到设备执行并返回结果
    
    从DB读取探针表达式 → 自动包装 ReturnResult → util_device.py submit
    → 解析 probe_result（YES/NO）
    
    探针只存 JS 布尔表达式（纯，不含 console.log），
    包装器自动加：
        var _r = (探针);
        console.log("[BIZ] ReturnResult:" + JSON.stringify({probe_result: _r ? "YES" : "NO"}));
    util_device.py 的 _submit_wait_result 已解析 ReturnResult 返回 result。
    """
    conn = _get_db()
    if probe_type == "page":
        r = conn.execute("SELECT l2_probe FROM meta_page WHERE page_id=?", (target_id,)).fetchone()
    elif probe_type == "app":
        r = conn.execute("SELECT l2_app_probe FROM meta_app WHERE app_id=?", (target_id,)).fetchone()
    else:
        conn.close()
        print(json.dumps({"ok": False, "error": f"unknown probe type: {probe_type}"}))
        return
    conn.close()
    if not r or not r[0]:
        print(json.dumps({"ok": False, "error": "probe not found", "type": probe_type, "id": target_id}))
        return
    probe_expr = r[0].strip()
    # 包装：探针表达式 + ReturnResult（带 try-catch）
    wrapped = '''try {
  var _r = Boolean(PROBE_REPLACE_ME);
  $p.__result__ = {status: 'success', data: {probe_result: (_r ? "YES" : "NO")}};
} catch(e) {
  $p.__result__ = {status: 'error', data: {probe_result: "ERROR", error: e.message}};
}'''.replace("PROBE_REPLACE_ME", probe_expr)
    action_py = infra_script("device", "cmd_action.py")
    # 动态获取当前锁的 owner_id
    _conn = _get_db()
    _lock_row = _conn.execute(
        "SELECT owner_id FROM device_action_gate WHERE device_id=? AND status='locked' AND expires_at>=datetime('now','localtime')",
        (device_id)
    ).fetchone()
    _owner = _lock_row["owner_id"] if _lock_row else "probe_check"
    _conn.close()
    params_json = json.dumps({"inject": {"probe_type": "point"}}, ensure_ascii=False)
    try:
        result = subprocess.run([sys.executable, action_py, "run", device_id, wrapped, _owner, params_json],
                                capture_output=True, text=True, timeout=35)
        output = result.stdout or ""
        # 解析 util_device.py 的返回 JSON：{ok, result: {probe_result: "YES/NO"}}
        try:
            parsed = json.loads(output)
            _raw = parsed.get("result", {}).get("raw", "")
            _rm = __import__("re").search(r'Result:\s*(\{[\s\S]*\})', _raw)
            _rd = json.loads(_rm.group(1)) if _rm else {}
            _rd = _rd.get("data", {})
            probe_result = _rd.get("probe_result", "NO") if parsed.get("ok") else "NO"
        except (json.JSONDecodeError, AttributeError):
            probe_result = "NO"
        print(json.dumps({"ok": True, "result": probe_result,
                          "probe": probe_expr[:200],
                          "device_output": output[:500]}, ensure_ascii=False))
    except subprocess.TimeoutExpired:
        # 超时查 device_log 确认探针是否实际执行(executed), 区分真失败vs仅回传超时
        _executed = False
        try:
            _spec = importlib.util.spec_from_file_location("_probe_cmd_action", action_py)
            _m = importlib.util.module_from_spec(_spec); _spec.loader.exec_module(_m)
            _executed = bool(_m._check_device_executed(device_id, 35))
        except Exception:
            _executed = False
        print(json.dumps({"ok": False, "error": "timeout", "executed": _executed,
                          "probe": probe_expr[:200],
                          "hint": "executed=true 探针已实际执行仅回传超时; false 下发未达"}, ensure_ascii=False))
    except Exception as e:
        print(json.dumps({"ok": False, "error": str(e)[:200], "probe": probe_expr[:200]}))


def cmd_query_log(device_id, limit="20"):
    """query-log: 查设备最近日志(可观察性) — 返回 device_logs 最近 N 条,异常排查/收敛用"""
    conn = _get_db()
    try:
        n = int(limit)
    except (ValueError, TypeError):
        n = 20
    rows = conn.execute(
        "SELECT id, log_ts, log_text, log_type FROM device_logs WHERE device_id=? ORDER BY id DESC LIMIT ?",
        (device_id, n)).fetchall()
    conn.close()
    logs = [{"ts": r["log_ts"], "type": r["log_type"],
             "text": (r["log_text"][:600] if r["log_text"] else "")} for r in rows]
    print(json.dumps({"ok": True, "device_id": device_id, "count": len(logs), "logs": logs}, ensure_ascii=False))


def cmd_probe_plane(device_id):
    """probe-plane: 全页感知 — 直接提交脚本获取 UI XML（不走 HTTP perceive）"""
    action_py = infra_script("device", "cmd_action.py")
    _conn = _get_db()
    _lock_row = _conn.execute(
        "SELECT owner_id FROM device_action_gate WHERE device_id=? AND status='locked' AND expires_at>=datetime('now','localtime')",
        (device_id)
    ).fetchone()
    _owner = _lock_row["owner_id"] if _lock_row else "probe_check"
    _conn.close()

    script = """"use auto";
function uploadFile(path){
  var url = "{UPLOAD_URL}";
  var res = http.postMultipart(url, {fileType: "txt", fileName: "layout.7z", file: open(path)});
  var result = JSON.parse(res.body.string());
  return result.data.filePath;
}
try {
  files.ensureDir("/sdcard/test/");
  var xmlPath = "/sdcard/test/probe_layout.xml";
  var zipPath = "/sdcard/test/probe_layout.7z";
  files.remove(xmlPath);
  files.remove(zipPath);
  files.write(xmlPath, dumpUiHierarchy(), "utf-8");
  zips.A("7z", zipPath, xmlPath);
  files.remove(xmlPath);
  var uploaded = uploadFile(zipPath);
  files.remove(zipPath);
  $p.__result__ = {status: "success", data: {zipPath: uploaded, screenW: device.width, screenH: device.height}};
} catch(e) {
  $p.__result__ = {status: "error", error: (e.message || String(e))};
}"""

    script = script.replace("{UPLOAD_URL}", settings.upload_url())
    params_json = json.dumps({"inject": {"probe_type": "plane"}}, ensure_ascii=False)
    try:
        result = subprocess.run(
            [sys.executable, action_py, "run", device_id, script, _owner, params_json],
            capture_output=True, text=True, timeout=60
        )
        output = result.stdout or ""
        try:
            parsed = json.loads(output)
            # 从 raw 中解析 Result: JSON
            raw = parsed.get("result", {}).get("raw", "")
            import re as _re2
            _m2 = _re2.search(r'Result:\s*(\{[\s\S]*\})', raw)
            result_data = {}
            if _m2:
                try:
                    result_data = json.loads(_m2.group(1))
                except:
                    pass
            data = result_data.get("data", {})
            xml_path = data.get("zipPath", data.get("xmlPath", ""))

            if xml_path:
                import tempfile, py7zr
                _tmp_dir = tempfile.mkdtemp(prefix="probe_")
                _tmp_7z = os.path.join(_tmp_dir, "probe.7z")
                dl = subprocess.run(
                    ["curl", "-s", "-o", _tmp_7z, "-w", "%{http_code}", "--max-time", "10",
                     settings.get_file_url(xml_path)],
                    capture_output=True, timeout=15
                )
                xml_content = ""
                if dl.stdout.strip().decode() == "200" and os.path.getsize(_tmp_7z) > 0:
                    with py7zr.SevenZipFile(_tmp_7z, mode='r') as _z:
                        _z.extractall(path=_tmp_dir)
                    for _f in os.listdir(_tmp_dir):
                        if _f.endswith(".xml"):
                            with open(os.path.join(_tmp_dir, _f), "r", encoding="utf-8") as _xf:
                                xml_content = _xf.read()
                            break
                    import shutil
                    shutil.rmtree(_tmp_dir, ignore_errors=True)
                else:
                    xml_content = dl.stdout.decode() if dl.stdout else ""
                # 保存完整 XML 到本地文件（原始 UI 数据，不做预处理截断）
                import hashlib
                _xml_hash = hashlib.md5(xml_content.encode()).hexdigest()[:12]
                _xml_local = f"data/probe/{_xml_hash}.xml"
                _project_root = os.path.dirname(os.path.dirname(os.path.dirname(os.path.dirname(os.path.dirname(os.path.abspath(__file__))))))
                _full_xml_path = os.path.join(_project_root, _xml_local)
                os.makedirs(os.path.dirname(_full_xml_path), exist_ok=True)
                with open(_full_xml_path, "w", encoding="utf-8") as _xf:
                    _xf.write(xml_content)
                print(json.dumps({"ok": True, "method": "probe-plane",
                                  "xmlPath": xml_path, "xmlLength": len(xml_content),
                                  "localPath": _full_xml_path,
                                  "xmlPreview": xml_content[:2000],
                                  "visibleTexts": _extract_visible_texts_from_xml(
                                      xml_content,
                                      data.get("screenW", 1080),
                                      data.get("screenH", 2340))},
                                 ensure_ascii=False))
            else:
                print(json.dumps({"ok": False, "error": "xmlPath not found", "detail": output[:200]}))
        except (json.JSONDecodeError, AttributeError) as e:
            print(json.dumps({"ok": False, "error": f"parse failed: {e}", "raw": output[:200]}))
    except subprocess.TimeoutExpired:
        print(json.dumps({"ok": False, "error": "timeout"}))
    except Exception as e:
        print(json.dumps({"ok": False, "error": str(e)[:200]}))



def cmd_probe_diff(device_id, before_json="[]"):
    """probe-diff: 操作前后页面 diff — 对比操作前快照与当前 visibleTexts，输出变化项。
    用法: probe-diff {device} '{before_json}'
      before_json = 操作前 probe-plane 返回的 visibleTexts JSON
    输出: {ok, added(新增文本), removed(消失文本), changed, total_before, total_after}
    用途: 探索页内操作(operation fun)验证 — 发现细微内容变化，生成后置 probe。
    """
    import json as _json
    import contextlib, io
    try:
        before = _json.loads(before_json) if isinstance(before_json, str) else before_json
    except Exception:
        before = []
    before_texts = set()
    for el in before if isinstance(before, list) else []:
        t = el.get("text", "") if isinstance(el, dict) else str(el)
        if t: before_texts.add(t)

    # 复用 probe-plane 拿当前 visibleTexts（重定向 stdout 捕获 JSON）
    buf = io.StringIO()
    with contextlib.redirect_stdout(buf):
        cmd_probe_plane(device_id)
    out = buf.getvalue().strip()
    try:
        cur = _json.loads(out.split(chr(10))[-1])
    except Exception:
        print(_json.dumps({"ok": False, "error": "probe-plane 结果解析失败", "raw": out[:200]}, ensure_ascii=False))
        return
    if not cur.get("ok"):
        print(_json.dumps({"ok": False, "error": cur.get("error", "probe-plane failed")}, ensure_ascii=False))
        return
    after_texts = set()
    for el in cur.get("visibleTexts", []):
        t = el.get("text", "")
        if t: after_texts.add(t)

    added = sorted(after_texts - before_texts)
    removed = sorted(before_texts - after_texts)
    print(_json.dumps({
        "ok": True,
        "added": added,
        "removed": removed,
        "changed": bool(added or removed),
        "total_before": len(before_texts),
        "total_after": len(after_texts),
    }, ensure_ascii=False))

def _extract_visible_texts_from_xml(xml_content, screen_w=1080, screen_h=2340):
    """从 UI XML 提取对用户可见且在屏幕内的文本节点。

    解决: probe-plane 返回完整 UI 层级树(含后台/离屏/滚动区节点),
    纯正则提取会把不可见文本误当当前页面。此函数只保留:
      - visible 属性为 true(默认 true)
      - bounds 解析成功且完全落在屏幕内(左上>0, 右下<=屏幕尺寸)
    返回结构化列表 [{text, bounds:[l,t,r,b], clickable}], 供 LLM 判断当前页面。
    """
    import re as _re
    nodes = _re.findall(r'<node[^>]*>', xml_content)
    result = []
    for n in nodes:
        a = dict(_re.findall(r'(\w+)="([^"]*)"', n))
        txt = a.get('text', '').strip()
        if not txt:
            continue
        # 🚫 2026-08-12: 用 visibleToUser 而非 visible —— visible 只判"节点在树中"，被遮挡/离屏的节点仍 visible=true
        #   visibleToUser=false 的节点(如底部Tab文本层/被覆盖层)对用户不可见，不应算当前页内容
        if a.get('visibleToUser', a.get('visible', 'true')) != 'true':
            continue
        m = _re.match(r'\[(\d+),(\d+)\]\[(\d+),(\d+)\]', a.get('bounds', ''))
        if not m:
            continue
        l, t, r, b = map(int, m.groups())
        # 排除负坐标(离屏/回收站项)和超出屏幕的节点
        if l < 0 or t < 0 or r > screen_w or b > screen_h:
            continue
        if r <= l or b <= t:
            continue
        result.append({"text": txt, "bounds": [l, t, r, b],
                       "clickable": a.get('clickable', 'false') == 'true'})
    return result

# ═══════════════════════════════════════════════
# changelog
# ═══════════════════════════════════════════════

def cmd_changelog(app="高德地图", limit="20"):
    conn = _get_db()
    conn.execute("CREATE TABLE IF NOT EXISTS meta_changelog (id INTEGER PRIMARY KEY AUTOINCREMENT,"
                 "app TEXT,layer TEXT,action TEXT,target_id TEXT,detail TEXT DEFAULT '{}',"
                 "session_id TEXT,created_at TEXT DEFAULT (datetime('now','localtime')))")
    rows = conn.execute(
        "SELECT id, layer, action, target_id, detail, session_id, created_at "
        "FROM meta_changelog WHERE app=? ORDER BY id DESC LIMIT ?", (app, int(limit))
    ).fetchall()
    conn.close()
    items = [{"id": r[0], "layer": r[1], "action": r[2], "target": r[3],
              "detail": json.loads(r[4]), "session": r[5], "time": r[6]} for r in rows]
    print(json.dumps(items, ensure_ascii=False))


# ═══════════════════════════════════════════════
# ═══════════════════════════════════════════════
# 新探针命令体系: probe-point / probe-line / probe-plane
# ═══════════════════════════════════════════════

def cmd_probe_point(device_id, app_id, probe_type, target_id=""):
    """probe-point: 跑单个探针。
    用法: probe-point {device} {app_id} {type} [target]
    type: app / page / fun / pre
    例: probe-point 58 高德地图 page home_recommend
        probe-point 58 高德地图 app
        probe-point 58 高德地图 fun 9
    委托给 cmd_run_probe，统一使用 try-catch 包装。
    """
    if probe_type == "app":
        cmd_run_probe(device_id, "app", app_id)
    elif probe_type == "page":
        if not target_id:
            print(json.dumps({"ok": False, "error": f"probe-point {probe_type} requires target_id"}))
            return
        cmd_run_probe(device_id, probe_type, target_id)
    else:
        print(json.dumps({"ok": False, "error": f"unknown probe type: {probe_type}"}))


def cmd_run_line_probe(device_id, app_id):
    """probe-line: 跑App所有页面探针，一次提交。
    合成：App探针 + 所有已知页面探针 → 单次脚本提交到设备
    返回结构化结果：{app_hit, results, hits, current_page}
    
    层级约束：App探针先跑，不命中则跳过页面探针。
    """
    conn = _get_db()
    
    # 读 App 探针
    r = conn.execute("SELECT l2_app_probe FROM meta_app WHERE app_id=?", (app_id,)).fetchone()
    app_probe = r[0] if r else None
    
    # 读所有页面探针
    pages = conn.execute("SELECT page_id, l2_probe FROM meta_page WHERE app_id=?", (app_id,)).fetchall()
    conn.close()
    
    if not app_probe:
        print(json.dumps({"ok": False, "error": "app probe not found for app_id=" + app_id}))
        return
    
    # 合成JS：单次提交，层级约束
    lines = ["try {"]
    lines.append("  var r = {};")
    
    # App探针
    lines.append(f"  r['__app__'] = (function(){{")
    lines.append(f"    try {{ return Boolean({app_probe}); }}")
    lines.append(f"    catch(e) {{ return false; }}")
    lines.append(f"  }})();")
    
    lines.append("  if (!r['__app__']) {")
    lines.append("    console.log('ReturnResult:' + JSON.stringify({app_hit: false, results: r, hits: []}));");
    lines.append("  } else {")
    
    # 页面探针
    for page_id, probe in pages:
        if not probe:
            continue
        lines.append(f"    r['{page_id}'] = (function(){{")
        lines.append(f"      try {{ return Boolean({probe}); }}")
        lines.append(f"      catch(e) {{ return false; }}")
        lines.append(f"    }})();")
    
    # 计算hits
    lines.append("    var hits = Object.keys(r).filter(function(k){ return k !== '__app__' && r[k]; });")
    lines.append("    console.log('ReturnResult:' + JSON.stringify({app_hit: true, results: r, hits: hits}));");
    lines.append("  }")
    lines.append("} catch(e) {")
    lines.append("  console.log('ReturnResult:' + JSON.stringify({error: (e.message || String(e))}));");
    lines.append("}")
    
    wrapped = "\n".join(lines)
    
    # Submit到设备
    action_py = infra_script("device", "cmd_action.py")
    # 动态获取当前锁的 owner_id
    _conn = _get_db()
    _lock_row = _conn.execute(
        "SELECT owner_id FROM device_action_gate WHERE device_id=? AND status='locked' AND expires_at>=datetime('now','localtime')",
        (device_id)
    ).fetchone()
    _owner = _lock_row["owner_id"] if _lock_row else "probe_check"
    _conn.close()
    params_json = json.dumps({"inject": {"probe_type": "line", "app_id": app_id}}, ensure_ascii=False)
    try:
        result = subprocess.run(
            [sys.executable, action_py, "run", device_id, wrapped, _owner, params_json],
            capture_output=True, text=True, timeout=45
        )
        output = result.stdout or ""
        try:
            parsed = json.loads(output)
            if parsed.get("ok"):
                result_data = parsed.get("result", {})
                out = {
                    "ok": True,
                    "app_hit": result_data.get("app_hit", False),
                    "results": result_data.get("results", {}),
                    "hits": result_data.get("hits", []),
                }
                hits = out["hits"]
                if len(hits) == 1:
                    out["multi_hit"] = False
                    out["current_page"] = hits[0]
                elif len(hits) > 1:
                    out["multi_hit"] = True
                else:
                    out["multi_hit"] = False
                print(json.dumps(out, ensure_ascii=False))
            else:
                print(json.dumps({"ok": False, "error": "device submit failed", "detail": output[:200]}))
        except (json.JSONDecodeError, AttributeError) as e:
            print(json.dumps({"ok": False, "error": f"parse failed: {e}", "raw": output[:200]}))
    except subprocess.TimeoutExpired:
        print(json.dumps({"ok": False, "error": "timeout"}))
    except Exception as e:
        print(json.dumps({"ok": False, "error": str(e)[:200]}))


# ═══════════════════════════════════════════════
# 入口
# ═══════════════════════════════════════════════



# ═══════════════════════════════════════════════
# 弹窗命令（2026-07-07 新增）
# ═══════════════════════════════════════════════


def cmd_add_experience(exp_json, session_id=""):
    """新增经验 — 记录问题/操作经验/业务经验（探索/执行中动态积累）
    用法: add-experience '{json}'
    json: {category, content, scene, app_id, source}
    category: 问题 / 操作经验 / 业务经验"""
    exp = json.loads(exp_json)
    conn = _get_db()
    conn.execute("""INSERT INTO experience (category, content, scene, app_id, source)
                    VALUES (?,?,?,?,?)""",
                 (exp.get("category","经验"), exp.get("content",""), exp.get("scene",""),
                  exp.get("app_id",""), exp.get("source","")))
    conn.commit()
    exp_id = conn.execute("SELECT last_insert_rowid()").fetchone()[0]
    conn.close()
    log_info("EXPLORE", "新增经验", exp_id=exp_id, category=exp.get("category"), app_id=exp.get("app_id"))
    print(json.dumps({"ok": True, "exp_id": exp_id}))


def cmd_get_experiences(category=None, app_id=None, offset=0, limit=10):
    """查询经验（使用）— 按分类/app过滤 + 分页(游标推进, LLM逐条判断)
    用法: get-experiences [category] [app_id] [offset] [limit]
    返回: {ok, total, offset, limit, rows}  total=总条数(判断是否还有下一页)"""
    conn = _get_db()
    conn.row_factory = sqlite3.Row
    where = " WHERE 1=1"
    params = []
    if category:
        where += " AND category=?"
        params.append(category)
    if app_id:
        where += " AND app_id=?"
        params.append(app_id)
    total = conn.execute("SELECT COUNT(*) FROM experience" + where, params).fetchone()[0]
    rows = conn.execute("SELECT * FROM experience" + where + " ORDER BY exp_id DESC LIMIT ? OFFSET ?",
                        params + [int(limit), int(offset)]).fetchall()
    conn.close()
    print(json.dumps({"ok": True, "total": total, "offset": int(offset), "limit": int(limit),
                      "rows": [dict(r) for r in rows]}, ensure_ascii=False))


def cmd_add_popup(popup_json, session_id=""):
    """add-popup: 注册一个新弹窗到meta_popup"""
    popup = json.loads(popup_json)
    conn = _get_db()
    conn.execute("""INSERT INTO meta_popup (app_id, name, scope_type, page_id, trigger_type, trigger_fun_id, probe, description)
                    VALUES (?,?,?,?,?,?,?,?)""",
                 (popup["app_id"], popup["name"], popup.get("scope_type", "app"),
                  popup.get("page_id"), popup.get("trigger_type", "auto"),
                  popup.get("trigger_fun_id"), popup["probe"],
                  popup.get("description")))
    popup_id = conn.execute("SELECT last_insert_rowid()").fetchone()[0]
    app_id = popup["app_id"]
    if app_id:
        _changelog(app_id, "L2", "add_popup", popup.get("page_id") or app_id,
                   json.dumps({"popup_id": popup_id, "name": popup["name"]}, ensure_ascii=False),
                   session_id, conn=conn)
    conn.commit()
    _regenerate_nav_map(app_id, conn)
    conn.close()
    print(json.dumps({"ok": True, "popup_id": popup_id}))


def cmd_get_popup(popup_id_str):
    """get-popup: 查询单个弹窗状态（[@Popup:xxx].get 底层, 契约补全 ）。
    用法: get-popup {popup_id} → {popup_id, app_id, name, scope_type, page_id, trigger_type, trigger_fun_id, probe, description}"""
    conn = _get_db()
    r = conn.execute("""
        SELECT popup_id, app_id, name, scope_type, page_id,
               trigger_type, trigger_fun_id, probe, description
        FROM meta_popup WHERE popup_id=?
    """, (int(popup_id_str),)).fetchone()
    conn.close()
    if not r:
        print(json.dumps({}))
        return
    print(json.dumps(dict(r), ensure_ascii=False))


def cmd_get_funs_by_popup(popup_id_str):
    """get-funs-by-popup: 查询某个弹窗的所有关闭fun"""
    conn = _get_db()
    funs = conn.execute(
        "SELECT fun_id, page_id, l1_name, fun_type, l2_action "
        "FROM meta_fun WHERE popup_close_id=? ORDER BY fun_id",
        (int(popup_id_str),)
    ).fetchall()
    conn.close()
    if not funs:
        print(json.dumps({"ok": True, "funs": []}))
        return
    result = []
    for f in funs:
        result.append({
            "fun_id": f["fun_id"], "page_id": f["page_id"],
            "name": f["l1_name"], "type": f["fun_type"],
            "action": f["l2_action"]
        })
    print(json.dumps({"ok": True, "funs": result}, ensure_ascii=False))


def cmd_probe_popup_line(device_id, app_id):
    """probe-popup-line: 跑App所有弹窗探针，一次提交"""
    conn = _get_db()
    popups = conn.execute(
        "SELECT popup_id, name, probe FROM meta_popup WHERE app_id=? AND probe IS NOT NULL AND probe != ''",
        (app_id)
    ).fetchall()
    conn.close()

    if not popups:
        print(json.dumps({"ok": True, "popup_hits": []}))
        return

    lines = ['"use auto";']
    lines.append("var r = {};")
    for popup_id, name, probe in popups:
        safe_key = f"p{popup_id}"
        # Wrap probe in try-catch
        lines.append(f"r['{safe_key}'] = (function(){{ try {{ return Boolean({probe}); }} catch(e) {{ return false; }} }})();")

    lines.append("var hits = [];")
    lines.append("Object.keys(r).forEach(function(k){ if(r[k]) hits.push(k); });")
    lines.append("$p.__result__ = {status: 'success', data: {popup_hits: hits, results: r}};")

    wrapped = "\n".join(lines)

    action_py = infra_script("device", "cmd_action.py")
    _conn = _get_db()
    _lock_row = _conn.execute(
        "SELECT owner_id FROM device_action_gate WHERE device_id=? AND status='locked' AND expires_at>=datetime('now','localtime')",
        (device_id)
    ).fetchone()
    _owner = _lock_row["owner_id"] if _lock_row else "probe_check"
    _conn.close()
    params_json = json.dumps({"inject": {"probe_type": "popup-line"}}, ensure_ascii=False)
    try:
        result = subprocess.run(
            [sys.executable, action_py, "run", device_id, wrapped, _owner, params_json],
            capture_output=True, text=True, timeout=45
        )
        output = result.stdout or ""
        try:
            parsed = json.loads(output)
            if parsed.get("ok"):
                result_data = parsed.get("_result_detail", {}).get("data", {})
                popup_hits = result_data.get("popup_hits", [])
                out = {"ok": True, "popup_hits": popup_hits}
                print(json.dumps(out, ensure_ascii=False))
            else:
                print(json.dumps({"ok": False, "error": parsed.get("error", "submit failed")}))
        except (json.JSONDecodeError, AttributeError) as e:
            print(json.dumps({"ok": False, "error": f"parse failed: {e}", "raw": output[:200]}))
    except Exception as e:
        print(json.dumps({"ok": False, "error": str(e)[:200]}))

CMDS = {
    "get-pages": cmd_get_pages, "get-apps": cmd_get_apps, "add-app": cmd_add_app, "add-page": cmd_add_page,
    "set-profile": cmd_set_profile, "get-profile": cmd_get_profile, "set-app-stage": cmd_set_app_stage,
    "get-funs": cmd_get_funs, "add-fun": cmd_add_fun,
    "get-reachable": cmd_get_reachable, "add-reachable": cmd_add_reachable,
    
    "set-explore-status": cmd_set_explore_status,
    "set-app-default-page": cmd_set_app_default_page,
    "set-app-desc": cmd_set_app_desc,
    "get-explore-status": cmd_get_explore_status,
    "get-elements": cmd_get_elements, "add-element": cmd_add_element,
    "update-element": cmd_update_element,
    "query-log": cmd_query_log,
    "get-page": cmd_get_page,
    "get-nav-map": cmd_get_nav_map,
    "changelog": cmd_changelog,
    "set-fun-test-status": cmd_set_fun_test_status,
    "set-probe": cmd_set_probe,
    "get-probe": cmd_get_probe,
    "run-probe": cmd_run_probe,
    "probe-point": cmd_probe_point,
    "probe-line": cmd_run_line_probe,
    "probe-plane": cmd_probe_plane,
    "probe-diff": cmd_probe_diff,
    "perceive": cmd_probe_plane,
    "add-popup": cmd_add_popup,
    "probe-popup-line": cmd_probe_popup_line,
    "get-funs-by-popup": cmd_get_funs_by_popup,
    "get-popup": cmd_get_popup,
    "get-app": cmd_get_app,
    "add-experience": cmd_add_experience, "get-experiences": cmd_get_experiences,
}

HELP = """用法: python3 cmd_meta.py {命令} [参数...]

L1:
  get-pages [app]                  查所有页面(DB版)
  add-page '{json}' [session_id]   添加页面(自动更新nav_map)

L2:
  get-funs {page_id}               查页面操作(DB版)
  add-fun {page_id} '{json}' [session_id]  添加操作(自动更新nav_map)
  get-identify {page_id}           查识别规则
  add-identify {page_id} '{json}' [session_id]  更新识别规则
  get-elements {page_id}           查页面元素
  add-element {page_id} '{json}' [session_id]  添加元素（json字段: id,text,bounds,priority,type,path,resource_id）
  get-reachable {page_id}          查跳转路径
  add-reachable {page_id} {target} {by} [session_id]  添加跳转
  get-page {page_id}               查页面完整数据
  get-explore-status [app]         查所有页面探索状态
  set-explore-status {page_id} {status} [session_id]
  get-nav-map [app]                查L1导航图(纯文本)

probe:
  set-probe {page|fun|pre|app} {id} '{js}'  写入探针（app类型存 meta_app.l2_app_probe）
  get-probe {page|fun|pre|app} {id}         读取探针
  probe-point {device} {app_id} {type} [target]  跑单个探针（type: app/page/fun/pre）
  probe-line {device} {app_id}             跑App所有页面探针矩阵，一次提交
  probe-plane {device}             全页感知（截图+XML+OCR），探针矩阵兜底（别名: perceive）

popup:
  add-popup '{json}'              注册弹窗到meta_popup
  probe-popup-line {device} {app}  跑App所有弹窗探针，一次提交
  get-funs-by-popup {popup_id}     查询弹窗的所有关闭fun

changelog:
  changelog [app] [limit]          查变更记录

app 画像(生命周期):
  set-profile {app_id} '{json}'    写入语义画像 + 置 profile_confirmed(含确认)
  set-app-desc {app_id} '{desc}'   更新 app 详细描述(meta_app.l1_description)
  get-profile {app_id}             读画像 JSON
  set-app-stage {app_id} {stage}  推进生命周期(created/profile_pending/profile_confirmed/exploring/done)
"""


if __name__ == "__main__":
    if len(sys.argv) < 2 or sys.argv[1] not in CMDS:
        print(HELP, file=sys.stderr)
        sys.exit(1)
    cmd = sys.argv[1]
    args = sys.argv[2:]
    log_info("META", f"元信息命令: {cmd}", device_id=args[0] if args else "")

    handlers = {
        "get-pages": lambda: cmd_get_pages(*args if args else ("高德地图")),
        "get-explore-status": lambda: cmd_get_explore_status(*args if args else ("高德地图")),
        "get-nav-map": lambda: cmd_get_nav_map(*args if args else ("高德地图")),
        "changelog": lambda: cmd_changelog(*args if args else ("高德地图", "20")),
        "get-apps": lambda: cmd_get_apps(),
    }
    if cmd in handlers:
        handlers[cmd]()
    elif cmd == "get-funs":
        # get-funs <queryType> <id>（fun|page|app）或单参数兼容（数字=fun_id, 否则=page_id）
        CMDS[cmd](*args[:2] if len(args) >= 2 else (args[0], None))
    elif cmd in ("get-identify", "get-reachable", "get-elements", "get-page", "get-app", "get-popup"):
        CMDS[cmd](args[0])
    elif cmd == "add-app":
        CMDS[cmd](args[0] if args else "{}")
    elif cmd in ("add-page", "set-explore-status"):
        CMDS[cmd](*args[:2] if len(args) >= 2 else (args[0], ""))
    elif cmd in ("add-fun", "add-element", "add-identify"):
        CMDS[cmd](*args[:3] if len(args) >= 3 else (args[0], args[1], ""))
    elif cmd == "add-reachable":
        CMDS[cmd](*args[:4] if len(args) >= 4 else (args[0], args[1], args[2], ""))
    elif cmd in ("set-fun-test-status"):
        CMDS[cmd](args[0], args[1])
    elif cmd in ("set-profile", "set-app-stage"):
        CMDS[cmd](*args[:3] if len(args) >= 3 else (args[0], args[1], ""))
    elif cmd == "get-profile":
        CMDS[cmd](args[0])
    elif cmd == "set-app-default-page":
        CMDS[cmd](*args[:2] if len(args) >= 2 else (args[0], ""))
    elif cmd == "update-element":
        CMDS[cmd](*args[:3] if len(args) >= 3 else (args[0], args[1], ""))
    elif cmd == "set-probe":
        CMDS[cmd](*args[:3] if len(args) >= 3 else (args[0], args[1], ""))
    elif cmd == "get-probe":
        CMDS[cmd](args[0], args[1])
    elif cmd == "run-probe":
        CMDS[cmd](args[0], args[1], args[2])
    elif cmd == "probe-point":
        # probe-point {device} {app_id} {type} [target]
        if len(args) >= 4:
            CMDS[cmd](args[0], args[1], args[2], args[3])
        elif len(args) == 3:
            CMDS[cmd](args[0], args[1], args[2], "")
        else:
            print("用法: probe-point {device} {app_id} {type} [target]", file=sys.stderr)
            sys.exit(1)
    elif cmd == "probe-line":
        CMDS[cmd](args[0], args[1])
    elif cmd in ("probe-plane", "perceive"):
        CMDS[cmd](args[0])
    elif cmd == "probe-diff":
        CMDS[cmd](args[0], args[1] if len(args) >= 2 else "[]")
    elif cmd == "add-popup":
        CMDS[cmd](args[0], args[1] if len(args) >= 2 else "")
    elif cmd == "probe-popup-line":
        CMDS[cmd](args[0], args[1])
    elif cmd == "get-funs-by-popup":
        CMDS[cmd](args[0])
    elif cmd == "query-log":
        CMDS[cmd](*args[:2] if len(args) >= 2 else (args[0], "20"))
    elif cmd == "add-experience":
        CMDS[cmd](*args[:1] if args else ("{}"))
    elif cmd == "get-experiences":
        # get-experiences [category] [app_id] [offset] [limit]
        CMDS[cmd](*args[:4] if len(args) >= 4 else (*args[:3], 10) if len(args) >= 3 else (*args[:2], 0, 10) if len(args) >= 2 else (args[0], None, 0, 10) if args else (None, None, 0, 10))
