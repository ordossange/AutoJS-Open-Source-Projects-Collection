'use strict';

/**
 * Unified task state machine.
 *
 * ALL status changes — worker, admin, protocol — MUST go through transition().
 * Direct UPDATE gateway_payout_tasks SET status=? is prohibited for state transitions.
 *
 * State machine:
 *   pending   → running | manual | cancelled
 *   running   → success | failed | manual | cancelled | pending(仅 T25-a 的锁重试,见下)
 *   submitted → success | failed | manual
 *   manual    → pending (requeue) | success | cancelled
 *   failed    → pending (requeue) | cancelled
 *   success, cancelled  (terminal — no outgoing transitions)
 *
 * Each transition:
 *   1. Validates the transition is allowed
 *   2. Checks current status matches `from` (if given)
 *   3. Checks lock_version (optimistic locking, if given)
 *   4. For → success: calls finalizeSuccess (balance deduction, commissions)
 *   5. For → failed/cancelled: unfreezes merchant balance
 *   6. For terminal states: releases assigned device
 *   7. Increments lock_version atomically
 *   8. Writes audit log
 *   9. After commit: fires merchant callback (non-blocking)
 */

const pool = require('../config/db');
const { finalizeSuccess, notifyPayoutResult } = require('./taskFinalization.service');
const { writeTaskLog } = require('./taskLogService');
const { withDeadlockRetry } = require('../utils/dbRetry');
const telegramNotify = require('./telegramNotify.service');

// ── State machine ─────────────────────────────────────────────────────────────

// running → pending 是 T25-a 新开的一条边,**它是这张表里唯一一条"退回去重做"的边**,
// 所以它比别的边多一道守卫(见下面的 assertRequeueIsSafe):
//   只有"从来没向 GPO 提交过"的任务才允许走。判据是 provider_order_id 为空 ——
//   一旦有了上游单号,这笔单在 GPO 侧就存在,退回 pending 再跑一次就是**重复付款**。
// 守卫写在状态机里而不是调用点:调用点会越来越多,而这条边的安全性不该取决于每个调用者都记得检查。
const ALLOWED = new Map([
  ['pending',   new Set(['running', 'manual', 'cancelled'])],
  ['running',   new Set(['success', 'failed', 'manual', 'cancelled', 'pending'])],
  ['submitted', new Set(['success', 'failed', 'manual'])],
  ['manual',    new Set(['pending', 'running', 'success', 'cancelled'])],
  ['failed',    new Set(['pending', 'cancelled'])],
]);

// running → pending 允许的理由清单。加新值之前先回答:走到这一步时,GPO 侧可能已经有这笔单吗?
// 能回答"绝对没有"才可以加。"大概率没有"不行 —— 那是拿商户的钱赌。
const REQUEUE_FROM_RUNNING_REASONS = new Set([
  // 收款人级互斥锁被别人占着。这一步在任何 GPO 调用**之前**,provider_order_id 必为空。
  'account_lock',
  // 上游(GPO)自己说它暂时不可用(100105 / 登录阶段超时)。**只在提交出款之前**才用这个原因:
  // 那时连登录都没成功,GPO 侧不可能有这笔单 —— 比 account_lock 还要早一步,同样满足
  // "provider_order_id 必为空"这个判据(2026-09-07 那三笔实测全是 NULL)。
  // 提交之后的任何失败都不许用它,那时可能已经有在途订单。
  // 判据不靠调用点自觉:下面 provider_order_id 不为空一律拒绝退回。
  'upstream_unavailable',
]);

function isTerminal(status) {
  return status === 'success' || status === 'failed' || status === 'cancelled';
}

// ── Error type ────────────────────────────────────────────────────────────────

class TransitionError extends Error {
  constructor(code, message) {
    super(message);
    this.name = 'TransitionError';
    this.code = code;
  }
}

// ── Internal helpers ──────────────────────────────────────────────────────────

