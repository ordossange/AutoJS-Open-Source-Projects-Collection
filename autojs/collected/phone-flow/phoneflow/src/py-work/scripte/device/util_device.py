"""
设备管理脚本 — 脚本操作 + 设备状态 + 界面感知
"""
import sys, json, time, subprocess, re, os
from pathlib import Path

_INFRA = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
if _INFRA not in sys.path:
    sys.path.insert(0, _INFRA)
from bootstrap import PROJECT_ROOT, settings
def _find_project_root():
    _p = os.path.dirname(os.path.abspath(__file__))
    for _ in range(10):
        if os.path.exists(os.path.join(_p, "pyproject.toml")):
            return _p
        _p = os.path.dirname(_p)
        # 从技能目录运行时向上搜不到，用已知项目路径
    for _candidate in [os.path.expanduser("~/phoneflow")]:
        if os.path.exists(os.path.join(_candidate, "pyproject.toml")):
            return _candidate
    return os.path.expanduser("~")
DEFAULT_DB = os.environ.get("PHONEFLOW_DB_PATH", os.path.join(_find_project_root(), "data", "phoneflow.db"))

WS_URL = settings.WS_URL
TOKEN = settings.WS_TOKEN


import uuid
import json
import sqlite3
from pathlib import Path

PHONEFLOW_DB = Path(os.environ.get("PHONEFLOW_DB_PATH", os.path.join(str(PROJECT_ROOT), "data", "phoneflow.db")))

def _validate_did(device_id):
    """校验 device_id 非空（对外统一用设备名称，如 test0）"""
    if not device_id or not device_id.strip():
        raise ValueError(f"device_id 不能为空（用设备名称如 test0），收到: '{device_id}'")

def _gen_action_id():
    ts = int(time.time() * 1000)
    uid = uuid.uuid4().hex[:8]
    return f"{ts}_{uid}"


def _with_retry(fn, max_retries=2, delay=3, retryable_errors=None):
    """通用重试包装：调用 fn() 直到返回 ok 或重试耗尽"""
    if retryable_errors is None:
        retryable_errors = ["WS connect failed", "timeout"]
    for attempt in range(max_retries + 1):
        result = fn()
        if result.get("ok"):
            return result
        error = str(result.get("error", "") or result.get("warning", ""))
        if attempt >= max_retries:
            result["retries"] = attempt
            return result
        if not any(e in error for e in retryable_errors):
            return result  # 不可重试的错误类型
        time.sleep(delay * (attempt + 1))  # 递增等待
    return result


def _send_cmd(device_id, command, script="", timeout=30, send_mode="sync", action_id="", tag="auto"):
    """传输层：WS 发送命令，返回日志列表
    - 所有命令共用此入口
    - 不校验脚本内容，不解析返回结果
    - send_mode=sync: 等完整结果（"运行结束"或"Result:"）
    - send_mode=async: 等 ACK（"开始运行"）即返回
    - 返回: {"ok": true, "action_id": "...", "logs": [log1, log2, ...]}
    """
    import websocket, json, time
    _validate_did(device_id)
    action_id = action_id or _gen_action_id()
    # device_id 即设备名称（对外统一用名称，如 test0），直接用于网关匹配
    _dev_name = device_id
    name = f"{tag}_{action_id[-8:]}.js"
    # 注入 action 层变量到脚本
    if script and command == "run":
        _inject = (
            f'\n// action-manager injection\n'
            f'if(typeof $params==="undefined"){{$params={{}}}};'
            f'$params.action_id="{action_id}";if(typeof $p==="undefined"){{$p={{}}}};$p.action_id="{action_id}";\n'
        )
        script = _inject + script

    cmd = {"type": "command", "data": {
        "command": command, "devices": _dev_name,
        "name": name, "id": action_id
    }}
    if script:
        cmd["data"]["script"] = script

    # 重试：WS 连接失败时最多重试 2 次
    def _do_connect():
        try:
            ws = websocket.create_connection(f"{WS_URL}/?token={TOKEN}", timeout=10)
            return {"ok": True, "ws": ws}
        except Exception as e:
            return {"ok": False, "error": f"WS connect failed: {e}", "action_id": action_id}
    conn_r = _with_retry(_do_connect)
    if not conn_r.get("ok"):
        return conn_r
    ws = conn_r["ws"]

    logs = []
    try:
        ws.send(json.dumps(cmd))
        ws.settimeout(2)
        deadline = time.time() + timeout
        while time.time() < deadline:
            try:
                msg = json.loads(ws.recv())
                if msg.get("type") == "log":
                    log_text = msg.get("data", {}).get("log", "")
                    if log_text:
                        logs.append(log_text)
                        # run命令: Result: 才算执行完(运行结束后 $p.__result__ 才返回), 运行结束不退出继续等
                        # 其他命令(如getRunning): 运行结束即返回
                        if "Result:" in log_text:
                            break
                        if command != "run" and "运行结束" in log_text:
                            break
                        if send_mode == "async" and "开始运行" in log_text:
                            break
                        # getRunning: 收到 ACK 或 RunningScripts 即返回(不等timeout)
                        if command == "getRunning" and ("[BIZ] ACK: getRunning" in log_text or "[BIZ] RunningScripts:" in log_text):
                            break
            except:
                pass
        ws.close()
        return {"ok": True, "action_id": action_id, "logs": logs}
    except Exception as e:
        try: ws.close()
        except: pass
        return {"ok": False, "error": str(e), "action_id": action_id}


