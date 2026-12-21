'use strict';

/**
 * Periodically fetch GPO wallet history (内充记录) for accounts that are
 * already logged in, and persist to gpo_account_orders for reconciliation.
 *
 * Reconciliation never justifies a login on its own: an account with no live
 * session is skipped, not woken up. An idle account's fund-in history therefore
 * lags until its next real task logs it in — accepted deliberately, so GPO only
 * ever sees logins that have business behind them.
 */

const pool = require('../config/db');
const gpo  = require('../providers/gpo/gpo-api.provider');
const { clearSession } = require('../services/gpoProtocol.service');
const manualTransfers = require('../services/manualTransfer.service');

const INTERVAL_MS = parseInt(process.env.WALLET_SYNC_INTERVAL_MS || '3600000', 10); // 1 hour
const SESSION_TTL_MIN = 110; // GPO session ~2h; only read through ones still valid

function mapFundInStatus(row) {
  const raw = String(row.loanStatus ?? row.status ?? row.statusName ?? row.state ?? '').trim().toLowerCase();
  if (['1', 'completed', 'complete', 'success', 'successful', 'paid', 'posted', 'done'].includes(raw)) return 'Completed';
  if (['2', 'failed', 'fail', 'cancelled', 'canceled', 'expired', 'rejected', 'error'].includes(raw)) return 'Failed';
  return 'Pending';
}

// Build the fund-in timestamp. GPO's date fields are like "Jun 11, 2026"; the
// time fields (simppayTime / payTime / loanpayDateTime) are usually null but,
// when present, pin down the time-of-day. Returns the parsed Date plus a timeKey
// that feeds both the content-key dedup (order_at) and the synthetic order_no, so
// two same-day fund-ins that DO carry real times stay distinct instead of merging.
function fundInWhen(row) {
  const dateStr = row.simppayDate || row.loanpayDate || row.payDate || row.transDate || '';
  const timeStr = String(row.simppayTime || row.payTime || '').trim();
  const dtStr = row.loanpayDateTime
    ? String(row.loanpayDateTime)
    : (dateStr && timeStr ? `${dateStr} ${timeStr}` : dateStr);
  let orderAt = null;
  if (dtStr) {
    const d = new Date(dtStr);
    if (!isNaN(d.getTime())) orderAt = d;
  }
  const timeKey = (row.loanpayDateTime ? String(row.loanpayDateTime) : timeStr).replace(/[^a-zA-Z0-9]/g, '');
  return { orderAt, dateStr, timeKey };
}

async function saveFundInRecord(accountId, row) {
  const amount = Number(row.money ?? row.amount ?? 0);
  if (!amount) return false;
  const { orderAt, dateStr, timeKey } = fundInWhen(row);
  // Real GPO id when present; otherwise a stable synthetic key. Keep the no-time
  // form (fundin-<date>-<amount>) byte-identical to the legacy key so re-syncing an
  // old (timeless) record still maps to its existing row; only append the time
  // segment when GPO actually gives a time, so distinct same-day fund-ins that have
  // real times don't collide on one synthetic key.
  const dateKey = dateStr.replace(/[^a-zA-Z0-9]/g, '');
  let orderNo = row.transId || row.orderNo || row.loanId
    || `fundin-${dateKey}${timeKey ? '-' + timeKey : ''}-${amount}`;
  const status = mapFundInStatus(row);
  // Label all cash-ins uniformly as "Fund In" (no 711/ECPay/... channel suffix);
  // the raw payType stays in the spread receipt for reference. Keep the "Fund In"
  // prefix (with the space) — dedup/cleanup match on order_type LIKE 'Fund In%'.
  const receipt = { ...row, _type: 'fundin' };

  // GPO 返回的 transId 两次抓取间可能不同 → 以它做键会每次抓取都插一行新记录(重复)。
  // 用内容键(账号+金额+入账时间)找已存在的 Fund In 行,有则沿用旧 order_no 覆盖更新,不再另插;
  // 手动订单表按同一 order_no 去重,也随之不再重复。
  if (orderAt) {
    const [[dup]] = await pool.execute(
      `SELECT order_no FROM gpo_account_orders
        WHERE protocol_account_id=? AND order_type LIKE 'Fund In%'
          AND ABS(amount-?)<0.01 AND order_at=?
        ORDER BY id ASC LIMIT 1`,
      [accountId, amount, orderAt]
    );
    if (dup?.order_no) orderNo = dup.order_no;
  }

  await pool.execute(
    `INSERT INTO gpo_account_orders
      (protocol_account_id, order_no, order_type, amount, status, order_at, raw_json, synced_at)
     VALUES (?,?,?,?,?,?,?,NOW())
     ON DUPLICATE KEY UPDATE
       order_type=VALUES(order_type),
       amount=VALUES(amount),
       status=VALUES(status),
       order_at=COALESCE(VALUES(order_at), order_at),
       raw_json=VALUES(raw_json),
       synced_at=NOW()`,
    [accountId, orderNo, 'Fund In', amount, status, orderAt, JSON.stringify(receipt)]
  );

  if (status === 'Completed') {
    await manualTransfers.saveManualTransfer(pool, {
      protocolAccountId: accountId,
      orderNo,
      receiverNo: '',
      receiverName: 'Fund In',
      amount,
      status: 'success',
      receipt,
    });
  }
  return true;
}

