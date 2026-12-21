'use strict';

/**
 * 回归测试 · 上游说"稍后再试",不许把任务烧成人工单(2026-09-07 21:07)。
 *
 * 当天 GPO 的 /vj-member/rfd/init/detection 持续返回
 *   {"status":500,"code":"100105","msg":"Services are temporarily unavailable. Please try again later"}
 * 8 个账号、8 个不同出口 IP 同时中招 —— 是 GPO 自己不可用,不是我们某个 IP 被封。
 *
 * 我们的反应:一次失败直接转人工。三笔的 provider_order_id 全是 NULL ——
 * **连上游订单都没创建过**,本该退回队列。而且 42 分钟零告警,是人看到红框才发现的。
 *
 * 今晚只烧了 3 笔,因为队列几乎是空的。按实测峰值 263 笔/小时,一次 40 分钟的全局故障
 * ≈ 170 笔以上全部转人工 —— **而且没有上限**,因为 100105 根本不进 classify(),
 * 熔断器永远不会开。
 *
 *   1) 100105 被熔断器认出来(而"业务拒绝不计"那条判断没被推翻)
 *   2) 提交出款**之前**的上游不可用 + provider_order_id 为空 → 回 pending,不是 manual
 *   3) **provider_order_id 已有值时,同样的原因也必须被拒绝退回**  ← 最重要的一条
 *   4) 退避有上限:用完才转人工,自愈不能把兜底吃掉
 *   5) 跨多个账号的连续失败 → 恰好 1 条全局告警,不是 N 条;恢复补 1 条
 *   6) #39 的 lock_retry 一项都没少
 *
 * 对照组:把 REQUEUE_FROM_RUNNING_REASONS 里的 upstream_unavailable 删掉 → 用例 2 变红;
 *         把 classify 里 100105 那支删掉 → 用例 1/5 变红。
 */

require('dotenv').config();
require('./helpers/testDb').claimSync(__filename);
const test = require('node:test');
const assert = require('node:assert/strict');
const crypto = require('node:crypto');

const DB_HOST = process.env.DB_HOST || '127.0.0.1';
if (!['localhost', '127.0.0.1', '::1'].includes(DB_HOST) && process.env.ALLOW_DESTRUCTIVE_DB_TEST !== '1') {
  throw new Error(`Refusing to run against non-local DB host ${DB_HOST}`);
}

const db = require('../src/config/db');

// 拦住 Telegram:测的是"发了几条、发的什么",不是真的把消息推出去。
const telegram = require('../src/services/telegramNotify.service');
const sent = [];
telegram.notifyAdmin = async (eventType, text) => { sent.push({ eventType, text }); };

const breaker = require('../src/services/gpoBreaker.service');
const outage = require('../src/services/gpoUpstreamOutage.service');
const { transition } = require('../src/services/taskTransition.service');
const { planUpstreamRetry, planLockRetry } = require('../src/workers/protocolWorker');

const MERCHANT_CODE = 'UPSTREAMT';
let merchantId;
const taskIds = [];

const UPSTREAM_ERR = {
  body: { status: 500, code: '100105', msg: 'Services are temporarily unavailable. Please try again later' },
  message: 'GPO API /vj-member/rfd/init/detection → code 100105',
};

async function insertTask({ status = 'running', providerOrderId = null } = {}) {
  const taskNo = 'UP' + crypto.randomBytes(6).toString('hex').toUpperCase();
  const [ins] = await db.execute(
    `INSERT INTO gateway_payout_tasks (task_no, merchant_id, merchant_order_no, payout_account_no, payment_method,
       amount, currency, fee, status, priority, provider_code, provider_order_id, created_at, updated_at, claimed_at)
     VALUES (?,?,?,?,'GCASH',100,'PHP',0,?,100,'gpo',?,NOW(),NOW(),NOW())`,
    [taskNo, merchantId, taskNo, '09170000009', status, providerOrderId]);
  taskIds.push(ins.insertId);
  return ins.insertId;
}
const taskStatus = async (id) => (await db.execute(`SELECT status, hold_until, hold_reason, auto_retry_count FROM gateway_payout_tasks WHERE id=?`, [id]))[0][0];

test.before(async () => {
  await db.execute(
    `INSERT INTO gateway_merchants (merchant_code, merchant_name, status, currency, api_key, api_secret, payout_enabled)
     VALUES (?, 'Upstream Test', 'active', 'PHP', ?, ?, 1) ON DUPLICATE KEY UPDATE status='active'`,
    [MERCHANT_CODE, 'up_' + crypto.randomBytes(8).toString('hex'), crypto.randomBytes(16).toString('hex')]);
  const [[m]] = await db.execute(`SELECT id FROM gateway_merchants WHERE merchant_code=? LIMIT 1`, [MERCHANT_CODE]);
  merchantId = m.id;
});

