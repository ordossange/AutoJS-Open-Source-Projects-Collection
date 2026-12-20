"""
会话数据管理 — session_record / session_mission / session_plan_step / session_step_action
用法: python3 scripts/cmd_session.py {命令} [参数...]
"""
import sqlite3, json, sys, time, os
from pathlib import Path

BASE = Path(__file__).parent.parent.parent.parent.parent
def _find_project_root():
    # 方法0: 环境变量优先（.env 已配 PHONEFLOW_PROJECT_DIR）
    _env_dir = os.environ.get("PHONEFLOW_PROJECT_DIR")
    if _env_dir and os.path.exists(_env_dir):
        return _env_dir
    _p = os.path.dirname(os.path.abspath(__file__))
    for _ in range(10):
        if os.path.exists(os.path.join(_p, "pyproject.toml")):
            return _p
        _p = os.path.dirname(_p)
    # 方法2: 常见项目路径（按目录存在判断，不依赖 pyproject.toml）
    for _candidate in [os.path.expanduser("~/phoneflow")]:
        if os.path.exists(_candidate):
            return _candidate
    return os.path.expanduser("~")
DB_PATH = os.environ.get("PHONEFLOW_DB_PATH", os.path.join(_find_project_root(), "data", "phoneflow.db"))


def _get_db():
    conn = sqlite3.connect(str(DB_PATH))
    conn.executescript("""
        CREATE TABLE IF NOT EXISTS session_record (
            session_id TEXT PRIMARY KEY,
            device_id TEXT,
            mission_mode TEXT DEFAULT '',
            status TEXT DEFAULT 'idle',
            goal TEXT,
            created_at TEXT,
            updated_at TEXT
        );
        CREATE TABLE IF NOT EXISTS session_plan_step (
            id INTEGER PRIMARY KEY AUTOINCREMENT,
            session_id TEXT NOT NULL,
            step_index INTEGER NOT NULL,
            type TEXT DEFAULT '',   -- 节点类型: milestone/replan/final/unplanable
            description TEXT,          -- 里程碑文字含义 + unit 信息(对象方法DSL)
            target_page TEXT DEFAULT '',
            status TEXT DEFAULT 'planned',
            deps TEXT DEFAULT '[]',
            created_at TEXT DEFAULT (datetime('now','localtime')),
            updated_at TEXT DEFAULT (datetime('now','localtime')),
            UNIQUE(session_id, step_index)
        );
        CREATE TABLE IF NOT EXISTS session_step_action (
            id INTEGER PRIMARY KEY AUTOINCREMENT,
            step_id INTEGER,
            cycle_index INTEGER DEFAULT 0,
            phase TEXT,
            description TEXT,
            fun_id TEXT,
            action_id TEXT,
            content TEXT DEFAULT '{}',
            created_at TEXT DEFAULT (datetime('now','localtime'))
        );
        CREATE INDEX IF NOT EXISTS idx_plan_step_session ON session_plan_step(session_id, step_index);
        CREATE TABLE IF NOT EXISTS issue (
            id INTEGER PRIMARY KEY AUTOINCREMENT,
            app_id TEXT DEFAULT '',
            step_id INTEGER,
            session_id TEXT,
            issue_type TEXT DEFAULT '',
            problem TEXT,
            layer TEXT DEFAULT '',
            ref TEXT DEFAULT '',
            tried TEXT,
            conclusion TEXT,
            impact TEXT DEFAULT '',
            suggestion TEXT DEFAULT '',
            doc_ref TEXT DEFAULT '',
            status TEXT DEFAULT 'open',
            created_at TEXT DEFAULT (datetime('now','localtime')),
            updated_at TEXT DEFAULT (datetime('now','localtime'))
        );
    """)
    conn.commit()
    # 迁移：添加 mission_mode 列（从 intent 改名或新建）
    try:
        conn.execute("ALTER TABLE session_record ADD COLUMN mission_mode TEXT DEFAULT ''")
        conn.commit()
    except sqlite3.OperationalError:
        pass
    try:
        conn.execute("ALTER TABLE session_record ADD COLUMN goal TEXT DEFAULT ''")
        conn.commit()
    except sqlite3.OperationalError:
        pass  # 列已存在
    try:
        conn.execute("ALTER TABLE session_record RENAME COLUMN intent TO mission_mode")
        conn.commit()
    except sqlite3.OperationalError:
        pass  # 列已存在或已改名
    # 迁移：session_plan_step 加 type/target_page/deps 列
    for _col, _ddl in (
        ("type", "TEXT DEFAULT ''"),
        ("target_page", "TEXT DEFAULT ''"),
        ("deps", "TEXT DEFAULT '[]'"),
    ):
        try:
            conn.execute(f"ALTER TABLE session_plan_step ADD COLUMN {_col} {_ddl}")
            conn.commit()
        except sqlite3.OperationalError:
            pass  # 列已存在
    # 迁移：session_step_action 补 status 列（与 init_db 完整版对齐,action-update 用）
    for _col, _ddl in (
        ("status", "TEXT DEFAULT 'pending'"),
        ("finished_at", "TEXT"),
        ("action", "TEXT DEFAULT ''"),
        ("type", "TEXT DEFAULT ''"),
        ("target", "TEXT DEFAULT ''"),
    ):
        try:
            conn.execute(f"ALTER TABLE session_step_action ADD COLUMN {_col} {_ddl}")
            conn.commit()
        except sqlite3.OperationalError:
            pass  # 列已存在
    return conn


