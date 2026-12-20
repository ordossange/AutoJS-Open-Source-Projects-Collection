"""ExploreApp — 探索模式门面（编排交给 LangGraph 图，签名不变）

run() 保持 (device_id, app, goal, session_id, mission_id, on_event) 签名 → TaskManager/前端零改动；
内部委托 graph.build_graph(mode=explore) + invoke。
保留 _build_app / _explore_page（executors/explore.py 依赖）；锁生命周期留在门面。
"""

import time
from typing import Optional, Dict, List, Callable

from ..entities.process.session import Session
from ..entities.app import App
from ..entities.page import Page
from ..capabilities import recognition, perception
from ..services.execute_service import ExecuteService
from ..llm.llm_call import LLMClassCall
from ..infrastructure import log, device
from ..infrastructure.db import meta_repo
from .planning import emit_plan_ready  # noqa: F401


class ExploreApp:
    def __init__(self, llm: Optional[LLMClassCall] = None):
        self.llm = llm or ExecuteAppLike._make_llm()
        self.mode = "explore"
        self._plan_client = None
        if isinstance(self.llm, LLMClassCall):
            try:
                from ..llm.client import LLMClient
                self._plan_client = LLMClient()
            except Exception:
                self._plan_client = None

    # ── 主入口 ──

    def run(self, device_id: str, app: str, goal: str, session_id: str = "",
            mission_id: int = None, on_event: Optional[Callable] = None) -> dict:
        """探索编排（LangGraph 图）。签名不变 → 调用点零改动。"""
        emit = on_event or (lambda **k: None)
        t0 = time.time()
        if session_id:
            session = Session(session_id)
        else:
            session = Session.create(device_id)
        log.log_planning("探索启动", device=device_id, app=app, goal=goal, session_id=session.session_id)

        locked = False
        try:
            if not session_id:
                session.lock(device_id, goal)
                locked = True
        except RuntimeError as e:
            session.end()
            return {"ok": False, "reason": f"会话锁失败: {e}"}

        try:
            state = {
                "mode": "explore", "device": device_id, "app": app, "goal": goal,
                "session_id": session.session_id, "mission_id": mission_id,
                "current_page": "", "milestones": [], "current_index": 0,
                "exec_result": None, "replan_rounds": 0, "plan_round": 0,
                "step_ids": {}, "completed": 0, "done": False, "report": {},
                "t0": t0,  # task2 耗时起点（finalize 算 cost_ms）
            }
            thread_id = f"explore-{mission_id or session.session_id}"
            config = {"configurable": {
                "thread_id": thread_id,
                "llm": self.llm,
                "on_event": self._emit_adapter(emit),
                "plan": self._plan_call,
            }}
            from .graph import build_graph
            with self._make_checkpointer(thread_id) as saver:
                graph = build_graph(saver)
                result = graph.invoke(state, config=config)
            report = result.get("report", {}) or {}
            log.log_execute("探索完成", app=app, ok=report.get("ok"),
                            explored_pages=report.get("explored_pages", 0),
                            cost_ms=int((time.time() - t0) * 1000))
            return report
        finally:
            if locked:
                session.unlock(device_id)
                session.end()

    # ── 运行时句柄（同 ExecuteApp）──

    def _emit_adapter(self, emit: Callable):
        return (lambda event, **data: emit(event=event, **data)) if emit else None

    def _plan_call(self, entry, params: dict) -> dict:
        if self._plan_client is not None:
            return self._plan_client.call(entry, params)
        return self.llm.call("[#PlanService].[!plan]", params)

    def _make_checkpointer(self, thread_id: str):
        from langgraph.checkpoint.sqlite import SqliteSaver
        import os
        base = os.environ.get("PHONEFLOW_GRAPH_STATES", "memory")
        if not base or base == "memory":
            return SqliteSaver.from_conn_string(":memory:")
        from pathlib import Path
        d = Path(base) if Path(base).is_absolute() else Path(__file__).resolve().parents[3] / base
        d.mkdir(parents=True, exist_ok=True)
        return SqliteSaver.from_conn_string(str(d / f"{thread_id.replace('/', '_')}.db"))

    # ── 探索能力（executors/explore.py 依赖，保留）──

    def _build_app(self, device_id: str, app: str, session) -> None:
        """建 app 认知（身份/落库/探针三态/open-close fun/首页）"""
        pkg = App(app).identify(device_id, app, session.owner_id)
        log.log_execute("app身份识别", app=app, pkg=pkg)
        meta_repo.add_app(app, pkg, "地图导航出行应用", f"以{app}为核心")
        app_probe = self.llm.call(
            "[#Generation].[!gen_probe]",
            {"probe_type": "app", "target": app, "context": {}},
        )
        script = app_probe.get("script", "")
        if script:
            meta_repo.set_app_probe(app, script)
            hit = device.probe_point(device_id, script, session.owner_id)
            log.log_execute("app探针验证", app=app, hit=hit)
            meta_repo.set_app_stage(app, "done")
        page_info = recognition.recognize_page_l1(device_id, app, session.owner_id)
        current = page_info.get("current_page") or "home"
        try:
            Page.create_page(self.llm, device_id, app, current, name=f"{app}首页", owner=session.owner_id)
            meta_repo.set_app_default_page(app, current)
        except Exception as e:
            log.log_warn("EXPLORE", f"首页建页失败 app={app} page={current} error={e}")

    def _discovered_pages(self, app: str) -> List[str]:
        pages = meta_repo.get_pages(app)
        return [p["page_id"] for p in pages if p.get("l2_explore_status") in ("discovered")]

    def _explore_page(self, device_id: str, app: str, page_id: str, session) -> bool:
        """探索单页（sub_explore_fun 完整循环: 候选→试探→沉淀）"""
        svc = ExecuteService(self.llm)
        nav_map = App(app).get_nav_map()

        plane = perception.probe_plane(device_id, session.owner_id)
        if not plane.get("ok"):
            log.log_warn("EXPLORE", f"探索页感知失败 page={page_id}")
            return False
        xml_text = ""
        local_path = plane.get("localPath", "")
        if local_path and os.path.exists(local_path):
            try:
                xml_text = open(local_path, encoding="utf-8", errors="ignore").read()
            except Exception:
                pass
        if not xml_text:
            xml_text = plane.get("xmlPreview", "")
        elements = perception.extract_visible_texts(xml_text)
        if not elements:
            log.log_execute("探索页无可见元素", page=page_id)
            meta_repo.set_page_status(page_id, "verified")
            return True

        clickable = [e for e in elements if e.get("clickable")]
        log.log_execute("探索页元素", page=page_id, elements=len(elements), clickable=len(clickable))
        deposited = 0
        for i, el in enumerate(clickable[:3]):
            desc = f"点击 {el.get('text', '元素')} 探索"
            r = svc.sub_explore_fun(device_id, app, page_id, desc,
                                    session.owner_id, nav_map=nav_map, budget=1)
            if r.get("reason") == "reached":
                deposited += 1
            elif r.get("reason") == "path_extend":
                self._handle_path_extend(device_id, app, page_id, r, session)

        meta_repo.set_page_status(page_id, "verified" if deposited or clickable else "discovered")
        log.log_execute("探索页完成", page=page_id, deposited=deposited)
        return True

    def _handle_path_extend(self, device_id: str, app: str, page_id: str, r: dict, session) -> None:
        needed = r.get("needed_page") or ""
        if not needed:
            return
        try:
            plane = perception.probe_plane(device_id, session.owner_id)
            after_visible = [e.get("text", "") for e in plane.get("visibleTexts", [])]
            judge = ExecuteService(self.llm).judge_new_page(
                device_id, app, page_id, [], after_visible, session.owner_id)
            if judge.get("is_new_page"):
                new_id = needed or f"{app}_sub_{len(meta_repo.get_pages(app))}"
                Page.create_page(self.llm, device_id, app, new_id,
                                 name=needed, owner=session.owner_id)
                log.log_execute("新页即建", from_page=page_id, new_page=new_id)
        except Exception as e:
            log.log_warn("EXPLORE", f"新页即建失败 page={page_id} error={e}")


class ExecuteAppLike:
    """复用于创建 LLMClassCall（避免循环 import）"""
    @staticmethod
    def _make_llm() -> LLMClassCall:
        return ExecuteApp._make_llm()
