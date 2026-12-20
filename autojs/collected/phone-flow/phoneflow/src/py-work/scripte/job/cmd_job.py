"""
统一调度管理 — job定义 + 执行记录 + 调度执行
用法: python3 cmd_job.py {命令} [参数...]
"""
import sys, json, os, sqlite3, subprocess, time
from pathlib import Path
from datetime import datetime, timedelta

BASE = Path(__file__).parent.parent.parent.parent.parent
DB_PATH = os.environ.get("PHONEFLOW_DB_PATH", str(BASE / "data" / "phoneflow.db"))
SCRIPTS_DIR = BASE / "apps"


def _get_db():
    conn = sqlite3.connect(str(DB_PATH))
    conn.execute("""
        CREATE TABLE IF NOT EXISTS job (
            id INTEGER PRIMARY KEY AUTOINCREMENT,
            name TEXT NOT NULL,
            type TEXT NOT NULL,
            enabled INTEGER DEFAULT 1,
            cron TEXT,
            interval_sec INTEGER,
            action_type TEXT,
            action_value TEXT,
            params TEXT DEFAULT '{}',
            created_at TEXT DEFAULT (datetime('now','localtime')),
            updated_at TEXT DEFAULT (datetime('now','localtime'))
        )
    """)
    conn.execute("""
        CREATE TABLE IF NOT EXISTS job_run_log (
            id INTEGER PRIMARY KEY AUTOINCREMENT,
            job_id INTEGER NOT NULL,
            session_id TEXT,
            started_at TEXT NOT NULL,
            finished_at TEXT,
            status TEXT,
            output TEXT,
            error TEXT,
            next_scheduled_at TEXT,
            FOREIGN KEY (job_id) REFERENCES job(id)
        )
    """)
    try:
        conn.execute("CREATE INDEX idx_job_run_log_job ON job_run_log(job_id, started_at DESC)")
    except sqlite3.OperationalError:
        pass
    conn.execute("""
        CREATE TABLE IF NOT EXISTS job_publish_log (
            id INTEGER PRIMARY KEY AUTOINCREMENT,
            job_id INTEGER,
            script_name TEXT NOT NULL,
            app TEXT NOT NULL,
            from_version TEXT,
            to_version TEXT,
            created_at TEXT DEFAULT (datetime('now','localtime')),
            FOREIGN KEY (job_id) REFERENCES job(id)
        )
    """)
    conn.commit()
    return conn


def _now():
    return datetime.now().strftime("%Y-%m-%d %H:%M:%S")


def _cron_matches(cron_expr):
    if not cron_expr:
        return False
    parts = cron_expr.strip().split()
    if len(parts) < 5:
        return False
    now = datetime.now()
    minute, hour, day, month, week = parts
    def _match(val, pattern):
        if pattern == "*":
            return True
        for p in pattern.split(","):
            if p == str(val):
                return True
        return False
    return _match(now.minute, minute) and _match(now.hour, hour) and \
           _match(now.day, day) and _match(now.month, month) and \
           _match(now.weekday(), week)


def cmd_list():
    conn = _get_db()
    rows = conn.execute("""
        SELECT j.id, j.name, j.type, j.enabled, j.cron, j.interval_sec,
               j.action_type, j.action_value,
               r.status as last_status, r.started_at as last_run,
               r.next_scheduled_at
        FROM job j
        LEFT JOIN job_run_log r ON r.id = (
            SELECT id FROM job_run_log WHERE job_id = j.id ORDER BY id DESC LIMIT 1
        )
        ORDER BY j.type, j.name
    """).fetchall()
    result = []
    for r in rows:
        result.append({
            "id": r[0], "name": r[1], "type": r[2],
            "enabled": bool(r[3]), "cron": r[4],
            "interval_sec": r[5], "action_type": r[6],
            "action_value": r[7],
            "last_status": r[8], "last_run": r[9],
            "next_run": r[10]
        })
    print(json.dumps(result, ensure_ascii=False))


def cmd_enable(job_id, enabled=True):
    conn = _get_db()
    conn.execute("UPDATE job SET enabled=?, updated_at=? WHERE id=?",
                 (1 if enabled else 0, _now(), job_id))
    conn.commit()
    print(json.dumps({"ok": True, "id": job_id, "enabled": enabled}))


