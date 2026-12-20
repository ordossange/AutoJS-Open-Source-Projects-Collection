from pydantic import BaseModel
from typing import Optional

class ActionRequest(BaseModel):
    screenshot_base64: str
    package_name: str
    activity_name: str
    timestamp: float
    device_token: Optional[str] = None


class DeviceHeartbeatRequest(BaseModel):
    package_name: Optional[str] = None
    activity_name: Optional[str] = None
    timestamp: float
    device_token: Optional[str] = None


class DeviceExecutionReportRequest(BaseModel):
    action: Optional[str] = None
    outcome: Optional[str] = None
    reason: Optional[str] = None
    planner_rule: Optional[str] = None
    package_name: Optional[str] = None
    activity_name: Optional[str] = None
    x: Optional[int] = None
    y: Optional[int] = None
    startX: Optional[int] = None
    startY: Optional[int] = None
    endX: Optional[int] = None
    endY: Optional[int] = None
    timestamp: float
    device_token: Optional[str] = None


class ActionResponse(BaseModel):
    action: str  # e.g., "click", "scroll_down", "home", "long_press", "drag", "idle"
    x: Optional[int] = None
    y: Optional[int] = None
    startX: Optional[int] = None
    startY: Optional[int] = None
    endX: Optional[int] = None
    endY: Optional[int] = None
    duration: Optional[int] = None
    text: Optional[str] = None # For input_text action
    details: Optional[str] = None
    sleep_ms: int = 1000
    planner_mode: Optional[str] = None
    planner_rule: Optional[str] = None
    screen_type: Optional[str] = None
    decision_reason: Optional[str] = None
    decision_context: Optional[str] = None
    target_locked: Optional[bool] = None
    allowed_actions: Optional[list[str]] = None
    allowed_click_rules: Optional[list[str]] = None
    action_layer: Optional[str] = None
    action_capability: Optional[str] = None
    action_source: Optional[str] = None
    verification_hint: Optional[str] = None
    verification_state: Optional[str] = None
    verification_summary: Optional[str] = None
    requires_visual_analysis: Optional[bool] = None


class TaskConfigureRequest(BaseModel):
    profile_id: str
    title: Optional[str] = None
    goal: Optional[str] = None
    target_package: Optional[str] = None
    notes: Optional[str] = None


class LeadMetaUpdateRequest(BaseModel):
    status: Optional[str] = None
    tags: Optional[list[str]] = None
    notes: Optional[str] = None
    starred: Optional[bool] = None
    follow_up_due_at: Optional[str] = None
    follow_up_completed: Optional[bool] = None


class LeadBulkMetaUpdateRequest(BaseModel):
    lead_ids: list[str]
    status: Optional[str] = None
    add_tags: Optional[list[str]] = None
    starred: Optional[bool] = None


class LeadTimelineCreateRequest(BaseModel):
    summary: str
    details: Optional[str] = None
    event_type: str = "follow_up"


class LeadAdviceGenerateResponse(BaseModel):
    message: str
    lead: dict
    advice: dict


class CrmSyncConfigRequest(BaseModel):
    enabled: bool = False
    target_name: Optional[str] = None
    webhook_url: Optional[str] = None
    auth_token: Optional[str] = None


class CrmSyncRequest(BaseModel):
    lead_ids: list[str]


class RegisterRequest(BaseModel):
    username: str
    password: str
    display_name: Optional[str] = None


class LoginRequest(BaseModel):
    username: str
    password: str


class AuthUser(BaseModel):
    id: str
    username: str
    display_name: str
    role: str
    status: str
    created_at: str
    approved_at: Optional[str] = None
    approved_by: Optional[str] = None
    last_login_at: Optional[str] = None


class LoginResponse(BaseModel):
    access_token: str
    token_type: str = "bearer"
    user: AuthUser


class RoleUpdateRequest(BaseModel):
    role: str
