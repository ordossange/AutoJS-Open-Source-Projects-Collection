'use strict';

/**
 * 回归测试 · T25-a/b:被收款人锁挡住的出款单自动重试;转人工 N 分钟仍未恢复才告警。
 *
 * 背景(2026-09-06 实测):同一个收款人的两笔单在 5 秒内进来,后一笔拿到收款人级互斥锁,
 * 前一笔被锁拒绝 → 直接判成 manual。而那个锁 25 秒后就自然释放了。
 * 近 7 天 146 次转人工里,**没有一次是系统自己恢复的** —— 全部由人点「重试」或「标成功」。
 *
 * 这里守的是四件事:
 *   1) 被锁挡住 = 退回队列稍后重试,不转 manual、不告警
 *   2) 重试有上限,用完必须转 manual —— 兜底不能被"自愈"吃掉
 *   3) **钱的安全性**:running → pending 这条新边,只有 provider_order_id 为空时才允许走。
 *      有上游单号 = GPO 侧已存在这笔单,退回去重跑就是重复付款。
 *   4) 告警只发给"N 分钟后仍是 manual"的单,而且每次 manual 只发一条
 *
 * 需要本地数据库。
 * 对照组见 PR 描述:去掉重试分支 → 用例 1 变红;去掉 provider_order_id 守卫 → 用例 3 变红。
 */

require('dotenv').config();
require('./helpers/testDb').claimSync(__filename);
const test = require('node:test');
const assert = require('node:assert/strict');

const DB_HOST = process.env.DB_HOST || '127.0.0.1';
if (!['localhost', '127.0.0.1', '::1'].includes(DB_HOST) && process.env.ALLOW_DESTRUCTIVE_DB_TEST !== '1') {
  throw new Error(`Refusing to run against non-local DB host ${DB_HOST}`);
}

const db = require('../src/config/db');
const { transition } = require('../src/services/taskTransition.service');
const accountLock = require('../src/services/accountLock.service');
const releaseHeld = require('../src/jobs/releaseHeldPayoutTasks');
const telegramNotify = require('../src/services/telegramNotify.service');
process.env.PROTOCOL_WORKER_ENABLED = 'false';
const { planLockRetry } = require('../src/workers/protocolWorker');

