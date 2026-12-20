#!/usr/bin/env python3
"""操作统计报告：执行次数/成功率/耗时/异常分布"""
import sys, json, sqlite3, os

_INFRA = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
if _INFRA not in sys.path:
    sys.path.insert(0, _INFRA)
from bootstrap import PROJECT_ROOT
DB_PATH = os.environ.get("PHONEFLOW_DB_PATH", os.path.join(PROJECT_ROOT, "data", "phoneflow.db"))

def get_db():
    conn = sqlite3.connect(DB_PATH)
    conn.row_factory = sqlite3.Row
    return conn

DEVICE_FILTER = ""  # global override, set before calling report()

def q(sql, params=None):
    """Run query with optional device filter"""
    conn = get_db()
    try:
        if DEVICE_FILTER:
            sql = sql.replace("__DW__", "WHERE device_id=?")
            params = (DEVICE_FILTER)
        else:
            sql = sql.replace("__DW__", "")
        if params:
            return conn.execute(sql, params).fetchall()
        return conn.execute(sql).fetchall()
    finally:
        conn.close()

def report(device_id=""):
    global DEVICE_FILTER
    DEVICE_FILTER = device_id

    conn = get_db()
    try:
        print("=" * 52)
        print("  PhoneFlow 操作统计报告")
        print("=" * 52)
        print()
        print(f"设备: {device_id or '全部'}")
        print()

        # 总览
        total = conn.execute("SELECT COUNT(*) FROM device_action").fetchone()[0]
        if device_id:
            total = conn.execute("SELECT COUNT(*) FROM device_action WHERE device_id=?", (device_id,)).fetchone()[0]
            completed = conn.execute("SELECT COUNT(*) FROM device_action WHERE device_id=? AND status='completed'", (device_id,)).fetchone()[0]
            failed = conn.execute("SELECT COUNT(*) FROM device_action WHERE device_id=? AND status='failed'", (device_id,)).fetchone()[0]
            queued = conn.execute("SELECT COUNT(*) FROM device_action WHERE device_id=? AND status='queued'", (device_id,)).fetchone()[0]
        else:
            completed = conn.execute("SELECT COUNT(*) FROM device_action WHERE status='completed'").fetchone()[0]
            failed = conn.execute("SELECT COUNT(*) FROM device_action WHERE status='failed'").fetchone()[0]
            queued = conn.execute("SELECT COUNT(*) FROM device_action WHERE status='queued'").fetchone()[0]

        print(f"  总操作: {total} 次")
        if total:
            print(f"  完成:   {completed} ({completed*100//total}%)")
            print(f"  失败:   {failed}  ({failed*100//total}%)")
            print(f"  排队中: {queued}  ({queued*100//total}%)")
        print()

        # 按类型成功率
        print("按类型成功率:")
        if device_id:
            rows = conn.execute("SELECT action_type, COUNT(*) as total, SUM(CASE WHEN status='completed' THEN 1 ELSE 0 END) as ok FROM device_action WHERE device_id=? AND status IN ('completed','failed') GROUP BY action_type ORDER BY action_type", (device_id,)).fetchall()
        else:
            rows = conn.execute("SELECT action_type, COUNT(*) as total, SUM(CASE WHEN status='completed' THEN 1 ELSE 0 END) as ok FROM device_action WHERE status IN ('completed','failed') GROUP BY action_type ORDER BY action_type").fetchall()
        for r in rows:
            rate = r['ok'] * 100 // r['total'] if r['total'] else 0
            print(f"  {r['action_type']:15s} | {r['ok']}/{r['total']} ({rate}%)")
        print()

        # Gate 统计
        print("Gate 锁:")
        if device_id:
            total_gates = conn.execute("SELECT COUNT(*) FROM device_action_gate WHERE device_id=?", (device_id,)).fetchone()[0]
            locked = conn.execute("SELECT COUNT(*) FROM device_action_gate WHERE device_id=? AND status='locked'", (device_id,)).fetchone()[0]
            unlocked = conn.execute("SELECT COUNT(*) FROM device_action_gate WHERE device_id=? AND status='unlocked'", (device_id,)).fetchone()[0]
        else:
            total_gates = conn.execute("SELECT COUNT(*) FROM device_action_gate").fetchone()[0]
            locked = conn.execute("SELECT COUNT(*) FROM device_action_gate WHERE status='locked'").fetchone()[0]
            unlocked = conn.execute("SELECT COUNT(*) FROM device_action_gate WHERE status='unlocked'").fetchone()[0]
        print(f"  总锁定: {total_gates} | 已解锁: {unlocked} | 当前锁定: {locked}")

        if locked:
            print("  锁定详情:")
            if device_id:
                rows = conn.execute("SELECT gate_id, owner_id, device_id, expires_at, locked_at FROM device_action_gate WHERE device_id=? AND status='locked'", (device_id,)).fetchall()
            else:
                rows = conn.execute("SELECT gate_id, owner_id, device_id, expires_at, locked_at FROM device_action_gate WHERE status='locked'").fetchall()
            for r in rows:
                print(f"    gate={r['gate_id'][:20]} device={r['device_id']} owner={r['owner_id'][:20]} expires={r['expires_at']}")
        print()

        # 最近7天异常分布
        print("异常分布（按错误类型，近7天）:")
        if device_id:
            rows = conn.execute("SELECT error, COUNT(*) as cnt FROM device_action WHERE device_id=? AND status='failed' AND error IS NOT NULL AND error!='' AND datetime(created_at) >= datetime('now', '-7 days', 'localtime') GROUP BY error ORDER BY cnt DESC LIMIT 10", (device_id,)).fetchall()
        else:
            rows = conn.execute("SELECT error, COUNT(*) as cnt FROM device_action WHERE status='failed' AND error IS NOT NULL AND error!='' AND datetime(created_at) >= datetime('now', '-7 days', 'localtime') GROUP BY error ORDER BY cnt DESC LIMIT 10").fetchall()
        if rows:
            for r in rows:
                err = r['error'][:55]
                print(f"  {err:55s} | {r['cnt']}次")
        else:
            print("  （近7天无失败记录）")
        print()

        # 耗时统计
        print("耗时统计（最近100条有耗时数据的）:")
        times = []
        if device_id:
            rows = conn.execute("SELECT started_at, finished_at FROM device_action WHERE device_id=? AND status='completed' AND started_at IS NOT NULL AND finished_at IS NOT NULL ORDER BY COALESCE(finished_at, created_at) DESC LIMIT 100", (device_id,)).fetchall()
        else:
            rows = conn.execute("SELECT started_at, finished_at FROM device_action WHERE status='completed' AND started_at IS NOT NULL AND finished_at IS NOT NULL ORDER BY COALESCE(finished_at, created_at) DESC LIMIT 100").fetchall()
        for r in rows:
            try:
                from datetime import datetime
                s = datetime.strptime(r['started_at'], "%Y-%m-%d %H:%M:%S")
                f = datetime.strptime(r['finished_at'], "%Y-%m-%d %H:%M:%S")
                t = (f - s).total_seconds()
                if t > 0 and t < 3600:
                    times.append(t)
            except:
                pass
        if times:
            avg = sum(times) / len(times)
            mx = max(times)
            mn = min(times)
            times.sort()
            p95 = times[int(len(times) * 0.95)] if len(times) >= 20 else times[-1]
            print(f"  平均: {avg:.1f}s | 最小: {mn:.1f}s | 最大: {mx:.1f}s | P95: {p95:.1f}s")
            print(f"  样本数: {len(times)}")
        else:
            print("  无有效耗时数据（started_at/finished_at 缺失）")

        print()
        print("=" * 52)
    finally:
        conn.close()


