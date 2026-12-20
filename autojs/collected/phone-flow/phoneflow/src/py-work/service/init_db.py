# -*- coding: utf-8 -*-
"""PhoneFlow 数据库初始化 — 创建 17 张业务表（生产首次运行 / 空库建表）
用法: python3 src/service/init_db.py [db_path]
默认 db_path: data/phoneflow.db（由 PHONEFLOW_DB_PATH 或项目根 data/ 决定）
"""
import os, sys, sqlite3, time
from pathlib import Path

BASE = Path(__file__).resolve().parent.parent.parent

# 保证 `service` / `domain` 等包可导入（直接运行 python3 src/py-work/service/init_db.py 时也生效）
_PYW = Path(__file__).resolve().parent.parent  # src/py-work
if str(_PYW) not in sys.path:
    sys.path.insert(0, str(_PYW))

# ── DDL: 17 张业务表 ──
_DDL = """
CREATE TABLE IF NOT EXISTS device_action (
    action_id TEXT PRIMARY KEY,
    device_id TEXT NOT NULL,
    gate_id TEXT,
    action_type TEXT NOT NULL,
    command TEXT,
    script TEXT,
    name TEXT,
    status TEXT DEFAULT 'queued',
    params TEXT DEFAULT '{}',
    request TEXT,
    response TEXT,
    error TEXT,
    owner_id TEXT,
    mode TEXT DEFAULT 'sync',
    priority INTEGER DEFAULT 0,
    created_at TEXT DEFAULT (datetime('now','localtime')),
    started_at TEXT,
    finished_at TEXT
);
CREATE TABLE IF NOT EXISTS device_action_gate (
    gate_id TEXT PRIMARY KEY,
    device_id TEXT NOT NULL,
    scene_type TEXT,
    owner_id TEXT,
    task_name TEXT,
    status TEXT DEFAULT 'locked',
    locked_at TEXT DEFAULT (datetime('now','localtime')),
    unlocked_at TEXT,
    expires_at TEXT,
    created_at TEXT DEFAULT (datetime('now','localtime'))
);
CREATE TABLE IF NOT EXISTS device_info (
    id TEXT PRIMARY KEY,
    state TEXT DEFAULT 'offline',
    device_id TEXT,
    category TEXT,
    current_task_id TEXT,
    current_task_type TEXT,
    started_at TEXT,
    updated_at TEXT,
    last_active TEXT,
    error TEXT,
    occupied_by TEXT,
    locked_at TEXT,
    priority INTEGER DEFAULT 0
  );
CREATE TABLE IF NOT EXISTS device_logs (
            id INTEGER PRIMARY KEY AUTOINCREMENT,
            device_id TEXT NOT NULL,
            log_ts TEXT NOT NULL,
            log_text TEXT,
            log_type TEXT DEFAULT 'log',
            task_name TEXT,
            task_step TEXT,
            script_id TEXT
        , action_id TEXT);
CREATE TABLE IF NOT EXISTS job (
            id INTEGER PRIMARY KEY AUTOINCREMENT,
            name TEXT NOT NULL,
            type TEXT NOT NULL,
            enabled INTEGER DEFAULT 1,
            cron TEXT,
            interval_sec INTEGER,
            action_type TEXT,
            action_value TEXT,
            params TEXT DEFAULT '{}',
            created_at TEXT DEFAULT (datetime('now','localtime')),
            updated_at TEXT DEFAULT (datetime('now','localtime'))
        );
CREATE TABLE IF NOT EXISTS job_device_log (
        id                  INTEGER PRIMARY KEY AUTOINCREMENT,
        job_run_log_id      INTEGER NOT NULL,
        device_id           TEXT NOT NULL,
        status              TEXT DEFAULT 'pending',
        current_action_id   TEXT,
        history_action_ids  TEXT DEFAULT '[]',
        retry_count         INTEGER DEFAULT 0,
        max_retries         INTEGER DEFAULT 3,
        last_error          TEXT,
        lock_owner          TEXT,
        created_at          TEXT,
        updated_at          TEXT
    , result TEXT DEFAULT '');
CREATE TABLE IF NOT EXISTS job_publish_log (
            id INTEGER PRIMARY KEY AUTOINCREMENT,
            job_id INTEGER,
            script_name TEXT NOT NULL,
            app TEXT NOT NULL,
            from_version TEXT,
            to_version TEXT,
            created_at TEXT DEFAULT (datetime('now','localtime')),
            FOREIGN KEY (job_id) REFERENCES job(id)
        );
CREATE TABLE IF NOT EXISTS job_run_log (
            id INTEGER PRIMARY KEY AUTOINCREMENT,
            job_id INTEGER NOT NULL,
            session_id TEXT,
            started_at TEXT NOT NULL,
            finished_at TEXT,
            status TEXT,
            output TEXT,
            error TEXT,
            next_scheduled_at TEXT, group_name TEXT,
            FOREIGN KEY (job_id) REFERENCES job(id)
        );
CREATE TABLE IF NOT EXISTS meta_app (
    app_id TEXT PRIMARY KEY,
    l1_name TEXT NOT NULL,
    l1_description TEXT,
    l2_package TEXT,
    l2_default_page_id TEXT,
    l1_nav_map TEXT,
        created_at TEXT DEFAULT (datetime('now','localtime')),
    updated_at TEXT DEFAULT (datetime('now','localtime'))
, l2_app_probe TEXT DEFAULT NULL, l2_explore_status TEXT DEFAULT 'created', l1_profile TEXT DEFAULT NULL);
CREATE TABLE IF NOT EXISTS meta_changelog (id INTEGER PRIMARY KEY AUTOINCREMENT,app TEXT,layer TEXT,action TEXT,target_id TEXT,detail TEXT DEFAULT '{}',session_id TEXT,created_at TEXT DEFAULT (datetime('now','localtime')));
CREATE TABLE IF NOT EXISTS meta_element (
        element_id TEXT PRIMARY KEY,
        page_id TEXT NOT NULL,
        text TEXT DEFAULT '',
        bounds TEXT DEFAULT '',
        priority TEXT DEFAULT '',
        type TEXT DEFAULT '',
        path TEXT DEFAULT '',
        created_at TEXT DEFAULT (datetime('now','localtime')), resource_id TEXT DEFAULT '',
        FOREIGN KEY (page_id) REFERENCES meta_page(page_id)
    );
CREATE TABLE IF NOT EXISTS meta_fun (
    fun_id INTEGER PRIMARY KEY AUTOINCREMENT,
    page_id TEXT,
    l1_name TEXT,
    l1_description TEXT,
    fun_type TEXT DEFAULT 'operation',
    l2_action TEXT,
    l2_speed_time INTEGER DEFAULT 3,
        l2_target_page TEXT,
    l2_steps TEXT DEFAULT '[]',
    l2_params TEXT DEFAULT '[]',
    l2_return_schema TEXT,
    l2_explore_status TEXT DEFAULT 'discovered',
    l2_test_status TEXT DEFAULT 'untested',  -- ⚠️ 废弃(2026-08-28 治理): 全系统统一用 l2_explore_status; 本字段命令层零读写, 保留兼容不迁移
    l2_last_verified_at TEXT,
    popup_close_id INTEGER,
    app_id TEXT,
    created_at TEXT DEFAULT (datetime('now','localtime')),
    updated_at TEXT DEFAULT (datetime('now','localtime'))
);
CREATE TABLE IF NOT EXISTS meta_page (
    page_id TEXT PRIMARY KEY,
    app_id TEXT NOT NULL,
    l1_name TEXT NOT NULL,
        l1_description TEXT,
    l1_funs_desc TEXT,
    l2_explore_status TEXT DEFAULT 'discovered',
    l2_probe TEXT,
        l2_ui_elements TEXT DEFAULT '[]',
    l2_page_popups TEXT DEFAULT '[]',
    l2_sample_dir TEXT,
    created_at TEXT DEFAULT (datetime('now','localtime')),
    updated_at TEXT DEFAULT (datetime('now','localtime'))
);
CREATE TABLE IF NOT EXISTS meta_popup (
    popup_id       INTEGER PRIMARY KEY AUTOINCREMENT,
    app_id         TEXT NOT NULL REFERENCES meta_app(app_id),     -- 所属App
    name           TEXT NOT NULL,                                 -- 业务名
    scope_type     TEXT NOT NULL CHECK(scope_type IN ('app','page')),
                                                                -- app=全局弹窗  page=仅该页面
    page_id        TEXT REFERENCES meta_page(page_id),            -- scope_type=page时关联
    trigger_type   TEXT NOT NULL CHECK(trigger_type IN ('auto','fun')),
                                                                -- auto=自动弹出  fun=操作后触发
    trigger_fun_id INTEGER REFERENCES meta_fun(fun_id),          -- trigger_type=fun时关联
    probe  TEXT NOT NULL,                                 -- 检测探针JS, 关闭验证取反
    description    TEXT,                                          -- 弹窗内容描述
    created_at     TEXT DEFAULT (datetime('now','localtime')),
    updated_at     TEXT DEFAULT (datetime('now','localtime'))
);
CREATE TABLE IF NOT EXISTS experience (
    exp_id INTEGER PRIMARY KEY AUTOINCREMENT,
    category TEXT NOT NULL DEFAULT '经验',     -- 分类: 问题/操作经验/业务经验
    content TEXT NOT NULL,                     -- 经验内容
    scene TEXT DEFAULT '',                     -- 适用场景（触发条件）
    app_id TEXT DEFAULT '',                    -- 相关app（可选）
    source TEXT DEFAULT '',                    -- 来源（探索/执行/手动）
    created_at TEXT DEFAULT (datetime('now','localtime')),
    updated_at TEXT DEFAULT (datetime('now','localtime'))
);
CREATE TABLE IF NOT EXISTS script_info (
            id INTEGER PRIMARY KEY AUTOINCREMENT,
            name TEXT NOT NULL,
            app TEXT NOT NULL,
            type TEXT NOT NULL,
            version TEXT DEFAULT '1.0',
            description TEXT DEFAULT '',
            file_path TEXT NOT NULL,
            doc_path TEXT,
            params_schema TEXT DEFAULT '{}',
            tags TEXT DEFAULT '[]',
            created_at TEXT DEFAULT (datetime('now','localtime')),
            updated_at TEXT DEFAULT (datetime('now','localtime')),
            UNIQUE(name, app)
        );
CREATE TABLE IF NOT EXISTS script_version (
            id INTEGER PRIMARY KEY AUTOINCREMENT,
            script_id INTEGER NOT NULL,
            version TEXT NOT NULL,
            changelog TEXT DEFAULT '',
            created_at TEXT DEFAULT (datetime('now','localtime')),
            FOREIGN KEY (script_id) REFERENCES script_info(id)
        );
CREATE TABLE IF NOT EXISTS session_mission (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    session_id TEXT,
    mission_type TEXT,
    goal TEXT,
    status TEXT DEFAULT 'analyzing',
    created_at TEXT DEFAULT (datetime('now','localtime')),
    updated_at TEXT DEFAULT (datetime('now','localtime'))
);
CREATE TABLE IF NOT EXISTS "session_plan_step" (
        id INTEGER PRIMARY KEY AUTOINCREMENT,
        session_id TEXT,
        mission_id INTEGER,
        step_index INTEGER,
        description TEXT,
        status TEXT DEFAULT 'planned',
        created_at TEXT,
        updated_at TEXT
    , type TEXT DEFAULT '', target_page TEXT DEFAULT '', deps TEXT DEFAULT '[]'
    , unit TEXT DEFAULT '', result TEXT DEFAULT '', reason TEXT DEFAULT ''
    , needed_page TEXT DEFAULT '', deposit TEXT DEFAULT ''
    , plan_round INTEGER DEFAULT 0);
CREATE TABLE IF NOT EXISTS "session_record" (
        session_id TEXT PRIMARY KEY,
        device_id TEXT,
        status TEXT DEFAULT 'idle',
        created_at TEXT,
        updated_at TEXT
    , mission_mode TEXT DEFAULT '', goal TEXT DEFAULT '', uid TEXT DEFAULT '');
CREATE TABLE IF NOT EXISTS session_step_action (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    step_id INTEGER,
    action_index INTEGER DEFAULT 0,
    phase TEXT,
    description TEXT,
    fun_id INTEGER,
    action_id TEXT,
    cycle_index INTEGER DEFAULT 0,
    status TEXT DEFAULT 'pending',
    content TEXT DEFAULT '{}',
    created_at TEXT DEFAULT (datetime('now','localtime')),
    finished_at TEXT
, action TEXT DEFAULT '', type TEXT DEFAULT '', target TEXT DEFAULT '');

CREATE TABLE IF NOT EXISTS issue (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    app_id TEXT DEFAULT '',
    step_id INTEGER,
    session_id TEXT,
    issue_type TEXT DEFAULT '',
    problem TEXT,
    layer TEXT DEFAULT '',
    ref TEXT DEFAULT '',
    tried TEXT,
    conclusion TEXT,
    impact TEXT DEFAULT '',
    suggestion TEXT DEFAULT '',
    doc_ref TEXT DEFAULT '',
    status TEXT DEFAULT 'open',
    created_at TEXT DEFAULT (datetime('now','localtime')),
    updated_at TEXT DEFAULT (datetime('now','localtime'))
);
CREATE TABLE IF NOT EXISTS users (
    id            INTEGER PRIMARY KEY AUTOINCREMENT,
    username      TEXT NOT NULL UNIQUE,
    password_hash TEXT NOT NULL,
    created_at    TEXT NOT NULL,
    updated_at    TEXT NOT NULL
);
"""

