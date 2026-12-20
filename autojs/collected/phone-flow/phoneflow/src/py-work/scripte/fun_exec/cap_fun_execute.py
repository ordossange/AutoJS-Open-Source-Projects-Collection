"""cap_fun_execute — Fun执行：按fun_id提交action到设备

能力名: cap-fun-execute
触发场景:
  适用: 知道fun_id，需要执行一个已知操作时；execute模式的③.4执行节点
  不适用: fun不存在时（应先走 algo_explore_fun v4 生成 fun）；不需要设备操作的纯查询

入参:
  device_id: string  — 设备数字ID（如"58"）
  fun_id: int        — meta_fun.fun_id（如51）
  owner_id: string   — 当前会话owner（用于锁校验）

出参:
  {ok: bool, fun_id: int, action_id: string, result: any,
   return_data: any, error: string}
  说明: 执行fun后按 action 脚本内置前后验证返回的 $p.__result__ 判断生效。
    ok=true  = 脚本执行成功 且 操作生效
    ok=false = 失败(前置不满足/操作未生效/脚本异常), error 带原因
  统一契约 {ok, data, error}: ok 统一判断(2026-08-19, fun 不再有独立探针, 前后验证并入 action)。

使用范例:
  python3 cap_fun_execute.py 58 51 session_783763234_58
"""

import sys, json, subprocess, os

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
    except Exception as e:
        return {"ok": False, "error": str(e)[:200]}


def _parse_script_result(raw):
    """从脚本输出提取 $p.__result__ = {ok, data, error}（统一契约）"""
    import re
    m = re.search(r'Result:\s*(\{[\s\S]*\})', raw or "")
    if m:
        try:
            return json.loads(m.group(1))
        except (json.JSONDecodeError, AttributeError):
            return None
    return None


def _query_device_result(device_id, limit=10):
    """查 device_logs 最近的 Result: JSON (submit 超时后确认脚本实际执行结果)"""
    r = _run(CMD_META, "query-log", device_id, str(limit), timeout=10)
    if isinstance(r, dict) and r.get("ok"):
        import re as _re
        for row in r.get("rows", []):
            text = row.get("text", "") or ""
            m = _re.search(r'Result:\s*(\{[\s\S]*\})', text)
            if m:
                return m.group(1)
    return ""


def _resolve_params(action_or_probe, params_def, args):
    """用 args 替换占位符 {{paramName}}。params_def=fun的l2_params定义, args=调用方传入的参数JSON"""
    if not params_def:
        return action_or_probe
    for p in params_def:
        name = p.get("name")
        if name and ("{{" + name + "}}") in action_or_probe:
            if name not in args:
                if p.get("required"):
                    raise ValueError(f"缺少必填参数: {name}（{p.get('desc','')}，示例: {p.get('example','')}）")
                else:
                    continue  # 可选参数缺省，保留占位符或跳过
            action_or_probe = action_or_probe.replace("{{" + name + "}}", str(args[name]))
    return action_or_probe


