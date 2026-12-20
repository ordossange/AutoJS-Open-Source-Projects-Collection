"""单元测试: session生命周期链路测试 (F组)

测试 start→set-mission→plan→confirm→end 全链路
状态机验证：idle→planning→waiting_confirm→task_doing→done
锁机制验证：confirm时锁定 → end时解锁
"""

import pytest, json, sqlite3, sys, os
from pathlib import Path

INFRA = Path(__file__).parent.parent / "scripte"
from importlib.machinery import SourceFileLoader

def _load_mod(name, path):
    """加载带连字符的 skill 脚本"""
    return SourceFileLoader(name, str(path)).load_module()

def _import(name):
    """按名称懒加载 module"""
    mods = {
        "session": INFRA / "process" / "cmd_session.py",
        "action": INFRA / "device" / "cmd_action.py",
    }
    if name in mods:
        return _load_mod(name, mods[name])
    raise ImportError(name)


def _chk(conn, sql, params=None):
    """快捷查询: 返回 dict 或 None"""
    c = conn.execute(sql, params or [])
    row = c.fetchone()
    return dict(row) if row else None


D = "test0"  # 测试设备


def p(name, params, result):
    print(f"\n  [{name}]")
    print(f"    入参: {params}")
    print(f"    出参: {result}")


@pytest.fixture
def ctx(db):
    """为测试准备 session + action 模块的环境"""
    sess = _import("session")
    act = _import("action")
    sess.DB_PATH = db
    act.DB_PATH = db
    return {"db": db, "session": sess, "action": act, "sid": None}


