"""chat_service — Web 对话入口（意图路由 + 异步执行分派）

所有用户消息 → LLM 意图路由（route_intent）→ 按意图类型分流：
  - greeting/help/status/abort → 同步返回 {type:'text', content}（不操作设备）
  - business_goal → TaskManager.submit() 异步执行，同步返回 {type:'task', task_id, goal, session_id}
                     后续状态/结果通过事件推送（SSE 请求即流，前端按 task_id 筛选）
"""

from typing import Optional

from ..infrastructure import log


class ChatService:
    def __init__(self, llm: Optional["LLMClassCall"] = None):
        from ..llm.llm_call import LLMClassCall
        from .execute_app import ExecuteApp
        self.llm = llm or ExecuteApp._make_llm()

    # ── 意图路由（LLM）──

    def route_intent(self, message: str, mode: str, app: str = "") -> dict:
        """判断用户消息意图 → {intent, goal, app}"""
        result = self.llm.call(
            "[#ChatService].[!route_intent]",
            {"message": message, "mode": mode, "app_hint": app},
        )
        return result if result.get("ok") else {"intent": "business_goal", "goal": message}

    # ── 执行分派 ──

    def handle(self, message: str, *, mode: str = "execute", device_id: str = "test5",
               app_id: str = "", session_id: str = "") -> dict:
        """处理一条用户消息。

        返回（结构化）:
          {type:'text', content, session_id, ok}             — 非执行意图 / 提交失败
          {type:'task', task_id, goal, session_id, ok}       — business_goal 异步提交成功
        """
        log.log_planning("对话入口", message=message[:50], mode=mode, device=device_id)

        intent = self.route_intent(message, mode, app_id)
        it = intent.get("intent", "business_goal")

        # 非执行意图：LLM 对话回复（不操作设备）
        if it in ("greeting", "help"):
            return {"type": "text", "content": self._greeting(mode), "session_id": session_id, "ok": True}
        if it in ("status", "abort"):
            return {"type": "text",
                    "content": f"[{it}] 会话状态查询/结束（骨架阶段）",
                    "session_id": session_id, "ok": True}

        # business_goal → 异步提交任务（后台执行，WS 事件推送进度）
        goal = intent.get("goal") or message
        app = intent.get("app") or app_id or _guess_app(mode)
        try:
            from domain.application.task_manager import get_task_manager
            r = get_task_manager().submit({
                "mode": mode, "device_id": device_id, "app_id": app,
                "goal": goal, "session_id": session_id,
            })
            if not r.get("ok"):
                return {"type": "text", "content": f"任务提交失败: {r.get('error')}",
                        "session_id": session_id, "ok": False}
            log.log_planning("任务已提交", task_id=r.get("task_id"), mode=mode, goal=goal[:50])
            return {"type": "task", "task_id": r.get("task_id"), "goal": goal,
                    "session_id": r.get("session_id"), "ok": True}
        except Exception as e:
            log.log_error("EXECUTE", f"任务提交异常: {e}")
            return {"type": "text", "content": f"任务提交失败: {e}",
                    "session_id": session_id, "ok": False}

    # ── 工具 ──

    def _greeting(self, mode: str) -> str:
        if mode == "explore":
            return "探索模式：告诉我想探索哪个 App（如'探索高德地图'）"
        return "执行模式：告诉我目标（如'打开高德'/'导航到公司'）"


def _guess_app(mode: str) -> str:
    return "高德地图"  # 骨架默认


# 单例
_chat_service: Optional[ChatService] = None


def get_chat_service() -> ChatService:
    global _chat_service
    if _chat_service is None:
        _chat_service = ChatService()
    return _chat_service
