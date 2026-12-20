#!/usr/bin/env python3
"""
PhoneFlow Service — 统一服务进程
"""
import os, sys, signal, time, threading, subprocess
from pathlib import Path

_SRC = Path(__file__).parent.parent.parent  # = src/
PYW = Path(__file__).parent.parent              # = src/py-work/
for _p in [str(_SRC), str(PYW)]:
    if _p not in sys.path:
        sys.path.insert(0, _p)

from service import config, log

BASE = Path(__file__).parent.parent.parent.parent  # = 项目根

_stop_event = threading.Event()


def _signal_handler(signum, frame):
    log.info("SVC", f"收到信号 {signum}，开始优雅关闭...")
    _stop_event.set()
    sys.exit(0)


# ── 服务线程 ──

def _ws_watch_loop():
    log.info("WS", "线程启动")
    os.environ.setdefault("PHONEFLOW_WS_URL", config.WS_URL)
    os.environ.setdefault("PHONEFLOW_DB_PATH", str(config.DB_PATH))
    os.environ.setdefault("PHONEFLOW_LOG_DIR", str(config.LOG_DIR))

    try:
        import importlib.util
        spec = importlib.util.spec_from_file_location(
            "util_ws_watch",
            str(BASE / "src/py-work/scripte/device/util_ws_watch.py")
        )
        mod = importlib.util.module_from_spec(spec)
        spec.loader.exec_module(mod)

        # 劫持 wlog，同时输出到服务日志
        _orig_wlog = mod.wlog
        def _patched_wlog(msg):
            _orig_wlog(msg)
            if "保活" in msg:
                log.debug("WS", msg)  # 保活心跳，放 debug
            else:
                log.info("WS", msg)
        mod.wlog = _patched_wlog
    except Exception as e:
        log.error("WS", f"初始化失败: {e}")
        return

    # 🚫 2026-08-12: service_loop 内部重连可能被异常逃逸(如 Broken pipe 到 server.py)导致线程永久结束。
    #    加服务级无限重启：无论 service_loop 为何退出，都自动重启 WS Watch 线程。
    while True:
        try:
            log.info("WS", "service_loop 开始运行")
            mod.service_loop()
            log.warn("WS", "service_loop 正常返回（异常），重新启动")
        except Exception as e:
            log.error("WS", f"线程异常退出: {e}")
        log.warn("WS", "线程结束，5秒后重启")
        time.sleep(5)


def _web_loop():
    log.info("WEB", "线程启动")
    os.environ.setdefault("PHONEFLOW_DB_PATH", str(config.DB_PATH))

    try:
        import importlib.util
        spec = importlib.util.spec_from_file_location(
            "web_app",
            str(BASE / "src/py-work/web/app.py")
        )
        mod = importlib.util.module_from_spec(spec)
        spec.loader.exec_module(mod)
        log.info("WEB", f"Flask 开始监听 :{config.WEB_PORT}")
        mod.app.run(host="0.0.0.0", port=config.WEB_PORT, threaded=True)
    except Exception as e:
        log.error("WEB", f"异常退出: {e}")
    log.warn("WEB", "线程结束")


def _device_monitor_loop():
    log.info("MONITOR", "线程启动")
    os.environ.setdefault("PHONEFLOW_DB_PATH", str(config.DB_PATH))

    try:
        import importlib.util
        spec = importlib.util.spec_from_file_location(
            "util_device_monitor",
            str(BASE / "src/py-work/scripte/device/util_device_monitor.py")
        )
        mod = importlib.util.module_from_spec(spec)
        spec.loader.exec_module(mod)

        log.info("MONITOR", f"轮询开始 (间隔={config.DEVICE_MONITOR_INTERVAL}s)")
        while True:
            try:
                import io, contextlib
                # 常规轮询输出重定向到 debug（避免每1s刷屏主日志）
                _buf = io.StringIO()
                with contextlib.redirect_stdout(_buf):
                    mod.check_and_act()
                _out = _buf.getvalue().strip()
                if _out:
                    log.debug("MONITOR", _out)
            except Exception as e:
                log.error("MONITOR", f"检查异常: {e}")
            time.sleep(config.DEVICE_MONITOR_INTERVAL)
    except Exception as e:
        log.error("MONITOR", f"线程异常退出: {e}")
    log.warn("MONITOR", "线程结束")


