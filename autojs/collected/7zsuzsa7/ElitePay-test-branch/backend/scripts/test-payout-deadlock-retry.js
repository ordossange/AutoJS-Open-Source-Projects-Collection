'use strict';

require('dotenv').config();

const assert = require('assert');
const crypto = require('crypto');

const DB_HOST = process.env.DB_HOST || '127.0.0.1';
const DB_NAME = process.env.DB_NAME || 'gpo_payout_gateway';
const LOCAL_DB_HOSTS = new Set(['localhost', '127.0.0.1', '::1']);
const ALLOW_DESTRUCTIVE_DB_TEST = process.env.ALLOW_DESTRUCTIVE_DB_TEST === '1';

console.log(`Target database: host=${DB_HOST} database=${DB_NAME}`);
if (!LOCAL_DB_HOSTS.has(DB_HOST) && !ALLOW_DESTRUCTIVE_DB_TEST) {
  console.error(
    `Refusing destructive DB test on non-local host ${DB_HOST}. ` +
    'Set ALLOW_DESTRUCTIVE_DB_TEST=1 to override.'
  );
  process.exit(1);
}
if (!LOCAL_DB_HOSTS.has(DB_HOST)) {
  console.warn(`WARNING: destructive DB test explicitly allowed on non-local host ${DB_HOST}`);
}

const db = require('../src/config/db');
const { payoutFreeze } = require('../src/services/ledger.service');
const { isRetriableLockError } = require('../src/utils/dbRetry');

const MERCHANT_CODE = 'DEADLOCK_RETRY_TEST';
const CURRENCY_A = 'TDR_A';
const CURRENCY_B = 'TDR_B';
let cleanupPromise = null;

function sleep(ms) {
  return new Promise((resolve) => setTimeout(resolve, ms));
}

async function withRetry(label, fn, maxAttempts = 3) {
  let lastErr;
  for (let attempt = 1; attempt <= maxAttempts; attempt += 1) {
    try {
      return await fn(attempt);
    } catch (err) {
      lastErr = err;
      if (!isRetriableLockError(err) || attempt >= maxAttempts) break;
      const delay = 50 + Math.floor(Math.random() * 101);
      console.warn(`[${label}] retry ${attempt}/${maxAttempts - 1} after ${delay}ms (${err.code || err.errno})`);
      await sleep(delay);
    }
  }
  throw lastErr;
}

async function ensureTestMerchant() {
  const apiSecret = crypto.randomBytes(32).toString('hex');
  await db.execute(
    `INSERT INTO gateway_merchants
       (merchant_code, merchant_name, status, currency, api_key, api_secret, payout_enabled)
     VALUES (?, 'Deadlock Retry Test', 'active', 'PHP', ?, ?, 1)
     ON DUPLICATE KEY UPDATE status='active', api_secret=VALUES(api_secret), payout_enabled=1`,
    [MERCHANT_CODE, MERCHANT_CODE, apiSecret]
  );
  const [[merchant]] = await db.execute(
    'SELECT id FROM gateway_merchants WHERE merchant_code=? LIMIT 1',
    [MERCHANT_CODE]
  );
  assert(merchant?.id, 'test merchant should exist');
  return merchant.id;
}

async function resetBalances(merchantId) {
  await db.execute(
    `INSERT INTO gateway_merchant_balances
       (merchant_id, currency, available_balance, frozen_balance)
     VALUES (?, ?, 1000, 0), (?, ?, 1000, 0)
     ON DUPLICATE KEY UPDATE available_balance=1000, frozen_balance=0`,
    [merchantId, CURRENCY_A, merchantId, CURRENCY_B]
  );
}

async function transferWithOppositeLockOrder(merchantId, firstCurrency, secondCurrency, barrierDelayMs) {
  const conn = await db.getConnection();
  try {
    await conn.beginTransaction();
    await conn.execute(
      `UPDATE gateway_merchant_balances
          SET available_balance = available_balance - 1
        WHERE merchant_id=? AND currency=?`,
      [merchantId, firstCurrency]
    );
    await sleep(barrierDelayMs);
    await conn.execute(
      `UPDATE gateway_merchant_balances
          SET available_balance = available_balance + 1
        WHERE merchant_id=? AND currency=?`,
      [merchantId, secondCurrency]
    );
    await conn.commit();
  } catch (err) {
    try { await conn.rollback(); } catch (_) {}
    throw err;
  } finally {
    conn.release();
  }
}

