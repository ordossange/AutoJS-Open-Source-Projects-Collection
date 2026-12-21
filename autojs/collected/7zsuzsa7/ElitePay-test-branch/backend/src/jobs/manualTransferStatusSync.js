'use strict';

/**
 * Keep manual Pa-Cash Out / Pa-Cash In orders out of stale states.
 *
 * Every tick, for transfers still PROCESSING (and success-but-uncredited rows):
 *   1. Poll each unresolved transfer's real status via getOrderStatus(orderNo)
 *      — the myKitaOrders list is type-filtered and does NOT reliably contain
 *      Pa-Cash Out (GCASHOUT) orders, so per-order polling is the source of
 *      truth.
 *   2. Sync the account's recent order list (covers Pa-Cash In + 对账 rows).
 *   3. Time out what is still unconfirmable after HARD_TIMEOUT_MINUTES (10min):
 *      the row is marked failed and left for MANUAL verification.
 *
 * Once a transfer is failed it is NOT auto-rechecked: re-checking forced a full
 * re-login every tick, which fought proxyLeaseSweep (low-balance accounts were
 * logged back in seconds after being logged out — a proxy-lease churn loop). By
 * policy a transfer that misses the 10-min window is failed and verified by hand;
 * the account is then free to be logged out and its proxy returned to the pool.
 */

const pool = require('../config/db');
const gpo = require('../providers/gpo/gpo-api.provider');
const { resolveProxyForMobile } = require('../utils/proxyResolver');
const { upsertOrders, mapGpoStatus } = require('../services/gpoAccountOrders.service');
const manualTransfers = require('../services/manualTransfer.service');
const { reloginAndRefreshBalance } = require('../services/gpoProtocol.service');
const telegramNotify = require('../services/telegramNotify.service');

const INTERVAL_MS = Number(process.env.MANUAL_TRANSFER_STATUS_SYNC_MS || 60_000);
// 超过 10 分钟仍未确认 → 自动失败,之后人工查(不再自动复查重登,见文件头说明)。
const HARD_TIMEOUT_MINUTES = Number(process.env.MANUAL_TRANSFER_HARD_TIMEOUT_MINUTES || 10);
const ORDER_LIST_SIZE = String(Number(process.env.MANUAL_TRANSFER_ORDER_LIST_SIZE || 50));
const ORDER_LIST_TYPES = String(process.env.MANUAL_TRANSFER_ORDER_LIST_TYPES || '1,4,6')
  .split(',')
  .map(s => s.trim())
  .filter(Boolean);

let _startedAt = null;
let _running = false;

function isSessionExpired(err) {
  return Number(err?.body?.code ?? err?.gpoCode) === 100005 || /not logged in/i.test(err?.message || '');
}

async function ensureAccountSession(accountId, currentToken) {
  if (currentToken) return currentToken;
  await reloginAndRefreshBalance(accountId);
  const [[row]] = await pool.execute(
    `SELECT gpo_session_token FROM gpo_protocol_accounts WHERE id=? LIMIT 1`,
    [accountId]
  );
  if (!row?.gpo_session_token) throw new Error(`account#${accountId} re-login did not produce a session token`);
  return row.gpo_session_token;
}

