"""infrastructure/db/auth_repo — 用户账号数据访问层（权限系统，2026-08-30 新增）

users 表：id / username(UNIQUE) / password_hash / created_at / updated_at。
密码只存哈希（werkzeug generate_password_hash），不存明文。
业务层（web/app.py auth 路由）直接调用。
"""

import time

from . import get_db, rows_to_dicts

_TABLE_DDL = """
CREATE TABLE IF NOT EXISTS users (
    id            INTEGER PRIMARY KEY AUTOINCREMENT,
    username      TEXT NOT NULL UNIQUE,
    password_hash TEXT NOT NULL,
    created_at    TEXT NOT NULL,
    updated_at    TEXT NOT NULL
);
"""


def ensure_table():
    """幂等建表（init_db 也会建；这里自愈，老库无需手工 migrate）"""
    conn = get_db()
    conn.execute(_TABLE_DDL)
    conn.commit()
    conn.close()


def _now() -> str:
    return time.strftime("%Y-%m-%dT%H:%M:%SZ")


def create_user(username: str, password_hash: str) -> int:
    """建用户 → user_id；用户名重复抛 ValueError"""
    ensure_table()
    conn = get_db()
    try:
        cur = conn.execute(
            "INSERT INTO users(username,password_hash,created_at,updated_at) VALUES(?,?,?,?)",
            (username, password_hash, _now(), _now()))
        uid = cur.lastrowid
        conn.commit()
        return uid
    except Exception as e:
        raise ValueError(f"用户名已存在: {username}") from e
    finally:
        conn.close()


def get_user_by_username(username: str) -> dict:
    """按用户名查用户（含 password_hash，仅登录校验用）"""
    ensure_table()
    conn = get_db()
    row = conn.execute("SELECT * FROM users WHERE username=?", (username,)).fetchone()
    conn.close()
    return dict(row) if row else None


def get_user(user_id: int) -> dict:
    """按 id 查用户（含 password_hash）"""
    ensure_table()
    conn = get_db()
    row = conn.execute("SELECT * FROM users WHERE id=?", (int(user_id),)).fetchone()
    conn.close()
    return dict(row) if row else None


def list_users() -> list:
    """用户列表（不含 password_hash）"""
    ensure_table()
    conn = get_db()
    rows = conn.execute(
        "SELECT id, username, created_at, updated_at FROM users ORDER BY id").fetchall()
    conn.close()
    return rows_to_dicts(rows)


def update_user_password(user_id: int, password_hash: str) -> bool:
    """重置密码 → 是否更新成功"""
    ensure_table()
    conn = get_db()
    cur = conn.execute(
        "UPDATE users SET password_hash=?, updated_at=? WHERE id=?",
        (password_hash, _now(), int(user_id)))
    conn.commit()
    ok = cur.rowcount > 0
    conn.close()
    return ok


def delete_user(user_id: int) -> bool:
    """删除用户 → 是否删除成功"""
    ensure_table()
    conn = get_db()
    cur = conn.execute("DELETE FROM users WHERE id=?", (int(user_id),))
    conn.commit()
    ok = cur.rowcount > 0
    conn.close()
    return ok


def count_users() -> int:
    """用户总数（首启 seed 判定用）"""
    ensure_table()
    conn = get_db()
    n = conn.execute("SELECT COUNT(*) FROM users").fetchone()[0]
    conn.close()
    return int(n)