def _migrate(conn):
    """幂等补列迁移：已存在的库补新增列（CREATE TABLE IF NOT EXISTS 只对新库生效，老库需 ALTER）"""
    _cols = {
        "meta_fun": ["l2_params TEXT DEFAULT '[]'"],
        "meta_app": ["l2_explore_status TEXT DEFAULT 'created'", "l1_profile TEXT DEFAULT NULL"],
        "issue": ["app_id TEXT DEFAULT ''", "layer TEXT DEFAULT ''", "ref TEXT DEFAULT ''", "impact TEXT DEFAULT ''", "suggestion TEXT DEFAULT ''"],
        "session_mission": ["device_id TEXT DEFAULT ''", "app_id TEXT DEFAULT ''", "mode TEXT DEFAULT ''",
                            "report TEXT DEFAULT '{}'", "error TEXT DEFAULT ''"],
        "session_record": ["uid TEXT DEFAULT ''"],
        "session_plan_step": ["unit TEXT DEFAULT ''", "result TEXT DEFAULT ''", "reason TEXT DEFAULT ''",
                              "needed_page TEXT DEFAULT ''", "deposit TEXT DEFAULT ''",
                              "plan_round INTEGER DEFAULT 0"],
    }
    for _t, _adds in _cols.items():
        try:
            _exist = [r[1] for r in conn.execute(f"PRAGMA table_info({_t})").fetchall()]
            for _col_def in _adds:
                _col_name = _col_def.split()[0]
                if _col_name not in _exist:
                    conn.execute(f"ALTER TABLE {_t} ADD COLUMN {_col_def}")
                    print(f"[init_db] 迁移: {_t} 补列 {_col_name}")
        except Exception as _e:
            print(f"[init_db] 迁移警告 {_t}: {_e}")

