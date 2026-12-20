"""TaskManager — 异步任务注册表

任务 = session_mission（复用现有表）。Web 提交任务 → 后台线程执行 → 事件流收集 → WS 广播。

职责:
  - submit: 校验 → 建 session(复用/新建) + mission-add → 起线程执行
  - query/list/abort/retry: 查询与中止（内存态优先，miss 落 DB）
  - _run: 线程体，调 ExecuteApp/ExploreApp.run(on_event=emit)
  - _on_event: 写内存态 + 事件广播 + 关键状态落 DB（mission status/report）
"""

import os
import sys
import time
import json
import queue
import threading
from typing import Optional, Dict, List, Callable

_PYW = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))  # = py-work
if _PYW not in sys.path:
    sys.path.insert(0, _PYW)
from domain.entities.process.session import Session
from domain.infrastructure.db import process_repo
from domain.infrastructure import log


# ── 事件广播器（外部注入，避免循环依赖；SSE 流另走 get_queue）──

_broadcast: Optional[Callable] = None


def set_broadcaster(fn: Callable) -> None:
    """注入事件广播器"""
    global _broadcast
    _broadcast = fn


# ── 任务状态（内存态，事件流）──

class TaskState:
    def __init__(self, task_id: int, params: dict, session_id: str):
        self.task_id = task_id          # mission_id
        self.session_id = session_id
        self.params = params            # {mode, device_id, app_id, goal}
        self.status = "pending"         # pending|running|done|failed|aborted|unplanable
        self.events: List[dict] = []    # 事件流（内存）
        self.report: dict = {}
        self.error: str = ""
        self.created_at = time.strftime("%Y-%m-%dT%H:%M:%SZ")
        self.finished_at = ""
        self.stop_flag = threading.Event()
        self.queue: "queue.Queue" = queue.Queue()   # SSE 通道：_emit 时 put，/api/chat 流 get

    def to_dict(self) -> dict:
        """内存态 → 前端可查（不含内部 threading.Event）"""
        return {
            "task_id": self.task_id,
            "session_id": self.session_id,
            "params": self.params,
            "status": self.status,
            "events": self.events[-200:],   # 事件流最多保留 200 条
            "report": self.report,
            "error": self.error,
            "created_at": self.created_at,
            "finished_at": self.finished_at,
            "milestones": self._milestones(),
        }

    def _milestones(self) -> list:
        """里程碑从 plan_step 拉（任务归属 mission_id）"""
        return process_repo.list_plan_steps(self.session_id, mission_id=self.task_id)

    def append_event(self, event: str, data: dict) -> None:
        self.events.append({
            "event": event,
            "ts": time.strftime("%Y-%m-%dT%H:%M:%SZ"),
            "data": data,
        })


# ── TaskManager ──

