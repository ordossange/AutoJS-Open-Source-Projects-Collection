"""压力测试: 多轮对话稳定性 (F组)

测试多轮对话循环下的状态机一致性：
  F1: 5轮 step 循环 (标准压力)
  F2: 10轮 step 循环 (DB 写入压力)
  F3: 3次连续 session 生命周期 (状态隔离)
  F4: 混合结果 (completed+skipped) 执行
  F5: Gate 安全性 — 多轮后无泄漏锁
  F6: 日志量准确性 — 记录数匹配
  F7: 20轮高压力 execute 循环 (DB 写入+步骤数压力)
  F8: 混合模式切换 (execute ↔ explore 交替)
  F9: 同设备 5 会话交替执行 (快速创建/执行/销毁)
  F10: 50步极端压力 + 全量日志完整性

每个测试打印: 用例名 → 入参 → 出参
"""

import pytest, sqlite3, json, sys, os, time
from pathlib import Path
from importlib.machinery import SourceFileLoader

# ── 模块懒加载 ──
def _load_mod(name, path):
    return SourceFileLoader(name, str(path)).load_module()

def _import(name):
    INFRA = Path(__file__).parent.parent / "scripte"
    mods = {
        "session": INFRA / "process" / "cmd_session.py",
        "action": INFRA / "device" / "cmd_action.py",
    }
    return _load_mod(name, mods[name])


def p(name, params, result):
    """打印格式: 用例名 → 入参 → 出参"""
    print(f"\n  [{name}]")
    print(f"    入参: {params}")
    print(f"    出参: {result}")


def count_gates(conn, device_id, status="locked"):
    """统计设备 gate 数量"""
    return conn.execute(
        "SELECT count(*) as c FROM device_action_gate WHERE device_id=? AND status=?",
        (device_id, status)
    ).fetchone()["c"]


