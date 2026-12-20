"""规划核心单测：喂 (mode, goal, current_page, nav_map, profile, trajectory) → 断言 steps

规划产物 = PlanStep（里程碑），type 严格枚举 fun_execute/sub_explore/explore/replan/final/unplanable。
不跑完整 run()，直接调 _plan（编排器组装 LLM 输出 → 里程碑 + 落库），聚焦核心规划逻辑。
"""

import os
import sys
import json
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


class FakeLLM:
    """mock LLMClassCall：call 记录 params，返回预设 steps（PlanOut 格式）"""
    def __init__(self, steps=None, done=False):
        self.steps = steps or []
        self.done = done
        self.record = []
    def call(self, method_sig, params, **kw):
        self.record.append(params)
        return {"ok": True, "steps": self.steps, "done": self.done, "reason": ""}


class FakeSession:
    """mock Session（图内每节点重建，按 session_id 共享存储模拟 DB）。
    签名对齐 Session(session_id)（首个位置参数 = session_id）"""
    _store = {}
    def __init__(self, session_id="sess_plan_test", trajectory=None):
        self.session_id = session_id
        self.owner_id = "session_plan_test"
        slot = self._store.setdefault(session_id, {"traj": trajectory or [], "added": []})
        if trajectory is not None:
            slot["traj"] = trajectory
        self._traj = slot["traj"]
        self.added = slot["added"]
    def add_plan_step(self, index, desc, type_, target="", status="planned",
                      mission_id=None, unit="", plan_round=0):
        pid = index + 1000
        self.added.append({"pid": pid, "step_index": index, "type": type_,
                           "description": desc, "status": status,
                           "mission_id": mission_id, "unit": unit,
                           "plan_round": plan_round,
                           "result": "", "reason": "", "needed_page": "", "deposit": ""})
        return pid
    def update_plan_step(self, pid, fields):
        pass
    def list_plan_steps(self, mission_id=None):
        return list(self._traj)
    def next_plan_round(self, mission_id=None):
        return len(self.added) // 3
    def supersede_pending(self, mission_id=None, before_round=None):
        pass


class FakeApp:
    def __init__(self, name):
        self.app_id = name
    def get_nav_map(self):
        return "示例App nav_map"
    def get_open_fun(self):
        return 91


class _PlanRunner:
    """：规划逻辑在 graph.planner_node，替代旧 ExecuteApp/ExploreApp._plan"""
    def __init__(self, gmod, llm, mode):
        self.gmod = gmod
        self.llm = llm
        self.mode = mode
    def _plan(self, session, device, app, goal, *rest):
        if self.mode == "explore":
            nav_map = rest[0]
            current_page = None
        else:
            page_info = rest[0] if rest else {}
            nav_map = rest[1] if len(rest) > 1 else ""
            current_page = (page_info or {}).get("current_page", "")
        state = {"mode": self.mode, "device": device, "app": app, "goal": goal,
                 "session_id": session.session_id, "mission_id": None,
                 "current_page": current_page, "milestones": [], "current_index": 0,
                 "exec_result": None, "replan_rounds": 0, "plan_round": 0,
                 "step_ids": {}, "completed": 0, "done": False, "report": {}}
        config = {"configurable": {"thread_id": "t", "llm": self.llm,
                                   "plan": (lambda e, p: self.llm.call("[#PlanService].[!plan]", p))}}
        r = self.gmod.planner_node(state, config)
        return r["milestones"]


def _exec_app(monkeypatch, llm):
    import domain.application.graph as gmod
    FakeSession._store = {}   # 每测试重置共享存储（跨用例隔离）
    monkeypatch.setattr(gmod, "Session", FakeSession)
    monkeypatch.setattr(gmod, "App", FakeApp)
    monkeypatch.setattr(gmod, "_fun_exists", lambda fid: True)
    return _PlanRunner(gmod, llm, "execute")


def _explore_app(monkeypatch, llm):
    import domain.application.graph as gmod
    FakeSession._store = {}   # 每测试重置共享存储（跨用例隔离）
    monkeypatch.setattr(gmod, "Session", FakeSession)
    monkeypatch.setattr(gmod, "App", FakeApp)
    monkeypatch.setattr(gmod, "_fun_exists", lambda fid: True)
    return _PlanRunner(gmod, llm, "explore")


def _types(milestones):
    return [m.get("type") for m in milestones]


def _fe(fun_id=91):
    return {"step_index": 1, "type": "fun_execute",
            "unit": {"method": "funExecute", "fun_id": fun_id}}


