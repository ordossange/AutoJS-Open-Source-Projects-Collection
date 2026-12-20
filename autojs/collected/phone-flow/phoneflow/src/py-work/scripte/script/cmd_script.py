"""
脚本管理 — 脚本元数据CRUD + 文件路径查询
用法: python3 cmd_script.py {命令} [参数...]
"""
import sys, json, os, sqlite3
from pathlib import Path

BASE = Path(__file__).parent.parent.parent.parent.parent
DB_PATH = os.environ.get("PHONEFLOW_DB_PATH", str(BASE / "data" / "phoneflow.db"))
SCRIPTS_DIR = BASE / "data" / "scripts"


def _get_db():
    conn = sqlite3.connect(str(DB_PATH))
    conn.execute("""
        CREATE TABLE IF NOT EXISTS script_info (
            id INTEGER PRIMARY KEY AUTOINCREMENT,
            name TEXT NOT NULL,
            app TEXT NOT NULL,
            type TEXT NOT NULL,
            version TEXT DEFAULT '1.0',
            description TEXT DEFAULT '',
            file_path TEXT NOT NULL,
            doc_path TEXT,
            params_schema TEXT DEFAULT '{}',
            tags TEXT DEFAULT '[]',
            created_at TEXT DEFAULT (datetime('now','localtime')),
            updated_at TEXT DEFAULT (datetime('now','localtime')),
            UNIQUE(name, app)
        )
    """)
    conn.execute("""
        CREATE TABLE IF NOT EXISTS script_version (
            id INTEGER PRIMARY KEY AUTOINCREMENT,
            script_id INTEGER NOT NULL,
            version TEXT NOT NULL,
            changelog TEXT DEFAULT '',
            created_at TEXT DEFAULT (datetime('now','localtime')),
            FOREIGN KEY (script_id) REFERENCES script_info(id)
        )
    """)
    conn.commit()
    # 旧表迁移：加 doc_path 列
    try:
        conn.execute("ALTER TABLE script_info ADD COLUMN doc_path TEXT")
        conn.commit()
    except sqlite3.OperationalError:
        pass  # 列已存在
    return conn


def cmd_list(app="", type_filter=""):
    conn = _get_db()
    sql = "SELECT id, name, app, type, version, description, file_path FROM script_info"
    params = []
    conds = []
    if app:
        conds.append("app=?")
        params.append(app)
    if type_filter:
        conds.append("type=?")
        params.append(type_filter)
    if conds:
        sql += " WHERE " + " AND ".join(conds)
    sql += " ORDER BY app, name"
    rows = conn.execute(sql, params).fetchall()
    result = []
    for r in rows:
        exists = Path(str(SCRIPTS_DIR / r[6])).exists()
        result.append({
            "id": r[0], "name": r[1], "app": r[2],
            "type": r[3], "version": r[4],
            "desc": r[5], "file_ok": exists
        })
    print(json.dumps(result, ensure_ascii=False))


def cmd_info(name, app):
    conn = _get_db()
    row = conn.execute(
        "SELECT * FROM script_info WHERE name=? AND app=?", (name, app)
    ).fetchone()
    if not row:
        print(json.dumps({"error": "not found"}, ensure_ascii=False))
        return
    # 读文件内容
    file_path = SCRIPTS_DIR / row[6]
    content = ""
    if file_path.exists():
        content = file_path.read_text(encoding="utf-8")[:2000]
    print(json.dumps({
        "id": row[0], "name": row[1], "app": row[2],
        "type": row[3], "version": row[4], "desc": row[5],
        "file_path": row[6], "file_exists": file_path.exists(),
        "params_schema": json.loads(row[7]) if row[7] else {},
        "tags": json.loads(row[8]) if row[8] else [],
        "content_preview": content[:500],
        "doc_path": row[11] if row[11] else "",
        "created_at": row[9], "updated_at": row[10]
    }, ensure_ascii=False))


def cmd_add(source_path, app, type_val="auto", desc="", doc_path=""):
    """从源路径复制文件到apps/并注册元数据"""
    src = Path(source_path)
    if not src.exists():
        print(json.dumps({"error": f"source not found: {source_path}"}))
        return
    name = src.name
    app_dir = SCRIPTS_DIR / app
    app_dir.mkdir(parents=True, exist_ok=True)
    dest = app_dir / name
    # 复制文件
    import shutil
    shutil.copy2(str(src), str(dest))
    # 注册元数据
    rel_path = f"{app}/{name}"
    conn = _get_db()
    try:
        conn.execute(
            "INSERT INTO script_info (name, app, type, description, file_path, doc_path) VALUES (?,?,?,?,?,?)",
            (name, app, type_val, desc, rel_path, doc_path)
        )
        conn.commit()
        print(json.dumps({"ok": True, "name": name, "app": app, "file_path": str(dest)}))
    except sqlite3.IntegrityError:
        print(json.dumps({"error": "already exists, use update or delete first"}))


def cmd_update(name, app, field, value):
    allowed = ["version", "description", "type", "params_schema", "tags", "doc_path"]
    if field not in allowed:
        print(json.dumps({"error": f"field must be one of {allowed}"}))
        return
    conn = _get_db()
    conn.execute(
        f"UPDATE script_info SET {field}=?, updated_at=datetime('now','localtime') WHERE name=? AND app=?",
        (value, name, app)
    )
    conn.commit()
    print(json.dumps({"ok": True}))