async function unfreezeBalance(conn, task, remark) {
  if (!task.merchant_id) return;
  const totalDeduct = Number(task.amount || 0) + Number(task.fee || 0);
  if (totalDeduct <= 0) return;

  const [[balRow]] = await conn.execute(
    `SELECT frozen_balance, available_balance, currency
     FROM gateway_merchant_balances WHERE merchant_id=? FOR UPDATE`,
    [task.merchant_id]
  );
  if (!balRow) return;

  const toRelease = Math.min(Number(balRow.frozen_balance), totalDeduct);
  if (toRelease <= 0) return;

  await conn.execute(
    `UPDATE gateway_merchant_balances
     SET available_balance = available_balance + ?,
         frozen_balance    = GREATEST(0, frozen_balance - ?)
     WHERE merchant_id=?`,
    [toRelease, toRelease, task.merchant_id]
  );
  await conn.execute(
    `INSERT INTO gateway_merchant_balance_logs
       (merchant_id, currency, change_type, amount,
        balance_before, balance_after, frozen_before, frozen_after,
        ref_type, ref_id, ref_no, remark)
     VALUES (?, ?, 'payout_refund', ?, ?, ?, ?, ?, 'payout_task', ?, ?, ?)`,
    [task.merchant_id, balRow.currency || 'PHP', toRelease,
     Number(balRow.available_balance), Number(balRow.available_balance) + toRelease,
     Number(balRow.frozen_balance), Number(balRow.frozen_balance) - toRelease,
     task.id, task.task_no, remark || 'Task cancelled — balance unfrozen']
  );
}

// ── Main API ──────────────────────────────────────────────────────────────────

/**
 * Atomically transition a payout task to a new status.
 *
 * @param {object}  opts
 * @param {number}  opts.taskId
 * @param {string}  opts.to               target status
 * @param {string}  [opts.from]           expected current status (validated if provided)
 * @param {number}  [opts.lockVersion]    optimistic lock version (validated if provided)
 * @param {string}  [opts.message]        result_message to store
 * @param {string}  [opts.remark]         human-readable remark for audit log
 * @param {string}  [opts.actorType]      'system' | 'admin' | 'device' | 'merchant'
 * @param {number}  [opts.actorId]        admin/device ID
 * @param {object}  [opts.extras]         extra columns to SET (e.g. { assigned_device_id: 5 })
 * @returns {{ ok: true, taskId, status }}
 * @throws {TransitionError} for validation failures
 */
