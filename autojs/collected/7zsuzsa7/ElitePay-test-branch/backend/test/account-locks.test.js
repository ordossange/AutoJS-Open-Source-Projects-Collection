'use strict';

/**
 * 回归测试 · P1-⑥ gateway_account_locks 只加不放。
 *
 *   1) 任务转终态(这里用 running → manual)后,该任务名下的锁 released_at 非空
 *   2) 同任务重入:同 task_id + 同类型再次 acquire 不被自己的锁挡住(返回 reentrant);别的任务仍被挡(ALREADY_LOCKED)
 *   3) 过期锁清理:任务已终态 → 释放;任务还在 running → 即使过期也留着(它兼着防重复付款);清理后终态那批 released_at IS NULL 归零
 *
 * 需要本地数据库;临时商户 LOCKTEST、任务号 LK* 用完即删。
 * 对照组:把 taskTransition 里 releaseByTask(...) 那段删掉 → 用例 1 变红。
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

const db = require('../src/config/db');
const accountLock = require('../src/services/accountLock.service');
const { transition } = require('../src/services/taskTransition.service');

const MERCHANT_CODE = 'LOCKTEST';
const REF = (s) => `locktest:${s}`;
let merchantId; const taskIds = [];

async function insertTask(status) {
  const taskNo = 'LK' + crypto.randomBytes(6).toString('hex').toUpperCase();
  const [ins] = await db.execute(
    `INSERT INTO gateway_payout_tasks (task_no, merchant_id, merchant_order_no, payout_account_no, payment_method, amount, currency, fee, status, priority, provider_code, created_at, updated_at, claimed_at)
     VALUES (?,?,?,?,'GCASH',100,'PHP',0,?,100,'gpo',NOW(),NOW(),NOW())`,
    [taskNo, merchantId, taskNo, '09170000003', status]);
  taskIds.push(ins.insertId);
  return ins.insertId;
}
const lockRow = async (ref, taskId) => (await db.execute(`SELECT id, released_at, release_reason FROM gateway_account_locks WHERE account_ref=? AND task_id=? ORDER BY id DESC LIMIT 1`, [ref, taskId]))[0][0];

test.before(async () => {
  await db.execute(`INSERT INTO gateway_merchants (merchant_code, merchant_name, status, currency, api_key, api_secret, payout_enabled)
                    VALUES (?, 'Account Lock Test', 'active', 'PHP', ?, ?, 1) ON DUPLICATE KEY UPDATE status='active'`,
    [MERCHANT_CODE, 'lk_' + crypto.randomBytes(8).toString('hex'), crypto.randomBytes(16).toString('hex')]);
  const [[m]] = await db.execute(`SELECT id FROM gateway_merchants WHERE merchant_code=? LIMIT 1`, [MERCHANT_CODE]);
  merchantId = m.id;
  await db.execute(`DELETE FROM gateway_account_locks WHERE account_ref LIKE 'locktest:%'`);
});
test.after(async () => {
  await db.execute(`DELETE FROM gateway_account_locks WHERE account_ref LIKE 'locktest:%'`);
  if (taskIds.length) {
    await db.execute(`DELETE FROM gateway_task_logs WHERE task_id IN (${taskIds.map(() => '?').join(',')})`, taskIds).catch(() => {});
    await db.execute(`DELETE FROM gateway_payout_tasks WHERE id IN (${taskIds.map(() => '?').join(',')})`, taskIds);
  }
  await db.execute(`DELETE FROM gateway_merchants WHERE id=?`, [merchantId]);
  await db.end();
});

test('任务转终态后,对应锁 released_at 非空', async () => {
  const taskId = await insertTask('running');
  await accountLock.acquire(REF('a'), taskId, 'protocol_processing', 'test');
  assert.equal((await lockRow(REF('a'), taskId)).released_at, null, 'sanity: lock active before transition');
  await transition({ taskId, to: 'manual', from: 'running', message: 'test manual', actorType: 'system' });
  const row = await lockRow(REF('a'), taskId);
  assert.ok(row.released_at, 'lock must be released when the task reaches a terminal state');
  assert.equal(row.release_reason, 'task_manual');
});

test('同任务重入不被自己的锁挡住;别的任务仍被挡', async () => {
  const t1 = await insertTask('running');
  const t2 = await insertTask('running');
  const first = await accountLock.acquire(REF('b'), t1, 'protocol_processing', 'test');
  assert.equal(first.reentrant, false);
  const again = await accountLock.acquire(REF('b'), t1, 'protocol_processing', 'test');
  assert.equal(again.reentrant, true, 'same task + same type must reuse its own lock');
  const [[{ n }]] = await db.execute(`SELECT COUNT(*) n FROM gateway_account_locks WHERE account_ref=? AND released_at IS NULL`, [REF('b')]);
  assert.equal(Number(n), 1, 'reentry must not create a second active lock');
  await assert.rejects(accountLock.acquire(REF('b'), t2, 'protocol_processing', 'test'), (e) => e.code === 'ALREADY_LOCKED');
});

test('过期锁:任务已终态才释放,还在跑的留着', async () => {
  const done = await insertTask('manual');
  const busy = await insertTask('running');
  await db.execute(`INSERT INTO gateway_account_locks (account_ref, task_id, lock_type, locked_by, expires_at) VALUES (?,?,?,?,DATE_SUB(NOW(), INTERVAL 1 HOUR))`, [REF('c-done'), done, 'protocol_processing', 'test']);
  await db.execute(`INSERT INTO gateway_account_locks (account_ref, task_id, lock_type, locked_by, expires_at) VALUES (?,?,?,?,DATE_SUB(NOW(), INTERVAL 1 HOUR))`, [REF('c-busy'), busy, 'protocol_processing', 'test']);
  await db.execute(`INSERT INTO gateway_account_locks (account_ref, task_id, lock_type, locked_by, expires_at) VALUES (?,?,?,?,DATE_SUB(NOW(), INTERVAL 1 HOUR))`, [REF('c-gone'), 999999999, 'protocol_processing', 'test']);
  const r = await accountLock.releaseExpired();
  assert.ok(r.released >= 2 && r.kept >= 1, `expected ≥2 released (terminal + missing task) and ≥1 kept, got ${JSON.stringify(r)}`);
  assert.ok((await lockRow(REF('c-done'), done)).released_at, 'terminal task lock released');
  assert.equal((await lockRow(REF('c-done'), done)).release_reason, 'expired:manual');
  assert.ok((await lockRow(REF('c-gone'), 999999999)).released_at, 'lock of a missing task released');
  assert.equal((await lockRow(REF('c-busy'), busy)).released_at, null, 'running task lock must be KEPT even though expired');
  const [[{ n }]] = await db.execute(`SELECT COUNT(*) n FROM gateway_account_locks WHERE account_ref IN (?,?) AND released_at IS NULL`, [REF('c-done'), REF('c-gone')]);
  assert.equal(Number(n), 0, 'unreleased count for terminal locks back to 0');
});

test('同一轮作业里两个自愈步骤都会跑:幽灵单解绑 + 过期锁清理', async () => {
  // 合并 #12 时这两步在同一个函数里冲突过,任何"二选一"的解法都会让另一半静默消失,
  // 而两边都不报错 —— 所以在这里同时断言两个结果。
  const { releaseHeldTasks } = require('../src/jobs/releaseHeldPayoutTasks');
  const [[acct]] = await db.execute(`SELECT id FROM gpo_protocol_accounts ORDER BY id LIMIT 1`);
  const accountId = acct ? acct.id : 1;

  // ① 幽灵单:pending 且还挂着账号、很久没动 → 应被解绑
  const ghostNo = 'LK' + crypto.randomBytes(6).toString('hex').toUpperCase();
  const [g] = await db.execute(
    `INSERT INTO gateway_payout_tasks (task_no, merchant_id, merchant_order_no, payout_account_no, payment_method, amount, currency, fee, status, priority, provider_code, protocol_account_id, created_at, updated_at)
     VALUES (?,?,?,?,'GCASH',100,'PHP',0,'pending',100,'gpo',?, NOW(), DATE_SUB(NOW(), INTERVAL 60 MINUTE))`,
    [ghostNo, merchantId, ghostNo, '09170000005', accountId]);
  taskIds.push(g.insertId);

  // ② 已终态任务的过期锁 → 应被释放
  const doneId = await insertTask('manual');
  await db.execute(
    `INSERT INTO gateway_account_locks (account_ref, task_id, lock_type, locked_by, expires_at)
     VALUES (?,?,?,?,DATE_SUB(NOW(), INTERVAL 1 HOUR))`, [REF('sweep'), doneId, 'protocol_processing', 'test']);

  await releaseHeldTasks();

  const [[ghost]] = await db.execute(`SELECT protocol_account_id FROM gateway_payout_tasks WHERE id=?`, [g.insertId]);
  assert.equal(ghost.protocol_account_id, null, 'ghost self-heal must still run after the merge');
  assert.ok((await lockRow(REF('sweep'), doneId)).released_at, 'expired-lock cleanup must still run after the merge');
});

test('认不出的 lock_type:保守留着并告警,不能默认释放', async () => {
  // 陌生类型两个 LEFT JOIN 都落空 → status=null。原来这会被当成"任务已不存在"直接放锁,
  // 日志还写成 expired:task_missing。锁兼着防重复付款,方向必须是"不认识就留着"。
  const taskId = await insertTask('manual');            // 任务本身是终态,唯一变量就是 lock_type
  await db.execute(
    `INSERT INTO gateway_account_locks (account_ref, task_id, lock_type, locked_by, expires_at)
     VALUES (?,?,?,?,DATE_SUB(NOW(), INTERVAL 1 HOUR))`, [REF('unknown'), taskId, 'manual_waiting', 'test']);

  const r = await accountLock.releaseExpired();
  assert.ok(r.unknown >= 1, `unknown lock types must be counted, got ${JSON.stringify(r)}`);
  const row = await lockRow(REF('unknown'), taskId);
  assert.equal(row.released_at, null, 'an unrecognised lock_type must NOT be auto-released');
});

test('卡死任务转 manual 与放锁在同一个事务里', async () => {
  // 只更新状态、放锁失败,会留下"任务已终态、锁还在"——而这个锁会挡住该收款人后续的正常出款。
  const src = require('node:fs').readFileSync(require('node:path').join(__dirname, '..', 'src', 'jobs', 'releaseHeldPayoutTasks.js'), 'utf8');
  const stale = src.slice(src.indexOf('const staleIds'), src.indexOf('// Release the devices'));
  assert.match(stale, /beginTransaction/, 'the stale reset must open a transaction');
  assert.match(stale, /releaseByTask\(id, 'task_manual:stale_reset', conn\)/, 'the lock release must use that same connection');
  assert.match(stale, /rollback/);
  assert.ok(!/releaseByTask\([^)]*\)\.catch\(/.test(stale), 'a failed release must not be swallowed — it has to roll the status update back');
});