def run(device_id, script, mode="sync", timeout=30, action_id="", tag="auto"):
    """脚本层：提交脚本到设备执行
    - 脚本提交唯一入口
    - 校验 Result: 结束标记
    - mode=sync: 等完整结果；mode=async: 等 ACK 即返回
    - 返回: {"ok": true, "action_id": "...", "ack": true, "result": {...}}
    """
    import websocket, json, time
    _validate_did(device_id)
    action_id = action_id or _gen_action_id()

    # 脚本完整性校验（兼容新旧格式：$p.__result__ 或 Result:）
    if "$p.__result__" not in script and "Result:" not in script and "ReturnResult:" not in script:
        return {"ok": False, "error": "脚本缺少 Result: 或 $p.__result__, 拒绝提交"}

    # 记录到 device_logs
    try:
        conn = sqlite3.connect(str(PHONEFLOW_DB))
        now_ts = time.strftime("%Y-%m-%d %H:%M:%S")
        payload = json.dumps({"action": "run", "device_id": device_id,
                              "script": script, "action_id": action_id})
        conn.execute("INSERT INTO device_logs (device_id, log_ts, log_text, log_type, action_id) VALUES (?,?,?,?,?)",
                     (device_id, now_ts, payload, "cmd", action_id))
        conn.commit()
        conn.close()
    except:
        pass

    if mode == "async":
        def _do_async_run():
            r = _send_cmd(device_id, "run", script, timeout, "async", action_id, tag)
            ack = r["ok"] and any("开始运行" in log for log in r.get("logs", []))
            if ack:
                return {"ok": True, "action_id": action_id, "ack": True}
            if r.get("ok"):
                return {"ok": True, "action_id": action_id, "ack": False, "warning": "no ack from device"}
            return r
        return _with_retry(_do_async_run)

    # 同步等待结果（带重试：超时/失败时最多重试 2 次）
    def _do_run():
        return _send_cmd(device_id, "run", script, timeout, action_id=action_id, tag=tag)
    r = _with_retry(_do_run)
    if not r["ok"]:
        return r

    # 从日志解析 Result: / ReturnResult / 运行结束
    for log_text in r["logs"]:
        if "ReturnResult" in log_text:
            try:
                import re as _re
                _m = _re.search(r"ReturnResult:\s*(\{[\s\S]*\})", log_text)
                if _m:
                    result = json.loads(_m.group(1))
                    return {"ok": True, "action_id": r["action_id"], "ack": True, "result": result}
            except:
                pass
        if "Result:" in log_text:
            try:
                done_data = json.loads(log_text.replace("Result:", ""))
                return {"ok": True, "action_id": r["action_id"], "ack": True, "result": done_data}
            except:
                return {"ok": True, "action_id": r["action_id"], "ack": True, "result": {"raw": log_text}}
        if "运行结束" in log_text:
            return {"ok": True, "action_id": r["action_id"], "ack": True, "result": {"status": "completed"}}

    return {"ok": True, "action_id": r["action_id"], "ack": False, "warning": "timeout", "result": None}