async function syncOnce() {
  if (_running) return;
  _running = true;
  try {
    await reconcileSmsConfirmedTransfers();

    // Transfers to verify: still processing, or success but not yet credited
    // (严格闸门:平台入账需要底层订单确认,短信认领先标了 success 的单要继续拿
    // GPO 证据才能补入账). Failed rows are NOT re-checked — a missed 10-min window
    // means manual verification, so we don't force a re-login just to re-poll them.
    const [transfers] = await pool.execute(
      `SELECT mt.id, mt.order_no, mt.status,
              a.id AS account_id, a.mobile_no, a.gpo_session_token
         FROM gpo_manual_transfers mt
         JOIN gpo_protocol_accounts a ON a.id = mt.protocol_account_id
        WHERE (
            LOWER(mt.status) = 'processing'
            OR (
              LOWER(mt.status) = 'success'
              AND mt.order_no IS NOT NULL AND mt.order_no <> ''
              AND mt.gpo_receipt_json LIKE '%GCASHOUT%'
              AND mt.created_at > DATE_SUB(NOW(), INTERVAL 24 HOUR)
              AND NOT EXISTS (SELECT 1 FROM protocol_account_ledger l
                               WHERE l.ref_type='manual_cashout' AND l.ref_id=mt.id)
            )
          )
          AND a.status = 'active'
          AND a.channel <> 'maya'
        ORDER BY mt.id ASC
        LIMIT 100`
    );

    // Group by account so we reuse proxy/session per account.
    const byAccount = new Map();
    for (const t of transfers) {
      if (!byAccount.has(t.account_id)) {
        byAccount.set(t.account_id, { mobile_no: t.mobile_no, token: t.gpo_session_token, rows: [] });
      }
      byAccount.get(t.account_id).rows.push(t);
    }

    for (const [accountId, acc] of byAccount) {
      let proxy = null;
      try { proxy = await resolveProxyForMobile(acc.mobile_no); } catch (_) {}
      const opts = { proxyUrl: proxy?.url || null };
      let sessionDead = false;
      let token = acc.token;
      try {
        token = await ensureAccountSession(accountId, token);
      } catch (err) {
        console.warn(`[manualTransferSync] account#${accountId} session unavailable: ${err.message}`);
        alertSessionBlocked(accountId, acc.rows.length, err.message);
        continue;
      }

      // 1. Per-order status poll — authoritative, covers GCASHOUT orders that
      // never appear in the myKitaOrders list.
      for (const row of acc.rows) {
        if (!row.order_no) continue;
        try {
          const detail = await gpo.getOrderStatus(token, row.order_no, opts);
          if (detail && typeof detail === 'object') {
            // upsertOrders normalizes, snapshots into 底层订单 and maps the
            // manual-transfer status (including failed → success recovery).
            await upsertOrders(accountId, [detail]);
            const mapped = mapGpoStatus(detail.status ?? detail.statusName ?? detail.state ?? detail.dealStatus ?? detail.orderStatus ?? detail.transactionStatus ?? detail.resultStatus);
            if (mapped !== 'processing') {
              console.log(`[manualTransferSync] order ${row.order_no} confirmed ${mapped} via getOrderStatus`);
            }
          }
        } catch (err) {
          if (isSessionExpired(err)) { sessionDead = true; break; }
          console.warn(`[manualTransferSync] order ${row.order_no} status poll failed: ${err.message}`);
        }
      }

      // 2. Recent order list sync (Pa-Cash In + reconciliation snapshot).
      if (!sessionDead) {
        try {
          let saved = 0;
          const seenTypes = new Set();
          for (const type of ORDER_LIST_TYPES) {
            if (seenTypes.has(type)) continue;
            seenTypes.add(type);
            const params = { condition: '', current: '1', size: ORDER_LIST_SIZE, timeSlot: '1', startTime: '', endTime: '', type };
            try {
              const data = await gpo.getOrders(token, params, opts);
              saved += await upsertOrders(accountId, data);
            } catch (err) {
              if (isSessionExpired(err)) { sessionDead = true; break; }
              console.warn(`[manualTransferSync] account#${accountId} list type=${type} skip: ${err.message}`);
            }
          }
          if (saved) console.log(`[manualTransferSync] account#${accountId} synced ${saved} orders across types ${[...seenTypes].join(',')}`);
        } catch (err) {
          if (isSessionExpired(err)) sessionDead = true;
          else console.warn(`[manualTransferSync] account#${accountId} list sync skip: ${err.message}`);
        }
      }

      if (sessionDead) {
        await reloginAndRefreshBalance(accountId)
          .then(() => console.log(`[manualTransferSync] account#${accountId} session recovered`))
          .catch((reloginErr) => console.warn(`[manualTransferSync] account#${accountId} re-login failed: ${reloginErr.message}`));
      }
    }

    // 3. 补入账:已 success 且底层订单已确认、但账本还没记的单(严格闸门放行后记账,幂等)。
    await creditProvenSuccesses();
    await alertStuckUncredited();

    // 4. Time out only after the confirmation attempts above.
    await failTimedOutTransfers();
  } finally {
    _running = false;
  }
}

async function reconcileSmsConfirmedTransfers() {
  const [rows] = await pool.execute(
    `SELECT mt.id AS transfer_id,
            i.id, i.parsed_ref, i.parsed_amount, i.received_at
       FROM gpo_manual_transfers mt
       JOIN gcash_sms_inbox i ON i.id = mt.gcash_inbox_id
      WHERE LOWER(mt.status)='processing'
        AND i.msg_type='topup'
        AND i.gpo_credited=1
      ORDER BY mt.id ASC
      LIMIT 100`
  );
  for (const row of rows) {
    try {
      const ok = await manualTransfers.confirmCashOutBySms(pool, row.transfer_id, row);
      if (ok) console.log(`[manualTransferSync] transfer#${row.transfer_id} confirmed success via claimed sms#${row.id}`);
    } catch (err) {
      console.warn(`[manualTransferSync] transfer#${row.transfer_id} sms confirmation reconcile failed: ${err.message}`);
    }
  }
}

// 有待确认的单但账号会话失效且自动重登失败 → 查收被卡,告警请人工登录(每账号 2h 一次)。
const _sessionAlertAt = new Map();
function alertSessionBlocked(accountId, pendingCount, reason) {
  const last = _sessionAlertAt.get(accountId) || 0;
  if (Date.now() - last < 2 * 60 * 60 * 1000) return;
  _sessionAlertAt.set(accountId, Date.now());
  telegramNotify.notifyAdmin('manual_transfer_session_blocked',
    `⚠️ 内充/出款查收受阻\n账号#${accountId} (${pendingCount} 笔待确认)\n原因: 会话失效且自动重登失败,请一键登录`
  ).catch(() => {});
  console.warn(`[manualTransferSync] account#${accountId} 查收受阻已告警(${pendingCount} 笔待确认)`);
}

