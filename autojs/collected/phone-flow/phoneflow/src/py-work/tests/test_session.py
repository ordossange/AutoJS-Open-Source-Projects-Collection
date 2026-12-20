"""单元测试: cmd_session.py — 会话管理"""

import pytest, json, sqlite3, sys, os
from pathlib import Path

INFRA = Path(__file__).parent.parent / "scripte"
sys.path.insert(0, str(INFRA / "process"))
from importlib.machinery import SourceFileLoader
session = SourceFileLoader("session", str(INFRA / "process" / "cmd_session.py")).load_module()


class TestSession:
    """C 组: 会话管理测试"""

    DEVICE = "58"
    SID = None

    def test_create_session(self, db):
        """C1: 创建会话"""
        session.DB_PATH = db
        session.cmd_create(self.DEVICE)
        conn = sqlite3.connect(db)
        conn.row_factory = sqlite3.Row
        rows = conn.execute("SELECT session_id, device_id, status FROM session_record").fetchall()
        conn.close()
        assert len(rows) >= 1
        row = rows[-1]
        assert row["device_id"] == self.DEVICE
        assert row["status"] == "idle"
        self.__class__.SID = row["session_id"]

    def test_write_session(self, db):
        """C2: 写会话字段"""
        session.DB_PATH = db
        session.cmd_create(self.DEVICE)
        conn = sqlite3.connect(db)
        conn.row_factory = sqlite3.Row
        sid = conn.execute("SELECT session_id FROM session_record ORDER BY rowid DESC LIMIT 1").fetchone()[0]
        conn.close()
        session.cmd_write(sid, json.dumps({"status": "executing"}))
        conn = sqlite3.connect(db)
        conn.row_factory = sqlite3.Row
        row = conn.execute("SELECT status FROM session_record WHERE session_id=?", (sid,)).fetchone()
        conn.close()
        assert row["status"] == "executing"

    def test_plan_add_list(self, db):
        """C4+C5: 添加和列出步骤"""
        session.DB_PATH = db
        session.cmd_create(self.DEVICE)
        conn = sqlite3.connect(db)
        conn.row_factory = sqlite3.Row
        sid = conn.execute("SELECT session_id FROM session_record ORDER BY rowid DESC LIMIT 1").fetchone()[0]
        conn.close()
        session.cmd_plan_add(sid, "1", "回到首页")
        session.cmd_plan_add(sid, "2", "点搜索")
        conn = sqlite3.connect(db)
        conn.row_factory = sqlite3.Row
        rows = conn.execute(
            "SELECT step_index, description, status FROM session_plan_step WHERE session_id=? ORDER BY step_index",
            (sid)
        ).fetchall()
        conn.close()
        assert len(rows) == 2
        assert rows[0]["step_index"] == 1
        assert rows[1]["description"] == "点搜索"

    def test_action_add_step_action(self, db):
        """C7: 记录 step action"""
        session.DB_PATH = db
        session.cmd_create(self.DEVICE)
        conn = sqlite3.connect(db)
        conn.row_factory = sqlite3.Row
        sid = conn.execute("SELECT session_id FROM session_record ORDER BY rowid DESC LIMIT 1").fetchone()[0]
        conn.close()
        session.cmd_plan_add(sid, "1", "回到首页")
        conn = sqlite3.connect(db)
        step_id = conn.execute(
            "SELECT id FROM session_plan_step WHERE session_id=? ORDER BY id DESC LIMIT 1",
            (sid)
        ).fetchone()[0]
        conn.close()
        session.cmd_action_add(sid, str(step_id), "submit", "operate", json.dumps({"script": "home()"}))
        conn = sqlite3.connect(db)
        conn.row_factory = sqlite3.Row
        rows = conn.execute(
            "SELECT phase, description, content FROM session_step_action ORDER BY id DESC LIMIT 1"
        ).fetchall()
        conn.close()
        assert len(rows) == 1
        assert rows[0]["phase"] == "operate"


class TestSessionBinding:
    """设备 session 绑定登录用户（uid）：get_or_create 幂等复用"""

    def _repo(self, db):
        sys.path.insert(0, os.path.dirname(os.path.dirname(os.path.abspath(__file__))))
        os.environ["PHONEFLOW_DB_PATH"] = db
        from domain.infrastructure.db import process_repo
        from domain.infrastructure import device
        return process_repo, device

    def test_get_or_create_reuse_locked_same_uid(self, db):
        """同 uid + 设备锁存活 → get_or_create 返回同一 session"""
        process_repo, device = self._repo(db)
        sid1 = process_repo.create_session("test0", "uid_7")
        device.lock("test0", "dialogue", f"session_{sid1[-12:]}", "goal1", "120")
        sid2 = process_repo.get_or_create_session("uid_7", "test0")
        assert sid2 == sid1

    def test_get_or_create_new_for_other_uid(self, db):
        """锁被其他 uid 持有 → get_or_create 新建（不误复用）"""
        process_repo, device = self._repo(db)
        sid1 = process_repo.create_session("test0", "uid_7")
        device.lock("test0", "dialogue", f"session_{sid1[-12:]}", "goal1", "120")
        sid2 = process_repo.get_or_create_session("uid_8", "test0")
        assert sid2 != sid1

    def test_get_or_create_new_when_unlocked(self, db):
        """无锁 → get_or_create 新建"""
        process_repo, device = self._repo(db)
        sid1 = process_repo.create_session("test0", "uid_7")
        sid2 = process_repo.get_or_create_session("uid_7", "test0")
        assert sid2 != sid1

    def test_unlock_reverse_device(self, db):
        """unlock 空 device_id → 从 session_record 反查成功释放"""
        process_repo, device = self._repo(db)
        sid1 = process_repo.create_session("test0", "uid_7")
        device.lock("test0", "dialogue", f"session_{sid1[-12:]}", "goal1", "120")
        assert device.unlock("test0", f"session_{sid1[-12:]}") is True
        st = device.get_lock_status("test0")
        assert st.get("locked") is False
