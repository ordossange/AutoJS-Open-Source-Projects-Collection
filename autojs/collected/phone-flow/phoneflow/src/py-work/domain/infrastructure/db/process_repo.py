"""infrastructure/db/process_repo — 过程记录数据访问层（return 版，从 cmd_session 抽取）

session / plan_step / issue 的 DB 操作。业务层直接调用。
"""

import time
import json

from . import get_db, rows_to_dicts


# ── session ──

def create_session(device_id, uid=""):
    """建会话 → session_id（毫秒级避免同秒冲突）"""
    sid = f"{int(time.time() * 1000)}_{device_id}"
    conn = get_db()
    now = time.strftime("%Y-%m-%dT%H:%M:%SZ")
    conn.execute(
        "INSERT INTO session_record(session_id,device_id,status,created_at,updated_at,uid) VALUES(?,?,?,?,?,?)",
        (sid, device_id, "idle", now, now, uid or ""))
    conn.commit()
    conn.close()
    return sid


def get_or_create_session(uid, device_id):
    """按登录用户+设备 get-or-create 会话：
    - 设备上已有同 uid 的锁定会话（owner=session_xxx，未过期）→ 返回该 session_id（同 owner 幂等重锁）
    - 否则新建会话（写 uid）
    uid 为空时直接新建（回落原逻辑）。
    """
    if uid:
        conn = get_db()
        try:
            rows = conn.execute(
                "SELECT owner_id FROM device_action_gate "
                "WHERE device_id=? AND status='locked' AND expires_at>=datetime('now','localtime')",
                (device_id,)).fetchall()
            for r in rows:
                owner = r["owner_id"] or ""
                if not owner.startswith("session_"):
                    continue
                suffix = owner[len("session_"):]
                hit = conn.execute(
                    "SELECT session_id FROM session_record WHERE uid=? AND substr(session_id,-12)=? "
                    "ORDER BY updated_at DESC LIMIT 1",
                    (uid, suffix)).fetchone()
                if hit:
                    conn.close()
                    return hit["session_id"]
        except Exception:
            pass
        conn.close()
    return create_session(device_id, uid)


# ── mission（任务 = session_mission）──

def add_mission(session_id, mission_type, goal, device_id="", app_id="", mode=""):
    """建任务（mission）→ mission_id（任务 = session_mission 表）"""
    conn = get_db()
    conn.execute(
        "INSERT INTO session_mission(session_id,mission_type,goal,device_id,app_id,mode,status) "
        "VALUES(?,?,?,?,?,?,?)",
        (session_id, mission_type, goal, device_id, app_id, mode or mission_type, "pending"))
    mid = conn.execute("SELECT last_insert_rowid()").fetchone()[0]
    conn.commit()
    conn.close()
    return mid


def get_mission(mission_id):
    """查任务 → dict"""
    conn = get_db()
    cur = conn.execute("SELECT * FROM session_mission WHERE id=?", (int(mission_id),))
    row = cur.fetchone()
    if not row:
        conn.close()
        return {}
    cols = [d[0] for d in cur.description]
    data = dict(zip(cols, row))
    conn.close()
    return data


def update_mission(mission_id, fields: dict):
    """更新任务字段（status/report/error 等）"""
    conn = get_db()
    now = time.strftime("%Y-%m-%dT%H:%M:%SZ")
    data = dict(fields)
    data["updated_at"] = now
    fields_sql = ", ".join(f"{k}=?" for k in data)
    values = list(data.values()) + [int(mission_id)]
    conn.execute(f"UPDATE session_mission SET {fields_sql} WHERE id=?", values)
    conn.commit()
    conn.close()


def list_missions(session_id=None, mode="", status="", limit=200):
    """任务列表（可按 session/mode/status 过滤）"""
    conn = get_db()
    sql = "SELECT * FROM session_mission WHERE 1=1"
    args = []
    if session_id:
        sql += " AND session_id=?"
        args.append(session_id)
    if mode:
        sql += " AND mode=?"
        args.append(mode)
    if status:
        sql += " AND status=?"
        args.append(status)
    sql += " ORDER BY id DESC LIMIT ?"
    args.append(int(limit))
    rows = conn.execute(sql, args).fetchall()
    conn.close()
    return rows_to_dicts(rows)


def read_session(session_id):
    """查会话状态 → dict"""
    conn = get_db()
    cur = conn.execute("SELECT * FROM session_record WHERE session_id=?", (session_id,))
    row = cur.fetchone()
    if not row:
        conn.close()
        return {}
    cols = [d[0] for d in cur.description]
    data = dict(zip(cols, row))
    conn.close()
    return data


def update_session(session_id, fields: dict):
    """更新会话字段（写入 updated_at）"""
    conn = get_db()
    now = time.strftime("%Y-%m-%dT%H:%M:%SZ")
    data = dict(fields)
    data["updated_at"] = now
    fields_sql = ", ".join(f"{k}=?" for k in data)
    values = list(data.values()) + [session_id]
    conn.execute(f"UPDATE session_record SET {fields_sql} WHERE session_id=?", values)
    if conn.total_changes == 0:
        conn.execute("INSERT INTO session_record(session_id,updated_at) VALUES(?,?)", (session_id, now))
    conn.commit()
    conn.close()


