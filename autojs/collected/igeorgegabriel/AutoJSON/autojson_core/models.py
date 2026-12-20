"""Pydantic models for AutoJSON error aggregation."""

from typing import Literal, Optional
from pydantic import BaseModel, Field
from datetime import datetime


class FrontendErrorInput(BaseModel):
    """Input model for frontend error ingestion."""

    message: str = Field(..., description="Error message")
    source: Optional[str] = Field(None, description="Source file path")
    line: Optional[int] = Field(None, description="Line number")
    column: Optional[int] = Field(None, description="Column number")
    url: str = Field(..., description="Page URL where error occurred")
    stack: Optional[str] = Field(None, description="Stack trace")
    severity: str = Field(default="error", description="Error severity level")
    timestamp: Optional[str] = Field(None, description="ISO8601 timestamp")
    project_id: Optional[str] = Field(None, description="Optional project identifier")


class BackendErrorInput(BaseModel):
    """Input model for backend error ingestion."""

    message: str = Field(..., description="Error message")
    endpoint: str = Field(..., description="API endpoint path")
    method: str = Field(..., description="HTTP method")
    status_code: int = Field(..., description="HTTP status code")
    stack: Optional[str] = Field(None, description="Stack trace")
    severity: str = Field(default="error", description="Error severity level")
    timestamp: Optional[str] = Field(None, description="ISO8601 timestamp")
    project_id: Optional[str] = Field(None, description="Optional project identifier")


class ErrorRecord(BaseModel):
    """Internal model for stored error records."""

    id: str = Field(..., description="Unique error ID")
    message: str = Field(..., description="Error message")
    severity: str = Field(..., description="Error severity")
    confidence: str = Field(default="high", description="Confidence level")
    first_seen: str = Field(..., description="ISO8601 first occurrence")
    last_seen: str = Field(..., description="ISO8601 last occurrence")
    count: int = Field(default=1, description="Occurrence count")
    status: str = Field(default="active", description="Error status")
    resolved_at: Optional[str] = Field(default=None, description="ISO8601 time resolved (if resolved)")
    resolved_reason: Optional[str] = Field(default=None, description="Reason resolved (auto/manual)")

    # Impact scoring fields (backwards compatible)
    impact_score: int = Field(default=0, description="Impact score (0-100)")
    category: str = Field(default="unknown", description="Error category (crash, api_failure, minor_ui, low_priority)")

    # File anchor fields (backwards compatible - for LLM navigation)
    primary_file: Optional[str] = Field(default=None, description="Repo-relative path to primary source file")
    approx_line: Optional[int] = Field(default=None, description="Approximate line number in primary file")

    # Frontend-specific fields
    source: Optional[str] = None
    line: Optional[int] = None
    column: Optional[int] = None
    url: Optional[str] = None

    # Backend-specific fields
    endpoint: Optional[str] = None
    method: Optional[str] = None
    status_code: Optional[int] = None

    # Common field
    stack: Optional[str] = None


class MetaInfo(BaseModel):
    """Metadata for debug context file."""

    environment: str = Field(default="local", description="Environment name")
    last_updated: str = Field(..., description="ISO8601 last update time")
    active_frontend_errors: int = Field(default=0, description="Count of active frontend errors")
    active_backend_errors: int = Field(default=0, description="Count of active backend errors")
    active_crashes: int = Field(default=0, description="Count of active crash-category errors")
    healthy: bool = Field(default=True, description="True if no active errors")
    last_error_at: Optional[str] = Field(default=None, description="ISO8601 last active error time (if any)")


class DebugContext(BaseModel):
    """Complete debug context structure."""

    meta: MetaInfo
    frontend_errors: list[ErrorRecord] = Field(default_factory=list)
    backend_errors: list[ErrorRecord] = Field(default_factory=list)
    noise_samples: list[dict] = Field(default_factory=list)
