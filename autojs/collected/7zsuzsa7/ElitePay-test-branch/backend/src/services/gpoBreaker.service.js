'use strict';

/**
 * GPO 上游熔断(per 协议账号)。
 *
 * 为什么:2026-09-05 事故——几十个协议账号对 GPO 的请求各挂 55 秒(超时)或秒回 100005(未登录),
 * 派单器照样把新单派给它们,每笔都去挂一次,整个进程被拖到对外不可用 14 分钟。
 * 规则:同一账号**连续** GPO_BREAKER_THRESHOLD(默认 3)次超时/未登录 → 标记熔断
 * GPO_BREAKER_COOLDOWN_MS(默认 5 分钟);期间所有派单/认领查询用 SKIP_SQL 跳过它。
 * 冷却到期自动进入"半开":下一笔成功 → 清零并记录恢复;再失败 → 立即重新熔断(计数没清)。
 *
 * 只统计出款主路径(gpoProtocol.executeTask)的失败;对账/同步 job 的 100005 不计——
 * 那种通常是会话批量过期、重登即好,若也计入会让全部账号同时停派 5 分钟。
 */

const pool = require('../config/db');

const THRESHOLD   = Math.max(1, Number(process.env.GPO_BREAKER_THRESHOLD) || 3);
const COOLDOWN_MS = Number(process.env.GPO_BREAKER_COOLDOWN_MS) > 0 ? Number(process.env.GPO_BREAKER_COOLDOWN_MS) : 5 * 60_000;

// 派单/认领查询里拼接:熔断中的账号不可选。表别名固定为 pa。
const SKIP_SQL = `(pa.breaker_open_until IS NULL OR pa.breaker_open_until <= NOW())`;

// 只有这三类算"上游/会话故障":超时、100005 未登录(含被 gpoProtocol 包装成 SESSION_EXPIRED 的)、
// 100105 上游自称不可用。业务拒绝(余额不足、收款人无效…)不是账号坏了,不计 —— 这个区分是对的。
//
// 100105 是 2026-09-07 21:07 补的第三类:GPO 自己回
// "Services are temporarily unavailable. Please try again later"。
// 它落到 return null 里,于是 recordFailure 一次都没被调用 —— 熔断器没计数、没开、没告警,
// 42 分钟零通知。它不是业务拒绝,是上游自己说它不可用,属于该计的那一类。
const UPSTREAM_UNAVAILABLE_CODE = 100105;

function classify(err) {
  if (!err) return null;
  if (err.timedOut === true || /timed out after \d+ms/i.test(err.message || '')) return 'timeout';
  const code = Number(err.gpoCode ?? err.body?.code ?? NaN);
  if (code === 100005 || err.code === 'SESSION_EXPIRED' || /not logged in/i.test(err.message || '')) return 'not_logged_in';
  const msg = String(err?.body?.message || err?.body?.msg || err.message || '');
  if (code === UPSTREAM_UNAVAILABLE_CODE || err.code === 'UPSTREAM_UNAVAILABLE'
      || /services?\s+(are|is)?\s*(currently|temporarily)?\s*unavailable/i.test(msg)) {
    return 'upstream_unavailable';
  }
  return null;
}

const REASON_LABEL = {
  timeout: '超时',
  not_logged_in: '未登录(100005)',
  upstream_unavailable: '上游不可用(100105)',
};

async function recordFailure(accountId, reason, ctx = '') {
  if (!accountId) return null;
  // 两条语句而不是一条:MySQL/MariaDB 的 UPDATE 多个 SET 从左到右求值,后面的表达式会看到
  // 已经 +1 的 breaker_failures,写成一条 IF(breaker_failures + 1 >= N) 会提前一次熔断。
  await pool.execute(`UPDATE gpo_protocol_accounts SET breaker_failures = breaker_failures + 1 WHERE id = ?`, [accountId]);
  await pool.execute(
    `UPDATE gpo_protocol_accounts
        SET breaker_open_until = DATE_ADD(NOW(), INTERVAL ? SECOND), breaker_reason = ?
      WHERE id = ? AND breaker_failures >= ?`,
    [Math.round(COOLDOWN_MS / 1000), `${reason}${ctx ? ' ' + ctx : ''}`.slice(0, 255), accountId, THRESHOLD]
  );
  const [[row]] = await pool.execute(
    `SELECT gpo_code, breaker_failures, breaker_open_until FROM gpo_protocol_accounts WHERE id = ?`, [accountId]
  );
  if (!row) return null;
  const n = Number(row.breaker_failures);
  if (n >= THRESHOLD) {
    const first = n === THRESHOLD;   // 首次跨过阈值告警;之后每次失败只续期 + 记日志
    console.error(`[gpoBreaker] account#${accountId} ${row.gpo_code || ''} ${first ? 'OPEN' : 're-OPEN/extend'}: ${n} consecutive ${reason} (${ctx}) → skip dispatch for ${Math.round(COOLDOWN_MS / 1000)}s`);
    if (first) {
      try {
        await require('./telegramNotify.service').notifyAdmin('gpo_breaker_open',
          `🔌 GPO 熔断:账号#${accountId} ${row.gpo_code || ''} 连续 ${n} 次 ${REASON_LABEL[reason] || reason},${Math.round(COOLDOWN_MS / 60000)} 分钟内不再派单。${ctx}`);
      } catch (_) {}
    }
  } else {
    console.warn(`[gpoBreaker] account#${accountId} ${reason} ${n}/${THRESHOLD} (${ctx})`);
  }
  return { failures: n, open_until: row.breaker_open_until };
}

async function recordSuccess(accountId) {
  if (!accountId) return;
  const [[row]] = await pool.execute(
    `SELECT gpo_code, breaker_failures, breaker_open_until FROM gpo_protocol_accounts WHERE id = ?`, [accountId]
  );
  if (!row || (Number(row.breaker_failures) === 0 && !row.breaker_open_until)) return;
  await pool.execute(
    `UPDATE gpo_protocol_accounts SET breaker_failures = 0, breaker_open_until = NULL, breaker_reason = NULL WHERE id = ?`, [accountId]
  );
  if (Number(row.breaker_failures) >= THRESHOLD) {
    console.log(`[gpoBreaker] account#${accountId} ${row.gpo_code || ''} RECOVERED (success after ${row.breaker_failures} failures)`);
    try {
      await require('./telegramNotify.service').notifyAdmin('gpo_breaker_recovered',
        `✅ GPO 熔断恢复:账号#${accountId} ${row.gpo_code || ''} 出款成功,恢复派单。`);
    } catch (_) {}
  }
}

async function listOpen() {
  const [rows] = await pool.execute(
    `SELECT id, gpo_code, breaker_failures, breaker_open_until, breaker_reason
       FROM gpo_protocol_accounts
      WHERE breaker_open_until IS NOT NULL AND breaker_open_until > NOW()
      ORDER BY breaker_open_until`
  );
  return rows;
}

module.exports = { THRESHOLD, COOLDOWN_MS, SKIP_SQL, classify, recordFailure, recordSuccess, listOpen, UPSTREAM_UNAVAILABLE_CODE };
