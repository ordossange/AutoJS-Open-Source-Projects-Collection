"""
PhoneFlow WS Watch Service — 设备管理的WS日志接收基础服务
职责：唯一持久WS连接，接收设备日志，写入SQLite。其他什么都不做。
"""
import sys, json, time, os, sqlite3, subprocess, re

_INFRA = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
if _INFRA not in sys.path:
    sys.path.insert(0, _INFRA)
from bootstrap import PROJECT_ROOT, infra_script, settings

import websocket as _ws
from websocket import WebSocketTimeoutException

# ── 配置 ──
SERVER = settings.WS_URL
TOKEN = settings.WS_TOKEN
DB_PATH = os.environ.get("PHONEFLOW_DB_PATH", os.path.join(PROJECT_ROOT, "data", "phoneflow.db"))
LOG_FILE = os.path.join(PROJECT_ROOT, "logs", "service.log")
MAX_SILENT_SEC = 30   # 超过N秒无数据 → 判为僵尸连接，强制重连
PING_INTERVAL = 20    # 心跳间隔

def wlog(msg):
    l = f"[{time.strftime('%H:%M:%S')}] {msg}"
    print(l, flush=True)
    with open(LOG_FILE, "a") as f:
        f.write(l + "\n")

def save_log(did, log_text, log_type="log"):
    try:
        conn = sqlite3.connect(DB_PATH)
        # 从 JOB_DONE 中提取 action_id
        action_id = ""
        if "[BIZ] JOB_DONE:" in log_text:
            try:
                _m = re.search(r'\[BIZ\]\s*JOB_DONE:\s*(.+)', log_text)
                if _m:
                    _jd = json.loads(_m.group(1))
                    action_id = _jd.get("actionId", "")
            except:
                pass
        conn.execute(
            "INSERT INTO device_logs(device_id,log_ts,log_text,log_type,action_id) VALUES(?,datetime('now','localtime'),?,?,?)",
            (did, log_text[:500], log_type, action_id or None)
        )
        conn.commit()
        conn.close()
    except Exception as e:
        wlog(f"⚠️ DB写入失败: {e}")

def update_device_state(did, online, name=""):
    try:
        conn = sqlite3.connect(DB_PATH)
        state = "online" if online else "offline"
        if did:
            conn.execute(
                "UPDATE device_info SET state=?, device_id=?, updated_at=datetime('now','localtime') WHERE id=? OR device_id=?",
                (state, did, did, did)
            )
        else:
            conn.execute(
                "UPDATE device_info SET state=?, updated_at=datetime('now','localtime') WHERE device_id=?",
                (state, did)
            )
        if conn.total_changes == 0:
            conn.execute(
                "INSERT INTO device_info(id,state,device_id,updated_at) VALUES(?,?,?,datetime('now','localtime'))",
                (did, state, did)
            )
        conn.commit()
        conn.close()
    except Exception as e:
        wlog(f"⚠️ 状态更新失败: {e}")

FS_NOTIFY = "/tmp/phoneflow/ws_cmd"

_pending_cmd = None  # 当前正在等待响应的命令

def _check_pending_timeout():
    """检查 pending 命令是否超时（独立于消息接收，每轮循环都检查）"""
    global _pending_cmd
    if _pending_cmd is None:
        return
    if time.time() - _pending_cmd["started"] > 15:
        wlog(f"⚠️ {_pending_cmd['type']} 响应超时")
        try:
            with open(_pending_cmd["resp_path"], "w") as f:
                f.write(json.dumps({"ok": False, "error": "timeout"}))
        except:
            pass
        _pending_cmd = None

def _check_response_for_pending(msg, log_text):
    """检查收到的日志是否匹配 pending 命令的响应，结果写 device_logs"""
    global _pending_cmd
    if _pending_cmd is None:
        return

    if time.time() - _pending_cmd.get("started", 0) > 15:
        wlog(f"⚠️ {_pending_cmd.get('type','?')} 响应超时")
        _pending_cmd = None
        return

    cmd_type = _pending_cmd.get("type", "")
    action_id = _pending_cmd.get("action_id", "")
    expected_ack = f"[BIZ] ACK: {cmd_type}"

    if not _pending_cmd["ack_ok"] and expected_ack in log_text:
        _pending_cmd["ack_ok"] = True
        wlog(f"   ✅ ACK 已确认 ({cmd_type})")
        return

    result_val = None
    if cmd_type == "getRunning" and "[BIZ] RunningScripts:" in log_text:
        import re
        m = re.search(r'RunningScripts:\s*(.+)', log_text)
        if m:
            try:
                result_val = json.loads(m.group(1))
                _pending_cmd["result"] = result_val
                wlog(f"   ✅ RunningScripts 收到")
            except:
                pass
    elif cmd_type == "run" and _pending_cmd["ack_ok"]:
        _pending_cmd["result"] = True
        wlog("   ✅ run ACK 确认，脚本已下发")

    if _pending_cmd["ack_ok"] and _pending_cmd["result"] is not None:
        # 写结果到 device_logs (log_type='result', action_id=xxx)
        if action_id:
            result_json = json.dumps({
                "ok": True, "ack": True,
                "running": _pending_cmd["result"]
            })
            try:
                conn = sqlite3.connect(DB_PATH)
                conn.execute(
                    "INSERT INTO device_logs (device_id, log_ts, log_text, log_type, action_id) VALUES (?, datetime('now','localtime'), ?, 'result', ?)",
                    (str(_pending_cmd.get("device", "")), result_json, action_id)
                )
                conn.commit()
                conn.close()
                wlog(f"   ✅ {cmd_type} 完成，结果已写入 device_logs (action_id={action_id})")
            except Exception as e:
                wlog(f"⚠️ 结果写入失败: {e}")
        _pending_cmd = None

