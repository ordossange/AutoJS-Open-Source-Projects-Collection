import base64
import hashlib
import hmac
import json
import logging
import os
import re
import secrets
import threading
import time
import uuid
from typing import Callable

from fastapi import Depends, Header, HTTPException, Query

from .paths import runtime_data_path

logger = logging.getLogger(__name__)

ROLE_OWNER = "owner"
ROLE_ADMIN = "admin"
ROLE_USER = "user"
ALLOWED_ROLES = {ROLE_OWNER, ROLE_ADMIN, ROLE_USER}
ALLOWED_STATUSES = {"pending", "approved", "rejected"}
USERNAME_PATTERN = re.compile(r"^[A-Za-z0-9_.-]{3,32}$")
PASSWORD_ITERATIONS = 200_000


def _now_string() -> str:
    return time.strftime("%Y-%m-%d %H:%M:%S")


def _b64url_encode(raw: bytes) -> str:
    return base64.urlsafe_b64encode(raw).rstrip(b"=").decode("ascii")


def _b64url_decode(value: str) -> bytes:
    padding = "=" * ((4 - len(value) % 4) % 4)
    return base64.urlsafe_b64decode((value + padding).encode("ascii"))


def _public_user(user: dict) -> dict:
    return {
        "id": user["id"],
        "username": user["username"],
        "display_name": user.get("display_name", user["username"]),
        "role": user["role"],
        "status": user["status"],
        "created_at": user["created_at"],
        "approved_at": user.get("approved_at"),
        "approved_by": user.get("approved_by"),
        "last_login_at": user.get("last_login_at"),
    }


