"""cap_popup_close: 弹窗关闭 — 三段式关闭流程

触发场景:
  页面识别发现弹窗命中(popup.hit=true)时调用

入参:
  device_id: string — 设备数字ID
  popup_id: int    — meta_popup.popup_id
  app_id: string   — App标识(必填, 用于probe-popup-line)
  owner_id: string — 当前会话owner

出参:
  {ok: bool, closed: bool, popup_id: int}

过程:
  ① get-funs-by-popup → 取关闭fun列表(按priority排序)
  ② 逐个执行fun.action → submit到设备
  ③ 每步后 probe-popup-line → verify是否关掉
  ④ 关掉 → 返回closed=true
  ⑤ 全部失败 → 返回closed=false

使用范例:
  python3 cap_popup_close.py 58 2 示例App session_xxx
"""

import sys, json, time, os, subprocess

_INFRA = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
if _INFRA not in sys.path:
    sys.path.insert(0, _INFRA)
from bootstrap import infra_script, log_info, log_warn, log_error
CMD_ACTION = infra_script("device", "cmd_action.py")
CMD_META = infra_script("meta", "cmd_meta.py")


def _run(script, *args, timeout=30):
    try:
        r = subprocess.run(["python3", script] + list(args), capture_output=True, text=True, timeout=timeout)
        if r.returncode != 0:
            return {"ok": False, "error": r.stderr[:200]}
        return json.loads(r.stdout) if r.stdout else {"ok": False, "error": "no output"}
    except subprocess.TimeoutExpired:
        return {"ok": False, "error": "timeout"}
    except json.JSONDecodeError as e:
        return {"ok": False, "error": "json: " + str(e)[:100], "raw": r.stdout[:200] if 'r' in dir() else ""}
    except Exception as e:
        return {"ok": False, "error": str(e)[:200]}


def cap_popup_close(device_id, popup_id, app_id, owner_id="probe_check"):
    log_info("POPUP", "cap_popup_close", device_id, popup_id, owner_id)
    popup_id = int(popup_id)
    if not app_id:
        print(json.dumps({"ok": False, "closed": False, "error": "缺少 app_id 参数（cap_popup_close 需显式传 app_id）"}))
        return
    
    # ① 取关闭fun列表
    funs_r = _run(CMD_META, "get-funs-by-popup", str(popup_id))
    if not funs_r.get("ok"):
        print(json.dumps({"ok": False, "closed": False, "error": funs_r.get("error", "get-funs failed")}))
        return
    
    funs = funs_r.get("funs", [])
    if not funs:
        print(json.dumps({"ok": False, "closed": False, "error": "no close funs for popup", "popup_id": popup_id}))
        return
    
    # ② 逐个执行
    for f in funs:
        action = f.get("action", "")
        fun_id = f.get("fun_id", 0)
        if not action:
            continue
        
        submit_r = _run(CMD_ACTION, "submit", device_id, action, owner_id, timeout=35)
        if not submit_r.get("ok"):
            continue
        
        # ③ 等待后验证
        time.sleep(2)
        verify_r = _run(CMD_META, "probe-popup-line", device_id, app_id, timeout=30)
        hits = verify_r.get("popup_hits", [])
        still_hit = any(h.get("popup_id") == popup_id for h in hits)
        
        if not still_hit:
            print(json.dumps({"ok": True, "closed": True, "popup_id": popup_id, "by_fun_id": fun_id}))
            return
    
    # ④ 全部失败
    print(json.dumps({"ok": False, "closed": False, "popup_id": popup_id, "error": "all close methods failed"}))


if __name__ == "__main__":
    if len(sys.argv) < 4:
        print("usage: cap_popup_close.py <device_id> <popup_id> <app_id> [owner_id]")
        sys.exit(1)
    owner = sys.argv[4] if len(sys.argv) >= 5 else "probe_check"
    cap_popup_close(sys.argv[1], sys.argv[2], sys.argv[3], owner)
