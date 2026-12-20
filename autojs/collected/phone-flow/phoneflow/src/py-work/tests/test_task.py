"""局部测试：任务化（mission CRUD / 锁 busy / TaskManager / on_event 事件序列）

策略：局部 mock，不真实调 LLM/设备。
  - mission CRUD：临时 DB（process_repo）
  - 锁 busy：mock device.lock 抛 RuntimeError
  - on_event 事件序列：mock ExecuteApp.run 记录回调
  - TaskManager：mock 编排 + 临时 DB + mock 广播器
"""

import os
import sys
import json
import threading
import pytest

_PYW = os.path.join(os.path.dirname(os.path.dirname(os.path.abspath(__file__))))
if _PYW not in sys.path:
    sys.path.insert(0, _PYW)
from conftest import init_test_db  # noqa: E402


@pytest.fixture
def db_env(tmp_path):
    db = str(tmp_path / "test.db")
    init_test_db(db)
    os.environ["PHONEFLOW_DB_PATH"] = db
    yield db
    os.environ.pop("PHONEFLOW_DB_PATH", None)


# ── 1. mission CRUD（process_repo）──

class TestMissionRepo:
    def test_add_get_update(self, db_env):
        from domain.infrastructure.db import process_repo
        sid = process_repo.create_session("test0")
        mid = process_repo.add_mission(sid, "execute", "导航到公司",
                                       device_id="test0", app_id="高德地图", mode="execute")
        assert mid > 0
        m = process_repo.get_mission(mid)
        assert m["goal"] == "导航到公司"
        assert m["device_id"] == "test0"
        assert m["app_id"] == "高德地图"
        assert m["mode"] == "execute"
        assert m["status"] == "pending"

        process_repo.update_mission(mid, {"status": "done", "report": '{"ok": true}'})
        m2 = process_repo.get_mission(mid)
        assert m2["status"] == "done"
        assert json.loads(m2["report"])["ok"] is True

    def test_list_missions_filter(self, db_env):
        from domain.infrastructure.db import process_repo
        sid = process_repo.create_session("test0")
        process_repo.add_mission(sid, "execute", "目标A", mode="execute")
        process_repo.add_mission(sid, "explore", "目标B", mode="explore")
        all_m = process_repo.list_missions(session_id=sid)
        assert len(all_m) == 2
        exec_m = process_repo.list_missions(session_id=sid, mode="execute")
        assert len(exec_m) == 1 and exec_m[0]["goal"] == "目标A"

    def test_plan_step_bind_mission(self, db_env):
        from domain.infrastructure.db import process_repo
        sid = process_repo.create_session("test0")
        mid = process_repo.add_mission(sid, "execute", "导航到公司", mode="execute")
        pid = process_repo.add_plan_step(sid, 1, "打开高德地图", "milestone", mission_id=mid)
        assert pid > 0
        # 按 mission 过滤：只返回该任务步骤
        steps = process_repo.list_plan_steps(sid, mission_id=mid)
        assert len(steps) == 1
        assert steps[0]["mission_id"] == mid
        # 不带 mission_id 过滤（session 粒度）：所有步骤都在
        assert len(process_repo.list_plan_steps(sid)) >= 1
        # 其他 mission 过滤：查不到
        assert process_repo.list_plan_steps(sid, mission_id=9999) == []


# ── 2. Session mission 便捷方法 ──

class TestSessionMission:
    def test_session_add_mission(self, db_env):
        from domain.entities.process.session import Session
        s = Session.create("test0")
        mid = s.add_mission("execute", "打开高德", device_id="test0", app_id="高德地图", mode="execute")
        assert mid > 0
        assert s.get_mission(mid)["status"] == "pending"
        s.update_mission(mid, {"status": "failed", "error": "x"})
        assert s.get_mission(mid)["status"] == "failed"
        assert len(s.list_missions()) == 1
        assert len(s.list_missions(mode="explore")) == 0


# ── 3. 锁 busy 汇报（mock device.lock）──

