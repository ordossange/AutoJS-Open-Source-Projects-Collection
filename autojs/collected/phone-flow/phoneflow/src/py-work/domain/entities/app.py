"""App 领域实体 — 对应 DSL [#App]

确定性操作直连 infra:
  - exists / list: meta_repo.get_apps
  - get_nav_map: meta_repo.regenerate_nav_map
  - identify: device.submit（app.getPackageName）
  - get_open_fun / get_close_fun: meta_repo.get_funs
"""

from ..infrastructure.db import meta_repo
from ..infrastructure import device


class App:
    def __init__(self, app_id: str):
        self.app_id = app_id

    # ── 类方法 ──

    @classmethod
    def exists(cls, app_id: str) -> bool:
        """判断 app 是否已注册（X2）"""
        return any(a.get("app_id") == app_id for a in meta_repo.get_apps())

    @classmethod
    def list(cls) -> list:
        """列出已注册 app"""
        return meta_repo.get_apps()

    # ── 实例方法 ──

    def get_nav_map(self) -> str:
        """取导航图（E5）— return nav_map 文本（并回写 meta_app.l1_nav_map）"""
        return meta_repo.regenerate_nav_map(self.app_id)

    def identify(self, device_id: str, app_name: str, owner: str) -> str:
        """app 身份识别 package（X5）"""
        script = 'var pkg=app.getPackageName("' + app_name + '"); $p.__result__={status:"success",data:{pkg:pkg}};'
        r = device.submit(device_id, script, owner)
        if r.get("ok"):
            import re
            raw = r.get("result", {}).get("raw", "") if isinstance(r.get("result"), dict) else str(r.get("result", ""))
            m = re.search(r'Result:\s*(\{[\s\S]*\})', raw or "")
            if m:
                try:
                    import json
                    return (json.loads(m.group(1)).get("data", {}) or {}).get("pkg", "") or ""
                except Exception:
                    pass
        return ""

    def get_open_fun(self) -> int:
        """查 app 级打开 fun"""
        for f in meta_repo.get_funs("app", self.app_id):
            if f.get("fun_type") == "app_open":
                return int(f.get("fun_id", 0))
        return 0

    def get_close_fun(self) -> int:
        for f in meta_repo.get_funs("app", self.app_id):
            if f.get("fun_type") == "app_close":
                return int(f.get("fun_id", 0))
        return 0

    def add_app(self, package="", description="", profile="", stage="created"):
        """注册 app（X7）"""
        return meta_repo.add_app(self.app_id, package, description, profile, stage)
