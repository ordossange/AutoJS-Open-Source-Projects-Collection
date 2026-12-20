"""executors — 执行器注册表 + 模板方法单测（mock 不真调设备/LLM）"""

import os
import sys

import pytest

_PYW = os.path.join(os.path.dirname(os.path.dirname(os.path.abspath(__file__))))
if _PYW not in sys.path:
    sys.path.insert(0, _PYW)

from domain.application.executors.registry import get_executor, register_executor, EXECUTOR_REGISTRY  # noqa: E402
from domain.application.executors.base import MilestoneExecutor  # noqa: E402


# ── 注册表 ──

def test_registry_lookup():
    from domain.application.executors.fun_execute import FunExecuteExecutor
    assert get_executor("funExecute", {}, {}) is not None
    assert isinstance(get_executor("funExecute", {}, {}), FunExecuteExecutor)
    assert "sub_explore_fun" in EXECUTOR_REGISTRY
    assert "explore_page" in EXECUTOR_REGISTRY


def test_registry_unknown_raises():
    with pytest.raises(ValueError):
        get_executor("no_such_executor", {}, {})


def test_register_dynamic():
    class _Fake(MilestoneExecutor):
        name = "fake_exec"
        def _do(self, milestone):
            return {"result": "reached"}
    register_executor("fake_exec", _Fake)
    assert "fake_exec" in EXECUTOR_REGISTRY
    assert isinstance(get_executor("fake_exec", {}, {}), _Fake)


# ── 模板方法（base.execute）：事件序 + DB 状态流转 ──

def _fake_env(monkeypatch, method="funExecute", ok_result="reached", fn=None):
    """构造执行器环境：FakeSession + on_event 收集 + step_ids。返回 (state, config, events, db)。"""
    events = []
    db = {"running": [], "completed": [], "failed": []}

    class FakeSession:
        def __init__(self, sid):
            self.session_id = sid
            self.owner_id = f"session_{sid[-12:]}"
        def update_plan_step(self, pid, fields):
            db[fields.get("status")].append({"pid": pid, **fields})

    import domain.application.executors.base as base_mod
    monkeypatch.setattr(base_mod, "Session", FakeSession)  # 替换 Session（自动还原）

    state = {"session_id": "sess_demo_test0", "device": "test0", "app": "示例App",
             "step_ids": {1: 111}}
    config = {"configurable": {"on_event": lambda event, **data: events.append({"event": event, "data": data})}}

    class _Exec(MilestoneExecutor):
        name = method
        def _do(self, milestone):
            if fn:
                return fn(milestone)
            return {"result": ok_result}

    return state, config, events, db, _Exec(state, config)


def test_template_success_flow(monkeypatch):
    _, _, events, db, ex = _fake_env(monkeypatch, ok_result="reached")
    r = ex.execute({"index": 1, "type": "fun_execute", "unit": {"method": "funExecute"}, "name": "打开"})
    assert r["result"] == "reached"
    assert [e["data"]["status"] for e in events if e["event"] == "milestone.updated"] == ["running", "completed"]
    assert db["completed"] and db["completed"][0]["pid"] == 111
    assert db["running"][0]["pid"] == 111


def test_template_failure_flow(monkeypatch):
    _, _, events, db, ex = _fake_env(monkeypatch, ok_result="replan_needed")
    r = ex.execute({"index": 1, "type": "sub_explore", "unit": {"method": "sub_explore_fun"}, "name": "探索"})
    assert r["result"] == "replan_needed"
    assert db["failed"] and db["failed"][0]["result"] == "replan_needed"


def test_template_exception_flow(monkeypatch):
    def boom(milestone):
        raise RuntimeError("device 挂了")
    _, _, events, db, ex = _fake_env(monkeypatch, fn=boom)
    r = ex.execute({"index": 1, "type": "fun_execute", "unit": {"method": "funExecute"}, "name": "打开"})
    assert r["result"] == "unreachable"
    assert "device" in r["reason"]
    assert db["failed"] and db["failed"][0]["status"] == "failed"
    assert events[-1]["data"]["status"] == "failed"


# ── funExecute ──

def _fun_exec(state, config):
    from domain.application.executors.fun_execute import FunExecuteExecutor
    return FunExecuteExecutor(state, config)


def test_fun_execute_ok(monkeypatch):
    from domain.application.executors.fun_execute import FunExecuteExecutor

    class _FakeFun:
        def __init__(self, fun_id):
            self.fun_id = fun_id
        def execute(self, device, owner):
            return {"ok": True, "data": {}}

    import domain.application.executors.fun_execute as mod
    monkeypatch.setattr(mod, "Fun", _FakeFun)
    state, config, events, db, _ = _fake_env(monkeypatch, method="funExecute")
    ex = FunExecuteExecutor(state, config)
    r = ex.execute({"index": 1, "type": "fun_execute",
                    "unit": {"method": "funExecute", "fun_id": 91}, "name": "打开"})
    assert r["result"] == "reached"


def test_fun_execute_fail_unreachable(monkeypatch):
    from domain.application.executors.fun_execute import FunExecuteExecutor

    class _FakeFun:
        def __init__(self, fun_id):
            self.fun_id = fun_id
        def execute(self, device, owner):
            return {"ok": False, "error": "起点页不匹配", "reason": "start_page_mismatch"}

    import domain.application.executors.fun_execute as mod
    monkeypatch.setattr(mod, "Fun", _FakeFun)
    state, config, events, db, _ = _fake_env(monkeypatch, method="funExecute")
    ex = FunExecuteExecutor(state, config)
    r = ex.execute({"index": 1, "type": "fun_execute",
                    "unit": {"method": "funExecute", "fun_id": 91}, "name": "打开"})
    assert r["result"] == "unreachable"
    assert "起点页" in r["reason"]


# ── sub_explore ──

def test_sub_explore_replan_needed(monkeypatch):
    from domain.application.executors.sub_explore import SubExploreExecutor

    class _FakeService:
        def __init__(self, llm):
            pass
        def sub_explore_fun(self, device, app, page, target, owner, nav_map=""):
            return {"result": "replan_needed", "reason": "进入搜索页", "needed_page": "amap_search", "deposit": "fun100"}

    class _FakeApp:
        def __init__(self, app_id):
            pass
        def get_nav_map(self):
            return "nav_map"

    import domain.application.executors.sub_explore as mod
    monkeypatch.setattr(mod, "ExecuteService", _FakeService)
    monkeypatch.setattr(mod, "App", _FakeApp)
    state, config, events, db, _ = _fake_env(monkeypatch, method="sub_explore_fun")
    ex = SubExploreExecutor(state, config)
    r = ex.execute({"index": 1, "type": "sub_explore",
                    "unit": {"method": "sub_explore_fun", "target": "找到终点输入框"}, "name": "探索"})
    assert r["result"] == "replan_needed"
    assert r["needed_page"] == "amap_search"
    assert db["failed"] and db["failed"][0]["result"] == "replan_needed"
    assert db["failed"][0]["deposit"] == "fun100"