def cmd_create(name, app, type_val, content="", desc="", doc_path=""):
    """创建新脚本文件+注册元数据"""
    app_dir = SCRIPTS_DIR / app
    app_dir.mkdir(parents=True, exist_ok=True)
    file_path = f"{app}/{name}"
    full_path = SCRIPTS_DIR / file_path

    if full_path.exists():
        print(json.dumps({"error": "file already exists"}))
        return

    # 写入文件
    header = f"""/*
 * 名称: {name}
 * App: {app}
 * 类型: {type_val}
 * 描述: {desc}
 */
"""
    full_path.write_text(header + content, encoding="utf-8")

    # 注册元数据
    conn = _get_db()
    try:
        conn.execute(
            "INSERT INTO script_info (name, app, type, description, file_path, doc_path) VALUES (?,?,?,?,?,?)",
            (name, app, type_val, desc, file_path, doc_path)
        )
        conn.commit()
        print(json.dumps({"ok": True, "file_path": str(full_path)}))
    except sqlite3.IntegrityError:
        print(json.dumps({"error": "metadata already exists"}))


def cmd_delete(name, app):
    """删除文件+元数据"""
    conn = _get_db()
    row = conn.execute(
        "SELECT file_path FROM script_info WHERE name=? AND app=?", (name, app)
    ).fetchone()
    if row:
        full_path = SCRIPTS_DIR / row[0]
        if full_path.exists():
            full_path.unlink()
        conn.execute("DELETE FROM script_info WHERE name=? AND app=?", (name, app))
        conn.commit()
        print(json.dumps({"ok": True}))
    else:
        print(json.dumps({"error": "not found"}))


def cmd_get_path(name, app):
    """返回脚本完整路径（供job-manager/orchestrator调用）"""
    conn = _get_db()
    row = conn.execute(
        "SELECT file_path, params_schema FROM script_info WHERE name=? AND app=?",
        (name, app)
    ).fetchone()
    if row:
        full_path = str(SCRIPTS_DIR / row[0])
        print(json.dumps({
            "path": full_path,
            "exists": Path(full_path).exists(),
            "params_schema": json.loads(row[1]) if row[1] else {}
        }, ensure_ascii=False))
    else:
        print(json.dumps({"error": "not found"}))


def cmd_migrate():
    """扫描 data/scripts/ 下已有文件，注册到元数据"""
    conn = _get_db()
    imported = 0
    for app_dir in SCRIPTS_DIR.iterdir():
        if not app_dir.is_dir():
            continue
        app = app_dir.name
        for f in app_dir.glob("*.js"):
            rel_path = f"{app}/{f.name}"
            existing = conn.execute(
                "SELECT id FROM script_info WHERE name=? AND app=?", (f.name, app)
            ).fetchone()
            if existing:
                continue
            # 推断type：yanghao.js→yanghao, kill_app.js→action, 其他→auto
            type_val = "auto"
            if f.name == "yanghao.js":
                type_val = "yanghao"
            elif "kill" in f.name or "stop" in f.name:
                type_val = "action"
            elif "probe" in f.name or "perceive" in f.name:
                type_val = "probe"
            conn.execute(
                "INSERT INTO script_info (name, app, type, description, file_path, doc_path) VALUES (?,?,?,?,?,?)",
                (f.name, app, type_val, "", rel_path, "")
            )
            imported += 1
    conn.commit()
    print(json.dumps({"ok": True, "imported": imported}))


if __name__ == "__main__":
    args = sys.argv[1:]
    if not args:
        print(__doc__)
        print("""
命令:
  list [app] [type]                    — 列出脚本
  info {name} --app {app}              — 查看详情+内容
  create {name} --app {app} [--type] [--content] [--desc]
  add {source_path} --app {app} [--type] [--desc]  — 复制外部文件到apps/并注册
  update {name} --app {app} {field} {value}
  delete {name} --app {app}
  get-path {name} --app {app}          — 返回文件路径
  migrate                              — 扫描已有文件注册
        """)
        sys.exit(0)

    cmd = args[0]

    if cmd == "list":
        app = args[1] if len(args) > 1 else ""
        type_f = args[2] if len(args) > 2 else ""
        cmd_list(app, type_f)
    elif cmd == "info":
        name = args[1]
        app = args[3] if len(args) > 2 and args[2] == "--app" else ""
        cmd_info(name, app)
    elif cmd == "create":
        name = args[1]
        app = ""
        type_val = "auto"
        content = ""
        desc = ""
        i = 2
        while i < len(args):
            if args[i] == "--app":
                app = args[i + 1]; i += 2
            elif args[i] == "--type":
                type_val = args[i + 1]; i += 2
            elif args[i] == "--content":
                content = args[i + 1]; i += 2
            elif args[i] == "--desc":
                desc = args[i + 1]; i += 2
            else:
                i += 1
        cmd_create(name, app, type_val, content, desc)
    elif cmd == "add":
        source = args[1]
        app = ""
        type_f = "auto"
        desc = ""
        i = 2
        while i < len(args):
            if args[i] == "--app":
                app = args[i + 1]; i += 2
            elif args[i] == "--type":
                type_f = args[i + 1]; i += 2
            elif args[i] == "--desc":
                desc = args[i + 1]; i += 2
            else:
                i += 1
        cmd_add(source, app, type_f, desc)
    elif cmd == "update":
        name = args[1]
        app = args[3]
        field = args[4]
        value = args[5]
        cmd_update(name, app, field, value)
    elif cmd == "delete":
        cmd_delete(args[1], args[3])
    elif cmd == "get-path":
        cmd_get_path(args[1], args[3])
    elif cmd == "migrate":
        cmd_migrate()
    else:
        print(f"unknown command: {cmd}")