def end_session(session_id):
    """结束会话"""
    update_session(session_id, {"status": "ended"})


# ── plan_step ──

def add_plan_step(session_id, step_index, description, type_val="", target_page="", status="planned",
                  deps="[]", mission_id=None, unit="", plan_round=0):
    """加里程碑 → plan_id（mission_id 可选，任务归属；unit = 能力集合级调用 JSON，；
    plan_round = 规划轮次）"""
    conn = get_db()
    if mission_id:
        conn.execute(
            "INSERT OR REPLACE INTO session_plan_step(session_id,mission_id,step_index,type,description,target_page,status,deps,unit,plan_round) "
            "VALUES(?,?,?,?,?,?,?,?,?,?)",
            (session_id, int(mission_id), int(step_index), type_val, description, target_page, status, deps, unit, int(plan_round)))
    else:
        conn.execute(
            "INSERT OR REPLACE INTO session_plan_step(session_id,step_index,type,description,target_page,status,deps,unit,plan_round) "
            "VALUES(?,?,?,?,?,?,?,?,?)",
            (session_id, int(step_index), type_val, description, target_page, status, deps, unit, int(plan_round)))
    pid = conn.execute("SELECT last_insert_rowid()").fetchone()[0]
    conn.commit()
    conn.close()
    return pid


def list_plan_steps(session_id, mission_id=None):
    """查里程碑列表（可按任务 mission_id 过滤；：含 unit/result/reason/needed_page/deposit 全字段）
    ：按 plan_round, step_index 排序（重规划批次叠加）"""
    conn = get_db()
    _cols = ("id, mission_id, step_index, type, description, target_page, status, deps, "
             "unit, result, reason, needed_page, deposit, plan_round, created_at, updated_at")
    if mission_id:
        rows = conn.execute(
            f"SELECT {_cols} FROM session_plan_step WHERE mission_id=? ORDER BY plan_round, step_index",
            (int(mission_id),)).fetchall()
    else:
        rows = conn.execute(
            f"SELECT {_cols} FROM session_plan_step WHERE session_id=? ORDER BY plan_round, step_index",
            (session_id,)).fetchall()
    conn.close()
    return rows_to_dicts(rows)


def next_plan_round(session_id, mission_id=None):
    """下一规划轮次（该任务/会话已用最大 plan_round + 1）"""
    conn = get_db()
    if mission_id:
        r = conn.execute("SELECT COALESCE(MAX(plan_round),-1) FROM session_plan_step WHERE mission_id=?",
                         (int(mission_id),)).fetchone()
    else:
        r = conn.execute("SELECT COALESCE(MAX(plan_round),-1) FROM session_plan_step WHERE session_id=?",
                         (session_id,)).fetchone()
    conn.close()
    return int(r[0]) + 1


def supersede_pending(session_id, mission_id=None, before_round=None):
    """软删被重规划替换的未执行里程碑（只回收 planned；completed/failed 历史保留）"""
    conn = get_db()
    if mission_id and before_round is not None:
        conn.execute(
            "UPDATE session_plan_step SET status='superseded' "
            "WHERE mission_id=? AND plan_round<? AND status='planned'",
            (int(mission_id), int(before_round)))
    elif mission_id:
        conn.execute(
            "UPDATE session_plan_step SET status='superseded' "
            "WHERE mission_id=? AND status='planned'",
            (int(mission_id),))
    else:
        conn.execute(
            "UPDATE session_plan_step SET status='superseded' WHERE session_id=? AND status='planned'",
            (session_id,))
    conn.commit()
    conn.close()


def update_plan_step(plan_id, fields: dict):
    """标里程碑状态（status/completed 等）"""
    conn = get_db()
    now = time.strftime("%Y-%m-%dT%H:%M:%SZ")
    data = dict(fields)
    data["updated_at"] = now
    fields_sql = ", ".join(f"{k}=?" for k in data)
    values = list(data.values()) + [plan_id]
    conn.execute(f"UPDATE session_plan_step SET {fields_sql} WHERE id=?", values)
    conn.commit()
    conn.close()


# ── issue ──

def add_issue(session_id, step_id, issue: dict):
    """挂 issue → issue_id"""
    conn = get_db()
    cur = conn.execute(
        "INSERT INTO issue(session_id, step_id, app_id, issue_type, problem, layer, ref, tried, "
        "conclusion, impact, suggestion, doc_ref, status) "
        "VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?)",
        (session_id, step_id, issue.get("app_id"), issue.get("issue_type"), issue.get("problem"),
         issue.get("layer"), issue.get("ref"), issue.get("tried"), issue.get("conclusion"),
         issue.get("impact"), issue.get("suggestion"), issue.get("doc_ref"),
         issue.get("status", "open")))
    issue_id = cur.lastrowid
    conn.commit()
    conn.close()
    return issue_id


def list_issues(session_id):
    conn = get_db()
    rows = conn.execute(
        "SELECT id, step_id, issue_type, problem, tried, conclusion, doc_ref, status "
        "FROM issue WHERE session_id=?", (session_id,)).fetchall()
    conn.close()
    return rows_to_dicts(rows)
