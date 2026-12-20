"""infrastructure/db — 领域数据访问统一 DB 连接

从 cmd_meta/cmd_session 抽取的通用连接逻辑（return 版，无 print）。
业务层（entities/repo）直接调用，不再经过 scripte 脚本。
"""

import os
import sqlite3

# 项目根（向上找 pyproject.toml）
def _find_project_root():
    _p = os.path.dirname(os.path.dirname(os.path.dirname(os.path.abspath(__file__))))  # src/
    for _ in range(6):
        if os.path.exists(os.path.join(_p, "pyproject.toml")):
            return _p
        _p = os.path.dirname(_p)
    return os.getcwd()


PROJECT_ROOT = _find_project_root()
DEFAULT_DB_PATH = os.path.join(PROJECT_ROOT, "data", "phoneflow.db")


def get_db():
    """SQLite 连接（对齐 cmd_meta._get_db: busy_timeout + Row factory）
    ⚠️ PHONEFLOW_DB_PATH 调用时读取（测试隔离：env 变化后连接不固化到模块导入时）"""
    db_path = os.environ.get("PHONEFLOW_DB_PATH") or DEFAULT_DB_PATH
    conn = sqlite3.connect(str(db_path), timeout=30)
    conn.execute("PRAGMA busy_timeout=30000")
    conn.row_factory = sqlite3.Row
    return conn


def rows_to_dicts(rows):
    """sqlite3.Row 列表 → dict 列表"""
    return [dict(r) for r in rows]