def cmd_ping(device_id):
    """ping设备，更新在线状态"""
    _validate_did(device_id)
    _send_cmd(device_id, "run", "console.log('ping');", timeout=5)
    print(json.dumps({"ok": True}))


def cmd_status(device_id):
    """查询设备在线状态（查本地DB，设备监控实时更新）"""
    import sqlite3
    db = os.environ.get("PHONEFLOW_DB_PATH", DEFAULT_DB)
    try:
        conn = sqlite3.connect(db)
        r = conn.execute("SELECT state FROM device_info WHERE device_id=?", (device_id,))
        row = r.fetchone()
        conn.close()
        online = row and row[0] == "online"
        print(json.dumps({"id": device_id, "online": online}))
    except:
        print(json.dumps({"id": device_id, "online": False}))


def cmd_devices(group=""):
    """列出所有设备，可选按分组过滤"""
    import sqlite3
    db = os.environ.get("PHONEFLOW_DB_PATH", DEFAULT_DB)
    try:
        conn = sqlite3.connect(db)
        if group:
            r = conn.execute("SELECT id, device_id, state, category, updated_at FROM device_info WHERE category=? ORDER BY device_id", (group,))
        else:
            r = conn.execute("SELECT id, device_id, state, category, updated_at FROM device_info ORDER BY device_id")
        devices = [{"id": row[1], "name": row[1] or "", "state": row[2] or "unknown", "category": row[3] or "", "updated": row[4] or ""} for row in r.fetchall()]
        conn.close()
        print(json.dumps(devices))
    except:
        print(json.dumps([]))


def cmd_device_groups():
    """列出所有设备分组"""
    import sqlite3
    db = os.environ.get("PHONEFLOW_DB_PATH", DEFAULT_DB)
    try:
        conn = sqlite3.connect(db)
        r = conn.execute("SELECT DISTINCT category FROM device_info WHERE category IS NOT NULL AND category!='' ORDER BY category")
        groups = [row[0] for row in r.fetchall()]
        conn.close()
        print(json.dumps(groups))
    except:
        print(json.dumps([]))


def cmd_add_device(device_id, name, category=""):
    """新增设备到设备表"""
    import sqlite3
    db = os.environ.get("PHONEFLOW_DB_PATH", DEFAULT_DB)
    try:
        conn = sqlite3.connect(db)
        conn.execute("INSERT OR REPLACE INTO device_info(id,state,device_id,category,updated_at) VALUES(?,?,?,?,datetime('now','localtime'))",
                     (device_id, "idle", device_id, category))
        conn.commit()
        conn.close()
        print(json.dumps({"ok": True, "id": device_id, "name": name}))
    except Exception as e:
        print(json.dumps({"ok": False, "error": str(e)}))


# ═══════════════════════════════════════════════
# 脚本操作
# ═══════════════════════════════════════════════

def query_result(action_id):
    """查 device_logs 获取异步执行结果"""
    try:
        conn = sqlite3.connect(str(PHONEFLOW_DB))
        rows = conn.execute(
            "SELECT log_text FROM device_logs WHERE action_id=? ORDER BY id DESC LIMIT 5",
            (action_id)
        ).fetchall()
        conn.close()
        if not rows:
            return {"status": "pending", "result": None, "logs": []}
        logs = [r[0][:500] for r in rows]
        done_rows = [r[0] for r in rows if "Result:" in (r[0] or "")]
        if done_rows:
            try:
                done_data = json.loads(done_rows[0].replace("Result:", ""))
                return {"status": "completed", "result": done_data, "logs": logs}
            except:
                return {"status": "completed", "result": {}, "logs": logs}
        return {"status": "running", "result": None, "logs": logs}
    except Exception as e:
        return {"status": "error", "result": None, "error": str(e)}