# ═══════════════════════════════════════════════
# session_record
# ═══════════════════════════════════════════════

def cmd_create(device_id):
    sid = f"{int(time.time())}_{device_id}"
    conn = _get_db()
    now = time.strftime("%Y-%m-%dT%H:%M:%SZ")
    conn.execute(
        "INSERT INTO session_record(session_id,device_id,status,created_at,updated_at) VALUES(?,?,?,?,?)",
        (sid, device_id, "idle", now, now))
    conn.commit()
    conn.close()
    print(json.dumps({"session_id": sid}))


def cmd_read(session_id):
    conn = _get_db()
    cur = conn.execute("SELECT * FROM session_record WHERE session_id=?", (session_id,))
    row = cur.fetchone()
    if not row:
        conn.close()
        print(json.dumps({"error": "not found"}))
        return 1
    cols = [d[0] for d in cur.description]
    data = dict(zip(cols, row))
    conn.close()
    print(json.dumps(data, ensure_ascii=False))
    return 0


def cmd_write(session_id, json_str):
    data = json.loads(json_str)
    conn = _get_db()
    now = time.strftime("%Y-%m-%dT%H:%M:%SZ")
    data["updated_at"] = now
    fields = ", ".join(f"{k}=?" for k in data)
    values = list(data.values()) + [session_id]
    conn.execute(f"UPDATE session_record SET {fields} WHERE session_id=?", values)
    if conn.total_changes == 0:
        conn.execute(
            "INSERT INTO session_record(session_id,updated_at) VALUES(?,?)",
            (session_id, now))
    conn.commit()
    conn.close()
    print(json.dumps({"ok": True}))


# ═══════════════════════════════════════════════
# session_plan_step
# ═══════════════════════════════════════════════

def cmd_plan_add(session_id, step_index, description, type_val="", target_page="", status="planned", deps="[]"):
    """用法: plan-add {sid} {index} '{描述}' {type} [target_page] [status] [deps]
    参数顺序: description / type / target_page / status / deps
    type = 节点类型: milestone / replan / final / unplanable（milestone=探索动作,replan=重规划,final=收尾终验,unplanable=无法规划被跳过）
    description 承载里程碑文字含义 + unit 信息（对象方法 DSL）"""
    conn = _get_db()
    conn.execute(
        "INSERT OR REPLACE INTO session_plan_step(session_id,step_index,type,description,target_page,status,deps) VALUES(?,?,?,?,?,?,?)",
        (session_id, int(step_index), type_val, description, target_page, status, deps))
    pid = conn.execute("SELECT last_insert_rowid()").fetchone()[0]
    conn.commit()
    conn.close()
    print(json.dumps({"ok": True, "plan_id": pid}))


