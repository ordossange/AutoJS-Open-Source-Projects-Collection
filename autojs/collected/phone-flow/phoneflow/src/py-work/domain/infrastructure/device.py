"""infrastructure/device — 设备操作层（直连 util_device 传输，业务语义封装）

从 cmd_action/_device_op 抽取的 return 版：
  - lock/unlock: 设备锁（gate 表）
  - submit: 提交脚本执行（$p 注入 + 输出包装 + util_device.run）
  - probe_point / probe_line: 探针执行

依赖 util_device.run（WS 传输底层），不经过 cmd_action 脚本。
"""

import os
import sys
import json

_PYW = os.path.dirname(os.path.dirname(os.path.dirname(os.path.abspath(__file__))))  # = src/py-work
if _PYW not in sys.path:
    sys.path.insert(0, _PYW)
from scripte.device import util_device  # noqa: E402
from .db import get_db  # noqa: E402
from .log import info, warn, error  # noqa: E402


# ── 锁 ──

def _require_lock(device_id, owner_id):
    """校验设备锁，返回 gate_id（无锁返回空）"""
    if not owner_id:
        return ""
    conn = get_db()
    r = conn.execute(
        "SELECT gate_id FROM device_action_gate WHERE device_id=? AND owner_id=? "
        "AND status='locked' AND expires_at>=datetime('now','localtime')",
        (device_id, owner_id)).fetchone()
    conn.close()
    return r["gate_id"] if r else ""


def lock(device_id, scene_type, owner_id, task_name, timeout_sec=""):
    """锁设备（E2）。成功返回 gate_id，占用抛 RuntimeError。"""
    conn = get_db()
    DEFAULT_TIMEOUT = 7200
    timeout = int(timeout_sec) if timeout_sec else DEFAULT_TIMEOUT
    import time
    expires = time.strftime("%Y-%m-%d %H:%M:%S", time.localtime(time.time() + timeout))
    gate_id = f"gt_{device_id}_{os.urandom(4).hex()}"
    # 占用检查
    busy = conn.execute(
        "SELECT owner_id, task_name, expires_at FROM device_action_gate "
        "WHERE device_id=? AND status='locked' AND expires_at>=datetime('now','localtime')",
        (device_id,)).fetchone()
    if busy and busy["owner_id"] != owner_id:
        conn.close()
        raise RuntimeError(f"device_busy by={busy['owner_id']} expires_at={busy['expires_at']}")
    if busy and busy["owner_id"] == owner_id:
        gate_id = conn.execute(
            "SELECT gate_id FROM device_action_gate WHERE device_id=? AND status='locked'",
            (device_id,)).fetchone()[0]
    else:
        conn.execute("""INSERT INTO device_action_gate (gate_id, device_id, scene_type, owner_id,
                        task_name, status, locked_at, expires_at)
                        VALUES (?,?,?,?,?,'locked',datetime('now','localtime'),?)""",
                     (gate_id, device_id, scene_type, owner_id, task_name, expires))
        conn.commit()
    conn.close()
    info("ACTION", f"设备锁定 device={device_id} gate={gate_id}")
    return gate_id


def unlock(device_id, owner_id):
    """释放设备锁（E21）。返回是否成功。"""
    conn = get_db()
    r = conn.execute(
        "SELECT gate_id FROM device_action_gate WHERE device_id=? AND owner_id=? AND status='locked'",
        (device_id, owner_id)).fetchone()
    if not r:
        conn.close()
        return False
    conn.execute("UPDATE device_action_gate SET status='unlocked', unlocked_at=datetime('now','localtime') "
                 "WHERE gate_id=?", (r["gate_id"],))
    conn.commit()
    conn.close()
    info("ACTION", f"设备解锁 device={device_id}")
    return True


def get_lock_status(device_id):
    """查设备当前锁状态 → dict（未锁/过期返回 locked=False）"""
    conn = get_db()
    r = conn.execute(
        "SELECT gate_id, owner_id, task_name, expires_at FROM device_action_gate "
        "WHERE device_id=? AND status='locked' AND expires_at>=datetime('now','localtime')",
        (device_id,)).fetchone()
    conn.close()
    if not r:
        return {"locked": False}
    return {"locked": True, "gate_id": r["gate_id"], "owner_id": r["owner_id"],
            "task_name": r["task_name"], "expires_at": r["expires_at"]}


def force_unlock(device_id):
    """强制释放设备锁（无视 owner，管理级兜底）。返回释放数。"""
    conn = get_db()
    cur = conn.execute(
        "UPDATE device_action_gate SET status='unlocked', unlocked_at=datetime('now','localtime') "
        "WHERE device_id=? AND status='locked' AND expires_at>=datetime('now','localtime')",
        (device_id,))
    conn.commit()
    n = cur.rowcount
    conn.close()
    if n:
        warn("ACTION", f"设备锁强制释放 device={device_id} count={n}")
    return n