# ═══════════════════════════════════════════════
# board 命令 — 任务执行看板
# ═══════════════════════════════════════════════

def cmd_board(session_id=""):
    """展示一次任务执行的完整看板（适配当前DB schema）"""
    conn = get_db()
    cur = conn.cursor()
    
    if not session_id:
        cur.execute("SELECT session_id FROM session_record ORDER BY rowid DESC LIMIT 1")
        row = cur.fetchone()
        if not row:
            print(json.dumps({"ok": False, "error": "没有session数据"}))
            return
        session_id = row[0]
    
    # 1. Session 信息
    cur.execute("""SELECT session_id, device_id, status, goal, mission_mode, created_at
                    FROM session_record WHERE session_id=?""", (session_id,))
    sr = cur.fetchone()
    if not sr:
        print(json.dumps({"ok": False, "error": f"session {session_id} 不存在"}))
        return
    
    lines = []
    lines.append("=" * 70)
    lines.append(f"  会话: {session_id}")
    lines.append(f"  目标: {sr['goal'] or '(空)'}")
    lines.append(f"  设备: {sr['device_id']}  |  模式: {sr['mission_mode'] or '?'}  |  状态: {sr['status']}  |  创建: {sr['created_at'] or '?'}")
    
    # 2. Plan Steps
    cur.execute("""SELECT id, step_index, description, status
                    FROM session_plan_step 
                    WHERE session_id=? 
                    ORDER BY step_index""", (session_id,))
    steps = cur.fetchall()
    
    lines.append(f"\n{'─' * 70}")
    lines.append(f"  规划步骤 ({len(steps)}步)")
    lines.append(f"{'─' * 70}")
    
    for s in steps:
        icon = {"completed": "✅", "executing": "⏳", "planned": "⬜", 
                "failed": "❌", "skipped": "⏭️", "amended": "🔄"}.get(s['status'], '⬜')
        lines.append(f"  {icon} [{s['step_index']}] {s['description']}")
        
        # 3. Step Actions（适配旧schema: phase/action_id/content）
        cur.execute("""SELECT id, action_index, action, type, target, phase, description, fun_id, action_id, cycle_index, status, content
                        FROM session_step_action 
                        WHERE step_id=? 
                        ORDER BY action_index""", (s['id'],))
        acts = cur.fetchall()
        
        if acts:
            for a in acts:
                a_icon = {"completed": "✅", "executing": "⏳", "pending": "○", 
                          "failed": "❌", "skipped": "⏭️"}.get(a['status'], '○')
                retry = f" (第{a['cycle_index']+1}次)" if a['cycle_index'] and a['cycle_index'] > 0 else ""
                action_label = a['action'] or a['phase'] or a['description'] or '(无)'
                a_type = f"[{a['type']}]" if a['type'] else ""
                a_target = f" {a['target']}" if a['target'] else ""
                lines.append(f"    {a_icon} [{a['action_index']}] {action_label} {a_type}{a_target}{retry}")
                
                if a['fun_id']:
                    lines.append(f"       fun_id={a['fun_id']}")
                
                aid = a['action_id']
                if aid and aid != '0':
                    lines.append(f"       action_id: {aid[:30]}...")
                    # 4. Device Action
                    cur.execute("""SELECT action_type, substr(script,1,120) as sc, 
                                       substr(response,1,120) as rp, status
                                    FROM device_action WHERE action_id=?""", (aid,))
                    da = cur.fetchone()
                    if da:
                        d_icon = "✅" if da['status'] == 'completed' else "❌"
                        lines.append(f"       {d_icon} device_action: type={da['action_type']}  status={da['status']}")
                        lines.append(f"          脚本: {da['sc'] or '(空)'}")
                        lines.append(f"          返回: {da['rp'] or '(空)'}")
                    else:
                        lines.append(f"       ⚠️ device_action 未找到")
                
                # content 里可能含感知/验证结果
                c = a['content']
                if c and c != '{}':
                    try:
                        cj = json.loads(c)
                        if isinstance(cj, dict) and len(cj) > 0:
                            summary = str(list(cj.keys())[:3])
                            lines.append(f"       content: {summary}")
                    except:
                        pass
    
    # 5. 摘要
    lines.append(f"\n{'─' * 70}")
    done = sum(1 for s in steps if s['status'] == 'completed')
    failed = sum(1 for s in steps if s['status'] in ('failed', 'skipped'))
    lines.append(f"  摘要: {done}完成/{failed}失败/{len(steps)}总步骤")
    
    print('\n'.join(lines))
    conn.close()






