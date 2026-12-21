'use strict';

/**
 * 回归测试 · Bug ①:POST /api/v1/payout/create 重复 merchant_order_no 必须幂等。
 *
 *   同一 merchant_order_no 连续提交两次:第一次 200 拿到 task_no;第二次也必须 200,task_no 与第一次完全相同,
 *   库里只有 1 条记录。(2026-09-05 事故:第二次回 500 → 上游重试 19 分钟后判 rejected,两边分叉)
 *
 * 需要本地数据库(dotenv 的 DB_*),会建/删一个测试商户及其订单。非本机库拒绝运行,除非 ALLOW_DESTRUCTIVE_DB_TEST=1。
 * 运行:cd backend && npm test
 * 对照组:把 payout.routes.js 里 isDuplicateMerchantOrder 分支删掉/改回 500,本测试必须变红。
 */

require('dotenv').config();
require('./helpers/testDb').claimSync(__filename);   // 每个测试文件一个独立库(见 helpers/testDb.js)
const test = require('node:test');
const assert = require('node:assert/strict');
const crypto = require('node:crypto');

const DB_HOST = process.env.DB_HOST || '127.0.0.1';
if (!['localhost', '127.0.0.1', '::1'].includes(DB_HOST) && process.env.ALLOW_DESTRUCTIVE_DB_TEST !== '1') {
  throw new Error(`Refusing destructive DB test on non-local host ${DB_HOST} (set ALLOW_DESTRUCTIVE_DB_TEST=1 to override)`);
}

const db = require('../src/config/db');
const { makeSign } = require('../src/utils/hmac');
const app = require('../src/app');

const MERCHANT_CODE = 'IDEMPOTENCY_TEST';
let server; let base; let merchant;

async function setup() {
  const apiKey = 'idem_' + crypto.randomBytes(8).toString('hex');
  const apiSecret = crypto.randomBytes(32).toString('hex');
  await db.execute(
    `INSERT INTO gateway_merchants (merchant_code, merchant_name, status, currency, api_key, api_secret, payout_enabled, environment)
     VALUES (?, 'Idempotency Test', 'active', 'PHP', ?, ?, 1, 'live')
     ON DUPLICATE KEY UPDATE status='active', api_key=VALUES(api_key), api_secret=VALUES(api_secret), payout_enabled=1, environment='live'`,
    [MERCHANT_CODE, apiKey, apiSecret]
  );
  const [[m]] = await db.execute('SELECT id, api_key, api_secret, currency FROM gateway_merchants WHERE merchant_code=? LIMIT 1', [MERCHANT_CODE]);
  await db.execute(
    `INSERT INTO gateway_merchant_balances (merchant_id, currency, available_balance, frozen_balance) VALUES (?, 'PHP', 100000, 0)
     ON DUPLICATE KEY UPDATE available_balance=100000, frozen_balance=0`, [m.id]
  );
  await cleanupOrders(m.id);
  merchant = m;
  server = app.listen(0, '127.0.0.1');
  await new Promise((r) => server.once('listening', r));
  base = `http://127.0.0.1:${server.address().port}`;
}

async function cleanupOrders(merchantId) {
  const [tasks] = await db.execute('SELECT id FROM gateway_payout_tasks WHERE merchant_id=?', [merchantId]);
  if (tasks.length) {
    const ids = tasks.map((t) => t.id);
    await db.query('DELETE FROM gateway_task_logs WHERE task_id IN (?)', [ids]).catch(() => {});
    await db.query('DELETE FROM gateway_payout_tasks WHERE id IN (?)', [ids]);
  }
  await db.execute('DELETE FROM gateway_merchant_balance_logs WHERE merchant_id=?', [merchantId]).catch(() => {});
  await db.execute('DELETE FROM gateway_api_nonces WHERE merchant_id=?', [merchantId]).catch(() => {});
  await db.execute('DELETE FROM gateway_api_logs WHERE merchant_id=?', [merchantId]).catch(() => {});
}

async function teardown() {
  if (server) await new Promise((r) => server.close(r));
  if (merchant) {
    await cleanupOrders(merchant.id);
    await db.execute('DELETE FROM gateway_merchant_balances WHERE merchant_id=?', [merchant.id]);
    await db.execute('DELETE FROM gateway_merchants WHERE id=?', [merchant.id]);
  }
  await db.end().catch(() => {});
}

async function createPayout(merchantOrderNo) {
  const params = {
    api_key: merchant.api_key,
    merchant_order_no: merchantOrderNo,
    payout_account_no: '09170000001',
    payout_account_name: 'IDEMPOTENCY TEST',
    payment_method: 'GCASH',
    amount: '123.45',
    timestamp: String(Math.floor(Date.now() / 1000)),
    nonce: crypto.randomBytes(12).toString('hex'),   // 上游每次重试用新 nonce(与事故现场一致)
  };
  params.sign = makeSign(params, merchant.api_secret);
  const res = await fetch(base + '/api/v1/payout/create', {
    method: 'POST', headers: { 'content-type': 'application/json' }, body: JSON.stringify(params),
  });
  return { status: res.status, body: await res.json() };
}

test('payout/create: 同一 merchant_order_no 提交两次 → 两次都 200、task_no 相同、库里只有 1 条', async (t) => {
  await setup();
  t.after(teardown);

  const orderNo = 'IDEM' + Date.now();
  const first = await createPayout(orderNo);
  assert.equal(first.status, 200, `first create should be 200, got ${first.status}: ${JSON.stringify(first.body)}`);
  assert.ok(first.body.ok && first.body.data?.task_no, 'first create returns task_no');

  const second = await createPayout(orderNo);
  assert.equal(second.status, 200, `duplicate must be 200 (idempotent), got ${second.status}: ${JSON.stringify(second.body)}`);
  assert.equal(second.body.ok, true, 'duplicate response must be ok:true');
  assert.equal(second.body.data?.task_no, first.body.data.task_no, 'duplicate must return the ORIGINAL task_no');
  assert.equal(second.body.duplicated, true, 'duplicate response carries duplicated:true');
  for (const k of ['merchant_order_no', 'status', 'amount', 'currency']) {
    assert.ok(k in second.body.data, `duplicate response keeps field ${k}`);
  }

  const [[{ n }]] = await db.execute(
    'SELECT COUNT(*) n FROM gateway_payout_tasks WHERE merchant_id=? AND merchant_order_no=?', [merchant.id, orderNo]);
  assert.equal(Number(n), 1, 'exactly one task row for the merchant_order_no');

  // 不同单号的正常路径不受影响
  const other = await createPayout(orderNo + 'B');
  assert.equal(other.status, 200);
  assert.notEqual(other.body.data.task_no, first.body.data.task_no);
});
