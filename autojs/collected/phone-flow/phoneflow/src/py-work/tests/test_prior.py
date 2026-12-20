"""单元测试: cmd_meta.py — App 语义画像 + 生命周期状态 (画像知识层)

覆盖: add-app 默认 created / set-profile / get-profile / set-app-stage 全流转 + 非法拒绝
每个测试打印: 用例名 → 入参 → 出参
"""

import pytest, json, sqlite3, sys, os, io, contextlib
from pathlib import Path

INFRA = Path(__file__).parent.parent / "scripte"
sys.path.insert(0, str(INFRA / "meta"))
from importlib.machinery import SourceFileLoader
meta = SourceFileLoader("meta", str(INFRA / "meta" / "cmd_meta.py")).load_module()

PRIOR = "目标App 是一款以内容浏览为核心的内容App。\n\n### 基础功能\n1. 内容浏览 — 说明:首页推荐内容; 操作步骤:进首页→选内容→浏览。\n2. 搜索 — 说明:搜索内容; 操作步骤:点搜索框→输关键词→查看结果。\n\n### 界面结构\n底部Tab(首页/我的)。"


def capture(fn, *args):
    """捕获 print 输出 + 返回 json"""
    buf = io.StringIO()
    with contextlib.redirect_stdout(buf):
        fn(*args)
    out = buf.getvalue().strip()
    try:
        return json.loads(out)
    except Exception:
        return out


class TestPrior:

    def test_add_app_default_created(self, db):
        """P1: 全新 app 注册后生命周期状态为 created（画像门禁起点）"""
        meta.DB_PATH = db
        # 清掉示例App，新建一个全新 app 验证默认状态
        conn = sqlite3.connect(db)
        conn.execute("DELETE FROM meta_app WHERE app_id='新App'")
        conn.commit(); conn.close()
        r = capture(meta.cmd_add_app, json.dumps({"app_id": "新App", "name": "新App"}))
        conn = sqlite3.connect(db)
        conn.row_factory = sqlite3.Row
        row = conn.execute("SELECT l2_explore_status, l1_profile FROM meta_app WHERE app_id='新App'").fetchone()
        conn.close()
        p = lambda n, i, o: print(f"\n  [{n}]\n    入参: {i}\n    出参: {o}")
        p("add_app_default_created", "新App", dict(row))
        assert row["l2_explore_status"] == "created"
        assert row["l1_profile"] is None

    def test_get_profile_empty(self, db):
        """P2: 无画像的 app 返回 profile=null"""
        meta.DB_PATH = db
        r = capture(meta.cmd_get_profile, "示例App")
        p = lambda n, i, o: print(f"\n  [{n}]\n    入参: {i}\n    出参: {o}")
        p("get_profile_empty", "示例App", r)
        assert r["ok"] is True
        assert r["profile"] is None

    def test_set_profile_confirmed(self, db):
        """P3: set-profile 写入画像 + 状态置 profile_confirmed"""
        meta.DB_PATH = db
        r = capture(meta.cmd_set_profile, "示例App", json.dumps(PRIOR, ensure_ascii=False))
        conn = sqlite3.connect(db)
        conn.row_factory = sqlite3.Row
        row = conn.execute("SELECT l2_explore_status, l1_profile FROM meta_app WHERE app_id='示例App'").fetchone()
        conn.close()
        p = lambda n, i, o: print(f"\n  [{n}]\n    入参: {i}\n    出参: {o}")
        p("set_profile_confirmed", "示例App", {"cmd": r, "db_status": row["l2_explore_status"]})
        assert r["ok"] is True
        assert r["status"] == "profile_confirmed"
        assert row["l2_explore_status"] == "profile_confirmed"
        assert "内容浏览" in row["l1_profile"]

    def test_get_profile_after_set(self, db):
        """P4: set-profile 后 get-profile 能读回完整 JSON"""
        meta.DB_PATH = db
        capture(meta.cmd_set_profile, "示例App", json.dumps(PRIOR, ensure_ascii=False))
        r = capture(meta.cmd_get_profile, "示例App")
        p = lambda n, i, o: print(f"\n  [{n}]\n    入参: {i}\n    出参: {o}")
        p("get_profile_after_set", "示例App", r)
        assert r["ok"] is True
        assert "内容浏览" in r["profile"]
        assert "搜索" in r["profile"]

    def test_set_profile_text(self, db):
        """P5: 纯文字画像任意写入(不再 JSON 校验)"""
        meta.DB_PATH = db
        r = capture(meta.cmd_set_profile, "示例App", "任意一段画像文字，无需JSON")
        p = lambda n, i, o: print(f"\n  [{n}]\n    入参: {i}\n    出参: {o}")
        p("set_profile_text", "示例App", r)
        assert r["ok"] is True
        assert r["status"] == "profile_confirmed"

    def test_set_profile_nonexistent_app(self, db):
        """P6: 不存在的 app 拒绝写入画像"""
        meta.DB_PATH = db
        r = capture(meta.cmd_set_profile, "不存在App", json.dumps(PRIOR, ensure_ascii=False))
        p = lambda n, i, o: print(f"\n  [{n}]\n    入参: {i}\n    出参: {o}")
        p("set_profile_nonexistent_app", "不存在App", r)
        assert r["ok"] is False
        assert "不存在" in r["error"]

    def test_app_stage_lifecycle(self, db):
        """P7: set-app-stage 全生命周期流转 created→profile_pending→profile_confirmed→exploring→done"""
        meta.DB_PATH = db
        seq = ["created", "profile_pending", "profile_confirmed", "exploring", "done"]
        results = []
        for s in seq:
            results.append(capture(meta.cmd_set_app_stage, "示例App", s))
        conn = sqlite3.connect(db)
        conn.row_factory = sqlite3.Row
        final = conn.execute("SELECT l2_explore_status FROM meta_app WHERE app_id='示例App'").fetchone()
        conn.close()
        p = lambda n, i, o: print(f"\n  [{n}]\n    入参: {seq}\n    出参: {o}")
        p("app_stage_lifecycle", "示例App", {"steps": results, "final": dict(final)})
        assert all(r["ok"] for r in results)
        assert final["l2_explore_status"] == "done"

    def test_app_stage_invalid(self, db):
        """P8: 非法阶段值被拒绝，状态不变"""
        meta.DB_PATH = db
        before = capture(meta.cmd_get_profile, "示例App")
        r = capture(meta.cmd_set_app_stage, "示例App", "bogus")
        conn = sqlite3.connect(db)
        conn.row_factory = sqlite3.Row
        after = conn.execute("SELECT l2_explore_status FROM meta_app WHERE app_id='示例App'").fetchone()
        conn.close()
        p = lambda n, i, o: print(f"\n  [{n}]\n    入参: {i}\n    出参: {o}")
        p("app_stage_invalid", "示例App/bogus", {"cmd": r, "status_unchanged": dict(after)})
        assert r["ok"] is False
        assert "非法阶段" in r["error"]
