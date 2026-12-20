"""编排层 mock 单元测试（不真实调 LLM/设备， A0-A5 业务逻辑保障）

用户指示：单元局部 mock 测试，不跑全量。
覆盖:
  - ExecuteApp 快路径/失败短路/锁失败/plan 回退
  - 里程碑循环/mark_completed
  - Fun.execute 起点页校验/结果解析
  - Page.create_page 互斥快检
  - ChatService 意图分派/异常
  - device.probe_line 结果解析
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


# ── FakeLLM（注入 ExecuteApp/ChatService，不走网络）──

class FakeLLM:
    """mock LLMClassCall：call 返回预设 dict（按 method_sig）"""
    def __init__(self, responses=None):
        self.responses = responses or {}
        self.calls = []

    def call(self, method_sig, params, **kw):
        self.calls.append((method_sig, params))
        return self.responses.get(method_sig, {"ok": False})


# ── Fake Session / 设备（monkeypatch execute_app 模块级引用）──

class FakeSession:
    created = []
    _store = {}   # session_id → plans（图内每节点重建 Session，共享存储模拟 DB）
    def __init__(self, session_id="sess_test123_test0"):
        self.session_id = session_id
        self.owner_id = f"session_{session_id[-12:]}"
        self._plans = self._store.setdefault(session_id, [])
    @classmethod
    def create(cls, device):
        cls.created.append(device)
        return cls()
    def lock(self, device, intent="", timeout=""):
        return "gate_test"
    def unlock(self, device):
        return True
    def end(self):
        return True
    def add_plan_step(self, index, desc, type_, target="", status="planned",
                      mission_id=None, unit="", plan_round=0):
        pid = index + 100
        self._plans.append({"pid": pid, "step_index": index, "type": type_,
                            "description": desc, "status": status,
                            "mission_id": mission_id, "unit": unit,
                            "plan_round": plan_round,
                            "result": "", "reason": "", "needed_page": "", "deposit": ""})
        return pid
    def update_plan_step(self, pid, fields):
        for p in self._plans:
            if p.get("pid") == pid:
                p.update(fields)
    def list_plan_steps(self, mission_id=None):
        return list(self._plans)
    def next_plan_round(self, mission_id=None):
        """：Fake 单轮规划轮次 = 已有计划数"""
        return len(self._plans) // 3 + 0
    def supersede_pending(self, mission_id=None, before_round=None):
        for p in self._plans:
            if p.get("status") == "planned" and p.get("plan_round", 0) < (before_round or 0):
                p["status"] = "superseded"
    def add_issue(self, step_id, issue):
        self.issues = getattr(self, "issues", [])
        self.issues.append({"step_id": step_id, "issue": issue})
        return len(self.issues)


# ── A. ExecuteApp 快路径 ──

class TestExecuteApp:
    def _make_app(self, monkeypatch, llm, rec_hit="single", current_page="amap_home",
                  open_fun=91, fun_ok=True, fun_exists=True):
        import domain.application.execute_app as ea
        import domain.application.graph as gmod
        import domain.application.mode as mmod
        from domain.application.executors import base as base_mod
        from domain.application.executors import fun_execute as fe_mod

        # 规划 fun_id 校验 mock（避免真 DB）
        monkeypatch.setattr(gmod, "_fun_exists", lambda fid: fun_exists)
        FakeSession._store = {}   # 每次 _make_app 重置共享存储（跨用例隔离）

        class FakeRecognition:
            @staticmethod
            def recognize_page_l1(device, app, owner=""):
                if rec_hit == "single":
                    return {"ok": True, "hit": "single", "app_hit": True,
                            "current_page": current_page, "hits": [current_page], "popups": []}
                if rec_hit == "error":
                    return {"ok": False, "hit": "error", "error": "probe fail"}
                return {"ok": True, "hit": "miss", "app_hit": True,
                        "current_page": None, "hits": [], "popups": []}

            @staticmethod
            def probe_line(device, app, owner=""):
                return {"ok": True, "hits": [current_page]}

        class FakeFun:
            def __init__(self, fun_id):
                self.fun_id = fun_id
            def execute(self, device, owner):
                return {"ok": fun_ok, "data": {"result": "done"}, "error": None}

        class FakeApp:
            def __init__(self, app_id):
                self.app_id = app_id
            def get_nav_map(self):
                return "示例App nav_map"
            def get_open_fun(self):
                return open_fun
            def get_close_fun(self):
                return 0

        # 图/模式/执行器/门面的 Session、App、recognition、Fun 全部 mock（模块化）
        for mod in (ea, gmod, mmod, base_mod):
            monkeypatch.setattr(mod, "Session", FakeSession)
        monkeypatch.setattr(gmod, "App", FakeApp)
        monkeypatch.setattr(mmod, "recognition", FakeRecognition)
        monkeypatch.setattr(fe_mod, "Fun", FakeFun)
        # sub_explore 执行器的 App 也 mock（避免真 DB nav_map 查询，测试不依赖 data/ 目录存在）
        import domain.application.executors.sub_explore as se_mod
        monkeypatch.setattr(se_mod, "App", FakeApp)
        return ea.ExecuteApp(llm=llm)

    def test_run_success(self, monkeypatch):
        """快路径: session→识别single→plan→funExecute ok→终态→报告"""
        llm = FakeLLM({"[#PlanService].[!plan]": {"ok": True, "steps": [], "done": False}})
        app = self._make_app(monkeypatch, llm)
        r = app.run("test0", "示例App", "打开示例App")
        assert r["ok"] is True
        assert r["achieved"] is True
        assert r["completed"] == 1
        assert r["final_page"] == "amap_home"
        assert any(sig.startswith("[#PlanService]") for sig, _ in llm.calls), "plan LLM 调用"
        # task2: 报告带总结 + 执行耗时
        assert r["summary"] and "目标已达成" in r["summary"]
        assert r["duration"] and r["cost_ms"] >= 0

    def test_run_fun_fail_short_circuit(self, monkeypatch):
        """funExecute 失败 → 循环短路, completed=0, 但仍解锁"""
        llm = FakeLLM({"[#PlanService].[!plan]": {"ok": True, "steps": [], "done": False}})
        app = self._make_app(monkeypatch, llm, fun_ok=False)
        r = app.run("test0", "示例App", "打开示例App")
        assert r["completed"] == 0
        assert r["ok"] is False  # task4: 失败路径不误报"目标达到"（不再"识别 single 即达成"）
        assert r["achieved"] is False

    def test_run_lock_fail(self, monkeypatch):
        """锁失败 → 返回 reason=会话锁失败"""
        import domain.application.execute_app as ea

        class LockFailSession(FakeSession):
            def lock(self, device, intent="", timeout=""):
                raise RuntimeError("device_busy by=other")

        monkeypatch.setattr(ea, "Session", LockFailSession)
        app = ea.ExecuteApp(llm=FakeLLM())
        r = app.run("test0", "示例App", "打开")
        assert r["ok"] is False
        assert "会话锁失败" in r.get("reason", "")

    def test_plan_fallback_open_app(self, monkeypatch):
        """LLM plan 失败 → 回退打开 app 默认里程碑（open_fun=91）"""
        llm = FakeLLM({})  # plan 返回 ok=False
        app = self._make_app(monkeypatch, llm, open_fun=91)
        r = app.run("test0", "示例App", "打开示例App")
        assert r["ok"] is True
        assert r["completed"] == 1  # funExecute 91 执行

    def test_plan_structured_steps_fun_execute(self, monkeypatch):
        """结构化规划: fun_execute 步骤 → 里程碑序列（ type 枚举）"""
        llm = FakeLLM({"[#PlanService].[!plan]": {"ok": True, "done": True, "steps": [
            {"step_index": 1, "type": "fun_execute", "unit": {"method": "funExecute", "fun_id": 91}},
            {"step_index": 2, "type": "fun_execute", "unit": {"method": "funExecute", "fun_id": 97}},
        ]}})
        app = self._make_app(monkeypatch, llm, open_fun=91)
        r = app.run("test0", "示例App", "导航到深圳")
        # 两个 fun_execute 里程碑 + final
        assert r["completed"] == 2
        assert r["ok"] is True

    def test_plan_structured_sub_explore(self, monkeypatch):
        """结构化规划: sub_explore 步骤 → 探索补缺（reached 完成里程碑）"""
        import domain.application.execute_app as ea

        class FakeSvc:
            def __init__(self, llm):
                self.called = []
            def sub_explore_fun(self, device, app, page, target, owner, nav_map=""):
                self.called.append(target)
                return {"ok": True, "reached": True, "result": "reached",
                        "reason": "reached", "deposit": 101}

        llm = FakeLLM({"[#PlanService].[!plan]": {"ok": True, "done": True, "steps": [
            {"step_index": 1, "type": "fun_execute", "unit": {"method": "funExecute", "fun_id": 91}},
            {"step_index": 2, "type": "sub_explore", "unit": {"method": "sub_explore_fun",
                                                              "target": "找到搜索框并输入深圳市"}},
        ]}})
        from domain.application.executors import sub_explore as se_mod
        monkeypatch.setattr(se_mod, "ExecuteService", FakeSvc)
        app = self._make_app(monkeypatch, llm, open_fun=91)
        r = app.run("test0", "示例App", "导航到深圳")
        assert r["completed"] == 2  # fun_execute 91 + sub_explore reached
        assert r["ok"] is True

    def test_plan_structured_fun_id_invalid(self, monkeypatch):
        """规划 fun_id 不存在 → 降级 sub_explore（按文字补缺，不整体失败）"""
        import domain.application.execute_app as ea
        import domain.application.graph as gmod

        class FakeSvc:
            def __init__(self, llm):
                self.called = []
            def sub_explore_fun(self, device, app, page, target, owner, nav_map=""):
                self.called.append(target)
                return {"ok": True, "reached": True, "result": "reached",
                        "reason": "reached", "deposit": 101}

        llm = FakeLLM({"[#PlanService].[!plan]": {"ok": True, "done": True, "steps": [
            {"step_index": 1, "type": "fun_execute", "unit": {"method": "funExecute", "fun_id": 999}},  # 不存在
        ]}})
        from domain.application.executors import sub_explore as se_mod
        monkeypatch.setattr(se_mod, "ExecuteService", FakeSvc)
        monkeypatch.setattr(gmod, "_fun_exists", lambda fid: False)  # fun 999 不存在
        app = self._make_app(monkeypatch, llm, open_fun=91)
        r = app.run("test0", "示例App", "导航到深圳")
        # fun 999 降级 sub_explore 执行（reached）→ completed=1
        assert r["completed"] == 1
        assert r["ok"] is True

    def test_plan_sub_explore_unreachable(self, monkeypatch):
        """sub_explore 不可达（分类1）→ 一次判定即 break + issue，不重试"""
        import domain.application.execute_app as ea

        class FakeSvc:
            def __init__(self, llm):
                pass
            def sub_explore_fun(self, device, app, page, target, owner, nav_map=""):
                return {"ok": False, "reached": False, "result": "unreachable",
                        "reason": "登录墙", "deposit": None}

        llm = FakeLLM({"[#PlanService].[!plan]": {"ok": True, "done": True, "steps": [
            {"step_index": 1, "type": "fun_execute", "unit": {"method": "funExecute", "fun_id": 91}},
            {"step_index": 2, "type": "sub_explore", "unit": {"method": "sub_explore_fun",
                                                              "target": "找到搜索框并输入深圳市"}},
        ]}})
        from domain.application.executors import sub_explore as se_mod
        monkeypatch.setattr(se_mod, "ExecuteService", FakeSvc)
        app = self._make_app(monkeypatch, llm, open_fun=91)
        r = app.run("test0", "示例App", "导航到深圳")
        # 第1步完成，第2步 unreachable → 一次 break（不 replan），issue 记录
        assert r["completed"] == 1
        assert r["ok"] is False  # task4: sub_explore 不可达 → 不误报达成
        assert r["summary"] and "未达成" in r["summary"]  # task2: 失败总结含失败步骤

    def test_plan_replan_needed(self, monkeypatch):
        """sub_explore 分类2（replan_needed）→ trajectory 回传 → plan 重规划继续"""
        import domain.application.execute_app as ea

        calls = {"plan": 0}
        class FakeSvc:
            def __init__(self, llm):
                pass
            def sub_explore_fun(self, device, app, page, target, owner, nav_map=""):
                # 第一次 replan_needed（进中间页），第二次 reached
                if calls.get("first", True):
                    calls["first"] = False
                    return {"ok": False, "reached": False, "result": "replan_needed",
                            "reason": "path_extend", "needed_page": "amap_input", "deposit": None}
                return {"ok": True, "reached": True, "result": "reached",
                        "reason": "reached", "deposit": 102}

        plan_responses = {
            "[#PlanService].[!plan]": {"ok": True, "done": True, "steps": [
                {"step_index": 1, "type": "fun_execute", "unit": {"method": "funExecute", "fun_id": 91}},
                {"step_index": 2, "type": "sub_explore", "unit": {"method": "sub_explore_fun",
                                                                  "target": "找到搜索框并输入深圳市"}},
            ]},
        }

        class FakeLLMSeq:
            def __init__(self, base):
                self.base = base
                self.calls = []
            def call(self, method_sig, params, **kw):
                self.calls.append((method_sig, params))
                if method_sig == "[#PlanService].[!plan]" and calls.get("plan", 0) > 0:
                    return {"ok": True, "done": True, "steps": [
                        {"step_index": 1, "type": "sub_explore", "unit": {"method": "sub_explore_fun",
                                                                           "target": "找到搜索框并输入深圳市"}},
                    ]}
                calls["plan"] = calls.get("plan", 0) + 1
                return self.base.get(method_sig, {"ok": False})

        llm = FakeLLMSeq(plan_responses)
        from domain.application.executors import sub_explore as se_mod
        monkeypatch.setattr(se_mod, "ExecuteService", FakeSvc)
        monkeypatch.setattr(ea, "Session", FakeSession)
        app = self._make_app(monkeypatch, llm, open_fun=91)
        r = app.run("test0", "示例App", "导航到深圳")
        # replan 后第二次 sub_explore reached → 总 completed=2
        assert r["completed"] == 2
        assert r["ok"] is True
        # 确认 trajectory 传给了第二次 plan（含失败里程碑 result=replan_needed）
        trajs = [p.get("trajectory", []) for sig, p in llm.calls if sig == "[#PlanService].[!plan]"]
        assert any(any(t.get("result") == "replan_needed" for t in tr) for tr in trajs if tr), "trajectory 未回传失败结果"

    def test_plan_replan_limit(self, monkeypatch):
        """replan 超 10 轮 → unplanable（不无限循环）"""
        import domain.application.execute_app as ea

        plan_count = {"n": 0}
        class FakeSvc:
            def __init__(self, llm):
                pass
            def sub_explore_fun(self, device, app, page, target, owner, nav_map=""):
                return {"ok": False, "reached": False, "result": "replan_needed",
                        "reason": "path_extend", "needed_page": "", "deposit": None}

        class FakeLLMSeq:
            def __init__(self):
                self.calls = []
            def call(self, method_sig, params, **kw):
                self.calls.append((method_sig, params))
                plan_count["n"] += 1
                return {"ok": True, "done": True, "steps": [
                    {"step_index": 1, "type": "sub_explore", "unit": {"method": "sub_explore_fun",
                                                                       "target": "找到搜索框并输入深圳市"}},
                ]}

        llm = FakeLLMSeq()
        from domain.application.executors import sub_explore as se_mod
        monkeypatch.setattr(se_mod, "ExecuteService", FakeSvc)
        monkeypatch.setattr(ea, "Session", FakeSession)
        app = self._make_app(monkeypatch, llm, open_fun=91)
        r = app.run("test0", "示例App", "导航到深圳")
        # replan 超 10 轮 → 放弃（不无限循环），plan 调用次数受控
        assert plan_count["n"] <= 12  # 初始1 + replan ≤10 + 余量
        assert r["ok"] is False  # task4: 超限 → 不误报达成
        assert r["duration"] is not None  # task2: 报告带耗时


# ── C. Fun.execute 起点页校验 ──

class TestFunExecute:
    def test_start_page_mismatch(self, monkeypatch):
        """起点页不符 → 返回 start_page_mismatch, 不 submit"""
        import domain.entities.fun as fmod

        monkeypatch.setattr(fmod, "meta_repo", _FakeMetaRepo())
        monkeypatch.setattr(fmod, "device", _FakeDevice(probe_hits=["other_page"]))

        fun = fmod.Fun(10)
        monkeypatch.setattr(fun, "_def", {
            "fun_id": 10, "page_id": "amap_home", "app_id": "示例App",
            "target_page": "amap_plan", "l2_action": "click()", "fun_type": "operation",
        })
        r = fun.execute("test0", "session_x")
        assert r.get("reason") == "start_page_mismatch"
        assert r["ok"] is False

    def test_start_page_ok(self, monkeypatch):
        """起点页匹配 → submit 执行 + 解析 ok"""
        import domain.entities.fun as fmod

        class FakeMeta(_FakeMetaRepo):
            def get_app_probe(self, app_id):
                return "packageName('com.x').findOne(1000)!=null"
            def get_pages(self, app_id):
                return [{"page_id": "amap_home", "l2_probe": "text('x').findOne(1000)!=null"}]

        monkeypatch.setattr(fmod, "meta_repo", FakeMeta())
        monkeypatch.setattr(fmod, "device", _FakeDevice(
            probe_hits=["amap_home"],
            submit_raw='Result:{"ok":true,"data":{"result":"done"}}',
        ))
        fun = fmod.Fun(10)
        monkeypatch.setattr(fun, "_def", {
            "fun_id": 10, "page_id": "amap_home", "app_id": "示例App",
            "target_page": "amap_plan", "l2_action": "click();", "fun_type": "operation",
        })
        r = fun.execute("test0", "session_x")
        assert r["ok"] is True
        assert r.get("data", {}).get("result") == "done"


# ── D. Page.create_page 互斥快检 ──

class TestPageCreate:
    def test_mutex_ok(self, monkeypatch):
        """探针生成 + 单页命中 + 互斥 hits==1 → discovered"""
        import domain.entities.page as pmod
        from domain.capabilities import generation as gen_mod

        class FakeGen:
            @staticmethod
            def gen_probe(llm, probe_type, target, context, **kw):
                return {"ok": True, "script": "text('x').findOne(1000)!=null",
                        "factor": "text", "reason": ""}

        class FakeDevice:
            @staticmethod
            def probe_point(device_id, expr, owner=""):
                return "YES"

        class FakeRecog:
            @staticmethod
            def probe_line(device_id, app_id, owner=""):
                return {"ok": True, "app_hit": True, "hits": ["new_page"]}

        class FakeLLM:
            def call(self, sig, params, **kw):
                return {"ok": True, "script": "text('x').findOne(1000)!=null",
                        "factor": "text", "reason": ""}

        monkeypatch.setattr(gen_mod, "gen_probe", FakeGen.gen_probe)  # 局部 import 真实模块
        monkeypatch.setattr(pmod, "device", FakeDevice)
        monkeypatch.setattr(pmod, "recognition", FakeRecog)
        monkeypatch.setattr(pmod, "meta_repo", _FakeMetaRepo())
        monkeypatch.setattr(pmod, "_plane_ctx", lambda d, o="": {"xmlPreview": "<xml/>", "visibleTexts": []})

        page = pmod.Page.create_page(FakeLLM(), "test0", "示例App", "new_page",
                                     name="新页", owner="session_x")
        assert page.page_id == "new_page"

    def test_mutex_fail_warn(self, monkeypatch):
        """互斥 multi_hit → 告警但仍落库（骨架行为）"""
        import domain.entities.page as pmod
        from domain.capabilities import generation as gen_mod

        class FakeRecog:
            @staticmethod
            def probe_line(device_id, app_id, owner=""):
                return {"ok": True, "app_hit": True, "hits": ["new_page", "other"]}

        class FakeDevice:
            @staticmethod
            def probe_point(device_id, expr, owner=""):
                return "YES"

        monkeypatch.setattr(gen_mod, "gen_probe",
                            lambda llm, pt, t, ctx, **kw: {"ok": True, "script": "text('x').findOne(1000)!=null",
                                                           "factor": "text", "reason": ""})
        monkeypatch.setattr(pmod, "device", FakeDevice)
        monkeypatch.setattr(pmod, "recognition", FakeRecog)
        monkeypatch.setattr(pmod, "meta_repo", _FakeMetaRepo())
        monkeypatch.setattr(pmod, "_plane_ctx", lambda d, o="": {"xmlPreview": "", "visibleTexts": []})
        page = pmod.Page.create_page(FakeLLM(), "test0", "示例App", "new_page",
                                     name="新页", owner="session_x")
        assert page.page_id == "new_page"


# ── E. ChatService 意图分派（: 异步任务化）──

class TestChatService:
    def test_business_goal_task(self, monkeypatch):
        """business_goal → 异步提交任务，返回 {type:'task', task_id}（不同步执行）"""
        from domain.application import chat_service as cs

        class FakeLLM:
            def call(self, sig, params, **kw):
                assert sig == "[#ChatService].[!route_intent]"
                return {"ok": True, "intent": "business_goal", "goal": "打开示例App", "app": "示例App"}

        called = []
        class FakeTaskManager:
            def submit(self, params):
                called.append(params)
                return {"ok": True, "task_id": 42, "session_id": "sess_x"}
        import domain.application.task_manager as tm
        monkeypatch.setattr(tm, "get_task_manager", lambda: FakeTaskManager())

        svc = cs.ChatService(llm=FakeLLM())
        r = svc.handle("打开示例App", mode="execute", device_id="test0", app_id="示例App", session_id="sess_x")
        assert r["type"] == "task"
        assert r["task_id"] == 42
        assert r["goal"] == "打开示例App"
        assert called and called[0]["mode"] == "execute"
        assert called[0]["session_id"] == "sess_x"

    def test_greeting_no_device(self, monkeypatch):
        """greeting → 文字回复, 不触发任务提交"""
        from domain.application import chat_service as cs

        class FakeLLM:
            def call(self, sig, params, **kw):
                return {"ok": True, "intent": "greeting"}

        submitted = []
        import domain.application.task_manager as tm
        monkeypatch.setattr(tm, "get_task_manager", lambda: type("X", (), {"submit": lambda self, p: submitted.append(p)})())
        svc = cs.ChatService(llm=FakeLLM())
        r = svc.handle("你好", mode="execute", device_id="test0")
        assert r["type"] == "text"
        assert r["ok"] is True
        assert not submitted, "greeting 不应触发任务提交"

    def test_submit_failure(self, monkeypatch):
        """business_goal 提交失败 → {type:'text'} + 失败文案"""
        from domain.application import chat_service as cs

        class FakeLLM:
            def call(self, sig, params, **kw):
                return {"ok": True, "intent": "business_goal", "goal": "打开", "app": "示例App"}

        import domain.application.task_manager as tm
        monkeypatch.setattr(tm, "get_task_manager",
                            lambda: type("X", (), {"submit": lambda self, p: {"ok": False, "error": "参数错误"}})())
        svc = cs.ChatService(llm=FakeLLM())
        r = svc.handle("打开", mode="execute", device_id="test0")
        assert r["type"] == "text"
        assert r["ok"] is False
        assert "任务提交失败" in r["content"]


# ── F. device.probe_line 结果解析 ──

class TestDeviceProbeLine:
    def test_parsed_dict(self, monkeypatch):
        """util_device 返回 dict result → 解析 app_hit/hits"""
        import domain.infrastructure.device as dmod

        class FakeSubmit:
            @staticmethod
            def submit(device_id, script, owner="", **kw):
                return {"ok": True, "result": {"app_hit": True, "hits": ["amap_home"],
                                               "results": {"__app__": True}}}

        monkeypatch.setattr(dmod, "submit", FakeSubmit.submit)
        r = dmod.probe_line("test0", "app_probe", [("amap_home", "probe")], owner="x")
        assert r["ok"] is True
        assert r["app_hit"] is True
        assert "amap_home" in r["hits"]

    def test_raw_string(self, monkeypatch):
        """util_device 返回 raw 字符串 → 正则解析 ReturnResult"""
        import domain.infrastructure.device as dmod

        class FakeSubmit:
            @staticmethod
            def submit(device_id, script, owner="", **kw):
                return {"ok": True,
                        "result": {"raw": 'ReturnResult:{"app_hit":true,"hits":["amap_home"],"results":{}}'}}

        monkeypatch.setattr(dmod, "submit", FakeSubmit.submit)
        r = dmod.probe_line("test0", "app_probe", [("amap_home", "probe")], owner="x")
        assert r["ok"] is True
        assert r["app_hit"] is True


# ── 测试辅助 ──

class _FakeMetaRepo:
    def get_apps(self):
        return [{"app_id": "示例App", "name": "示例App", "package": "com.example"}]
    def get_app_probe(self, app_id):
        return "packageName('com.example').findOne(1000)!=null"
    def get_pages(self, app_id):
        return [{"page_id": "home", "l2_probe": "text('x').findOne(1000)!=null",
                 "l2_explore_status": "verified"}]
    def get_page(self, page_id):
        return {"page_id": page_id, "ui_elements": [], "popups": []}
    def add_page(self, page_id, app_id, name="", desc="", status="discovered"):
        return page_id, False
    def set_page_probe(self, page_id, script):
        pass
    def set_page_status(self, page_id, status):
        pass
    def get_page_probe(self, page_id):
        return "text('x').findOne(1000)!=null"
    def add_app(self, *a, **k):
        return "示例App", False
    def set_app_probe(self, *a, **k):
        pass
    def set_app_stage(self, *a, **k):
        pass


class _FakeDevice:
    def __init__(self, probe_hits=None, submit_raw=""):
        self.probe_hits = probe_hits or []
        self.submit_raw = submit_raw
    def probe_line(self, device_id, app_probe, page_probes, owner=""):
        return {"ok": True, "app_hit": True, "hits": self.probe_hits, "results": {}}
    def submit(self, device_id, script, owner="", **kw):
        if self.submit_raw:
            return {"ok": True, "result": {"raw": self.submit_raw}}
        return {"ok": True, "result": {"ok": True}}


# ── G. ExecuteService sub_explore_fun / 新页判定 ──

class TestExecuteService:
    def test_sub_explore_reached(self, monkeypatch, db_env):
        """候选命中 → 沉淀 fun → reached=true（db_env：_deposit_fun 落临时库）"""
        from domain.services.execute_service import ExecuteService

        class FakePlane:
            @staticmethod
            def probe_plane(device_id, owner=""):
                return {"ok": True, "visibleTexts": [{"text": "去公司"}],
                        "xmlPreview": "<xml/>", "localPath": ""}

        class FakeLLM:
            def call(self, sig, params, **kw):
                if "sub_explore_candidates" in sig:
                    return {"ok": True, "reachable": True,
                            "candidates": [{"desc": "去公司", "ref_element": "go_company"}]}
                if "sub_explore_judge" in sig:
                    return {"ok": True, "reached": True, "result": "到达", "deposit": "去公司"}
                if "detect_popup_l2" in sig:
                    return {"ok": True, "found": False, "candidates": []}
                return {"ok": False}

        class FakeDevice:
            @staticmethod
            def submit(device_id, script, owner="", **kw):
                return {"ok": True, "result": {"ok": True}}

        import domain.services.execute_service as es_mod
        monkeypatch.setattr(es_mod.perception, "probe_plane", FakePlane.probe_plane)
        monkeypatch.setattr(es_mod.device, "submit", FakeDevice.submit)
        monkeypatch.setattr(es_mod.generation, "gen_action",
                            lambda llm, intent, fun_type, context, **kw:
                            {"ok": True, "script": "click('去公司');", "fun_type": "operation",
                             "params": [], "reason": ""})
        # 沉淀 fun 走真实 meta_repo（临时 DB）
        svc = ExecuteService(FakeLLM())
        r = svc.sub_explore_fun("test0", "示例App", "home", "到达去公司", "session_x")
        assert r["ok"] is True
        assert r["reached"] is True
        assert r["deposit"]  # fun_id

    def test_sub_explore_unreachable(self, monkeypatch):
        """候选穷尽 → unreachable"""
        from domain.services.execute_service import ExecuteService

        class FakePlane:
            @staticmethod
            def probe_plane(device_id, owner=""):
                return {"ok": True, "visibleTexts": [], "xmlPreview": "<xml/>", "localPath": ""}

        class FakeLLM:
            def call(self, sig, params, **kw):
                if "sub_explore_candidates" in sig:
                    return {"ok": True, "reachable": False, "candidates": []}
                return {"ok": False}

        import domain.services.execute_service as es_mod
        monkeypatch.setattr(es_mod.perception, "probe_plane", FakePlane.probe_plane)
        svc = ExecuteService(FakeLLM())
        r = svc.sub_explore_fun("test0", "示例App", "home", "到达目标", "session_x")
        # 语义: result 分类 = unreachable（分类1），reason = 无候选（具体原因）
        assert r["result"] == "unreachable"
        assert r["reached"] is False

    def test_judge_new_page(self, monkeypatch):
        """judge_new_page → LLM 返回 is_new_page"""
        from domain.services.execute_service import ExecuteService

        class FakeLLM:
            def call(self, sig, params, **kw):
                assert "judge_new_page_l2" in sig
                return {"ok": True, "is_new_page": True, "diff_ratio": 0.9, "reason": "new_page"}

        svc = ExecuteService(FakeLLM())
        r = svc.judge_new_page("test0", "示例App", "home", [], ["新内容"], "session_x")
        assert r["ok"] is True
        assert r["is_new_page"] is True


# ── H. ExceptionService diagnose/triage ──

class TestExceptionService:
    def test_diagnose(self, monkeypatch):
        """diagnose → LLM 根因 + 方案"""
        from domain.services.exception_service import ExceptionService

        class FakeLLM:
            def call(self, sig, params, **kw):
                assert "diagnose" in sig
                return {"ok": True, "cause": "探针失效", "fix": "重建探针"}

        class FakePlane:
            @staticmethod
            def probe_plane(device_id, owner=""):
                return {"ok": True, "visibleTexts": [], "xmlPreview": "<xml/>"}

        import domain.services.exception_service as exc_mod
        monkeypatch.setattr(exc_mod.perception, "probe_plane", FakePlane.probe_plane)
        svc = ExceptionService(FakeLLM())
        r = svc.diagnose("test0", "示例App", 1, "fun失败", "error")
        assert r["ok"] is True
        assert r["cause"] == "探针失效"
        assert r["fix"] == "重建探针"

    def test_triage(self, db_env):
        """triage → 收敛 + issue 落库"""
        from domain.services.exception_service import ExceptionService
        svc = ExceptionService(llm=None)
        r = svc.triage("test0", "示例App", 1, "无法解决", session_id="sess_x", step_id="1")
        assert r["ok"] is True


# ── I. Fun.create_fun ──

class TestFunCreate:
    def test_create_fun_ok(self, monkeypatch, db_env):
        """create_fun: 生成 action(LLM) + 执行 + 落库"""
        from domain.entities.fun import Fun

        class FakeGen:
            @staticmethod
            def gen_action(llm, intent, fun_type, context, **kw):
                return {"ok": True, "script": "click('去公司');", "fun_type": "operation",
                        "params": [], "reason": ""}

        class FakeDevice:
            @staticmethod
            def submit(device_id, script, owner="", **kw):
                return {"ok": True, "result": {"ok": True}}

        import domain.capabilities.generation as gen_mod
        monkeypatch.setattr(gen_mod, "gen_action", FakeGen.gen_action)
        import domain.infrastructure.device as dev_mod
        monkeypatch.setattr(dev_mod, "submit", FakeDevice.submit)

        r = Fun.create_fun(llm=None, device_id="test0", app="示例App", page_id="home",
                           desc="去公司", owner="session_x")
        assert r["ok"] is True
        assert r["fun_id"] > 0


# ── J. understand_page 建页语义理解 ──

class TestUnderstandPage:
    def test_create_page_semantics(self, monkeypatch, db_env):
        """create_page 触发 understand_page → 更新页面描述"""
        import domain.entities.page as pmod
        from domain.capabilities import generation as gen_mod

        calls = []

        class FakeLLM:
            def call(self, sig, params, **kw):
                calls.append(sig)
                if "understand_page" in sig:
                    return {"ok": True,
                            "data": {"page_semantics": "首页：搜索+导航功能入口"}}
                return {"ok": True, "script": "text('x').findOne(1000)!=null",
                        "factor": "text", "reason": ""}

        class FakeDevice:
            @staticmethod
            def probe_point(device_id, expr, owner=""):
                return "YES"

        class FakeRecog:
            @staticmethod
            def probe_line(device_id, app_id, owner=""):
                return {"ok": True, "app_hit": True, "hits": ["semantic_page"]}

        monkeypatch.setattr(gen_mod, "gen_probe",
                            lambda llm, pt, t, ctx, **kw: {"ok": True, "script": "text('x').findOne(1000)!=null",
                                                           "factor": "text", "reason": ""})
        monkeypatch.setattr(pmod, "device", FakeDevice)
        monkeypatch.setattr(pmod, "recognition", FakeRecog)
        monkeypatch.setattr(pmod, "meta_repo", _FakeMetaRepo())
        monkeypatch.setattr(pmod, "_plane_ctx", lambda d, o="": {"xmlPreview": "<xml/>", "visibleTexts": []})

        page = pmod.Page.create_page(FakeLLM(), "test0", "示例App", "semantic_page",
                                     name="语义页", owner="session_x")
        assert page.page_id == "semantic_page"
        assert any("understand_page" in c for c in calls), "understand_page 被调用"
