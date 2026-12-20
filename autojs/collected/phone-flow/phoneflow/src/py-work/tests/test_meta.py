"""单元测试: cmd_meta.py — 元信息管理 (A组)

每个测试打印: 用例名 → 入参 → 出参
"""

import pytest, json, sqlite3, sys, os
from pathlib import Path

INFRA = Path(__file__).parent.parent / "scripte"
sys.path.insert(0, str(INFRA / "meta"))
from importlib.machinery import SourceFileLoader
meta = SourceFileLoader("meta", str(INFRA / "meta" / "cmd_meta.py")).load_module()

APP = "示例App"


def p(name, params, result):
    """格式化打印 用例名 → 入参 → 出参"""
    print(f"\n  [{name}]")
    print(f"    入参: {params}")
    print(f"    出参: {result}")


class TestMeta:

    def test_get_pages(self, db):
        """A1: 查所有页面"""
        meta.DB_PATH = db
        # 入参：无（默认 app=示例App）
        meta.cmd_get_pages(APP)
        # 验证
        conn = sqlite3.connect(db)
        conn.row_factory = sqlite3.Row
        rows = conn.execute(
            "SELECT page_id, l1_name, l2_explore_status FROM meta_page WHERE app_id=? ORDER BY page_id",
            (APP)
        ).fetchall()
        conn.close()
        pages = [dict(r) for r in rows]
        p("get_pages", f"app={APP}", pages)
        assert len(rows) == 8, f"示例App应有 8 个页面, 实得 {len(rows)}"
        ids = [r["page_id"] for r in rows]
        assert "home_recommend" in ids
        assert "drama_play" in ids

    def test_add_page(self, db):
        """A2: 新增页面"""
        meta.DB_PATH = db
        new_page = {"id": "search_page", "app_id": "示例App", "name": "搜索页", "path": "/search", "desc": "搜索剧集"}
        params = json.dumps(new_page, ensure_ascii=False)
        meta.cmd_add_page(params)
        # 验证
        conn = sqlite3.connect(db)
        conn.row_factory = sqlite3.Row
        row = conn.execute(
            "SELECT page_id, l1_name, l1_description FROM meta_page WHERE page_id='search_page'"
        ).fetchone()
        conn.close()
        result = dict(row) if row else {}
        p("add_page", params, result)
        assert row is not None
        assert row["l1_name"] == "搜索页"
        assert row["l1_description"] == "搜索剧集"
        # 验证 nav_map 自动更新
        conn = sqlite3.connect(db)
        app_nav = conn.execute("SELECT l1_nav_map FROM meta_app WHERE app_id=?", (APP,)).fetchone()
        conn.close()
        assert app_nav is not None
        nav_text = app_nav[0] or ""
        # 页面写入 meta_page，nav_map 再生（nav_map 列出该 app 下全部页面，格式 [PAGE:<id>|<status>]）
        assert "[PAGE:home_recommend|" in nav_text, f"nav_map 应包含已有页面: {nav_text[:200]}"
        p("add_page nav_map 更新", "search_page", "填入: page已写入, nav_map包含[PAGE:home_recommend]")

    def test_add_fun(self, db):
        """A3: 新增操作"""
        meta.DB_PATH = db
        new_fun = {"name": "搜索剧集", "action": "click(id('search_btn'))", "probe": "textContains('搜索').exists()"}
        meta.cmd_add_fun("home_recommend", json.dumps(new_fun, ensure_ascii=False))
        # 验证
        conn = sqlite3.connect(db)
        conn.row_factory = sqlite3.Row
        rows = conn.execute(
            "SELECT fun_id, l1_name, fun_type, l2_action FROM meta_fun WHERE page_id='home_recommend'"
        ).fetchall()
        conn.close()
        funs = [dict(r) for r in rows]
        p("add_fun", f"page_id=home_recommend, fun={new_fun}", funs)
        assert len(funs) >= 3  # 2 个初始 + 1 新增
        names = [r["l1_name"] for r in rows]
        assert "搜索剧集" in names
        # 验证 nav_map 自动更新
        conn = sqlite3.connect(db)
        nav = conn.execute("SELECT l1_nav_map FROM meta_app WHERE app_id=?", (APP,)).fetchone()
        conn.close()
        assert "[FUN:" in (nav[0] or ""), "nav_map 应含 fun 引用"

    def test_regenerate_nav_map(self, db):
        """A4: 手动触发 nav_map 再生成"""
        meta.DB_PATH = db
        # 先加一个 page 和对应的 fun
        conn = sqlite3.connect(db)
        cur = conn.cursor()
        cur.execute("INSERT OR REPLACE INTO meta_page (page_id, app_id, l1_name) VALUES ('mine_page', ?, '我的隐藏页')", (APP,))
        cur.execute("INSERT OR REPLACE INTO meta_page (page_id, app_id, l1_name) VALUES ('content_page', ?, '内容页')", (APP,))
        cur.execute("INSERT INTO meta_fun (page_id, app_id, l1_name, fun_type, l2_target_page) VALUES ('content_page', '示例App', '点我的Tab', 'navigation', 'mine_page')")
        conn.commit()
        conn.close()
        # 触发再生成
        meta._regenerate_nav_map(APP)
        # 验证
        conn = sqlite3.connect(db)
        nav = conn.execute("SELECT l1_nav_map FROM meta_app WHERE app_id=?", (APP,)).fetchone()
        page_fun = conn.execute("SELECT l1_funs_desc FROM meta_page WHERE page_id='content_page'").fetchone()
        conn.close()
        nav_text = nav[0] or ""
        fun_text = page_fun[0] or ""
        p("regenerate_nav_map", f"app={APP}", nav_text)
        p("  l1_funs_desc(content_page)", "", fun_text)
        # content_page 未映射到底部Tab，不出现在 nav_map 主视图
        # 但已写入 meta_page.l1_funs_desc
        assert fun_text, "l1_function 应有内容"
        assert "[FUN:4]" in fun_text, f"l1_function 应包含新增 fun: {fun_text}"
        # nav_map 中的已有页使用 [PAGE:<id>|<status>] / [FUN:<id>] 前缀
        assert "[PAGE:home_recommend|" in nav_text
        assert "[PAGE:content_page|" in nav_text
        assert "[FUN:4]" in nav_text

    def test_get_explore_status(self, db):
        """A5: 探索状态"""
        meta.DB_PATH = db
        conn = sqlite3.connect(db)
        cur = conn.cursor()
        # 设一个页面为 pending（未完整探索）
        cur.execute("UPDATE meta_page SET l2_explore_status='discovered' WHERE page_id='reading'")
        conn.commit()
        conn.close()
        meta.cmd_get_explore_status(APP)
        # 验证
        conn = sqlite3.connect(db)
        conn.row_factory = sqlite3.Row
        rows = conn.execute(
            "SELECT page_id, l1_name, l2_explore_status, (SELECT count(*) FROM meta_fun WHERE page_id=meta_page.page_id) as fun_count FROM meta_page WHERE app_id=?",
            (APP)
        ).fetchall()
        conn.close()
        result = {r["page_id"]: dict(r) for r in rows}
        statuses = {k: v["l2_explore_status"] for k, v in result.items()}
        p("get_explore_status", f"app={APP}", statuses)
        assert result["reading"]["l2_explore_status"] == "discovered"
        assert result.get("home_recommend", {}).get("fun_count", 0) >= 2

    def test_get_nav_map(self, db):
        """A6: 读取导航图"""
        meta.DB_PATH = db
        # 先确保有 nav_map
        meta._regenerate_nav_map(APP)
        meta.cmd_get_nav_map(APP)
        # 验证
        conn = sqlite3.connect(db)
        nav = conn.execute("SELECT l1_nav_map FROM meta_app WHERE app_id=?", (APP,)).fetchone()
        conn.close()
        nav_text = nav[0] or ""
        p("get_nav_map", f"app={APP}", nav_text[:300])
        assert nav_text.startswith("示例App"), "nav_map 应以 App 名开头"
        assert "[PAGE:" in nav_text

    def test_changelog(self, db):
        """A7: 变更记录"""
        meta.DB_PATH = db
        # 审计日志默认关闭（PHONEFLOW_CHANGELOG!=1 时不写库），测试中显式开启以验证写入
        os.environ["PHONEFLOW_CHANGELOG"] = "1"
        # 执行一个 add 操作触发 changelog（add-page 需显式传 app_id）
        new_page = {"id": "test_changelog_page", "app_id": "示例App", "name": "测试页"}
        meta.cmd_add_page(json.dumps(new_page, ensure_ascii=False))
        meta.cmd_changelog(APP, "10")
        # 验证 DB
        conn = sqlite3.connect(db)
        conn.row_factory = sqlite3.Row
        rows = conn.execute(
            "SELECT id, layer, action, target_id FROM meta_changelog WHERE app=? ORDER BY id DESC LIMIT 1",
            (APP)
        ).fetchall()
        conn.close()
        logs = [dict(r) for r in rows]
        p("changelog", f"app={APP}, limit=10", logs)
        assert len(logs) >= 1
        assert logs[0]["action"] == "add_page"
        assert logs[0]["target_id"] == "test_changelog_page"

    def test_get_funs(self, db):
        """查页面操作"""
        meta.DB_PATH = db
        meta.cmd_get_funs("home_recommend")
        conn = sqlite3.connect(db)
        conn.row_factory = sqlite3.Row
        rows = conn.execute(
            "SELECT fun_id, l1_name, fun_type FROM meta_fun WHERE page_id='home_recommend'"
        ).fetchall()
        conn.close()
        funs = [dict(r) for r in rows]
        p("get_funs", "page_id=home_recommend", funs)
        assert len(funs) >= 2
