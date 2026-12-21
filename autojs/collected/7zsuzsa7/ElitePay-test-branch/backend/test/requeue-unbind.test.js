'use strict';

/**
 * 回归测试 · Bug ②:任务转回 pending 必须清掉 protocol_account_id / cloud_phone_binding_id,
 * 否则派单器(只认 protocol_account_id IS NULL)永远看不见它——没有报错、没有日志,订单从队列里消失。
 *
 *   1) taskTransition manual → pending 后两个绑定列都是 NULL
 *   2) 转回 pending 的任务能被派单器那条候选 SQL 选中
 *   3) 自愈:pending 且绑定超过 N 分钟没动的幽灵单,releaseHeldPayoutTasks 会清掉绑定
 *
 * 需要本地数据库。对照组:把 taskTransition 里 protocol_account_id=NULL 那一行删掉,1)、2) 必须变红。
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
const { transition } = require('../src/services/taskTransition.service');
const { unbindGhostPendingTasks, GHOST_PENDING_MIN } = require('../src/jobs/releaseHeldPayoutTasks');

const MERCHANT_CODE = 'REQUEUE_UNBIND_TEST';
let merchantId; let accountId;
const createdTaskIds = [];

// 与 jobs/payoutDispatchQueue.js sweep() 的候选条件保持一致:这就是"派单器看不看得见"的定义
const DISPATCH_CANDIDATE_SQL = `SELECT id FROM gateway_payout_tasks
  WHERE status='pending' AND provider_code='gpo' AND protocol_account_id IS NULL AND id=?`;

async function setup() {
  await db.execute(
    `INSERT INTO gateway_merchants (merchant_code, merchant_name, status, currency, api_key, api_secret, payout_enabled)
     VALUES (?, 'Requeue Unbind Test', 'active', 'PHP', ?, ?, 1)
     ON DUPLICATE KEY UPDATE status='active'`,
    [MERCHANT_CODE, 'rq_' + crypto.randomBytes(8).toString('hex'), crypto.randomBytes(16).toString('hex')]
  );
  const [[m]] = await db.execute('SELECT id FROM gateway_merchants WHERE merchant_code=? LIMIT 1', [MERCHANT_CODE]);
  merchantId = m.id;
  // 用一个真实存在的协议账号 id(有外键时必须),没有就用任意数字
  const [[acc]] = await db.execute('SELECT id FROM gpo_protocol_accounts ORDER BY id LIMIT 1');
  accountId = acc ? acc.id : 1;
}

async function insertTask({ status, protocolAccountId, bindingId = 77, updatedAgoMin = 0 }) {
  const taskNo = 'RQ' + crypto.randomBytes(6).toString('hex').toUpperCase();
  const [ins] = await db.execute(
    `INSERT INTO gateway_payout_tasks
       (task_no, merchant_id, merchant_order_no, payout_account_no, payment_method, amount, currency, fee,
        status, priority, provider_code, protocol_account_id, cloud_phone_binding_id, created_at, updated_at)
     VALUES (?,?,?,?,'GCASH',100,'PHP',0,?,100,'gpo',?,?, NOW(), DATE_SUB(NOW(), INTERVAL ? MINUTE))`,
    [taskNo, merchantId, taskNo, '09170000002', status, protocolAccountId, bindingId, updatedAgoMin]
  );
  createdTaskIds.push(ins.insertId);
  return ins.insertId;
}

async function bindings(taskId) {
  const [[row]] = await db.execute('SELECT status, protocol_account_id, cloud_phone_binding_id FROM gateway_payout_tasks WHERE id=?', [taskId]);
  return row;
}

async function teardown() {
  if (createdTaskIds.length) {
    await db.query('DELETE FROM gateway_task_logs WHERE task_id IN (?)', [createdTaskIds]).catch(() => {});
    await db.query('DELETE FROM gateway_payout_tasks WHERE id IN (?)', [createdTaskIds]);
  }
  if (merchantId) await db.execute('DELETE FROM gateway_merchants WHERE id=?', [merchantId]);
  await db.end().catch(() => {});
}

// 文件级 setup/teardown:两个用例共用一个连接池,最后统一关(用例内各自 db.end 会让第二个用例拿到 'Pool is closed')
test.before(setup);
test.after(teardown);

test('requeue: manual → pending 后 protocol_account_id / cloud_phone_binding_id 必须为 NULL,且派单器能选中', async () => {

  // 1) 单元:状态机清绑定
  const id = await insertTask({ status: 'manual', protocolAccountId: accountId });
  assert.equal((await bindings(id)).protocol_account_id, accountId, 'precondition: task is bound');

  await transition({ taskId: id, from: 'manual', to: 'pending', message: null, remark: 'test requeue', actorType: 'admin', actorId: null });

  const after = await bindings(id);
  assert.equal(after.status, 'pending');
  assert.equal(after.protocol_account_id, null, 'protocol_account_id must be cleared on requeue');
  assert.equal(after.cloud_phone_binding_id, null, 'cloud_phone_binding_id must be cleared on requeue');

  // 2) 集成:派单器的候选 SQL 必须能查到它
  const [rows] = await db.execute(DISPATCH_CANDIDATE_SQL, [id]);
  assert.equal(rows.length, 1, 'requeued task must be visible to the dispatcher candidate query');
});

test('self-heal: pending 且绑定超过 N 分钟的幽灵单被清除绑定;新绑定的不动', async () => {

  const ghost = await insertTask({ status: 'pending', protocolAccountId: accountId, updatedAgoMin: GHOST_PENDING_MIN + 1 });
  const fresh = await insertTask({ status: 'pending', protocolAccountId: accountId, updatedAgoMin: 0 });

  const n = await unbindGhostPendingTasks();
  assert.ok(n >= 1, 'at least the ghost task should be unbound');

  const g = await bindings(ghost);
  assert.equal(g.protocol_account_id, null, 'ghost task binding cleared');
  assert.equal(g.cloud_phone_binding_id, null, 'ghost task cloud binding cleared');
  const [visible] = await db.execute(DISPATCH_CANDIDATE_SQL, [ghost]);
  assert.equal(visible.length, 1, 'ghost task is now visible to the dispatcher');

  const f = await bindings(fresh);
  assert.equal(f.protocol_account_id, accountId, 'freshly assigned task must NOT be touched');
});
