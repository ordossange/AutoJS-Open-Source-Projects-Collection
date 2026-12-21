'use strict';

/**
 * Reconciliation diff engine (READ-ONLY on all money tables).
 * -----------------------------------------------------------
 * Given a counterparty + direction + business day, this service builds the
 * LOCAL statement and (for upstream) the REMOTE statement, runs the four
 * comparison dimensions from the design doc §五, and persists the result:
 *
 *   - upsert one `gateway_recon_batch` per unique (counterparty, direction,
 *     biz_date) — re-runs delete the batch's old `gateway_recon_diff` rows and
 *     re-insert;
 *   - one `gateway_recon_diff` per per-order discrepancy;
 *   - batch status: balanced | diff | error, plus diff_count.
 *
 * Four dimensions:
 *   ① per-order: full-outer-join terminal items on platformOrderNo (fallback
 *      merchantOrderNo) -> STATUS_MISMATCH / AMOUNT_MISMATCH / FEE_MISMATCH /
 *      LOCAL_ONLY / REMOTE_ONLY. PENDING on either side is skipped (in-flight).
 *   ② summary: compare payin/payout SUCCESS+FAIL count/amount.
 *   ③ fee: per-order FEE_MISMATCH + summary fee (folded into ① and ②).
 *   ④ balance: both-side net-movement (from summaries) equality; snapshots kept.
 *
 * The ONLY tables written are recon_*. All order/balance reads are SELECT-only.
 *
 * Two entry points:
 *   runUpstream(bizDate, {providerCode})  — compare paygpo's pgpay-routed orders
 *     (LOCAL, cross-merchant, provider_code filter) against PGPay's statement
 *     (REMOTE, pulled via pgpay.provider.getReconStatement).
 *   runDownstream(merchantId, bizDate)    — self-record a single merchant's
 *     statement. We do NOT hold the merchant's own ledger, so no remote pull /
 *     diffing happens here; the batch records our side + summary only.
 */

const crypto = require('crypto');
const db = require('../config/db');
const { buildStatement } = require('./reconStatement.service');
const { loadPgpayCreds } = require('./pgpayDispatch.service');
const pgpay = require('../providers/payment/pgpay.provider');

const MANILA_FMT = "'%Y-%m-%dT%H:%i:%s+08:00'";
const COLLECT_LIMIT = 5000;
const MAX_PAGES = 100000;
const MONEY_EPS = 0.005; // half a cent — amounts are 2dp

// ── helpers ──────────────────────────────────────────────────────────────────

function money(x) {
  return Number(x || 0).toFixed(2);
}

/** Format a Date's UTC+8 (Manila) calendar date as 'YYYY-MM-DD'. */
function manilaYmd(date) {
  const shifted = new Date(date.getTime() + 8 * 3600 * 1000);
  const y = shifted.getUTCFullYear();
  const m = String(shifted.getUTCMonth() + 1).padStart(2, '0');
  const d = String(shifted.getUTCDate()).padStart(2, '0');
  return `${y}-${m}-${d}`;
}

/** [bizDate 00:00, bizDate+1 00:00) as Manila-local 'YYYY-MM-DD HH:MM:SS' strings. */
function dayWindow(bizDate) {
  if (!/^\d{4}-\d{2}-\d{2}$/.test(String(bizDate || ''))) throw new Error('bizDate must be YYYY-MM-DD');
  const dayStart = `${bizDate} 00:00:00`;
  const end = new Date(`${bizDate}T00:00:00+08:00`);
  end.setUTCDate(end.getUTCDate() + 1);
  const dayEnd = `${manilaYmd(end)} 00:00:00`;
  return { dayStart, dayEnd };
}

function scopeTypes(bizType) {
  if (bizType === 'payin') return ['payin'];
  if (bizType === 'payout') return ['payout'];
  return ['payin', 'payout'];
}

function emptyBucket() {
  return {
    SUCCESS: { count: 0, amount: '0.00', fee: '0.00' },
    FAIL: { count: 0, amount: '0.00', fee: '0.00' },
    PENDING: { count: 0, amount: '0.00', fee: '0.00' },
  };
}