class TestMultiTurnStress:

    DEVICE = "58"

    def test_5_turn_cycle(self, db):
        """F1: 5轮 step 循环"""
        sess = _import("session")
        act = _import("action")
        sess.DB_PATH = db
        act.DB_PATH = db
        device = self.DEVICE

        # ① 创建 session
        sess.cmd_create(device)
        conn = sqlite3.connect(db)
        conn.row_factory = sqlite3.Row
        sid = conn.execute("SELECT session_id FROM session_record ORDER BY rowid DESC LIMIT 1").fetchone()[0]
        conn.close()

        # ② set_mission → planning
        sess.cmd_write(sid, json.dumps({"mission_mode": "execute", "status": "planning", "goal": "多轮压力测试"}))

        # ③ plan: 5 steps
        for i in range(1, 6):
            sess.cmd_plan_add(sid, str(i), f"第{i}步操作")
        sess.cmd_write(sid, json.dumps({"status": "waiting_confirm"}))

        # ④ confirm (lock)
        owner = f"session_{sid[-12:]}"
        lock_r = act.cmd_lock(device, "dialogue", owner, "多轮压力测试", "7200")
        sess.cmd_write(sid, json.dumps({"status": "task_doing"}))

        # ⑤ 5轮 execute + review
        conn = sqlite3.connect(db)
        conn.row_factory = sqlite3.Row
        steps = conn.execute(
            "SELECT id, step_index, description FROM session_plan_step WHERE session_id=? ORDER BY step_index",
            (sid)
        ).fetchall()
        conn.close()

        for step in steps:
            step_id = step["id"]
            # execute (DB 层验证 — 不调真实 WS)
            act._device_op(device, "submit", owner_id=owner, script=f"step_{step['step_index']}()\nconsole.log('Result:')")
            # review
            sess.cmd_action_add(sid, str(step_id), "step_action", "review",
                             json.dumps({"status": "completed"}))
            conn = sqlite3.connect(db)
            conn.row_factory = sqlite3.Row
            updated = conn.execute(
                "SELECT status FROM session_plan_step WHERE id=?", (step_id)
            ).fetchone()
            conn.close()
            # 保持 planned 状态(还未调 plan-update)
            # 实际 review 需要调 plan-update 来更新 step 状态

        # ⑤b 真正的 review: 更新 step status
        for step in steps:
            step_id = step["id"]
            sess.cmd_plan_update(str(step_id), json.dumps({"status": "completed"}))
            sess.cmd_action_add(sid, str(step_id), "step_action", "review",
                             json.dumps({"status": "completed"}))

        # 检查所有 step 是否 terminal
        conn = sqlite3.connect(db)
        conn.row_factory = sqlite3.Row
        all_steps = conn.execute(
            "SELECT status FROM session_plan_step WHERE session_id=?", (sid)
        ).fetchall()
        all_terminal = all(s["status"] in ("completed", "skipped", "amended") for s in all_steps)
        if all_terminal:
            sess.cmd_write(sid, json.dumps({"status": "done"}))

        # ⑥ end (unlock)
        act.cmd_unlock(device, owner)

        # 验证
        conn = sqlite3.connect(db)
        conn.row_factory = sqlite3.Row
        sess_row = conn.execute("SELECT status FROM session_record WHERE session_id=?", (sid,)).fetchone()
        active_gates = count_gates(conn, device)
        step_count = conn.execute(
            "SELECT count(*) as c FROM session_plan_step WHERE session_id=?", (sid)
        ).fetchone()["c"]
        log_count = conn.execute(
            "SELECT count(*) as c FROM session_step_action WHERE step_id IN "
            "(SELECT id FROM session_plan_step WHERE session_id=?)", (sid)
        ).fetchone()["c"]
        conn.close()

        result = {
            "session_status": sess_row["status"],
            "active_gates": active_gates,
            "total_steps": step_count,
            "step_logs": log_count,
        }
        p("F1", f"sid={sid}, steps=5, device={device}", result)
        assert sess_row["status"] == "done"
        assert active_gates == 0
        assert step_count == 5
        assert log_count >= 5  # 每步至少 1 条 review log

    def test_10_turn_cycle(self, db):
        """F2: 10轮 step 循环 (DB 写入压力)"""
        sess = _import("session")
        act = _import("action")
        sess.DB_PATH = db
        act.DB_PATH = db
        device = self.DEVICE
        n = 10

        # ① 创建 session
        sess.cmd_create(device)
        conn = sqlite3.connect(db)
        conn.row_factory = sqlite3.Row
        sid = conn.execute("SELECT session_id FROM session_record ORDER BY rowid DESC LIMIT 1").fetchone()[0]
        conn.close()

        # ② set_mission → planning
        sess.cmd_write(sid, json.dumps({"mission_mode": "execute", "status": "planning", "goal": "10轮压力测试"}))

        # ③ plan: n steps
        for i in range(1, n + 1):
            sess.cmd_plan_add(sid, str(i), f"第{i}步操作")
        sess.cmd_write(sid, json.dumps({"status": "waiting_confirm"}))

        # ④ confirm (lock)
        owner = f"session_{sid[-12:]}"
        act.cmd_lock(device, "dialogue", owner, "10轮压力测试", "7200")
        sess.cmd_write(sid, json.dumps({"status": "task_doing"}))

        # ⑤ n 轮 review
        conn = sqlite3.connect(db)
        conn.row_factory = sqlite3.Row
        steps = conn.execute(
            "SELECT id, step_index FROM session_plan_step WHERE session_id=? ORDER BY step_index",
            (sid)
        ).fetchall()
        conn.close()

        for step in steps:
            step_id = step["id"]
            sess.cmd_plan_update(str(step_id), json.dumps({"status": "completed"}))
            sess.cmd_action_add(sid, str(step_id), "step_action", "review",
                             json.dumps({"status": "completed"}))

        # 检查是否全部 terminal
        conn = sqlite3.connect(db)
        conn.row_factory = sqlite3.Row
        all_steps = conn.execute(
            "SELECT status FROM session_plan_step WHERE session_id=?", (sid)
        ).fetchall()
        conn.close()
        all_terminal = all(s["status"] in ("completed", "skipped", "amended") for s in all_steps)
        if all_terminal:
            sess.cmd_write(sid, json.dumps({"status": "done"}))

        # ⑥ end (unlock)
        act.cmd_unlock(device, owner)

        # 验证
        conn = sqlite3.connect(db)
        conn.row_factory = sqlite3.Row
        sess_row = conn.execute("SELECT status FROM session_record WHERE session_id=?", (sid,)).fetchone()
        active_gates = count_gates(conn, device)
        step_count = conn.execute(
            "SELECT count(*) as c FROM session_plan_step WHERE session_id=?", (sid)
        ).fetchone()["c"]
        dev_action_count = conn.execute(
            "SELECT count(*) as c FROM device_action WHERE device_id=?", (device)
        ).fetchone()["c"]
        conn.close()

        result = {
            "session_status": sess_row["status"],
            "active_gates": active_gates,
            "total_steps": step_count,
            "device_actions": dev_action_count,
        }
        p("F2", f"sid={sid}, steps={n}, device={device}", result)
        assert sess_row["status"] == "done"
        assert active_gates == 0
        assert step_count == n
        assert dev_action_count == 0  # 单元测试无 WS，不产生 device_action

    def test_3_consecutive_sessions(self, db):
        """F3: 3次连续 session 生命周期"""
        sess = _import("session")
        act = _import("action")
        sess.DB_PATH = db
        act.DB_PATH = db
        device = self.DEVICE

        session_ids = []

        for cycle_idx in range(1, 4):
            # ① 手动创建 session (防 int(time.time()) 同秒冲突)
            sid = f"stress_{cycle_idx}_{int(time.time()*1000) % 100000}_{device}"
            conn = sqlite3.connect(db)
            now = time.strftime("%Y-%m-%dT%H:%M:%SZ")
            conn.execute(
                "INSERT INTO session_record(session_id,device_id,status,created_at,updated_at) VALUES(?,?,?,?,?)",
                (sid, device, "idle", now, now))
            conn.commit()
            conn.close()
            session_ids.append(sid)

            # ② set_mission → planning
            sess.cmd_write(sid, json.dumps({"mission_mode": "execute", "status": "planning", "goal": f"第{cycle_idx}轮"}))

            # ③ plan
            for i in range(1, 4):
                sess.cmd_plan_add(sid, str(i), f"轮{cycle_idx}步{i}")
            sess.cmd_write(sid, json.dumps({"status": "waiting_confirm"}))

            # ④ confirm (lock)
            owner = f"session_{sid[-12:]}"
            act.cmd_lock(device, "dialogue", owner, f"轮{cycle_idx}", "7200")
            sess.cmd_write(sid, json.dumps({"status": "task_doing"}))

            # ⑤ review all steps
            conn = sqlite3.connect(db)
            conn.row_factory = sqlite3.Row
            steps = conn.execute(
                "SELECT id FROM session_plan_step WHERE session_id=? ORDER BY step_index",
                (sid)
            ).fetchall()
            conn.close()

            for step in steps:
                sess.cmd_plan_update(str(step["id"]), json.dumps({"status": "completed"}))
                sess.cmd_action_add(sid, str(step["id"]), "step_action", "review",
                                 json.dumps({"status": "completed"}))

            # 全部 terminal?
            conn = sqlite3.connect(db)
            conn.row_factory = sqlite3.Row
            all_steps = conn.execute(
                "SELECT status FROM session_plan_step WHERE session_id=?", (sid)
            ).fetchall()
            conn.close()
            if all(s["status"] in ("completed", "skipped", "amended") for s in all_steps):
                sess.cmd_write(sid, json.dumps({"status": "done"}))

            # ⑥ end (unlock)
            act.cmd_unlock(device, owner)

        # 最终验证
        conn = sqlite3.connect(db)
        conn.row_factory = sqlite3.Row

        # 所有 session 都 done
        sessions = conn.execute("SELECT session_id, status FROM session_record").fetchall()
        active_gates = count_gates(conn, device)
        total_sessions = len([s for s in sessions if s["session_id"] in session_ids])
        all_done = all(s["status"] == "done" for s in sessions if s["session_id"] in session_ids)

        result = {
            "total_sessions": total_sessions,
            "all_done": all_done,
            "active_gates": active_gates,
            "session_ids": session_ids,
            "sessions_summary": {s["session_id"][-8:]: s["status"] for s in sessions if s["session_id"] in session_ids},
        }
        conn.close()

        p("F3", f"iterations=3, device={device}", result)
        assert total_sessions == 3
        assert all_done
        assert active_gates == 0

    def test_mixed_results(self, db):
        """F4: 混合结果 (completed + skipped)"""
        sess = _import("session")
        act = _import("action")
        sess.DB_PATH = db
        act.DB_PATH = db
        device = self.DEVICE

        # ① 创建 session
        sess.cmd_create(device)
        conn = sqlite3.connect(db)
        conn.row_factory = sqlite3.Row
        sid = conn.execute("SELECT session_id FROM session_record ORDER BY rowid DESC LIMIT 1").fetchone()[0]
        conn.close()

        # ② set_mission
        sess.cmd_write(sid, json.dumps({"mission_mode": "execute", "status": "planning", "goal": "混合结果测试"}))

        # ③ plan: 7 steps (各种结果)
        results = ["completed", "completed", "skipped", "completed", "skipped", "completed", "amended"]
        for i, r in enumerate(results, 1):
            sess.cmd_plan_add(sid, str(i), f"第{i}步({r})")
        sess.cmd_write(sid, json.dumps({"status": "waiting_confirm"}))

        # ④ confirm
        owner = f"session_{sid[-12:]}"
        act.cmd_lock(device, "dialogue", owner, "混合结果", "7200")
        sess.cmd_write(sid, json.dumps({"status": "task_doing"}))

        # ⑤ 按预设结果 review
        conn = sqlite3.connect(db)
        conn.row_factory = sqlite3.Row
        steps = conn.execute(
            "SELECT id, step_index FROM session_plan_step WHERE session_id=? ORDER BY step_index",
            (sid)
        ).fetchall()
        conn.close()

        for step, expected_result in zip(steps, results):
            sess.cmd_plan_update(str(step["id"]), json.dumps({"status": expected_result}))
            sess.cmd_action_add(sid, str(step["id"]), "step_action", "review",
                             json.dumps({"status": expected_result}))

        # 检查全部 terminal → done
        conn = sqlite3.connect(db)
        conn.row_factory = sqlite3.Row
        all_steps = conn.execute(
            "SELECT step_index, status FROM session_plan_step WHERE session_id=? ORDER BY step_index",
            (sid)
        ).fetchall()
        conn.close()
        all_terminal = all(s["status"] in ("completed", "skipped", "amended") for s in all_steps)
        if all_terminal:
            sess.cmd_write(sid, json.dumps({"status": "done"}))

        # ⑥ end
        act.cmd_unlock(device, owner)

        # 验证
        conn = sqlite3.connect(db)
        conn.row_factory = sqlite3.Row
        sess_row = conn.execute("SELECT status FROM session_record WHERE session_id=?", (sid,)).fetchone()
        active_gates = count_gates(conn, device)
        step_statuses = {
            f"step_{s['step_index']}": s["status"] for s in all_steps
        }
        conn.close()

        result = {
            "session_status": sess_row["status"],
            "active_gates": active_gates,
            "step_results": step_statuses,
            "all_terminal": all_terminal,
        }
        p("F4", f"sid={sid}, results={results}", result)
        assert sess_row["status"] == "done"
        assert active_gates == 0
        assert all_terminal
        assert sum(1 for s in all_steps if s["status"] == "completed") == 4
        assert sum(1 for s in all_steps if s["status"] == "skipped") == 2
        assert sum(1 for s in all_steps if s["status"] == "amended") == 1

    def test_gate_safety(self, db):
        """F5: Gate 安全性 — 多轮后无泄漏锁"""
        sess = _import("session")
        act = _import("action")
        sess.DB_PATH = db
        act.DB_PATH = db
        device = self.DEVICE

        # 创建3个 session 验证 gate 隔离
        for run in range(3):
            # 手动创建 session (防同秒冲突)
            sid = f"gate_{run}_{int(time.time()*1000) % 100000}_{device}"
            conn = sqlite3.connect(db)
            now = time.strftime("%Y-%m-%dT%H:%M:%SZ")
            conn.execute(
                "INSERT INTO session_record(session_id,device_id,status,created_at,updated_at) VALUES(?,?,?,?,?)",
                (sid, device, "idle", now, now))
            conn.commit()
            conn.close()

            sess.cmd_write(sid, json.dumps({"mission_mode": "execute", "status": "planning", "goal": f"run{run}"}))
            sess.cmd_plan_add(sid, "1", f"run{run}-step1")
            sess.cmd_plan_add(sid, "2", f"run{run}-step2")
            sess.cmd_write(sid, json.dumps({"status": "waiting_confirm"}))

            owner = f"session_{sid[-12:]}"
            act.cmd_lock(device, "dialogue", owner, f"run{run}", "7200")
            sess.cmd_write(sid, json.dumps({"status": "task_doing"}))

            # 执行 2 步
            conn = sqlite3.connect(db)
            conn.row_factory = sqlite3.Row
            steps = conn.execute(
                "SELECT id FROM session_plan_step WHERE session_id=? ORDER BY step_index", (sid)
            ).fetchall()
            conn.close()

            for step in steps:
                sess.cmd_plan_update(str(step["id"]), json.dumps({"status": "completed"}))
                sess.cmd_action_add(sid, str(step["id"]), "step_action", "review",
                                 json.dumps({"status": "completed"}))

            # done
            conn = sqlite3.connect(db)
            conn.row_factory = sqlite3.Row
            all_steps = conn.execute(
                "SELECT status FROM session_plan_step WHERE session_id=?", (sid)
            ).fetchall()
            conn.close()
            if all(s["status"] in ("completed", "skipped", "amended") for s in all_steps):
                sess.cmd_write(sid, json.dumps({"status": "done"}))

            # mid-check: 执行 unlock 前 gate 应该还有 1 个
            conn_mid = sqlite3.connect(db)
            conn_mid.row_factory = sqlite3.Row
            mid_gates = count_gates(conn_mid, device)
            conn_mid.close()
            if mid_gates > 0:
                act.cmd_unlock(device, owner)

        # 最终: 确保所有 gate 已释放
        conn = sqlite3.connect(db)
        conn.row_factory = sqlite3.Row
        final_gates = count_gates(conn, device)
        session_count = conn.execute("SELECT count(*) as c FROM session_record WHERE session_id LIKE 'gate_%%'").fetchone()["c"]
        all_sessions_done = conn.execute(
            "SELECT count(*) as c FROM session_record WHERE status='done'"
        ).fetchone()["c"]
        gate_details = conn.execute(
            "SELECT gate_id, owner_id, status FROM device_action_gate WHERE device_id=?",
            (device)
        ).fetchall()
        conn.close()

        result = {
            "total_sessions": session_count,
            "done_sessions": all_sessions_done,
            "active_gates": final_gates,
            "gate_details": [dict(g) for g in gate_details],
        }
        p("F5", "3 sessions x 2 steps each", result)
        assert final_gates == 0
        assert session_count == 3
        assert all_sessions_done == 3

    def test_log_volume_accuracy(self, db):
        """F6: 日志量准确性"""
        sess = _import("session")
        act = _import("action")
        sess.DB_PATH = db
        act.DB_PATH = db
        device = self.DEVICE
        n_turns = 8

        # 创建 session
        sess.cmd_create(device)
        conn = sqlite3.connect(db)
        conn.row_factory = sqlite3.Row
        sid = conn.execute("SELECT session_id FROM session_record ORDER BY rowid DESC LIMIT 1").fetchone()[0]
        conn.close()

        sess.cmd_write(sid, json.dumps({"mission_mode": "execute", "status": "planning", "goal": "日志量测试"}))
        for i in range(1, n_turns + 1):
            sess.cmd_plan_add(sid, str(i), f"第{i}步")
        sess.cmd_write(sid, json.dumps({"status": "waiting_confirm"}))

        owner = f"session_{sid[-12:]}"
        act.cmd_lock(device, "dialogue", owner, "日志量测试", "7200")
        sess.cmd_write(sid, json.dumps({"status": "task_doing"}))

        # 每步 3 条日志: knowledge_lookup + submit + review
        conn = sqlite3.connect(db)
        conn.row_factory = sqlite3.Row
        steps = conn.execute(
            "SELECT id, step_index FROM session_plan_step WHERE session_id=? ORDER BY step_index",
            (sid)
        ).fetchall()
        conn.close()

        for step in steps:
            sess.cmd_action_add(sid, str(step["id"]), "step_action", "knowledge_lookup",
                             json.dumps({"funs": []}))
            sess.cmd_action_add(sid, str(step["id"]), "step_action", "submit",
                             json.dumps({"script": f"step_{step['step_index']}()\nconsole.log('Result:')"}))
            sess.cmd_plan_update(str(step["id"]), json.dumps({"status": "completed"}))
            sess.cmd_action_add(sid, str(step["id"]), "step_action", "review",
                             json.dumps({"status": "completed"}))

        # done
        conn = sqlite3.connect(db)
        conn.row_factory = sqlite3.Row
        all_steps = conn.execute(
            "SELECT status FROM session_plan_step WHERE session_id=?", (sid)
        ).fetchall()
        conn.close()
        if all(s["status"] in ("completed", "skipped", "amended") for s in all_steps):
            sess.cmd_write(sid, json.dumps({"status": "done"}))

        act.cmd_unlock(device, owner)

        # 验证日志量
        conn = sqlite3.connect(db)
        conn.row_factory = sqlite3.Row

        total_logs = conn.execute(
            "SELECT count(*) as c FROM session_step_action WHERE step_id IN "
            "(SELECT id FROM session_plan_step WHERE session_id=?)", (sid)
        ).fetchone()["c"]

        # 按 phase 分组统计
        by_phase = conn.execute(
            "SELECT phase, count(*) as c FROM session_step_action WHERE step_id IN "
            "(SELECT id FROM session_plan_step WHERE session_id=?) GROUP BY phase ORDER BY phase",
            (sid)
        ).fetchall()

        # 检查每个 step_action 的 content 不是 NULL
        null_content = conn.execute(
            "SELECT count(*) as c FROM session_step_action WHERE step_id IN "
            "(SELECT id FROM session_plan_step WHERE session_id=?) AND content IS NULL",
            (sid)
        ).fetchone()["c"]

        conn.close()

        expected_logs = n_turns * 3  # 8 steps × 3 logs each
        result = {
            "total_logs": total_logs,
            "expected": expected_logs,
            "by_phase": {p["phase"]: p["c"] for p in by_phase},
            "null_content_count": null_content,
        }
        p("F6", f"sid={sid}, turns={n_turns}, expected_logs={expected_logs}", result)
        assert total_logs == expected_logs
        assert null_content == 0
        assert len(by_phase) == 3  # knowledge_lookup, submit, review

    def test_20_turn_stress(self, db):
        """F7: 20\u8f6e\u9ad8\u538b\u529b execute \u5faa\u73af"""
        sess = _import("session")
        act = _import("action")
        sess.DB_PATH = db
        act.DB_PATH = db
        device = self.DEVICE
        n = 20

        sess.cmd_create(device)
        conn = sqlite3.connect(db)
        conn.row_factory = sqlite3.Row
        sid = conn.execute("SELECT session_id FROM session_record ORDER BY rowid DESC LIMIT 1").fetchone()[0]
        conn.close()

        sess.cmd_write(sid, json.dumps({"mission_mode": "execute", "status": "planning", "goal": "20\u8f6e\u538b\u529b\u6d4b\u8bd5"}))
        for i in range(1, n + 1):
            sess.cmd_plan_add(sid, str(i), f"\u7b2c{i}\u6b65\u64cd\u4f5c")
        sess.cmd_write(sid, json.dumps({"status": "waiting_confirm"}))

        owner = f"session_{sid[-12:]}"
        act.cmd_lock(device, "dialogue", owner, "20\u8f6e\u538b\u529b\u6d4b\u8bd5", "7200")
        sess.cmd_write(sid, json.dumps({"status": "task_doing"}))

        conn = sqlite3.connect(db)
        conn.row_factory = sqlite3.Row
        steps = conn.execute(
            "SELECT id FROM session_plan_step WHERE session_id=? ORDER BY step_index",
            (sid)
        ).fetchall()
        conn.close()

        for step in steps:
            step_id = step["id"]
            sess.cmd_plan_update(str(step_id), json.dumps({"status": "completed"}))
            sess.cmd_action_add(sid, str(step_id), "step_action", "review",
                             json.dumps({"status": "completed"}))

        conn = sqlite3.connect(db)
        conn.row_factory = sqlite3.Row
        all_steps = conn.execute(
            "SELECT status FROM session_plan_step WHERE session_id=?", (sid)
        ).fetchall()
        conn.close()
        all_terminal = all(s["status"] in ("completed", "skipped", "amended") for s in all_steps)
        if all_terminal:
            sess.cmd_write(sid, json.dumps({"status": "done"}))

        act.cmd_unlock(device, owner)

        conn = sqlite3.connect(db)
        conn.row_factory = sqlite3.Row
        sess_row = conn.execute("SELECT status FROM session_record WHERE session_id=?", (sid,)).fetchone()
        active_gates = count_gates(conn, device)
        step_count = conn.execute(
            "SELECT count(*) as c FROM session_plan_step WHERE session_id=?", (sid)
        ).fetchone()["c"]
        log_count = conn.execute(
            "SELECT count(*) as c FROM session_step_action WHERE step_id IN "
            "(SELECT id FROM session_plan_step WHERE session_id=?)", (sid)
        ).fetchone()["c"]
        conn.close()

        result = {
            "session_status": sess_row["status"],
            "active_gates": active_gates,
            "total_steps": step_count,
            "step_logs": log_count,
        }
        p("F7", f"sid={sid}, steps={n}, device={device}", result)
        assert sess_row["status"] == "done"
        assert active_gates == 0
        assert step_count == n
        assert log_count == n

    def test_mixed_execute_explore(self, db):
        """F8: \u6df7\u5408\u6a21\u5f0f\u5207\u6362"""
        sess = _import("session")
        act = _import("action")
        sess.DB_PATH = db
        act.DB_PATH = db
        device = self.DEVICE

        sess.cmd_create(device)
        conn = sqlite3.connect(db)
        conn.row_factory = sqlite3.Row
        sid = conn.execute("SELECT session_id FROM session_record ORDER BY rowid DESC LIMIT 1").fetchone()[0]
        conn.close()

        modes = ["execute", "explore", "execute", "explore", "execute"]
        sess.cmd_write(sid, json.dumps({"mission_mode": modes[0], "status": "planning",
                                        "goal": "\u6df7\u5408\u6a21\u5f0f\u538b\u529b\u6d4b\u8bd5"}))

        for i, m in enumerate(modes, 1):
            sess.cmd_plan_add(sid, str(i), f"\u7b2c{i}\u6b65(\u6a21\u5f0f:{m})")
        sess.cmd_write(sid, json.dumps({"status": "waiting_confirm"}))

        owner = f"session_{sid[-12:]}"
        act.cmd_lock(device, "dialogue", owner, "\u6df7\u5408\u6a21\u5f0f\u5207\u6362", "7200")
        sess.cmd_write(sid, json.dumps({"status": "task_doing"}))

        conn = sqlite3.connect(db)
        conn.row_factory = sqlite3.Row
        steps = conn.execute(
            "SELECT id, step_index FROM session_plan_step WHERE session_id=? ORDER BY step_index",
            (sid)
        ).fetchall()
        conn.close()

        for step, mode in zip(steps, modes):
            step_id = step["id"]
            sess.cmd_write(sid, json.dumps({"mission_mode": mode}))
            sess.cmd_plan_update(str(step_id), json.dumps({"status": "completed"}))
            sess.cmd_action_add(sid, str(step_id), "step_action", "review",
                             json.dumps({"status": "completed", "mode": mode}))

        conn = sqlite3.connect(db)
        conn.row_factory = sqlite3.Row
        all_steps = conn.execute(
            "SELECT status FROM session_plan_step WHERE session_id=?", (sid)
        ).fetchall()
        conn.close()
        all_terminal = all(s["status"] in ("completed", "skipped", "amended") for s in all_steps)
        if all_terminal:
            sess.cmd_write(sid, json.dumps({"status": "done"}))

        act.cmd_unlock(device, owner)

        conn = sqlite3.connect(db)
        conn.row_factory = sqlite3.Row
        sess_row = conn.execute("SELECT status FROM session_record WHERE session_id=?", (sid,)).fetchone()
        active_gates = count_gates(conn, device)
        mode_logs = conn.execute(
            "SELECT count(*) as c FROM session_step_action WHERE step_id IN "
            "(SELECT id FROM session_plan_step WHERE session_id=?) AND phase='review'",
            (sid)
        ).fetchone()["c"]
        conn.close()

        result = {
            "session_status": sess_row["status"],
            "active_gates": active_gates,
            "total_steps": len(modes),
            "mode_logs": mode_logs,
        }
        p("F8", f"sid={sid}, modes={modes}, device={device}", result)
        assert sess_row["status"] == "done"
        assert active_gates == 0
        assert mode_logs == len(modes)

    def test_5_rapid_sessions(self, db):
        """F9: \u540c\u8bbe\u5907 5 \u4f1a\u8bdd\u4ea4\u66ff\u6267\u884c"""
        sess = _import("session")
        act = _import("action")
        sess.DB_PATH = db
        act.DB_PATH = db
        device = self.DEVICE
        n_sessions = 5

        session_ids = []
        for cycle_idx in range(1, n_sessions + 1):
            sid = f"rapid_{cycle_idx}_{int(time.time()*1000) % 100000}_{device}"
            conn = sqlite3.connect(db)
            now = time.strftime("%Y-%m-%dT%H:%M:%SZ")
            conn.execute(
                "INSERT INTO session_record(session_id,device_id,status,created_at,updated_at) VALUES(?,?,?,?,?)",
                (sid, device, "idle", now, now))
            conn.commit()
            conn.close()
            session_ids.append(sid)

            sess.cmd_write(sid, json.dumps({"mission_mode": "execute", "status": "planning",
                                            "goal": f"\u5feb\u901f\u4f1a\u8bdd{cycle_idx}"}))
            for i in range(1, 4):
                sess.cmd_plan_add(sid, str(i), f"\u4f1a\u8bdd{cycle_idx}\u6b65{i}")
            sess.cmd_write(sid, json.dumps({"status": "waiting_confirm"}))

            owner = f"session_{sid[-12:]}"
            act.cmd_lock(device, "dialogue", owner, f"\u4f1a\u8bdd{cycle_idx}", "7200")
            sess.cmd_write(sid, json.dumps({"status": "task_doing"}))

            conn = sqlite3.connect(db)
            conn.row_factory = sqlite3.Row
            steps = conn.execute(
                "SELECT id FROM session_plan_step WHERE session_id=? ORDER BY step_index",
                (sid)
            ).fetchall()
            conn.close()

            for step in steps:
                sess.cmd_plan_update(str(step["id"]), json.dumps({"status": "completed"}))
                sess.cmd_action_add(sid, str(step["id"]), "step_action", "review",
                                 json.dumps({"status": "completed"}))

            conn = sqlite3.connect(db)
            conn.row_factory = sqlite3.Row
            all_steps = conn.execute(
                "SELECT status FROM session_plan_step WHERE session_id=?", (sid)
            ).fetchall()
            conn.close()
            if all(s["status"] in ("completed", "skipped", "amended") for s in all_steps):
                sess.cmd_write(sid, json.dumps({"status": "done"}))

            act.cmd_unlock(device, owner)

        conn = sqlite3.connect(db)
        conn.row_factory = sqlite3.Row
        done_count = conn.execute(
            "SELECT count(*) as c FROM session_record WHERE status='done'"
        ).fetchone()["c"]
        active_gates = count_gates(conn, device)
        total_sessions = conn.execute("SELECT count(*) as c FROM session_record").fetchone()["c"]
        conn.close()

        result = {
            "total_sessions": total_sessions,
            "done_sessions": done_count,
            "active_gates": active_gates,
        }
        p("F9", f"device={device}, sessions={n_sessions}", result)
        assert done_count == total_sessions - 1  # exclude conftest seed session
        assert active_gates == 0
        assert total_sessions == n_sessions + 1  # +1 for conftest seed session

    def test_50_step_extreme_stress(self, db):
        """F10: 50\u6b65\u6781\u7aef\u538b\u529b + \u5168\u91cf\u65e5\u5fd7\u5b8c\u6574\u6027"""
        sess = _import("session")
        act = _import("action")
        sess.DB_PATH = db
        act.DB_PATH = db
        device = self.DEVICE
        n = 50

        sess.cmd_create(device)
        conn = sqlite3.connect(db)
        conn.row_factory = sqlite3.Row
        sid = conn.execute("SELECT session_id FROM session_record ORDER BY rowid DESC LIMIT 1").fetchone()[0]
        conn.close()

        sess.cmd_write(sid, json.dumps({"mission_mode": "execute", "status": "planning",
                                        "goal": "50\u6b65\u6781\u7aef\u538b\u529b\u6d4b\u8bd5"}))
        for i in range(1, n + 1):
            sess.cmd_plan_add(sid, str(i), f"\u7b2c{i}\u6b65\u64cd\u4f5c")
        sess.cmd_write(sid, json.dumps({"status": "waiting_confirm"}))

        owner = f"session_{sid[-12:]}"
        act.cmd_lock(device, "dialogue", owner, "50\u6b65\u6781\u7aef\u538b\u529b", "7200")
        sess.cmd_write(sid, json.dumps({"status": "task_doing"}))

        conn = sqlite3.connect(db)
        conn.row_factory = sqlite3.Row
        steps = conn.execute(
            "SELECT id FROM session_plan_step WHERE session_id=? ORDER BY step_index",
            (sid)
        ).fetchall()
        conn.close()

        for step in steps:
            step_id = step["id"]
            sess.cmd_action_add(sid, str(step_id), "step_action", "knowledge_lookup",
                             json.dumps({"funs": []}))
            sess.cmd_action_add(sid, str(step_id), "step_action", "submit",
                             json.dumps({"script": f"step_{step_id}_exec()\nconsole.log(\'OK\')"}))
            sess.cmd_plan_update(str(step_id), json.dumps({"status": "completed"}))
            sess.cmd_action_add(sid, str(step_id), "step_action", "review",
                             json.dumps({"status": "completed"}))

        conn = sqlite3.connect(db)
        conn.row_factory = sqlite3.Row
        all_steps = conn.execute(
            "SELECT status FROM session_plan_step WHERE session_id=?", (sid)
        ).fetchall()
        conn.close()
        all_terminal = all(s["status"] in ("completed", "skipped", "amended") for s in all_steps)
        if all_terminal:
            sess.cmd_write(sid, json.dumps({"status": "done"}))

        act.cmd_unlock(device, owner)

        conn = sqlite3.connect(db)
        conn.row_factory = sqlite3.Row
        sess_row = conn.execute("SELECT status FROM session_record WHERE session_id=?", (sid,)).fetchone()
        active_gates = count_gates(conn, device)
        step_count = conn.execute(
            "SELECT count(*) as c FROM session_plan_step WHERE session_id=?", (sid)
        ).fetchone()["c"]
        total_logs = conn.execute(
            "SELECT count(*) as c FROM session_step_action WHERE step_id IN "
            "(SELECT id FROM session_plan_step WHERE session_id=?)", (sid)
        ).fetchone()["c"]

        by_phase = conn.execute(
            "SELECT phase, count(*) as c FROM session_step_action WHERE step_id IN "
            "(SELECT id FROM session_plan_step WHERE session_id=?) GROUP BY phase ORDER BY phase",
            (sid)
        ).fetchall()

        null_content = conn.execute(
            "SELECT count(*) as c FROM session_step_action WHERE step_id IN "
            "(SELECT id FROM session_plan_step WHERE session_id=?) AND content IS NULL",
            (sid)
        ).fetchone()["c"]

        step_log_counts = conn.execute(
            "SELECT step_id, count(*) as c FROM session_step_action WHERE step_id IN "
            "(SELECT id FROM session_plan_step WHERE session_id=?) GROUP BY step_id ORDER BY step_id",
            (sid)
        ).fetchall()

        conn.close()

        expected_logs = n * 3
        incomplete_steps = [s["step_id"] for s in step_log_counts if s["c"] != 3]
        result = {
            "session_status": sess_row["status"],
            "active_gates": active_gates,
            "total_steps": step_count,
            "total_logs": total_logs,
            "expected_logs": expected_logs,
            "by_phase": {p["phase"]: p["c"] for p in by_phase},
            "null_content_count": null_content,
            "incomplete_log_steps": incomplete_steps[:5],
        }
        p("F10", f"sid={sid}, steps={n}, expected_logs={expected_logs}", result)
        assert sess_row["status"] == "done"
        assert active_gates == 0
        assert step_count == n
        assert total_logs == expected_logs
        assert null_content == 0
        assert len(incomplete_steps) == 0
        assert len(by_phase) == 3
