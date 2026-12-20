"""
PhoneFlow Action Manager — 设备操作管理
替代原 task.py, 基于新表 device_action + device_action_gate

用法: python3 cmd_action.py {命令} [参数...]

gate:
  lock {device_id} {dialogue|schedule} {owner_id} {task_name} [timeout_sec]
  unlock {device_id} {owner_id}
  status {device_id}
  gate-list

device:
  submit {device_id} {script} {owner_id}
  stop {device_id} {script_id} {owner_id}
  perceive {device_id}
  get-running {device_id}
"""
import sys, json, time, os, sqlite3, subprocess

_INFRA = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
if _INFRA not in sys.path:
    sys.path.insert(0, _INFRA)
from bootstrap import PROJECT_ROOT, infra_script, log_info, log_warn, log_error
DEVICE_PY = infra_script("device", "util_device.py")
DB_PATH = os.environ.get("PHONEFLOW_DB_PATH", os.path.join(PROJECT_ROOT, "data", "phoneflow.db"))
DEFAULT_TIMEOUT = 7200
WHITELIST = ("perceive", "get-running")
WHITELIST = ("perceive", "get-running")

# ═══════════════════════════════════════════════
# 统一结果变量 $p.__result__
# ═══════════════════════════════════════════════
RESULT_VAR = "$p.__result__"


def _build_output_wrapper(mode, action_type=""):
    """在脚本末尾追加输出包装器，按场景选择输出格式。
    
    sync     → Result:{...}
    async    → [BIZ] JOB_DONE:{...(含 jobId, actionId)}
    自动注入 $p.job_id、$p.action_id（若有）到输出中供 ws_watch 解析。
    """
    _rv = RESULT_VAR
    if mode == "async":
        # 用列表 + join 避免 f-string 嵌套引号问题
        parts = []
        parts.append(f'\nif(typeof {_rv}!=="undefined"){{')
        parts.append(f'var __jd={_rv};')
        parts.append('if(typeof $p!=="undefined"){')
        parts.append('if($p.job_id)__jd.jobId=$p.job_id;')
        parts.append('if($p.action_id)__jd.actionId=$p.action_id;else if(typeof $params!=="undefined"&&$params.action_id)__jd.actionId=$params.action_id;')
        parts.append('}')
        parts.append(f'console.log("[BIZ] JOB_DONE:"+JSON.stringify(__jd));')
        parts.append('}')
        suffix = ''.join(parts)
    else:
        suffix = f'\nif(typeof {_rv}!=="undefined"){{console.log("Result:"+JSON.stringify({_rv}));}}'
    return suffix
def _inject_vars(script, params):
    """统一注入 $p 初始化(总是) + 参数注入(若有)。
    
    保证脚本内 $p.__result__ 始终可用(消除无参数时 ReferenceError → Result 丢失)。
    直接设置全局变量（不包 IIFE，AutoJS 作用域穿透不可靠）
    """
    lines = ['if(typeof $p==="undefined"){$p={};}']
    if params and isinstance(params, dict):
        inject = params.get("inject", {})
        if inject:
            lines.append(f'$p.__params__={json.dumps(inject, ensure_ascii=False)};')
            for key, value in inject.items():
                val_json = json.dumps(value, ensure_ascii=False)
                lines.append(f'$p.{key}={val_json};')
            # 向后兼容 $params（旧脚本依赖它）
            lines.append('$params = $p.__params__;')
    return '\n'.join(lines) + '\n' + script


def _standardize_response(raw_result, mode):
    """将原始返回标准化为统一 response 格式"""
    result = {"status": "success", "summary": "", "error": "", "data": {}}
    if raw_result:
        result["status"] = "success" if raw_result.get("ok", raw_result.get("ack", False)) else "failed"
        result["error"] = raw_result.get("error", "")
        # 尝试从 result.result 提取 $p.__result__
        rr = raw_result.get("result", {})
        if isinstance(rr, dict):
            result["status"] = rr.get("status", result["status"])
            result["summary"] = rr.get("summary", "")
            result["error"] = rr.get("error", result["error"])
            result["data"] = rr.get("data", {})
    return result




def now():
    return time.strftime("%Y-%m-%d %H:%M:%S", time.localtime())


def get_db():
    conn = sqlite3.connect(str(DB_PATH))
    conn.row_factory = sqlite3.Row
    return conn


def _gen_action_id():
    """生成全局唯一 action_id: {timestamp}_{hash8}"""
    ts = str(int(time.time() * 1000))
    h = hex(abs(hash(ts + str(time.time_ns()))))[2:10]
    return f"{ts}_{h}"


def _gen_gate_id(device_id):
    ts = str(int(time.time() * 1000))
    h = hex(abs(hash(ts)))[2:6]
    return f"gt_{device_id}_{ts[-6:]}{h}"