def _send_device_cmd(cmd_type, device_id, **kwargs):
    """给util_device.py和device_monitor调用的接口：通过本地文件写入命令"""
    import uuid
    os.makedirs(FS_NOTIFY, exist_ok=True)
    cmd = {
        "type": "command",
        "data": {"command": cmd_type, "device": device_id, **kwargs}
    }
    req_id = str(uuid.uuid4())[:8]
    req_path = os.path.join(FS_NOTIFY, f"{req_id}.req")
    resp_path = os.path.join(FS_NOTIFY, f"{req_id}.resp")
    with open(req_path, "w") as f:
        f.write(json.dumps({"cmd": cmd}))
    # 等响应（最多15秒）
    deadline = time.time() + 15
    while time.time() < deadline:
        if os.path.exists(resp_path):
            with open(resp_path) as f:
                result = json.loads(f.read())
            os.remove(resp_path)
            return result
        time.sleep(0.1)
    return {"ok": False, "error": "timeout"}

def service_loop():
    wlog("📡 WS Watch Service 启动")
    last_ping = 0

    while True:
        try:
            ws = _ws.create_connection(f"{SERVER}/?token={TOKEN}", timeout=10)
            wlog("✅ WS已连接")
            last_data_time = time.time()
            last_ping = time.time()

            while True:
                try:
                    ws.settimeout(2)
                    data = ws.recv()

                    if not data:
                        wlog("⚠️ WS空消息，重连")
                        break

                    msg = json.loads(data)
                    last_data_time = time.time()

                    # ── 设备连接/断开 ──
                    if msg.get("type") == "device_change":
                        status = msg.get("data", {}).get("status", "")
                        dev_ip = msg.get("data", {}).get("ip", "")
                        action = "✅ 上线" if status == "open" else "❌ 离线"
                        wlog(f"💡 设备 {action} (ip={dev_ip})")
                        continue

                    # ── 设备心跳 ping: 只写日志(供 monitor 判断在线), 不写 device_info ──
                    if msg.get("type") == "ping":
                        d = msg.get("data", {})
                        if not isinstance(d, dict):
                            d = {}
                        device = d.get("device", {})
                        if not isinstance(device, dict):
                            device = {}
                        did = str(device.get("name") or device.get("device_id") or "")
                        if did:
                            save_log(did, "[PING] heartbeat", log_type="ping")
                        continue

                    # ── 设备日志 ──
                    if msg.get("type") == "log":
                        d = msg.get("data", {})
                        if not isinstance(d, dict):
                            continue
                        log_text = d.get("log", "")
                        device = d.get("device", {})
                        if not isinstance(device, dict):
                            continue
                        # 设备标识统一用名称(name, 如 test0); 缺省回退 device_id
                        did = str(device.get("name") or device.get("device_id") or "")
                        name = did
                        if not log_text or not did:
                            continue

                        save_log(did, log_text)
                        update_device_state(did, True, name)
                        wlog(f"📥 设备 {did}({name}): {log_text[:100]}")

                        # ── 检查是否匹配 pending 命令的响应 ──
                        _check_response_for_pending(msg, log_text)

                        # ── JOB_DONE 检测 → JSON 解析 + unlock + 更新 job_device_log ──
                        m = re.search(r'\[BIZ\]\s*JOB_DONE:\s*(.+)', log_text)
                        if m:
                            try:
                                job_data = json.loads(m.group(1))
                                job_owner = job_data.get("jobId", m.group(1))
                                action_id = job_data.get("actionId", "")
                                # 兼容新旧格式：新用 status，旧用 result
                                result = job_data.get("status", job_data.get("result", "success"))
                                err_msg = job_data.get("error", "")
                                summary = job_data.get("summary", "")
                            except:
                                # 兼容旧格式: [BIZ] JOB_DONE: job_1_run_5
                                job_owner = m.group(1).strip()
                                action_id = ""
                                result = "success"
                                err_msg = ""
                                summary = ""

                            wlog(f"🔔 JOB_DONE: {job_owner} result={result} did={did}")
                            # 写业务结果到 device_logs（结构化）
                            try:
                                _rconn = sqlite3.connect(os.environ.get("PHONEFLOW_DB_PATH", DB_PATH))
                                _rconn.execute(
                                    "INSERT INTO device_logs(device_id,log_ts,log_text,log_type,action_id,task_name) "
                                    "VALUES(?,datetime('now','localtime'),?,?,?,?)",
                                    (did, json.dumps({"status": result, "summary": summary, "error": err_msg}, ensure_ascii=False)[:500],
                                     "result", action_id or None, summary[:100] if summary else None)
                                )
                                _rconn.commit()
                                _rconn.close()
                            except Exception as _re:
                                wlog(f"⚠️ 结果写入失败: {_re}")

                            # 更新 job_device_log
                            try:
                                _db_path = os.environ.get("PHONEFLOW_DB_PATH", "")
                                if _db_path:
                                    _jconn = sqlite3.connect(_db_path)
                                    # 解析 job_run_log_id + device_id
                                    # lock_owner = job_1_run_5_dev54
                                    _parts = job_owner.rsplit("_", 1)
                                    _dev_id = _parts[-1] if len(_parts) > 1 and _parts[-1].isdigit() else did
                                    
                                    # 先从 lock_owner 提取 run_log_id: job_X_run_Y
                                    _m = re.search(r'job_(\d+)_run_(\d+)', job_owner)
                                    if _m:
                                        _run_log_id = _m.group(2)
                                        _jconn.execute(
                                            "UPDATE job_device_log SET status=?, current_action_id=COALESCE(?,current_action_id), last_error=?, result=?, updated_at=? WHERE job_run_log_id=? AND device_id=? AND (status='running' OR status='pending')",
                                            (result, action_id or None, err_msg, json.dumps({"status": result, "summary": summary, "error": err_msg}, ensure_ascii=False), time.strftime("%Y-%m-%d %H:%M:%S"), _run_log_id, did or _dev_id)
                                        )
                                        _jconn.commit()

                                        # 检查是否所有设备都完成
                                        _remaining = _jconn.execute(
                                            "SELECT COUNT(*) FROM job_device_log WHERE job_run_log_id=? AND status NOT IN ('success','failed')",
                                            (_run_log_id)
                                        ).fetchone()[0]
                                        if _remaining == 0:
                                            _jconn.execute(
                                                "UPDATE job_run_log SET status='completed', finished_at=? WHERE id=?",
                                                (time.strftime("%Y-%m-%d %H:%M:%S"), _run_log_id)
                                            )
                                            _jconn.commit()
                                            wlog(f"  ✅ job_run #{_run_log_id} 全部完成")
                                    _jconn.close()
                            except Exception as _je:
                                wlog(f"  ⚠️ 更新 job_device_log 失败: {_je}")

                            # unlock
                            try:
                                task_py = infra_script("device", "cmd_action.py")
                                r = subprocess.run(
                                    [sys.executable, task_py, "unlock", did, job_owner],
                                    capture_output=True, text=True, timeout=10
                                )
                                wlog(f"  unlock: {r.stdout[:80] if r.stdout else 'none'}, rc={r.returncode}")
                            except Exception as _ue:
                                wlog(f"  ⚠️ unlock 失败: {_ue}")

                except WebSocketTimeoutException:
                    # 正常超时 → 检查是否僵尸连接
                    if time.time() - last_data_time > MAX_SILENT_SEC:
                        wlog("⚠️ 超过{}秒无数据，判为僵尸连接，强制重连".format(MAX_SILENT_SEC))
                        break
                    # 继续
                except _ws.WebSocketConnectionClosedException:
                    wlog("⚠️ WS断开，重连")
                    break
                except Exception:
                    break

                # ── 心跳（每PING_INTERVAL秒） ──
                if time.time() - last_ping > PING_INTERVAL:
                    try:
                        ws.send(json.dumps({"type": "ping"}))
                        last_ping = time.time()
                    except Exception:
                        wlog("⚠️ 心跳发送失败，重连")
                        break

                # ── pending 命令超时检测 ──
                _check_pending_timeout()

                # ── 处理待发送的命令队列 ──

            # 关掉旧连接（如果有的话）
            try:
                ws.close()
            except:
                pass

        except Exception as e:
            wlog(f"❌ 连接异常: {e}")

        wlog("⏳ 等待5秒后重连...")
        time.sleep(5)

if __name__ == "__main__":
    service_loop()
