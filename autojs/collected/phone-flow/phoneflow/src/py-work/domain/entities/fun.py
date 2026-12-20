"""Fun 领域实体 — 对应 DSL [#Fun]

确定性操作直连 infra:
  - get: meta_repo.get_funs
  - execute: device.submit（含起点页校验，对齐 cap_fun_execute）
"""

from ..infrastructure.db import meta_repo
from ..infrastructure import device
from ..infrastructure.log import info, warn


class Fun:
    def __init__(self, fun_id: int):
        self.fun_id = int(fun_id)
        self._def = None

    # ── 类方法 ──

    @classmethod
    def load(cls, fun_id: int) -> "Fun":
        return cls(fun_id)

    @classmethod
    def get_by_id(cls, fun_id: int) -> dict:
        """查 fun 定义（return dict）"""
        funs = meta_repo.get_funs("fun", fun_id)
        return funs[0] if funs else {}

    @classmethod
    def create_fun(cls, llm, device_id, app, page_id, desc, ref_element="", owner=""):
        """建 fun（ X8/X17 拆解：业务设计🧠→生成action🧠→执行验证✅→落库✅）
        返回 {ok, fun_id, script, error}
        """
        from ..capabilities import generation
        from ..infrastructure import log as _log

        _log.log_execute("create_fun开始", page=page_id, desc=desc)
        # ① 业务设计 + 生成 action（LLM L8）
        action_r = generation.gen_action(
            llm, intent=desc, fun_type="operation",
            context={"ref_element": ref_element or "", "uixml": {}},
        )
        script = action_r.get("script", "")
        if not script:
            _log.log_warn("EXPLORE", f"create_fun 生成失败 desc={desc} err={action_r.get('error')}")
            return {"ok": False, "fun_id": 0, "error": action_r.get("error", "生成失败")}

        # ② 执行验证（探索即执行: 验证通过=操作完成）
        if device_id and owner:
            result = device.submit(device_id, script, owner, timeout=30)
            _log.log_execute("create_fun执行", page=page_id, desc=desc, ok=result.get("ok"))
            if not result.get("ok"):
                return {"ok": False, "fun_id": 0, "error": result.get("error", "执行失败")}

        # ③ 落库（verified）
        fun_id = meta_repo.add_fun(page_id, {
            "name": desc[:30], "description": desc, "fun_type": "operation",
            "action": script, "app_id": app, "explore_status": "verified",
        })
        _log.log_execute("create_fun完成", page=page_id, fun_id=fun_id, desc=desc)
        return {"ok": True, "fun_id": fun_id, "script": script}

    # ── 实例方法 ──

    def get(self) -> dict:
        """查 fun 定义"""
        if self._def is None:
            self._def = self.get_by_id(self.fun_id)
        return self._def or {}

    def execute(self, device_id: str, owner: str) -> dict:
        """执行 fun（E11）— device.submit + 内置验证。
        起点页校验: 导航 fun 且声明 page_id 时, 执行前 probe_line 校验当前页。
        """
        f = self.get()
        action = f.get("l2_action") or f.get("action") or ""
        fun_type = f.get("fun_type", "operation")
        if not action:
            return {"ok": False, "error": f"fun {self.fun_id} has no action"}

        # 起点页校验（对齐 cap_fun_execute  治理）
        page_id = f.get("page_id", "")
        target_page = f.get("target_page", "")
        app_id = f.get("app_id", "")
        if page_id and target_page and app_id:
            r = probe_line_for_fun(device_id, app_id, owner)
            if r.get("ok") and page_id not in r.get("hits", []):
                warn("ACTION", f"起点页不符, 拒绝执行 fun={self.fun_id}",
                     expect_page=page_id, current_hits=r.get("hits"))
                return {"ok": False, "reason": "start_page_mismatch",
                        "error": f"起点页不符: 期望 {page_id}, 当前 {r.get('hits')}"}

        result = device.submit(device_id, action, owner, timeout=35)
        if not result.get("ok"):
            return result
        # 解析 $p.__result__（内置验证结果）
        return _parse_fun_result(result)

    @property
    def page_id(self) -> str:
        return self.get().get("page_id", "") or ""

    @property
    def app_id(self) -> str:
        return self.get().get("app_id", "") or ""

    @property
    def target_page(self) -> str:
        return self.get().get("target_page", "") or ""

    @property
    def name(self) -> str:
        return self.get().get("name", "") or ""


def probe_line_for_fun(device_id, app_id, owner=""):
    """fun 起点页校验用的 probe_line（从 meta_repo 取探针）"""
    app_probe = meta_repo.get_app_probe(app_id)
    if not app_probe:
        return {"ok": False, "error": "app probe not found"}
    pages = meta_repo.get_pages(app_id)
    page_probes = [(p["page_id"], p.get("l2_probe", "")) for p in pages]
    return device.probe_line(device_id, app_probe, page_probes, owner=owner)


def _parse_fun_result(result: dict) -> dict:
    """解析 submit 结果中的 $p.__result__ → {ok, data, error}"""
    import re
    raw = result.get("result", {}).get("raw", "") if isinstance(result.get("result"), dict) else str(result.get("result", ""))
    m = re.search(r'Result:\s*(\{[\s\S]*\})', raw or "")
    if not m:
        return {"ok": True, "result": result, "data": None}   # 脚本成功但无结构化结果
    try:
        import json
        d = json.loads(m.group(1))
        return {"ok": bool(d.get("ok", True)), "data": d.get("data"), "error": d.get("error"),
                "result": result}
    except Exception:
        return {"ok": True, "result": result, "data": None}
