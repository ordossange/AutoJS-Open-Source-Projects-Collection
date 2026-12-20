"""pytest 共享配置 — 临时数据库 + 测试数据"""

import pytest, sqlite3, os, json, tempfile


def init_test_db(db_path):
    """创建完整的新表结构，插入测试数据"""
    conn = sqlite3.connect(db_path)
    cur = conn.cursor()

    # ── DDL: 17张表 ──

    # meta-info-manager
    cur.executescript("""
        CREATE TABLE IF NOT EXISTS meta_app (
            app_id TEXT PRIMARY KEY, l1_name TEXT, l1_description TEXT,
            l2_package TEXT,
            l2_default_page_id TEXT,
            l1_nav_map TEXT,
            l2_app_probe TEXT,
            l2_explore_status TEXT DEFAULT 'created',
            l1_profile TEXT,
            created_at TEXT DEFAULT (datetime('now','localtime')),
            updated_at TEXT DEFAULT (datetime('now','localtime'))
        );
        CREATE TABLE IF NOT EXISTS meta_page (
            page_id TEXT, app_id TEXT,
            l1_name TEXT, l1_description TEXT, l1_funs_desc TEXT,
            l2_explore_status TEXT DEFAULT 'discovered',
            l2_ui_elements TEXT DEFAULT '[]',
            l2_page_popups TEXT DEFAULT '[]',
            l2_sample_dir TEXT,
            created_at TEXT DEFAULT (datetime('now','localtime')),
            updated_at TEXT DEFAULT (datetime('now','localtime')),
            PRIMARY KEY (page_id, app_id)
        );
        CREATE TABLE IF NOT EXISTS meta_fun (
            fun_id INTEGER PRIMARY KEY AUTOINCREMENT,
            page_id TEXT, app_id TEXT, l1_name TEXT, l1_description TEXT,
            fun_type TEXT DEFAULT 'operation',
            l2_action TEXT,
            l2_speed_time INTEGER DEFAULT 3,
            l2_target_page TEXT,
            l2_steps TEXT DEFAULT '[]',
            l2_params TEXT DEFAULT '[]',
            l2_return_schema TEXT,
            l2_explore_status TEXT DEFAULT 'discovered',
            l2_test_status TEXT DEFAULT 'untested',
            l2_last_verified_at TEXT,
            popup_close_id INTEGER,
            created_at TEXT DEFAULT (datetime('now','localtime')),
            updated_at TEXT DEFAULT (datetime('now','localtime'))
        );

        CREATE TABLE IF NOT EXISTS meta_popup (
            popup_id INTEGER PRIMARY KEY AUTOINCREMENT,
            app_id TEXT NOT NULL, name TEXT NOT NULL,
            scope_type TEXT NOT NULL DEFAULT 'app',
            page_id TEXT, trigger_type TEXT NOT NULL DEFAULT 'auto',
            trigger_fun_id INTEGER, probe TEXT NOT NULL,
            description TEXT,
            created_at TEXT DEFAULT (datetime('now','localtime')),
            updated_at TEXT DEFAULT (datetime('now','localtime'))
        );
        CREATE TABLE IF NOT EXISTS meta_element (
            element_id TEXT PRIMARY KEY,
            page_id TEXT NOT NULL,
            text TEXT DEFAULT '', bounds TEXT DEFAULT '',
            priority TEXT DEFAULT '', type TEXT DEFAULT '',
            path TEXT DEFAULT '', resource_id TEXT DEFAULT '',
            created_at TEXT DEFAULT (datetime('now','localtime'))
        );
        CREATE TABLE IF NOT EXISTS meta_changelog (
            id INTEGER PRIMARY KEY AUTOINCREMENT,
            app TEXT, layer TEXT, action TEXT,
            target_id TEXT, detail TEXT DEFAULT '{}',
            session_id TEXT,
            created_at TEXT DEFAULT (datetime('now','localtime'))
        );

        -- device-action-manager
        CREATE TABLE IF NOT EXISTS device_action (
            action_id TEXT PRIMARY KEY, device_id TEXT, gate_id TEXT,
            action_type TEXT, command TEXT,
            script TEXT DEFAULT '', name TEXT,
            status TEXT DEFAULT 'queued',
            params TEXT DEFAULT '{}',
            request TEXT, response TEXT, error TEXT DEFAULT '',
            owner_id TEXT DEFAULT '', mode TEXT DEFAULT 'sync',
            priority INTEGER DEFAULT 0,
            created_at TEXT, started_at TEXT, finished_at TEXT
        );
        CREATE TABLE IF NOT EXISTS device_action_gate (
            gate_id TEXT PRIMARY KEY, device_id TEXT,
            scene_type TEXT, owner_id TEXT,
            task_name TEXT DEFAULT '',
            status TEXT DEFAULT 'locked',
            locked_at TEXT, unlocked_at TEXT, expires_at TEXT
        );

        -- device-manager
        CREATE TABLE IF NOT EXISTS device_info (
            device_id TEXT PRIMARY KEY, state TEXT DEFAULT 'offline',
            name TEXT, category TEXT,
            current_task_id TEXT, current_task_type TEXT,
            started_at TEXT, updated_at TEXT,
            last_active TEXT, error TEXT,
            occupied_by TEXT, locked_at TEXT, priority INTEGER DEFAULT 0
        );
        CREATE TABLE IF NOT EXISTS device_logs (
            id INTEGER PRIMARY KEY AUTOINCREMENT,
            device_id TEXT, log_ts TEXT, log_text TEXT,
            log_type TEXT, action_id TEXT
        );

        -- session-manager
        CREATE TABLE IF NOT EXISTS session_record (
            session_id TEXT PRIMARY KEY, device_id TEXT,
            status TEXT DEFAULT 'idle',
            created_at TEXT, updated_at TEXT,
            mission_mode TEXT DEFAULT '', goal TEXT DEFAULT '', uid TEXT DEFAULT ''
        );
        CREATE TABLE IF NOT EXISTS session_mission (
            id INTEGER PRIMARY KEY AUTOINCREMENT,
            session_id TEXT, mission_type TEXT,
            goal TEXT DEFAULT '', status TEXT DEFAULT 'idle',
            device_id TEXT DEFAULT '', app_id TEXT DEFAULT '',
            mode TEXT DEFAULT '', report TEXT DEFAULT '{}', error TEXT DEFAULT '',
            created_at TEXT, updated_at TEXT
        );
        CREATE TABLE IF NOT EXISTS session_plan_step (
            id INTEGER PRIMARY KEY AUTOINCREMENT,
            session_id TEXT, mission_id INTEGER,
            step_index INTEGER, description TEXT,
            type TEXT DEFAULT 'milestone',
            target_page TEXT DEFAULT '',
            deps TEXT DEFAULT '[]',
            unit TEXT DEFAULT '', result TEXT DEFAULT '', reason TEXT DEFAULT '',
            needed_page TEXT DEFAULT '', deposit TEXT DEFAULT '',
            plan_round INTEGER DEFAULT 0,
            status TEXT DEFAULT 'planned',
            created_at TEXT, updated_at TEXT
        );
        CREATE TABLE IF NOT EXISTS session_step_action (
            id INTEGER PRIMARY KEY AUTOINCREMENT,
            step_id INTEGER, cycle_index INTEGER DEFAULT 0,
            phase TEXT, description TEXT,
            fun_id INTEGER, action_id TEXT,
            content TEXT DEFAULT '{}',
            created_at TEXT DEFAULT (datetime('now','localtime'))
        );
        CREATE TABLE IF NOT EXISTS issue (
            id INTEGER PRIMARY KEY AUTOINCREMENT,
            app_id TEXT DEFAULT '', step_id INTEGER, session_id TEXT,
            issue_type TEXT DEFAULT '', problem TEXT, layer TEXT DEFAULT '',
            ref TEXT DEFAULT '', tried TEXT, conclusion TEXT, impact TEXT DEFAULT '',
            suggestion TEXT DEFAULT '', doc_ref TEXT DEFAULT '', status TEXT DEFAULT 'open',
            created_at TEXT DEFAULT (datetime('now','localtime')),
            updated_at TEXT DEFAULT (datetime('now','localtime'))
        );

        -- job-manager
        CREATE TABLE IF NOT EXISTS job (
            id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT,
            type TEXT, enabled INTEGER DEFAULT 1,
            cron TEXT, interval_sec INTEGER,
            action_type TEXT, action_value TEXT,
            params TEXT DEFAULT '{}',
            created_at TEXT, updated_at TEXT
        );
        CREATE TABLE IF NOT EXISTS job_run_log (
            id INTEGER PRIMARY KEY AUTOINCREMENT,
            job_id INTEGER, session_id TEXT,
            started_at TEXT, finished_at TEXT,
            status TEXT, output TEXT, error TEXT,
            next_scheduled_at TEXT
        );
        CREATE TABLE IF NOT EXISTS job_publish_log (
            id INTEGER PRIMARY KEY AUTOINCREMENT,
            job_id INTEGER, app TEXT, name TEXT, version TEXT,
            created_at TEXT
        );

        -- script-manager
        CREATE TABLE IF NOT EXISTS script_info (
            id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT, app TEXT,
            type TEXT, file_path TEXT, version TEXT DEFAULT '1.0',
            description TEXT, created_at TEXT, updated_at TEXT
        );
        CREATE TABLE IF NOT EXISTS script_version (
            id INTEGER PRIMARY KEY AUTOINCREMENT,
            script_id INTEGER, version TEXT, file_path TEXT,
            created_at TEXT
        );
    """)

    # ── 测试数据: 示例App ──
    cur.execute("""
        INSERT OR REPLACE INTO meta_app (app_id, l1_name, l1_description, l2_package)
        VALUES ('示例App', '示例App', '打开示例App浏览内容', 'com.example.app')
    """)

    pages = [
        ('home_recommend', '\u9996\u9875-\u63a8\u8350\u9875'),
        ('novel_list', '\u5c0f\u8bf4\u9875\u9762'),
        ('drama_detail', '\u5267\u96c6\u8be6\u60c5\u9875'),
        ('reading', '\u9605\u8bfb\u9875'),
        ('content_page', '内容页'),
        ('mine_page', '\u6211\u7684\u9875\u9762'),
        ('drama_play', '\u5168\u5c4f\u64ad\u653e\u9875'),
        ('detail_page', '详情页'),
    ]
    for pid, name in pages:
        cur.execute("INSERT OR REPLACE INTO meta_page (page_id, app_id, l1_name, l2_explore_status) VALUES (?, '示例App', ?, 'verified')", (pid, name))

    funs = [
        ('home_recommend', '\u5207\u5230\u63a8\u8350\u699c', 'operation'),
        ('home_recommend', '\u70b9\u6211\u7684\u9875\u9762', 'operation'),
        ('content_page', '点我的Tab', 'navigation'),
    ]
    for pid, name, ftype in funs:
        cur.execute("INSERT INTO meta_fun (page_id, l1_name, fun_type) VALUES (?, ?, ?)", (pid, name, ftype))

    # ── 测试数据: 设备test0 ──
    cur.execute("""
        INSERT OR REPLACE INTO device_info (device_id, state, name)
        VALUES ('test0', 'online', 'test5')
    """)

    # ── 测试数据: session ──
    cur.execute("INSERT OR REPLACE INTO session_record (session_id, device_id, status, created_at, updated_at) VALUES (?, 'test0', 'idle', datetime('now','localtime'), datetime('now','localtime'))", ("test_sid_001",))

    conn.commit()
    conn.close()


@pytest.fixture
def db():
    """每个测试函数一个独立临时数据库"""
    tmp = tempfile.NamedTemporaryFile(suffix=".db", delete=False)
    tmp.close()
    init_test_db(tmp.name)
    yield tmp.name
    os.unlink(tmp.name)


@pytest.fixture
def conn(db):
    """DB 连接（带 row_factory）"""
    c = sqlite3.connect(db)
    c.row_factory = sqlite3.Row
    yield c
    c.close()