/** Build a contract `summary` object from a flat item list. */
function summarize(items, bizType) {
  const types = scopeTypes(bizType);
  const acc = {};
  for (const t of types) acc[t] = { SUCCESS: { c: 0, a: 0, f: 0 }, FAIL: { c: 0, a: 0, f: 0 }, PENDING: { c: 0, a: 0, f: 0 } };
  for (const it of items) {
    const b = acc[it.bizType];
    if (!b || !b[it.status]) continue;
    b[it.status].c += 1;
    b[it.status].a += Number(it.amount || 0);
    b[it.status].f += Number(it.fee || 0);
  }
  const out = {};
  for (const t of types) {
    out[t] = emptyBucket();
    for (const s of ['SUCCESS', 'FAIL', 'PENDING']) {
      out[t][s] = { count: acc[t][s].c, amount: money(acc[t][s].a), fee: money(acc[t][s].f) };
    }
  }
  return out;
}

/** Net movement into balance from a summary (same formula both sides). */
function netMovement(summary) {
  const g = (t, s, f) => Number((summary && summary[t] && summary[t][s] && summary[t][s][f]) || 0);
  const payinNet = g('payin', 'SUCCESS', 'amount') - g('payin', 'SUCCESS', 'fee');
  const payoutNet = g('payout', 'SUCCESS', 'amount') + g('payout', 'SUCCESS', 'fee');
  return payinNet - payoutNet;
}

// ── statement collectors ─────────────────────────────────────────────────────

/**
 * LOCAL statement for a single merchant (downstream): reuse the shared
 * reconStatement.service.buildStatement and follow its cursor to merge all
 * pages into one flat item list.
 */
async function collectLocalStatement(merchantId, bizDate, bizType = 'all') {
  const items = [];
  let first = null;
  let fullChecksum = null;
  let cursor = null;
  let pages = 0;
  do {
    const data = await buildStatement(merchantId, bizDate, bizType, cursor, COLLECT_LIMIT);
    if (!first) first = data;
    for (const it of data.items) items.push(it);
    if (data.fullChecksum) fullChecksum = data.fullChecksum;
    cursor = (data.page && data.page.hasMore && data.page.cursor) ? data.page.cursor : null;
    if (++pages > MAX_PAGES) throw new Error('local statement exceeded max pages');
  } while (cursor);
  return {
    bizDate,
    currency: (first && first.currency) || 'PHP',
    summary: (first && first.summary) || summarize(items, bizType),
    balance: (first && first.balance) || {},
    items,
    fullChecksum,
  };
}

/**
 * LOCAL statement for the UPSTREAM direction: all paygpo orders routed to the
 * given provider (`provider_code`), across ALL merchants, normalized to the same
 * contract shape. buildStatement is per-merchant and has no provider filter, so
 * this is a dedicated READ-ONLY aggregate (see deviation note in the task
 * report). Terminal orders are bucketed by completion time, PENDING by creation
 * time, in the Manila day window.
 */
