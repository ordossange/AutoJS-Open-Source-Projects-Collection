"""infrastructure/db/meta_repo — 元信息数据访问层（return 版，从 cmd_meta 抽取）

业务层直接调用（无 print JSON 契约）。保留 scripte 脚本作 LLM/CLI 兼容。
"""

import json
from datetime import datetime

from . import get_db, rows_to_dicts
from ..log import log_info


# ── app ──

def get_apps():
    """全部已注册 app → [{app_id, name, package}]"""
    conn = get_db()
    rows = conn.execute("SELECT app_id, l1_name, l2_package FROM meta_app ORDER BY app_id").fetchall()
    conn.close()
    return [{"app_id": r["app_id"], "name": r["l1_name"], "package": r["l2_package"] or ""} for r in rows]


def get_app(app_id):
    """单 app 认知 → dict（含 profile/explore_status/nav_map）"""
    conn = get_db()
    r = conn.execute("""SELECT app_id, l1_name, l1_description, l2_package,
                        l2_default_page_id, l1_profile, l1_nav_map, l2_explore_status, l2_app_probe
                        FROM meta_app WHERE app_id=?""", (app_id,)).fetchone()
    conn.close()
    if not r:
        return {}
    result = dict(r)
    result["default_page_id"] = r["l2_default_page_id"]
    result["profile"] = r["l1_profile"]
    result["explore_status"] = r["l2_explore_status"]
    result["app_probe"] = r["l2_app_probe"]
    return result


def add_app(app_id, package="", description="", profile="", stage="created"):
    """注册 app → 返回 (app_id, existed)"""
    conn = get_db()
    exists = conn.execute("SELECT app_id FROM meta_app WHERE app_id=?", (app_id,)).fetchone()
    if exists:
        conn.close()
        return app_id, True
    conn.execute("""INSERT INTO meta_app (app_id, l1_name, l2_package, l1_description, l1_profile, l2_explore_status)
                    VALUES (?,?,?,?,?,?)""",
                 (app_id, app_id, package, description, profile, stage))
    conn.commit()
    conn.close()
    return app_id, False


def set_app_stage(app_id, stage):
    conn = get_db()
    conn.execute("UPDATE meta_app SET l2_explore_status=?, updated_at=datetime('now','localtime') WHERE app_id=?",
                 (stage, app_id))
    conn.commit()
    conn.close()


def set_app_default_page(app_id, page_id):
    conn = get_db()
    conn.execute("UPDATE meta_app SET l2_default_page_id=?, updated_at=datetime('now','localtime') WHERE app_id=?",
                 (page_id, app_id))
    conn.commit()
    conn.close()


def set_app_probe(app_id, probe_script):
    """app 探针写入"""
    conn = get_db()
    conn.execute("UPDATE meta_app SET l2_app_probe=?, updated_at=datetime('now','localtime') WHERE app_id=?",
                 (probe_script, app_id))
    conn.commit()
    conn.close()


def get_app_probe(app_id):
    conn = get_db()
    r = conn.execute("SELECT l2_app_probe FROM meta_app WHERE app_id=?", (app_id,)).fetchone()
    conn.close()
    return r[0] if r else None


# ── page ──

def get_pages(app_id):
    conn = get_db()
    rows = conn.execute("SELECT page_id, l1_name, l1_description, l2_explore_status, l2_probe "
                        "FROM meta_page WHERE app_id=? ORDER BY page_id", (app_id,)).fetchall()
    conn.close()
    return rows_to_dicts(rows)


def get_page(page_id):
    conn = get_db()
    r = conn.execute("""SELECT page_id, l1_name, l1_description, l1_funs_desc,
                        l2_explore_status, l2_probe, l2_ui_elements, l2_page_popups
                        FROM meta_page WHERE page_id=?""", (page_id,)).fetchone()
    conn.close()
    if not r:
        return {}
    result = dict(r)
    result["ui_elements"] = json.loads(r["l2_ui_elements"] or "[]")
    result["popups"] = json.loads(r["l2_page_popups"] or "[]")
    return result


def add_page(page_id, app_id, name="", description="", status="discovered"):
    conn = get_db()
    exists = conn.execute("SELECT page_id FROM meta_page WHERE page_id=?", (page_id,)).fetchone()
    if exists:
        conn.close()
        return page_id, True
    conn.execute("""INSERT INTO meta_page (page_id, app_id, l1_name, l1_description, l2_explore_status)
                    VALUES (?,?,?,?,?)""",
                 (page_id, app_id, name or page_id, description, status))
    conn.commit()
    conn.close()
    return page_id, False


def set_page_probe(page_id, probe_script):
    conn = get_db()
    conn.execute("UPDATE meta_page SET l2_probe=?, updated_at=datetime('now','localtime') WHERE page_id=?",
                 (probe_script, page_id))
    conn.commit()
    conn.close()


