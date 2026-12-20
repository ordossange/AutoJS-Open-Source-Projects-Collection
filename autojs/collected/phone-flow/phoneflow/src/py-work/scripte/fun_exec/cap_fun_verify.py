"""cap_fun_verify: Fun验证 — 跑fun的探针检查是否生效

入参:
  device_id: string  — 设备数字ID
  app_id: string     — App ID
  fun_id: int        — meta_fun.fun_id

出参:
  {ok: bool, fun_id: int, valid: bool, result: string}

使用范例:
  python3 cap_fun_verify.py test0 示例App 51
"""

import sys, json, subprocess, os

_INFRA = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
if _INFRA not in sys.path:
    sys.path.insert(0, _INFRA)
from bootstrap import infra_script, log_info, log_warn, log_error
CMD_META = infra_script("meta", "cmd_meta.py")


def _run(script, *args, timeout=30):
    try:
        r = subprocess.run(["python3", script] + list(args), capture_output=True, text=True, timeout=timeout)
        if r.returncode != 0:
            return {"ok": False, "error": r.stderr[:200]}
        return json.loads(r.stdout) if r.stdout else {"ok": False, "error": "no output"}
    except Exception as e:
        return {"ok": False, "error": str(e)[:200]}


def cap_fun_verify(device_id, app_id, fun_id):
    log_info("VERIFY", "cap_fun_verify", device_id, app_id, fun_id)
    fun_id = int(fun_id)
    
    # 读fun探针
    r = _run(CMD_META, "get-probe", "fun", str(fun_id), timeout=10)
    if not r.get("ok"):
        print(json.dumps({"ok": False, "valid": False, "error": r.get("error", "get-probe failed")}))
        return
    
    probe = r.get("probe", "")
    if not probe:
        print(json.dumps({"ok": False, "valid": False, "error": f"fun {fun_id} has no probe"}))
        return
    
    # probe-point验证
    r2 = _run(CMD_META, "probe-point", device_id, app_id, "fun", str(fun_id), timeout=30)
    result = r2.get("result", "")
    is_yes = "YES" in str(result) or r2.get("result") == "YES"
    
    print(json.dumps({
        "ok": r2.get("ok", False),
        "fun_id": fun_id,
        "valid": is_yes,
        "result": r2.get("result", ""),
        "error": r2.get("error", "")
    }))


if __name__ == "__main__":
    if len(sys.argv) < 4:
        print("usage: cap_fun_verify.py <device_id> <app_id> <fun_id>")
        sys.exit(1)
    cap_fun_verify(sys.argv[1], sys.argv[2], sys.argv[3])