def cmd_create(name, type_v, cron="", interval=0, action_type="script", action_value="", params="{}"):
    conn = _get_db()
    conn.execute(
        "INSERT INTO job (name, type, cron, interval_sec, action_type, action_value, params) VALUES (?,?,?,?,?,?,?)",
        (name, type_v, cron or None, interval or None, action_type, action_value, params)
    )
    conn.commit()
    job_id = conn.execute("SELECT last_insert_rowid()").fetchone()[0]
    print(json.dumps({"ok": True, "id": job_id, "name": name}))


def cmd_update(job_id, field, value):
    allowed = ["name", "type", "enabled", "cron", "interval_sec",
               "action_type", "action_value", "params"]
    if field not in allowed:
        print(json.dumps({"error": f"field must be one of {allowed}"}))
        return
    conn = _get_db()
    conn.execute(f"UPDATE job SET {field}=?, updated_at=? WHERE id=?",
                 (value, _now(), job_id))
    conn.commit()
    print(json.dumps({"ok": True}))


def cmd_delete(job_id):
    conn = _get_db()
    conn.execute("DELETE FROM job_run_log WHERE job_id=?", (job_id,))
    conn.execute("DELETE FROM job WHERE id=?", (job_id,))
    conn.commit()
    print(json.dumps({"ok": True}))


def cmd_run(job_id):
    conn = _get_db()
    row = conn.execute("SELECT * FROM job WHERE id=?", (job_id,)).fetchone()
    if not row:
        print(json.dumps({"error": "job not found"}))
        return
    if not row[3]:
        print(json.dumps({"error": "job is disabled"}))
        return
    _execute_job(conn, row)


