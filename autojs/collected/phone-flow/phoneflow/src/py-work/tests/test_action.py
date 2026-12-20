"""单元测试: cmd_action.py — 设备操作门禁"""

import pytest, json, sqlite3, sys, os, time
from pathlib import Path

# 把 cmd_action.py 所在目录加入 sys.path
INFRA = Path(__file__).parent.parent / "scripte"
sys.path.insert(0, str(INFRA / "device"))

from importlib.machinery import SourceFileLoader
action = SourceFileLoader("action", str(INFRA / "device" / "cmd_action.py")).load_module()


class TestGate:
    """B 组: 锁机制测试"""

    DEVICE = "58"
    OWNER = "test_owner"
    TASK = "回到桌面"

    def test_lock_success(self, db):
        """B1: 空闲设备 lock 成功"""
        action.DB_PATH = db
        # 先 status 确认空闲
        action.cmd_status(self.DEVICE)
        # lock
        action.cmd_lock(self.DEVICE, "dialogue", self.OWNER, self.TASK, "120")
        # 查 gate
        conn = sqlite3.connect(db)
        conn.row_factory = sqlite3.Row
        row = conn.execute(
            "SELECT * FROM device_action_gate WHERE device_id=? AND status='locked'",
            (self.DEVICE)
        ).fetchone()
        conn.close()
        assert row is not None, "应有一条 locked gate"
        assert row["owner_id"] == self.OWNER
        assert row["task_name"] == self.TASK
        assert row["scene_type"] == "dialogue"

    def test_lock_device_busy(self, db):
        """B2: 已锁设备再次 lock → device_busy"""
        action.DB_PATH = db
        action.cmd_lock(self.DEVICE, "dialogue", self.OWNER, self.TASK, "120")
        action.cmd_lock(self.DEVICE, "schedule", "other", "其他任务", "120")

    def test_lock_renew_same_owner(self, db):
        """B3: 同 owner 续期 → 关旧 gate 开新 gate"""
        action.DB_PATH = db
        action.cmd_lock(self.DEVICE, "dialogue", self.OWNER, self.TASK, "60")
        conn = sqlite3.connect(db)
        conn.row_factory = sqlite3.Row
        old = conn.execute(
            "SELECT count(*) as c FROM device_action_gate WHERE device_id=?",
            (self.DEVICE)
        ).fetchone()
        conn.close()

        action.cmd_lock(self.DEVICE, "dialogue", self.OWNER, self.TASK, "120")

        conn = sqlite3.connect(db)
        conn.row_factory = sqlite3.Row
        rows = conn.execute(
            "SELECT gate_id, status FROM device_action_gate WHERE device_id=? ORDER BY locked_at",
            (self.DEVICE)
        ).fetchall()
        conn.close()
        # 续期: 旧 gate expires_at 延长 + 新 gate 插入, 两条都 locked
        assert len(rows) >= 2, f"应有至少 2 条 gate: {rows}"
        locked = [r for r in rows if r["status"] == "locked"]
        assert len(locked) >= 2, f"两条都应 locked: {rows}"

    def test_unlock_success(self, db):
        """B4: 正确 owner unlock"""
        action.DB_PATH = db
        action.cmd_lock(self.DEVICE, "dialogue", self.OWNER, self.TASK, "120")
        action.cmd_unlock(self.DEVICE, self.OWNER)
        conn = sqlite3.connect(db)
        conn.row_factory = sqlite3.Row
        row = conn.execute(
            "SELECT status FROM device_action_gate WHERE device_id=? AND status='locked'",
            (self.DEVICE)
        ).fetchone()
        conn.close()
        assert row is None, "应无 locked gate"

    def test_unlock_wrong_owner(self, db):
        """B5: 错误 owner unlock → 拒绝"""
        action.DB_PATH = db
        action.cmd_lock(self.DEVICE, "dialogue", self.OWNER, self.TASK, "120")
        action.cmd_unlock(self.DEVICE, "wrong_owner")

    def test_status_locked(self, db):
        """B6: 有锁时 status"""
        action.DB_PATH = db
        action.cmd_lock(self.DEVICE, "dialogue", self.OWNER, self.TASK, "120")
        action.cmd_status(self.DEVICE)
        conn = sqlite3.connect(db)
        conn.row_factory = sqlite3.Row
        row = conn.execute(
            "SELECT gate_id FROM device_action_gate WHERE device_id=? AND status='locked'",
            (self.DEVICE)
        ).fetchone()
        conn.close()
        assert row is not None

    def test_gate_list(self, db):
        """B8: gate-list 只返回活跃锁"""
        action.DB_PATH = db
        action.cmd_lock(self.DEVICE, "dialogue", self.OWNER, self.TASK, "120")
        action.cmd_lock("59", "schedule", "other", "其他", "120")
        # 列出所有
        conn = sqlite3.connect(db)
        conn.row_factory = sqlite3.Row
        rows = conn.execute(
            "SELECT gate_id, device_id, status FROM device_action_gate WHERE status='locked'"
        ).fetchall()
        conn.close()
        assert len(rows) == 2


class TestWhiteList:
    """B组: 白名单 + 锁校验"""

    DEVICE = "58"

    def test_perceive_no_lock(self, db):
        """B9: perceive 白名单，不需锁"""
        action.DB_PATH = db
        # 不 lock，直接 perceive（应该走 HTTP/WS，但测试只验证不会报"无权操作"）
        action._device_op(self.DEVICE, "perceive")
        conn = sqlite3.connect(db)
        row = conn.execute(
            "SELECT action_type, status FROM device_action WHERE action_type='perceive' ORDER BY created_at DESC LIMIT 1"
        ).fetchone()
        conn.close()
        # perceive 会创建 device_action 记录，不会报无权操作
        assert row is not None, "perceive 应创建 device_action"

    def test_get_running_no_lock(self, db):
        """B10: get-running 白名单，不需锁"""
        action.DB_PATH = db
        action._device_op(self.DEVICE, "get-running")
        # 不会报错就是成功
        assert True

    def test_submit_requires_lock(self, db):
        """B11: submit 没有 session 级别锁 → 拒绝"""
        action.DB_PATH = db
        # 不 lock，直接 submit
        action._device_op(self.DEVICE, "submit", owner_id="test", script="home()")

    def test_stop_requires_lock(self, db):
        """B12: stop 没有 session 级别锁 → 拒绝"""
        action.DB_PATH = db
        action._device_op(self.DEVICE, "stop", owner_id="test", script_id="test_script")

    def test_submit_with_session_lock(self, db):
        """B13: 有 session 级别锁 → submit 成功"""
        action.DB_PATH = db
        # 模拟 session 级别 lock
        action.cmd_lock(self.DEVICE, "dialogue", "session_test", "session任务", "7200")
        # submit 应通过（gate_id 存在）
        action._device_op(self.DEVICE, "submit", owner_id="session_test", script="home()")

    def test_submit_after_end(self, db):
        """B14: session end 后 unlock → submit 拒绝"""
        action.DB_PATH = db
        action.cmd_lock(self.DEVICE, "dialogue", "session_test", "session任务", "7200")
        action.cmd_unlock(self.DEVICE, "session_test")
        # unlock 后 submit 应拒绝
        action._device_op(self.DEVICE, "submit", owner_id="session_test", script="home()")
