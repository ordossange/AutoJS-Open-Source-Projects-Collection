/**
 * Background job: release held payout tasks whose hold_until has passed.
 * Also resets stale "running" tasks (tasks stuck in running for >30 min,
 * e.g. after a server crash mid-execution) back to "manual" so operators
 * can review and retry them.
 *
 * Runs every 60 seconds.
 */

const pool = require('../config/db');
const accountLock = require('../services/accountLock.service');
const { writeTaskLog } = require('../services/taskLogService');
const telegramNotify = require('../services/telegramNotify.service');

const INTERVAL_MS       = 60_000;
const STALE_RUNNING_MIN = 30;
// T25-b:转 manual 之后多久仍是 manual 才告警。
// 默认 3 分钟的理由:今天(2026-09-06)人工介入最快的一次是 2 分 46 秒(15:35:30 → 15:38:16),
// 而 T25-a 的自动重试最长 5 次 × 45 秒 ≈ 3.75 分钟 —— 3 分钟能让绝大多数自愈跑完,
// 又不会让一笔真卡住的单埋太久。非法值回落默认(同 GHOST_PENDING_MIN,别再让 NaN 进 SQL)。
const MANUAL_ALERT_MIN = (() => {
  const raw = process.env.PAYOUT_MANUAL_ALERT_MINUTES;
  const v = Number(raw);
  if (raw !== undefined && raw !== '' && !(Number.isFinite(v) && v > 0)) {
    console.warn(`[releaseHeldTasks] PAYOUT_MANUAL_ALERT_MINUTES="${raw}" is not a positive number — falling back to 3`);
  }
  return Number.isFinite(v) && v > 0 ? v : 3;
})();
// pending 且还挂着 protocol_account_id 超过这么久 = 幽灵单:派单器(要求 IS NULL)看不见,worker 也没认领。
// 正常情况下派单器分配账号后 worker 几秒内就会 claim 成 running;超过 N 分钟没动就说明那个账号已不可用。
// env 写成非数字/0/负数时回落 5:否则 Number('abc') = NaN 会拼进 SQL(INTERVAL NaN MINUTE)→ 语法错 → 自愈作业每分钟静默失败。
const GHOST_PENDING_MIN = (() => {
  const raw = process.env.PAYOUT_GHOST_MINUTES;
  const v = Number(raw);
  if (raw !== undefined && raw !== '' && !(Number.isFinite(v) && v > 0)) {
    console.warn(`[releaseHeldTasks] PAYOUT_GHOST_MINUTES="${raw}" is not a positive number — falling back to 5`);
  }
  return Number.isFinite(v) && v > 0 ? v : 5;
})();

const _state = {
  startedAt: null,
  intervalMs: INTERVAL_MS,
  running: false,
};

