# AutoXBridge 严格验收脚本（按 2026-12-05 验收报告第 5 节 + 全部 14 工具 + 错误路径）
# 覆盖：A 执行/B 排队取消、同请求重试与换页签冲突、cancel/stop 分离、重启恢复、
#       超时->unknown、参数校验、授权、emoji 代理对、单实例。
import json, os, queue, shutil, subprocess, sys, threading, time

try:
    sys.stdout.reconfigure(encoding='utf-8', errors='replace')
    sys.stderr.reconfigure(encoding='utf-8', errors='replace')
except Exception:
    pass

# 脚本相对路径（不写死作者机器路径）：<bridge>/build/Release
ROOT = os.path.join(os.path.dirname(os.path.abspath(__file__)), 'build', 'Release')
EXE = os.path.join(ROOT, 'AutoXBridge.exe')
CFG = os.path.join(ROOT, 'bridge.json')
REPORT = os.path.join(ROOT, 'test_acceptance_report.txt')
results = []


def check(name, cond, detail=''):
    results.append((name, bool(cond), str(detail)[:400]))
    print(('PASS ' if cond else 'FAIL ') + name + (' | ' + str(detail)[:400] if detail else ''))


class Client:
    def __init__(self):
        self.p = subprocess.Popen([EXE], stdin=subprocess.PIPE, stdout=subprocess.PIPE,
                                  stderr=subprocess.PIPE)
        self.q = queue.Queue()
        threading.Thread(target=self._reader, daemon=True).start()
        self.nid = 0

    def _reader(self):
        for line in self.p.stdout:
            self.q.put(line)

    def send(self, msg, timeout=90, expect_reply=True):
        self.nid += 1
        if 'id' not in msg:
            msg['id'] = self.nid
        self.p.stdin.write((json.dumps(msg, ensure_ascii=False) + '\n').encode('utf-8'))
        self.p.stdin.flush()
        if not expect_reply:
            return None
        try:
            line = self.q.get(timeout=timeout)
        except queue.Empty:
            raise TimeoutError('等待响应超时: ' + str(msg.get('method')))
        return json.loads(line.decode('utf-8'))

    def call(self, name, args=None, timeout=90):
        r = self.send({'jsonrpc': '2.0', 'method': 'tools/call',
                       'params': {'name': name, 'arguments': args or {}}}, timeout=timeout)
        return r.get('result', {})

    def notification(self, method):
        self.send({'jsonrpc': '2.0', 'method': method}, expect_reply=False)

    def close(self):
        try:
            self.p.stdin.close()
        except Exception:
            pass
        try:
            self.p.wait(timeout=5)
        except Exception:
            self.p.kill()


def make_workbook():
    import openpyxl
    # P2-21：唯一文件名（不删除/覆盖已有的同名测试工作簿）
    p = os.path.join(ROOT, 'test_acceptance_%d.xlsx' % os.getpid())
    if os.path.exists(p):
        os.remove(p)
    wb = openpyxl.Workbook()
    ws = wb.active
    ws.title = '等待A'
    ws.append(['步骤ID', '流程控制', '动作类型', '执行前延迟', '参数', '执行后延迟', '循环次数', '用法备注'])
    ws.append(['S001', '', '等待毫秒', '', '8000', '', '', ''])
    ws2 = wb.create_sheet('等待B')
    ws2.append(['步骤ID', '流程控制', '动作类型', '执行前延迟', '参数', '执行后延迟', '循环次数', '用法备注'])
    ws2.append(['S001', '', '等待毫秒', '', '60000', '', '', ''])
    wb.save(p)
    return p


def read_cfg():
    with open(CFG, encoding='utf-8') as f:
        return json.load(f)


def write_cfg(cfg):
    with open(CFG, 'w', encoding='utf-8') as f:
        json.dump(cfg, f, ensure_ascii=False, indent=2)


def wait_terminal(c, run_id, timeout=60):
    end = time.time() + timeout
    while time.time() < end:
        st = c.call('autox_get_status', {'run_id': run_id})['structuredContent']
        if st.get('status') in ('succeeded', 'failed', 'cancelled', 'unknown'):
            return st
        time.sleep(0.5)
    return c.call('autox_get_status', {'run_id': run_id})['structuredContent']