# ═══════════════════════════════════════════════
# Gate 操作 (追加写入)
# ═══════════════════════════════════════════════

def cmd_lock(device_id, scene_type, owner_id, task_name, timeout_sec=""):
    if not device_id or not device_id.strip():
        print(json.dumps({"ok": False, "error": "device_id \u5fc5\u987b\u4e3a\u6570\u5b57ID\uff08\u5982 58\uff09", "received": device_id}))
        return
    timeout_sec = int(timeout_sec) if timeout_sec else DEFAULT_TIMEOUT
    expires = time.strftime("%Y-%m-%d %H:%M:%S", time.localtime(time.time() + timeout_sec))
    conn = get_db()

    try:
        # 查当前是否有活跃锁
        cur = conn.execute(
            "SELECT gate_id, scene_type, owner_id, expires_at FROM device_action_gate "
            "WHERE device_id=? AND status='locked' AND expires_at>=?",
            (device_id, now())
        ).fetchone()

        if cur:
            # 同owner → 续期
            if cur["owner_id"] == owner_id:
                conn.execute(
                    "UPDATE device_action_gate SET expires_at=?, unlocked_at=? WHERE gate_id=?",
                    (expires, now(), cur["gate_id"])
                )
                # 新gate记录 (续期=关旧开新)
                gate_id = _gen_gate_id(device_id)
                conn.execute(
                    "INSERT INTO device_action_gate(gate_id,device_id,scene_type,owner_id,"
                    "task_name,status,locked_at,expires_at) VALUES(?,?,?,?,?,?,?,?)",
                    (gate_id, device_id, scene_type, owner_id, task_name, "locked", now(), expires)
                )
                conn.commit()
                print(json.dumps({"ok": True, "action": "renew", "gate_id": gate_id, "expires_at": expires}))
                return
            else:
                conn.close()
                print(json.dumps({"ok": False, "error": "device_busy",
                                  "by": cur["scene_type"], "owner": cur["owner_id"],
                                  "expires_at": cur["expires_at"]}))
                return

        # 空闲 → 直接 lock
        gate_id = _gen_gate_id(device_id)
        conn.execute(
            "INSERT INTO device_action_gate(gate_id,device_id,scene_type,owner_id,"
            "task_name,status,locked_at,expires_at) VALUES(?,?,?,?,?,?,?,?)",
            (gate_id, device_id, scene_type, owner_id, task_name, "locked", now(), expires)
        )
        conn.commit()
        print(json.dumps({"ok": True, "action": "lock", "gate_id": gate_id, "expires_at": expires}))
    except Exception as e:
        print(json.dumps({"ok": False, "error": str(e)}), flush=True)
    finally:
        conn.close()


def cmd_unlock(device_id, owner_id):
    if not device_id or not device_id.strip():
        print(json.dumps({"ok": False, "error": "device_id \u5fc5\u987b\u4e3a\u6570\u5b57ID\uff08\u5982 58\uff09", "received": device_id}))
        return
    conn = get_db()
    try:
        cur = conn.execute(
            "SELECT gate_id FROM device_action_gate "
            "WHERE device_id=? AND owner_id=? AND status='locked' AND expires_at>=?",
            (device_id, owner_id, now())
        ).fetchone()
        if not cur:
            conn.close()
            print(json.dumps({"ok": False, "error": "无权解锁或设备未锁"}))
            return

        conn.execute(
            "UPDATE device_action_gate SET status='unlocked', unlocked_at=? WHERE gate_id=?",
            (now(), cur["gate_id"])
        )
        conn.commit()
        print(json.dumps({"ok": True, "action": "unlock", "gate_id": cur["gate_id"]}))
    except Exception as e:
        print(json.dumps({"ok": False, "error": str(e)}), flush=True)
    finally:
        conn.close()


def cmd_status(device_id):
    if not device_id or not device_id.strip():
        print(json.dumps({"ok": False, "error": "device_id \u5fc5\u987b\u4e3a\u6570\u5b57ID\uff08\u5982 58\uff09", "received": device_id}))
        return
    conn = get_db()
    row = conn.execute(
        "SELECT gate_id, scene_type, owner_id, task_name, locked_at, expires_at "
        "FROM device_action_gate WHERE device_id=? AND status='locked' AND expires_at>=?",
        (device_id, now())
    ).fetchone()
    conn.close()
    if row:
        print(json.dumps({"locked": True, "gate_id": row["gate_id"],
                          "scene_type": row["scene_type"], "owner_id": row["owner_id"],
                          "task_name": row["task_name"],
                          "locked_at": row["locked_at"], "expires_at": row["expires_at"]},
                         ensure_ascii=False))
    else:
        print(json.dumps({"locked": False, "device_id": device_id}))


