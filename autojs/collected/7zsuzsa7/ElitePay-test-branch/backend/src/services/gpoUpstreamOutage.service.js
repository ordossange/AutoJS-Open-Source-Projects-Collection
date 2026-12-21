'use strict';

/**
 * GPO 上游整体故障:判定 + **去重**告警。
 *
 * 为什么单独一层:`gpoBreaker` 是**按账号**的 —— 每个账号各自连续 3 次才熔断 5 分钟。
 * 2026-09-07 21:07 那次是 GPO 自己不可用(8 个账号、8 个不同出口 IP 同时中招),
 * 按账号算要先烧 24 笔才拦得住,而且 42 分钟里一条告警都没有,是人看到红框才发现的。
 *
 * 所以这里加的是**一层全局判断**,不是替换熔断:
 *   「不是这个账号坏了,是 GPO 整个不可用」。
 *
 * 判据:WINDOW 分钟内有 >= THRESHOLD 个**不同账号**遇到 upstream_unavailable。
 * 用不同账号数而不是失败次数 —— 一个账号连着失败 10 次只说明它自己有问题,
 * 那是熔断器的活;多个账号同时中招才是环境问题。
 *
 * 去重:一次故障一条告警(incidents.alerted_at),不是每个账号一条、更不是每次失败一条。
 * 恢复时补一条(参照现有的 gpo_breaker_recovered)。
 */

const pool = require('../config/db');

// 判定窗口与阈值。默认「5 分钟内 3 个不同账号」——
// 单账号自身的问题凑不出 3 个账号,而真的全局故障几秒内就能凑齐。
const WINDOW_MIN    = Number(process.env.GPO_UPSTREAM_WINDOW_MIN) > 0 ? Number(process.env.GPO_UPSTREAM_WINDOW_MIN) : 5;
const THRESHOLD     = Number(process.env.GPO_UPSTREAM_ACCOUNTS) > 0 ? Number(process.env.GPO_UPSTREAM_ACCOUNTS) : 3;
// 多久没有新失败就算恢复(也可以由一笔真的成功出款直接判定恢复)。
const RECOVER_MIN   = Number(process.env.GPO_UPSTREAM_RECOVER_MIN) > 0 ? Number(process.env.GPO_UPSTREAM_RECOVER_MIN) : 5;
// 滑动窗口表的保留天数,免得它无限长。
const KEEP_DAYS     = Number(process.env.GPO_UPSTREAM_KEEP_DAYS) > 0 ? Number(process.env.GPO_UPSTREAM_KEEP_DAYS) : 7;

function notify(event, text) {
  return require('./telegramNotify.service').notifyAdmin(event, text).catch(() => {});
}

const fmt = (d) => {
  if (!d) return '未知';
  try { return new Date(d).toLocaleString('en-CA', { timeZone: 'Asia/Manila', hour12: false }); }
  catch { return String(d); }
};

/** 当前是否有未恢复的故障。 */
async function openIncident(conn = pool) {
  const [[row]] = await conn.execute(
    `SELECT * FROM gpo_upstream_incidents WHERE recovered_at IS NULL ORDER BY id DESC LIMIT 1`
  );
  return row || null;
}

/** 窗口内的规模:几个账号、几个出口 IP、多少笔任务受影响。告警正文要能直接回答这三个。 */
async function windowStats(conn = pool) {
  const [[row]] = await conn.execute(
    `SELECT COUNT(DISTINCT account_id) AS accounts,
            COUNT(DISTINCT exit_ip)    AS exit_ips,
            COUNT(DISTINCT task_id)    AS tasks,
            COUNT(*)                   AS failures,
            MIN(created_at)            AS first_at,
            MAX(created_at)            AS last_at
       FROM gpo_upstream_failures
      WHERE created_at >= DATE_SUB(NOW(), INTERVAL ? MINUTE)`,
    [WINDOW_MIN]
  );
  return row || { accounts: 0, exit_ips: 0, tasks: 0, failures: 0, first_at: null, last_at: null };
}

/**
 * 记一次「上游说它不可用」。写完立刻判一次要不要开事件。
 * best-effort:告警链路绝不能把出款打挂。
 */
async function recordFailure({ accountId = null, taskId = null, exitIp = null, code = null, detail = null } = {}) {
  try {
    await pool.execute(
      `INSERT INTO gpo_upstream_failures (account_id, task_id, exit_ip, gpo_code, detail)
       VALUES (?,?,?,?,?)`,
      [accountId, taskId, exitIp, code == null ? null : String(code).slice(0, 16),
       detail == null ? null : String(detail).slice(0, 255)]
    );
    return await evaluate();
  } catch (err) {
    console.warn(`[gpoUpstream] recordFailure failed: ${err.message}`);
    return null;
  }
}