def _gateway_loop():
    log.info("GATEWAY", "线程启动")
    import asyncio
    try:
        from gateway.gateway import main
        asyncio.run(main())
    except Exception as e:
        log.error("GATEWAY", f"异常退出: {e}")
    log.warn("GATEWAY", "线程结束")


# ── 命令 ──


def _ensure_db_initialized():
    """检查数据库表是否存在, 不存在则自动 init_db 建表(适配全新 data 卷);
    已存在也执行幂等迁移（补新列， session_mission 扩列等）。"""
    import sqlite3 as _sq
    try:
        config.DB_PATH.parent.mkdir(parents=True, exist_ok=True)
        conn = _sq.connect(str(config.DB_PATH))
        tables = [r[0] for r in conn.execute(
            "SELECT name FROM sqlite_master WHERE type='table'")]
        conn.close()
        if tables:
            from service.init_db import init_db
            init_db(config.DB_PATH)   # 幂等建表 + _migrate 补列（已有库也会执行迁移）
            log.info("SVC", f"[init] 数据库已存在，执行幂等迁移 ({len(tables)} 表)")
            return
    except Exception as e:
        log.warning("SVC", f"[init] 数据库检查失败: {e}")
    try:
        from service.init_db import init_db
        init_db(config.DB_PATH)
        log.info("SVC", f"[init] 数据库自动初始化完成: {config.DB_PATH}")
    except Exception as e:
        log.error("SVC", f"[init] 数据库初始化失败: {e}")

def cmd_run():
    signal.signal(signal.SIGTERM, _signal_handler)
    signal.signal(signal.SIGINT, _signal_handler)

    # 强制统一 DB 路径（修复 _find_project_root 在动态加载模块时的解析歧义）
    os.environ["PHONEFLOW_DB_PATH"] = str(config.DB_PATH)

    # ── DB 自动初始化(卷挂载的 data/ 是新的则建表) ──
    _ensure_db_initialized()

    log.info("SVC", "=" * 50)
    log.info("SVC", "PhoneFlow Service 启动")
    log.info("SVC", f"WS网关={config.WS_URL}")
    log.info("SVC", f"数据库={config.DB_PATH}")
    log.info("SVC", f"日志目录={config.LOG_DIR}")
    log.info("SVC", f"服务配置: WEB={config.ENABLE_WEB} WS_WATCH={config.ENABLE_WS_WATCH} DEVICE_MONITOR={config.ENABLE_DEVICE_MONITOR} GATEWAY={config.ENABLE_PY_GATEWAY}")

    config.LOG_DIR.mkdir(parents=True, exist_ok=True)

    # ① WS Watch
    threads = []
    if config.ENABLE_WS_WATCH:
        log.info("SVC", "[2/3] 启动 WS Device Watch...")
        t = threading.Thread(target=_ws_watch_loop, name="ws_watch", daemon=True)
        t.start()
        threads.append(t)
        log.info("SVC", f"  ws_watch 线程已启动 (daemon)")
    else:
        log.info("SVC", "[2/3] WS Device Watch 已禁用")

    # ③ Web UI
    if config.ENABLE_WEB:
        log.info("SVC", "[3/3] 启动 Web UI...")
        t = threading.Thread(target=_web_loop, name="web_ui", daemon=True)
        t.start()
        threads.append(t)
        log.info("SVC", f"  web_ui 线程已启动 (daemon)")
    else:
        log.info("SVC", "[3/3] Web UI 已禁用")

    # ④ 设备监控（在线检测 + 离线告警，轮询 device_logs）
    if config.ENABLE_DEVICE_MONITOR:
        log.info("SVC", "[4/4] 启动 Device Monitor...")
        t = threading.Thread(target=_device_monitor_loop, name="device_monitor", daemon=True)
        t.start()
        threads.append(t)
        log.info("SVC", "  device_monitor 线程已启动 (daemon)")
    else:
        log.info("SVC", "[4/4] Device Monitor 已禁用")

    # ⑤ Python 开源网关（start.sh --gateway 启用）
    if config.ENABLE_PY_GATEWAY:
        log.info("SVC", "[5] 启动 Python Gateway...")
        t = threading.Thread(target=_gateway_loop, name="py_gateway", daemon=True)
        t.start()
        threads.append(t)
        log.info("SVC", "  py_gateway 线程已启动 (daemon)")
    else:
        log.info("SVC", "[5] Python Gateway 未启用（start.sh --gateway）")

    log.info("SVC", "所有服务就绪，等待中...")

    try:
        while not _stop_event.is_set():
            time.sleep(1)
    except KeyboardInterrupt:
        log.info("SVC", "收到 KeyboardInterrupt")
    log.info("SVC", "服务已停止")