// 已 success 却迟迟拿不到底层订单证据的单:告警一次提醒人工核对(进程内去重)。
const _stuckAlerted = new Set();
async function alertStuckUncredited() {
  const [rows] = await pool.execute(
    `SELECT mt.id, mt.protocol_account_id, mt.order_no, mt.amount
       FROM gpo_manual_transfers mt
      WHERE LOWER(mt.status) = 'success'
        AND mt.gpo_receipt_json LIKE '%GCASHOUT%'
        AND mt.created_at BETWEEN DATE_SUB(NOW(), INTERVAL 24 HOUR) AND DATE_SUB(NOW(), INTERVAL 30 MINUTE)
        AND NOT EXISTS (SELECT 1 FROM protocol_account_ledger l
                         WHERE l.ref_type='manual_cashout' AND l.ref_id=mt.id)
      ORDER BY mt.id ASC
      LIMIT 20`
  );
  for (const r of rows) {
    if (_stuckAlerted.has(r.id)) continue;
    _stuckAlerted.add(r.id);
    telegramNotify.notifyAdmin('manual_transfer_uncredited',
      `⚠️ 内充已成功但未入账\n单#${r.id} 账号#${r.protocol_account_id} · ₱${r.amount}\n原因: 超30分钟无 GPO 底层订单确认,请人工核对`
    ).catch(() => {});
    console.warn(`[manualTransferSync] transfer#${r.id} success but uncredited >30min — alerted for manual review`);
  }
}

async function creditProvenSuccesses() {
  const [rows] = await pool.execute(
    `SELECT mt.id
       FROM gpo_manual_transfers mt
       JOIN gpo_account_orders o
         ON o.protocol_account_id = mt.protocol_account_id AND o.order_no = mt.order_no
      WHERE LOWER(mt.status) = 'success'
        AND mt.gpo_receipt_json LIKE '%GCASHOUT%'
        AND mt.created_at > DATE_SUB(NOW(), INTERVAL 24 HOUR)
        AND LOWER(o.status) IN ('completed','complete','success','successful','done','paid','posted','approved','confirmed','1')
        AND NOT EXISTS (SELECT 1 FROM protocol_account_ledger l
                         WHERE l.ref_type='manual_cashout' AND l.ref_id=mt.id)
      ORDER BY mt.id ASC
      LIMIT 50`
  );
  for (const row of rows) {
    try {
      const credited = await manualTransfers.creditCashOutSuccess(pool, row.id);
      if (credited) console.log(`[manualTransferSync] transfer#${row.id} credited after GPO order confirmation`);
    } catch (err) {
      console.warn(`[manualTransferSync] transfer#${row.id} deferred credit failed: ${err.message}`);
    }
  }
}

async function failTimedOutTransfers() {
  // No order_no → nothing to poll directly. Keep it long enough for order-list
  // reconciliation to match a slow GPO completion back to this local row.
  const [noRef] = await pool.execute(
    `UPDATE gpo_manual_transfers
        SET status='failed',
            updated_at=NOW()
      WHERE LOWER(status)='processing'
        AND (order_no IS NULL OR order_no = '')
        AND created_at < DATE_SUB(NOW(), INTERVAL ? MINUTE)`,
    [HARD_TIMEOUT_MINUTES]
  );
  if (noRef.affectedRows > 0) {
    console.warn(`[manualTransferSync] failed ${noRef.affectedRows} manual orders without order_no after ${HARD_TIMEOUT_MINUTES}min`);
  }

  // Has order_no but GPO still hasn't confirmed after the hard limit.
  const [hard] = await pool.execute(
    `UPDATE gpo_manual_transfers
        SET status='failed',
            updated_at=NOW()
      WHERE LOWER(status)='processing'
        AND order_no IS NOT NULL AND order_no <> ''
        AND created_at < DATE_SUB(NOW(), INTERVAL ? MINUTE)`,
    [HARD_TIMEOUT_MINUTES]
  );
  if (hard.affectedRows > 0) {
    console.warn(`[manualTransferSync] failed ${hard.affectedRows} unconfirmed manual orders after ${HARD_TIMEOUT_MINUTES}min`);
  }
}

function start() {
  _startedAt = new Date();
  setInterval(() => syncOnce().catch((err) => console.error('[manualTransferSync] error:', err.message)), INTERVAL_MS);
  console.log(`[manualTransferSync] Scheduler started (interval: ${Math.round(INTERVAL_MS / 1000)}s)`);
  setTimeout(() => syncOnce().catch(() => {}), 15_000);
}

module.exports = {
  start,
  syncOnce,
  getStatus: () => ({
    started_at: _startedAt,
    running: _running,
    interval_ms: INTERVAL_MS,
    hard_timeout_minutes: HARD_TIMEOUT_MINUTES,
  }),
};
