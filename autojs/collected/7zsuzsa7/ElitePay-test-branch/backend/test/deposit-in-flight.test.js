'use strict';

/**
 * 回归测试 · 代收在途交易不许被说成「失败,请重试」(2026-09-07 order#9)。
 *
 * 那天的形状:13:20:32 提交 GPO,13:24:42 支付窗口到期 → 订单被压成 expired,
 * 收银台显示 "Something went wrong. Please try again."。客户照做就会再付一次,
 * 而 13:58:42 上游其实给了 Completed。**客户支付窗口到期**和**上游交易跟完没有**
 * 被绑在了同一个状态上,前者是正常业务规则,后者是放弃一笔在飞的钱。
 *
 *   1) 已提交(有 GPO 单号)+ 窗口到期 → confirming,不是 expired
 *   2) 从没提交过 + 窗口到期 → 照旧 expired(这条业务规则没变)
 *   3) 提交请求超时(没拿到单号但 submitted_at 有值)同样算已提交 → confirming
 *   4) confirming 期间收银台:step=confirming、没有倒计时、retry/cancel 一律 409
 *   5) confirming 拿到上游成功 → success,且 attempt 上的 failure_code/reason 被清空
 *      (order#9 救回来之后仍留着 failure_code=EXPIRED,同一行既说成功又说因过期失败)
 *   6) confirming 超时兜底 → manual,而 manual 对客户仍是在途界面,不是失败结果页
 *
 * 对照组:把 deposit.expireOrder 里 isSubmitted → markConfirming 那段删掉 → 用例 1/3 变红。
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
const deposit = require('../src/services/deposit.service');
const depositStatusSync = require('../src/jobs/depositStatusSync');
const express = require('express');
const checkoutRoutes = require('../src/routes/public/checkout.routes');

// 真起一个 HTTP 服务跑公开收银台路由 —— 断言的是客户实际收到的那份 JSON,
// 不是内部函数的返回值。
let server, baseUrl;
async function startCheckoutServer() {
  const app = express();
  app.use(express.json());
  app.use('/api/public/pay', checkoutRoutes);
  await new Promise((r) => { server = app.listen(0, '127.0.0.1', r); });
  baseUrl = `http://127.0.0.1:${server.address().port}/api/public/pay`;
}
const api = async (path, init) => {
  const res = await fetch(`${baseUrl}${path}`, init);
  return { status: res.status, body: await res.json() };
};

const MERCHANT_CODE = 'DEPINFLIGHT';
let merchantId;
const orderIds = [];

async function makeOrder({ status = 'waiting_sms', expiredMinutesAgo = 1 } = {}) {
  const no = 'GPD' + crypto.randomBytes(6).toString('hex').toUpperCase();
  const [ins] = await db.execute(
    `INSERT INTO gateway_deposit_orders
       (order_no, merchant_id, merchant_order_no, amount, currency, status,
        customer_mobile, session_token, expired_at, created_at, updated_at)
     VALUES (?,?,?,30,'PHP',?,'09170000001',?, DATE_SUB(NOW(), INTERVAL ? MINUTE), NOW(), NOW())`,
    [no, merchantId, no, status, 'tok_' + crypto.randomBytes(12).toString('hex'), expiredMinutesAgo]
  );
  orderIds.push(ins.insertId);
  return ins.insertId;
}

/** submitted=false 模拟「从没提交过」;orderNo=null 模拟「提交请求超时,可能已受理」。 */
async function makeAttempt(orderId, { status = 'cashout_submitted', orderNo = 'GPO-TEST-1', submitted = true } = {}) {
  const [ins] = await db.execute(
    `INSERT INTO gateway_deposit_attempts
       (deposit_order_id, attempt_no, fee_mode, customer_mobile, cashout_amount, cashout_fee_rate,
        cashout_fee, customer_pay_amount, credited_amount, merchant_fee, settle_amount,
        status, cashout_order_no, submitted_at, created_at, updated_at)
     VALUES (?,1,'full_credit','09170000001',30,0.02,0.60,30.60,30,0,30,?,?,${submitted ? 'NOW()' : 'NULL'},NOW(),NOW())`,
    [orderId, status, orderNo]
  );
  return ins.insertId;
}