async function releaseHeldTasks() {
  try {
    // 1. Release held tasks whose window has passed
    const [held] = await pool.execute(
      `UPDATE gateway_payout_tasks
       SET hold_until = NULL, hold_reason = NULL, updated_at = NOW()
       WHERE status = 'pending'
         AND hold_until IS NOT NULL
         AND hold_until <= NOW()`
    );
    if (held.affectedRows > 0) {
      console.log(`[releaseHeldTasks] Released ${held.affectedRows} held task(s)`);
    }

    // 2. Recover stale "running" tasks (server crash / worker hang recovery)
    // Also release the assigned device so it can accept new tasks.
    const [staleRows] = await pool.execute(
      `SELECT id, assigned_device_id FROM gateway_payout_tasks
       WHERE status = 'running'
         AND claimed_at < DATE_SUB(NOW(), INTERVAL ${STALE_RUNNING_MIN} MINUTE)`
    );

    if (staleRows.length > 0) {
      const staleIds = staleRows.map(r => r.id);
      const placeholders = staleIds.map(() => '?').join(',');
      // 状态更新和放锁放在同一个事务里:这里绕过了 taskTransition 直接改状态,
      // 如果只更新了状态、放锁那步失败,就会留下一条"任务已终态、锁还在"的记录 ——
      // 而这个锁兼着防重复付款,残留的它会挡住这个收款人后续的正常出款。
      const conn = await pool.getConnection();
      try {
        await conn.beginTransaction();
        await conn.execute(
          `UPDATE gateway_payout_tasks
           SET status = 'manual',
               result_message = 'Task was stuck in running for >${STALE_RUNNING_MIN}min — reset by scheduler',
               finished_at = NOW(),
               -- 这一步绕过了 taskTransition(理由见上面的注释),所以 manual_at 要自己写:
               -- 不写的话这批单在 T25-b 的告警扫描里永远看不见 —— 而卡死 30 分钟的 running
               -- 恰恰是最需要有人知道的一类。
               manual_at = NOW(),
               manual_alerted_at = NULL,
               updated_at = NOW()
           WHERE id IN (${placeholders})`,
          staleIds
        );
        for (const id of staleIds) await accountLock.releaseByTask(id, 'task_manual:stale_reset', conn);
        await conn.commit();
      } catch (e) {
        try { await conn.rollback(); } catch (_) {}
        throw e;
      } finally {
        conn.release();
      }

      // Release the devices that were assigned to these stale tasks
      const deviceIds = [...new Set(staleRows.map(r => r.assigned_device_id).filter(Boolean))];
      if (deviceIds.length > 0) {
        const devPlaceholders = deviceIds.map(() => '?').join(',');
        await pool.execute(
          `UPDATE gateway_devices
           SET status = 'idle', current_task_id = NULL, updated_at = NOW()
           WHERE id IN (${devPlaceholders}) AND status = 'running'`,
          deviceIds
        );
      }

      console.warn(`[releaseHeldTasks] Reset ${staleRows.length} stale running task(s) to manual; released ${deviceIds.length} device(s)`);
    }

    // 3. Self-heal ghost pending tasks (自愈幽灵单)
    // pending 且 protocol_account_id 还挂着、超过 GHOST_PENDING_MIN 分钟没动的单,派单器(只认 IS NULL)看不见,
    // worker 也没认领——它会一直躺着,没有任何报错。这里把绑定清掉让派单器重新分配,并留日志 + 告警,
    // 不能再靠人肉查 SQL 才发现(2026-09-05 两次都是这么发现的)。
    await unbindGhostPendingTasks();

    // 4. Expired account locks: release only if the task/order is already terminal (see accountLock.releaseExpired)
    // 必须排在幽灵单自愈之后:上一步会把任务转回可派单状态,过期锁清理要看任务的**最新**状态
    // 才能判断是不是终态;顺序反了就是用旧状态做判断,可能把一条还在跑的单子的锁放掉。
    const exp = await accountLock.releaseExpired();
    if (exp.released || exp.kept) console.log(`[releaseHeldTasks] expired locks: released ${exp.released}, kept ${exp.kept} (task still active)`);

    // 5. 转人工告警(T25-b)。排在最后:上面几步可能刚把某笔单救回去,
    //    先救再报,报的就只剩"确实没救回来"的那些。
    await alertStuckManualTasks();
  } catch (err) {
    console.error('[releaseHeldTasks] Error:', err.message);
  }
}

async function unbindGhostPendingTasks() {
  const [ghosts] = await pool.execute(
    `SELECT id, task_no, protocol_account_id, cloud_phone_binding_id, updated_at
       FROM gateway_payout_tasks
      WHERE status = 'pending'
        AND protocol_account_id IS NOT NULL
        AND updated_at < DATE_SUB(NOW(), INTERVAL ${GHOST_PENDING_MIN} MINUTE)
        AND (hold_until IS NULL OR hold_until <= NOW())
      ORDER BY updated_at ASC
      LIMIT 200`
  );
  if (!ghosts.length) return 0;
  const ids = ghosts.map((g) => g.id);
  const placeholders = ids.map(() => '?').join(',');
  const [r] = await pool.execute(
    `UPDATE gateway_payout_tasks
        SET protocol_account_id = NULL, cloud_phone_binding_id = NULL, updated_at = NOW()
      WHERE id IN (${placeholders}) AND status = 'pending' AND protocol_account_id IS NOT NULL`,
    ids
  );
  for (const g of ghosts) {
    writeTaskLog(pool, g.id, 'requeued',
      `Ghost pending: bound to account#${g.protocol_account_id} for >${GHOST_PENDING_MIN}min without being claimed — binding cleared for re-dispatch`,
      { protocol_account_id: g.protocol_account_id, cloud_phone_binding_id: g.cloud_phone_binding_id, stuck_since: g.updated_at },
      'system', null).catch(() => {});
  }
  console.warn(`[releaseHeldTasks] Unbound ${r.affectedRows} ghost pending task(s): ${ghosts.map((g) => g.task_no).join(', ')}`);
  telegramNotify.notifyAdmin('payout_ghost_pending',
    `⚠️ 代付幽灵单自愈:${r.affectedRows} 笔 pending 单绑着账号超过 ${GHOST_PENDING_MIN} 分钟无人认领,已清除绑定重新派单\n` +
    ghosts.slice(0, 10).map((g) => `${g.task_no} (account#${g.protocol_account_id})`).join('\n') + (ghosts.length > 10 ? `\n… 共 ${ghosts.length} 笔` : '')
  ).catch(() => {});
  return r.affectedRows;
}

