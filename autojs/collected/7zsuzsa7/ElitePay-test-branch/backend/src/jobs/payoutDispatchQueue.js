'use strict';

/**
 * Payout dispatch queue.
 *
 * With one-order-per-account dispatch, an order that arrives while every usable
 * account is busy is left PENDING with no protocol account (queued) instead of
 * going to manual. This job assigns those queued orders FIFO as accounts free
 * up, so "只有处理完才分配下一单" holds without piling up manual work.
 *
 * A queued order that still can't be placed after HARD_WAIT_MINUTES (e.g. an
 * account never frees) is sent to manual as a safety valve.
 */

const pool = require('../config/db');
const { resolveReceiverAccount } = require('../services/receiverRegionService');
const { transition: taskTransition } = require('../services/taskTransition.service');
const { withDeadlockRetry } = require('../utils/dbRetry');
const lifecycle = require('../lifecycle');

const INTERVAL_MS      = Number(process.env.PAYOUT_QUEUE_SWEEP_MS || 15_000);
const HARD_WAIT_MIN    = Number(process.env.PAYOUT_QUEUE_HARD_WAIT_MINUTES || 30);
const BATCH            = Number(process.env.PAYOUT_QUEUE_BATCH || 50);

let _startedAt = null;
let _running = false;
let _timer = null;
let _firstSweepTimer = null;

// Assign a free account to one queued task. Returns true if assigned.
async function assignOne(task) {
  return withDeadlockRetry(`payoutQueueAssign#${task.id}`, async () => {
    const conn = await pool.getConnection();
    try {
      await conn.beginTransaction();
      // Re-check under lock: still pending + unassigned.
      const [[t]] = await conn.execute(
        `SELECT id, status, protocol_account_id
           FROM gateway_payout_tasks WHERE id=? FOR UPDATE`, [task.id]);
      if (!t || t.status !== 'pending' || t.protocol_account_id) { await conn.rollback(); return false; }

      const resolved = await resolveReceiverAccount(conn, String(task.payout_account_no).trim(), Number(task.amount) || 0);
      if (!resolved?.account_id) { await conn.rollback(); return false; }

      await conn.execute(
        `UPDATE gateway_payout_tasks
            SET protocol_account_id=?,
                receiver_region=COALESCE(?, receiver_region),
                preferred_gpo_code=COALESCE(?, preferred_gpo_code),
                updated_at=NOW()
          WHERE id=? AND status='pending' AND protocol_account_id IS NULL`,
        [resolved.account_id, resolved.region || null, resolved.gpo_code || null, task.id]);
      await conn.commit();
      return true;
    } catch (e) {
      try { await conn.rollback(); } catch (_) {}
      throw e;
    } finally {
      conn.release();
    }
  });
}

async function sweep() {
  if (_running || lifecycle.isDraining()) return;   // 排水中不再分配账号,避免刚分配就被重启打断
  _running = true;
  try {
    const [rows] = await pool.execute(
      `SELECT id, task_no, payout_account_no, amount, created_at
         FROM gateway_payout_tasks
        WHERE status='pending' AND provider_code='gpo' AND protocol_account_id IS NULL
        ORDER BY created_at ASC
        LIMIT ${BATCH}`);
    if (!rows.length) return;

    for (const task of rows) {
      try {
        if (await assignOne(task)) {
          console.log(`[payoutQueue] task ${task.task_no} assigned to a freed account`);
          continue;
        }
        // Still no free account — safety valve after a long wait.
        const waitedMin = (Date.now() - new Date(task.created_at).getTime()) / 60000;
        if (waitedMin >= HARD_WAIT_MIN) {
          await taskTransition({
            taskId: task.id, from: 'pending', to: 'manual',
            message: `排队超时：${HARD_WAIT_MIN} 分钟内未分配到空闲账号`,
            actorType: 'system', actorId: null,
          }).catch(() => {});
          console.warn(`[payoutQueue] task ${task.task_no} → manual (queued ${Math.round(waitedMin)}min)`);
        }
      } catch (e) {
        console.warn(`[payoutQueue] task ${task.task_no} error: ${e.message}`);
      }
    }
  } catch (err) {
    console.error('[payoutQueue] sweep error:', err.message);
  } finally {
    _running = false;
  }
}

function start() {
  _startedAt = new Date();
  _timer = setInterval(() => sweep().catch((e) => console.error('[payoutQueue] error:', e.message)), INTERVAL_MS);
  console.log(`[payoutQueue] scheduler started (every ${Math.round(INTERVAL_MS / 1000)}s, hard-wait ${HARD_WAIT_MIN}min)`);
  // 启动 8 秒后先扫一次。这个 timeout 也要存下来:stop() 的语义是"停干净",
  // 留着它意味着 stop() 之后 8 秒内还会再扫一次(现在无害 —— sweep 开头会查 isDraining ——
  // 但"停了还会动"这件事本身不该留在代码里)。
  _firstSweepTimer = setTimeout(() => sweep().catch(() => {}), 8_000);
}

function stop() {
  if (_timer) { clearInterval(_timer); _timer = null; }
  if (_firstSweepTimer) { clearTimeout(_firstSweepTimer); _firstSweepTimer = null; }
}

module.exports = {
  start,
  stop,
  sweep,
  getStatus: () => ({ started_at: _startedAt, running: _running, interval_ms: INTERVAL_MS, hard_wait_minutes: HARD_WAIT_MIN }),
};
