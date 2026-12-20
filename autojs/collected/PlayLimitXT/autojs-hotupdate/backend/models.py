"""
PLXT - Pydantic 模型定义
"""
from pydantic import BaseModel
from typing import Optional

# ==================== 版本控制 ====================
class VersionInfo(BaseModel):
    version: str
    download_path: Optional[str] = None
    force_update: bool = False

class VersionResponse(BaseModel):
    success: bool
    data: Optional[VersionInfo]

# ==================== 管理员 ====================
class AdminVersionUpdate(BaseModel):
    version: str
    download_path: Optional[str] = None
    force_update: bool = False

class GenericResponse(BaseModel):
    success: bool
    message: str