class TaskManager:
    def __init__(self):
        self._tasks: Dict[int, TaskState] = {}
        self._lock = threading.Lock()

    # ── 对外 ──

    def submit(self, params: dict) -> dict:
        """提交任务 → {ok, task_id, session_id}"""
        mode = params.get("mode", "execute")
        device_id = params.get("device_id", "")
        app_id = params.get("app_id", "")
        goal = params.get("goal", "")
        session_id = params.get("session_id", "")

        if not device_id or not app_id or not goal:
            return {"ok": False, "error": "缺少必填参数 device_id/app_id/goal"}

        # session：传入复用；未传则新建（前端通常会传已锁 session）
        if session_id:
            session = Session(session_id)
            session.write({"mission_mode": mode, "goal": goal, "status": "running"})
        else:
            session = Session.create(device_id)
            session.write({"mission_mode": mode, "goal": goal, "status": "running"})

        # mission（任务）落库
        mission_id = session.add_mission(mode, goal,
                                         device_id=device_id, app_id=app_id, mode=mode)

        state = TaskState(mission_id, params, session.session_id)
        with self._lock:
            self._tasks[mission_id] = state

        t = threading.Thread(target=self._run, args=(mission_id), daemon=True,
                             name=f"task_{mission_id}")
        t.start()
        log.log_planning("任务提交", task_id=mission_id, mode=mode, device=device_id,
                         app=app_id, goal=goal[:50], session_id=session.session_id)
        return {"ok": True, "task_id": mission_id, "session_id": session.session_id}

    def query(self, task_id) -> dict:
        """查任务状态：内存态优先，miss 落 DB（mission + report）"""
        task_id = int(task_id)
        with self._lock:
            st = self._tasks.get(task_id)
        if st:
            return {"ok": True, "task": st.to_dict()}
        # 落 DB 兜底（历史任务）
        m = process_repo.get_mission(task_id)
        if not m:
            return {"ok": False, "error": f"任务 {task_id} 不存在"}
        try:
            report = json.loads(m.get("report") or "{}")
        except Exception:
            report = {}
        return {"ok": True, "task": {
            "task_id": m["id"], "session_id": m.get("session_id", ""),
            "params": {"mode": m.get("mode", ""), "device_id": m.get("device_id", ""),
                       "app_id": m.get("app_id", ""), "goal": m.get("goal", "")},
            "status": m.get("status", ""), "events": [], "report": report,
            "error": m.get("error", ""), "created_at": m.get("created_at", ""),
            "finished_at": m.get("updated_at", ""),
            "milestones": process_repo.list_plan_steps(m.get("session_id", ""), mission_id=task_id),
        }}

    def list(self, mode: str = "", status: str = "", limit: int = 100) -> dict:
        """任务列表（历史，落 DB）"""
        missions = process_repo.list_missions(mode=mode, status=status, limit=limit)
        out = []
        for m in missions:
            try:
                report = json.loads(m.get("report") or "{}")
            except Exception:
                report = {}
            out.append({
                "task_id": m["id"], "session_id": m.get("session_id", ""),
                "mode": m.get("mode", ""), "device_id": m.get("device_id", ""),
                "app_id": m.get("app_id", ""), "goal": m.get("goal", ""),
                "status": m.get("status", ""), "report": report,
                "error": m.get("error", ""), "created_at": m.get("created_at", ""),
                "updated_at": m.get("updated_at", ""),
            })
        return {"ok": True, "tasks": out}

    def abort(self, task_id) -> dict:
        """中止任务：置 stop_flag（执行线程检查后停止）+ 状态落库"""
        task_id = int(task_id)
        with self._lock:
            st = self._tasks.get(task_id)
        if not st:
            process_repo.update_mission(task_id, {"status": "aborted", "error": "中止(任务未在运行)"})
            return {"ok": True}
        st.stop_flag.set()
        st.status = "aborted"
        process_repo.update_mission(task_id, {"status": "aborted", "error": "用户中止"})
        log.log_planning("任务中止", task_id=task_id)
        return {"ok": True}

    def retry(self, task_id) -> dict:
        """重试：取原参数重新 submit"""
        task_id = int(task_id)
        m = process_repo.get_mission(task_id)
        if not m:
            return {"ok": False, "error": f"任务 {task_id} 不存在"}
        params = {"mode": m.get("mode", ""), "device_id": m.get("device_id", ""),
                  "app_id": m.get("app_id", ""), "goal": m.get("goal", ""),
                  "session_id": m.get("session_id", "")}
        return self.submit(params)

    def get_queue(self, task_id):
        """取任务 SSE 事件队列（/api/chat 流读取用）"""
        try:
            task_id = int(task_id)
        except (TypeError, ValueError):
            return None
        with self._lock:
            st = self._tasks.get(task_id)
        return st.queue if st else None

    # ── 内部 ──

    def _run(self, task_id: int) -> None:
        """线程体：执行编排 + 事件收集"""
        with self._lock:
            st = self._tasks.get(task_id)
        if not st:
            return
        st.status = "running"
        self._emit(st, "task.started", {"params": st.params})
        self._emit(st, "task.status", {"status": "running"})

        def emit(**kw):
            """编排回调 emit(event=..., **data) → _emit(st, event, data)"""
            event = kw.pop("event", "log.appended")
            self._emit(st, event, kw)

        try:
            if st.params.get("mode") == "explore":
                from domain.application.explore_app import ExploreApp
                r = ExploreApp().run(st.params.get("device_id", ""), st.params.get("app_id", ""),
                                     st.params.get("goal", ""), session_id=st.session_id,
                                     mission_id=st.task_id, on_event=emit)
            else:
                from domain.application.execute_app import ExecuteApp
                r = ExecuteApp(mode="execute").run(
                    st.params.get("device_id", ""), st.params.get("app_id", ""),
                    st.params.get("goal", ""), session_id=st.session_id,
                    mission_id=st.task_id, on_event=emit)

            # 中止检查
            if st.stop_flag.is_set():
                st.status = "aborted"
                st.report = r if isinstance(r, dict) else {}
                process_repo.update_mission(task_id, {"status": "aborted",
                                                      "report": json.dumps(r, ensure_ascii=False)})
                self._emit(st, "task.status", {"status": "aborted"})
                return

            st.report = r if isinstance(r, dict) else {}
            st.status = "done" if r.get("ok") else "failed"
            if not r.get("ok"):
                st.error = str(r.get("reason", "") or r.get("error", ""))
            process_repo.update_mission(task_id, {
                "status": st.status,
                "report": json.dumps(st.report, ensure_ascii=False),
                "error": st.error,
            })
            self._emit(st, "task.done" if st.status == "done" else "task.failed",
                       {"report": st.report, "reason": st.error or None})
        except Exception as e:
            st.status = "failed"
            st.error = str(e)[:300]
            process_repo.update_mission(task_id, {"status": "failed", "error": st.error})
            self._emit(st, "task.failed", {"reason": "exception", "error": st.error})
            log.log_error("TASK", f"任务执行异常 task_id={task_id}: {st.error}")
        finally:
            st.finished_at = time.strftime("%Y-%m-%dT%H:%M:%SZ")
            log.log_planning("任务完成", task_id=task_id, status=st.status)

    def _emit(self, st: TaskState, event: str, data: dict) -> None:
        """写内存事件流 + 广播（可选）+ 推 SSE 任务队列"""
        st.append_event(event, data)
        if _broadcast:
            try:
                _broadcast({
                    "type": "task_event",
                    "task_id": st.task_id,
                    "event": event,
                    "ts": st.events[-1]["ts"],
                    "data": data,
                })
            except Exception as e:
                log.log_warn("TASK", f"事件广播失败: {e}")
        try:
            st.queue.put({
                "task_id": st.task_id,
                "event": event,
                "ts": st.events[-1]["ts"],
                "data": data,
            })
        except Exception as e:
            log.log_warn("TASK", f"SSE 队列写入失败: {e}")


# ── 单例 ──

_manager: Optional[TaskManager] = None


def get_task_manager() -> TaskManager:
    global _manager
    if _manager is None:
        _manager = TaskManager()
    return _manager
