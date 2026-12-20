"""权限系统测试（2026-08-30）：auth_repo CRUD + 密码哈希 + Flask 登录守卫链路"""

import os
import sys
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


from domain.infrastructure.db import auth_repo  # noqa: E402
from werkzeug.security import generate_password_hash, check_password_hash  # noqa: E402


def _mk_user(username="admin", password="secret123"):
    return auth_repo.create_user(username, generate_password_hash(password))


# ── 1. auth_repo CRUD ──

class TestAuthRepo:
    def test_create_and_get(self, db_env):
        uid = _mk_user()
        u = auth_repo.get_user(uid)
        assert u["username"] == "admin"
        assert check_password_hash(u["password_hash"], "secret123")
        assert auth_repo.get_user_by_username("admin")["id"] == uid
        assert auth_repo.get_user_by_username("nobody") is None

    def test_dup_username(self, db_env):
        _mk_user()
        with pytest.raises(ValueError):
            _mk_user()

    def test_list_excludes_hash(self, db_env):
        _mk_user()
        _mk_user("op", "op123456")
        users = auth_repo.list_users()
        assert [u["username"] for u in users] == ["admin", "op"]
        assert all("password_hash" not in u for u in users)

    def test_reset_password(self, db_env):
        uid = _mk_user()
        assert auth_repo.update_user_password(uid, generate_password_hash("newpass1"))
        u = auth_repo.get_user(uid)
        assert check_password_hash(u["password_hash"], "newpass1")
        assert auth_repo.update_user_password(9999, generate_password_hash("x")) is False

    def test_delete_and_count(self, db_env):
        uid = _mk_user()
        assert auth_repo.count_users() == 1
        assert auth_repo.delete_user(uid)
        assert auth_repo.count_users() == 0
        assert auth_repo.delete_user(uid) is False


# ── 2. Flask 登录守卫链路 ──

class TestAuthFlask:
    def test_login_guard_and_flow(self, db_env, monkeypatch):
        _mk_user("admin", "secret123")
        from web import app as webapp
        webapp.app.config["TESTING"] = True
        webapp.app.secret_key = "test-secret"
        client = webapp.app.test_client()

        # 未登录访问受保护 API → 401 + code 2003
        r = client.get("/api/devices")
        assert r.status_code == 401 and r.get_json()["code"] == 2003

        # 错误密码 → 200 + code 2003
        r = client.post("/api/auth/login", json={"username": "admin", "password": "wrong"})
        assert r.status_code == 200 and r.get_json()["code"] == 2003

        # 正确登录 → 成功 + session
        r = client.post("/api/auth/login", json={"username": "admin", "password": "secret123"})
        assert r.status_code == 200 and r.get_json()["data"]["username"] == "admin"

        # 登录后可访问 + me
        r = client.get("/api/auth/me")
        assert r.status_code == 200 and r.get_json()["data"]["username"] == "admin"
        r = client.get("/api/devices")
        assert r.status_code == 200 and r.get_json()["code"] == 1

        # 退出后回到未登录
        r = client.post("/api/auth/logout")
        assert r.status_code == 200
        r = client.get("/api/devices")
        assert r.status_code == 401

    def test_user_management(self, db_env, monkeypatch):
        _mk_user("admin", "secret123")
        from web import app as webapp
        webapp.app.config["TESTING"] = True
        webapp.app.secret_key = "test-secret"
        client = webapp.app.test_client()
        client.post("/api/auth/login", json={"username": "admin", "password": "secret123"})

        # 新建
        r = client.post("/api/users", json={"username": "op", "password": "op123456"})
        assert r.status_code == 200 and r.get_json()["data"]["username"] == "op"
        # 重名
        r = client.post("/api/users", json={"username": "op", "password": "op123456"})
        assert r.get_json()["code"] == 1001
        # 列表
        r = client.get("/api/users")
        assert [u["username"] for u in r.get_json()["data"]["users"]] == ["admin", "op"]
        # 重置密码（新密码可登录）
        op_id = r.get_json()["data"]["users"][1]["id"]
        r = client.put(f"/api/users/{op_id}/password", json={"password": "newpass1"})
        assert r.status_code == 200
        client.post("/api/auth/logout")
        r = client.post("/api/auth/login", json={"username": "op", "password": "newpass1"})
        assert r.get_json()["code"] == 1
        # 删除他人
        client.post("/api/auth/logout")
        client.post("/api/auth/login", json={"username": "admin", "password": "secret123"})
        r = client.delete(f"/api/users/{op_id}")
        assert r.status_code == 200 and r.get_json()["data"]["deleted"] is True
        # 不能删自己 / 最后一个
        me = client.get("/api/auth/me").get_json()["data"]["user_id"]
        r = client.delete(f"/api/users/{me}")
        assert r.get_json()["code"] == 1001