def _execute_job(conn, row):
    job_id, name, type_v = row[:3]
    cron, interval_sec, action_type, action_value = row[4:8]
    params = json.loads(row[8]) if row[8] else {}
    started_at = _now()
    group_name = params.get("group", "")

    cur = conn.execute(
        "INSERT INTO job_run_log (job_id, group_name, started_at, status) VALUES (?,?,?,?)",
        (job_id, group_name, started_at, "running")
    )
    log_id = cur.lastrowid
    lock_owner_prefix = f"job_{job_id}_run_{log_id}"
    conn.commit()

    output = ""
    error = ""
    session_id = None
    device_ids = []
    if group_name:
        try:
            _gconn = sqlite3.connect(DB_PATH)
            _rows = _gconn.execute(
                "SELECT device_id FROM device_info WHERE category=? AND state='online'",
                (group_name)
            ).fetchall()
            device_ids = [str(r[0]) for r in _rows]
            _gconn.close()
        except:
            device_ids = []
    else:
        device_ids = [params.get("device_id", "58")]

    device_log_ids = []
    any_ok = False

    try:
        if type_v in ("schedule", "maintenance") and action_type == "script" and action_value:
            script_parts = action_value.split("/")
            if len(script_parts) >= 2:
                app = script_parts[0]
                script_name = "/".join(script_parts[1:])
                sp = subprocess.run(
                    [sys.executable,
                     str(BASE / "src/py-work/scripte/script/cmd_script.py"),
                     "get-path", script_name, "--app", app],
                    capture_output=True, text=True, timeout=10
                )
                if sp.returncode == 0 and sp.stdout:
                    sp_data = json.loads(sp.stdout)
                    if sp_data.get("exists"):
                        script_path = sp_data["path"]
                        script_content = Path(script_path).read_text(encoding="utf-8")

                        lock_timeout = 3600
                        try:
                            task_list = params.get("tasks", [])
                            total_sec = 0
                            for t in task_list:
                                for p in t.get("params", []):
                                    if isinstance(p, (int, float)):
                                        total_sec += int(p)
                            if total_sec > 0:
                                lock_timeout = max(total_sec + 1800, 3600)
                        except:
                            pass

                        if not device_ids:
                            error = f"group '{group_name}' has no online devices"
                        else:
                            for _did in device_ids:
                                lock_owner = f"{lock_owner_prefix}_dev{_did}"
                                _now_str = _now()

                                conn.execute(
                                    "INSERT INTO job_device_log (job_run_log_id, device_id, status, lock_owner, created_at, updated_at) VALUES (?,?,?,?,?,?)",
                                    (log_id, _did, "pending", lock_owner, _now_str, _now_str)
                                )
                                conn.commit()
                                dev_log_id = conn.execute("SELECT last_insert_rowid()").fetchone()[0]
                                device_log_ids.append(dev_log_id)

                                max_tries = 3
                                history_aids = []
                                _dev_ok = False
                                for _attempt in range(max_tries):
                                    lock_r = subprocess.run(
                                        [sys.executable,
                                         str(BASE / "src/py-work/scripte/device/cmd_action.py"),
                                         "lock", _did, "schedule", lock_owner, name, str(lock_timeout)],
                                        capture_output=True, text=True, timeout=15
                                    )
                                    lock_ok = lock_r and lock_r.stdout and "ok" in lock_r.stdout
                                    if not lock_ok:
                                        if _attempt < max_tries - 1:
                                            time.sleep(2)
                                            continue
                                        conn.execute(
                                            "UPDATE job_device_log SET status='failed', last_error='lock failed', retry_count=?, updated_at=? WHERE id=?",
                                            (_attempt + 1, _now(), dev_log_id)
                                        )
                                        conn.commit()
                                        output += f"{_did}:lock_fail "
                                        break

                                    action_id_str = f"{int(time.time()*1000)}_{os.urandom(4).hex()}"
                                    history_aids.append(action_id_str)

                                    # 构建注入参数 → 由 _device_op/_inject_vars 统一处理
                                    params_json = json.dumps({
                                        "inject": {
                                            "job_id": lock_owner,
                                            "tasks": params.get("tasks", [])
                                        }
                                    }, ensure_ascii=False)

                                    submit_r = subprocess.run(
                                        [sys.executable,
                                         str(BASE / "src/py-work/scripte/device/cmd_action.py"),
                                         "submit-async", _did, script_content, lock_owner, params_json],
                                        capture_output=True, text=True, timeout=30
                                    )

                                    _fail = False
                                    _reason = ""
                                    if submit_r.returncode != 0:
                                        _fail = True
                                        _reason = submit_r.stderr[:200] or "timeout"
                                    else:
                                        try:
                                            sd = json.loads(submit_r.stdout) if submit_r.stdout else {}
                                            if not sd.get("ok", True):
                                                _fail = True
                                                _reason = sd.get("error", "submit failed")
                                            elif not sd.get("ack", False):
                                                _fail = True
                                                _reason = "device timeout / no response"
                                            else:
                                                _dev_ok = True
                                                any_ok = True
                                                output += f"{_did}:ok "
                                                conn.execute(
                                                    "UPDATE job_device_log SET status='running', current_action_id=?, history_action_ids=?, retry_count=?, updated_at=? WHERE id=?",
                                                    (action_id_str, json.dumps(history_aids), _attempt, _now(), dev_log_id)
                                                )
                                                conn.commit()
                                                break
                                        except:
                                            _fail = True
                                            _reason = "parse error"

                                    if _fail:
                                        if _attempt < max_tries - 1:
                                            time.sleep(3)
                                            subprocess.run(
                                                [sys.executable,
                                                 str(BASE / "src/py-work/scripte/device/cmd_action.py"),
                                                 "unlock", _did, lock_owner],
                                                capture_output=True, text=True, timeout=10
                                            )
                                            continue
                                        conn.execute(
                                            "UPDATE job_device_log SET status='failed', last_error=?, current_action_id=?, history_action_ids=?, retry_count=?, updated_at=? WHERE id=?",
                                            (_reason, action_id_str, json.dumps(history_aids), _attempt + 1, _now(), dev_log_id)
                                        )
                                        output += f"{_did}:fail({_reason}) "
                                        conn.commit()
                                if not _dev_ok:
                                    subprocess.run(
                                        [sys.executable,
                                         str(BASE / "src/py-work/scripte/device/cmd_action.py"),
                                         "unlock", _did, lock_owner],
                                        capture_output=True, text=True, timeout=10
                                    )
                    else:
                        error = "script file not found"
        elif type_v == "monitor":
            r = subprocess.run(
                [sys.executable, str(BASE / action_value)],
                capture_output=True, text=True, timeout=30
            )
            output = r.stdout[:2000] if r.stdout else ""
            if r.returncode != 0:
                error = r.stderr[:500] if r.stderr else f"exit {r.returncode}"
    except subprocess.TimeoutExpired:
        error = "timeout"
    except Exception as e:
        error = str(e)[:500]

    if error and not any_ok:
        status = "failed"
    else:
        status = "running"
    next_scheduled_at = None
    if cron:
        nt = datetime.now() + timedelta(minutes=1)
        next_scheduled_at = nt.strftime("%Y-%m-%d %H:%M:%S")
    elif interval_sec:
        nt = datetime.now() + timedelta(seconds=interval_sec)
        next_scheduled_at = nt.strftime("%Y-%m-%d %H:%M:%S")

    try:
        _p_conn = sqlite3.connect(DB_PATH)
        _total = _p_conn.execute("SELECT COUNT(*) FROM job_device_log WHERE job_run_log_id=?", (log_id,)).fetchone()[0]
        _done = _p_conn.execute("SELECT COUNT(*) FROM job_device_log WHERE job_run_log_id=? AND status IN ('success','failed')", (log_id,)).fetchone()[0]
        _p_conn.close()
        progress = f"{_done}/{_total}"
    except:
        progress = ""

    conn.execute(
        "UPDATE job_run_log SET finished_at=?, status=?, output=?, error=?, session_id=?, next_scheduled_at=? WHERE id=?",
        (_now(), status, progress, error[:500], session_id, next_scheduled_at, log_id)
    )
    conn.commit()

    if error and not any_ok:
        print(json.dumps({"ok": False, "job_id": job_id, "error": error, "log_id": log_id}))
    else:
        print(json.dumps({"ok": True, "job_id": job_id, "log_id": log_id, "status": status, "progress": progress}))