async function collectUpstreamLocalStatement(bizDate, providerCode, bizType = 'all') {
  const { dayStart, dayEnd } = dayWindow(bizDate);
  const types = scopeTypes(bizType);
  const items = [];

  if (types.includes('payin')) {
    const finAnchor = "COALESCE(o.completed_at, o.updated_at, o.created_at)";
    const [rows] = await db.query(
      `SELECT 'payin' AS bizType, o.id AS id,
              o.merchant_order_no AS merchantOrderNo,
              o.provider_order_id AS platformOrderNo,
              CASE WHEN o.status='success' THEN 'SUCCESS'
                   WHEN o.status IN ('failed','expired','cancelled') THEN 'FAIL'
                   ELSE 'PENDING' END AS status,
              o.amount AS amount, o.fee_amount AS fee,
              CASE WHEN o.status IN ('success','failed','expired','cancelled')
                   THEN DATE_FORMAT(o.completed_at, ${MANILA_FMT})
                   ELSE NULL END AS finishedAt,
              DATE_FORMAT(o.created_at, ${MANILA_FMT}) AS createdAt
         FROM gateway_payment_orders o
        WHERE o.provider_code = ?
          AND (
            ( o.status IN ('success','failed','expired','cancelled')
              AND ${finAnchor} >= ?
              AND ${finAnchor} <  ? )
            OR
            ( o.status IN ('pending','processing')
              AND o.created_at >= ?
              AND o.created_at <  ? )
          )`,
      [providerCode, dayStart, dayEnd, dayStart, dayEnd]
    );
    for (const r of rows) items.push(mapAggRow(r));
  }

  if (types.includes('payout')) {
    const [rows] = await db.query(
      `SELECT 'payout' AS bizType, t.id AS id,
              t.merchant_order_no AS merchantOrderNo,
              t.provider_order_id AS platformOrderNo,
              CASE WHEN t.status='success' THEN 'SUCCESS'
                   WHEN t.status IN ('failed','cancelled') THEN 'FAIL'
                   ELSE 'PENDING' END AS status,
              t.amount AS amount, t.fee AS fee,
              CASE WHEN t.status IN ('success','failed','cancelled')
                   THEN DATE_FORMAT(t.finished_at, ${MANILA_FMT})
                   ELSE NULL END AS finishedAt,
              DATE_FORMAT(t.created_at, ${MANILA_FMT}) AS createdAt
         FROM gateway_payout_tasks t
        WHERE t.provider_code = ?
          AND (
            ( t.status IN ('success','failed','cancelled')
              AND t.finished_at >= ?
              AND t.finished_at <  ? )
            OR
            ( t.status IN ('pending','running','submitted','manual')
              AND t.created_at >= ?
              AND t.created_at <  ? )
          )`,
      [providerCode, dayStart, dayEnd, dayStart, dayEnd]
    );
    for (const r of rows) items.push(mapAggRow(r));
  }

  return {
    bizDate,
    currency: 'PHP',
    summary: summarize(items, bizType),
    // paygpo's balance held AT the upstream is not in local tables; the remote
    // statement carries the authoritative snapshot. Left empty on purpose.
    balance: {},
    items,
    fullChecksum: pgpay.reconChecksum(items),
  };
}

function mapAggRow(r) {
  return {
    bizType: r.bizType,
    merchantOrderNo: r.merchantOrderNo,
    platformOrderNo: r.platformOrderNo,
    status: r.status,
    amount: money(r.amount),
    fee: money(r.fee),
    finishedAt: r.finishedAt || null,
    createdAt: r.createdAt,
  };
}

// ── dimension ①: per-order diff ──────────────────────────────────────────────

function isTerminal(it) {
  return it.status === 'SUCCESS' || it.status === 'FAIL';
}

function keyOf(it) {
  const pk = it.platformOrderNo == null ? '' : String(it.platformOrderNo);
  if (pk) return `${it.bizType}::P::${pk}`;
  const mk = it.merchantOrderNo == null ? '' : String(it.merchantOrderNo);
  return `${it.bizType}::M::${mk}`;
}

function diffRow(diffType, local, remote) {
  const ref = local || remote;
  return {
    biz_type: ref.bizType,
    diff_type: diffType,
    merchant_order_no: (ref.merchantOrderNo == null ? null : String(ref.merchantOrderNo)),
    platform_order_no: (ref.platformOrderNo == null ? null : String(ref.platformOrderNo)),
    local_status: local ? local.status : null,
    remote_status: remote ? remote.status : null,
    local_amount: local ? money(local.amount) : null,
    remote_amount: remote ? money(remote.amount) : null,
    local_fee: local ? money(local.fee) : null,
    remote_fee: remote ? money(remote.fee) : null,
  };
}

/** Full-outer-join terminal items on the match key; classify each. */
function classify(localItems, remoteItems) {
  const lmap = new Map();
  const rmap = new Map();
  for (const it of localItems) if (isTerminal(it)) lmap.set(keyOf(it), it);
  for (const it of remoteItems) if (isTerminal(it)) rmap.set(keyOf(it), it);

  const diffs = [];
  const keys = new Set([...lmap.keys(), ...rmap.keys()]);
  for (const k of keys) {
    const l = lmap.get(k);
    const r = rmap.get(k);
    if (l && r) {
      if (l.status !== r.status) {
        diffs.push(diffRow('STATUS_MISMATCH', l, r));
      } else if (money(l.amount) !== money(r.amount)) {
        diffs.push(diffRow('AMOUNT_MISMATCH', l, r));
      } else if (money(l.fee) !== money(r.fee)) {
        diffs.push(diffRow('FEE_MISMATCH', l, r));
      }
      // else MATCHED — no diff row
    } else if (l) {
      diffs.push(diffRow('LOCAL_ONLY', l, null));
    } else {
      diffs.push(diffRow('REMOTE_ONLY', null, r));
    }
  }
  return diffs;
}