def cmd_plan_list(session_id):
    conn = _get_db()
    rows = conn.execute(
        "SELECT id, step_index, type, description, target_page, status, deps, created_at, updated_at "
        "FROM session_plan_step WHERE session_id=? ORDER BY step_index", (session_id)
    ).fetchall()
    conn.close()
    items = [{"id": r[0], "step_index": r[1], "type": r[2], "description": r[3],
              "target_page": r[4], "status": r[5], "deps": r[6],
              "created_at": r[7], "updated_at": r[8]} for r in rows]
    print(json.dumps(items, ensure_ascii=False))


def cmd_plan_update(plan_id, json_str):
    data = json.loads(json_str)
    conn = _get_db()
    now = time.strftime("%Y-%m-%dT%H:%M:%SZ")
    data["updated_at"] = now
    fields = ", ".join(f"{k}=?" for k in data)
    values = list(data.values()) + [int(plan_id)]
    conn.execute(f"UPDATE session_plan_step SET {fields} WHERE id=?", values)
    conn.commit()
    conn.close()
    print(json.dumps({"ok": True}))




# ── 数据驱动原子命令（业务编排主干循环用）──

def cmd_next_task(session_id):
    """原子认领下一任务：UPDATE ... WHERE status='planned' ORDER BY step_index LIMIT 1"""
    conn = _get_db()
    row = conn.execute(
        "UPDATE session_plan_step SET status='doing', updated_at=datetime('now','localtime') "
        "WHERE id = (SELECT id FROM session_plan_step "
        "            WHERE session_id=? AND status='planned' "
        "            ORDER BY step_index LIMIT 1) "
        "RETURNING id, step_index, type, description, target_page, status, deps",
        (session_id)
    ).fetchone()
    conn.commit()
    conn.close()
    if not row:
        print(json.dumps({"ok": True, "task": None}))
        return
    task = {"id": row[0], "step_index": row[1], "type": row[2],
            "description": row[3], "target_page": row[4], "status": row[5],
            "deps": json.loads(row[6]) if row[6] else []}
    print(json.dumps({"ok": True, "task": task}, ensure_ascii=False))


def cmd_task_result(session_id, task_id, status):
    """反馈更新任务状态。terminal: done/skipped/failed/waiting_user"""
    conn = _get_db()
    conn.execute(
        "UPDATE session_plan_step SET status=?, updated_at=datetime('now','localtime') WHERE id=? AND session_id=?",
        (status, int(task_id), session_id))
    conn.commit()
    conn.close()
    print(json.dumps({"ok": True}))


def cmd_task_add(session_id, task_json):
    """插入新任务（ask_user/新探索页/替代步骤）。task: {description,type,target_page,index?,deps?}
    无 index 时追加到当前最大 step_index 之后；有 index 时插入该位置（后续步进+1）。"""
    t = json.loads(task_json) if isinstance(task_json, str) else task_json
    conn = _get_db()
    if "index" in t and t["index"] is not None:
        idx = int(t["index"])
        # 腾出位置：该位置及其后所有 step_index +1
        conn.execute("UPDATE session_plan_step SET step_index=step_index+1 "
                     "WHERE session_id=? AND step_index>=?", (session_id, idx))
    else:
        maxrow = conn.execute("SELECT COALESCE(MAX(step_index),0) FROM session_plan_step WHERE session_id=?",
                              (session_id,)).fetchone()
        idx = maxrow[0] + 1
    conn.execute(
        "INSERT INTO session_plan_step(session_id,step_index,type,description,target_page,status,deps) "
        "VALUES(?,?,?,?,?,?,?)",
        (session_id, idx, t.get("type", ""), t.get("description", ""),
         t.get("target_page", ""), t.get("status", "planned"),
         json.dumps(t.get("deps", []), ensure_ascii=False)))
    pid = conn.execute("SELECT last_insert_rowid()").fetchone()[0]
    conn.commit()
    conn.close()
    print(json.dumps({"ok": True, "plan_id": pid, "step_index": idx}))


def cmd_task_del(session_id, task_id):
    """删除任务。"""
    conn = _get_db()
    conn.execute("DELETE FROM session_plan_step WHERE id=? AND session_id=?", (int(task_id), session_id))
    conn.commit()
    conn.close()
    print(json.dumps({"ok": True}))