async function runPair(merchantId, { retry }) {
  const opA = () => transferWithOppositeLockOrder(merchantId, CURRENCY_A, CURRENCY_B, 120);
  const opB = () => transferWithOppositeLockOrder(merchantId, CURRENCY_B, CURRENCY_A, 120);
  if (!retry) return Promise.allSettled([opA(), opB()]);
  return Promise.all([
    withRetry('deadlock-a', opA),
    withRetry('deadlock-b', opB),
  ]);
}

async function assertDeadlockWithoutRetry(merchantId) {
  await resetBalances(merchantId);
  const results = await runPair(merchantId, { retry: false });
  const rejected = results.filter((r) => r.status === 'rejected');
  assert(rejected.length >= 1, 'expected at least one transaction to fail without retry');
  assert(
    rejected.some((r) => isRetriableLockError(r.reason)),
    `expected a retriable lock error, got ${rejected.map((r) => r.reason?.code || r.reason?.errno || r.reason?.message).join(', ')}`
  );
  console.log('ok: without retry, concurrent transactions hit a retriable lock error');
}

async function assertDeadlockWithRetry(merchantId) {
  await resetBalances(merchantId);
  await runPair(merchantId, { retry: true });
  const [[a]] = await db.execute(
    'SELECT available_balance FROM gateway_merchant_balances WHERE merchant_id=? AND currency=?',
    [merchantId, CURRENCY_A]
  );
  const [[b]] = await db.execute(
    'SELECT available_balance FROM gateway_merchant_balances WHERE merchant_id=? AND currency=?',
    [merchantId, CURRENCY_B]
  );
  assert.strictEqual(Number(a.available_balance), 1000);
  assert.strictEqual(Number(b.available_balance), 1000);
  console.log('ok: with retry, both transactions complete and balances remain consistent');
}

async function assertInsufficientBalanceIsBusinessError(merchantId) {
  const conn = await db.getConnection();
  try {
    await db.execute(
      `INSERT INTO gateway_merchant_balances
         (merchant_id, currency, available_balance, frozen_balance)
       VALUES (?, 'PHP', 1, 0)
       ON DUPLICATE KEY UPDATE available_balance=1, frozen_balance=0`,
      [merchantId]
    );
    await conn.beginTransaction();
    await assert.rejects(
      () => payoutFreeze(conn, {
        merchantId,
        currency: 'PHP',
        totalDeduct: 999,
        refId: 0,
        refNo: 'DEADLOCK_RETRY_TEST',
      }),
      (err) => err?.code === 'INSUFFICIENT_BALANCE'
    );
    await conn.rollback();
    console.log('ok: insufficient balance remains a business error');
  } finally {
    conn.release();
  }
}

async function cleanupTestData() {
  if (cleanupPromise) return cleanupPromise;
  cleanupPromise = (async () => {
    const [[merchant]] = await db.execute(
      'SELECT id FROM gateway_merchants WHERE merchant_code=? LIMIT 1',
      [MERCHANT_CODE]
    );
    if (!merchant?.id) return;
    await db.execute(
      'DELETE FROM gateway_merchant_balances WHERE merchant_id=? AND currency IN (?, ?, ?)',
      [merchant.id, CURRENCY_A, CURRENCY_B, 'PHP']
    );
    await db.execute(
      'DELETE FROM gateway_merchants WHERE id=? AND merchant_code=?',
      [merchant.id, MERCHANT_CODE]
    );
  })();
  try {
    await cleanupPromise;
  } catch (err) {
    cleanupPromise = null;
    console.error(`Cleanup failed; manually delete merchant_code=${MERCHANT_CODE}:`, err.message || err);
    throw err;
  }
}

async function handleSignal(signal) {
  console.warn(`Received ${signal}; attempting test-data cleanup...`);
  try {
    await cleanupTestData();
  } catch (_) {}
  try { await db.end(); } catch (_) {}
  process.exit(signal === 'SIGINT' ? 130 : 143);
}

process.once('SIGINT', () => { handleSignal('SIGINT'); });
process.once('SIGTERM', () => { handleSignal('SIGTERM'); });

async function main() {
  const merchantId = await ensureTestMerchant();
  try {
    await assertDeadlockWithoutRetry(merchantId);
    await assertDeadlockWithRetry(merchantId);
    await assertInsufficientBalanceIsBusinessError(merchantId);
  } finally {
    await cleanupTestData();
  }
}

main()
  .then(async () => {
    await db.end();
  })
  .catch(async (err) => {
    console.error(err);
    await db.end();
    process.exit(1);
  });