def _load_env_file():
    """启动时加载 env/.env.dev 配置（如 VISION_ENHANCE）到 os.environ，供所有子进程继承"""
    env_file = BASE / "env" / ".env.dev"
    if not env_file.exists():
        return
    for line in env_file.read_text(encoding="utf-8").splitlines():
        line = line.strip()
        if not line.startswith("export "):
            continue
        kv = line[7:].split("=", 1)
        if len(kv) == 2:
            os.environ.setdefault(kv[0], kv[1].strip().strip('"'))


def cmd_start():
    _load_env_file()

    pid = os.fork() if os.name == 'posix' else 0
    if pid > 0:
        pidfile = Path("/tmp/phoneflow/service.pid")
        pidfile.parent.mkdir(parents=True, exist_ok=True)
        pidfile.write_text(str(pid))
        print(f"PhoneFlow Service 已启动 (PID={pid})")
        sys.exit(0)
    cmd_run()


def cmd_stop():
    pidfile = Path("/tmp/phoneflow/service.pid")
    if pidfile.exists():
        try:
            pid = int(pidfile.read_text().strip())
            log.info("SVC", f"正在停止 (PID={pid})...")
            os.kill(pid, signal.SIGTERM)
            print(f"PhoneFlow Service 已停止 (PID={pid})")
        except Exception as e:
            print(f"停止失败: {e}")
        pidfile.unlink(missing_ok=True)
    else:
        print("PhoneFlow Service 未运行")


def cmd_status():
    pidfile = Path("/tmp/phoneflow/service.pid")
    pid = None
    running = False
    if pidfile.exists():
        try:
            pid = int(pidfile.read_text().strip())
            os.kill(pid, 0)
            running = True
        except:
            pidfile.unlink(missing_ok=True)

    import sqlite3
    print(f"\n{'组件':30s} {'状态':12s} {'详情'}")
    print("-" * 65)

    svc_s = "[✅] \u8fd0\u884c\u4e2d" if running else "[❌] \u672a\u8fd0\u884c"
    print(f"{'PhoneFlow Service':30s} {svc_s:12s} {'PID=' + str(pid) if pid else ''}")

    r = subprocess.run(["ss", "-tlnp"], capture_output=True, text=True, timeout=5)
    web = "[✅] \u8fd0\u884c\u4e2d" if "5000" in r.stdout else "[❌] \u672a\u8fd0\u884c"
    print(f"{'  Web UI (:5000)':30s} {web:12s}")

    try:
        conn = sqlite3.connect(str(config.DB_PATH))
        row = conn.execute(
            "SELECT device_id, state, updated_at FROM device_info WHERE state='online' ORDER BY updated_at DESC LIMIT 1"
        ).fetchone()
        conn.close()
        if row:
            print(f"{'  设备在线':30s} {'[✅]':12s} {row[0]} (最后更新: {row[2]})")
        else:
            print(f"{'  设备在线':30s} {'[❌]':12s} 无在线设备")
    except:
        print(f"{'  设备在线':30s} {'[❌]':12s} DB 不可读")


if __name__ == "__main__":
    _load_env_file()
    cmds = {"start": cmd_start, "stop": cmd_stop, "status": cmd_status, "run": cmd_run}
    fn = cmds.get(sys.argv[1] if len(sys.argv) > 1 else "status")
    if fn:
        fn()
    else:
        print(f"\u7528\u6cd5: python3 server.py {{start|stop|status|run}}")