class TestLockBusy:
    def test_lock_busy_reported(self, db_env, monkeypatch):
        """另一 owner 占用 → RuntimeError(device_busy)，含占用者信息"""
        from domain.entities.process.session import Session
        import domain.infrastructure.device as dev_mod

        def fake_lock(device_id, scene_type, owner_id, task_name, timeout_sec=""):
            raise RuntimeError("device_busy by=session_xxx expires_at=2026-08-28 16:59:39")

        monkeypatch.setattr(dev_mod, "lock", fake_lock)
        s = Session.create("test0")
        try:
            s.lock("test0", "打开高德")
            assert False, "应抛 RuntimeError"
        except RuntimeError as e:
            assert "device_busy" in str(e)
            assert "session_xxx" in str(e)


# ── 4. ExecuteApp on_event 事件序列（mock 编排底层）──

class TestOnEvent:
    def test_execute_events_sequence(self, db_env, monkeypatch):
        """ExecuteApp.run(on_event) 收集事件序列 [page..milestone..done]（图编排）"""
        from domain.application.execute_app import ExecuteApp
        import domain.application.graph as gmod
        import domain.application.mode as mmod
        from domain.application.executors import fun_execute as fe_mod

        events = []
        emit = lambda **kw: events.append(kw.get("event"))

        # mock 底层：recognize_page_l1（mode 感知/终态）/ App.get_nav_map / llm.call / Fun.execute / fun 存在
        monkeypatch.setattr(mmod, "recognition", FakeRecognition)
        monkeypatch.setattr(gmod, "App", FakeApp)
        monkeypatch.setattr(gmod, "_fun_exists", lambda fid: True)
        monkeypatch.setattr(fe_mod, "Fun", FakeFun)

        app = ExecuteApp(llm=FakeLLM(), mode="execute")
        r = app.run("test0", "示例App", "打开示例App", session_id="", on_event=emit)

        assert r.get("ok") is True
        names = [e for e in events]
        assert "page.updated" in names
        assert "milestone.updated" in names

    def test_session_reuse_no_unlock(self, db_env, monkeypatch):
        """传入 session_id 复用：不内部 lock，finally 不 unlock"""
        from domain.application.execute_app import ExecuteApp
        import domain.infrastructure.device as dev_mod
        import domain.application.graph as gmod
        import domain.application.mode as mmod
        from domain.application.executors import fun_execute as fe_mod
        from domain.entities.process.session import Session

        locked_calls, unlocked_calls = [], []
        monkeypatch.setattr(dev_mod, "lock",
                            lambda *a, **k: (locked_calls.append(a) or "gt_x"))
        monkeypatch.setattr(dev_mod, "unlock",
                            lambda *a, **k: (unlocked_calls.append(a) or True))
        monkeypatch.setattr(mmod, "recognition", FakeRecognition)
        monkeypatch.setattr(gmod, "App", FakeApp)
        monkeypatch.setattr(gmod, "_fun_exists", lambda fid: True)
        monkeypatch.setattr(fe_mod, "Fun", FakeFun)

        s = Session.create("test0")
        app = ExecuteApp(llm=FakeLLM(), mode="execute")
        app.run("test0", "示例App", "打开示例App", session_id=s.session_id)

        assert locked_calls == [], "复用 session 不应内部加锁"
        assert unlocked_calls == [], "复用 session 不应内部解锁（锁归前端管理）"


# ── 4.5 ExploreApp（探索模式适配：session 复用 + 里程碑落库）──