# ═══════════════════════════════════════════════
def cmd_action_add(session_id, step_id, action_type, phase, content_json="{}", cycle_index="0"):
    conn = _get_db()
    sid = int(step_id) if step_id and step_id != "NULL" else None
    conn.execute(
        "INSERT INTO session_step_action(step_id,cycle_index,phase,content) VALUES(?,?,?,?)",
        (sid, int(cycle_index), phase, content_json))
    lid = conn.execute("SELECT last_insert_rowid()").fetchone()[0]
    conn.commit()
    conn.close()
    print(json.dumps({"ok": True, "step_action_id": lid}))


def cmd_action_list(session_id):
    conn = _get_db()
    rows = conn.execute(
        "SELECT a.id, a.step_id, a.cycle_index, a.phase, a.description, "
        "a.fun_id, a.action_id, a.status, a.action, a.type, a.target, "
        "a.content, a.created_at, a.finished_at "
        "FROM session_step_action a "
        "LEFT JOIN session_plan_step p ON p.id = a.step_id "
        "WHERE p.session_id=? ORDER BY a.id", (session_id)
    ).fetchall()
    conn.close()
    items = [{"id": r[0], "step_id": r[1], "cycle_index": r[2],
              "phase": r[3], "description": r[4],
              "fun_id": r[5], "action_id": r[6],
              "status": r[7], "action": r[8], "type": r[9], "target": r[10],
              "content": json.loads(r[11]) if r[11] else {},
              "created_at": r[12], "finished_at": r[13]} for r in rows]
    print(json.dumps(items, ensure_ascii=False))


# ═══════════════════════════════════════════════


# ═══════════════════════════════════════════════
# session_mission（使命/目标）
# ═══════════════════════════════════════════════

def cmd_mission_add(session_id, mission_type, goal):
    """用法: mission-add {session_id} {mission_type} '{goal}'"""
    conn = _get_db()
    conn.execute(
        "INSERT INTO session_mission(session_id,mission_type,goal) VALUES(?,?,?)",
        (session_id, mission_type, goal))
    mid = conn.execute("SELECT last_insert_rowid()").fetchone()[0]
    conn.commit()
    conn.close()
    print(json.dumps({"ok": True, "mission_id": mid}, ensure_ascii=False))


def cmd_mission_list(session_id):
    """用法: mission-list {session_id}"""
    conn = _get_db()
    cur = conn.execute("SELECT * FROM session_mission WHERE session_id=? ORDER BY id", (session_id,))
    rows = cur.fetchall()
    cols = [d[0] for d in cur.description]
    items = [dict(zip(cols, r)) for r in rows]
    conn.close()
    print(json.dumps(items, ensure_ascii=False))


def cmd_mission_update(mission_id, json_str):
    """用法: mission-update {mission_id} '{json}'（更新 status 等）"""
    data = json.loads(json_str)
    conn = _get_db()
    now = time.strftime("%Y-%m-%dT%H:%M:%SZ")
    data["updated_at"] = now
    fields = ", ".join(f"{k}=?" for k in data)
    values = list(data.values()) + [int(mission_id)]
    conn.execute(f"UPDATE session_mission SET {fields} WHERE id=?", values)
    conn.commit()
    conn.close()
    print(json.dumps({"ok": True}))


def cmd_end(session_id):
    """用法: end {session_id} —— 结束会话(置 status='ended')"""
    conn = _get_db()
    now = time.strftime("%Y-%m-%dT%H:%M:%SZ")
    conn.execute(
        "UPDATE session_record SET status='ended', updated_at=? WHERE session_id=?",
        (now, session_id))
    conn.commit()
    conn.close()
    print(json.dumps({"ok": True}))