# ── 脚本提交 ──

def submit(device_id, script, owner_id="", *, mode="sync", timeout=35, params=None):
    """提交脚本到设备执行（E16/E11）。校验锁 + $p 注入 + util_device.run。
    返回 {ok, action_id, result, executed...}
    """
    gate = _require_lock(device_id, owner_id)
    if not gate:
        return {"ok": False, "error": "无权操作，请先 lock", "need_lock": True}

    # $p 注入 + 输出包装（对齐 cmd_action._inject_vars/_build_output_wrapper 简化）
    if "$p" not in script:
        script = "var $p = {};\n" + script
    if mode == "async":
        script += '\nif(typeof $p.__result__!=="undefined"){console.log("[BIZ] JOB_DONE:"+JSON.stringify($p.__result__));}'
    else:
        script += '\nif(typeof $p.__result__!=="undefined"){console.log("Result:"+JSON.stringify($p.__result__));}'

    return util_device.run(device_id, script, mode=mode, timeout=timeout, tag="auto")


def submit_async(device_id, script, owner_id="", timeout=35):
    """异步提交（只等 ACK）"""
    return submit(device_id, script, owner_id, mode="async", timeout=timeout)


# ── 探针 ──

def probe_point(device_id, probe_expr, owner: str = ""):
    """单探针执行（$p 包装）→ YES/NO"""
    wrapped = '''try {
  var _r = Boolean(PROBE);
  $p.__result__ = {status: 'success', data: {probe_result: (_r ? "YES" : "NO")}};
} catch(e) {
  $p.__result__ = {status: 'error', data: {probe_result: "ERROR", error: e.message}};
}'''.replace("PROBE", probe_expr)
    r = submit(device_id, wrapped, owner or "probe_check")
    if not r.get("ok"):
        return "NO"
    import re
    raw = r.get("result", {}).get("raw", "") if isinstance(r.get("result"), dict) else str(r.get("result", ""))
    m = re.search(r'Result:\s*(\{[\s\S]*\})', raw or "")
    if m:
        try:
            return (json.loads(m.group(1)).get("data", {}) or {}).get("probe_result", "NO")
        except Exception:
            return "NO"
    return "NO"


def probe_line(device_id, app_probe, page_probes, owner: str = ""):
    """探针矩阵（app 探针 + 所有页探针）→ {app_hit, hits, results}
    page_probes: [{page_id, probe}]
    """
    lines = ["try {"]
    lines.append("  var r = {};")
    lines.append(f"  r['__app__'] = (function(){{ try {{ return Boolean({app_probe}); }} catch(e) {{ return false; }} }})();")
    lines.append("  if (!r['__app__']) {")
    lines.append("    console.log('ReturnResult:' + JSON.stringify({app_hit: false, results: r, hits: []}));")
    lines.append("  } else {")
    for page_id, probe in page_probes:
        if not probe:
            continue
        lines.append(f"    r['{page_id}'] = (function(){{ try {{ return Boolean({probe}); }} catch(e) {{ return false; }} }})();")
    lines.append("    var hits = Object.keys(r).filter(function(k){ return k !== '__app__' && r[k]; });")
    lines.append("    console.log('ReturnResult:' + JSON.stringify({app_hit: true, results: r, hits: hits}));")
    lines.append("  }")
    lines.append("} catch(e) {")
    lines.append("  console.log('ReturnResult:' + JSON.stringify({error: (e.message || String(e))}));")
    lines.append("}")
    wrapped = "\n".join(lines)

    r = submit(device_id, wrapped, owner or "probe_check")
    if not r.get("ok"):
        # app 零认知（无 app 探针）
        if "app probe not found" in str(r.get("error", "")):
            return {"ok": False, "error": "app probe not found"}
        return {"ok": False, "error": r.get("error", "probe-line failed")}

    # 结果解析: util_device.run 可能返回已解析 dict（result.app_hit/hits）或原始字符串（result.raw）
    result = r.get("result")
    if isinstance(result, dict):
        if "app_hit" in result or "hits" in result:
            return {"ok": True, "app_hit": result.get("app_hit"), "hits": result.get("hits", []),
                    "results": result.get("results", {})}
        raw = result.get("raw", "")
    else:
        raw = str(result or "")

    import re
    m = re.search(r'ReturnResult:\s*(\{[\s\S]*\})', raw or "")
    if m:
        try:
            data = json.loads(m.group(1))
            return {"ok": True, "app_hit": data.get("app_hit"), "hits": data.get("hits", []),
                    "results": data.get("results", {})}
        except Exception:
            return {"ok": False, "error": f"解析失败: {raw[:200]}"}
    return {"ok": False, "error": f"无 ReturnResult: {raw[:200]}"}