def get_page_probe(page_id):
    conn = get_db()
    r = conn.execute("SELECT l2_probe FROM meta_page WHERE page_id=?", (page_id,)).fetchone()
    conn.close()
    return r[0] if r else None


def set_page_status(page_id, status):
    conn = get_db()
    conn.execute("UPDATE meta_page SET l2_explore_status=?, updated_at=datetime('now','localtime') WHERE page_id=?",
                 (status, page_id))
    conn.commit()
    conn.close()


# ── fun ──

def get_funs(query_type="fun", target=None):
    """查 fun。query_type: fun|page|app；单参数兼容（数字=fun_id，否则=page_id）"""
    conn = get_db()
    if target is None:
        if str(query_type).isdigit():
            query_type, target = "fun", query_type
        else:
            query_type, target = "page", query_type
    sel = """SELECT fun_id, page_id, app_id, l1_name, fun_type, l2_action, l2_speed_time,
                    l2_target_page, l2_steps, l2_params, l2_return_schema
             FROM meta_fun WHERE %s=? ORDER BY fun_id"""
    if query_type == "fun":
        rows = conn.execute(sel % "fun_id", (int(target),)).fetchall()
    elif query_type == "app":
        rows = conn.execute(sel % "app_id", (target,)).fetchall()
    else:
        rows = conn.execute(sel % "page_id", (target,)).fetchall()
    conn.close()
    result = []
    for r in rows:
        item = {"fun_id": r["fun_id"], "name": r["l1_name"], "type": r["fun_type"], "fun_type": r["fun_type"]}
        if r["page_id"]:
            item["page_id"] = r["page_id"]
        if r["app_id"]:
            item["app_id"] = r["app_id"]
        if r["l2_action"]:
            item["action"] = r["l2_action"]
            item["l2_action"] = r["l2_action"]
        if r["l2_speed_time"]:
            item["speed_time"] = r["l2_speed_time"]
        if r["l2_target_page"]:
            item["target_page"] = r["l2_target_page"]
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
    return result


def add_fun(page_id, fun: dict):
    """建 fun（return fun_id）。page_id 空=app 级 fun（须 fun.app_id）。"""
    conn = get_db()
    test_status = fun.get("explore_status", "discovered")
    if page_id:
        page_app = conn.execute("SELECT app_id FROM meta_page WHERE page_id=?", (page_id,)).fetchone()
        app_id = page_app[0] if page_app and page_app[0] else (fun.get("app_id") or "")
    else:
        app_id = fun.get("app_id") or ""
    cur = conn.execute("""INSERT INTO meta_fun (page_id, app_id, l1_name, l1_description, fun_type, l2_action,
                          l2_speed_time, l2_target_page, l2_steps, l2_params, l2_return_schema,
                          l2_explore_status, l2_last_verified_at)
                          VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)""",
                       (page_id, app_id, fun.get("name"), fun.get("description") or fun.get("name"),
                        fun.get("fun_type", "operation"), fun.get("action"), fun.get("speed_time", 3),
                        fun.get("target_page"),
                        json.dumps(fun.get("steps", []), ensure_ascii=False),
                        json.dumps(fun.get("params", []), ensure_ascii=False),
                        json.dumps(fun.get("return_schema") or [], ensure_ascii=False),
                        test_status,
                        datetime.now().strftime("%Y-%m-%d %H:%M:%S") if test_status == "verified" else None))
    fun_id = cur.lastrowid
    if app_id:
        regenerate_nav_map(app_id, conn)
    conn.commit()
    conn.close()
    log_info("EXPLORE", f"生成fun fun_id={fun_id} name={fun.get('name')} fun_type={fun.get('fun_type', 'operation')} "
                        f"app_id={app_id} page_id={page_id}")
    return fun_id


def set_fun_test_status(fun_id, status):
    conn = get_db()
    conn.execute("UPDATE meta_fun SET l2_explore_status=?, l2_last_verified_at=?, updated_at=? WHERE fun_id=?",
                 (status, datetime.now().strftime("%Y-%m-%d %H:%M:%S"), datetime.now().strftime("%Y-%m-%d %H:%M:%S"), int(fun_id)))
    conn.commit()
    conn.close()


# ── nav_map ──

def _params_label(l2_params):
    if not l2_params:
        return ""
    try:
        ps = json.loads(l2_params) if isinstance(l2_params, str) else l2_params
    except Exception:
        return ""
    if not isinstance(ps, list) or not ps:
        return ""
    return " 参数=" + ",".join(str(p.get("name", "?")) for p in ps if isinstance(p, dict))