def cmd_action_update(action_id, json_str):
    """用法: action-update {action_id} '{json}'
    表列键(status/phase/description/...)直接UPDATE; 业务键(如output)并入content JSON"""
    data = json.loads(json_str)
    conn = _get_db()
    now = time.strftime("%Y-%m-%dT%H:%M:%SZ")
    cols = {"phase","description","fun_id","action_id","cycle_index","status","action","type","target"}
    set_cols, content_extra = {}, {}
    for k, v in data.items():
        if k in cols:
            set_cols[k] = v
        else:
            content_extra[k] = v
    if content_extra:
        row = conn.execute("SELECT content FROM session_step_action WHERE id=?", (int(action_id),)).fetchone()
        cur_c = json.loads(row[0]) if row and row[0] else {}
        cur_c.update(content_extra)
        set_cols["content"] = json.dumps(cur_c, ensure_ascii=False)
    set_cols["finished_at"] = now
    fields = ", ".join(f"{k}=?" for k in set_cols)
    values = list(set_cols.values()) + [int(action_id)]
    conn.execute(f"UPDATE session_step_action SET {fields} WHERE id=?", values)
    conn.commit()
    conn.close()
    print(json.dumps({"ok": True}))


def cmd_issue_add(session_id, step_id, json_str):
    """用法: issue-add {session_id} {step_id} '{json}'
    json: {app_id,issue_type,problem,layer,ref,tried,conclusion,impact,suggestion,doc_ref}"""
    data = json.loads(json_str)
    conn = _get_db()
    sid = int(step_id) if step_id and step_id != "NULL" else None
    conn.execute(
        "INSERT INTO issue(app_id,step_id,session_id,issue_type,problem,layer,ref,tried,conclusion,impact,suggestion,doc_ref) "
        "VALUES(?,?,?,?,?,?,?,?,?,?,?,?)",
        (data.get("app_id",""), sid, session_id, data.get("issue_type",""), data.get("problem",""),
         data.get("layer",""), data.get("ref",""), data.get("tried",""), data.get("conclusion",""),
         data.get("impact",""), data.get("suggestion",""), data.get("doc_ref","")))
    iid = conn.execute("SELECT last_insert_rowid()").fetchone()[0]
    conn.commit()
    conn.close()
    print(json.dumps({"ok": True, "issue_id": iid}, ensure_ascii=False))


def cmd_issue_list(session_id):
    """用法: issue-list {session_id}"""
    conn = _get_db()
    cur = conn.execute("SELECT * FROM issue WHERE session_id=? ORDER BY id", (session_id,))
    rows = cur.fetchall()
    cols = [d[0] for d in cur.description]
    items = [dict(zip(cols, r)) for r in rows]
    conn.close()
    print(json.dumps(items, ensure_ascii=False))


def cmd_issue_get(issue_id):
    """用法: issue-get {issue_id}"""
    conn = _get_db()
    cur = conn.execute("SELECT * FROM issue WHERE id=?", (issue_id,))
    row = cur.fetchone()
    if row:
        cols = [d[0] for d in cur.description]
        print(json.dumps(dict(zip(cols, row)), ensure_ascii=False))
    else:
        print(json.dumps({"ok": False, "error": "issue {} 不存在".format(issue_id)}, ensure_ascii=False))
    conn.close()


def cmd_issue_update(issue_id, json_str):
    """用法: issue-update {issue_id} '{json}'  (更新 status/conclusion/impact/suggestion 等字段)"""
    data = json.loads(json_str)
    conn = _get_db()
    _fields = ["app_id", "issue_type", "problem", "layer", "ref", "tried", "conclusion", "impact", "suggestion", "doc_ref", "status", "step_id", "session_id"]
    sets, vals = [], []
    for f in _fields:
        if f in data:
            sets.append(f + "=?")
            vals.append(data[f])
    if not sets:
        conn.close()
        print(json.dumps({"ok": False, "error": "无可更新字段"}, ensure_ascii=False))
        return
    sets.append("updated_at=datetime('now','localtime')")
    vals.append(issue_id)
    conn.execute("UPDATE issue SET " + ",".join(sets) + " WHERE id=?", vals)
    conn.commit()
    conn.close()
    print(json.dumps({"ok": True}, ensure_ascii=False))