/**
 * 判定 + 告警。**去重就在这里**:已经开着的事件只更新规模,不再发第二条。
 */
async function evaluate() {
  const stats = await windowStats();
  const accounts = Number(stats.accounts || 0);
  let incident = await openIncident();

  if (accounts < THRESHOLD) {
    // 还不够判成全局故障。已经开着的事件不在这里关 —— 关闭走 noteSuccess / sweep,
    // 免得窗口一滑出去就误报"恢复了"。
    return incident ? { incident, alerted: false } : null;
  }

  if (!incident) {
    const [ins] = await pool.execute(
      `INSERT INTO gpo_upstream_incidents
         (started_at, last_failure_at, account_count, exit_ip_count, task_count, alerted_at)
       VALUES (?,?,?,?,?, NOW())`,
      [stats.first_at, stats.last_at, accounts, Number(stats.exit_ips || 0), Number(stats.tasks || 0)]
    );
    incident = { id: ins.insertId, started_at: stats.first_at };
    console.error(`[gpoUpstream] GPO 上游整体不可用:${WINDOW_MIN} 分钟内 ${accounts} 个账号中招(${stats.exit_ips} 个出口 IP,${stats.tasks} 笔任务)`);
    await notify('gpo_upstream_down',
      `🛑 GPO 上游整体不可用\n` +
      `开始:${fmt(stats.first_at)}\n` +
      `受影响:${accounts} 个协议账号 / ${stats.exit_ips} 个出口 IP / ${stats.tasks} 笔任务\n` +
      `${WINDOW_MIN} 分钟内共 ${stats.failures} 次上游拒绝。\n` +
      `这些任务已退回队列等待重试,不会转人工(未向 GPO 提交过,无重复付款风险)。`);
    return { incident, alerted: true };
  }

  // 已经在故障中:只更新规模,**不再发第二条**。
  await pool.execute(
    `UPDATE gpo_upstream_incidents
        SET last_failure_at=?, account_count=?, exit_ip_count=?, task_count=?
      WHERE id=?`,
    [stats.last_at, accounts, Number(stats.exit_ips || 0), Number(stats.tasks || 0), incident.id]
  );
  return { incident, alerted: false };
}

/**
 * 一笔真的成功了 —— 上游活过来了。关掉事件并补一条恢复通知(只补一条)。
 * 这是最硬的恢复信号:比"多久没有新失败"可靠得多。
 */
async function noteSuccess() {
  try {
    const incident = await openIncident();
    if (!incident) return null;
    await pool.execute(
      `UPDATE gpo_upstream_incidents SET recovered_at=NOW(), recovered_alerted_at=NOW() WHERE id=? AND recovered_at IS NULL`,
      [incident.id]
    );
    const mins = incident.started_at
      ? Math.max(1, Math.round((Date.now() - new Date(incident.started_at).getTime()) / 60000)) : null;
    console.log(`[gpoUpstream] GPO 上游恢复(事件#${incident.id}${mins ? `,持续约 ${mins} 分钟` : ''})`);
    await notify('gpo_upstream_recovered',
      `✅ GPO 上游已恢复\n` +
      `故障区间:${fmt(incident.started_at)} → 现在${mins ? `(约 ${mins} 分钟)` : ''}\n` +
      `期间受影响:${incident.account_count} 个账号 / ${incident.exit_ip_count} 个出口 IP / ${incident.task_count} 笔任务。\n` +
      `退回队列的任务会自动重新派发。`);
    return incident;
  } catch (err) {
    console.warn(`[gpoUpstream] noteSuccess failed: ${err.message}`);
    return null;
  }
}

/**
 * 兜底扫描(定时调用):故障期间可能长时间**一笔都没成功**,那样 noteSuccess 永远不会被调用。
 * 连续 RECOVER_MIN 分钟没有新的上游拒绝,也算恢复。顺手清掉过期的窗口数据。
 */
async function sweep() {
  try {
    const incident = await openIncident();
    if (incident) {
      const [[row]] = await pool.execute(
        `SELECT COUNT(*) AS n FROM gpo_upstream_failures WHERE created_at >= DATE_SUB(NOW(), INTERVAL ? MINUTE)`,
        [RECOVER_MIN]
      );
      if (Number(row?.n || 0) === 0) await noteSuccess();
    }
    await pool.execute(`DELETE FROM gpo_upstream_failures WHERE created_at < DATE_SUB(NOW(), INTERVAL ? DAY)`, [KEEP_DAYS]);
  } catch (err) {
    console.warn(`[gpoUpstream] sweep failed: ${err.message}`);
  }
}

module.exports = {
  recordFailure, evaluate, noteSuccess, sweep, openIncident, windowStats,
  WINDOW_MIN, THRESHOLD, RECOVER_MIN,
};