const statusOf = async (id) => (await db.execute(`SELECT status, confirming_at FROM gateway_deposit_orders WHERE id=?`, [id]))[0][0];
const attemptOf = async (id) => (await db.execute(`SELECT * FROM gateway_deposit_attempts WHERE deposit_order_id=? ORDER BY id DESC LIMIT 1`, [id]))[0][0];

test.before(async () => {
  await db.execute(
    `INSERT INTO gateway_merchants (merchant_code, merchant_name, status, currency, api_key, api_secret, payout_enabled)
     VALUES (?, 'Deposit In-Flight Test', 'active', 'PHP', ?, ?, 1) ON DUPLICATE KEY UPDATE status='active'`,
    [MERCHANT_CODE, 'dif_' + crypto.randomBytes(8).toString('hex'), crypto.randomBytes(16).toString('hex')]);
  const [[m]] = await db.execute(`SELECT id FROM gateway_merchants WHERE merchant_code=? LIMIT 1`, [MERCHANT_CODE]);
  merchantId = m.id;
  await startCheckoutServer();
});

// 库是这个文件专属的(helpers/testDb),每次跑都重建 —— 不需要逐表清理,
// 只要把连接池关掉,进程才退得掉。
test.after(async () => {
  if (server) await new Promise((r) => server.close(r));
  await db.end();
});

test('已提交 GPO 的订单,支付窗口到期后是 confirming,不是 expired', async () => {
  const id = await makeOrder();
  await makeAttempt(id);

  await depositStatusSync.handleExpired();

  const o = await statusOf(id);
  assert.equal(o.status, 'confirming', '已经推给 GPO 的钱不能因为客户窗口关了就判成过期');
  assert.notEqual(o.status, 'expired');
  assert.ok(o.confirming_at, '进入在途的时间要记下来,兜底超时靠它');

  const a = await attemptOf(id);
  assert.equal(a.status, 'confirming');
  assert.equal(a.failure_code, null, '在途不是失败,不该写失败码');
});

test('从没提交过出款的订单,窗口到期照旧 expired', async () => {
  const id = await makeOrder({ status: 'processing' });
  await makeAttempt(id, { status: 'allocated', orderNo: null, submitted: false });

  await depositStatusSync.handleExpired();

  assert.equal((await statusOf(id)).status, 'expired', '没提交就是没提交,这条业务规则没变');
});

test('提交请求超时(没拿到 GPO 单号)同样算已提交 → confirming', async () => {
  const id = await makeOrder();
  // 提交超时:submitted_at 有值、cashout_order_no 为空。GPO 可能已受理,不能当没提交。
  await makeAttempt(id, { status: 'waiting_sms', orderNo: null, submitted: true });

  await depositStatusSync.handleExpired();

  assert.equal((await statusOf(id)).status, 'confirming');
});

test('confirming 期间:收银台是独立在途界面,倒计时没了,retry/cancel 一律拒绝', async () => {
  const id = await makeOrder();
  await makeAttempt(id);
  await depositStatusSync.handleExpired();

  const [[row]] = await db.execute(`SELECT * FROM gateway_deposit_orders WHERE id=?`, [id]);

  // 收银台的 step/status/secondsLeft 三个函数就在路由文件里,直接按它们的口径断言。
  const routeSrc = require('fs').readFileSync(require.resolve('../src/routes/public/checkout.routes.js'), 'utf8');
  assert.match(routeSrc, /return 'confirming'/, '路由必须给出独立的 confirming step');

  // retry / cancel 在服务层就被挡住(路由再挡一层),错误码是 IN_FLIGHT。
  await assert.rejects(() => deposit.retry(row), (e) => e.code === 'IN_FLIGHT',
    '在途期间不给任何重试入口 —— 再开一笔就是第二次扣款');
  await assert.rejects(() => deposit.cancelOrder(row), (e) => e.code === 'IN_FLIGHT');
  await assert.rejects(() => deposit.startAttempt(row, 'full_credit'), (e) => e.code === 'ALREADY_STARTED');
});