// ── dimension ②: summary compare ─────────────────────────────────────────────

function compareSummaries(localSummary, remoteSummary) {
  const details = [];
  for (const t of ['payin', 'payout']) {
    const lb = (localSummary && localSummary[t]) || null;
    const rb = (remoteSummary && remoteSummary[t]) || null;
    if (!lb && !rb) continue;
    for (const s of ['SUCCESS', 'FAIL']) {
      const l = (lb && lb[s]) || { count: 0, amount: '0.00', fee: '0.00' };
      const r = (rb && rb[s]) || { count: 0, amount: '0.00', fee: '0.00' };
      const countMatch = Number(l.count || 0) === Number(r.count || 0);
      const amountMatch = money(l.amount) === money(r.amount);
      const feeMatch = money(l.fee) === money(r.fee);
      if (!countMatch || !amountMatch || !feeMatch) {
        details.push({
          bizType: t, status: s,
          localCount: Number(l.count || 0), remoteCount: Number(r.count || 0),
          localAmount: money(l.amount), remoteAmount: money(r.amount),
          localFee: money(l.fee), remoteFee: money(r.fee),
        });
      }
    }
  }
  return { match: details.length === 0, details };
}

// ── dimension ④: balance / net-movement ──────────────────────────────────────

function buildBalanceJson(local, remote) {
  const ln = netMovement(local.summary);
  const j = {
    local: { summaryNet: money(ln), snapshot: (local.balance && Object.keys(local.balance).length ? local.balance : null) },
  };
  if (remote) {
    const rn = netMovement(remote.summary);
    j.remote = { summaryNet: money(rn), snapshot: (remote.balance && Object.keys(remote.balance).length ? remote.balance : null) };
    j.netMatch = Math.abs(ln - rn) < MONEY_EPS;
  } else {
    j.note = 'downstream self-record: remote statement not pulled (merchant ledger not held)';
  }
  return j;
}

// ── persistence (recon_* only, transactional) ────────────────────────────────

function js(v) {
  return v == null ? null : JSON.stringify(v);
}

async function persistBatch(batch) {
  const {
    counterparty, direction, bizDate, currency,
    localSummary, remoteSummary, balanceJson,
    diffs, localChecksum, remoteChecksum, status, errorMessage,
  } = batch;

  const conn = await db.getConnection();
  try {
    await conn.beginTransaction();
    const [res] = await conn.query(
      `INSERT INTO gateway_recon_batch
         (counterparty, direction, biz_date, currency,
          local_summary_json, remote_summary_json, balance_json,
          diff_count, status, local_checksum, remote_checksum, error_message,
          started_at, finished_at)
       VALUES (?,?,?,?,?,?,?,?,?,?,?,?, NOW(), NOW())
       ON DUPLICATE KEY UPDATE
         id = LAST_INSERT_ID(id),
         currency = VALUES(currency),
         local_summary_json = VALUES(local_summary_json),
         remote_summary_json = VALUES(remote_summary_json),
         balance_json = VALUES(balance_json),
         diff_count = VALUES(diff_count),
         status = VALUES(status),
         local_checksum = VALUES(local_checksum),
         remote_checksum = VALUES(remote_checksum),
         error_message = VALUES(error_message),
         finished_at = VALUES(finished_at)`,
      [
        counterparty, direction, bizDate, currency || 'PHP',
        js(localSummary), js(remoteSummary), js(balanceJson),
        (diffs ? diffs.length : 0), status, localChecksum || null, remoteChecksum || null,
        errorMessage || null,
      ]
    );
    const batchId = res.insertId;

    // Idempotent re-run: drop this batch's previous diff rows, re-insert fresh.
    await conn.query('DELETE FROM gateway_recon_diff WHERE batch_id = ?', [batchId]);

    if (diffs && diffs.length) {
      const placeholders = [];
      const values = [];
      for (const d of diffs) {
        placeholders.push('(?,?,?,?,?,?,?,?,?,?,?)');
        values.push(
          batchId, d.biz_type, d.diff_type, d.merchant_order_no, d.platform_order_no,
          d.local_status, d.remote_status, d.local_amount, d.remote_amount, d.local_fee, d.remote_fee
        );
      }
      await conn.query(
        `INSERT INTO gateway_recon_diff
           (batch_id, biz_type, diff_type, merchant_order_no, platform_order_no,
            local_status, remote_status, local_amount, remote_amount, local_fee, remote_fee)
         VALUES ${placeholders.join(',')}`,
        values
      );
    }

    await conn.commit();
    return batchId;
  } catch (e) {
    try { await conn.rollback(); } catch (_) {}
    throw e;
  } finally {
    conn.release();
  }
}

