'use strict';

/**
 * 回归测试 · T5-a 全部账号熔断时,新单必须落 pending(等 5 分钟),不能推给人工。
 *
 * routingEngine 里那条 "usable" 计数**故意不加熔断过滤**,和另外四处选账号的查询不一样。
 * 它回答的是"是不是根本没有可用账号(配置问题)",不是"现在有没有账号能马上接单"。
 * 这个测试就是把这个区别锁住:下一个读代码的人"顺手补齐"那条过滤时,这里会红。
 *
 *   1) 唯一可用账号处于熔断中 → dispatchGpo 返回 'pending',任务状态仍是 pending
 *   2) 真的没有可用账号(payout_enabled=0)→ 返回 'manual'(证明这条计数确实是决策依据)
 *
 * 需要本地数据库;临时数据 T5A* 用完即删。
 * 对照组:给那条 usable 计数加上 breaker 过滤 → 用例 1 变红(变成 manual)。
 */

require('dotenv').config();
require('./helpers/testDb').claimSync(__filename);   // 每个测试文件一个独立库(见 helpers/testDb.js)
const test = require('node:test');
const assert = require('node:assert/strict');
const crypto = require('node:crypto');

const DB_HOST = process.env.DB_HOST || '127.0.0.1';
if (!['localhost', '127.0.0.1', '::1'].includes(DB_HOST) && process.env.ALLOW_DESTRUCTIVE_DB_TEST !== '1') {
  throw new Error(`Refusing to run against non-local DB host ${DB_HOST}`);
}

const pool = require('../src/config/db');
const { dispatchGpo } = require('../src/services/routingEngine.service');

const REGION = 'T5A_REGION';
let merchantId, accountId, taskId, taskNo, receiverNo;

// 账号必须落在"当前马尼拉班次"内,否则会被班次过滤挡掉(与熔断无关)
function shiftNow() {
  const mnl = new Date(Date.now() + 8 * 3600e3);
  const h = mnl.getUTCHours();
  const shift = h < 8 ? '0-8' : h < 16 ? '8-16' : '16-24';
  const other = shift === '0-8' ? '8-16' : '0-8';
  return { shifts: [shift, other].sort().join(','), days: '1,2,3,4,5,6,7' };
}

test.before(async () => {
  await pool.execute(`DELETE FROM gpo_protocol_accounts WHERE gpo_code LIKE 'T5A%'`);
  await pool.execute(`INSERT INTO gateway_merchants (merchant_code, merchant_name, status, currency, api_key, api_secret, payout_enabled)
                      VALUES ('T5ATEST','Breaker Capacity Test','active','PHP',?,?,1) ON DUPLICATE KEY UPDATE status='active'`,
    ['t5a_' + crypto.randomBytes(6).toString('hex'), crypto.randomBytes(16).toString('hex')]);
  const [[m]] = await pool.execute(`SELECT id FROM gateway_merchants WHERE merchant_code='T5ATEST' LIMIT 1`);
  merchantId = m.id;

  const { shifts, days } = shiftNow();
  const [a] = await pool.execute(
    `INSERT INTO gpo_protocol_accounts (mobile_no, gpo_code, gpo_region, status, payout_enabled, channel,
       last_real_balance, min_balance, work_shifts, work_days, breaker_failures, breaker_open_until, breaker_reason)
     VALUES (?, 'T5A_ONLY', ?, 'active', 1, 'gpo', 100000, 0, ?, ?, 3, DATE_ADD(NOW(), INTERVAL 5 MINUTE), 'timeout test')`,
    ['0911000' + Math.floor(1000 + Math.random() * 8999), REGION, shifts, days]);
  accountId = a.insertId;

  receiverNo = '0917' + Math.floor(1000000 + Math.random() * 8999999);
  taskNo = 'T5A' + crypto.randomBytes(5).toString('hex').toUpperCase();
  const [t] = await pool.execute(
    `INSERT INTO gateway_payout_tasks (task_no, merchant_id, merchant_order_no, payout_account_no, payment_method,
       amount, currency, fee, status, priority, provider_code, created_at, updated_at)
     VALUES (?,?,?,?,'GCASH',100,'PHP',0,'pending',100,'gpo',NOW(),NOW())`,
    [taskNo, merchantId, taskNo, receiverNo]);
  taskId = t.insertId;
});

test.after(async () => {
  await pool.execute(`DELETE FROM gateway_task_logs WHERE task_id = ?`, [taskId]).catch(() => {});
  await pool.execute(`DELETE FROM gateway_payout_tasks WHERE id = ?`, [taskId]);
  await pool.execute(`DELETE FROM gateway_receiver_accounts WHERE account_no = ?`, [receiverNo]).catch(() => {});
  await pool.execute(`DELETE FROM gpo_protocol_accounts WHERE gpo_code LIKE 'T5A%'`);
  await pool.execute(`DELETE FROM gateway_merchants WHERE id = ?`, [merchantId]);
  await pool.end();
});

test('唯一可用账号熔断中 → 落 pending 等它恢复,不推人工', async () => {
  const [[before]] = await pool.execute(`SELECT status FROM gateway_payout_tasks WHERE id=?`, [taskId]);
  assert.equal(before.status, 'pending');

  const result = await dispatchGpo(pool, taskId, taskNo);
  assert.equal(result, 'pending', 'a 5-minute breaker must not flip in-flight orders to manual');

  const [[after]] = await pool.execute(`SELECT status, protocol_account_id FROM gateway_payout_tasks WHERE id=?`, [taskId]);
  assert.equal(after.status, 'pending');
  assert.equal(after.protocol_account_id, null, 'no account may be assigned while it is breaker-open');
});

test('真的没有可用账号时仍然落 manual(说明这条计数确实是决策依据)', async () => {
  await pool.execute(`UPDATE gpo_protocol_accounts SET payout_enabled = 0, breaker_open_until = NULL WHERE id = ?`, [accountId]);
  await pool.execute(`UPDATE gateway_payout_tasks SET status='pending', protocol_account_id=NULL WHERE id=?`, [taskId]);
  const result = await dispatchGpo(pool, taskId, taskNo);
  assert.equal(result, 'manual', 'genuinely no usable account is a config problem — that one does belong to a human');
});
