"""domain 局部单元测试（mock 底层，不真实调 LLM/设备）

 A0-A5 验证。策略（用户指示）：局部 mock，不跑全量。
覆盖:
  - contracts 契约完整性（11 叶子）
  - LLMClassCall 入参校验 / prompt 构建 / JSON 解析（mock llm）
  - meta_repo/process_repo（临时 DB，纯 DB 操作）
  - Session 实体（mock device 锁）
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
    """临时 DB 环境（monkeypatch PHONEFLOW_DB_PATH）"""
    db = str(tmp_path / "test.db")
    init_test_db(db)
    os.environ["PHONEFLOW_DB_PATH"] = db
    yield db
    os.environ.pop("PHONEFLOW_DB_PATH", None)


# ── 1. contracts 契约完整性 ──

class TestContracts:
    def test_all_leaves_complete(self):
        from domain.llm.contracts import CONTRACTS
        assert len(CONTRACTS) >= 10, f"叶子数={len(CONTRACTS)}"
        for sig, c in CONTRACTS.items():
            for k in ("name", "in", "out", "trigger", "knowledge", "state"):
                assert k in c, f"{sig} 缺 {k}"
            assert c["state"] in ("stateless", "stateful")

    def test_out_schema_pydantic(self):
        from domain.llm.contracts import RecognizePageL2Out, GenProbeOut, PlanOut
        # 出参可 pydantic 实例化
        r = RecognizePageL2Out(app_hit=True, current_page="home", result={})
        assert r.app_hit is True
        g = GenProbeOut(script="text('x').findOne(1000)!=null", factor="text")
        assert "findOne" in g.script


# ── 2. LLMClassCall（mock llm）──

class TestLLMClassCall:
    def _make_llm_call(self, fake_response: str):
        """构造 LLMClassCall，mock ChatOpenAI.invoke 返回固定文本"""
        from domain.llm.llm_call import LLMClassCall

        class FakeResp:
            content = fake_response

        class FakeLLM:
            def __init__(self):
                self.calls = []
                self.tools = []
            def invoke(self, prompt):
                self.calls.append(prompt)
                return FakeResp()
            def bind_tools(self, tools):
                # 结构化输出通道（function calling）——mock 返回 content，走回退解析
                self.tools = tools
                return self

        fake = FakeLLM()
        lc = LLMClassCall(api_key="test-key")
        lc.llm = fake  # 替换真实 llm
        return lc, fake

    def test_in_valid(self):
        """入参缺必填 → 抛 ValueError"""
        from domain.llm.llm_call import LLMClassCall
        lc = LLMClassCall(api_key="test-key")
        with pytest.raises(ValueError):
            lc._validate_in(
                {"name": "gen_probe", "in": {"probe_type": "str", "target": "str"}},
                {"probe_type": "page"},  # 缺 target
            )

    def test_parse_json_ok(self):
        from domain.llm.llm_call import LLMClassCall
        from domain.llm.contracts import GenProbeOut
        lc = LLMClassCall(api_key="test-key")
        out = lc._parse_json(
            {"out": GenProbeOut},
            '{"ok": true, "script": "text(\\"x\\").findOne(1000)!=null", "factor": "text"}',
        )
        assert out["script"] == 'text("x").findOne(1000)!=null'

    def test_call_with_mock_llm(self):
        """完整 call：mock llm 返回 JSON → 契约校验 → 返回 dict"""
        lc, fake = self._make_llm_call(
            '{"ok": true, "script": "packageName(\\"com.example\\").findOne(3000)!=null", '
            '"factor": "packageName", "reason": "test"}'
        )
        result = lc.call(
            "[#Generation].[!gen_probe]",
            {"probe_type": "app", "target": "示例App", "context": {}},
        )
        assert result["ok"] is True
        assert "com.example" in result["script"]
        assert fake.calls, "llm.invoke 被调用"


# ── 3. meta_repo / process_repo（临时 DB）──

class TestRepo:
    def test_meta_app_crud(self, db_env):
        from domain.infrastructure.db import meta_repo
        apps = meta_repo.get_apps()
        assert any(a["app_id"] == "示例App" for a in apps)

    def test_meta_fun_query(self, db_env):
        from domain.infrastructure.db import meta_repo
        # app 级查询
        funs = meta_repo.get_funs("app", "示例App")
        assert isinstance(funs, list)

    def test_process_session(self, db_env):
        from domain.infrastructure.db import process_repo
        sid = process_repo.create_session("test0")
        assert sid.endswith("test0")
        s = process_repo.read_session(sid)
        assert s["device_id"] == "test0"
        # plan_step
        pid = process_repo.add_plan_step(sid, 1, "测试里程碑", "milestone")
        assert pid > 0
        steps = process_repo.list_plan_steps(sid)
        assert len(steps) == 1
        process_repo.update_plan_step(pid, {"status": "completed"})
        assert process_repo.list_plan_steps(sid)[0]["status"] == "completed"

    def test_nav_map_generate(self, db_env):
        from domain.infrastructure.db import meta_repo
        nav = meta_repo.regenerate_nav_map("示例App")
        assert "示例App" in nav
        assert "页面" in nav or "功能" in nav


# ── 4. Session 实体（mock device）──

class TestSessionEntity:
    def test_owner_id(self):
        from domain.entities.process.session import Session
        s = Session("1787882825_test0")
        assert s.owner_id == "session_882825_test0"  # id[-12:]

    def test_create_and_plan(self, db_env):
        from domain.entities.process.session import Session
        s = Session.create("test0")
        assert s.session_id.endswith("test0")
        pid = s.add_plan_step(1, "打开示例App", "milestone")
        assert pid > 0
        assert s.list_plan_steps()