def cmd_run(device_id, script, task_id="", wait="", action_id="", tag="auto"):
    """提交脚本到设备执行
    wait=非空 → 同步等结果；wait=空 → 异步（等 ACK 即返回）"""
    mode = "sync" if wait else "async"
    timeout = int(wait) if wait and wait.isdigit() else (20 if mode == "async" else 30)
    result = run(device_id, script, mode=mode, timeout=timeout, action_id=action_id, tag=tag)
    print(json.dumps(result))


def cmd_stop(device_id, task_id=""):
    """停止设备正在执行的脚本（指定task_id）"""
    try:
        if not task_id:
            cmd = {"type":"command","data":{"command":"stopAll","devices":device_id}}
        else:
            cmd = {"type":"command","data":{"command":"stop","devices":device_id,"id":task_id}}
        import websocket, json
        ws = websocket.create_connection(f"{WS_URL}/?token={TOKEN}", timeout=10)
        ws.send(json.dumps(cmd))
        time.sleep(1)
        ws.close()
        print(json.dumps({"ok": True, "stopped": task_id or "all"}))
    except Exception as e:
        print(json.dumps({"ok": False, "error": str(e)}))


def cmd_result(device_id, task_id):
    """按task_id查脚本运行结果"""
    import sqlite3, re
    db = os.environ.get("PHONEFLOW_DB_PATH", DEFAULT_DB)
    try:
        conn = sqlite3.connect(db)
        r = conn.execute("SELECT log_text FROM device_logs WHERE device_id=? AND log_text LIKE ? ORDER BY id DESC LIMIT 1",
                         (device_id, f'%{task_id}%'))
        row = r.fetchone()
        conn.close()
        if row:
            m = re.search(r'ReturnResult:\s*(\{.*\})', row[0], re.DOTALL)
            if m:
                print(m.group(1))
            else:
                lines = row[0].strip().split("\n")
                print(json.dumps({"log": lines[-1][:200] if lines else ""}))
        else:
            print(json.dumps(None))
    except:
        print(json.dumps(None))


# ═══════════════════════════════════════════════
# 运行脚本查询（getRunning命令）
# ═══════════════════════════════════════════════

def cmd_get_running(device_id):
    """查询设备上正在运行的脚本列表
    - getRunning 响应由 ws_watch 写入 device_logs 的 [BIZ] RunningScripts: 记录
    - 先发 getRunning 触发 ws_watch 更新, 再从 device_logs 读取最新 RunningScripts 解析
    """
    # 发送 getRunning 命令(触发 ws_watch 响应并写入 device_logs)
    _send_cmd(device_id, "getRunning", timeout=20)
    time.sleep(1)  # 等 ws_watch 写入
    try:
        import sqlite3 as _sql3
        conn = _sql3.connect(str(PHONEFLOW_DB))
        rows = conn.execute(
            "SELECT log_text FROM device_logs WHERE device_id=? AND log_text LIKE '%RunningScripts%' ORDER BY id DESC LIMIT 5",
            (device_id)
        ).fetchall()
        conn.close()
        for row in rows:
            m = re.search(r'RunningScripts:\s*(.+)', row[0])
            if m:
                try:
                    running = json.loads(m.group(1))
                    print(json.dumps({"ok": True, "ack": True, "running": running}))
                    return
                except:
                    continue
    except Exception as e:
        pass
    print(json.dumps({"ok": True, "ack": True, "running": []}))


# ═══════════════════════════════════════════════
# 界面信息感知
# ═══════════════════════════════════════════════

def cmd_query_result(action_id):
    """CLI入口: 调 query_result()"""
    result = query_result(action_id)
    print(json.dumps(result))






if __name__ == "__main__":
    cmds = {
        "status": cmd_status, "ping": cmd_ping,
        "devices": cmd_devices, "device-groups": cmd_device_groups, "add-device": cmd_add_device,
        "query-result": cmd_query_result,
    "run": cmd_run, "stop": cmd_stop, "result": cmd_result,
        "get-running": cmd_get_running,
    }
    if len(sys.argv) < 2 or sys.argv[1] not in cmds:
        print(f"用法: python3 util_device.py {'|'.join(cmds.keys())} [args...]", file=sys.stderr)
        sys.exit(1)
    cmds[sys.argv[1]](*sys.argv[2:])