/**
 * T25-b:只对"转 manual 之后 N 分钟仍是 manual"的任务告警,而且每次 manual 只发一条。
 *
 * 为什么不在转 manual 的那一刻发:T25-a 之后有一部分转人工会在几十秒内自己好,
 * 立刻发等于每天照旧响几十次,自愈就白做了。
 *
 * 为什么**不**按原因白名单静默:近 7 天 67 次"上游通道不可用"里有多少其实已经提交给
 * GPO 了,现在没人知道(见 T25-c)。按原因静默 = 把一类可能已经出了钱的单藏起来。
 * 这里只按"有没有自己恢复"来决定发不发。
 *
 * manual_alerted_at 先写后发:发通知可能失败也可能慢,先占住标记,宁可漏一条也不要
 * 每 60 秒重复轰炸同一笔单。漏掉的那条在后台任务列表里仍然看得见。
 */
async function alertStuckManualTasks() {
  const [rows] = await pool.execute(
    `SELECT id, task_no, result_message, auto_retry_count, manual_at,
            TIMESTAMPDIFF(SECOND, manual_at, NOW()) AS stuck_seconds
       FROM gateway_payout_tasks
      WHERE status = 'manual'
        AND manual_at IS NOT NULL
        AND manual_alerted_at IS NULL
        AND manual_at < DATE_SUB(NOW(), INTERVAL ? MINUTE)
      ORDER BY manual_at ASC
      LIMIT 50`,
    [String(MANUAL_ALERT_MIN)]
  );
  if (!rows.length) return 0;

  const ids = rows.map((r) => r.id);
  const placeholders = ids.map(() => '?').join(',');
  await pool.execute(
    `UPDATE gateway_payout_tasks SET manual_alerted_at = NOW()
      WHERE id IN (${placeholders}) AND status = 'manual' AND manual_alerted_at IS NULL`,
    ids
  );

  for (const t of rows) {
    const mins = Math.floor(Number(t.stuck_seconds || 0) / 60);
    const retried = Number(t.auto_retry_count || 0);
    // 收到通知的人第一件事是判断"这是刚发生还是已经躺了半天",所以卡住时长必须在文案里。
    await telegramNotify.notifyAdmin('payout_manual', [
      '⚠️ <b>代付转人工 / Payout Manual</b>',
      `单号 / Task: <code>${telegramNotify.escapeHtml(t.task_no)}</code>`,
      `原因 / Reason: ${telegramNotify.escapeHtml(t.result_message || '-')}`,
      `已卡 / Stuck: ${mins >= 1 ? `${mins} 分钟` : `${Number(t.stuck_seconds || 0)} 秒`}` +
        (retried ? `,系统已自动重试 ${retried} 次` : ',系统未自动重试过'),
    ].join('\n')).catch(() => {});
  }
  console.warn(`[releaseHeldTasks] alerted ${rows.length} task(s) still manual after ${MANUAL_ALERT_MIN}min: ${rows.map((r) => r.task_no).join(', ')}`);
  return rows.length;
}

function start() {
  _state.startedAt = new Date();
  _state.running = true;
  setInterval(releaseHeldTasks, INTERVAL_MS);
  console.log('[releaseHeldTasks] Scheduler started (interval: 60s)');
}

function getStatus() {
  return {
    enabled: _state.running,
    interval_seconds: _state.intervalMs / 1000,
    status: _state.running ? 'running' : 'stopped',
    started_at: _state.startedAt,
  };
}

module.exports = { start, getStatus, releaseHeldTasks, unbindGhostPendingTasks, alertStuckManualTasks, GHOST_PENDING_MIN, MANUAL_ALERT_MIN };