def regenerate_nav_map(app_id, conn=None):
    """生成 nav_map（return 文本，并回写 meta_app.l1_nav_map）"""
    close = conn is None
    if close:
        conn = get_db()
    app = conn.execute("SELECT l1_name, l1_description, l2_package, l2_default_page_id FROM meta_app WHERE app_id=?",
                       (app_id,)).fetchone()
    if not app:
        if close:
            conn.close()
        return ""
    pages_raw = conn.execute("SELECT page_id, l1_name, l2_explore_status FROM meta_page WHERE app_id=? ORDER BY page_id",
                             (app_id,)).fetchall()
    funs_raw = conn.execute("""SELECT fun_id, page_id, app_id, fun_type, l1_name, l1_description,
                               l2_target_page, l2_explore_status, l2_params FROM meta_fun ORDER BY fun_id""").fetchall()
    pages = {r["page_id"]: r for r in pages_raw}
    funs = [dict(r) for r in funs_raw]
    page_funs = {}
    for f in funs:
        page_funs.setdefault(f["page_id"], []).append(f)
    popups = conn.execute("SELECT popup_id, name, description, scope_type, page_id FROM meta_popup WHERE app_id=?",
                          (app_id,)).fetchall()
    popup_map = {r["name"]: {"name": r["name"], "description": r["description"] or "",
                             "scope_type": r["scope_type"], "page_id": r["page_id"]} for r in popups}
    lines = []
    lines.append(f"{app['l1_name']} ({app['l2_package']}) — {app['l1_description']}")
    lines.append("")
    app_funs = [f for f in funs if f.get("app_id") == app_id and (f["fun_type"] in ("app_open", "app_close") or not f.get("page_id"))]
    default_page = app["l2_default_page_id"]
    default_pname = pages[default_page]["l1_name"] if default_page and default_page in pages else (default_page or "")
    if app_funs:
        lines.append("■ App级能力")
        for f in app_funs:
            if f["fun_type"] in ("operation", "app_open", "app_close"):
                v = "" if f["l2_explore_status"] == "verified" else "(未验证)"
                line = f"    · 功能: [FUN:{f['fun_id']}] {f['l1_name']} {v}" + \
                       (f" — {f['l1_description']}" if f.get('l1_description') else '') + \
                       _params_label(f.get("l2_params") or "")
                if (f["fun_type"] in ("app_open") or "打开" in f["l1_name"]) and default_pname:
                    line += f" → 落地 [{default_pname}]"
                lines.append(line)
        lines.append("")
    for pid in sorted(pages.keys()):
        p = pages[pid]
        if not pid:
            continue
        lines.append(f"■ 页面: {p['l1_name']} [PAGE:{pid}|{p['l2_explore_status']}]")
        f_list = [f for f in page_funs.get(pid, []) if f.get("app_id") == app_id and f["fun_type"] not in ("app_open", "app_close")]
        for f in f_list:
            if f["fun_type"] == "navigation" and f.get("l2_target_page") and f["l2_target_page"] != pid:
                tp = pages.get(f["l2_target_page"])
                tname = tp["l1_name"] if tp else f["l2_target_page"]
                lines.append(f"    · 跳转: [FUN:{f['fun_id']}] {f['l1_name']} → {tname} [PAGE:{f['l2_target_page']}]" +
                             (f" — {f['l1_description']}" if f.get('l1_description') else '') + _params_label(f.get("l2_params") or ""))
            elif f["fun_type"] in ("operation", "app_open", "app_close"):
                v = "" if f["l2_explore_status"] == "verified" else "(未验证)"
                lines.append(f"    · 功能: [FUN:{f['fun_id']}] {f['l1_name']} {v}" +
                             (f" — {f['l1_description']}" if f.get('l1_description') else '') + _params_label(f.get("l2_params") or ""))
        for pname, pop in popup_map.items():
            scope = pop.get("scope_type", "")
            ppid = pop.get("page_id", "")
            if scope == "app" or (scope == "page" and ppid == pid):
                lines.append(f"    ⚠ 弹窗: {pname} — {pop.get('description', '') or ''}")
        lines.append("")
    nav_text = "\n".join(lines)
    for pid, p_data in pages.items():
        fun_lines = []
        for f in page_funs.get(pid, []):
            if f["fun_type"] == "operation" or (f["fun_type"] == "navigation" and f.get("l2_target_page") and f["l2_target_page"] != pid):
                fun_lines.append(f"[FUN:{f['fun_id']}] {f['l1_name']}")
        conn.execute("UPDATE meta_page SET l1_funs_desc=?, updated_at=datetime('now','localtime') WHERE page_id=?",
                     ("\n".join(fun_lines), pid))
    conn.execute("UPDATE meta_app SET l1_nav_map=?, updated_at=datetime('now','localtime') WHERE app_id=?", (nav_text, app_id))
    conn.commit()
    if close:
        conn.close()
    return nav_text