test('收银台在途期间发出去的 JSON:没有失败字样、没有重试入口、上游给终态后才变', async () => {
  const id = await makeOrder();
  await makeAttempt(id);
  const [[o]] = await db.execute(`SELECT session_token FROM gateway_deposit_orders WHERE id=?`, [id]);
  const t = encodeURIComponent(o.session_token);

  await depositStatusSync.handleExpired();

  const page = await api(`/${t}`);
  assert.equal(page.status, 200);
  assert.equal(page.body.data.step, 'confirming', '独立的在途界面,不是结果页');
  assert.equal(page.body.data.status, 'confirming');
  assert.equal(page.body.data.seconds_left, null, '在途没有倒计时:等的是上游,不是等客户');

  // 客户能看到的整份内容里不许出现「失败 / 请重试 / 未扣款」这类话。
  const seen = JSON.stringify(page.body);
  for (const bad of [/fail/i, /try again/i, /expired/i, /retry/i, /went wrong/i]) {
    assert.ok(!bad.test(seen), `在途状态下不该出现 ${bad}:${seen}`);
  }

  // 在途期间三个"再来一次"的入口全部拒绝。
  assert.equal((await api(`/${t}/retry`, { method: 'POST' })).status, 409);
  assert.equal((await api(`/${t}/cancel`, { method: 'POST' })).status, 409);
  const start = await api(`/${t}/start`, {
    method: 'POST', headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ fee_mode: 'full_credit' }) });
  assert.equal(start.status, 409);

  // 上游给了终态之后,页面才变 —— 而且是变成成功。
  await deposit.markDepositSuccess(id, { via: 'test' });
  const done = await api(`/${t}`);
  assert.equal(done.body.data.step, 'result');
  assert.equal(done.body.data.status, 'success');
});

test('转终态成功时清掉矛盾的 failure_code / failure_reason', async () => {
  const id = await makeOrder();
  const attId = await makeAttempt(id);
  // 复现 order#9 事后那一行:同时写着 success 和「因过期失败」。
  await db.execute(`UPDATE gateway_deposit_attempts SET failure_code='EXPIRED', failure_reason='Order expired' WHERE id=?`, [attId]);

  await deposit.markDepositSuccess(id, { via: 'test' });

  const a = await attemptOf(id);
  assert.equal(a.status, 'success');
  assert.equal(a.failure_code, null, '同一行不能既说成功又说因过期失败');
  assert.equal(a.failure_reason, null);
  assert.equal((await statusOf(id)).status, 'success');
});

test('confirming 超时兜底转 manual,而 manual 对客户仍然是在途界面,不是失败结果页', async () => {
  const id = await makeOrder();
  await makeAttempt(id);
  await depositStatusSync.handleExpired();
  // 把入场时间推到兜底窗口之外
  await db.execute(`UPDATE gateway_deposit_orders SET confirming_at = DATE_SUB(NOW(), INTERVAL ? MINUTE) WHERE id=?`,
    [deposit.CONFIRM_MAX_MIN + 5, id]);

  await depositStatusSync.handleStaleConfirming();

  assert.equal((await statusOf(id)).status, 'manual', '拖太久是转人工复核,不是判失败');

  // manual 到达的每条路钱都可能已经动了 —— 结果页会说「未完成,未扣款」并给 Retry,
  // 那正是要修的那个 bug,所以 manual 必须走在途界面。
  const routeSrc = require('fs').readFileSync(require.resolve('../src/routes/public/checkout.routes.js'), 'utf8');
  assert.match(routeSrc, /IN_FLIGHT_STATUS\s*=\s*\[CONFIRMING,\s*'manual'\]/);
});
