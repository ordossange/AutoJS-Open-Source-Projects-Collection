'use strict';

/**
 * 回归测试 · 「出款已提交之后取消」要有自己的页面(2026-09-07 订单 10)。
 *
 * 现场:客户在出款提交后 50 秒点了 Cancel,页面**一个像素都没变** —— 还是
 * 「Payment submitted / Please do not pay again」+ 转圈。因为 manual 和 confirming
 * 对客户被映射成同一个状态。
 *
 * 而它也不能复用另一页:「Payment Cancelled / No amount was charged」——
 * 钱可能已经在动(底层 mt 此刻就是 processing),对客户说「已取消,未扣款」
 * 而实际扣了,比转圈严重得多。所以要第三个页面。
 *
 *   1) 已提交后取消 → 公开状态 cancel_review,和 confirming 分开
 *   2) 其余 manual(过期兜底 / confirming 超时)保持现状回 confirming
 *   3) 四个状态出口口径一致(GET / status / cancel / 都是 cancel_review)
 *   4) cancel_review 下三个写入口仍然 409,JSON 里没有失败字样、没有重试入口
 *   5) 取消接口自己就回新 step —— 客户点完到页面变化之间不能有空窗
 *   6) 那个圈有终点:review_seconds_left 由后端下发,窗口过了变 0
 *   7) 提交请求超时(没拿到 GPO 单号)的取消也算「已提交」,不能说「未扣款」
 *   8) manual 再点一次 Cancel → 409,不是静默 already:true
 *
 * 对照组:把 publicStatusOf 里 CANCEL_AFTER_SUBMIT 那一支去掉 → 用例 1/3/5/6 变红。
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
const express = require('express');
const checkoutRoutes = require('../src/routes/public/checkout.routes');

const MERCHANT_CODE = 'DEPCANCEL';
const MOBILE = '09171234567';
let merchantId;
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

async function makeOrder() {
  const no = 'GPD' + crypto.randomBytes(6).toString('hex').toUpperCase();
  const token = 'tok_' + crypto.randomBytes(12).toString('hex');
  const [ins] = await db.execute(
    `INSERT INTO gateway_deposit_orders
       (order_no, merchant_id, merchant_order_no, amount, currency, status,
        customer_mobile, fee_mode, session_token, expired_at, created_at, updated_at)
     VALUES (?,?,?,30,'PHP','waiting_sms',?,'full_credit',?, DATE_ADD(NOW(), INTERVAL 4 MINUTE), NOW(), NOW())`,
    [no, merchantId, no, MOBILE, token]
  );
  return { id: ins.insertId, orderNo: no, token: encodeURIComponent(token) };
}

/** orderNo=null + submitted=true 模拟「提交请求超时,GPO 可能已受理」。 */
async function makeAttempt(orderId, { orderNo = 'GPO-CANCEL-1', submitted = true, submittedMinutesAgo = 0 } = {}) {
  const [ins] = await db.execute(
    `INSERT INTO gateway_deposit_attempts
       (deposit_order_id, attempt_no, fee_mode, customer_mobile, cashout_amount, cashout_fee_rate,
        cashout_fee, customer_pay_amount, credited_amount, merchant_fee, settle_amount,
        status, cashout_order_no, submitted_at, created_at, updated_at)
     VALUES (?,1,'full_credit',?,30,0.02,0.60,30.60,30,0,30,'cashout_submitted',?,
             ${submitted ? 'DATE_SUB(NOW(), INTERVAL ? MINUTE)' : 'NULL'},NOW(),NOW())`,
    submitted ? [orderId, MOBILE, orderNo, submittedMinutesAgo] : [orderId, MOBILE, orderNo]
  );
  return ins.insertId;
}

const orderRow = async (id) => (await db.execute(`SELECT * FROM gateway_deposit_orders WHERE id=?`, [id]))[0][0];

test.before(async () => {
  await db.execute(
    `INSERT INTO gateway_merchants (merchant_code, merchant_name, status, currency, api_key, api_secret, payout_enabled)
     VALUES (?, 'Deposit Cancel Test', 'active', 'PHP', ?, ?, 1) ON DUPLICATE KEY UPDATE status='active'`,
    [MERCHANT_CODE, 'dc_' + crypto.randomBytes(8).toString('hex'), crypto.randomBytes(16).toString('hex')]);
  const [[m]] = await db.execute(`SELECT id FROM gateway_merchants WHERE merchant_code=? LIMIT 1`, [MERCHANT_CODE]);
  merchantId = m.id;
  await startCheckoutServer();
});

test.after(async () => {
  if (server) await new Promise((r) => server.close(r));
  await db.end();
});

test('出款已提交后取消 → 公开状态 cancel_review,和 confirming 分开', async () => {
  const o = await makeOrder();
  await makeAttempt(o.id);

  const r = await api(`/${o.token}/cancel`, { method: 'POST' });
  assert.equal(r.status, 200);
  assert.equal((await orderRow(o.id)).status, 'manual', '内部仍是人工复核');
  assert.equal(r.body.data.status, 'cancel_review', '对客户是一个自己的状态,不是 confirming');
  assert.equal(r.body.data.step, 'cancel_review');
});