def _sex(target):
    return {"step_index": 1, "type": "sub_explore",
            "unit": {"method": "sub_explore_fun", "target": target}}


# ── 1. 执行规划：快路径 / 缺路径 / 批次规则 / 轨迹 / 输入链路 ──

class TestExecutePlan:
    def test_fast_path(self, monkeypatch):
        """快路径: nav_map 有 fun → [fun_execute, final]"""
        llm = FakeLLM([_fe()], done=True)
        app = _exec_app(monkeypatch, llm)
        ms = app._plan(FakeSession(), "test0", "示例App", "打开示例App",
                       {"current_page": "amap_home"}, "nav_map")
        assert _types(ms) == ["fun_execute", "final"]
        assert ms[0]["unit"]["fun_id"] == 91

    def test_input_atomic_chain(self, monkeypatch):
        """缺输入认知 → 原子 sub_explore 链（定位/聚焦/setText/搜索/选结果）+ final（P2）"""
        llm = FakeLLM([
            _fe(),
            _sex("定位终点输入框并聚焦"),
            _sex("点击聚焦后 setText 输入深圳市"),
            _sex("点搜索/确认按钮"),
            _sex("选择搜索结果'深圳市'"),
        ], done=True)
        app = _exec_app(monkeypatch, llm)
        ms = app._plan(FakeSession(), "test0", "示例App", "导航到深圳市",
                       {"current_page": "amap_home"}, "nav_map")
        assert _types(ms) == ["fun_execute", "sub_explore", "sub_explore",
                              "sub_explore", "sub_explore", "final"]
        targets = [m["unit"]["target"] for m in ms if m["type"] == "sub_explore"]
        assert "点击聚焦后 setText 输入深圳市" in targets  # 原子 step 含填字语义

    def test_replan_batch_no_final(self, monkeypatch):
        """含 replan 的批次不以 final 收尾（批次规则）"""
        llm = FakeLLM([_fe(), {"step_index": 2, "type": "replan", "unit": {}}])
        app = _exec_app(monkeypatch, llm)
        ms = app._plan(FakeSession(), "test0", "示例App", "导航到深圳市",
                       {"current_page": "amap_home"}, "nav_map")
        assert _types(ms) == ["fun_execute", "replan"]
        assert "final" not in _types(ms)

    def test_trajectory_passed_to_llm(self, monkeypatch):
        """重规划: trajectory（DB 里程碑+结果）传给 plan LLM（含失败段）"""
        traj = [{"step_index": 1, "type": "sub_explore", "description": "定位输入框",
                 "status": "failed", "result": "replan_needed", "reason": "path_extend",
                 "needed_page": "amap_input", "deposit": "100"}]
        llm = FakeLLM([_sex("输入深圳市")], done=True)
        app = _exec_app(monkeypatch, llm)
        app._plan(FakeSession(trajectory=traj), "test0", "示例App", "导航到深圳市",
                  {"current_page": "amap_input"}, "nav_map")
        assert llm.record[0]["trajectory"][0]["result"] == "replan_needed"
        assert llm.record[0]["trajectory"][0]["needed_page"] == "amap_input"

    def test_fun_id_invalid_degrades(self, monkeypatch):
        """规划 fun_id 不存在 → 降级 sub_explore（防幻觉，不整体失败）"""
        import domain.application.graph as gmod
        app = _exec_app(monkeypatch, FakeLLM([_fe(999)]))
        monkeypatch.setattr(gmod, "_fun_exists", lambda fid: False)
        ms = app._plan(FakeSession(), "test0", "示例App", "导航到深圳市",
                       {"current_page": "amap_home"}, "nav_map")
        assert ms[0]["type"] == "sub_explore"

    def test_unplanable(self, monkeypatch):
        """plan 输出 unplanable → 里程碑 unplanable（执行器标 issue）"""
        llm = FakeLLM([{"step_index": 1, "type": "unplanable", "unit": {}}], done=True)
        app = _exec_app(monkeypatch, llm)
        ms = app._plan(FakeSession(), "test0", "示例App", "登录墙场景",
                       {"current_page": "amap_home"}, "nav_map")
        assert _types(ms) == ["unplanable", "final"]

    def test_done_false_appends_replan(self, monkeypatch):
        """done=false 批次不以 final 收尾 → 补 replan（执行器驱动到终态，不提前 done）"""
        llm = FakeLLM([_fe()], done=False)
        app = _exec_app(monkeypatch, llm)
        ms = app._plan(FakeSession(), "test0", "示例App", "导航到深圳市",
                       {"current_page": "amap_home"}, "nav_map")
        assert _types(ms) == ["fun_execute", "replan"]
        assert "final" not in _types(ms)

    def test_milestone_names_business(self, monkeypatch):
        """task1: 里程碑展示名业务化（funExecute/探索/控制节点都有业务文案，不再'步骤 N'/'收尾'）"""
        llm = FakeLLM([
            _fe(),  # fun_execute 91
            _sex("找到终点输入框并输入深圳市"),
            {"step_index": 3, "type": "replan", "unit": {}},
        ], done=False)
        app = _exec_app(monkeypatch, llm)
        ms = app._plan(FakeSession(), "test0", "示例App", "导航到深圳市",
                       {"current_page": "amap_home"}, "nav_map")
        assert ms[0]["name"].startswith("执行操作")        # funExecute
        assert ms[1]["name"] == "探索操作：找到终点输入框并输入深圳市"  # sub_explore target
        assert ms[2]["name"] == "重新规划下一步"           # 控制节点业务化
        assert not any("步骤" in m["name"] for m in ms)    # 无'步骤 N'式兜底

    def test_milestone_name_desc_priority(self, monkeypatch):
        """task1: unit.desc（LLM 业务描述）优先级最高，直接作里程碑名"""
        llm = FakeLLM([{"step_index": 1, "type": "fun_execute",
                        "unit": {"method": "funExecute", "fun_id": 91,
                                 "desc": "点击高德首页'驾车'入口进入路线规划"}}], done=True)
        app = _exec_app(monkeypatch, llm)
        ms = app._plan(FakeSession(), "test0", "示例App", "导航到深圳市",
                       {"current_page": "amap_home"}, "nav_map")
        assert ms[0]["name"] == "点击高德首页'驾车'入口进入路线规划"
        assert ms[-1]["name"] == "验证目标达成"  # 批次收尾 final 业务化