// ── entry points ─────────────────────────────────────────────────────────────

/**
 * Upstream reconciliation against a payment provider (PGPay). Builds the local
 * cross-merchant statement, pulls the remote statement, diffs, persists.
 * @returns {Promise<{batchId,status,diffCount,diffs,summaryCompare?,counterparty,direction,bizDate,error?}>}
 */
async function runUpstream(bizDate, { providerCode = 'pgpay', bizType = 'all' } = {}) {
  const counterparty = providerCode;
  const direction = 'upstream';
  try {
    const local = await collectUpstreamLocalStatement(bizDate, providerCode, bizType);

    // System-level upstream credential (merchantId null → binding miss → fallback).
    const creds = await loadPgpayCreds(db, null, 'payout');
    if (!creds) throw new Error(`no active ${providerCode} credential`);

    const remote = await pgpay.getReconStatement(creds, { bizDate, bizType, limit: COLLECT_LIMIT });

    const diffs = classify(local.items, remote.items);
    const summaryCompare = compareSummaries(local.summary, remote.summary);
    const balanceJson = buildBalanceJson(local, remote);

    const status = (diffs.length > 0 || !summaryCompare.match || balanceJson.netMatch === false) ? 'diff' : 'balanced';

    const batchId = await persistBatch({
      counterparty, direction, bizDate,
      currency: remote.currency || local.currency,
      localSummary: local.summary, remoteSummary: remote.summary, balanceJson,
      diffs, localChecksum: local.fullChecksum, remoteChecksum: remote.fullChecksum, status,
    });

    return { batchId, status, diffCount: diffs.length, diffs, summaryCompare, counterparty, direction, bizDate };
  } catch (e) {
    const batchId = await persistBatch({
      counterparty, direction, bizDate, currency: 'PHP',
      localSummary: null, remoteSummary: null, balanceJson: null,
      diffs: [], localChecksum: null, remoteChecksum: null,
      status: 'error', errorMessage: e.message,
    }).catch(() => null);
    return { batchId, status: 'error', diffCount: 0, diffs: [], error: e.message, counterparty, direction, bizDate };
  }
}

/**
 * Downstream self-check for one merchant. We do NOT hold the merchant's own
 * ledger, so this records our side (local statement + summary) only; no remote
 * pull and no diff classification happen here. A full downstream diff would run
 * on the MERCHANT side (they pull POST /api/v1/reconcile/statement and compare).
 * @returns {Promise<{batchId,status,diffCount,diffs,counterparty,direction,bizDate,selfRecord?,error?}>}
 */
async function runDownstream(merchantId, bizDate, { bizType = 'all' } = {}) {
  const counterparty = `merchant:${merchantId}`;
  const direction = 'downstream';
  try {
    const local = await collectLocalStatement(merchantId, bizDate, bizType);
    const balanceJson = buildBalanceJson(local, null);

    const batchId = await persistBatch({
      counterparty, direction, bizDate, currency: local.currency,
      localSummary: local.summary, remoteSummary: null, balanceJson,
      diffs: [], localChecksum: local.fullChecksum, remoteChecksum: null,
      status: 'balanced',
    });

    return { batchId, status: 'balanced', diffCount: 0, diffs: [], counterparty, direction, bizDate, selfRecord: true };
  } catch (e) {
    const batchId = await persistBatch({
      counterparty, direction, bizDate, currency: 'PHP',
      localSummary: null, remoteSummary: null, balanceJson: null,
      diffs: [], localChecksum: null, remoteChecksum: null,
      status: 'error', errorMessage: e.message,
    }).catch(() => null);
    return { batchId, status: 'error', diffCount: 0, diffs: [], error: e.message, counterparty, direction, bizDate };
  }
}

module.exports = {
  runUpstream,
  runDownstream,
  // exported for tests / reuse
  classify,
  compareSummaries,
  netMovement,
  collectLocalStatement,
  collectUpstreamLocalStatement,
};