async function syncAll() {
  const [accounts] = await pool.execute(
    `SELECT a.id, a.gpo_session_token, a.mobile_no,
            b.gpo_device_id, b.gpo_app_version, b.gpo_lat, b.gpo_lng
     FROM gpo_protocol_accounts a
     LEFT JOIN cloud_phone_bindings b ON b.protocol_account_id = a.id AND b.status='active' AND b.gpo_device_id IS NOT NULL
     WHERE a.status='active'
       AND a.gpo_session_token IS NOT NULL
       AND a.gpo_session_at IS NOT NULL
       AND a.gpo_session_at > DATE_SUB(NOW(), INTERVAL ? MINUTE)
     LIMIT 50`,
    [SESSION_TTL_MIN]
  );
  if (!accounts.length) return;

  for (const acc of accounts) {
    try {
      const opts = {
        deviceId: acc.gpo_device_id || undefined,
        appVersion: acc.gpo_app_version || undefined,
        lat: acc.gpo_lat || undefined,
        lng: acc.gpo_lng || undefined,
      };
      const data = await gpo.searchCreditsDeal(acc.gpo_session_token,
        { condition: '', current: '1', size: '15', timeSlot: '1', startTime: '', endTime: '', type: '1' }, opts);
      const records = Array.isArray(data) ? data : (data?.records || data?.list || []);
      for (const r of records) {
        await saveFundInRecord(acc.id, r).catch((err) => {
          console.warn(`[walletSync] account#${acc.id} fund-in save failed: ${err.message}`);
        });
      }
    } catch (e) {
      if (String(e.message).includes('not logged in') || String(e.body?.code) === '100005') {
        // Bookkeeping must never wake an account up: logging back in just to
        // read fund-in history is a login GPO sees with no business behind it.
        // Drop the dead session — the next real task logs in via ensureSession
        // and this job picks the account up again on the following sweep.
        await clearSession(acc.id).catch(() => {});
        console.log(`[walletSync] account#${acc.id} session expired; cleared, will resync after its next task`);
        continue;
      }
      console.error(`[walletSync] account#${acc.id}:`, e.message);
    }
  }
}

function start() {
  console.log(`[walletSync] started, syncing every ${INTERVAL_MS / 1000}s`);
  setInterval(() => syncAll().catch(e => console.error('[walletSync] error:', e.message)), INTERVAL_MS);
  setTimeout(() => syncAll().catch(() => {}), 10000);
}

module.exports = { start, syncAll, saveFundInRecord, mapFundInStatus };
