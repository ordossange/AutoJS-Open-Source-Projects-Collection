'use strict';

/**
 * GPO 会话取证埋点。
 *
 * 为什么要有这张表:2026-09-07 事故当天 1878 次 100005「用户未登录」、82 次代理出口 IP
 * 轮换、观测到会话建立后 9–12 秒即失效。这三件事之间的因果**只是推断,没有证据** ——
 * 现有日志既没记发起方,也没记那次调用实际走的出口 IP,事后没法回答
 * 「100005 是不是总跟在该账号出口 IP 变化之后」。
 *
 * 所以每次建立会话、每次收到 100005 都留一行结构化记录。跑一天就能判:
 *   是  → 根因是代理轮换;否 → 根因在别处(并发登录 / GPO 侧会话 TTL)。
 *
 * 安全:token 只存 sha256 前 8 位(足够判断「是不是同一个会话」),永不存明文;
 * MPIN 在这里根本不经手。
 */

const crypto = require('crypto');
const pool = require('../config/db');

// 单账号重登频率告警。事故当天 `[manualTransferSync] account#142 session recovered`
// 每分钟刷一次连着刷了 20 次 —— 这是明确的异常信号,而当时它只是安静的日志噪音。
const RELOGIN_ALERT_WINDOW_MIN = Number(process.env.GPO_RELOGIN_ALERT_WINDOW_MIN || 10);
const RELOGIN_ALERT_THRESHOLD = Number(process.env.GPO_RELOGIN_ALERT_THRESHOLD || 5);

/** token 指纹:sha256 前 8 位。永远不要把 token 本身传给日志或落库。 */
function fingerprint(token) {
  if (!token) return null;
  return crypto.createHash('sha256').update(String(token)).digest('hex').slice(0, 8);
}

/**
 * 落一行会话事件。埋点绝不能把业务打挂,所以全程吞异常。
 * @param {{accountId:number, bindingId?:number|null, event:'login'|'rejected',
 *          exitIp?:string|null, sessionIp?:string|null, token?:string|null,
 *          source?:string|null, detail?:string|null}} e
 */
async function record(e) {
  if (!e?.accountId || !e?.event) return;
  try {
    await pool.execute(
      `INSERT INTO gpo_session_events
         (account_id, binding_id, event, exit_ip, session_ip, token_fp, source, detail)
       VALUES (?,?,?,?,?,?,?,?)`,
      [e.accountId, e.bindingId || null, e.event,
       e.exitIp || null, e.sessionIp || null, fingerprint(e.token),
       e.source ? String(e.source).slice(0, 64) : null,
       e.detail ? String(e.detail).slice(0, 255) : null]
    );
  } catch (err) {
    console.warn(`[gpoSessionEvents] record ${e.event} account#${e.accountId} failed: ${err.message}`);
  }
}

/** 最近 N 分钟该账号的登录次数(含刚写入的这条)。 */
async function loginCountSince(accountId, minutes = RELOGIN_ALERT_WINDOW_MIN) {
  const [[r]] = await pool.execute(
    `SELECT COUNT(*) AS n FROM gpo_session_events
      WHERE account_id=? AND event='login' AND created_at >= DATE_SUB(NOW(), INTERVAL ? MINUTE)`,
    [accountId, minutes]
  );
  return Number(r?.n || 0);
}

/**
 * 记一次成功登录,并在重登过密时告警。
 * 阈值以内什么都不打印 —— 告警只在异常时出声才有人看。
 */
async function recordLogin({ accountId, bindingId, exitIp, token, source, detail }) {
  await record({ accountId, bindingId, event: 'login', exitIp, token, source, detail });
  if (!(RELOGIN_ALERT_THRESHOLD > 0)) return;
  try {
    const n = await loginCountSince(accountId, RELOGIN_ALERT_WINDOW_MIN);
    if (n > RELOGIN_ALERT_THRESHOLD) {
      console.error(`[gpoSessionEvents][ALERT] account#${accountId} logged in ${n} times in the last ${RELOGIN_ALERT_WINDOW_MIN}min ` +
        `(threshold ${RELOGIN_ALERT_THRESHOLD}) — session is being invalidated repeatedly; last exit_ip=${exitIp || 'unknown'}, source=${source || 'unknown'}`);
    }
  } catch (err) {
    console.warn(`[gpoSessionEvents] relogin-rate check account#${accountId} failed: ${err.message}`);
  }
}

module.exports = { record, recordLogin, loginCountSince, fingerprint,
  RELOGIN_ALERT_WINDOW_MIN, RELOGIN_ALERT_THRESHOLD };
