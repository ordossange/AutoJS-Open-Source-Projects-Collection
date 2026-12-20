"""
PhoneFlow Device Monitor — 设备状态监控
职责：轮询检查设备在线状态（基于 device_logs）
"""
import sys, json, time, os, sqlite3

BASE_DIR = os.path.dirname(os.path.abspath(__file__))
_INFRA = os.path.dirname(BASE_DIR)
if _INFRA not in sys.path:
    sys.path.insert(0, _INFRA)
from bootstrap import PROJECT_ROOT as PROJECT_DIR

DB_PATH = os.environ.get("PHONEFLOW_DB_PATH", os.path.join(PROJECT_DIR, "data", "phoneflow.db"))
STATE_FILE = os.path.join(BASE_DIR, ".device_monitor_state.json")
LOCK_FILE = os.path.join(BASE_DIR, ".device_monitor.lock")

OFFLINE_TIMEOUT = 180    # online时超过N秒无日志 → offline


def get_db():
    path = DB_PATH
    return sqlite3.connect(path)


def load_prev_state():
    try:
        if os.path.exists(STATE_FILE):
            with open(STATE_FILE) as f:
                return json.load(f)
    except:
        pass
    return {}


def save_state(state):
    with open(STATE_FILE, "w") as f:
        json.dump(state, f)


def get_devices():
    try:
        conn = get_db()
        rows = conn.execute(
            "SELECT device_id, device_id FROM device_info ORDER BY device_id"
        ).fetchall()
        conn.close()
        return [{"id": r[1], "name": r[1] or ""} for r in rows]
    except:
        return []


def has_log_in(device_id, seconds):
    """过去N秒内是否有日志"""
    try:
        conn = get_db()
        row = conn.execute(
            "SELECT 1 FROM device_logs WHERE device_id=? "
            "AND log_ts >= datetime('now', '-{} seconds', 'localtime') "
            "LIMIT 1".format(seconds),
            (device_id)
        ).fetchone()
        conn.close()
        return row is not None
    except:
        return True


def check_and_act():
    prev = load_prev_state()
    curr = {}

    for dev in get_devices():
        did = dev["id"]
        name = dev["name"]
        was_online = prev.get(did, True)
        r = {"id": did, "name": name}

        # ── 基于 device_logs 判断在线/离线 ──
        has_log = has_log_in(did, OFFLINE_TIMEOUT)

        if has_log:
            # 设备在线：最近有日志
            curr[did] = True
            r["online"] = True
            try:
                conn = get_db()
                conn.execute("UPDATE device_info SET state='online', updated_at=datetime('now','localtime') WHERE device_id=?", (did,))
                conn.commit()
                conn.close()
            except:
                pass

            r["action"] = "online"
            r["detail"] = "在线，日志正常"
        else:
            # 设备离线：超过OFFLINE_TIMEOUT无日志
            curr[did] = False
            r["online"] = False
            try:
                conn = get_db()
                conn.execute("UPDATE device_info SET state='offline', updated_at=datetime('now','localtime') WHERE device_id=?", (did,))
                conn.commit()
                conn.close()
            except:
                pass

            r["action"] = "offline" if was_online else "still_offline"
            r["detail"] = "超过{}秒无日志，设备离线".format(OFFLINE_TIMEOUT)

        print(json.dumps(r), flush=True)

    save_state(curr)


if __name__ == "__main__":
    # 进程锁：防止并发（cron每分钟执行，如果上一轮还没跑完就跳过）
    try:
        if os.path.exists(LOCK_FILE):
            pid = open(LOCK_FILE).read().strip()
            try:
                os.kill(int(pid), 0)  # 检查进程是否存活
                sys.exit(0)           # 上一轮还在跑，跳过
            except:
                pass  # 锁文件过期，继续
        with open(LOCK_FILE, "w") as f:
            f.write(str(os.getpid()))
    except:
        pass

    try:
        import signal
        signal.alarm(180)  # 30秒超时保护
    except:
        pass

    try:
        check_and_act()
    except Exception as e:
        print(json.dumps({"error": str(e)}), flush=True)
    finally:
        try:
            os.remove(LOCK_FILE)
        except:
            pass