def main():
    wb = make_workbook()
    # P2-21：测试隔离——不删除历史 runs；记录测试前已有目录/配置，结束时只清理本次新增项并恢复配置
    runs_root = os.path.join(ROOT, 'runs')
    os.makedirs(runs_root, exist_ok=True)
    pre_runs = set(n for n in os.listdir(runs_root)
                   if os.path.isdir(os.path.join(runs_root, n)))
    cfg_backup = None
    if os.path.exists(CFG):
        with open(CFG, encoding='utf-8') as f:
            cfg_backup = f.read()
    np_proc = None
    c = None
    try:
        np_proc = subprocess.Popen(['notepad.exe'])
        time.sleep(1.5)
        c = Client()
        # ---------- 协议 ----------
        r = c.send({'jsonrpc': '2.0', 'method': 'initialize', 'id': 'init-1',
                    'params': {'protocolVersion': '2024-11-05', 'capabilities': {},
                               'clientInfo': {'name': 'acceptance', 'version': '0.1'}}})
        check('initialize 成功', r.get('result', {}).get('serverInfo', {}).get('name') == 'AutoXBridge')
        check('initialize 字符串 id 回显', r.get('id') == 'init-1', r.get('id'))
        c.notification('notifications/initialized')
        r = c.send({'jsonrpc': '2.0', 'method': 'ping', 'id': 'ping-1'})
        check('notification 不产生响应', r.get('id') == 'ping-1', r.get('id'))
        r = c.send({'jsonrpc': '2.0', 'method': 'ping', 'id': '📊'})
        check('emoji 请求 id 原样回显（合法 UTF-8）', r.get('id') == '📊', r.get('id'))

        r = c.send({'jsonrpc': '2.0', 'method': 'tools/list', 'id': 'list-1'})
        tools = [t['name'] for t in r.get('result', {}).get('tools', [])]
        check('tools/list 14 个工具', len(tools) == 14, len(tools))
        r = c.send({'jsonrpc': '2.0', 'method': 'no/such', 'id': 'm-1'})
        check('未知方法 -32601', r.get('error', {}).get('code') == -32601)

        # ---------- 查询/感知 ----------
        check('get_version', not c.call('autox_get_version').get('isError'))
        check('list_workflows', len(c.call('autox_list_workflows')['structuredContent']['workflows']) == 1)
        wins = c.call('autox_windows')['structuredContent']['windows']
        check('windows', len(wins) > 0, len(wins))
        check('active_window', bool(c.call('autox_active_window')['structuredContent'].get('title')))
        r = c.call('autox_screenshot', {'max_side': 640})
        imgs = [x for x in r.get('content', []) if x.get('type') == 'image']
        check('screenshot 全屏', len(imgs) == 1 and r['structuredContent']['region']['w'] > 0)
        r = c.call('autox_screenshot', {'region': {'x': 50, 'y': 50, 'w': 200, 'h': 120}})
        rg = r['structuredContent']['region']
        check('screenshot 区域', rg['w'] == 200 and rg['h'] == 120, rg)
        r = c.call('autox_screenshot', {'window': '123456789'})
        check('screenshot 无效窗口', r.get('isError') and
              r['structuredContent'].get('code') == 'WINDOW_NOT_FOUND')

        # ---------- 参数校验（启动引擎前拒绝） ----------
        for name, args in [
            ('click 缺 x', {'y': 10}),
            ('click 缺 y', {'x': 10}),
            ('click 非法按钮', {'x': 10, 'y': 10, 'button': 'foo'}),
            ('wait 缺 ms', {}),
            ('screenshot region 缺 w', {'region': {'x': 0, 'y': 0, 'h': 10}}),
            ('screenshot max_side 越界', {'max_side': 99999}),
        ]:
            tool = 'autox_click' if name.startswith('click') else \
                   'autox_wait' if name.startswith('wait') else 'autox_screenshot'
            r = c.call(tool, args)
            check(name + ' -> INVALID_INPUT', r.get('isError') and
                  r['structuredContent'].get('code') == 'INVALID_INPUT', r.get('structuredContent'))

        # ---------- 授权 ----------
        r = c.call('autox_run_sheet', {'workbook': r'C:\Windows\notepad.exe', 'sheet': 'x'})
        check('未授权工作簿 -> BLOCKED', r.get('isError') and
              r['structuredContent'].get('code') == 'BLOCKED', r.get('structuredContent'))

        # ---------- 原子动作（记事本） ----------
        npwin = next((w for w in wins if w.get('process') == 'notepad.exe'), None)
        if npwin:
            h = npwin['hwnd']
            r = c.call('autox_click', {'window': h, 'x': 300, 'y': 200})
            check('click', not r.get('isError') and r['structuredContent'].get('ok'))
            r = c.call('autox_type_text', {'text': 'hello acceptance'})
            check('type_text', not r.get('isError') and r['structuredContent'].get('ok'))
            r = c.call('autox_press_key', {'keys': ['ctrl', 'a']})
            check('press_key', not r.get('isError') and r['structuredContent'].get('ok'))
            r = c.call('autox_screenshot', {'window': h, 'max_side': 600})
            check('screenshot 窗口', any(x.get('type') == 'image' for x in r.get('content', [])))
        else:
            check('notepad 动作测试', False, '未找到 notepad')
        check('wait', c.call('autox_wait', {'ms': 100})['structuredContent']['waited_ms'] == 100)

        # ---------- 同请求重试（重启前） ----------
        r = c.call('autox_run_workflow', {'workflow_id': 'demo_task_list', 'request_id': 'rep-1'})
        rid1 = r['structuredContent']['run_id']
        st = wait_terminal(c, rid1, 60)
        check('整表运行 succeeded', st.get('status') == 'succeeded', st.get('status'))
        r = c.call('autox_run_workflow', {'workflow_id': 'demo_task_list', 'request_id': 'rep-1'})
        check('同请求重试返回原 run_id', r['structuredContent'].get('run_id') == rid1 and
              r['structuredContent'].get('deduplicated') is True, r.get('structuredContent'))
        r = c.call('autox_run_sheet', {'workbook': wb, 'sheet': '等待A', 'request_id': 'rep-1'})
        check('同 request_id 换页签 -> REQUEST_CONFLICT', r.get('isError') and
              r['structuredContent'].get('code') == 'REQUEST_CONFLICT', r.get('structuredContent'))

        # ---------- A 执行 / B 排队 / 取消 B ----------
        r = c.call('autox_run_sheet', {'workbook': wb, 'sheet': '等待A', 'request_id': 'ab-a'})
        ra = r['structuredContent']['run_id']
        time.sleep(0.2)
        r = c.call('autox_run_sheet', {'workbook': wb, 'sheet': '等待B', 'request_id': 'ab-b'})
        rb = r['structuredContent']['run_id']
        time.sleep(0.5)
        sa = c.call('autox_get_status', {'run_id': ra})['structuredContent']
        sb = c.call('autox_get_status', {'run_id': rb})['structuredContent']
        check('A 运行中', sa.get('status') == 'running', sa.get('status'))
        check('B 排队（未同时运行）', sb.get('status') == 'queued', sb.get('status'))
        r = c.call('autox_cancel', {'run_id': rb})
        check('取消排队 B -> cancelled', not r.get('isError') and
              r['structuredContent'].get('status') == 'cancelled', r.get('structuredContent'))
        sa = wait_terminal(c, ra, 60)
        check('A 正常完成', sa.get('status') == 'succeeded', sa.get('status'))
        sb = c.call('autox_get_status', {'run_id': rb})['structuredContent']
        check('B 最终 cancelled', sb.get('status') == 'cancelled', sb.get('status'))
        bdir = os.path.join(ROOT, 'runs', rb)
        check('B 从未启动引擎（无 output.log）',
              not os.path.exists(os.path.join(bdir, 'output.log')), bdir)

        # ---------- 重启恢复 ----------
        c.close()
        c = Client()
        c.send({'jsonrpc': '2.0', 'method': 'initialize', 'id': 1, 'params': {}})
        st = c.call('autox_get_status', {'run_id': rid1})
        check('重启后仍能查询原任务', not st.get('isError') and
              st['structuredContent'].get('status') == 'succeeded', st.get('structuredContent'))
        r = c.call('autox_run_workflow', {'workflow_id': 'demo_task_list', 'request_id': 'rep-1'})
        check('重启后同请求返回原 run_id', r['structuredContent'].get('run_id') == rid1 and
              r['structuredContent'].get('deduplicated') is True, r.get('structuredContent'))

        # ---------- cancel 运行中 -> RUN_ALREADY_STARTED；stop -> cancelled ----------
        r = c.call('autox_run_sheet', {'workbook': wb, 'sheet': '等待B', 'request_id': 'stop-1'})
        rs = r['structuredContent']['run_id']
        time.sleep(4)
        st = c.call('autox_get_status', {'run_id': rs})['structuredContent']
        check('长任务 running', st.get('status') == 'running', st.get('status'))
        r = c.call('autox_cancel', {'run_id': rs})
        check('cancel 运行中 -> RUN_ALREADY_STARTED', r.get('isError') and
              r['structuredContent'].get('code') == 'RUN_ALREADY_STARTED', r.get('structuredContent'))
        r = c.call('autox_stop', {'run_id': rs})
        check('stop -> cancelled', not r.get('isError') and
              r['structuredContent'].get('status') == 'cancelled', r.get('structuredContent'))
        time.sleep(1)
        st = c.call('autox_get_status', {'run_id': rs})['structuredContent']
        check('stop 后终态 cancelled', st.get('status') == 'cancelled', st.get('status'))

        # ---------- 超时 -> unknown（不可重试） ----------
        cfg = read_cfg()
        old_timeout = cfg['limits'].get('run_timeout_ms', 1800000)
        cfg['limits']['run_timeout_ms'] = 3000
        write_cfg(cfg)
        try:
            c.close()
            c = Client()
            c.send({'jsonrpc': '2.0', 'method': 'initialize', 'id': 1, 'params': {}})
            r = c.call('autox_run_sheet', {'workbook': wb, 'sheet': '等待B', 'request_id': 'timeout-1'})
            rt = r['structuredContent']['run_id']
            st = wait_terminal(c, rt, 20)
            check('超时 -> unknown', st.get('status') == 'unknown', st.get('status'))
            err = st.get('error') or {}
            check('超时不可重试（retryable=false）', err.get('retryable') is False, err)
        finally:
            cfg['limits']['run_timeout_ms'] = old_timeout
            write_cfg(cfg)

        # ---------- 错误路径 ----------
        r = c.call('autox_get_status', {'run_id': 'run_nope'})
        check('get_status 不存在 -> RUN_NOT_FOUND', r['structuredContent'].get('code') == 'RUN_NOT_FOUND')
        r = c.call('autox_stop', {'run_id': 'run_nope'})
        check('stop 不存在 -> RUN_NOT_FOUND', r['structuredContent'].get('code') == 'RUN_NOT_FOUND')
        r = c.call('autox_cancel', {'run_id': 'run_nope'})
        check('cancel 不存在 -> RUN_NOT_FOUND', r['structuredContent'].get('code') == 'RUN_NOT_FOUND')
        r = c.call('autox_run_workflow', {'workflow_id': 'nope', 'request_id': 'x'})
        check('未知方案 -> WORKFLOW_NOT_FOUND', r['structuredContent'].get('code') == 'WORKFLOW_NOT_FOUND')
        r = c.call('no_such_tool')
        check('未知工具 -> UNKNOWN_TOOL', r['structuredContent'].get('code') == 'UNKNOWN_TOOL')

        # ---------- 旧 Bridge 退出后旧引擎仍持锁（防新旧引擎重叠） ----------
        r = c.call('autox_run_sheet', {'workbook': wb, 'sheet': '等待A', 'request_id': 'overlap-1'})
        rid_old = r['structuredContent']['run_id']
        time.sleep(2.0)
        c.close()  # 旧 Bridge 退出：引擎子进程继续运行并持有桌面执行锁
        c = Client()
        c.send({'jsonrpc': '2.0', 'method': 'initialize', 'id': 1, 'params': {}})
        r = c.call('autox_run_workflow', {'workflow_id': 'demo_task_list', 'request_id': 'overlap-2'})
        rid_new = r['structuredContent']['run_id']
        st = wait_terminal(c, rid_new, 30)
        check('旧引擎持锁期间新任务被拒（DESKTOP_BUSY）',
              st.get('status') == 'failed' and (st.get('error') or {}).get('code') == 'DESKTOP_BUSY',
              st.get('status'), )
        # 旧引擎把结果写到了自己的 run 目录（证明它一直跑到结束）
        time.sleep(10)  # 等旧引擎结束、释放锁
        check('旧引擎继续运行并写出结果',
              os.path.exists(os.path.join(ROOT, 'runs', rid_old, 'result.json')), rid_old)
        r = c.call('autox_run_workflow', {'workflow_id': 'demo_task_list', 'request_id': 'overlap-3'})
        rid_after = r['structuredContent']['run_id']
        st = wait_terminal(c, rid_after, 30)
        check('旧引擎结束后新任务可执行', st.get('status') == 'succeeded', st.get('status'))

        # ---------- 运行记录落盘失败不得返回 queued ----------
        runs_dir = os.path.join(ROOT, 'runs')
        # P2-21：备份名带 PID，避免删除已有的 runs_bak 目录
        runs_bak = os.path.join(ROOT, 'runs_bak_%d' % os.getpid())
        if os.path.exists(runs_bak):
            shutil.rmtree(runs_bak, ignore_errors=True)
        os.rename(runs_dir, runs_bak)
        try:
            r = c.call('autox_run_workflow', {'workflow_id': 'demo_task_list', 'request_id': 'statefail-1'})
            check('落盘失败 -> STATE_WRITE_FAILED（不返回 run_id）',
                  r.get('isError') and r['structuredContent'].get('code') == 'STATE_WRITE_FAILED'
                  and not r['structuredContent'].get('run_id'),
                  r.get('structuredContent'))
        finally:
            os.rename(runs_bak, runs_dir)
        r = c.call('autox_run_workflow', {'workflow_id': 'demo_task_list', 'request_id': 'statefail-1'})
        check('记录目录恢复后可受理', not r.get('isError'), r.get('structuredContent'))
        rid_ok = r['structuredContent'].get('run_id')
        st = wait_terminal(c, rid_ok, 30)
        check('恢复后任务正常完成', st.get('status') == 'succeeded', st.get('status'))

        # ---------- 单实例 ----------
        p2 = subprocess.Popen([EXE], stdin=subprocess.PIPE, stdout=subprocess.PIPE, stderr=subprocess.PIPE)
        try:
            rc = p2.wait(timeout=5)
        except Exception:
            rc = None
            p2.kill()
        check('单实例：第二实例失败', rc == 1, 'rc=' + str(rc))
    finally:
        if c is not None:
            try:
                c.close()
            except Exception:
                pass
        if np_proc is not None:
            try:
                np_proc.kill()
            except Exception:
                pass
        # P2-21：恢复测试前配置、只删除本次新增的 run 目录、删除测试工作簿
        try:
            if cfg_backup is not None:
                with open(CFG, 'w', encoding='utf-8') as f:
                    f.write(cfg_backup)
        except Exception:
            pass
        try:
            for n in os.listdir(runs_root):
                p = os.path.join(runs_root, n)
                if os.path.isdir(p) and n not in pre_runs:
                    shutil.rmtree(p, ignore_errors=True)
        except Exception:
            pass
        try:
            if os.path.exists(wb):
                os.remove(wb)
        except Exception:
            pass

    fails = [n for n, ok, _ in results if not ok]
    lines = [('PASS ' if ok else 'FAIL ') + n + (' | ' + d if d else '') for n, ok, d in results]
    lines.append('')
    lines.append('TOTAL %d, PASS %d, FAIL %d' % (len(results), len(results) - len(fails), len(fails)))
    with open(REPORT, 'w', encoding='utf-8') as f:
        f.write('\n'.join(lines))
    print('\n'.join(lines[-3:]))
    sys.exit(0 if not fails else 1)


if __name__ == '__main__':
    main()