def cmd_log(job_id, limit=5):
    conn = _get_db()
    rows = conn.execute(
        "SELECT id, started_at, finished_at, status, output, error, session_id FROM job_run_log WHERE job_id=? ORDER BY id DESC LIMIT ?",
        (job_id, limit)
    ).fetchall()
    result = []
    for r in rows:
        result.append({
            "id": r[0], "started_at": r[1], "finished_at": r[2],
            "status": r[3], "session_id": r[6]
        })
    print(json.dumps(result, ensure_ascii=False))


def cmd_tick():
    conn = _get_db()
    rows = conn.execute("SELECT * FROM job WHERE enabled=1").fetchall()
    triggered = []
    for row in rows:
        job_id, name, type_v = row[:3]
        cron, interval_sec = row[4:6]
        should_run = False
        if cron and _cron_matches(cron):
            should_run = True
        elif interval_sec:
            last = conn.execute(
                "SELECT started_at FROM job_run_log WHERE job_id=? ORDER BY id DESC LIMIT 1",
                (job_id)
            ).fetchone()
            if last:
                try:
                    last_time = datetime.strptime(last[0], "%Y-%m-%d %H:%M:%S")
                    if (datetime.now() - last_time).total_seconds() >= interval_sec:
                        should_run = True
                except:
                    should_run = True
            else:
                should_run = True
        if should_run:
            _execute_job(conn, row)
            triggered.append(job_id)
    print(json.dumps({"ok": True, "triggered": triggered, "total": len(rows)}))


def cmd_publish(script_name, app, job_id=None):
    """发布脚本：临时版覆盖原版 + 更新job引用"""
    # 1. 查脚本信息
    import os
    env = os.environ.copy()
    sp = subprocess.run(
        [sys.executable, str(BASE / "src/py-work/scripte/script/cmd_script.py"),
         "info", script_name, "--app", app],
        capture_output=True, text=True, timeout=10
    )
    if not sp.stdout:
        print(json.dumps({"error": "script info failed"}))
        return
    info = json.loads(sp.stdout)
    if info.get("error"):
        print(json.dumps(info))
        return
    if info.get("type") != "temp":
        print(json.dumps({"error": "not a temp script, use update instead"}))
        return

    # 2. 确定原版文件名 + 备份
    now_str = datetime.now().strftime("%Y%m%d")
    orig_name = script_name.replace("_v2", "").replace("_temp", "")
    orig_path = BASE / "data" / "scripts" / app / orig_name
    temp_path = BASE / "data" / "scripts" / app / script_name

    if not temp_path.exists():
        print(json.dumps({"error": "temp script file not found"}))
        return

    conn = _get_db()

    # 备份旧文件（如果存在）
    if orig_path.exists():
        old_ver_row = conn.execute(
            "SELECT version FROM script_info WHERE name=? AND app=?", (orig_name, app)
        ).fetchone()
        old_ver = old_ver_row[0] if old_ver_row else "1.0"
        backup_name = f"{orig_path.stem}.v{old_ver}.{now_str}.js"
        backup_path = orig_path.with_name(backup_name)
        import shutil
        shutil.copy2(str(orig_path), str(backup_path))
    # 覆盖
    orig_path.write_text(temp_path.read_text(encoding="utf-8"), encoding="utf-8")
    temp_path.unlink()

    # 3. 清理temp记录 + 写入版本记录
    # 删temp记录
    conn.execute("DELETE FROM script_info WHERE name=? AND app=?", (script_name, app))
    # 查原版script_id
    orig_row = conn.execute(
        "SELECT id, version FROM script_info WHERE name=? AND app=?", (orig_name, app)
    ).fetchone()
    old_ver = orig_row[1] if orig_row else "1.0"
    parts = old_ver.split(".")
    new_ver = f"{parts[0]}.{int(parts[1]) + 1}" if len(parts) == 2 else "1.1"
    # 更新原版版本号
    conn.execute(
        "UPDATE script_info SET version=?, updated_at=? WHERE name=? AND app=?",
        (new_ver, _now(), orig_name, app)
    )
    # 写入版本记录
    if orig_row:
        conn.execute(
            "INSERT INTO script_version (script_id, version, changelog) VALUES (?,?,?)",
            (orig_row[0], new_ver, f"publish from {script_name}")
        )
    conn.commit()

    result = {"ok": True, "script": orig_name, "new_version": new_ver}

    # 4. 如果有指定job_id → 更新job引用 + 记录发布历史
    if job_id:
        conn.execute("UPDATE job SET action_value=?, updated_at=? WHERE id=?",
                      (f"{app}/{orig_name}", _now(), job_id))
        # 记录job发布历史
        conn.execute("""
            INSERT INTO job_publish_log (job_id, script_name, app, from_version, to_version)
            VALUES (?,?,?,?,?)
        """, (job_id, orig_name, app, old_ver, new_ver))
        conn.commit()
        result["job_updated"] = job_id

    print(json.dumps(result, ensure_ascii=False))