def cap_fun_execute(device_id, fun_id, owner_id="probe_check", args_json=None):
    log_info("ACTION", "cap_fun_execute", device_id=device_id, fun_id=fun_id, owner_id=owner_id,
             args_json=args_json)
    fun_id = int(fun_id)
    args = {}
    if args_json:
        try:
            args = json.loads(args_json) if isinstance(args_json, str) else args_json
        except Exception as e:
            print(json.dumps({"ok": False, "fun_id": fun_id, "error": f"args 解析失败: {e}"}))
            return
    params_def = []
    
    # 读fun的action（get-funs 可能返回 list 或 dict，兼容处理）
    r = _run(CMD_META, "get-funs", str(fun_id), timeout=10)
    if isinstance(r, dict) and "error" in r and not isinstance(r.get("funs"), list):
        # 单fun dict（含 fun_id）
        if r.get("fun_id") == fun_id:
            target_fun = r
        else:
            target_fun = None
        funs_list = None
    else:
        funs_list = r if isinstance(r, list) else r.get("funs", [])
        target_fun = None
        if isinstance(funs_list, list):
            for f in funs_list:
                if isinstance(f, dict) and f.get("fun_id") == fun_id:
                    target_fun = f
                    break
    
    log_info("ACTION", "读取fun定义", device_id=device_id, fun_id=fun_id,
             fun_name=target_fun.get("name", target_fun.get("l1_name", "")) if target_fun else None)
    if not target_fun:
        log_error("ACTION", "fun不存在", device_id=device_id, fun_id=fun_id)
        print(json.dumps({"ok": False, "error": f"fun {fun_id} not found"}))
        return
    
    action = target_fun.get("l2_action", target_fun.get("action", ""))
    fun_type = target_fun.get("fun_type", "operation")
    # 🚫 decision 型 fun 不执行设备（LLM 决策逻辑，非 Autojs 脚本），拒绝 cap_fun_execute 执行
    if fun_type == "decision":
        print(json.dumps({"ok": False, "fun_id": fun_id, "error": f"fun {fun_id} is decision-type (LLM推理,不执行设备), 拒绝执行", "fun_type": "decision"}))
        return
    if not action:
        log_error("ACTION", "fun无action", device_id=device_id, fun_id=fun_id)
        print(json.dumps({"ok": False, "error": f"fun {fun_id} has no action"}))
        return

    # ⚠️ 起点页校验（2026-08-28 治理）: 导航 fun（target_page 非空）且声明了 page_id 时,
    #   执行前 probe-line 确认当前页 = fun 起点页, 避免在错误页误点同名元素（multi_hit/误操作）
    _fp_page = target_fun.get("page_id", "")
    _fp_target = target_fun.get("target_page", target_fun.get("l2_target_page", ""))
    _fp_app = target_fun.get("app_id", "")
    if _fp_page and _fp_target and _fp_app:
        log_info("ACTION", "起点页校验", device_id=device_id, fun_id=fun_id,
                 fun_page=_fp_page, fun_target=_fp_target)
        _probe_r = _run(CMD_META, "probe-line", device_id, _fp_app, timeout=30)
        _hits = _probe_r.get("hits", []) if isinstance(_probe_r, dict) else []
        if _fp_page not in _hits:
            log_warn("ACTION", "起点页不符, 拒绝执行", device_id=device_id, fun_id=fun_id,
                     expect_page=_fp_page, current_hits=_hits)
            print(json.dumps({"ok": False, "fun_id": fun_id,
                              "error": f"起点页不符: 期望在 {_fp_page} 页执行, 当前命中 {_hits}; 需先导航到起点页",
                              "reason": "start_page_mismatch", "current_hits": _hits}))
            return

    # 参数化：解析 params 定义 + 用 args 替换 action 占位符
    _params_raw = target_fun.get("params", target_fun.get("l2_params", ""))
    try:
        params_def = _params_raw if isinstance(_params_raw, list) else (json.loads(_params_raw) if _params_raw else [])
    except Exception:
        params_def = []
    if params_def:
        try:
            action = _resolve_params(action, params_def, args)
        except ValueError as _e:
            log_error("ACTION", "参数缺失", device_id=device_id, fun_id=fun_id, error=str(_e))
            print(json.dumps({"ok": False, "fun_id": fun_id, "error": str(_e)}))
            return
    
    # 自动拼接 Result: 结束标记
    # 🚫 修复(2026-08-17 R2根因): data型fun必须输出 $p.__result__ (含data候选列表), 而非 {ok:true} 覆盖
    # 判断"是否有显式 Result 输出"改用"是否含 __result__ 或 Result:"双重检查, 且 data 型强制输出 __result__
    _has_result_export = ("__result__" in action) or ("Result:" in action)
    if not _has_result_export:
        action += '\nconsole.log("Result:"+JSON.stringify($p.__result__||{ok:true}));'
    elif fun_type == "data" and "__result__" in action and "console.log(" not in action:
        # data型若已用 __result__ 但未显式导出, 补导出含data
        action += '\nconsole.log("Result:"+JSON.stringify($p.__result__));'
    
    # 提交action到设备
    log_info("ACTION", "提交fun action到设备", device_id=device_id, fun_id=fun_id, owner=owner_id)
    submit_r = _run(CMD_ACTION, "submit", device_id, action, owner_id, timeout=35)
    # 验证 submit 是否下发成功
    if not submit_r.get("ok"):
        # 超时但脚本已实际执行(executed=true) → 不误判失败, 查 device_log 拿 Result
        if submit_r.get("executed"):
            log_warn("ACTION", "fun action超时但已执行, 查device_log Result", device_id=device_id, fun_id=fun_id)
            _late_raw = _query_device_result(device_id)
            _late_res = _parse_script_result(_late_raw) if _late_raw else None
            if _late_res:
                submit_r = {"ok": True, "result": {"raw": _late_raw}, "action_id": submit_r.get("action_id", ""),
                            "_late": True}
            else:
                print(json.dumps({"ok": False, "fun_id": fun_id,
                                  "error": submit_r.get("error", "submit failed"),
                                  "executed": True,
                                  "hint": "脚本已实际执行但回传超时, device_log 暂无Result, 可重试或查 device_log"}, ensure_ascii=False))
                return
        else:
            log_error("ACTION", "fun action提交失败", device_id=device_id, fun_id=fun_id,
                      error=submit_r.get("error", "submit failed"))
            print(json.dumps({
                "ok": False, "fun_id": fun_id,
                "error": submit_r.get("error", "submit failed")
            }, ensure_ascii=False))
            return
    log_info("ACTION", "fun action提交成功", device_id=device_id, fun_id=fun_id,
             action_id=submit_r.get("action_id",""))

    # 按 action 脚本内置前后验证返回 $p.__result__ 判断生效（fun 不再有独立探针, 统一契约 {ok,data,error}）
    _raw_out = ""
    _res = submit_r.get("result")
    if isinstance(_res, dict):
        _raw_out = _res.get("raw", "")
    script_res = _parse_script_result(_raw_out)
    _ok = bool(script_res.get("ok")) if script_res else bool(submit_r.get("ok", False))
    _err = (script_res.get("error") or "") if script_res else (submit_r.get("error") or "")
    _data = script_res.get("data") if script_res else None

    # data 型 fun: 从 $p.__result__.data 提取候选列表(id+content 等)
    return_data = None
    if fun_type == "data":
        if isinstance(_data, dict):
            return_data = _data.get("candidates") or _data.get("items") or _data.get("list") or _data
        elif isinstance(_data, list):
            return_data = _data

    print(json.dumps({
        "ok": _ok,
        "fun_id": fun_id,
        "action_id": submit_r.get("action_id", ""),
        "result": submit_r.get("result", {}),
        "return_data": return_data,   # data型fun返回的候选列表(id+content); 非data型为null
        "error": _err
    }, ensure_ascii=False))


if __name__ == "__main__":
    if len(sys.argv) < 3:
        print("usage: cap_fun_execute.py <device_id> <fun_id> [owner_id] ['{args_json}']")
        sys.exit(1)
    owner = sys.argv[3] if len(sys.argv) >= 4 else "probe_check"
    args_json = sys.argv[4] if len(sys.argv) >= 5 else None
    cap_fun_execute(sys.argv[1], sys.argv[2], owner, args_json)
