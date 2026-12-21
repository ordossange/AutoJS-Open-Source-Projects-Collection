'use strict';

const { securityAlert } = require('./securityAlert');

const WINDOW_MIN  = 15;  // sliding window in minutes
const WARN_AT     = 3;   // alert on the 3rd failure
const ALERT_EVERY = 5;   // re-alert every 5 additional failures after that

/**
 * Called after a failed login attempt is recorded in the DB.
 * Counts failures from the same IP in the last WINDOW_MIN minutes.
 * Sends a Telegram alert at WARN_AT failures and every ALERT_EVERY thereafter.
 */
async function checkBruteForce(db, { table, ip, username, portalName }) {
  try {
    const [[{ cnt }]] = await db.query(
      `SELECT COUNT(*) AS cnt FROM ${table}
       WHERE ip = ? AND success = 0
         AND created_at > DATE_SUB(NOW(), INTERVAL ? MINUTE)`,
      [ip, WINDOW_MIN]
    );

    const n = Number(cnt);
    const shouldAlert = n >= WARN_AT && (n === WARN_AT || (n - WARN_AT) % ALERT_EVERY === 0);
    if (!shouldAlert) return;

    await securityAlert(
      `🚨 <b>暴力破解告警</b>（${portalName}）\n` +
      `IP：<code>${ip}</code>\n` +
      `用户名：<code>${username || '未知'}</code>\n` +
      `${WINDOW_MIN} 分钟内失败次数：<b>${n}</b>`
    );
  } catch (e) {
    console.error('[loginMonitor]', e.message);
  }
}

module.exports = { checkBruteForce };