class TestLifecycle:
    """F 组: session 生命周期链路测试"""

    # ══════════════════════════════════════════════
    # C8: 完整链路 happy path
    # ══════════════════════════════════════════════

    def test_c8_start_idle(self, ctx):
        """F1/C8: start → 状态=idle"""
        sess = ctx["session"]
        sess.cmd_create(D)
        conn = sqlite3.connect(ctx["db"])
        conn.row_factory = sqlite3.Row
        row = _chk(conn, "SELECT session_id, device_id, status FROM session_record ORDER BY rowid DESC LIMIT 1")
        conn.close()
        p("start", f"device={D}", row)
        assert row["device_id"] == D
        assert row["status"] == "idle"
        ctx["sid"] = row["session_id"]

    def test_c8_set_mission_planning(self, ctx):
        """F2/C8: set-mission(execute) → status=planning + mission_mode + goal"""
        sess = ctx["session"]
        sess.cmd_create(D)
        conn = sqlite3.connect(ctx["db"])
        conn.row_factory = sqlite3.Row
        sid = conn.execute("SELECT session_id FROM session_record ORDER BY rowid DESC LIMIT 1").fetchone()[0]
        conn.close()

        # set-mission: 模拟 orchestrator/session.py cmd_set_mission 的DB操作
        sess.cmd_write(sid, json.dumps({"mission_mode": "execute", "status": "planning", "goal": "回到首页"}))

        conn = sqlite3.connect(ctx["db"])
        conn.row_factory = sqlite3.Row
        row = _chk(conn, "SELECT mission_mode, status, goal FROM session_record WHERE session_id=?", (sid,))
        conn.close()
        p("set_mission", f"sid={sid}, mode=execute, goal=回到首页", row)
        assert row["mission_mode"] == "execute"
        assert row["status"] == "planning"
        assert row["goal"] == "回到首页"
        ctx["sid"] = sid

    def test_c8_plan_waiting_confirm(self, ctx):
        """F3/C8: plan → step写入 + status=waiting_confirm"""
        sess = ctx["session"]
        sess.cmd_create(D)
        conn = sqlite3.connect(ctx["db"])
        conn.row_factory = sqlite3.Row
        sid = conn.execute("SELECT session_id FROM session_record ORDER BY rowid DESC LIMIT 1").fetchone()[0]
        conn.close()

        # 前置: set-mission → planning
        sess.cmd_write(sid, json.dumps({"status": "planning"}))

        # plan: 加步骤 + status=waiting_confirm
        sess.cmd_plan_add(sid, "1", "回到桌面")
        sess.cmd_plan_add(sid, "2", "打开示例App")
        sess.cmd_plan_add(sid, "3", "选择推荐视频")
        sess.cmd_write(sid, json.dumps({"status": "waiting_confirm"}))

        conn = sqlite3.connect(ctx["db"])
        conn.row_factory = sqlite3.Row
        sess_row = _chk(conn, "SELECT status FROM session_record WHERE session_id=?", (sid,))
        steps = conn.execute(
            "SELECT step_index, description, status FROM session_plan_step WHERE session_id=? ORDER BY step_index",
            (sid)
        ).fetchall()
        conn.close()
        result = {"session_status": sess_row["status"],
                  "step_count": len(steps),
                  "steps": [dict(s) for s in steps]}
        p("plan", f"sid={sid}, steps=3", result)
        assert sess_row["status"] == "waiting_confirm"
        assert len(steps) == 3
        assert steps[0]["step_index"] == 1
        assert steps[1]["description"] == "打开示例App"
        assert all(s["status"] == "planned" for s in steps)
        ctx["sid"] = sid

    def test_c8_confirm_task_doing(self, ctx):
        """F4/C8: confirm → 锁设备 + status=task_doing"""
        sess = ctx["session"]
        act = ctx["action"]
        sess.cmd_create(D)
        conn = sqlite3.connect(ctx["db"])
        conn.row_factory = sqlite3.Row
        sid = conn.execute("SELECT session_id FROM session_record ORDER BY rowid DESC LIMIT 1").fetchone()[0]
        conn.close()

        owner = f"session_{sid[-12:]}"

        # 前置: set-mission → plan → waiting_confirm
        sess.cmd_write(sid, json.dumps({"mission_mode": "execute", "status": "planning", "goal": "回到首页"}))
        sess.cmd_plan_add(sid, "1", "回到桌面")
        sess.cmd_write(sid, json.dumps({"status": "waiting_confirm"}))

        # confirm: lock + status=task_doing
        act.cmd_lock(D, "dialogue", owner, "session任务", "7200")
        lock_conn = sqlite3.connect(ctx["db"])
        lock_conn.row_factory = sqlite3.Row
        lock_result = _chk(
            lock_conn,
            "SELECT gate_id, status, owner_id, scene_type FROM device_action_gate WHERE device_id=? AND status='locked'",
            (D)
        )
        lock_conn.close()
        sess.cmd_write(sid, json.dumps({"status": "task_doing"}))

        conn = sqlite3.connect(ctx["db"])
        conn.row_factory = sqlite3.Row
        sess_row = _chk(conn, "SELECT status FROM session_record WHERE session_id=?", (sid,))
        conn.close()

        result = {"session_status": sess_row["status"], "gate": lock_result}
        p("confirm", f"sid={sid}, owner={owner}", result)
        assert sess_row["status"] == "task_doing"
        assert lock_result is not None, "confirm 后应有活跃锁"
        assert lock_result["owner_id"] == owner
        assert lock_result["scene_type"] == "dialogue"
        ctx["sid"] = sid
        ctx["owner"] = owner

    def test_c8_end_done(self, ctx):
        """F5/C8: end → 解锁设备 + status=done"""
        sess = ctx["session"]
        act = ctx["action"]
        sess.cmd_create(D)
        conn = sqlite3.connect(ctx["db"])
        conn.row_factory = sqlite3.Row
        sid = conn.execute("SELECT session_id FROM session_record ORDER BY rowid DESC LIMIT 1").fetchone()[0]
        conn.close()

        owner = f"session_{sid[-12:]}"

        # 前置: 完整到 executing
        sess.cmd_write(sid, json.dumps({"status": "planning"}))
        sess.cmd_plan_add(sid, "1", "回到桌面")
        sess.cmd_write(sid, json.dumps({"status": "waiting_confirm"}))
        act.cmd_lock(D, "dialogue", owner, "session", "7200")
        sess.cmd_write(sid, json.dumps({"status": "task_doing"}))

        # 锁存在
        conn = sqlite3.connect(ctx["db"])
        conn.row_factory = sqlite3.Row
        before_gate = _chk(conn, "SELECT count(*) as c FROM device_action_gate WHERE device_id=? AND status='locked'", (D,))
        conn.close()
        assert before_gate["c"] == 1, "end 前应有1个活跃锁"

        # end: unlock + status=done
        act.cmd_unlock(D, owner)
        sess.cmd_write(sid, json.dumps({"status": "done"}))

        conn = sqlite3.connect(ctx["db"])
        conn.row_factory = sqlite3.Row
        sess_row = _chk(conn, "SELECT status FROM session_record WHERE session_id=?", (sid,))
        after_gate = _chk(conn, "SELECT count(*) as c FROM device_action_gate WHERE device_id=? AND status='locked'", (D,))
        conn.close()

        result = {"session_status": sess_row["status"], "active_gates": after_gate["c"]}
        p("end", f"sid={sid}, owner={owner}", result)
        assert sess_row["status"] == "done"
        assert after_gate["c"] == 0, "end 后应无活跃锁"
        ctx["sid"] = sid

    def test_c8_full_lifecycle(self, ctx):
        """F6/C8: 完整链路 — start→set-mission→plan→confirm→end (单测试全过程)"""
        sess = ctx["session"]
        act = ctx["action"]

        # ── Step 1: start ──
        sess.cmd_create(D)
        conn = sqlite3.connect(ctx["db"])
        conn.row_factory = sqlite3.Row
        sid = conn.execute("SELECT session_id FROM session_record ORDER BY rowid DESC LIMIT 1").fetchone()[0]
        row = _chk(conn, "SELECT status FROM session_record WHERE session_id=?", (sid,))
        assert row["status"] == "idle", f"start后应为idle, 实际={row['status']}"
        conn.close()
        p("full_cycle", "step1:start", {"sid": sid, "status": "idle"})

        # ── Step 2: set-mission ──
        owner = f"session_{sid[-12:]}"
        sess.cmd_write(sid, json.dumps({"mission_mode": "execute", "status": "planning", "goal": "回到首页"}))
        conn = sqlite3.connect(ctx["db"])
        conn.row_factory = sqlite3.Row
        row = _chk(conn, "SELECT status,mission_mode,goal FROM session_record WHERE session_id=?", (sid,))
        assert row["status"] == "planning", f"set-mission后应为planning, 实际={row['status']}"
        assert row["mission_mode"] == "execute"
        assert row["goal"] == "回到首页"
        conn.close()
        p("full_cycle", "step2:set-mission", {"status": "planning", "mode": "execute"})

        # ── Step 3: plan ──
        sess.cmd_plan_add(sid, "1", "回到桌面")
        sess.cmd_plan_add(sid, "2", "打开示例App")
        sess.cmd_write(sid, json.dumps({"status": "waiting_confirm"}))
        conn = sqlite3.connect(ctx["db"])
        conn.row_factory = sqlite3.Row
        row = _chk(conn, "SELECT status FROM session_record WHERE session_id=?", (sid,))
        steps = conn.execute(
            "SELECT step_index, description, status FROM session_plan_step WHERE session_id=? ORDER BY step_index",
            (sid)
        ).fetchall()
        assert row["status"] == "waiting_confirm", f"plan后应为waiting_confirm, 实际={row['status']}"
        assert len(steps) == 2, f"应有2个步骤, 实际={len(steps)}"
        conn.close()
        p("full_cycle", "step3:plan", {"status": "waiting_confirm", "steps": 2})

        # ── Step 4: confirm ──
        act.cmd_lock(D, "dialogue", owner, "session任务", "7200")
        sess.cmd_write(sid, json.dumps({"status": "task_doing"}))
        conn = sqlite3.connect(ctx["db"])
        conn.row_factory = sqlite3.Row
        row = _chk(conn, "SELECT status FROM session_record WHERE session_id=?", (sid,))
        gate = _chk(conn, "SELECT owner_id FROM device_action_gate WHERE device_id=? AND status='locked'", (D,))
        assert row["status"] == "task_doing", f"confirm后应为task_doing, 实际={row['status']}"
        assert gate is not None, "confirm后应有锁"
        assert gate["owner_id"] == owner
        conn.close()
        p("full_cycle", "step4:confirm", {"status": "task_doing", "locked_by": owner})

        # ── Step 5: end ──
        act.cmd_unlock(D, owner)
        sess.cmd_write(sid, json.dumps({"status": "done"}))
        conn = sqlite3.connect(ctx["db"])
        conn.row_factory = sqlite3.Row
        row = _chk(conn, "SELECT status FROM session_record WHERE session_id=?", (sid,))
        after_gate = _chk(conn, "SELECT count(*) as c FROM device_action_gate WHERE device_id=? AND status='locked'", (D,))
        assert row["status"] == "done", f"end后应为done, 实际={row['status']}"
        assert after_gate["c"] == 0, "end后应无活跃锁"
        conn.close()
        p("full_cycle", "step5:end", {"status": "done", "active_gates": 0})

        print("\n  ✅ 完整链路: idle→planning→waiting_confirm→task_doing→done 通过")

    # ══════════════════════════════════════════════
    # C10: 其他模式
    # ══════════════════════════════════════════════

    def test_c10_debug_mode(self, ctx):
        """F7/C10: debug模式 → status=debugging"""
        sess = ctx["session"]
        sess.cmd_create(D)
        conn = sqlite3.connect(ctx["db"])
        conn.row_factory = sqlite3.Row
        sid = conn.execute("SELECT session_id FROM session_record ORDER BY rowid DESC LIMIT 1").fetchone()[0]
        conn.close()

        # set-mission(debug)
        sess.cmd_write(sid, json.dumps({"mission_mode": "debug", "status": "debugging", "goal": "调试首页"}))

        conn = sqlite3.connect(ctx["db"])
        conn.row_factory = sqlite3.Row
        row = _chk(conn, "SELECT mission_mode, status, goal FROM session_record WHERE session_id=?", (sid,))
        conn.close()
        p("debug_mode", f"sid={sid}", row)
        assert row["mission_mode"] == "debug"
        assert row["status"] == "debugging"
        assert row["goal"] == "调试首页"
        ctx["sid"] = sid

    def test_c10_generate_mode(self, ctx):
        """F8/C10: generate模式 → confirm后status=generating"""
        sess = ctx["session"]
        sess.cmd_create(D)
        conn = sqlite3.connect(ctx["db"])
        conn.row_factory = sqlite3.Row
        sid = conn.execute("SELECT session_id FROM session_record ORDER BY rowid DESC LIMIT 1").fetchone()[0]
        conn.close()

        # generate 不锁设备, confirm 后 status=generating
        sess.cmd_write(sid, json.dumps({"mission_mode": "generate", "status": "planning", "goal": "生成结构"}))
        sess.cmd_plan_add(sid, "1", "生成UI结构")
        sess.cmd_write(sid, json.dumps({"status": "waiting_confirm"}))
        sess.cmd_write(sid, json.dumps({"status": "generating"}))

        conn = sqlite3.connect(ctx["db"])
        conn.row_factory = sqlite3.Row
        row = _chk(conn, "SELECT mission_mode, status FROM session_record WHERE session_id=?", (sid,))
        gate = _chk(conn, "SELECT count(*) as c FROM device_action_gate WHERE device_id=? AND status='locked'", (D,))
        conn.close()
        result = {"mission_mode": row["mission_mode"], "status": row["status"], "active_gates": gate["c"]}
        p("generate_mode", f"sid={sid}", result)
        assert row["mission_mode"] == "generate"
        assert row["status"] == "generating"
        assert gate["c"] == 0, "generate模式不应锁设备"
        ctx["sid"] = sid

    def test_c10_db_state_after_end(self, ctx):
        """F9/C10: end后DB状态清洁 — session done, 锁释放, 数据保留"""
        sess = ctx["session"]
        act = ctx["action"]
        sess.cmd_create(D)
        conn = sqlite3.connect(ctx["db"])
        conn.row_factory = sqlite3.Row
        sid = conn.execute("SELECT session_id FROM session_record ORDER BY rowid DESC LIMIT 1").fetchone()[0]
        conn.close()

        owner = f"session_{sid[-12:]}"

        # 完整链路
        sess.cmd_write(sid, json.dumps({"mission_mode": "execute", "status": "planning", "goal": "测试"}))
        sess.cmd_plan_add(sid, "1", "步骤1")
        sess.cmd_plan_add(sid, "2", "步骤2")
        sess.cmd_write(sid, json.dumps({"status": "waiting_confirm"}))
        act.cmd_lock(D, "dialogue", owner, "test", "7200")
        sess.cmd_write(sid, json.dumps({"status": "task_doing"}))

        # 执行过程中写了一些日志
        conn = sqlite3.connect(ctx["db"])
        conn.row_factory = sqlite3.Row
        step = conn.execute("SELECT id FROM session_plan_step WHERE session_id=? AND step_index=1", (sid,)).fetchone()
        conn.close()
        sess.cmd_action_add(sid, str(step["id"]), "step_action", "operate",
                         json.dumps({"script": "home()"}))

        # end
        act.cmd_unlock(D, owner)
        sess.cmd_write(sid, json.dumps({"status": "done"}))

        # 验证最终状态
        conn = sqlite3.connect(ctx["db"])
        conn.row_factory = sqlite3.Row
        sess_row = _chk(conn, "SELECT * FROM session_record WHERE session_id=?", (sid,))
        gates = conn.execute("SELECT count(*) as c FROM device_action_gate WHERE device_id=? AND status='locked'", (D,)).fetchone()
        steps = conn.execute("SELECT count(*) as c FROM session_plan_step WHERE session_id=?", (sid,)).fetchone()
        logs = conn.execute("SELECT count(*) as c FROM session_step_action").fetchone()
        unlock_logs = conn.execute("SELECT count(*) as c FROM device_action_gate WHERE device_id=? AND status='unlocked'", (D,)).fetchone()
        conn.close()

        result = {
            "session_status": sess_row["status"],
            "active_gates": gates["c"],
            "unlock_logs": unlock_logs["c"],
            "steps_kept": steps["c"],
            "action_logs": logs["c"],
        }
        p("end_cleanup", f"sid={sid}", result)
        assert sess_row["status"] == "done"
        assert gates["c"] == 0
        assert unlock_logs["c"] >= 1, "应有unlock记录"
        assert steps["c"] == 2, "end后步骤数据应保留"
        assert logs["c"] >= 1, "操作日志应保留"