test.after(async () => { await db.end(); });

test('100105 被熔断器认出来,而"业务拒绝不计"那条判断没被推翻', () => {
  assert.equal(breaker.classify(UPSTREAM_ERR), 'upstream_unavailable',
    '100105 不是业务拒绝,是上游自己说它不可用 —— 落到 return null 就等于熔断器永远不会开');

  // 原有两类不许变
  assert.equal(breaker.classify({ timedOut: true, message: 'timed out after 55000ms' }), 'timeout');
  assert.equal(breaker.classify({ body: { code: 100005 }, message: 'The user is not logged in' }), 'not_logged_in');

  // 业务拒绝仍然不计 —— 这个区分是对的,只补不改
  assert.equal(breaker.classify({ body: { code: 100018, msg: 'Insufficient balance' } }), null);
  assert.equal(breaker.classify({ body: { code: 100018, msg: 'wallet is not registered' } }), null);
  assert.equal(breaker.classify(null), null);
});

test('提交出款之前失败 + provider_order_id 为空 → 回 pending,不是 manual', async () => {
  const id = await insertTask({ providerOrderId: null });

  await transition({
    taskId: id, to: 'pending', from: 'running',
    requeueReason: 'upstream_unavailable',
    message: '上游暂时不可用,自动重试 1/5', actorType: 'system',
    extras: { auto_retry_count: 1, hold_until: new Date(Date.now() + 60_000), hold_reason: 'upstream_unavailable_retry' },
  });

  const t = await taskStatus(id);
  assert.equal(t.status, 'pending', '连登录都没成功,GPO 侧不可能有这笔单 —— 该等,不该喊人');
  assert.equal(t.hold_reason, 'upstream_unavailable_retry');
  assert.ok(t.hold_until, '要带退避:上游喊"稍后再试"的时候不许打得更凶');
});

test('provider_order_id 已有值时,同样的原因必须被拒绝退回(这条最重要)', async () => {
  const id = await insertTask({ providerOrderId: 'GPO-ALREADY-SUBMITTED-1' });

  await assert.rejects(
    () => transition({
      taskId: id, to: 'pending', from: 'running',
      requeueReason: 'upstream_unavailable', actorType: 'system',
    }),
    (e) => e.code === 'ALREADY_SUBMITTED',
    '上游可能已经受理,退回队列就是拿商户的钱赌 —— 整个改动的安全性只取决于这一条'
  );
  assert.equal((await taskStatus(id)).status, 'running', '被拒绝之后状态不许被改动');
});

test('退避有上限,用完才转人工 —— 自愈不能把兜底吃掉', () => {
  const first = planUpstreamRetry({ auto_retry_count: 0 });
  assert.equal(first.action, 'retry');
  assert.equal(first.attempt, 1);
  assert.ok(first.delayMs > 0, '第一次就要等,不能立刻重派');

  // 指数退避:后一次一定比前一次久(直到封顶)
  const second = planUpstreamRetry({ auto_retry_count: 1 });
  assert.ok(second.delayMs > first.delayMs, 'GPO 说了 try again later,重试间隔要往后拉');

  const exhausted = planUpstreamRetry({ auto_retry_count: first.max });
  assert.equal(exhausted.action, 'manual', '上限用完必须转人工:上游一直不好,总得有人知道');
});