class TestExploreApp:
    def test_session_reuse_and_milestone_persist(self, db_env, monkeypatch):
        """传入 session_id + mission_id：不内部锁；plan 输出驱动探索，里程碑落 plan_step 挂 mission + completed"""
        from domain.application.explore_app import ExploreApp
        import domain.application.graph as gmod
        import domain.application.mode as mmod
        import domain.infrastructure.device as dev_mod
        from domain.entities.process.session import Session
        from domain.infrastructure.db import process_repo

        locked_calls, unlocked_calls = [], []
        monkeypatch.setattr(dev_mod, "lock",
                            lambda *a, **k: (locked_calls.append(a) or "gt_x"))
        monkeypatch.setattr(dev_mod, "unlock",
                            lambda *a, **k: (unlocked_calls.append(a) or True))

        # app 已存在（跳过 _build_app）
        monkeypatch.setattr(ExploreApp, "_build_app", lambda *a, **k: None)
        # plan 无产物 → 兜底 discovered 页 2 个，均探索成功（不触发 replan）
        monkeypatch.setattr(ExploreApp, "_discovered_pages",
                            lambda *a, **k: ["p1", "p2"])
        monkeypatch.setattr(ExploreApp, "_explore_page", lambda *a, **k: True)

        # 终态识别（mode 用 recognition，不再 ExploreApp._final_verify）
        monkeypatch.setattr(mmod, "recognition", FakeRecognition)

        # App.exists + get_nav_map（图 planner 用 graph.App）
        class FakeExpApp:
            @staticmethod
            def exists(name):
                return True
            def __init__(self, name):
                self.app_id = name
            def get_nav_map(self):
                return "示例App 页面描述"
            def get_open_fun(self):
                return None
        monkeypatch.setattr(gmod, "App", FakeExpApp)

        # 先建 mission（模拟 task_manager.submit）
        s = Session.create("test0")
        mid = s.add_mission("explore", "探索示例App", device_id="test0",
                            app_id="示例App", mode="explore")

        app = ExploreApp(llm=FakeLLM())
        r = app.run("test0", "示例App", "探索示例App",
                    session_id=s.session_id, mission_id=mid)

        assert locked_calls == [], "复用 session 不应内部加锁"
        assert unlocked_calls == [], "复用 session 不应内部解锁"
        assert r["ok"] is True
        assert r["verified_pages"] == 1  # probe_line 单命中（ finalize 语义）

        # 里程碑落库 + 挂 mission_id + 状态 completed（2 个 explore_page + 1 个 final）
        steps = process_repo.list_plan_steps(s.session_id, mission_id=mid)
        assert len(steps) == 3, "探索里程碑应落库"
        by_idx = {st["step_index"]: st for st in steps}
        assert by_idx[1]["status"] == "completed" and by_idx[1]["type"] == "explore"
        assert by_idx[2]["status"] == "completed" and by_idx[2]["type"] == "explore"
        assert by_idx[3]["status"] == "completed" and by_idx[3]["type"] == "final"
        assert all(st["mission_id"] == mid for st in steps)

    def test_task_manager_explore_passes_session(self, db_env, monkeypatch):
        """task_manager explore 分支应传 session_id（复用前端锁），不再自建重复锁"""
        import domain.application.task_manager as tm_mod
        from domain.application.task_manager import get_task_manager

        monkeypatch.setattr(tm_mod, "_manager", None)
        tm = get_task_manager()
        monkeypatch.setattr(tm_mod, "_broadcast", lambda *a, **k: None)

        # mock ExploreApp 记录入参（验证 session_id/mission_id 透传）
        # task_manager._run 内 `from domain.application.explore_app import ExploreApp`
        calls = {}
        class FakeExploreApp:
            def __init__(self, *a, **k):
                pass
            def run(self, device, app, goal, **kw):
                calls.update(kw)
                return {"ok": True, "app": "示例App", "explored_pages": 1,
                        "verified_pages": 1, "conflicts": []}
        import domain.application.explore_app as exp_mod
        monkeypatch.setattr(exp_mod, "ExploreApp", FakeExploreApp, raising=False)

        r = tm.submit({"mode": "explore", "device_id": "test0", "app_id": "示例App",
                       "goal": "探索示例App", "session_id": "sid_explore"})
        assert r["ok"] is True

        # 等线程完成
        import time
        for _ in range(50):
            q = tm.query(r["task_id"])
            if q["task"]["status"] in ("done", "failed", "aborted"):
                break
            time.sleep(0.05)
        assert q["task"]["status"] == "done", q["task"].get("error")
        assert calls.get("session_id") == "sid_explore", "explore 应复用前端锁 session"
        assert calls.get("mission_id") == r["task_id"], "explore 应透传 mission_id"


