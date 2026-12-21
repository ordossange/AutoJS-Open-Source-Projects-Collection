'use strict';

/**
 * Reconciliation statement service (shared, read-only)
 * ----------------------------------------------------
 * Builds the v1 reconciliation "statement" data contract for a single merchant
 * and business day, aggregating from:
 *   - gateway_payment_orders        (payin)
 *   - gateway_payout_tasks          (payout)
 *   - gateway_merchant_balances     (period-end balance snapshot)
 *
 * This service is intentionally self-contained: it is reused by both the
 * downstream merchant endpoint (POST /api/v1/reconcile/statement) and, later,
 * by the upstream self-check against PGPay.
 *
 * READ-ONLY: it never writes to any order / balance / ledger table.
 *
 * ---- Shared contract v1 (must match PGPay side) --------------------------
 * - Amounts: 2-decimal STRING, major units, e.g. "100.00" (never floats).
 * - Status normalized to SUCCESS | FAIL | PENDING.
 * - Match key = platformOrderNo (== paygpo provider_order_id); merchantOrderNo
 *   is the fallback.
 * - bizDate window = [bizDate 00:00, bizDate+1 00:00) in Asia/Manila (+08:00).
 *   Stored datetimes are ALREADY Manila-local (pool timezone '+08:00'; see
 *   telegramNotify.service dayRange, which filters the same way), so the window
 *   bounds are plain Manila-local strings compared DIRECTLY against the columns —
 *   no CONVERT_TZ (that would double-shift +8h). Emitted timestamps use MANILA_FMT
 *   which appends the '+08:00' label to the raw wall-clock value.
 * - Terminal orders (SUCCESS/FAIL) bucketed by COMPLETION time
 *   (payin: completed_at; payout: finished_at). PENDING orders are bucketed by
 *   creation time and listed separately (finishedAt = null).
 * - items sorted by (finishedAt, id) ascending; cursor = opaque base64 of the
 *   last row's (sortkey, bizType, id).
 * - fullChecksum: only on the last page. sha256 over ALL items sorted by
 *   platformOrderNo, each serialized as
 *   "bizType|merchantOrderNo|platformOrderNo|status|amount|fee", joined by "\n".
 */

const crypto = require('crypto');
const db = require('../config/db');

const DEFAULT_LIMIT = 1000;
const MAX_LIMIT = 5000;

// Sentinel sortkey for PENDING rows (no finishedAt) so they sort first while
// keeping a NULL-free, lexicographically-orderable compound cursor key.
const PENDING_SORTKEY = '1000-01-01T00:00:00+08:00';

const MANILA_FMT = "'%Y-%m-%dT%H:%i:%s+08:00'";

/**
 * Per-table SELECT producing normalized statement rows for one biz day.
 * finishedAt/createdAt are pre-formatted as Manila ISO8601 strings; sortkey is
 * COALESCE(finishedAt, sentinel) so the compound cursor never sees NULL.
 *
 * @param {'payin'|'payout'} bizType
 * @returns {string} SQL SELECT (no trailing semicolon), with 5 placeholders:
 *   merchant_id, dayStart, dayEnd, dayStart, dayEnd
 */
function subquery(bizType) {
  if (bizType === 'payin') {
    // gateway_payment_orders: status ENUM(pending,processing,success,failed,expired,cancelled)
    // terminal completion anchor = COALESCE(completed_at, updated_at, created_at)
    const finAnchor = "COALESCE(o.completed_at, o.updated_at, o.created_at)";
    const finishedAtCol =
      `CASE WHEN o.status IN ('success','failed','expired','cancelled') ` +
      `THEN DATE_FORMAT(o.completed_at, ${MANILA_FMT}) ELSE NULL END`;
    return `
      SELECT
        'payin'                                   AS bizType,
        o.id                                      AS id,
        o.merchant_order_no                       AS merchantOrderNo,
        o.provider_order_id                       AS platformOrderNo,
        CASE
          WHEN o.status = 'success'                              THEN 'SUCCESS'
          WHEN o.status IN ('failed','expired','cancelled')      THEN 'FAIL'
          ELSE 'PENDING'
        END                                       AS status,
        o.amount                                  AS amount,
        o.fee_amount                              AS fee,
        ${finishedAtCol}                          AS finishedAt,
        DATE_FORMAT(o.created_at, ${MANILA_FMT}) AS createdAt
      FROM gateway_payment_orders o
      WHERE o.merchant_id = ?
        AND (
          ( o.status IN ('success','failed','expired','cancelled')
            AND ${finAnchor} >= ?
            AND ${finAnchor} <  ? )
          OR
          ( o.status IN ('pending','processing')
            AND o.created_at >= ?
            AND o.created_at <  ? )
        )
    `;
  }
  // payout: gateway_payout_tasks
  // status ENUM(pending,running,submitted,success,failed,manual,cancelled)
  // terminal completion anchor = finished_at
  const finishedAtCol =
    `CASE WHEN t.status IN ('success','failed','cancelled') ` +
    `THEN DATE_FORMAT(t.finished_at, ${MANILA_FMT}) ELSE NULL END`;
  return `
    SELECT
      'payout'                                  AS bizType,
      t.id                                      AS id,
      t.merchant_order_no                       AS merchantOrderNo,
      t.provider_order_id                       AS platformOrderNo,
      CASE
        WHEN t.status = 'success'                     THEN 'SUCCESS'
        WHEN t.status IN ('failed','cancelled')       THEN 'FAIL'
        ELSE 'PENDING'
      END                                       AS status,
      t.amount                                  AS amount,
      t.fee                                     AS fee,
      ${finishedAtCol}                          AS finishedAt,
      DATE_FORMAT(t.created_at, ${MANILA_FMT}) AS createdAt
    FROM gateway_payout_tasks t
    WHERE t.merchant_id = ?
      AND (
        ( t.status IN ('success','failed','cancelled')
          AND t.finished_at >= ?
          AND t.finished_at <  ? )
        OR
        ( t.status IN ('pending','running','submitted','manual')
          AND t.created_at >= ?
          AND t.created_at <  ? )
      )
  `;
}

