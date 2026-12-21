'use strict';

/**
 * Account-level exclusive locks.
 *
 * Prevents concurrent protocol execution and manual processing on the same
 * receiver account at the same time.
 *
 * Rules:
 *   - Only ONE active lock per account_ref at any time.
 *   - Active lock = released_at IS NULL AND (expires_at IS NULL OR expires_at > NOW())
 *   - Locks have a default TTL; expired locks are ignored (auto-released conceptually).
 *   - All operations are atomic (SELECT FOR UPDATE inside transaction).
 */

const pool = require('../config/db');
const { withDeadlockRetry } = require('../utils/dbRetry');

const DEFAULT_TTL_MINUTES = 30;

class LockError extends Error {
  constructor(code, message) {
    super(message);
    this.name = 'LockError';
    this.code = code;
  }
}

/**
 * Acquire an exclusive lock for an account.
 * Throws LockError('ALREADY_LOCKED') if an active lock exists for this account.
 *
 * @param {string} accountRef   receiver mobile / account number
 * @param {number} taskId
 * @param {string} [lockType]   'protocol_processing' | 'manual_waiting' | 'manual_processing'
 * @param {string} [lockedBy]   actor identifier for audit
 * @param {number} [ttlMinutes] lock lifetime in minutes
 */
async function acquireOnce(accountRef, taskId, lockType, lockedBy, ttlMinutes) {
  const conn = await pool.getConnection();
  try {
    await conn.beginTransaction();

    const [[existing]] = await conn.execute(
      `SELECT id, task_id, lock_type, expires_at
       FROM gateway_account_locks
       WHERE account_ref = ?
         AND released_at IS NULL
         AND (expires_at IS NULL OR expires_at > NOW())
       LIMIT 1 FOR UPDATE`,
      [accountRef]
    );

    // 同一任务、同一类型的重入:直接复用现有锁,不能被自己的旧锁挡住
    // (任务 requeue 后再次认领、或 worker 重试同一笔,都会走到这里)。
    if (existing && String(existing.task_id) === String(taskId) && existing.lock_type === lockType) {
      await conn.rollback();
      return { id: existing.id, reentrant: true };
    }
    if (existing) {
      await conn.rollback();
      throw new LockError('ALREADY_LOCKED',
        `Account ${accountRef} is locked (task ${existing.task_id}, type ${existing.lock_type}, expires ${existing.expires_at})`
      );
    }

    const expiresAt = new Date(Date.now() + ttlMinutes * 60 * 1000);
    await conn.execute(
      `INSERT INTO gateway_account_locks (account_ref, task_id, lock_type, locked_by, expires_at)
       VALUES (?, ?, ?, ?, ?)`,
      [accountRef, taskId, lockType, lockedBy, expiresAt]
    );

    await conn.commit();
    return { reentrant: false };
  } catch (err) {
    try { await conn.rollback(); } catch (_) {}
    throw err;
  } finally {
    conn.release();
  }
}

/**
 * Acquire an exclusive account lock. The FOR UPDATE transaction can deadlock
 * against concurrent writers of the same rows, so retry on deadlock; a genuine
 * ALREADY_LOCKED LockError is not retriable and propagates immediately.
 */
async function acquire(accountRef, taskId, lockType = 'protocol_processing', lockedBy = 'system', ttlMinutes = DEFAULT_TTL_MINUTES) {
  return withDeadlockRetry(`accountLock.acquire ${accountRef}`,
    () => acquireOnce(accountRef, taskId, lockType, lockedBy, ttlMinutes));
}

/**
 * Release an active lock for an account/task pair.
 * Safe to call even if the lock was already released (no-op).
 */
async function release(accountRef, taskId, reason = 'released') {
  await withDeadlockRetry(`accountLock.release ${accountRef}`, () => pool.execute(
    `UPDATE gateway_account_locks
     SET released_at = NOW(), release_reason = ?
     WHERE account_ref = ? AND task_id = ? AND released_at IS NULL`,
    [reason, accountRef, taskId]
  ));
}

/**
 * Check whether an account has an active lock.
 * Returns the lock row or null.
 */
async function check(accountRef) {
  const [[lock]] = await pool.execute(
    `SELECT id, task_id, lock_type, locked_at, expires_at
     FROM gateway_account_locks
     WHERE account_ref = ?
       AND released_at IS NULL
       AND (expires_at IS NULL OR expires_at > NOW())
     LIMIT 1`,
    [accountRef]
  );
  return lock || null;
}