def cmd_migrate():
    conn = _get_db()
    existing = {r[0] for r in conn.execute("SELECT name FROM job").fetchall()}
    imported = 0
    tasks = []  # 开源版不内置业务 job 种子（业务 job 由各部署方自定义）
    for name, type_v, cron, interval, act_type, act_val, params in tasks:
        if name not in existing:
            conn.execute(
                "INSERT INTO job (name, type, cron, interval_sec, action_type, action_value, params) VALUES (?,?,?,?,?,?,?)",
                (name, type_v, cron, interval, act_type, act_val, params)
            )
            imported += 1
    conn.commit()
    print(json.dumps({"ok": True, "imported": imported}))


if __name__ == "__main__":
    args = sys.argv[1:]
    if not args:
        print(__doc__)
        print("""
命令:
  list                          — 查所有job+最新执行记录
  enable {job_id}               — 启用
  disable {job_id}              — 禁用
  create {name} {type}          — 新建job
    [--cron "0 8 * * *"]
    [--interval 60]
    [--action script/python]
    [--value "高德地图/yanghao.js"]
    [--params '{"group":"高德地图"}']
  update {job_id} {field} {value}
  delete {job_id}
  run {job_id}                  — 手动触发一次
  log {job_id} [limit]          — 查执行记录
  tick                          — 执行一次调度检查
  migrate                       — 从crontab导入现有任务
        """)
        sys.exit(0)

    cmd = args[0]
    if cmd == "list":
        cmd_list()
    elif cmd == "enable":
        cmd_enable(args[1], True)
    elif cmd == "disable":
        cmd_enable(args[1], False)
    elif cmd == "create":
        name = args[1]
        type_v = args[2]
        cron = ""
        interval = 0
        act_type = "script"
        act_val = ""
        params = "{}"
        i = 3
        while i < len(args):
            if args[i] == "--cron":
                cron = args[i + 1]; i += 2
            elif args[i] == "--interval":
                interval = int(args[i + 1]); i += 2
            elif args[i] == "--action":
                act_type = args[i + 1]; i += 2
            elif args[i] == "--value":
                act_val = args[i + 1]; i += 2
            elif args[i] == "--params":
                params = args[i + 1]; i += 2
            else:
                i += 1
        cmd_create(name, type_v, cron, interval, act_type, act_val, params)
    elif cmd == "update":
        cmd_update(args[1], args[2], args[3])
    elif cmd == "delete":
        cmd_delete(args[1])
    elif cmd == "run":
        cmd_run(args[1])
    elif cmd == "publish":
        # publish {script_name} --app {app} [--job {job_id}]
        app = args[3] if len(args) > 3 and args[2] == "--app" else ""
        sid = args[5] if len(args) > 5 and args[4] == "--job" else None
        cmd_publish(args[1], app, sid)
    elif cmd == "log":
        limit = int(args[2]) if len(args) > 2 else 5
        cmd_log(args[1], limit)
    elif cmd == "tick":
        cmd_tick()
    elif cmd == "migrate":
        cmd_migrate()
    else:
        print(f"unknown command: {cmd}")