if __name__ == "__main__":
    if len(sys.argv) >= 2 and sys.argv[1] == "board":
        session_id = sys.argv[2] if len(sys.argv) >= 3 else ""
        cmd_board(session_id)
    else:
        device_id = sys.argv[1] if len(sys.argv) > 1 else ""
        report(device_id)



# ═══════════════════════════════════════════════
# board 命令 — 任务执行看板
# ═══════════════════════════════════════════════

def cmd_board(session_id=""):
    """展示一次任务执行的完整看板（适配当前DB schema）"""
    conn = get_db()
    cur = conn.cursor()
    
    if not session_id:
        cur.execute("SELECT session_id FROM session_record ORDER BY rowid DESC LIMIT 1")
        row = cur.fetchone()
        if not row:
            print(json.dumps({"ok": False, "error": "没有session数据"}))
            return
        session_id = row[0]
    
    # 1. Session 信息
    cur.execute("""SELECT session_id, device_id, status, goal, mission_mode, created_at
                    FROM session_record WHERE session_id=?""", (session_id,))
    sr = cur.fetchone()
    if not sr:
        print(json.dumps({"ok": False, "error": f"session {session_id} 不存在"}))
        return
    
    lines = []
    lines.append("=" * 70)
    lines.append(f"  会话: {session_id}")
    lines.append(f"  目标: {sr['goal'] or '(空)'}")
    lines.append(f"  设备: {sr['device_id']}  |  模式: {sr['mission_mode'] or '?'}  |  状态: {sr['status']}  |  创建: {sr['created_at'] or '?'}")
    
    # 2. Plan Steps
    cur.execute("""SELECT id, step_index, description, status
                    FROM session_plan_step 
                    WHERE session_id=? 
                    ORDER BY step_index""", (session_id,))
    steps = cur.fetchall()
    
    lines.append(f"\n{'─' * 70}")
    lines.append(f"  规划步骤 ({len(steps)}步)")
    lines.append(f"{'─' * 70}")
    
    for s in steps:
        icon = {"completed": "✅", "executing": "⏳", "planned": "⬜", 
                "failed": "❌", "skipped": "⏭️", "amended": "🔄"}.get(s['status'], '⬜')
        lines.append(f"  {icon} [{s['step_index']}] {s['description']}")
        
        # 3. Step Actions（适配旧schema: phase/action_id/content）
        cur.execute("""SELECT id, action_index, phase, description, fun_id, action_id, cycle_index, status, content
                        FROM session_step_action 
                        WHERE step_id=? 
                        ORDER BY action_index""", (s['id'],))
        acts = cur.fetchall()
        
        if acts:
            for a in acts:
                a_icon = {"completed": "✅", "executing": "⏳", "pending": "○", 
                          "failed": "❌", "skipped": "⏭️"}.get(a['status'], '○')
                retry = f" (第{a['cycle_index']+1}次)" if a['cycle_index'] and a['cycle_index'] > 0 else ""
                action_label = a['action'] or a['phase'] or a['description'] or '(无)'
                a_type = f"[{a['type']}]" if a['type'] else ""
                a_target = f" {a['target']}" if a['target'] else ""
                lines.append(f"    {a_icon} [{a['action_index']}] {action_label} {a_type}{a_target}{retry}")
                
                if a['fun_id']:
                    lines.append(f"       fun_id={a['fun_id']}")
                
                aid = a['action_id']
                if aid and aid != '0':
                    lines.append(f"       action_id: {aid[:30]}...")
                    # 4. Device Action
                    cur.execute("""SELECT action_type, substr(script,1,120) as sc, 
                                       substr(response,1,120) as rp, status
                                    FROM device_action WHERE action_id=?""", (aid,))
                    da = cur.fetchone()
                    if da:
                        d_icon = "✅" if da['status'] == 'completed' else "❌"
                        lines.append(f"       {d_icon} device_action: type={da['action_type']}  status={da['status']}")
                        lines.append(f"          脚本: {da['sc'] or '(空)'}")
                        lines.append(f"          返回: {da['rp'] or '(空)'}")
                    else:
                        lines.append(f"       ⚠️ device_action 未找到")
                
                # content 里可能含感知/验证结果
                c = a['content']
                if c and c != '{}':
                    try:
                        cj = json.loads(c)
                        if isinstance(cj, dict) and len(cj) > 0:
                            summary = str(list(cj.keys())[:3])
                            lines.append(f"       content: {summary}")
                    except:
                        pass
    
    # 5. 摘要
    lines.append(f"\n{'─' * 70}")
    done = sum(1 for s in steps if s['status'] == 'completed')
    failed = sum(1 for s in steps if s['status'] in ('failed', 'skipped'))
    lines.append(f"  摘要: {done}完成/{failed}失败/{len(steps)}总步骤")
    
    print('\n'.join(lines))
    conn.close()