def cmd_issue_delete(issue_id):
    """用法: issue-delete {issue_id}"""
    conn = _get_db()
    cur = conn.execute("DELETE FROM issue WHERE id=?", (issue_id,))
    conn.commit()
    conn.close()
    print(json.dumps({"ok": True, "deleted": cur.rowcount}, ensure_ascii=False))


# 入口
# ═══════════════════════════════════════════════

CMDS = {
    "create": cmd_create, "read": cmd_read, "write": cmd_write,
    "end": cmd_end,
    "mission-add": cmd_mission_add, "mission-list": cmd_mission_list, "mission-update": cmd_mission_update,
    "plan-add": cmd_plan_add, "plan-list": cmd_plan_list, "plan-update": cmd_plan_update,
    "next-task": cmd_next_task, "task-result": cmd_task_result,
    "task-add": cmd_task_add, "task-del": cmd_task_del,
    "action-add": cmd_action_add, "action-list": cmd_action_list,
    "action-update": cmd_action_update,
    "issue-add": cmd_issue_add, "issue-list": cmd_issue_list,
    "issue-get": cmd_issue_get, "issue-update": cmd_issue_update, "issue-delete": cmd_issue_delete,
}

HELP = f"""用法: python3 scripts/cmd_session.py {{命令}} [参数...]

session_record:
  create {{device_id}}             创建新会话
  read {{session_id}}               查会话状态
  write {{session_id}} '{{json}}'    更新会话字段(status)

session_record:
  end {{session_id}}                结束会话(置 status='ended')

session_mission:
  mission-add {{session_id}} {{mission_type}} '{{goal}}'
  mission-list {{session_id}}
  mission-update {{mission_id}} '{{json}}'   更新状态(status)

session_plan_step:
  plan-add {{session_id}} {{step_index}} '{{描述+unit}}' {{type}} [target_page] [status] [deps]
        type=节点类型: milestone/replan/final/unplanable
  plan-list {{session_id}}
  plan-update {{plan_id}} '{{json}}'   更新状态(executing/completed/amended/skipped)

session_step_action:
  action-add {{session_id}} {{step_id}} {{action_type}} {{phase}} [content_json] [cycle_index]
  action-list {{session_id}}
  action-update {{action_id}} '{{json}}'   更新结果(status/output)

issue:
  issue-add {{session_id}} {{step_id}} '{{json}}'   {{app_id,issue_type,problem,layer,ref,tried,conclusion,impact,suggestion,doc_ref}}
  issue-list {{session_id}}
  issue-get {{issue_id}}
  issue-update {{issue_id}} '{{json}}'   更新字段(status/conclusion/impact等)
  issue-delete {{issue_id}}
"""


if __name__ == "__main__":
    if len(sys.argv) < 2 or sys.argv[1] not in CMDS:
        print(HELP, file=sys.stderr)
        sys.exit(1)
    cmd = sys.argv[1]
    args = sys.argv[2:]

    if cmd in ("create", "read", "plan-list", "action-list", "mission-list", "end", "issue-list", "issue-get", "issue-delete"):
        CMDS[cmd](*args)
    elif cmd in ("write", "plan-update", "mission-update", "action-update", "issue-update"):
        CMDS[cmd](args[0], args[1])
    elif cmd in ("mission-add", "issue-add"):
        CMDS[cmd](args[0], args[1], args[2] if len(args) > 2 else "")
    elif cmd == "plan-add":
        CMDS[cmd](args[0], args[1], args[2],
                  args[3] if len(args) > 3 else "",
                  args[4] if len(args) > 4 else "",
                  args[5] if len(args) > 5 else "planned",
                  args[6] if len(args) > 6 else "[]")
    elif cmd == "next-task":
        CMDS[cmd](args[0])
    elif cmd == "task-result":
        CMDS[cmd](args[0], args[1], args[2] if len(args) > 2 else "done")
    elif cmd == "task-add":
        CMDS[cmd](args[0], args[1] if len(args) > 1 else "{}")
    elif cmd == "task-del":
        CMDS[cmd](args[0], args[1])
    elif cmd == "action-add":
        CMDS[cmd](args[0], args[1], args[2], args[3],
                  args[4] if len(args) > 4 else "{}",
                  args[5] if len(args) > 5 else "0")