/** Which biz types are in scope for the requested filter. */
function scopeTypes(bizType) {
  if (bizType === 'payin') return ['payin'];
  if (bizType === 'payout') return ['payout'];
  return ['payin', 'payout'];
}

/** Build the UNION-ALL inner SQL + bound params for the scoped biz types. */
function buildInner(types, merchantId, dayStart, dayEnd) {
  const parts = [];
  const params = [];
  for (const t of types) {
    parts.push(`( ${subquery(t)} )`);
    params.push(merchantId, dayStart, dayEnd, dayStart, dayEnd);
  }
  return { sql: parts.join('\n      UNION ALL\n'), params };
}

function money(x) {
  return Number(x || 0).toFixed(2);
}

function emptyBucket() {
  return {
    SUCCESS: { count: 0, amount: '0.00', fee: '0.00' },
    FAIL: { count: 0, amount: '0.00', fee: '0.00' },
    PENDING: { count: 0, amount: '0.00', fee: '0.00' },
  };
}

function encodeCursor(row) {
  const payload = JSON.stringify({
    s: row.finishedAt || PENDING_SORTKEY,
    b: row.bizType,
    i: Number(row.id),
  });
  return Buffer.from(payload, 'utf8').toString('base64');
}

function decodeCursor(cursor) {
  try {
    const obj = JSON.parse(Buffer.from(String(cursor), 'base64').toString('utf8'));
    if (obj && typeof obj.s === 'string' && (obj.b === 'payin' || obj.b === 'payout')
        && Number.isFinite(Number(obj.i))) {
      return { s: obj.s, b: obj.b, i: Number(obj.i) };
    }
  } catch (_) { /* fall through */ }
  return null;
}

/**
 * @param {number} merchantId
 * @param {string} bizDate   'YYYY-MM-DD'
 * @param {'payin'|'payout'|'all'} [bizType='all']
 * @param {string|null} [cursor=null]
 * @param {number} [limit=1000]
 * @returns {Promise<object>} the contract "data" object
 */
