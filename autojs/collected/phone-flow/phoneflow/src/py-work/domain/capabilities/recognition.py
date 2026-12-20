"""Recognition 能力 — 对应 DSL [#Recognition]

确定性（E3/E19）直连 infra:
  - recognize_page_l1: probe_line 探针矩阵
  - probe_line / probe_point: 探针执行

LLM 叶子（L3）:
  - recognize_page_l2: 全量感知识别（探索/排查态）
"""

from ..infrastructure import device
from ..infrastructure.db import meta_repo
from ..llm.llm_call import LLMClassCall


def probe_line(device_id: str, app_id: str, owner: str = "") -> dict:
    """探针矩阵（probe-line）→ {ok, app_hit, hits...}
    owner: 设备锁 owner（执行态传 session.owner_id；无锁/只读场景留空）
    """
    app_probe = meta_repo.get_app_probe(app_id)
    if not app_probe:
        return {"ok": False, "error": "app probe not found"}
    pages = meta_repo.get_pages(app_id)
    page_probes = [(p["page_id"], p.get("l2_probe", "")) for p in pages]
    return device.probe_line(device_id, app_probe, page_probes, owner=owner)


def probe_point(device_id: str, probe_expr: str, owner: str = "") -> str:
    """单探针 → YES/NO"""
    return device.probe_point(device_id, probe_expr, owner=owner)


def recognize_page_l1(device_id: str, app_id: str, owner: str = "") -> dict:
    """L1 探针矩阵识别（E3）— 确定性
    返回 {ok, hit, app_hit, current_page, hits, popups}
    """
    r = probe_line(device_id, app_id, owner)
    if not r.get("ok"):
        if "app probe not found" in str(r.get("error", "")):
            return {"ok": True, "hit": "app_unknown", "app_hit": False,
                    "current_page": None, "hits": [], "popups": []}
        return {"ok": False, "hit": "error", "error": r.get("error")}

    hits = r.get("hits", [])
    app_hit = r.get("app_hit", False)
    if len(hits) == 1:
        return {"ok": True, "hit": "single", "app_hit": app_hit,
                "current_page": hits[0], "hits": hits, "popups": []}
    if len(hits) >= 2:
        return {"ok": True, "hit": "multi", "app_hit": app_hit,
                "current_page": None, "hits": hits, "popups": []}
    return {"ok": True, "hit": "miss", "app_hit": app_hit,
            "current_page": None, "hits": [], "popups": []}


def recognize_page_l2(llm: LLMClassCall, device_id: str, app_id: str, reason: str,
                      probe_plane: dict, **kw) -> dict:
    """L2 全量感知识别（L3 LLM 叶子）— 探索/排查态"""
    return llm.call(
        "[#Recognition].[!recognize_page_l2]",
        {"device": device_id, "app": app_id, "reason": reason, "probe_plane": probe_plane},
        context={"probe_plane": probe_plane}, **kw,
    )
