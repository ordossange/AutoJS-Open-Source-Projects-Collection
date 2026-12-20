"""元信息重构集成测试 — 新表结构 + nav_map 自动重建 + 字段写入（隔离DB）"""
import os, sqlite3, json, io, contextlib, sys, shutil
import pytest

PROJ = os.path.dirname(os.path.dirname(os.path.dirname(os.path.dirname(os.path.abspath(__file__)))))

def _fresh_db(tmp_path):
    db = str(tmp_path / "refactor.db")
    os.environ["PHONEFLOW_DB_PATH"] = db
    sys.path.insert(0, os.path.join(PROJ, "src/py-work/service"))
    sys.path.insert(0, os.path.join(PROJ, "src/py-work/scripte/meta"))
    import init_db
    init_db.init_db(db)
    import cmd_meta as meta
    meta._get_db = lambda: _getdb(db)
    return db, meta

def _getdb(db):
    c = sqlite3.connect(db); c.row_factory = sqlite3.Row; return c

class TestRefactor:
    def test_new_schema(self, tmp_path):
        """新表结构：l1_funs_desc/probe 存在，废弃字段删除"""
        db, meta = _fresh_db(tmp_path)
        conn = _getdb(db)
        page_cols = [r["name"] for r in conn.execute("PRAGMA table_info(meta_page)")]
        popup_cols = [r["name"] for r in conn.execute("PRAGMA table_info(meta_popup)")]
        fun_cols = [r["name"] for r in conn.execute("PRAGMA table_info(meta_fun)")]
        assert "l1_funs_desc" in page_cols
        assert "l1_path" not in page_cols
        assert "probe" in popup_cols
        assert "trigger_probe" not in popup_cols
        assert "l2_priority" not in fun_cols
        assert "l1_description" in fun_cols
        conn.close()

    def test_fields_write(self, tmp_path):
        """add-page/add-fun 写入 l1_description"""
        db, meta = _fresh_db(tmp_path)
        meta.cmd_add_app(json.dumps({"id": "测试App", "package": "com.test"}))
        meta.cmd_add_page(json.dumps({"id": "p1", "app_id": "测试App", "name": "首页", "desc": "首页描述"}))
        meta.cmd_add_fun("p1", json.dumps({"name": "打开", "description": "打开首页", "fun_type": "operation", "action": "app.launch()", "app_id": "测试App"}))
        conn = _getdb(db)
        r = conn.execute("SELECT l1_name, l1_description, fun_type FROM meta_fun").fetchone()
        assert r["l1_description"] == "打开首页"
        r2 = conn.execute("SELECT l1_description FROM meta_page WHERE page_id='p1'").fetchone()
        assert r2["l1_description"] == "首页描述"
        conn.close()

    def test_popup_triggers_navmap(self, tmp_path):
        """add-popup 触发 nav_map 自动重建（含弹窗，需先有页面）"""
        db, meta = _fresh_db(tmp_path)
        meta.cmd_add_app(json.dumps({"id": "测试App", "package": "com.test"}))
        meta.cmd_add_page(json.dumps({"id": "p1", "app_id": "测试App", "name": "首页", "desc": "首页"}))
        buf = io.StringIO()
        with contextlib.redirect_stdout(buf):
            meta.cmd_add_popup(json.dumps({"app_id": "测试App", "name": "广告弹窗", "probe": "return true", "description": "广告", "page_id": "p1"}))
        conn = _getdb(db)
        nav = conn.execute("SELECT l1_nav_map FROM meta_app WHERE app_id='测试App'").fetchone()["l1_nav_map"]
        assert "广告弹窗" in (nav or "")
        conn.close()

    def test_app_desc_triggers_navmap(self, tmp_path):
        """set-app-desc 触发 nav_map 重建"""
        db, meta = _fresh_db(tmp_path)
        meta.cmd_add_app(json.dumps({"id": "测试App", "package": "com.test", "desc": "旧描述"}))
        buf = io.StringIO()
        with contextlib.redirect_stdout(buf):
            meta.cmd_set_app_desc("测试App", "新描述")
        conn = _getdb(db)
        nav = conn.execute("SELECT l1_nav_map FROM meta_app WHERE app_id='测试App'").fetchone()["l1_nav_map"]
        assert "新描述" in (nav or "")
        conn.close()
