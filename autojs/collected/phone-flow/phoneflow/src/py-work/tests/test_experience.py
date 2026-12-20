"""经验库测试 — experience 表 add-experience / get-experiences（隔离DB, 含分页游标）"""
import os, sys, json, sqlite3, io, contextlib
import pytest

PROJ = os.path.dirname(os.path.dirname(os.path.dirname(os.path.dirname(os.path.abspath(__file__)))))


def _fresh_db(tmp_path):
    db = str(tmp_path / "exp.db")
    os.environ["PHONEFLOW_DB_PATH"] = db
    sys.path.insert(0, os.path.join(PROJ, "src/py-work/service"))
    sys.path.insert(0, os.path.join(PROJ, "src/py-work/scripte/meta"))
    import init_db
    init_db.init_db(db)
    import cmd_meta, importlib
    meta = importlib.reload(cmd_meta)  # 刷新模块级 DB_PATH(跨 test 隔离)
    return db, meta


def _get(meta, category=None, app_id=None, offset=0, limit=10):
    """调 cmd_get_experiences 并捕获 stdout 返回 JSON"""
    buf = io.StringIO()
    with contextlib.redirect_stdout(buf):
        meta.cmd_get_experiences(category, app_id, offset, limit)
    return json.loads(buf.getvalue())


class TestExperience:
    def test_schema(self, tmp_path):
        """experience 表结构正确"""
        db, meta = _fresh_db(tmp_path)
        conn = sqlite3.connect(db)
        cols = [r[1] for r in conn.execute("PRAGMA table_info(experience)")]
        assert "exp_id" in cols
        assert "category" in cols
        assert "content" in cols
        assert "app_id" in cols
        conn.close()

    def test_add_and_get(self, tmp_path):
        """add-experience 写入 + get-experiences 查询(新返回格式 ok/total/rows)"""
        db, meta = _fresh_db(tmp_path)
        meta.cmd_add_experience(json.dumps({"category": "操作经验", "content": "退出导航用两次back()", "scene": "退出导航", "app_id": "高德地图", "source": "探索"}))
        meta.cmd_add_experience(json.dumps({"category": "问题", "content": "自绘控件点击无效", "scene": "点击", "app_id": "高德地图"}))
        d = _get(meta)
        assert d["ok"] and d["total"] == 2 and len(d["rows"]) == 2
        cats = [r["category"] for r in d["rows"]]
        assert "操作经验" in cats and "问题" in cats
        # 按分类过滤
        d2 = _get(meta, category="问题")
        assert d2["total"] == 1 and d2["rows"][0]["content"] == "自绘控件点击无效"

    def test_pagination(self, tmp_path):
        """分页: offset/limit 推进, total 恒定, 越界返回空 rows"""
        db, meta = _fresh_db(tmp_path)
        for i in range(5):
            meta.cmd_add_experience(json.dumps({"category": "操作经验", "content": f"经验{i}", "app_id": "高德地图"}))
        d = _get(meta, offset=0, limit=2)
        assert d["ok"] and d["total"] == 5 and len(d["rows"]) == 2
        d = _get(meta, offset=2, limit=2)
        assert d["total"] == 5 and len(d["rows"]) == 2
        d = _get(meta, offset=4, limit=2)
        assert d["total"] == 5 and len(d["rows"]) == 1
        d = _get(meta, offset=10, limit=2)
        assert d["total"] == 5 and len(d["rows"]) == 0  # 越界返回空,total 不变

    def test_filter_by_app_and_category(self, tmp_path):
        """按 app_id + category 精准过滤"""
        db, meta = _fresh_db(tmp_path)
        meta.cmd_add_experience(json.dumps({"category": "操作经验", "content": "A", "app_id": "高德地图"}))
        meta.cmd_add_experience(json.dumps({"category": "操作经验", "content": "B", "app_id": "哔哩哔哩"}))
        meta.cmd_add_experience(json.dumps({"category": "问题", "content": "C", "app_id": "高德地图"}))
        d = _get(meta, category="操作经验", app_id="高德地图")
        assert d["total"] == 1 and d["rows"][0]["content"] == "A"
        d = _get(meta, category="操作经验")
        assert d["total"] == 2  # 高德地图+哔哩哔哩的操作经验
        d = _get(meta, app_id="高德地图")
        assert d["total"] == 2  # A + C

    def test_pagination_cursor_no_repeat(self, tmp_path):
        """游标推进: 各页不重复, 且顺序稳定(exp_id DESC)"""
        db, meta = _fresh_db(tmp_path)
        for i in range(4):
            meta.cmd_add_experience(json.dumps({"category": "操作经验", "content": f"e{i}", "app_id": "高德地图"}))
        # 直接查 DB 拿 exp_id 顺序(应为 DESC)
        conn = sqlite3.connect(db)
        db_ids = [x[0] for x in conn.execute("SELECT exp_id FROM experience ORDER BY exp_id DESC")]
        conn.close()
        p1 = [r["exp_id"] for r in _get(meta, offset=0, limit=2)["rows"]]
        p2 = [r["exp_id"] for r in _get(meta, offset=2, limit=2)["rows"]]
        assert set(p1) & set(p2) == set()  # 两页不重复
        assert p1 + p2 == db_ids  # 拼接 = 完整 DESC 序列
