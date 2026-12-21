'use strict';

/**
 * 回归测试 · manual 单必须留在对账循环里(2026-09-07 订单 10)。
 *
 * 现状的形状:manual 在 TERMINAL 里 → _terminate 拒绝再动它;LIVE_ORDER 里没有它 →
 * reconcileLiveAttempts 看不到它;handleExpired 的 WHERE 里也没有它。于是一笔单一进
 * manual 就**没有任何作业会再看它** —— GPO 之后把这笔 cash-out 跑成功了,商户不会
 * 上分,钱进了协议账号而系统当它没发生过。
 *
 *   1) 上游成功 + 官方证据齐 → 回扫把 manual 收成 success 并上分
 *   2) 证据不齐(只有底层 mt 说成功,gpo_account_orders 里查无此单)→ **不上分**,
 *      留在 manual 并落 issue。#43 的 evidence.inspect 是这里唯一的护栏,不许绕
 *   3) 上游明确 failed → manual 收成 failed,并入商户回调队列
 *   4) 进 manual 时同事务写一条 gateway_deposit_issues(以前 CANCEL_AFTER_SUBMIT
 *      这条路一行都不写,表建好了 0 行)
 *   5) 自动收口后 issue 被关掉 —— 否则「待复核」里全是早就了结的条目
 *   6) manual 不会变回活单:它不在 LIVE_ORDER 里,快轮询不为它加速
 *
 * 对照组:把 reconcileManualOrders 从 syncOnce 里去掉 → 用例 1/3 变红;
 *         把 _terminate 里 recordIssue 那段去掉 → 用例 4 变红。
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

const MERCHANT_CODE = 'DEPMANUAL';
const MOBILE = '09171234567';
let merchantId, accountId;

const AMOUNT = 30;      // cashout_amount
const FEE = 0.60;       // cashout_fee
const PAY = 30.60;      // customer_pay_amount

async function makeOrder(status = 'waiting_sms') {
  const no = 'GPD' + crypto.randomBytes(6).toString('hex').toUpperCase();
  const [ins] = await db.execute(
    `INSERT INTO gateway_deposit_orders
       (order_no, merchant_id, merchant_order_no, amount, currency, status,
        customer_mobile, session_token, expired_at, created_at, updated_at)
     VALUES (?,?,?,?,'PHP',?,?,?, DATE_SUB(NOW(), INTERVAL 1 MINUTE), NOW(), NOW())`,
    [no, merchantId, no, AMOUNT, status, MOBILE, 'tok_' + crypto.randomBytes(12).toString('hex')]
  );
  return ins.insertId;
}

async function makeAttempt(orderId, orderNo) {
  const [ins] = await db.execute(
    `INSERT INTO gateway_deposit_attempts
       (deposit_order_id, attempt_no, fee_mode, customer_mobile, cashout_amount, cashout_fee_rate,
        cashout_fee, customer_pay_amount, credited_amount, merchant_fee, settle_amount,
        gpo_account_id, status, cashout_order_no, submitted_at, created_at, updated_at)
     VALUES (?,1,'full_credit',?,?,0.02,?,?,?,0,?,?,'cashout_submitted',?,NOW(),NOW(),NOW())`,
    [orderId, MOBILE, AMOUNT, FEE, PAY, AMOUNT, AMOUNT, accountId, orderNo]
  );
  return ins.insertId;
}

/** 官方证据:账号订单列表里那一行。evidence.inspect 认的就是它。 */
async function makeOfficialOrder(orderNo, status = 'Completed') {
  await db.execute(
    `INSERT INTO gpo_account_orders (protocol_account_id, order_no, order_type, status,
       amount, fee, total, receiver_no, order_at)
     VALUES (?,?,'Cash Out',?,?,?,?,?,NOW())
     ON DUPLICATE KEY UPDATE status=VALUES(status)`,
    [accountId, orderNo, status, AMOUNT, FEE, PAY, MOBILE]
  );
}

const orderOf = async (id) => (await db.execute(`SELECT * FROM gateway_deposit_orders WHERE id=?`, [id]))[0][0];
const issuesOf = async (id) => (await db.execute(`SELECT * FROM gateway_deposit_issues WHERE order_id=? ORDER BY id`, [id]))[0];
const balance = async () => Number((await db.execute(
  `SELECT available_balance FROM gateway_merchant_balances WHERE merchant_id=? AND currency='PHP'`, [merchantId]))[0][0]?.available_balance || 0);

test.before(async () => {
  await db.execute(
    `INSERT INTO gateway_merchants (merchant_code, merchant_name, status, currency, api_key, api_secret, payout_enabled)
     VALUES (?, 'Deposit Manual Test', 'active', 'PHP', ?, ?, 1) ON DUPLICATE KEY UPDATE status='active'`,
    [MERCHANT_CODE, 'dm_' + crypto.randomBytes(8).toString('hex'), crypto.randomBytes(16).toString('hex')]);
  const [[m]] = await db.execute(`SELECT id FROM gateway_merchants WHERE merchant_code=? LIMIT 1`, [MERCHANT_CODE]);
  merchantId = m.id;
  const [a] = await db.execute(
    `INSERT INTO gpo_protocol_accounts (mobile_no, channel, status, created_at, updated_at)
     VALUES (?, 'gpo', 'active', NOW(), NOW())`, ['09179990000']);
  accountId = a.insertId;
});

