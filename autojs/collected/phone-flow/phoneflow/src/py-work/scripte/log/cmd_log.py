"""
通用日志记录命令 — 任意流程(SKILL/算法/脚本)往 service.log 写日志

能力名: cmd-log
触发场景:
  适用: 需要记录核心步骤/产出的日志（探索/执行/脚本调试/任务回溯）
  不适用: 无

用法:
  python3 cmd_log.py <module> <message> [key=value...]
    module   — 业务模块名(EXPLORE/EXECUTE/SCRIPT/TASK/ALGO...)，service.log 按此过滤
    message  — 日志内容(核心步骤描述/产出)
    key=value — 可选附加键值对(device_id=, app_id=, page_id=, fun_id=, event=...)

示例:
  python3 cmd_log.py EXPLORE "页面探索开始" device_id=test0 app_id=高德地图 page_id=amap_home
  python3 cmd_log.py EXPLORE "生成fun成功" fun_id=7 type=navigation desc=点登录
  python3 cmd_log.py EXPLORE "探针验证" fun_id=7 probe_result=YES
  python3 cmd_log.py EXECUTE "执行打卡fun" fun_id=51 result=success

service.log 输出:
  [2026-08-12 15:10:00] [INFO] [phoneflow_service] [EXPLORE] 页面探索开始 device_id=test0 app_id=高德地图 page_id=amap_home
"""

import sys, os

# 复用共享 util_log（写 service.log，与 META/ACTION 同源）
_SHARED = os.path.join(os.path.dirname(os.path.dirname(os.path.dirname(os.path.abspath(__file__)))), 'scripts')
if _SHARED not in sys.path:
    sys.path.insert(0, _SHARED)
try:
    from util_log import log_info, log_warn, log_error
except ImportError:
    def log_info(m, s, **c): print(f"[INFO] [{m}] {s}")
    def log_warn(m, s, **c): print(f"[WARN] [{m}] {s}")
    def log_error(m, s, **c): print(f"[ERROR] [{m}] {s}")


def cmd_log(module, message, level="info", **ctx):
    """写一条业务日志到 service.log。level: info|warn|error"""
    if level == "warn":
        log_warn(module, message, **ctx)
    elif level == "error":
        log_error(module, message, **ctx)
    else:
        log_info(module, message, **ctx)
    return {"ok": True, "module": module, "message": message}


if __name__ == "__main__":
    # 解析: module message [level=info] [key=value...]
    if len(sys.argv) < 3:
        print("usage: cmd_log.py <module> <message> [level=info|warn|error] [key=value...]")
        sys.exit(1)
    module = sys.argv[1]
    message = sys.argv[2]
    level = "info"
    ctx = {}
    for arg in sys.argv[3:]:
        if "=" in arg:
            k, v = arg.split("=", 1)
            if k == "level":
                level = v
            else:
                ctx[k] = v
    cmd_log(module, message, level=level, **ctx)
    import json
    print(json.dumps({"ok": True, "module": module, "message": message, "level": level}))
