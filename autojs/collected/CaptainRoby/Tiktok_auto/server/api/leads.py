from __future__ import annotations

from fastapi import APIRouter, Depends, HTTPException

from ..core import runtime
from ..core.auth import get_approved_user
from ..schemas import (
    LeadAdviceGenerateResponse,
    LeadBulkMetaUpdateRequest,
    LeadMetaUpdateRequest,
    LeadTimelineCreateRequest,
)

router = APIRouter()


@router.get("/leads")
async def get_leads(current_user: dict = Depends(get_approved_user)):
    """Returns the list of captured target customers."""
    _ = current_user
    return runtime.agent.storage.get_all_targets()


@router.post("/leads/bulk-meta")
async def bulk_update_lead_meta(
    request: LeadBulkMetaUpdateRequest,
    current_user: dict = Depends(get_approved_user),
):
    try:
        result = runtime.agent.storage.bulk_update_target_meta(
            request.lead_ids,
            status=request.status,
            add_tags=request.add_tags,
            starred=request.starred,
            updated_by=current_user.get("display_name") or current_user.get("username"),
        )
    except ValueError as exc:
        raise HTTPException(status_code=400, detail=str(exc)) from exc

    return {
        "message": f"已批量更新 {result['updated_count']} / {result['requested_count']} 条线索。",
        "updated_count": result["updated_count"],
        "requested_count": result["requested_count"],
    }


@router.post("/leads/{lead_id}/meta")
async def update_lead_meta(
    lead_id: str,
    request: LeadMetaUpdateRequest,
    current_user: dict = Depends(get_approved_user),
):
    try:
        meta = runtime.agent.storage.update_target_meta(
            lead_id,
            status=request.status,
            tags=request.tags,
            notes=request.notes,
            starred=request.starred,
            follow_up_due_at=request.follow_up_due_at,
            follow_up_completed=request.follow_up_completed,
            updated_by=current_user.get("display_name") or current_user.get("username"),
        )
    except ValueError as exc:
        detail = str(exc)
        status_code = 404 if detail.startswith("Unknown target_id:") else 400
        raise HTTPException(status_code=status_code, detail=detail) from exc

    return {
        "message": "线索信息已更新。",
        "lead": runtime.agent.storage.get_target_entry(lead_id),
        "meta": meta,
    }


@router.post("/leads/{lead_id}/timeline")
async def create_lead_timeline_event(
    lead_id: str,
    request: LeadTimelineCreateRequest,
    current_user: dict = Depends(get_approved_user),
):
    try:
        meta = runtime.agent.storage.append_timeline_event(
            lead_id,
            summary=request.summary,
            details=request.details,
            event_type=request.event_type,
            updated_by=current_user.get("display_name") or current_user.get("username"),
        )
    except ValueError as exc:
        raise HTTPException(status_code=404, detail=str(exc)) from exc

    return {
        "message": "已记录跟进时间线。",
        "lead": runtime.agent.storage.get_target_entry(lead_id),
        "meta": meta,
    }


@router.post("/leads/{lead_id}/advice", response_model=LeadAdviceGenerateResponse)
async def generate_lead_advice(
    lead_id: str,
    current_user: dict = Depends(get_approved_user),
):
    lead_entry = runtime.agent.storage.get_target_entry(lead_id)
    if not lead_entry:
        raise HTTPException(status_code=404, detail=f"Unknown target_id: {lead_id}")

    advice = runtime.agent.vision.generate_follow_up_advice(lead_entry)
    meta = runtime.agent.storage.save_lead_advice(
        lead_id,
        advice=advice,
        updated_by=current_user.get("display_name") or current_user.get("username"),
    )
    updated_lead = runtime.agent.storage.get_target_entry(lead_id)
    return {
        "message": "已生成跟进建议与首触话术。",
        "lead": updated_lead,
        "advice": meta.get("advice") or advice,
    }
