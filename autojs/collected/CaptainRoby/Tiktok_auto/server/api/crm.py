from __future__ import annotations

import json
import time
import urllib.error
import urllib.request

from fastapi import APIRouter, Depends, HTTPException

from ..core import runtime
from ..core.auth import get_approved_user
from ..schemas import CrmSyncConfigRequest, CrmSyncRequest

router = APIRouter()


@router.get("/crm/config")
async def get_crm_sync_config(current_user: dict = Depends(get_approved_user)):
    _ = current_user
    return runtime.agent.storage.get_crm_sync_config()


@router.get("/analytics/funnel")
async def get_growth_analytics(days: int | None = None, current_user: dict = Depends(get_approved_user)):
    _ = current_user
    normalized_days = None if days is None or days <= 0 else days
    return runtime.agent.storage.get_growth_analytics(window_days=normalized_days)


@router.post("/crm/config")
async def update_crm_sync_config(
    request: CrmSyncConfigRequest,
    current_user: dict = Depends(get_approved_user),
):
    _ = current_user
    config = runtime.agent.storage.update_crm_sync_config(
        enabled=request.enabled,
        target_name=request.target_name,
        webhook_url=request.webhook_url,
        auth_token=request.auth_token,
    )
    return {
        "message": "CRM 同步配置已更新。",
        "config": config,
    }


@router.post("/crm/sync")
async def sync_leads_to_crm(
    request: CrmSyncRequest,
    current_user: dict = Depends(get_approved_user),
):
    config = runtime.agent.storage.get_crm_sync_config()
    if not config.get("enabled"):
        raise HTTPException(status_code=400, detail="CRM 同步尚未启用。")

    webhook_url = str(config.get("webhook_url") or "").strip()
    if not webhook_url:
        raise HTTPException(status_code=400, detail="请先填写 CRM Webhook 地址。")

    leads = runtime.agent.storage.get_target_entries(request.lead_ids)
    if not leads:
        raise HTTPException(status_code=400, detail="没有可同步的线索。")

    payload = {
        "source": "ai_growth_workbench",
        "synced_at": time.strftime("%Y-%m-%d %H:%M:%S"),
        "target_name": config.get("target_name") or "默认 Webhook",
        "lead_count": len(leads),
        "task_profile_id": runtime.agent.get_runtime_status().get("task_profile_id"),
        "leads": leads,
    }

    try:
        body = json.dumps(payload, ensure_ascii=False).encode("utf-8")
        http_request = urllib.request.Request(
            webhook_url,
            data=body,
            headers={"Content-Type": "application/json; charset=utf-8"},
            method="POST",
        )
        auth_token = str(config.get("auth_token") or "").strip()
        if auth_token:
            http_request.add_header("Authorization", f"Bearer {auth_token}")

        with urllib.request.urlopen(http_request, timeout=15) as response:
            status_code = getattr(response, "status", None) or response.getcode()
            response_body = response.read().decode("utf-8", errors="ignore")
        sync_message = f"CRM Webhook 返回 HTTP {status_code}"
        if response_body:
            sync_message = f"{sync_message} - {runtime.clip_text(response_body, 120)}"
    except urllib.error.HTTPError as exc:
        error_body = exc.read().decode("utf-8", errors="ignore")
        message = f"CRM Webhook 返回 HTTP {exc.code}"
        if error_body:
            message = f"{message} - {runtime.clip_text(error_body, 120)}"
        runtime.agent.storage.record_crm_sync_result(status="failed", message=message)
        raise HTTPException(status_code=502, detail=message) from exc
    except Exception as exc:
        message = f"CRM 同步失败：{exc}"
        runtime.agent.storage.record_crm_sync_result(status="failed", message=message)
        raise HTTPException(status_code=502, detail=message) from exc

    updated_by = current_user.get("display_name") or current_user.get("username")
    synced_count = runtime.agent.storage.record_crm_sync(
        request.lead_ids,
        target_name=str(config.get("target_name") or "默认 Webhook"),
        updated_by=updated_by,
    )
    latest_config = runtime.agent.storage.record_crm_sync_result(status="success", message=sync_message)
    return {
        "message": f"已同步 {synced_count} 条线索到 CRM。",
        "synced_count": synced_count,
        "config": latest_config,
    }