# ── 2. 探索规划：plan 驱动 / replan 批次 / final_verify ──

class TestExplorePlan:
    def test_plan_driven_pages(self, monkeypatch):
        """探索规划: explore_page 里程碑（X2 plan 驱动，非 DB 遍历）"""
        llm = FakeLLM([
            {"step_index": 1, "type": "explore", "unit": {"method": "explore_page", "target": "amap_search"}},
            {"step_index": 2, "type": "explore", "unit": {"method": "explore_page", "target": "amap_navigation"}},
        ], done=True)
        app = _explore_app(monkeypatch, llm)
        ms = app._plan(FakeSession(), "test0", "示例App", "探索高德地图", "nav_map")
        assert _types(ms) == ["explore", "explore", "final"]
        assert ms[0]["unit"]["method"] == "explore_page"
        assert ms[0]["unit"]["target"] == "amap_search"

    def test_replan_batch_no_final(self, monkeypatch):
        """探索 replan 批次不以 final 收尾"""
        llm = FakeLLM([
            {"step_index": 1, "type": "explore", "unit": {"method": "explore_page", "target": "amap_home"}},
            {"step_index": 2, "type": "replan", "unit": {}},
        ])
        app = _explore_app(monkeypatch, llm)
        ms = app._plan(FakeSession(), "test0", "示例App", "探索高德地图", "nav_map")
        assert _types(ms) == ["explore", "replan"]
        assert "final" not in _types(ms)

    def test_final_verify_milestone(self, monkeypatch):
        """收敛: plan 输出 final → final_verify 收尾（final 类型）"""
        llm = FakeLLM([
            {"step_index": 1, "type": "explore", "unit": {"method": "explore_page", "target": "amap_home"}},
            {"step_index": 2, "type": "final", "unit": {}},
        ], done=True)
        app = _explore_app(monkeypatch, llm)
        ms = app._plan(FakeSession(), "test0", "示例App", "探索高德地图", "nav_map")
        assert _types(ms) == ["explore", "final"]

    def test_fallback_discovered(self, monkeypatch):
        """plan 无产物 → 兜底 discovered 页全量探索"""
        import domain.application.explore_app as exp
        monkeypatch.setattr(exp.ExploreApp, "_discovered_pages",
                            lambda *a, **k: ["p1", "p2"])
        llm = FakeLLM([])
        app = _explore_app(monkeypatch, llm)
        ms = app._plan(FakeSession(), "test0", "示例App", "探索高德地图", "nav_map")
        assert _types(ms) == ["explore", "explore", "final"]
        assert ms[0]["unit"]["target"] == "p1"
