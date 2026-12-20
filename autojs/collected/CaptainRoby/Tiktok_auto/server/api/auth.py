from __future__ import annotations

from fastapi import APIRouter, Depends, HTTPException

from ..core.auth import (
    ROLE_ADMIN,
    ROLE_OWNER,
    get_auth_service,
    get_current_user,
    require_roles,
)
from ..schemas import LoginRequest, LoginResponse, RegisterRequest, RoleUpdateRequest

router = APIRouter()


@router.post("/auth/register")
async def register_user(request: RegisterRequest):
    auth_service = get_auth_service()
    try:
        user = auth_service.register_user(
            username=request.username,
            password=request.password,
            display_name=request.display_name,
        )
        return {"message": "注册成功，等待管理员审核。", "user": user}
    except ValueError as exc:
        raise HTTPException(status_code=400, detail=str(exc)) from exc


@router.post("/auth/login", response_model=LoginResponse)
async def login_user(request: LoginRequest):
    auth_service = get_auth_service()
    user = auth_service.authenticate(request.username, request.password)
    if not user:
        raise HTTPException(status_code=401, detail="用户名或密码错误。")

    status = user.get("status")
    if status == "pending":
        raise HTTPException(status_code=403, detail="账号待审核，请联系管理员。")
    if status == "rejected":
        raise HTTPException(status_code=403, detail="账号审核未通过，请联系管理员。")
    if status != "approved":
        raise HTTPException(status_code=403, detail="账号不可用。")

    auth_service.touch_last_login(user["id"])
    latest_user = auth_service.get_user_by_id(user["id"])
    if not latest_user:
        raise HTTPException(status_code=401, detail="用户不存在。")

    token = auth_service.create_access_token(latest_user)
    return {"access_token": token, "token_type": "bearer", "user": latest_user}


@router.get("/auth/me")
async def get_me(current_user: dict = Depends(get_current_user)):
    return current_user


@router.get("/admin/users")
async def admin_list_users(current_user: dict = Depends(require_roles(ROLE_OWNER, ROLE_ADMIN))):
    _ = current_user
    auth_service = get_auth_service()
    return auth_service.list_users()


@router.post("/admin/users/{user_id}/approve")
async def admin_approve_user(user_id: str, current_user: dict = Depends(require_roles(ROLE_OWNER, ROLE_ADMIN))):
    auth_service = get_auth_service()
    try:
        user = auth_service.approve_user(current_user, user_id)
        return {"message": "用户已通过审核。", "user": user}
    except ValueError as exc:
        raise HTTPException(status_code=400, detail=str(exc)) from exc


@router.post("/admin/users/{user_id}/reject")
async def admin_reject_user(user_id: str, current_user: dict = Depends(require_roles(ROLE_OWNER, ROLE_ADMIN))):
    auth_service = get_auth_service()
    try:
        user = auth_service.reject_user(current_user, user_id)
        return {"message": "用户已拒绝。", "user": user}
    except ValueError as exc:
        raise HTTPException(status_code=400, detail=str(exc)) from exc


@router.post("/admin/users/{user_id}/role")
async def admin_update_role(
    user_id: str,
    request: RoleUpdateRequest,
    current_user: dict = Depends(require_roles(ROLE_OWNER)),
):
    auth_service = get_auth_service()
    try:
        user = auth_service.update_role(current_user, user_id, request.role)
        return {"message": "角色更新成功。", "user": user}
    except ValueError as exc:
        raise HTTPException(status_code=400, detail=str(exc)) from exc
