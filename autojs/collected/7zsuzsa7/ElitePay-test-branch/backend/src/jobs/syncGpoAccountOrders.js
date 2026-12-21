'use strict';

/**
 * Background job: snapshot underlying GPO orders (myKitaOrders) for reconciliation.
 *
 * Pulls recent orders for each protocol account that already has a FRESH session
 * (no forced logins — avoids OTP / new-device prompts) and upserts them into
 * gpo_account_orders. Capture-on-view handles the rest when an admin opens 最近订单.
 *
 * Runs every 30 minutes.
 */

const pool = require('../config/db');
const gpo = require('../providers/gpo/gpo-api.provider');
const { resolveProxyForMobile } = require('../utils/proxyResolver');
const { upsertOrders } = require('../services/gpoAccountOrders.service');
const { clearSession, ensureAccountSession } = require('../services/gpoProtocol.service');

const INTERVAL_MS = 30 * 60 * 1000;
const SESSION_TTL_MIN = 110; // GPO session ~2h; only use ones still valid

// ── 时效性(P2-⑨)──────────────────────────────────────────────────────────────
// 老逻辑只同步"当时恰好有会话"的账号,没会话就跳过,于是活跃账号的快照能停在 40 分钟前——
// 而这张表是判断"钱到底出没出去"的依据(2026-09-05 就据此判断错过一次)。
// 所以补一轮:快照过期(STALE_MIN)且近期真在出款(ACTIVE_MIN)的账号,主动建会话再拉一次。
// 为什么要限量:无差别强制重登会变成登录风暴(事故当天就有过);默认每轮最多 RELOGIN_MAX 个,
// 只挑最旧的、且确实在动钱的账号。设 GPO_ORDERS_RELOGIN_MAX=0 可完全关掉这轮。
const num = (v, d) => (Number.isFinite(Number(v)) && Number(v) >= 0 ? Number(v) : d);
const STALE_MIN    = num(process.env.GPO_ORDERS_STALE_MIN, 30);
const ACTIVE_MIN   = num(process.env.GPO_ORDERS_RELOGIN_ACTIVE_MIN, 120);
const RELOGIN_MAX  = num(process.env.GPO_ORDERS_RELOGIN_MAX, 5);

/**
 * 挑出"快照已过期 + 近期有出款活动"的账号(最多 RELOGIN_MAX 个,最旧的优先)。
 * 单独导出便于测试:选谁不需要连 GPO。
 */
async function pickStaleActiveAccounts(limit = RELOGIN_MAX) {
  if (!limit) return [];
  const [rows] = await pool.execute(
    `SELECT a.id, a.mobile_no, MAX(o.synced_at) AS last_synced_at
       FROM gpo_protocol_accounts a
       JOIN cloud_phone_bindings b
         ON b.protocol_account_id = a.id AND b.status = 'active' AND b.gpo_device_id IS NOT NULL
       LEFT JOIN gpo_account_orders o ON o.protocol_account_id = a.id
      WHERE a.status = 'active' AND a.channel <> 'maya' AND a.mpin_enc IS NOT NULL
        AND EXISTS (SELECT 1 FROM gateway_payout_tasks t
                     WHERE t.protocol_account_id = a.id
                       AND t.updated_at > DATE_SUB(NOW(), INTERVAL ? MINUTE))
      GROUP BY a.id, a.mobile_no
     HAVING MAX(o.synced_at) IS NULL OR MAX(o.synced_at) < DATE_SUB(NOW(), INTERVAL ? MINUTE)
      ORDER BY (MAX(o.synced_at) IS NOT NULL), MAX(o.synced_at) ASC
      LIMIT ${Number(limit)}`,
    [ACTIVE_MIN, STALE_MIN]
  );
  return rows;
}

/** 对上面挑出的账号:建会话(必要时登录)→ 拉订单 → 落库。失败只警告,不影响主流程。 */
async function syncStaleActiveAccounts() {
  let accounts = [];
  try { accounts = await pickStaleActiveAccounts(); }
  catch (err) { console.error('[gpoOrdersSync] stale query error:', err.message); return 0; }
  if (!accounts.length) return 0;

  let total = 0;
  for (const a of accounts) {
    try {
      const { token, opts } = await ensureAccountSession(a.id);
      const data  = await gpo.getOrders(token, undefined, opts);
      total += await upsertOrders(a.id, data);
      console.log(`[gpoOrdersSync] account#${a.id} refreshed (snapshot was ${a.last_synced_at ? `from ${a.last_synced_at.toISOString?.() || a.last_synced_at}` : 'never taken'})`);
    } catch (err) {
      console.warn(`[gpoOrdersSync] account#${a.id} stale-refresh failed: ${err.message}`);
    }
  }
  return total;
}

let _startedAt = null;

async function syncOnce() {
  let accounts = [];
  try {
    [accounts] = await pool.execute(
      `SELECT id, mobile_no, gpo_session_token
         FROM gpo_protocol_accounts
        WHERE status = 'active'
          AND channel <> 'maya'
          AND gpo_session_token IS NOT NULL
          AND gpo_session_at IS NOT NULL
          AND gpo_session_at > DATE_SUB(NOW(), INTERVAL ? MINUTE)`,
      [SESSION_TTL_MIN]
    );
  } catch (err) {
    console.error('[gpoOrdersSync] query error:', err.message);
    return;
  }

  let total = 0;
  for (const a of accounts) {
    try {
      const proxy = await resolveProxyForMobile(a.mobile_no).catch(() => null);
      const data  = await gpo.getOrders(a.gpo_session_token, undefined, { proxyUrl: proxy?.url || null });
      const saved = await upsertOrders(a.id, data);
      total += saved;
    } catch (err) {
      // Session expired / network / proxy — skip this account, keep going.
      if (Number(err?.body?.code ?? err?.gpoCode) === 100005 || /not logged in/i.test(err.message || '')) {
        // Order sync is bookkeeping — it must not log an idle account back in
        // just to read its list. Drop the dead session; the next real task
        // re-establishes one through ensureSession.
        await clearSession(a.id).catch(() => {});
        console.log(`[gpoOrdersSync] account#${a.id} session expired; cleared, will resync after its next task`);
      }
      console.warn(`[gpoOrdersSync] account#${a.id} skip: ${err.message}`);
    }
  }
  if (total) console.log(`[gpoOrdersSync] synced ${total} orders across ${accounts.length} accounts`);

  // 第二轮:快照过期且近期在出款的账号,主动建会话再拉(限量,见文件头注释)
  const refreshed = await syncStaleActiveAccounts();
  if (refreshed) console.log(`[gpoOrdersSync] stale-refresh added ${refreshed} order(s)`);
}

function start() {
  _startedAt = new Date();
  setInterval(syncOnce, INTERVAL_MS);
  console.log('[gpoOrdersSync] Scheduler started (interval: 30min)');
  syncOnce(); // run once on boot
}

module.exports = { start, syncOnce, syncStaleActiveAccounts, pickStaleActiveAccounts, STALE_MIN, ACTIVE_MIN, RELOGIN_MAX };