test.after(async () => { await db.end(); });

test('进 manual 时同事务写一条 gateway_deposit_issues', async () => {
  const id = await makeOrder();
  const attId = await makeAttempt(id, 'GPO-ISSUE-1');

  const r = await deposit.markManual(id, { code: 'CANCEL_AFTER_SUBMIT', reason: 'Customer cancelled after cash-out submitted — needs review' });
  assert.equal(r.status, 'manual');

  const issues = await issuesOf(id);
  assert.equal(issues.length, 1, '载体建好了没人用,等于没建 —— 这条路必须写 issue');
  assert.equal(issues[0].code, 'CANCEL_AFTER_SUBMIT');
  assert.equal(issues[0].attempt_id, attId);
  assert.equal(issues[0].resolved_at, null, '刚进 manual 就是待复核');
  assert.match(issues[0].detail, /cancelled/i);
});

test('上游成功 + 官方证据齐 → 回扫把 manual 收成 success 并上分,issue 一并关掉', async () => {
  const id = await makeOrder();
  await makeAttempt(id, 'GPO-SWEEP-OK');
  await deposit.markManual(id, { code: 'CANCEL_AFTER_SUBMIT', reason: 'cancelled after submit' });
  const before = await balance();

  // GPO 之后把这笔 cash-out 跑成功了 —— 以前没有任何作业会发现。
  await makeOfficialOrder('GPO-SWEEP-OK', 'Completed');
  await depositStatusSync.reconcileManualOrders();

  assert.equal((await orderOf(id)).status, 'success', 'manual 必须回到对账循环,否则这笔钱系统当它没发生过');
  assert.equal(await balance() - before, AMOUNT, '商户要真的上分');

  const issues = await issuesOf(id);
  assert.ok(issues.every(i => i.resolved_at), '收口之后待复核里不该还挂着它');
});

test('证据不齐(只有底层 mt 说成功)→ 不上分,留在 manual —— 证据校验不许绕', async () => {
  const id = await makeOrder();
  const attId = await makeAttempt(id, 'GPO-SWEEP-NOEVID');
  await deposit.markManual(id, { code: 'CANCEL_AFTER_SUBMIT', reason: 'cancelled after submit' });
  // 底层手动订单说成功,但 gpo_account_orders 里查无此单 —— 正是订单 10 现在的样子。
  const [mt] = await db.execute(
    `INSERT INTO gpo_manual_transfers (protocol_account_id, order_no, receiver_no, status, amount)
     VALUES (?, 'GPO-SWEEP-NOEVID', ?, 'success', ?)`, [accountId, MOBILE, AMOUNT]);
  await db.execute(`UPDATE gateway_deposit_attempts SET manual_transfer_id=? WHERE id=?`, [mt.insertId, attId]);
  const before = await balance();

  await depositStatusSync.reconcileManualOrders();

  assert.equal((await orderOf(id)).status, 'manual', '没有官方证据就不许收口');
  assert.equal(await balance(), before, '一条 mt 状态不足以上分');
});

test('上游明确 failed → manual 收成 failed,并入商户回调队列', async () => {
  const id = await makeOrder();
  // 商户配了回调地址才谈得上"通知商户"(没配的单 enqueue 本来就是 no-op)。
  await db.execute(`UPDATE gateway_deposit_orders SET notify_url='https://merchant.example.com/notify' WHERE id=?`, [id]);
  await makeAttempt(id, 'GPO-SWEEP-FAIL');
  await deposit.markManual(id, { code: 'CANCEL_AFTER_SUBMIT', reason: 'cancelled after submit' });

  await makeOfficialOrder('GPO-SWEEP-FAIL', 'Failed');
  await depositStatusSync.reconcileManualOrders();

  assert.equal((await orderOf(id)).status, 'failed');
  const [cbs] = await db.execute(`SELECT * FROM gateway_deposit_callbacks WHERE order_id=?`, [id]);
  assert.ok(cbs.length >= 1, '终态要通知商户');
  const issues = await issuesOf(id);
  assert.ok(issues.every(i => i.resolved_at), '收口之后 issue 关掉');
});

test('manual 不会变回活单:它不在 LIVE_ORDER 里,快轮询不为它加速', async () => {
  const src = require('fs').readFileSync(require.resolve('../src/jobs/depositStatusSync.js'), 'utf8');
  const liveOrder = /const LIVE_ORDER = \[([^\]]*)\]/.exec(src)[1];
  assert.ok(!liveOrder.includes('manual'),
    'manual 进的是低频回扫,不是活单集合 —— 否则收银台侧和快轮询都会把它当在途单');
  assert.match(src, /reconcileManualOrders/, '必须有专扫 manual 的作业');
});