test('跨多个账号的连续失败 → 恰好 1 条全局告警;恢复补 1 条', async () => {
  sent.length = 0;
  await db.execute(`DELETE FROM gpo_upstream_failures`);
  await db.execute(`DELETE FROM gpo_upstream_incidents`);

  // 复刻当晚:多个账号、多个不同出口 IP 同时中招。
  const accounts = [128, 143, 142, 137];
  for (let i = 0; i < accounts.length; i++) {
    await outage.recordFailure({
      accountId: accounts[i], taskId: 93840 + i,
      exitIp: `203.0.113.${10 + i}`, code: 100105, detail: 'session: init/detection 100105',
    });
  }
  // 同一批账号继续失败:去重必须挡住,不能每次失败都发一条。
  for (let i = 0; i < accounts.length; i++) {
    await outage.recordFailure({ accountId: accounts[i], taskId: 93900 + i, exitIp: `203.0.113.${10 + i}`, code: 100105 });
  }

  const down = sent.filter(s => s.eventType === 'gpo_upstream_down');
  assert.equal(down.length, 1, `一次故障一条告警,实际发了 ${down.length} 条`);
  // 告警在**跨过阈值的那一刻**就发,不等凑齐更好看的数字 —— 所以正文里是当时的规模
  // (3 个账号),不是最终的 4 个。告警要快,规模由事件行继续累计。
  assert.match(down[0].text, /受影响:3 个协议账号 \/ 3 个出口 IP \/ 3 笔任务/,
    '正文要能直接回答:几个账号、几个出口 IP、多少笔任务');
  assert.match(down[0].text, /开始:/, '还要回答从什么时候开始');

  // 故障还在继续:事件行的规模跟着长,但**不再发第二条**。
  const [[inc]] = await db.execute(`SELECT * FROM gpo_upstream_incidents ORDER BY id DESC LIMIT 1`);
  assert.ok(inc.alerted_at, '发过就要记下来,去重靠它');
  assert.equal(inc.recovered_at, null);
  assert.equal(Number(inc.account_count), 4, '规模要继续累计,否则恢复通知里的数字是错的');
  assert.equal(Number(inc.task_count), 8);

  // 一笔真的成功 = 上游活过来了
  await outage.noteSuccess();
  const rec = sent.filter(s => s.eventType === 'gpo_upstream_recovered');
  assert.equal(rec.length, 1, '恢复也只补一条');
  assert.match(rec[0].text, /4 个账号 \/ 4 个出口 IP \/ 8 笔任务/,
    '恢复通知报的是这次故障的完整规模,不是检测那一刻的快照');
  const [[closed]] = await db.execute(`SELECT * FROM gpo_upstream_incidents ORDER BY id DESC LIMIT 1`);
  assert.ok(closed.recovered_at);

  // 已经恢复之后再调一次,不许再发
  await outage.noteSuccess();
  assert.equal(sent.filter(s => s.eventType === 'gpo_upstream_recovered').length, 1);
});

test('出款主路径真的把 upstream_unavailable 喂给了全局判定层', () => {
  // 用例 5 直接调 outage service 测判定与去重;这一条补的是**接线**:
  // classify() 吐出来的名字要和 executeTask 里检查的那个一致,重命名就会断。
  const src = require('fs').readFileSync(require.resolve('../src/services/gpoProtocol.service.js'), 'utf8');
  assert.match(src, /breakerReason === 'upstream_unavailable'/,
    'executeTask 要在拿到这个分类时喂给 upstreamOutage,否则 42 分钟零告警会重演');
  assert.match(src, /upstreamOutage\.recordFailure\(/);
  assert.match(src, /exitIp/, '要带出口 IP:8 个账号 8 个不同出口同时中招,才证明不是某个 IP 被封');
  assert.match(src, /upstreamOutage\.noteSuccess\(/, '一笔成功要能关掉事件并补恢复通知');
  // 而且提交之后的失败绝不许走退回那条路
  assert.match(src, /phase === 'session' \|\| phase === 'receiver_check'/,
    '只有提交出款之前的阶段才允许 upstream_retry');
});

test('单个账号自己连着失败凑不出全局告警 —— 那是熔断器的活', async () => {
  sent.length = 0;
  await db.execute(`DELETE FROM gpo_upstream_failures`);
  await db.execute(`DELETE FROM gpo_upstream_incidents`);

  for (let i = 0; i < 10; i++) {
    await outage.recordFailure({ accountId: 999, taskId: 1000 + i, exitIp: '203.0.113.99', code: 100105 });
  }
  assert.equal(sent.filter(s => s.eventType === 'gpo_upstream_down').length, 0,
    '一个账号连着失败 10 次只说明它自己有问题,不是环境问题');
});

test('#39 的 lock_retry 一项都没少', async () => {
  const first = planLockRetry({ auto_retry_count: 0 });
  assert.equal(first.action, 'retry');
  assert.equal(first.attempt, 1);
  assert.ok(first.delayMs > 0);
  assert.equal(planLockRetry({ auto_retry_count: first.max }).action, 'manual');

  // account_lock 那条退回原因和它的注释是本次判据的来源,别删
  const src = require('fs').readFileSync(require.resolve('../src/services/taskTransition.service.js'), 'utf8');
  assert.match(src, /'account_lock',/);
  assert.match(src, /provider_order_id 必为空/);

  const id = await insertTask({ providerOrderId: null });
  await transition({ taskId: id, to: 'pending', from: 'running', requeueReason: 'account_lock', actorType: 'system' });
  assert.equal((await taskStatus(id)).status, 'pending');
});