test('其余 manual(过期兜底 / confirming 超时)保持现状回 confirming', async () => {
  const o = await makeOrder();
  await makeAttempt(o.id, { orderNo: 'GPO-LATE-1' });
  await deposit.markManual(o.id, { code: 'LATE_SUCCESS', reason: 'Cash-out succeeded after order expiry — needs review' });

  const page = await api(`/${o.token}`);
  assert.equal(page.body.data.status, 'confirming', '只有「取消」这条路才分出新页,别的 manual 不动');
  assert.equal(page.body.data.step, 'confirming');
});

test('四个状态出口口径一致,都说 cancel_review', async () => {
  const o = await makeOrder();
  await makeAttempt(o.id, { orderNo: 'GPO-CANCEL-3' });
  await api(`/${o.token}/cancel`, { method: 'POST' });

  const page = await api(`/${o.token}`);
  const poll = await api(`/${o.token}/status`);
  assert.equal(page.body.data.status, 'cancel_review');
  assert.equal(page.body.data.step, 'cancel_review');
  assert.equal(poll.body.data.status, 'cancel_review',
    '轮询和整页必须口径一致 —— 漏一处就会出现两个接口各说各话');
});

test('cancel_review 下三个写入口仍是 409,JSON 里没有失败字样也没有重试入口', async () => {
  const o = await makeOrder();
  await makeAttempt(o.id, { orderNo: 'GPO-CANCEL-4' });
  await api(`/${o.token}/cancel`, { method: 'POST' });

  assert.equal((await api(`/${o.token}/retry`, { method: 'POST' })).status, 409);
  assert.equal((await api(`/${o.token}/cancel`, { method: 'POST' })).status, 409,
    '再点一次 Cancel 要明确拒绝,不是静默 already:true');
  const start = await api(`/${o.token}/start`, {
    method: 'POST', headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ fee_mode: 'full_credit' }) });
  assert.equal(start.status, 409);

  // 新状态必须继承在途状态的全部安全属性(#44 ok 46 那条断言的同一形状)。
  const seen = JSON.stringify((await api(`/${o.token}`)).body);
  for (const bad of [/fail/i, /try again/i, /expired/i, /retry/i, /went wrong/i, /no amount was charged/i]) {
    assert.ok(!bad.test(seen), `cancel_review 下不该出现 ${bad}:${seen}`);
  }
  assert.equal((await api(`/${o.token}`)).body.data.seconds_left, null, '不再有支付倒计时');
});

test('取消接口自己就回新 step —— 点完到页面变化之间不能有空窗', async () => {
  const o = await makeOrder();
  await makeAttempt(o.id, { orderNo: 'GPO-CANCEL-5' });

  const r = await api(`/${o.token}/cancel`, { method: 'POST' });
  assert.equal(r.body.data.step, 'cancel_review',
    '不带 step 的话前端只能等下一轮轮询,那就是订单 10 的"一个像素都没变"');
  assert.equal(typeof r.body.data.review_seconds_left, 'number');
});

test('那个圈有终点:review_seconds_left 由后端下发,窗口过了变 0', async () => {
  const fresh = await makeOrder();
  await makeAttempt(fresh.id, { orderNo: 'GPO-CANCEL-6A' });
  await api(`/${fresh.token}/cancel`, { method: 'POST' });
  const inWindow = (await api(`/${fresh.token}`)).body.data.review_seconds_left;
  assert.ok(inWindow > 0, '窗口内还能转');
  assert.ok(inWindow <= deposit.CASHOUT_CONFIRM_WINDOW_MIN * 60, '上限就是出款确认窗口');

  const old = await makeOrder();
  await makeAttempt(old.id, { orderNo: 'GPO-CANCEL-6B', submittedMinutesAgo: deposit.CASHOUT_CONFIRM_WINDOW_MIN + 5 });
  await api(`/${old.token}/cancel`, { method: 'POST' });
  assert.equal((await api(`/${old.token}`)).body.data.review_seconds_left, 0,
    '窗口过了必须归零 —— 无限转圈等于页面在撒谎');
});

test('提交请求超时(没拿到 GPO 单号)的取消也算已提交,不能对客户说「未扣款」', async () => {
  const o = await makeOrder();
  // submitted_at 有值、cashout_order_no 为空:GPO 可能已受理。
  await makeAttempt(o.id, { orderNo: null, submitted: true });

  const r = await api(`/${o.token}/cancel`, { method: 'POST' });
  assert.equal((await orderRow(o.id)).status, 'manual',
    '这种也要进复核 —— 判成 cancelled 就会对客户说「已取消,未扣款」,而钱可能已经动了');
  assert.equal(r.body.data.status, 'cancel_review');
});

test('从没提交过的取消不受影响:照旧 cancelled + 结果页', async () => {
  const o = await makeOrder();
  await db.execute(`UPDATE gateway_deposit_orders SET status='created' WHERE id=?`, [o.id]);

  const r = await api(`/${o.token}/cancel`, { method: 'POST' });
  assert.equal((await orderRow(o.id)).status, 'cancelled', '第一种取消本来就对,不动它');
  assert.equal(r.body.data.status, 'cancelled');
  assert.equal((await api(`/${o.token}`)).body.data.step, 'result');
});