class AuthService:
    def __init__(self):
        self.users_file = runtime_data_path("AUTH_USERS_FILE", "users.json")
        self.token_expire_hours = self._parse_token_expire_hours(
            os.getenv("AUTH_TOKEN_EXPIRE_HOURS", "24").strip() or "24"
        )
        self.secret = self._resolve_secret(os.getenv("AUTH_SECRET", "").strip())
        self._lock = threading.Lock()
        users_parent = os.path.dirname(self.users_file)
        if users_parent:
            os.makedirs(users_parent, exist_ok=True)
        self._ensure_store()
        self._sync_owner_from_env()

    def _parse_token_expire_hours(self, raw: str) -> int:
        try:
            value = int(raw)
        except ValueError:
            return 24
        return min(max(value, 1), 24 * 30)

    def _resolve_secret(self, secret: str) -> str:
        if secret:
            return secret

        fallback = os.getenv("DEVICE_API_TOKEN", "").strip()
        if fallback:
            logger.warning(
                "AUTH_SECRET is empty, fallback to DEVICE_API_TOKEN-derived secret. "
                "Please set AUTH_SECRET in production."
            )
            return hashlib.sha256(fallback.encode("utf-8")).hexdigest()

        logger.warning(
            "AUTH_SECRET is empty and DEVICE_API_TOKEN is not set. "
            "Using random runtime secret; all tokens will be invalid after restart."
        )
        return secrets.token_hex(32)

    def _ensure_store(self):
        if not os.path.exists(self.users_file):
            self._save_store({"users": []})
            return

        try:
            store = self._load_store()
            if not isinstance(store, dict) or not isinstance(store.get("users"), list):
                raise ValueError("invalid store format")
        except Exception:
            backup = f"{self.users_file}.broken.{int(time.time())}"
            try:
                os.replace(self.users_file, backup)
            except OSError:
                logger.exception("Failed to backup broken users file: %s", self.users_file)
            logger.warning("users file broken, reset to empty and backup to %s", backup)
            self._save_store({"users": []})

    def _load_store(self) -> dict:
        with open(self.users_file, "r", encoding="utf-8") as f:
            return json.load(f)

    def _save_store(self, store: dict):
        tmp = f"{self.users_file}.tmp"
        with open(tmp, "w", encoding="utf-8") as f:
            json.dump(store, f, ensure_ascii=False, indent=2)
        os.replace(tmp, self.users_file)

    def _normalize_username(self, username: str) -> str:
        return (username or "").strip().lower()

    def _validate_username(self, username: str):
        if not USERNAME_PATTERN.match(username):
            raise ValueError("用户名需为3-32位，仅支持字母、数字、点、下划线和中划线。")

    def _validate_password(self, password: str):
        if len(password) < 8:
            raise ValueError("密码长度至少8位。")
        if len(password) > 128:
            raise ValueError("密码长度不能超过128位。")

    def _hash_password(self, password: str, salt: str) -> str:
        digest = hashlib.pbkdf2_hmac(
            "sha256",
            password.encode("utf-8"),
            salt.encode("utf-8"),
            PASSWORD_ITERATIONS,
        )
        return digest.hex()

    def _verify_password(self, password: str, salt: str, expected: str) -> bool:
        actual = self._hash_password(password, salt)
        return hmac.compare_digest(actual, expected)

    def _find_user_by_username(self, users: list[dict], username: str) -> dict | None:
        normalized = self._normalize_username(username)
        for user in users:
            if self._normalize_username(user.get("username", "")) == normalized:
                return user
        return None

    def _find_user_by_id(self, users: list[dict], user_id: str) -> dict | None:
        for user in users:
            if user.get("id") == user_id:
                return user
        return None

    def _create_user_record(
        self,
        username: str,
        password: str,
        display_name: str,
        role: str,
        status: str,
        approved_by: str | None = None,
    ) -> dict:
        if role not in ALLOWED_ROLES:
            raise ValueError("invalid role")
        if status not in ALLOWED_STATUSES:
            raise ValueError("invalid status")

        now = _now_string()
        salt = secrets.token_hex(16)
        return {
            "id": f"user_{uuid.uuid4().hex[:12]}",
            "username": username,
            "display_name": display_name or username,
            "role": role,
            "status": status,
            "password_salt": salt,
            "password_hash": self._hash_password(password, salt),
            "created_at": now,
            "approved_at": now if status == "approved" else None,
            "approved_by": approved_by if status == "approved" else None,
            "last_login_at": None,
        }

    def _read_owner_env(self) -> tuple[str, str, str]:
        username = self._normalize_username(os.getenv("OWNER_USERNAME", "owner"))
        self._validate_username(username)
        display_name = os.getenv("OWNER_DISPLAY_NAME", "系统所有者").strip() or "系统所有者"
        password = os.getenv("OWNER_PASSWORD", "").strip()
        if password:
            self._validate_password(password)
        return username, display_name, password

    def _find_owner_user(self, users: list[dict]) -> dict | None:
        for user in users:
            if user.get("role") == ROLE_OWNER:
                return user
        return None

    def _set_password(self, user: dict, password: str):
        salt = secrets.token_hex(16)
        user["password_salt"] = salt
        user["password_hash"] = self._hash_password(password, salt)

    def _sync_owner_from_env(self):
        with self._lock:
            store = self._load_store()
            users = store.get("users", [])
            username, display_name, password = self._read_owner_env()
            owner = self._find_owner_user(users)

            # First startup: bootstrap owner from env.
            if owner is None:
                owner_password = password
                generated = False
                if not owner_password:
                    owner_password = secrets.token_urlsafe(12)
                    generated = True

                owner = self._create_user_record(
                    username=username,
                    password=owner_password,
                    display_name=display_name,
                    role=ROLE_OWNER,
                    status="approved",
                    approved_by="system",
                )
                users.append(owner)
                store["users"] = users
                self._save_store(store)

                if generated:
                    logger.warning(
                        "OWNER_PASSWORD not configured. Generated temporary owner account: username=%s password=%s",
                        username,
                        owner_password,
                    )
                else:
                    logger.info("Owner account initialized from env: username=%s", username)
                return

            changed = False

            # Keep owner account approved and controlled by env-based bootstrap.
            if owner.get("status") != "approved":
                owner["status"] = "approved"
                owner["approved_at"] = _now_string()
                owner["approved_by"] = "system_env_sync"
                changed = True

            current_username = self._normalize_username(owner.get("username", ""))
            if current_username != username:
                conflict_user = self._find_user_by_username(users, username)
                if conflict_user is not None and conflict_user is not owner:
                    raise ValueError("OWNER_USERNAME 已被其他用户占用，请先修改或删除冲突账号。")
                owner["username"] = username
                changed = True

            if (owner.get("display_name") or "") != display_name:
                owner["display_name"] = display_name
                changed = True

            # OWNER_PASSWORD is optional. When provided, force owner password to match env.
            if password:
                if not self._verify_password(
                    password,
                    owner.get("password_salt", ""),
                    owner.get("password_hash", ""),
                ):
                    self._set_password(owner, password)
                    changed = True
            elif not owner.get("password_salt") or not owner.get("password_hash"):
                generated = secrets.token_urlsafe(12)
                self._set_password(owner, generated)
                changed = True
                logger.warning(
                    "Owner password hash missing. Generated a temporary password for owner username=%s password=%s",
                    owner["username"],
                    generated,
                )

            if changed:
                store["users"] = users
                self._save_store(store)
                logger.info("Owner account synchronized from env: username=%s", owner["username"])

    def _bootstrap_owner_if_needed(self):
        # Backward-compatible alias for previous method name.
        self._sync_owner_from_env()

    def register_user(self, username: str, password: str, display_name: str | None = None) -> dict:
        username = self._normalize_username(username)
        self._validate_username(username)
        self._validate_password(password)
        safe_display_name = (display_name or "").strip() or username

        with self._lock:
            store = self._load_store()
            users = store.get("users", [])
            if self._find_user_by_username(users, username):
                raise ValueError("用户名已存在。")

            user = self._create_user_record(
                username=username,
                password=password,
                display_name=safe_display_name,
                role=ROLE_USER,
                status="pending",
            )
            users.append(user)
            store["users"] = users
            self._save_store(store)
            return _public_user(user)

    def authenticate(self, username: str, password: str) -> dict | None:
        username = self._normalize_username(username)
        with self._lock:
            store = self._load_store()
            users = store.get("users", [])
            user = self._find_user_by_username(users, username)
            if not user:
                return None
            if not self._verify_password(password, user["password_salt"], user["password_hash"]):
                return None
            return _public_user(user)

    def touch_last_login(self, user_id: str):
        with self._lock:
            store = self._load_store()
            users = store.get("users", [])
            user = self._find_user_by_id(users, user_id)
            if not user:
                return
            user["last_login_at"] = _now_string()
            self._save_store(store)

    def get_user_by_id(self, user_id: str) -> dict | None:
        with self._lock:
            store = self._load_store()
            user = self._find_user_by_id(store.get("users", []), user_id)
            if not user:
                return None
            return _public_user(user)

    def list_users(self) -> list[dict]:
        with self._lock:
            store = self._load_store()
            users = [_public_user(u) for u in store.get("users", [])]
        users.sort(key=lambda item: item.get("created_at", ""), reverse=True)
        return users

    def _mutate_user(self, actor: dict, target_user_id: str, mutator: Callable[[dict], None]) -> dict:
        with self._lock:
            store = self._load_store()
            users = store.get("users", [])
            target = self._find_user_by_id(users, target_user_id)
            if not target:
                raise ValueError("目标用户不存在。")
            mutator(target)
            self._save_store(store)
            return _public_user(target)

    def approve_user(self, actor: dict, target_user_id: str) -> dict:
        def do_mutate(target: dict):
            if target.get("role") == ROLE_OWNER:
                raise ValueError("不能审核 owner 账户。")
            target["status"] = "approved"
            target["approved_at"] = _now_string()
            target["approved_by"] = actor["username"]

        return self._mutate_user(actor, target_user_id, do_mutate)

    def reject_user(self, actor: dict, target_user_id: str) -> dict:
        def do_mutate(target: dict):
            if target.get("role") == ROLE_OWNER:
                raise ValueError("不能拒绝 owner 账户。")
            target["status"] = "rejected"
            target["approved_at"] = None
            target["approved_by"] = actor["username"]

        return self._mutate_user(actor, target_user_id, do_mutate)

    def update_role(self, actor: dict, target_user_id: str, role: str) -> dict:
        role = (role or "").strip().lower()
        if role not in {ROLE_USER, ROLE_ADMIN}:
            raise ValueError("角色仅支持 user 或 admin。")

        def do_mutate(target: dict):
            if target.get("role") == ROLE_OWNER:
                raise ValueError("不能修改 owner 角色。")
            target["role"] = role

        return self._mutate_user(actor, target_user_id, do_mutate)

    def create_access_token(self, user: dict) -> str:
        now = int(time.time())
        payload = {
            "sub": user["id"],
            "username": user["username"],
            "role": user["role"],
            "iat": now,
            "exp": now + self.token_expire_hours * 3600,
        }
        payload_part = _b64url_encode(
            json.dumps(payload, ensure_ascii=False, separators=(",", ":")).encode("utf-8")
        )
        signature = hmac.new(
            self.secret.encode("utf-8"), payload_part.encode("ascii"), hashlib.sha256
        ).digest()
        return f"{payload_part}.{_b64url_encode(signature)}"

    def verify_access_token(self, token: str) -> dict:
        try:
            payload_part, signature_part = token.split(".", 1)
        except ValueError as exc:
            raise HTTPException(status_code=401, detail="无效令牌。") from exc

        expected_sig = hmac.new(
            self.secret.encode("utf-8"), payload_part.encode("ascii"), hashlib.sha256
        ).digest()
        provided_sig = _b64url_decode(signature_part)
        if not hmac.compare_digest(expected_sig, provided_sig):
            raise HTTPException(status_code=401, detail="令牌签名错误。")

        try:
            payload = json.loads(_b64url_decode(payload_part).decode("utf-8"))
        except Exception as exc:
            raise HTTPException(status_code=401, detail="令牌载荷错误。") from exc

        if int(payload.get("exp", 0)) <= int(time.time()):
            raise HTTPException(status_code=401, detail="登录已过期，请重新登录。")
        return payload

    def extract_token(self, authorization: str | None, query_token: str | None) -> str:
        if authorization:
            prefix = "bearer "
            if authorization.lower().startswith(prefix):
                token = authorization[len(prefix) :].strip()
                if token:
                    return token
        if query_token:
            token = query_token.strip()
            if token:
                return token
        raise HTTPException(status_code=401, detail="未登录或令牌缺失。")


def get_auth_service() -> AuthService:
    global _auth_service
    if _auth_service is None:
        _auth_service = AuthService()
    return _auth_service


def get_current_user(
    authorization: str | None = Header(default=None, alias="Authorization"),
    token: str | None = Query(default=None),
    auth: AuthService = Depends(get_auth_service),
) -> dict:
    raw_token = auth.extract_token(authorization, token)
    payload = auth.verify_access_token(raw_token)
    user_id = payload.get("sub", "")
    user = auth.get_user_by_id(user_id)
    if not user:
        raise HTTPException(status_code=401, detail="用户不存在。")
    return user


def get_approved_user(user: dict = Depends(get_current_user)) -> dict:
    if user.get("status") != "approved":
        if user.get("status") == "pending":
            raise HTTPException(status_code=403, detail="账号待审核。")
        raise HTTPException(status_code=403, detail="账号不可用。")
    return user


def require_roles(*roles: str):
    allowed = {role for role in roles}

    def checker(user: dict = Depends(get_approved_user)) -> dict:
        if user.get("role") not in allowed:
            raise HTTPException(status_code=403, detail="权限不足。")
        return user

    return checker


_auth_service: AuthService | None = None
