"""cap_popup_discovery: 弹窗发现 — 识别未知弹窗→注册→建关闭fun

入参:
  device_id: string  — 设备数字ID
  app_id: string     — App ID
  page_id: string    — 当前页面ID(可能未知)
  perceive_dir: string — perceive数据目录(probe-plane输出)

出参:
  {ok: bool, popup_id: int, popup_name: string}

过程:
  ① LLM分析屏数据 → 识别弹窗区域+按钮
  ② add-popup(注册弹窗)
  ③ 对每个关闭方式 add-fun(popup_close_id)
"""

import sys, json, subprocess, os, re

_INFRA = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
if _INFRA not in sys.path:
    sys.path.insert(0, _INFRA)
from bootstrap import infra_script
CMD_META = infra_script("meta", "cmd_meta.py")


def _run(script, *args, timeout=15):
    try:
        r = subprocess.run(["python3", script] + list(args), capture_output=True, text=True, timeout=timeout)
        if r.returncode != 0:
            return {"ok": False, "error": r.stderr[:200]}
        return json.loads(r.stdout) if r.stdout else {"ok": False, "error": "no output"}
    except Exception as e:
        return {"ok": False, "error": str(e)[:200]}


def cap_popup_discovery(device_id, app_id, page_id, perceive_dir=""):
    # 这个能力由LLM在编排层调用。
    # LLM先分析perceive数据 → 确定弹窗名、scope、trigger、probe、关闭按钮
    # 然后调add-popup + add-fun
    # 
    # 因为弹窗识别依赖LLM语义判断，这个cap_只做录入操作
    # 实际的"识别"由编排层的LLM调用前完成
    
    # 如果有perceive_dir，提取可见文本帮助LLM判断
    popup_info = {}
    if perceive_dir:
        layout_file = os.path.join(perceive_dir, "cache_dir", "layout.xml")
        if os.path.exists(layout_file):
            with open(layout_file) as f:
                content = f.read()
            # 找dialog/overlay相关结构
            dialogs = re.findall(r'text="([^"]{2,30})"', content)
            popup_info["visible_texts"] = list(set(dialogs))[:30]
    
    print(json.dumps({
        "ok": True,
        "note": "LLM should analyze perceive data first, then call add-popup + add-fun",
        "popup_info": popup_info,
        "add_popup_cmd": "python3 cmd_meta.py add-popup " + json.dumps({"app_id": app_id, "name": "...", "scope_type": "page|app", "page_id": page_id, "trigger_type": "auto|fun", "trigger_probe": "...", "description": "..."}),
        "add_fun_cmd": "python3 cmd_meta.py add-fun " + page_id + " " + json.dumps({"name": "弹窗关闭-xxx", "fun_type": "operation", "action": "clickJS", "popup_close_id": "{popup_id}"}),
    }, ensure_ascii=False))


if __name__ == "__main__":
    if len(sys.argv) < 4:
        print("usage: cap_popup_discovery.py <device_id> <app_id> <page_id> [perceive_dir]")
        sys.exit(1)
    perceive_dir = sys.argv[4] if len(sys.argv) >= 5 else ""
    cap_popup_discovery(sys.argv[1], sys.argv[2], sys.argv[3], perceive_dir)
