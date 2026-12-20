"""Session 领域实体 — 对应 DSL [#Session]（会话/生命周期）

确定性操作（映射表 E1/E2/E9/E21）直连 infra:
  - create: process_repo.create_session
  - lock/unlock: device.lock/unlock
  - add_plan_step: process_repo.add_plan_step
"""

from ...infrastructure.db import process_repo
from ...infrastructure import device


class Session:
    def __init__(self, session_id: str):
        self.session_id = session_id

    @property
    def owner_id(self) -> str:
        """设备操作 owner（对齐 DSL Session.lock: session_{id[-12:]}）"""
        return f"session_{self.session_id[-12:]}"

    # ── 类方法（创建者）──

    @classmethod
    def create(cls, device: str, uid: str = "") -> "Session":
        """建会话（E1）"""
        return cls(process_repo.create_session(device, uid))

    @classmethod
    def get_or_create(cls, uid: str, device: str) -> "Session":
        """按登录用户+设备 get-or-create（同 uid 已锁会话复用，幂等）"""
        return cls(process_repo.get_or_create_session(uid, device))

    # ── 实例方法（操作者）──

    def lock(self, device_id: str, intent: str = "", timeout: str = "") -> str:
        """锁设备（E2，独占防并发）"""
        return device.lock(device_id, "dialogue", self.owner_id, intent or self.session_id, timeout)

    def unlock(self, device_id: str) -> bool:
        """释放设备（E21）"""
        return device.unlock(device_id, self.owner_id)

    def end(self) -> bool:
        """结束会话"""
        process_repo.end_session(self.session_id)
        return True
    def read(self) -> dict:
        """查会话状态"""
        return process_repo.read_session(self.session_id)

    def write(self, fields: dict) -> bool:
        """更新会话字段"""
        process_repo.update_session(self.session_id, fields)
        return True

    # ── 过程记录（归属链 Session → Mission → PlanStep / Issue）──

    def add_mission(self, mission_type: str, goal: str, device_id: str = "",
                    app_id: str = "", mode: str = "") -> int:
        """加任务（任务 = session_mission，挂当前 session）"""
        return process_repo.add_mission(self.session_id, mission_type, goal,
                                        device_id=device_id, app_id=app_id, mode=mode or mission_type)

    def get_mission(self, mission_id: int) -> dict:
        return process_repo.get_mission(mission_id)

    def update_mission(self, mission_id: int, fields: dict) -> None:
        process_repo.update_mission(mission_id, fields)

    def list_missions(self, mode: str = "", status: str = "") -> list:
        """查本会话任务列表"""
        return process_repo.list_missions(session_id=self.session_id, mode=mode, status=status)

    def add_plan_step(self, index: int, description: str, type_: str,
                      target_page: str = "", status: str = "planned",
                      mission_id: int = None, unit: str = "", plan_round: int = 0) -> int:
        """加里程碑（E9，可选挂任务 mission_id；unit = 能力集合级调用，；plan_round 规划轮次）"""
        return process_repo.add_plan_step(self.session_id, index, description, type_,
                                          target_page, status, mission_id=mission_id, unit=unit,
                                          plan_round=plan_round)

    def next_plan_round(self, mission_id: int = None) -> int:
        """下一规划轮次（该任务/会话已用最大 plan_round + 1）"""
        return process_repo.next_plan_round(self.session_id, mission_id)

    def supersede_pending(self, mission_id: int = None, before_round: int = None) -> None:
        """软删被重规划替换的未执行里程碑（只回收 planned，历史保留）"""
        process_repo.supersede_pending(self.session_id, mission_id, before_round)

    def update_plan_step(self, plan_id: int, fields: dict) -> None:
        process_repo.update_plan_step(plan_id, fields)

    def list_plan_steps(self, mission_id: int = None) -> list:
        """查里程碑（可按任务过滤）"""
        return process_repo.list_plan_steps(self.session_id, mission_id=mission_id)

    def add_issue(self, step_id: str, issue: dict) -> int:
        """挂 issue（归属 PlanStep）"""
        return process_repo.add_issue(self.session_id, str(step_id), issue)

    def list_issues(self) -> list:
        return process_repo.list_issues(self.session_id)
