'use strict';

/**
 * 回归测试 · P2-⑨ 底层订单快照的时效性。
 *
 *   1) GET /admin/gpo-orders/accounts 必须返回每个账号的 last_synced_at 和 synced_age_minutes
 *      —— 界面据此显示"这个数字是多久以前的"(这张表是判断钱有没有出去的依据)
 *   2) pickStaleActiveAccounts:快照过期 + 近期有出款活动的账号才会被主动刷新;
 *      快照新鲜的不选、近期没出款的不选;最多 RELOGIN_MAX 个,最旧优先
 *
 * 需要本地数据库;临时数据 gpo_code / order_no 以 FRESHTEST 开头,用完即删。
 * 对照组:① 把 /accounts 查询里的 MAX(o.synced_at) 去掉 → 用例 1 变红
 *         ② 把 pickStaleActiveAccounts 的 HAVING 过期条件去掉 → 用例 2(新鲜账号不该被选)变红
 */

require('dotenv').config();
require('./helpers/testDb').claimSync(__filename);   // 每个测试文件一个独立库(见 helpers/testDb.js)
const test = require('node:test');
const assert = require('node:assert/strict');
const http = require('node:http');
const crypto = require('node:crypto');
const jwt = require('jsonwebtoken');

const DB_HOST = process.env.DB_HOST || '127.0.0.1';
if (!['localhost', '127.0.0.1', '::1'].includes(DB_HOST) && process.env.ALLOW_DESTRUCTIVE_DB_TEST !== '1') {
  throw new Error(`Refusing to run against non-local DB host ${DB_HOST}`);
}
process.env.PERMISSIONS_ENFORCE = 'off';   // 本用例测的是数据,不是权限

const pool = require('../src/config/db');
const syncJob = require('../src/jobs/syncGpoAccountOrders');
const app = require('../src/app');

const SECRET = process.env.JWT_SECRET_ADMIN || process.env.JWT_SECRET;
let server, base, token, merchantId;
const acct = {};

async function mkAccount(name) {
  const [r] = await pool.execute(
    `INSERT INTO gpo_protocol_accounts (mobile_no, gpo_code, gpo_region, status, payout_enabled, channel, mpin_enc, mpin_iv, mpin_tag, last_real_balance, min_balance)
     VALUES (?, ?, 'FRESHTEST_REGION', 'active', 1, 'gpo', 'x', 'y', 'z', 1000, 0)`,
    ['0900000' + Math.floor(1000 + Math.random() * 8999), `FRESHTEST_${name}`]);
  acct[name] = r.insertId;
  await pool.execute(
    `INSERT INTO cloud_phone_bindings (provider, cloud_phone_id, protocol_account_id, status, gpo_device_id)
     VALUES ('test', ?, ?, 'active', 'dev-freshtest')`, [`FRESHTEST_${name}_${crypto.randomBytes(4).toString('hex')}`, r.insertId]);
  return r.insertId;
}
const mkOrder = (accountId, syncedAgoMin) => pool.execute(
  `INSERT INTO gpo_account_orders (protocol_account_id, order_no, amount, status, order_at, synced_at)
   VALUES (?, ?, 100, 'Completed', NOW(), DATE_SUB(NOW(), INTERVAL ? MINUTE))`,
  [accountId, 'FRESHTEST-' + crypto.randomBytes(5).toString('hex'), syncedAgoMin]);
const mkTask = (accountId, updatedAgoMin) => pool.execute(
  `INSERT INTO gateway_payout_tasks (task_no, merchant_id, merchant_order_no, payout_account_no, payment_method, amount, currency, fee, status, priority, provider_code, protocol_account_id, created_at, updated_at)
   VALUES (?,?,?,?,'GCASH',100,'PHP',0,'success',100,'gpo',?, NOW(), DATE_SUB(NOW(), INTERVAL ? MINUTE))`,
  ['FT' + crypto.randomBytes(6).toString('hex').toUpperCase(), merchantId, 'FT' + crypto.randomBytes(6).toString('hex'), '09170000004', accountId, updatedAgoMin]);

