"""Page 领域实体 — 对应 DSL [#Page]

确定性操作直连 infra:
  - create_page: 建页（add-page + 探针 + 单页命中验证 + 互斥快检 hits==1）
  - recognize / get_funs / set_status: 页面状态

LLM 叶子（L7）: gen_probe 生成探针（建页时）
"""

from ..infrastructure.db import meta_repo
from ..infrastructure import device
from ..infrastructure.log import info, warn
from ..capabilities import recognition
from ..llm.llm_call import LLMClassCall


class Page:
    def __init__(self, page_id: str):
        self.page_id = page_id

    # ── 类方法 ──

    @classmethod
    def create_page(cls, llm: LLMClassCall, device_id: str, app_id: str, page_id: str,
                    name: str = "", description: str = "", owner: str = "") -> "Page":
        """建页（X11）— 确定性骨架 + gen_probe LLM + 互斥快检"""
        from ..capabilities import generation

        # 落库
        meta_repo.add_page(page_id, app_id, name or page_id, description)

        # 页面语义理解（L6 understand_page LLM 叶子）→ 更新页面描述
        plane_ctx = _plane_ctx(device_id, owner)
        try:
            semantic = llm.call(
                "[#Recognition].[!understand_page]",
                {"device": device_id, "page": page_id, "xml": plane_ctx.get("xmlPreview", "")[:1500],
                 "screenshot": None},
            )
            if semantic.get("ok"):
                page_sem = (semantic.get("data") or {}).get("page_semantics")
                if page_sem:
                    _desc = str(page_sem)[:200]
                    _update_page_desc(page_id, name or page_id, _desc)
                    info("EXPLORE", f"建页语义理解 page={page_id} desc={_desc[:50]}")
        except Exception as e:
            warn("EXPLORE", f"页面语义理解失败 page={page_id} error={e}")

        # 探针生成（LLM 叶子 L7）
        plane = plane_ctx
        probe_res = generation.gen_probe(
            llm, "page", page_id,
            {"uixml": plane, "elements": meta_repo.get_page(page_id).get("ui_elements", [])},
        )
        script = probe_res.get("script", "")
        if not script:
            warn("EXPLORE", f"建页探针生成失败 page={page_id} reason={probe_res.get('error')}")
        else:
            meta_repo.set_page_probe(page_id, script)

        # 单页命中验证（probe-point 期望 YES）
        probe_expr = meta_repo.get_page_probe(page_id)
        if probe_expr:
            hit = device.probe_point(device_id, probe_expr, owner)
            info("EXPLORE", f"建页探针单页命中 page={page_id} result={hit}")
            if hit != "YES":
                warn("EXPLORE", f"建页探针未命中 page={page_id} result={hit}")

            # 互斥快检（hits==1，防 /）
            r = recognition.probe_line(device_id, app_id, owner)
            if r.get("ok"):
                hits = r.get("hits", [])
                if page_id in hits and len(hits) == 1:
                    info("EXPLORE", f"探针互斥快检通过 page={page_id} hits={hits}")
                else:
                    warn("EXPLORE", f"探针互斥快检失败 page={page_id} hits={hits}（multi/miss 需重建探针）")

        meta_repo.set_page_status(page_id, "discovered")
        return cls(page_id)

    # ── 实例方法 ──

    def get(self) -> dict:
        return meta_repo.get_page(self.page_id)

    def set_status(self, status: str):
        meta_repo.set_page_status(self.page_id, status)

    def set_probe(self, script: str):
        meta_repo.set_page_probe(self.page_id, script)

    def get_funs(self) -> list:
        return meta_repo.get_funs("page", self.page_id)


def _plane_ctx(device_id, owner=""):
    """取当前页现场（probe_plane XML 摘要）供探针生成"""
    from ..capabilities import perception
    plane = perception.probe_plane(device_id, owner)
    if plane.get("ok"):
        return {"xmlPreview": plane.get("xmlPreview", ""),
                "visibleTexts": plane.get("visibleTexts", [])}
    return {}


def _update_page_desc(page_id, name, desc):
    """更新页面描述（understand_page 语义结果写入 meta_page.l1_description）"""
    from ..infrastructure.db import get_db
    conn = get_db()
    conn.execute("UPDATE meta_page SET l1_description=?, updated_at=datetime('now','localtime') WHERE page_id=?",
                 (desc, page_id))
    conn.commit()
    conn.close()