let seq = 0;
async function mkTask(over = {}) {
  seq += 1;
  const taskNo = `T25TEST${Date.now()}${seq}`;
  const cols = {
    task_no: taskNo,
    payout_account_no: `0910${String(Date.now()).slice(-7)}`,
    amount: 100.00,
    status: 'running',
    claimed_at: new Date(),
    protocol_enabled: 1,
    ...over,
  };
  const keys = Object.keys(cols);
  const [r] = await db.execute(
    `INSERT INTO gateway_payout_tasks (${keys.map((k) => `\`${k}\``).join(',')}) VALUES (${keys.map(() => '?').join(',')})`,
    keys.map((k) => cols[k])
  );
  return { id: r.insertId, task_no: taskNo, account_no: cols.payout_account_no };
}
const readTask = async (id) =>
  (await db.execute('SELECT * FROM gateway_payout_tasks WHERE id=?', [id]))[0][0];
const logsOf = async (id) =>
  (await db.execute('SELECT action, message FROM gateway_task_logs WHERE task_id=? ORDER BY id', [id]))[0];

const created = [];
const track = async (over) => { const t = await mkTask(over); created.push(t.id); return t; };

test.after(async () => {
  if (created.length) {
    const ph = created.map(() => '?').join(',');
    await db.execute(`DELETE FROM gateway_task_logs WHERE task_id IN (${ph})`, created).catch(() => {});
    await db.execute(`DELETE FROM gateway_account_locks WHERE task_id IN (${ph})`, created).catch(() => {});
    await db.execute(`DELETE FROM gateway_payout_tasks WHERE id IN (${ph})`, created).catch(() => {});
  }
  await db.end().catch(() => {});
});

test('① 被收款人锁挡住:退回队列稍后重试,不转 manual、不告警', async () => {
  const t = await track();
  await transition({
    taskId: t.id, to: 'pending', from: 'running',
    requeueReason: 'account_lock', logAction: 'auto_retry_lock',
    message: '自动重试 1/5:Account locked',
    extras: { auto_retry_count: 1, hold_until: new Date(Date.now() + 45_000), hold_reason: 'account_lock_retry' },
  });

  const row = await readTask(t.id);
  assert.equal(row.status, 'pending', 'it must go back to the queue, not to manual');
  assert.equal(Number(row.auto_retry_count), 1);
  assert.equal(row.hold_reason, 'account_lock_retry');
  assert.ok(row.hold_until, '必须有退避时间:立刻回队列就是和还没释放的锁再抢一次');
  assert.equal(row.manual_at, null, 'a task that never went manual must not carry a manual_at');

  const actions = (await logsOf(t.id)).map((l) => l.action);
  assert.ok(actions.includes('auto_retry_lock'),
    'the log must say the system retried, with an action distinct from a human requeue');
  assert.ok(!actions.includes('requeue'),
    'auto retries must not be indistinguishable from the admin button — otherwise "who saved it" is unanswerable');
  assert.ok(!actions.includes('status_manual'));
});

test('② 重试有上限,用完转 manual —— 兜底不能被自愈吃掉', () => {
  assert.equal(planLockRetry({ auto_retry_count: 0 }).action, 'retry');
  assert.equal(planLockRetry({ auto_retry_count: 4 }).action, 'retry', '第 5 次仍然重试');
  assert.equal(planLockRetry({ auto_retry_count: 5 }).action, 'manual', '第 6 次必须转人工');
  assert.ok(planLockRetry({ auto_retry_count: 0 }).delayMs >= 30_000,
    '退避要盖住锁的实测持有时长(约 25 秒),否则回来还是撞在同一把锁上');
});

test('③ 钱的守卫:已经有上游单号的任务,绝不允许退回队列', async () => {
  // 这条是整组用例里唯一和钱直接相关的:provider_order_id 非空 = GPO 侧已经有这笔单,
  // 退回 pending 再跑一次就是**同一笔钱付两次**。守卫写在状态机里,不在调用点。
  const t = await track({ provider_order_id: 'GPO-ORDER-EXISTS-123' });
  await assert.rejects(
    () => transition({ taskId: t.id, to: 'pending', from: 'running', requeueReason: 'account_lock' }),
    (err) => err.code === 'ALREADY_SUBMITTED',
    'a task with a provider order id must never be requeued');
  assert.equal((await readTask(t.id)).status, 'running', '拒绝之后状态一动不动');
});

test('④ 没有认可的理由,running → pending 一律拒绝', async () => {
  const t = await track();
  await assert.rejects(
    () => transition({ taskId: t.id, to: 'pending', from: 'running' }),
    (err) => err.code === 'REQUEUE_REASON_REQUIRED');
  await assert.rejects(
    () => transition({ taskId: t.id, to: 'pending', from: 'running', requeueReason: 'because_i_said_so' }),
    (err) => err.code === 'REQUEUE_REASON_REQUIRED',
    '理由是白名单不是自由文本 —— 加新理由要先回答"这时 GPO 侧可能已经有单吗"');
});

test('⑤ 转 manual 会记下时刻,离开 manual 会清掉', async () => {
  const t = await track();
  await transition({ taskId: t.id, to: 'manual', from: 'running', message: '上游通道不可用' });
  const m = await readTask(t.id);
  assert.ok(m.manual_at, '没有它就算不出"卡了多久"—— updated_at 会被任何一次更新带跑');
  assert.equal(m.manual_alerted_at, null);

  await transition({ taskId: t.id, to: 'pending', from: 'manual' });   // 人工重试
  const p = await readTask(t.id);
  assert.equal(p.manual_at, null, '离开 manual 要清掉,否则下次卡住时长会从很久以前开始算');
});

test('⑥ 告警只发给 N 分钟后仍是 manual 的单,且每次 manual 只发一条', async (t0) => {
  const sent = [];
  const original = telegramNotify.notifyAdmin;
  telegramNotify.notifyAdmin = async (kind, text) => { sent.push({ kind, text }); };
  t0.after(() => { telegramNotify.notifyAdmin = original; });

  const stuck = await track();
  const fresh = await track();
  await transition({ taskId: stuck.id, to: 'manual', from: 'running', message: '上游通道不可用' });
  await transition({ taskId: fresh.id, to: 'manual', from: 'running', message: '上游通道不可用' });
  // 把其中一笔的 manual_at 往前拨,模拟"已经卡了 9 分钟";另一笔保持刚刚发生
  await db.execute('UPDATE gateway_payout_tasks SET manual_at = DATE_SUB(NOW(), INTERVAL 9 MINUTE), auto_retry_count = 2 WHERE id=?', [stuck.id]);

  const n1 = await releaseHeld.alertStuckManualTasks();
  const mine = sent.filter((s) => s.text.includes(stuck.task_no) || s.text.includes(fresh.task_no));
  assert.equal(mine.length, 1, `刚转 manual 的那笔不该告警;实际发了 ${mine.length} 条`);
  assert.ok(mine[0].text.includes(stuck.task_no));
  assert.match(mine[0].text, /已卡 \/ Stuck: 9 分钟/, '收到通知的人第一件事是判断"刚发生还是躺了半天"');
  assert.match(mine[0].text, /自动重试 2 次/, '还要能看出系统试过没有');
  assert.ok(n1 >= 1);

  sent.length = 0;
  await releaseHeld.alertStuckManualTasks();
  assert.equal(sent.filter((s) => s.text.includes(stuck.task_no)).length, 0,
    'the same manual episode must alert exactly once — a 60s sweep re-alerting is worse than not alerting');

  // 人工救回去、又一次卡住 → 这是新的一次 manual,必须重新可以告警
  await transition({ taskId: stuck.id, to: 'pending', from: 'manual' });
  await transition({ taskId: stuck.id, to: 'running', from: 'pending' });
  await transition({ taskId: stuck.id, to: 'manual', from: 'running', message: '又卡住了' });
  const after = await readTask(stuck.id);
  assert.equal(after.manual_alerted_at, null,
    '上一次转人工发过通知,不该让这一次沉默');
});

test('⑦ 收款人级互斥锁本身没被动过:同一个收款人第二次 acquire 必须被拒', async () => {
  // T25-a 只改失败处理,不动锁。锁防的正是同一个人被并发打两笔 —— 这条如果松了,
  // 上面所有"重试是安全的"的论证都不成立。
  const a = await track();
  const b = await track({ payout_account_no: a.account_no });
  await accountLock.acquire(a.account_no, a.id, 'protocol_processing', '0999TEST');
  await assert.rejects(
    () => accountLock.acquire(a.account_no, b.id, 'protocol_processing', '0999TEST'),
    (err) => err.code === 'ALREADY_LOCKED');
  await accountLock.release(a.account_no, a.id, 'test_cleanup');
});

test('⑧ 端到端:锁被占时 executeTask 返回 lock_retry,而不是 manual', async (t0) => {
  // 上面几条测的是"拿到 lock_retry 之后怎么处理";这条测的是**它到底会不会返回 lock_retry**。
  // 少了这条,把服务里那行改回 manual 不会有任何用例变红 —— 而那一行正是整条改动的入口。
  const flags = require('../src/config/featureFlags');
  const realMode = flags.isProtocolModeEnabled;
  const realDry = flags.isProtocolDryRun;
  // 这两个开关在锁之前,本机 settings 里是关的;只有越过它们才走得到锁那一步。
  flags.isProtocolModeEnabled = async () => true;
  flags.isProtocolDryRun = async () => false;
  t0.after(() => { flags.isProtocolModeEnabled = realMode; flags.isProtocolDryRun = realDry; });

  const { executeTask } = require('../src/services/gpoProtocol.service');
  const holder = await track();
  const loser = await track({ payout_account_no: holder.account_no });
  await accountLock.acquire(holder.account_no, holder.id, 'protocol_processing', '0999TEST');
  t0.after(() => accountLock.release(holder.account_no, holder.id, 'test_cleanup').catch(() => {}));

  const out = await executeTask(
    { id: 1, gpo_login_mobile: '0999999999' },
    { id: loser.id, payout_account_no: holder.account_no, amount: 100 },
    'not-a-real-mpin', null
  );
  assert.equal(out.status, 'lock_retry',
    'a held receiver lock must be a retryable outcome, not a terminal "needs a human" one');
  assert.match(out.message, /Account locked/);

  // 而且它是在任何 GPO 调用之前返回的:这笔任务不该拿到任何上游单号。
  assert.equal((await readTask(loser.id)).provider_order_id, null,
    'the lock rejection happens before any submission — that is why retrying is safe');
});


// ── ⑨ lock_retry 不许泄漏到后台「立即执行」路由 ──────────────────────────────
// executeTask 有两个调用方:worker 和后台路由。T25-a 给它的返回值加了 lock_retry 这个新取值,
// worker 那边加了完整的处理分支,路由那边没有 —— 而状态机不认识 lock_retry。
// 后果是管理员点一次「立即执行」恰好撞上收款人锁时:
//   taskTransition 抛 INVALID_TRANSITION → 被 .catch(console.error) 吞掉 → 任务停在 running
//   → claimNextTask 的 NOT EXISTS(同账号有 running)让那个 GPO 账号 30 分钟一单接不了
//   → 而接口还回 res.ok,前端看到一个它不认识的 "lock_retry",像是成功了
// 这条用例断言的是行为,不是实现。
//
// 对照组:把路由里那行改回 `to: result.status` → 本条变红(任务停在 running)。

const http = require('node:http');
const jwt = require('jsonwebtoken');

// 必须在 require('../src/app') **之前**打桩:路由文件是 `const { getGpoCredentials } = require(...)`,
// 解构在模块加载那一刻就把函数引用抓走了,加载之后再替换模块导出已经晚了。
const gpoMgmt = require('../src/utils/gpoManagementApi');
gpoMgmt.getGpoCredentials = async () => ({ mpin: '000000' });
process.env.PERMISSIONS_ENFORCE = 'observe';
const app = require('../src/app');

test('⑨ 后台「立即执行」撞上收款人锁:任务必须落到 manual,不能卡在 running', async (t0) => {
  const flags = require('../src/config/featureFlags');
  const realMode = flags.isProtocolModeEnabled;
  const realDry = flags.isProtocolDryRun;
  flags.isProtocolModeEnabled = async () => true;
  flags.isProtocolDryRun = async () => false;
  t0.after(() => { flags.isProtocolModeEnabled = realMode; flags.isProtocolDryRun = realDry; });

  // 一个能过权限闸门的管理员。权限不看 users.role 那一列,看的是挂在
  // gateway_admin_user_roles 上的角色,以及该角色勾了哪些权限码。
  //
  // 这里**自己造一个只有 action.payout.execute 的角色**,而不是去挂现成的 super_admin:
  //   1. super_admin 是启动时由 adminPermissions.ensureSeeded 播种的,而 CI 只跑迁移不起应用,
  //      那张表在 CI 里是空的 —— 依赖它会让这条用例只在开发机上绿(实测就是这么红的)。
  //   2. 测试用例不该顺手造一个全权限角色。
  const secret = process.env.JWT_SECRET_ADMIN || process.env.JWT_SECRET;
  await db.execute(`DELETE FROM gateway_admin_users WHERE username='t25_exec_probe'`);
  await db.execute(`DELETE FROM gateway_admin_roles WHERE code='t25_exec_probe_role'`);
  const [u] = await db.execute(
    `INSERT INTO gateway_admin_users (username, display_name, password_hash, role, status)
     VALUES ('t25_exec_probe','t25 probe','x','admin','active')`);
  const [role] = await db.execute(
    `INSERT INTO gateway_admin_roles (code, name, status) VALUES ('t25_exec_probe_role','T25 probe','active')`);
  await db.execute(
    `INSERT INTO gateway_admin_role_permissions (role_id, permission_code) VALUES (?, 'action.payout.execute')`,
    [role.insertId]);
  await db.execute(
    `INSERT INTO gateway_admin_user_roles (admin_user_id, role_id) VALUES (?, ?)`,
    [u.insertId, role.insertId]);
  const [ses] = await db.execute(
    `INSERT INTO gateway_admin_sessions (admin_user_id, username, ip, user_agent, revoked, created_at, expires_at)
     VALUES (?, 't25_exec_probe', '127.0.0.1', 'test', 0, NOW(), DATE_ADD(NOW(), INTERVAL 1 HOUR))`, [u.insertId]);
  const token = jwt.sign(
    { type: 'admin', id: u.insertId, username: 't25_exec_probe', role: 'admin', sid: ses.insertId },
    secret, { expiresIn: '10m' });

  // 路由 JOIN 了协议账号,所以要有一个真的账号行
  const [acct] = await db.execute(
    `INSERT INTO gpo_protocol_accounts (mobile_no, channel, gpo_code, status)
     VALUES (?, 'gpo', ?, 'active')`,
    [`0999${String(Date.now()).slice(-7)}`, `T25PROBE${Date.now() % 100000}`]);

  const holder = await track();                                        // 占着锁的那一笔
  const clicked = await track({                                        // 管理员点「立即执行」的那一笔
    payout_account_no: holder.account_no,
    status: 'manual',
    protocol_account_id: acct.insertId,
    environment: 'live',
  });
  await accountLock.acquire(holder.account_no, holder.id, 'protocol_processing', '0999TEST');

  const server = await new Promise((r) => { const s = http.createServer(app).listen(0, '127.0.0.1', () => r(s)); });
  t0.after(async () => {
    await new Promise((r) => server.close(() => r()));
    await accountLock.release(holder.account_no, holder.id, 'test_cleanup').catch(() => {});
    await db.execute(`DELETE FROM gateway_admin_sessions WHERE id=?`, [ses.insertId]).catch(() => {});
    await db.execute(`DELETE FROM gateway_admin_user_roles WHERE admin_user_id=?`, [u.insertId]).catch(() => {});
    await db.execute(`DELETE FROM gateway_admin_role_permissions WHERE role_id=?`, [role.insertId]).catch(() => {});
    await db.execute(`DELETE FROM gateway_admin_roles WHERE id=?`, [role.insertId]).catch(() => {});
    await db.execute(`DELETE FROM gateway_admin_permission_audit WHERE username='t25_exec_probe'`).catch(() => {});
    await db.execute(`DELETE FROM gateway_admin_users WHERE id=?`, [u.insertId]).catch(() => {});
    await db.execute(`DELETE FROM gpo_protocol_accounts WHERE id=?`, [acct.insertId]).catch(() => {});
  });

  const res = await fetch(`http://127.0.0.1:${server.address().port}/api/admin/tasks/${clicked.id}/execute-protocol`, {
    method: 'POST',
    headers: { authorization: `Bearer ${token}`, 'content-type': 'application/json' },
    body: '{}',
  });
  const body = await res.json().catch(() => ({}));

  const row = await readTask(clicked.id);
  // ① 终态:必须是 manual。停在 running 会让这个 GPO 账号 30 分钟接不了任何单
  //    —— claimNextTask 有「同账号已有 running 就不认领」的条件。
  assert.equal(row.status, 'manual',
    `the task must not be left in running; got "${row.status}" — a stuck running blocks the whole GPO account for 30 minutes`);
  // ② 返回给前端的状态也不能是内部中间值
  assert.notEqual(body?.data?.status ?? body?.status, 'lock_retry',
    'lock_retry is an internal worker-only outcome; the API must never hand it to the frontend');
  // ③ 锁不能残留:转 manual 时状态机会 releaseByTask,卡在 running 就不会
  const [[left]] = await db.execute(
    `SELECT COUNT(*) n FROM gateway_account_locks WHERE task_id=? AND released_at IS NULL`, [clicked.id]);
  assert.equal(Number(left.n), 0, 'no dangling lock may be left under the clicked task');
  // ④ 这条路径在任何 GPO 调用之前就返回了 —— 所以「转 manual 后人工再点一次」是安全的
  assert.equal(row.provider_order_id, null,
    'the lock rejection happens before submission — that is why this outcome is safe to retry by hand');
  // ⑤ result_message 会被商户的订单查询接口原样返回,不能带另一笔单的内部 id 和锁细节
  assert.ok(!/task \d+|protocol_processing|expires/i.test(String(row.result_message || '')),
    `merchant-visible result_message must not carry another task's internals: ${row.result_message}`);
  assert.match(String(row.result_message || ''), /收款人/, '但商户要能看懂发生了什么');
  // ⑥ 原始原因没有丢:它进了任务时间线,后台查得到
  const [detail] = await db.execute(
    `SELECT message FROM gateway_task_logs WHERE task_id=? AND action='manual_failure_detail'`, [clicked.id]);
  assert.equal(detail.length, 1, 'the raw reason must be kept on the admin-only timeline');
  assert.match(detail[0].message, /Account locked/);
});