async function buildStatement(merchantId, bizDate, bizType = 'all', cursor = null, limit = DEFAULT_LIMIT) {
  const mid = Number(merchantId);
  if (!Number.isFinite(mid) || mid <= 0) throw new Error('invalid merchantId');
  if (!/^\d{4}-\d{2}-\d{2}$/.test(String(bizDate || ''))) throw new Error('bizDate must be YYYY-MM-DD');

  const bt = ['payin', 'payout', 'all'].includes(bizType) ? bizType : 'all';
  let lim = Number(limit);
  if (!Number.isFinite(lim) || lim <= 0) lim = DEFAULT_LIMIT;
  lim = Math.min(Math.floor(lim), MAX_LIMIT);

  const types = scopeTypes(bt);
  const dayStart = `${bizDate} 00:00:00`;
  // dayEnd = bizDate + 1 day, 00:00:00 (Manila local). Compute in JS to keep SQL simple.
  const dayEndDate = new Date(`${bizDate}T00:00:00+08:00`);
  dayEndDate.setUTCDate(dayEndDate.getUTCDate() + 1);
  const dayEnd = manilaYmd(dayEndDate) + ' 00:00:00';

  // ---- merchant currency (single-currency statement) ----
  const [[merchant]] = await db.query(
    'SELECT currency FROM gateway_merchants WHERE id=? LIMIT 1',
    [mid]
  );
  const currency = (merchant && merchant.currency) || 'PHP';

  // ---- summary (whole matched set, no pagination) ----
  const summaryInner = buildInner(types, mid, dayStart, dayEnd);
  const [summaryRows] = await db.query(
    `SELECT bizType, status,
            COUNT(*)               AS cnt,
            COALESCE(SUM(amount),0) AS amt,
            COALESCE(SUM(fee),0)    AS fee
       FROM ( ${summaryInner.sql} ) s
      GROUP BY bizType, status`,
    summaryInner.params
  );

  const summary = {};
  for (const t of types) summary[t] = emptyBucket();
  for (const r of summaryRows) {
    const bucket = summary[r.bizType];
    if (!bucket || !bucket[r.status]) continue;
    bucket[r.status] = { count: Number(r.cnt), amount: money(r.amt), fee: money(r.fee) };
  }

  // ---- items page (limit + 1 to detect hasMore) ----
  const itemsInner = buildInner(types, mid, dayStart, dayEnd);
  let whereCursor = '';
  const itemsParams = itemsInner.params.slice();
  const cur = cursor ? decodeCursor(cursor) : null;
  if (cur) {
    // NOTE: WHERE cannot reference the SELECT alias `sortkey`, so repeat the
    // COALESCE(finishedAt, sentinel) expression here. Compound-key resume for a
    // stable (sortkey, bizType, id) ascending order.
    const sk = `COALESCE(finishedAt, '${PENDING_SORTKEY}')`;
    whereCursor = `WHERE ( ${sk} > ?
                        OR (${sk} = ? AND bizType > ?)
                        OR (${sk} = ? AND bizType = ? AND id > ?) )`;
    itemsParams.push(cur.s, cur.s, cur.b, cur.s, cur.b, cur.i);
  }
  itemsParams.push(lim + 1);

  const [pageRows] = await db.query(
    `SELECT bizType, id, merchantOrderNo, platformOrderNo, status, amount, fee, finishedAt, createdAt,
            COALESCE(finishedAt, '${PENDING_SORTKEY}') AS sortkey
       FROM ( ${itemsInner.sql} ) u
       ${whereCursor}
      ORDER BY sortkey ASC, bizType ASC, id ASC
      LIMIT ?`,
    itemsParams
  );

  const hasMore = pageRows.length > lim;
  const kept = hasMore ? pageRows.slice(0, lim) : pageRows;

  const items = kept.map((r) => ({
    bizType: r.bizType,
    merchantOrderNo: r.merchantOrderNo,
    platformOrderNo: r.platformOrderNo,
    status: r.status,
    amount: money(r.amount),
    fee: money(r.fee),
    finishedAt: r.finishedAt || null,
    createdAt: r.createdAt,
  }));

  const pageCursor = hasMore && kept.length ? encodeCursor(kept[kept.length - 1]) : null;

  // ---- balance snapshot (period-end available/frozen) ----
  const [[bal]] = await db.query(
    `SELECT available_balance, frozen_balance,
            DATE_FORMAT(updated_at, ${MANILA_FMT}) AS snapshotAt
       FROM gateway_merchant_balances
      WHERE merchant_id=? AND currency=? LIMIT 1`,
    [mid, currency]
  );
  const balance = {
    [currency]: {
      available: money(bal && bal.available_balance),
      frozen: money(bal && bal.frozen_balance),
      snapshotAt: (bal && bal.snapshotAt) || null,
    },
  };

  // ---- fullChecksum: only on the last page ----
  let fullChecksum = null;
  if (!hasMore) {
    fullChecksum = await computeFullChecksum(types, mid, dayStart, dayEnd);
  }

  return {
    bizDate,
    currency,
    summary,
    balance,
    items,
    page: { cursor: pageCursor, hasMore },
    fullChecksum,
  };
}

/**
 * sha256 over ALL matched items sorted by platformOrderNo, each serialized as
 * "bizType|merchantOrderNo|platformOrderNo|status|amount|fee", joined by "\n".
 */
async function computeFullChecksum(types, merchantId, dayStart, dayEnd) {
  const inner = buildInner(types, merchantId, dayStart, dayEnd);
  const [rows] = await db.query(
    `SELECT bizType, merchantOrderNo, platformOrderNo, status, amount, fee
       FROM ( ${inner.sql} ) u`,
    inner.params
  );

  const lines = rows
    .map((r) => ({
      key: r.platformOrderNo == null ? '' : String(r.platformOrderNo),
      mk: r.merchantOrderNo == null ? '' : String(r.merchantOrderNo),
      r,
    }))
    // sort by platformOrderNo ascending (byte-wise), stable fallbacks for determinism
    .sort((a, b) => {
      if (a.key < b.key) return -1;
      if (a.key > b.key) return 1;
      if (a.mk < b.mk) return -1;
      if (a.mk > b.mk) return 1;
      return a.r.bizType < b.r.bizType ? -1 : a.r.bizType > b.r.bizType ? 1 : 0;
    })
    .map(({ key, mk, r }) =>
      [r.bizType, mk, key, r.status, money(r.amount), money(r.fee)].join('|')
    );

  return crypto.createHash('sha256').update(lines.join('\n'), 'utf8').digest('hex');
}

/** Format a Date's UTC+8 (Manila) calendar date as 'YYYY-MM-DD'. */
function manilaYmd(date) {
  const shifted = new Date(date.getTime() + 8 * 3600 * 1000);
  const y = shifted.getUTCFullYear();
  const m = String(shifted.getUTCMonth() + 1).padStart(2, '0');
  const d = String(shifted.getUTCDate()).padStart(2, '0');
  return `${y}-${m}-${d}`;
}

module.exports = { buildStatement };