def _seed_admin(conn):
    """首次启动 seed 初始账号（权限系统）：
    默认 admin/admin（可通过 PHONEFLOW_ADMIN_PASSWORD 覆盖，生产请修改）。
    """
    n = conn.execute("SELECT COUNT(*) FROM users").fetchone()[0]
    if n > 0:
        return
    try:
        from werkzeug.security import generate_password_hash
    except ImportError:
        print("[init_db] werkzeug 不可用，跳过初始账号创建")
        return
    username = os.environ.get("PHONEFLOW_ADMIN_USER", "admin").strip() or "admin"
    pwd = os.environ.get("PHONEFLOW_ADMIN_PASSWORD") or "admin"
    now = time.strftime("%Y-%m-%dT%H:%M:%SZ")
    conn.execute("INSERT INTO users(username,password_hash,created_at,updated_at) VALUES(?,?,?,?)",
                 (username, generate_password_hash(pwd), now, now))
    conn.commit()
    print(f"[init_db] 已创建初始账号: {username}（默认密码 admin，请登录后修改）")
    # 同步写 service.log（daemonize 后 stdout 不可见，日志可查）
    try:
        from service import log as svc_log
        svc_log.warn("INIT", f"初始账号: {username} | 默认密码: admin | 请登录后修改")
    except Exception:
        pass


def init_db(db_path):
    db_path = str(db_path)
    os.makedirs(os.path.dirname(db_path), exist_ok=True)
    conn = sqlite3.connect(db_path)
    conn.row_factory = sqlite3.Row
    try:
        conn.executescript(_DDL)
        _migrate(conn)
        _seed_admin(conn)
        # 样例 App 元信息（高德地图）— 幂等写入
        try:
            from service.sample_seed import seed_sample_app
            seeded = seed_sample_app(conn)
            if seeded:
                print("[init_db] 已写入样例 App 元信息: 高德地图（可删除）")
        except Exception as e:
            print(f"[init_db] 样例写入跳过: {e}")
        conn.commit()
        # 验证
        tables = [r[0] for r in conn.execute(
            "SELECT name FROM sqlite_master WHERE type='table' ORDER BY name")]
        print(f"[init_db] 建表完成: {len(tables)} 张表")
        print(f"[init_db] 表: {tables}")
    finally:
        conn.close()

if __name__ == "__main__":
    if len(sys.argv) > 1:
        _path = sys.argv[1]
    else:
        _env = os.environ.get("PHONEFLOW_DB_PATH", "")
        _path = _env or str(BASE / "data" / "phoneflow.db")
    init_db(_path)