class FakeRecognition:
    """mode 感知/终态识别（mode 用 recognition 而非 execute_app）"""
    @staticmethod
    def recognize_page_l1(device, app, owner=""):
        return {"hit": "single", "current_page": "amap_home", "app_hit": True}

    @staticmethod
    def probe_line(device, app, owner=""):
        return {"ok": True, "hits": ["page_one"]}


class FakeApp:
    def __init__(self, *a, **k):
        self.app_id = a[0] if a else "示例App"

    def get_nav_map(self):
        return "示例App 页面/功能 描述"

    def get_open_fun(self):
        return "1"


class FakeFun:
    def __init__(self, fun_id):
        self.fun_id = fun_id

    def execute(self, device, owner):
        return {"ok": True}


class FakeLLM:
    def call(self, sig, payload):
        return {"ok": True, "expected_path": [], "gaps": [], "goal_model": {}}


# ── 5. TaskManager（mock 编排 + 广播器）──

class TestTaskManager:
    def test_submit_query_abort(self, db_env, monkeypatch):
        import domain.application.task_manager as tm_mod
        from domain.application.task_manager import get_task_manager
        # 重置单例
        monkeypatch.setattr(tm_mod, "_manager", None)
        tm = get_task_manager()

        # mock 广播器
        broadcasted = []
        monkeypatch.setattr(tm_mod, "_broadcast", broadcasted.append)

        # mock 执行线程体：直接置 done，不发真实设备调用
        def fake_run(self, task_id):
            with self._lock:
                st = self._tasks.get(task_id)
            st.status = "running"
            st.append_event("task.started", {"params": st.params})
            st.append_event("milestone.updated", {"index": 1, "status": "completed"})
            st.report = {"ok": True, "final_page": "amap_home"}
            st.status = "done"
            st.finished_at = "2026-08-28T00:00:00Z"
            from domain.infrastructure.db import process_repo
            process_repo.update_mission(task_id, {"status": "done",
                                                  "report": json.dumps(st.report, ensure_ascii=False)})
            if tm_mod._broadcast:
                tm_mod._broadcast({"type": "task_event", "task_id": task_id,
                                   "event": "task.done", "ts": "", "data": st.report})
            st.append_event("task.done", {"report": st.report})
        monkeypatch.setattr(tm, "_run", fake_run.__get__(tm, type(tm)))

        r = tm.submit({"mode": "execute", "device_id": "test0", "app_id": "示例App",
                       "goal": "打开示例App", "session_id": ""})
        assert r["ok"] is True
        tid = r["task_id"]

        # 等线程完成（fake_run 同步很快，但仍需 join；同时等 task.done 事件落地，防 status=done 先于事件 append 的竞态）
        import time
        for _ in range(50):
            q = tm.query(tid)
            ev = [e["event"] for e in q["task"]["events"]]
            if q["task"]["status"] in ("done", "failed", "aborted") and "task.done" in ev:
                break
            time.sleep(0.05)

        q = tm.query(tid)
        assert q["task"]["status"] == "done"
        assert q["task"]["report"]["ok"] is True
        assert any("task.started" in e["event"] for e in q["task"]["events"])
        assert any("task.done" in e["event"] for e in q["task"]["events"])
        assert any(b.get("event") == "task.done" for b in broadcasted)

        # abort
        r2 = tm.abort(tid)
        assert r2["ok"] is True

    def test_submit_missing_params(self, db_env, monkeypatch):
        import domain.application.task_manager as tm_mod
        from domain.application.task_manager import get_task_manager
        monkeypatch.setattr(tm_mod, "_manager", None)
        tm = get_task_manager()
        r = tm.submit({"mode": "execute", "device_id": "", "app_id": "示例App", "goal": "x"})
        assert r["ok"] is False
        assert "device_id/app_id/goal" in r["error"]