def cmd_gate_list():
    conn = get_db()
    rows = conn.execute(
        "SELECT gate_id, device_id, scene_type, owner_id, task_name, locked_at, expires_at "
        "FROM device_action_gate WHERE status='locked' AND expires_at>=? ORDER BY device_id",
        (now())
    ).fetchall()
    conn.close()
    result = [dict(r) for r in rows]
    print(json.dumps(result, ensure_ascii=False))


# ═══════════════════════════════════════════════
# 设备操作
# ═══════════════════════════════════════════════

def _require_lock(device_id, owner_id):
    """校验是否有锁 (白名单除外)"""
    conn = get_db()
    row = conn.execute(
        "SELECT gate_id FROM device_action_gate "
        "WHERE device_id=? AND owner_id=? AND status='locked' AND expires_at>=?",
        (device_id, owner_id, now())
    ).fetchone()
    conn.close()
    return row["gate_id"] if row else None


def _check_device_executed(device_id, timeout=35):
    """超时后查 device_logs 确认脚本是否实际在设备执行('开始运行')。避免超时误判(超时≠未执行)"""
    try:
        import sqlite3
        conn = sqlite3.connect(DB_PATH, timeout=5)
        _window = "-%d seconds" % (int(timeout) + 15)  # 修饰符单独格式化, 避免与sqlite占位符?冲突
        row = conn.execute(
            "SELECT COUNT(*) FROM device_logs WHERE device_id=? AND log_text LIKE '%开始运行%' "
            "AND log_ts >= datetime('now','localtime',?)",
            (device_id, _window)).fetchone()
        conn.close()
        return bool(row and row[0] > 0)
    except Exception:
        return False


def _device_run(device_id, script, mode="sync", timeout=35, command="", action_id="", tag="auto"):
    """调 util_device.py submit 执行并返回结果。超时返回 executed(查 device_log)区分真失败vs仅回传超时"""
    env = os.environ.copy()
    env["PHONEFLOW_DB_PATH"] = DB_PATH
    if mode == "async":
        timeout = 10  # async 只等 ACK
    try:
        r = subprocess.run(
            ["python3", DEVICE_PY, command if command else "run", device_id, script, "", str(timeout) if mode == "sync" else "", action_id, tag],
            capture_output=True, text=True, timeout=timeout + 10, env=env
        )
        if r.returncode == 0 and r.stdout.strip():
            try:
                return json.loads(r.stdout.strip())
            except:
                return {"ok": False, "error": f"parse error: {r.stdout[:200]}"}
        return {"ok": False, "error": f"util_device.py exit {r.returncode}: {r.stderr[:200]}"}
    except subprocess.TimeoutExpired:
        # 超时不立即判失败: 查 device_log 确认脚本是否实际执行(executed)
        executed = _check_device_executed(device_id, timeout)
        return {"ok": False, "error": "timeout", "executed": executed, "status": "timeout",
                "hint": "executed=true 表示脚本已实际执行仅回传超时(查 device_log Result); false 表示下发未达"}
    except FileNotFoundError:
        return {"ok": False, "error": f"util_device.py not found: {DEVICE_PY}"}