// 代付任务的锁类型(task_id = gateway_payout_tasks.id);deposit_processing 的 task_id 是代收订单 id
const PAYOUT_LOCK_TYPES = ['protocol_processing', 'maya_processing'];
// 会话建立锁(gpoProtocol._coordinatedLogin):task_id 只是一次登录尝试的持有者标识,
// 背后没有任务也没有钱 —— 它挡的是「同一账号并发登录互相踢掉」。持有者进程死了就该放,
// 所以它是唯一可以到期即释放的类型,不适用 releaseExpired 那条保守规则。
const SESSION_LOCK_TYPES = ['gpo_session_login'];
const PAYOUT_TERMINAL = ['success', 'failed', 'cancelled', 'manual'];
const DEPOSIT_TERMINAL = ['success', 'failed', 'cancelled', 'expired'];

/**
 * 释放某个代付任务名下所有未释放的锁(任务进终态时由 taskTransition 调用;可传事务连接)。
 */
async function releaseByTask(taskId, reason, conn = pool) {
  const [r] = await conn.execute(
    `UPDATE gateway_account_locks
        SET released_at = NOW(), release_reason = ?
      WHERE task_id = ? AND lock_type IN (${PAYOUT_LOCK_TYPES.map(() => '?').join(',')}) AND released_at IS NULL`,
    [String(reason || 'task_terminal').slice(0, 200), taskId, ...PAYOUT_LOCK_TYPES]
  );
  return r.affectedRows;
}

/**
 * 清理过期锁——**不是到期就删**:先看那笔任务/订单是不是已经终态,是才释放;
 * 还在跑的(pending/running/submitted)即使过期也留着并告警,因为这条锁现在还兼着防重复付款。
 * 为什么:2026-09-05 线上 15 条未释放锁(最老 08-27),其中一条正是靠"没清"才拦下一笔重复付款。
 */
async function releaseExpired({ limit = 200 } = {}) {
  const [rows] = await pool.execute(
    `SELECT l.id, l.account_ref, l.task_id, l.lock_type, l.expires_at,
            pt.status AS payout_status, po.status AS deposit_status
       FROM gateway_account_locks l
       LEFT JOIN gateway_payout_tasks  pt ON pt.id = l.task_id AND l.lock_type IN (${PAYOUT_LOCK_TYPES.map(() => '?').join(',')})
       LEFT JOIN gateway_payment_orders po ON po.id = l.task_id AND l.lock_type = 'deposit_processing'
      WHERE l.released_at IS NULL AND l.expires_at IS NOT NULL AND l.expires_at < NOW()
      ORDER BY l.expires_at
      LIMIT ${Number(limit) || 200}`,
    PAYOUT_LOCK_TYPES
  );
  let released = 0, kept = 0, unknown = 0;
  for (const l of rows) {
    const isPayout = PAYOUT_LOCK_TYPES.includes(l.lock_type);
    const isDeposit = l.lock_type === 'deposit_processing';
    if (SESSION_LOCK_TYPES.includes(l.lock_type)) {
      const [r] = await pool.execute(
        `UPDATE gateway_account_locks SET released_at = NOW(), release_reason = 'expired:session_login' WHERE id = ? AND released_at IS NULL`,
        [l.id]
      );
      if (r.affectedRows) released += 1;
      continue;
    }
    // 认不出的类型必须保守留着,不能默认释放。
    // 原来的写法里,陌生类型两个 LEFT JOIN 都落空 → status=null → 被当成"任务已不存在"→ 无条件放锁,
    // 日志还写成 expired:task_missing。而建表迁移的 COMMENT 里就列着 manual_waiting / manual_processing
    // 这两种目前没人 acquire 的类型 —— 一个兼着防重复付款的锁,遇到不认识的类型应该留着并告警。
    if (!isPayout && !isDeposit) {
      unknown += 1;
      kept += 1;
      console.warn(`[accountLock] lock#${l.id} ${l.account_ref} has unknown lock_type '${l.lock_type}' (task ${l.task_id}) — refusing to auto-release`);
      continue;
    }
    const status = isPayout ? l.payout_status : l.deposit_status;
    const terminal = status == null                                  // 任务/订单已不存在
      || (isPayout ? PAYOUT_TERMINAL : DEPOSIT_TERMINAL).includes(String(status));
    if (!terminal) {
      kept += 1;
      console.warn(`[accountLock] lock#${l.id} ${l.account_ref} (${l.lock_type} task ${l.task_id}) expired at ${l.expires_at} but task still '${status}' — keeping (guards against double payout)`);
      continue;
    }
    const [r] = await pool.execute(
      `UPDATE gateway_account_locks SET released_at = NOW(), release_reason = ? WHERE id = ? AND released_at IS NULL`,
      [`expired:${status == null ? 'task_missing' : status}`, l.id]
    );
    if (r.affectedRows) {
      released += 1;
      console.log(`[accountLock] released expired lock#${l.id} ${l.account_ref} (${l.lock_type} task ${l.task_id}, task status ${status ?? 'missing'})`);
    }
  }
  return { released, kept, unknown, scanned: rows.length };
}

module.exports = { acquire, release, releaseByTask, releaseExpired, check, LockError, PAYOUT_LOCK_TYPES, SESSION_LOCK_TYPES };