async function cleanup() {
  await pool.execute(`DELETE FROM gpo_account_orders WHERE order_no LIKE 'FRESHTEST-%'`);
  if (merchantId) await pool.execute(`DELETE FROM gateway_payout_tasks WHERE merchant_id = ?`, [merchantId]).catch(() => {});
  await pool.execute(`DELETE FROM cloud_phone_bindings WHERE cloud_phone_id LIKE 'FRESHTEST_%'`);
  await pool.execute(`DELETE FROM gpo_protocol_accounts WHERE gpo_code LIKE 'FRESHTEST_%'`);
}

test.before(async () => {
  await pool.execute(`INSERT INTO gateway_merchants (merchant_code, merchant_name, status, currency, api_key, api_secret, payout_enabled)
                      VALUES ('FRESHTEST', 'Freshness Test', 'active', 'PHP', ?, ?, 1) ON DUPLICATE KEY UPDATE status='active'`,
    ['ft_' + crypto.randomBytes(8).toString('hex'), crypto.randomBytes(16).toString('hex')]);
  const [[m]] = await pool.execute(`SELECT id FROM gateway_merchants WHERE merchant_code='FRESHTEST' LIMIT 1`);
  merchantId = m.id;
  await cleanup();

  await mkAccount('STALE');  await mkOrder(acct.STALE, 90);  await mkTask(acct.STALE, 10);    // 过期 + 活跃 → 该选
  await mkAccount('FRESH');  await mkOrder(acct.FRESH, 2);   await mkTask(acct.FRESH, 10);    // 新鲜 → 不选
  await mkAccount('IDLE');   await mkOrder(acct.IDLE, 300);  await mkTask(acct.IDLE, 600);    // 过期但近期没出款 → 不选

  token = jwt.sign({ type: 'admin', id: 1, username: 'freshtest', role: 'admin' }, SECRET, { expiresIn: '10m' });
  server = await new Promise((res) => { const s = http.createServer(app).listen(0, '127.0.0.1', () => res(s)); });
  base = `http://127.0.0.1:${server.address().port}`;
});
test.after(async () => {
  if (server) await new Promise((r) => server.close(() => r()));
  await cleanup();
  if (merchantId) await pool.execute(`DELETE FROM gateway_merchants WHERE id = ?`, [merchantId]);
  await pool.end();
});

test('/admin/gpo-orders/accounts 返回每个账号的快照时间与新旧程度', async () => {
  const r = await fetch(`${base}/api/admin/gpo-orders/accounts`, { headers: { authorization: `Bearer ${token}` } });
  assert.equal(r.status, 200);
  const rows = (await r.json()).data;
  const stale = rows.find((x) => Number(x.id) === acct.STALE);
  const fresh = rows.find((x) => Number(x.id) === acct.FRESH);
  assert.ok(stale && fresh, 'both test accounts present');
  assert.ok(stale.last_synced_at, 'last_synced_at must be returned so the UI can show how old the data is');
  assert.ok(Number(stale.synced_age_minutes) >= 85, `stale account age should be ~90min, got ${stale.synced_age_minutes}`);
  assert.ok(Number(fresh.synced_age_minutes) <= 5, `fresh account age should be ~2min, got ${fresh.synced_age_minutes}`);
});

test('主动刷新只挑"快照过期 + 近期在出款"的账号', async () => {
  const picked = (await syncJob.pickStaleActiveAccounts()).map((a) => Number(a.id));
  assert.ok(picked.includes(acct.STALE), 'stale + recently active account must be refreshed');
  assert.ok(!picked.includes(acct.FRESH), 'fresh snapshot must not trigger a re-login');
  assert.ok(!picked.includes(acct.IDLE), 'account with no recent payouts must not trigger a re-login');
});

test('限量:每轮最多 RELOGIN_MAX 个;设 0 关掉这轮', async () => {
  assert.equal((await syncJob.pickStaleActiveAccounts(0)).length, 0, 'limit 0 disables the extra pass');
  assert.ok((await syncJob.pickStaleActiveAccounts(1)).length <= 1);
  assert.equal(syncJob.RELOGIN_MAX, 5);
});