def _device_op(device_id, action, owner_id="", script="", script_id="", mode="sync", params=None):
    """通用设备操作: 校验锁 → 注入$p → INSERT device_action → 调util_device.py → 标准化结果"""
    if not device_id or not device_id.strip():
        log_error("ACTION", "device_id非数字", action=action, received=str(device_id))
        print(json.dumps({"ok": False, "error": "device_id \u5fc5\u987b\u4e3a\u6570\u5b57ID\uff08\u5982 58\uff09\uff0c\u6536\u5230: \"" + str(device_id) + "\""}))
        return

    # 解析 params（支持 JSON 字符串或 dict）
    if isinstance(params, str):
        try:
            params = json.loads(params) if params else {}
        except json.JSONDecodeError:
            log_error("ACTION", "params JSON解析失败", device_id=device_id, action=action)
            print(json.dumps({"ok": False, "error": "params JSON \u89e3\u6790\u5931\u8d25: " + params[:100]}))
            return

    gate_id = ""
    # 截图探针为只读操作，不依赖业务锁（params.inject.probe_type=screenshot 时免锁）
    _is_probe_screenshot = (params or {}).get("inject", {}).get("probe_type") == "screenshot"
    if action not in WHITELIST and not _is_probe_screenshot:
        gate_id = _require_lock(device_id, owner_id)
        if not gate_id:
            log_error("ACTION", "无设备锁,拒绝操作", device_id=device_id, action=action, owner=owner_id)
            print(json.dumps({"ok": False, "error": "\u65e0\u6743\u64cd\u4f5c\uff0c\u8bf7\u5148 lock"}))
            return

    # 注入 $p 变量 + 追加输出包装器
    script_final = script or ""
    if action == "submit":
        script_final = _inject_vars(script_final, params)
        script_final += _build_output_wrapper(mode)

    # INSERT device_action（含 params）
    action_id = _gen_action_id()
    conn = get_db()
    action_type = action
    command = "run" if action == "submit" else (action if action in ("stop") else "")
    name = f"auto_{action}_{device_id}_{action_id[-6:]}.js"
    params_json = json.dumps(params, ensure_ascii=False) if params else "{}"

    conn.execute(
        "INSERT INTO device_action(action_id,device_id,gate_id,action_type,"
        "command,script,name,status,owner_id,mode,params) VALUES(?,?,?,?,?,?,?,?,?,?,?)",
        (action_id, device_id, gate_id if gate_id else None,
         action_type, command, script_final, name, "queued", owner_id, mode, params_json)
    )
    conn.commit()
    conn.close()

    # 根据 owner_id 推导脚本标签
    _tag = "auto"
    if owner_id:
        if "keep" in owner_id.lower():
            _tag = "keep"
        elif owner_id.startswith("job_") or "_run_" in owner_id:
            _tag = "job"
        elif owner_id.startswith("session_"):
            _tag = "ai"

    # 调 util_device.py 执行（用注入后的 script_final）
    if action == "submit":
        result = _device_run(device_id, script_final, mode=mode, timeout=35, command="run", action_id=action_id, tag=_tag)
    elif action == "stop":
        result = _device_run(device_id, script_id, mode="sync", timeout=15, command="stop")
    elif action == "perceive":
        try:
            pr = subprocess.run(
                ["python3", DEVICE_PY, "perceive", device_id],
                capture_output=True, text=True, timeout=30, env={**os.environ, **{"PHONEFLOW_DB_PATH": DB_PATH}}
            )
            result = json.loads(pr.stdout) if pr.returncode == 0 and pr.stdout.strip() else {"ok": False, "error": pr.stderr[:200]}
        except Exception as e:
            result = {"ok": False, "error": str(e)[:200]}
    elif action == "get-running":
        result = _device_run(device_id, "", mode="sync", timeout=20, command="getRunning")
    else:
        result = None

    # 标准化结果写入 device_action
    std_result = _standardize_response(result, mode)
    if result:
        conn = get_db()
        conn.execute(
            "UPDATE device_action SET status=?, response=?, error=?, finished_at=? WHERE action_id=?",
            ("completed" if result.get("ok", result.get("ack", False)) else "failed",
             json.dumps({"status": std_result["status"], "result": std_result, "mode": mode}) if result else "",
             result.get("error", "") if not result.get("ok", result.get("ack", False)) else "",
             now(), action_id)
        )
        conn.commit()
        conn.close()

    result = result or {"ok": False, "error": f"{action} \u6267\u884c\u5931\u8d25"}
    result["action_id"] = action_id
    result["_result_detail"] = std_result
    print(json.dumps(result))

# ═══════════════════════════════════════════════
# 入口
# ═══════════════════════════════════════════════

CMDS = {
    "lock": cmd_lock, "unlock": cmd_unlock,
    "status": cmd_status, "gate-list": cmd_gate_list,
    "submit": lambda d, s, o, p="": _device_op(d, "submit", owner_id=o, script=s, mode="sync", params=p),
    "run": lambda d, s, o, p="": _device_op(d, "submit", owner_id=o, script=s, mode="sync", params=p),
    "submit-async": lambda d, s, o, p="": _device_op(d, "submit", owner_id=o, script=s, mode="async", params=p),
    "stop": lambda d, s, o: _device_op(d, "stop", owner_id=o, script_id=s),
    "perceive": lambda d: _device_op(d, "perceive"),
    "get-running": lambda d: _device_op(d, "get-running"),
}

HELP = "用法: python3 cmd_action.py {命令} [参数...]\n\ngate:\n  lock/status/gate-list/unlock\n\ndevice:\n  submit/stop/perceive/get-running"


if __name__ == "__main__":
    if len(sys.argv) < 2 or sys.argv[1] not in CMDS:
        print(HELP, file=sys.stderr)
        sys.exit(1)
    _cmd = sys.argv[1]
    _args = sys.argv[2:]
    log_info("ACTION", f"设备操作: {_cmd}", device_id=_args[0] if _args else "")
    try:
        CMDS[_cmd](*_args)
    except Exception as e:
        log_error("ACTION", f"{_cmd} 执行失败: {e}", device_id=_args[0] if _args else "")
        print(json.dumps({"ok": False, "error": str(e)}))