async function transitionOnce(opts) {
  const {
    taskId, to, from, lockVersion,
    message, remark,
    actorType = 'system', actorId = null,
    extras = {},
    requeueReason,          // running → pending 必填,见 REQUEUE_FROM_RUNNING_REASONS
    logAction,              // 覆盖审计日志的 action(默认按目标状态推导)
  } = opts;

  const conn = await pool.getConnection();
  try {
    await conn.beginTransaction();

    // ── Lock and load ─────────────────────────────────────────────────────────
    const [[task]] = await conn.execute(
      `SELECT id, status, lock_version, merchant_id, merchant_order_no,
              amount, fee, currency, task_no,
              notify_url, assigned_device_id, protocol_account_id,
              payout_account_no, payout_account_name, receiver_region, preferred_gpo_code,
              provider_order_id, auto_retry_count
       FROM gateway_payout_tasks WHERE id=? FOR UPDATE`,
      [taskId]
    );
    if (!task) throw new TransitionError('NOT_FOUND', `Task ${taskId} not found`);

    // ── Validate current status ───────────────────────────────────────────────
    if (from !== undefined && task.status !== from) {
      throw new TransitionError('STATUS_MISMATCH',
        `Task ${taskId}: expected status '${from}' but is '${task.status}'`);
    }

    // ── Optimistic lock check ─────────────────────────────────────────────────
    if (lockVersion !== undefined && task.lock_version !== lockVersion) {
      throw new TransitionError('LOCK_CONFLICT',
        `Task ${taskId}: lock_version conflict (expected ${lockVersion}, got ${task.lock_version})`);
    }

    // ── Validate transition ───────────────────────────────────────────────────
    const allowed = ALLOWED.get(task.status);
    if (!allowed || !allowed.has(to)) {
      throw new TransitionError('INVALID_TRANSITION',
        `Task ${taskId}: transition '${task.status}' → '${to}' is not permitted`);
    }

    // running → pending 的额外守卫。两条都不满足就拒绝,宁可让任务停在 running 等人工,
    // 也不要退回队列再跑一次一笔可能已经提交给 GPO 的单。
    if (task.status === 'running' && to === 'pending') {
      if (!REQUEUE_FROM_RUNNING_REASONS.has(requeueReason)) {
        throw new TransitionError('REQUEUE_REASON_REQUIRED',
          `Task ${taskId}: running → pending needs an approved requeueReason (got ${JSON.stringify(requeueReason)})`);
      }
      if (task.provider_order_id) {
        throw new TransitionError('ALREADY_SUBMITTED',
          `Task ${taskId}: refusing to requeue — provider_order_id=${task.provider_order_id} means GPO already has this order`);
      }
    }

    // ── Build SET clause ──────────────────────────────────────────────────────
    const terminal = isTerminal(to);
    const setCols  = ['status=?', 'lock_version=lock_version+1', 'updated_at=NOW()'];
    const setVals  = [to];

    if (message !== undefined) {
      setCols.push('result_message=?');
      setVals.push(message || null);
    }
    if (terminal) {
      setCols.push('finished_at=NOW()');
    }
    if (to === 'running') {
      setCols.push('claimed_at=NOW()');
    }
    // 进入 manual:记下时刻并把"已告警"清空 —— 告警是按**这一次**转人工算的,
    // 上一次转人工发过通知,不该让这一次沉默(T25-b)。
    if (to === 'manual') {
      setCols.push('manual_at=NOW()', 'manual_alerted_at=NULL');
    } else if (task.status === 'manual') {
      // 离开 manual:清掉,否则"卡了多久"会从一个早就过去的时刻开始算
      setCols.push('manual_at=NULL', 'manual_alerted_at=NULL');
    }
    if (to === 'pending') {
      // Requeue: clear all transient state.
      // protocol_account_id / cloud_phone_binding_id 也必须清:派单器只认 protocol_account_id IS NULL 的 pending 单,
      // 绑定还挂着的话这笔单谁都看不见——不报错、不告警,就永远躺在队列外(2026-09-05 两次事故的根因)。
      // 调用方通过 extras 显式指定新绑定时以 extras 为准(不重复 push,避免同列两次赋值)。
      setCols.push('result_message=NULL', 'claimed_at=NULL', 'finished_at=NULL', 'assigned_device_id=NULL');
      if (!('protocol_account_id' in extras)) setCols.push('protocol_account_id=NULL');
      if (!('cloud_phone_binding_id' in extras)) setCols.push('cloud_phone_binding_id=NULL');
    }
    for (const [col, val] of Object.entries(extras)) {
      setCols.push(`${col}=?`);
      setVals.push(val);
    }
    setVals.push(taskId);

    // ── Side effects inside transaction ───────────────────────────────────────
    if (to === 'failed' || to === 'cancelled') {
      await unfreezeBalance(conn, task, remark);
    }
    if (to === 'success') {
      await finalizeSuccess(conn, task, actorType, actorId);
    }

    // ── Apply status update ───────────────────────────────────────────────────
    const [result] = await conn.execute(
      `UPDATE gateway_payout_tasks SET ${setCols.join(', ')} WHERE id=?`,
      setVals
    );
    if (result.affectedRows === 0) {
      throw new TransitionError('UPDATE_FAILED', `Task ${taskId}: UPDATE affected 0 rows`);
    }

    // ── Release device on terminal transitions ────────────────────────────────
    const deviceId = extras.assigned_device_id ?? task.assigned_device_id;
    if (terminal && deviceId) {
      await conn.execute(
        `UPDATE gateway_devices SET status='idle', current_task_id=NULL, updated_at=NOW() WHERE id=?`,
        [deviceId]
      ).catch(() => {}); // device table may not exist in all environments
    }

    // ── Release account locks on terminal states ──────────────────────────────
    // success/failed/cancelled/manual 都算"这笔不会再动钱":同事务内把该任务名下的锁释放,
    // 否则锁只加不放(线上曾积到 15 条),既是垃圾又意外兼着防重复付款——两个角色都不该由残留锁扮演。
    if (terminal || to === 'manual') {
      const n = await require('./accountLock.service').releaseByTask(taskId, `task_${to}`, conn);
      if (n) console.log(`[taskTransition] task#${taskId} → ${to}: released ${n} account lock(s)`);
    }

    // ── Audit log ─────────────────────────────────────────────────────────────
    // 系统自动重试要和人工 requeue 分得开:以后要能一眼数出"多少笔是系统救回来的、多少笔是人救的"。
    const action = logAction || (to === 'pending' ? 'requeue' : `status_${to}`);
    await writeTaskLog(conn, taskId, action,
      message || remark || `→ ${to}`,
      null, actorType, actorId
    );

    await conn.commit();

    // ── Post-commit: merchant callback ────────────────────────────────────────
    if (terminal && task.notify_url) {
      notifyPayoutResult({
        ...task,
        status: to,
        result_message: message || remark || null,
        finished_at: new Date(),
      }).catch(() => {});
    }
    if (terminal && task.merchant_id) {
      const icon = to === 'success' ? '✅' : to === 'failed' ? '❌' : '⚠️';
      const title = to === 'success' ? '代付成功 / Payout Success'
        : to === 'failed' ? '代付失败 / Payout Failed'
        : '代付取消 / Payout Cancelled';
      telegramNotify.notifyMerchant(task.merchant_id, `payout_${to}`, [
        `${icon} <b>${title}</b>`,
        `平台订单 / Task: <code>${telegramNotify.escapeHtml(task.task_no)}</code>`,
        `商户订单 / Merchant Order: <code>${telegramNotify.escapeHtml(task.merchant_order_no || '-')}</code>`,
        `金额 / Amount: ${telegramNotify.escapeHtml(task.currency || 'PHP')} ${telegramNotify.money(task.amount)}`,
        `手续费 / Fee: ${telegramNotify.money(task.fee)}`,
        `收款 / Receiver: <code>${telegramNotify.escapeHtml(task.payout_account_no || '-')}</code> ${telegramNotify.escapeHtml(task.payout_account_name || '')}`,
        message || remark ? `备注 / Message: ${telegramNotify.escapeHtml(message || remark)}` : '',
        `时间 / Time: ${telegramNotify.manilaTime()}`,
      ].filter(Boolean).join('\n')).catch(() => {});
    }

    return { ok: true, taskId, status: to };

  } catch (err) {
    try { await conn.rollback(); } catch (_) {}
    throw err;
  } finally {
    conn.release();
  }
}

/**
 * transition() wraps the transactional state change in a deadlock retry. The
 * whole txn fully rolls back on error and is re-run from scratch, so a transient
 * InnoDB deadlock (common when concurrent payouts settle balances / update the
 * same protocol account) self-heals instead of bubbling up and failing the
 * task. Non-deadlock errors (TransitionError, etc.) are thrown immediately.
 */
async function transition(opts) {
  return withDeadlockRetry(`taskTransition#${opts?.taskId}→${opts?.to}`, () => transitionOnce(opts));
}

module.exports = { transition, TransitionError, ALLOWED };
