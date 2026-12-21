'use strict';

/**
 * PGPay / GlobalPay Merchant API Provider
 *
 * Auth headers:
 *   x-api-key, x-timestamp, x-nonce, x-sign
 *
 * Signature:
 *   HMAC-SHA256 over sorted non-empty body params, then timestamp + nonce.
 *   Callback signature uses sorted non-empty payload params only.
 */

const crypto = require('crypto');

function trimBaseUrl(baseUrl) {
  // Strip trailing slash and any /api/merchant suffix so credential baseUrl
  // can be stored as either "https://host" or "https://host/api/merchant"
  // without causing doubled paths.
  return String(baseUrl || '').replace(/\/+$/, '').replace(/\/api\/merchant$/, '');
}

function buildSignString(body, timestamp, nonce) {
  const sorted = Object.keys(body || {})
    .filter(k => k !== 'sign' && body[k] !== undefined && body[k] !== null && body[k] !== '')
    .sort()
    .map(k => `${k}=${body[k]}`)
    .join('&');
  return [sorted, `timestamp=${timestamp}`, `nonce=${nonce}`].filter(Boolean).join('&');
}

function sign(body, timestamp, nonce, secret) {
  return crypto.createHmac('sha256', String(secret)).update(buildSignString(body, timestamp, nonce)).digest('hex');
}

function buildCallbackSign(payload, secret) {
  const raw = Object.keys(payload || {})
    .filter(k => k !== 'sign' && payload[k] !== undefined && payload[k] !== null && payload[k] !== '')
    .sort()
    .map(k => `${k}=${payload[k]}`)
    .join('&');
  return crypto.createHmac('sha256', String(secret)).update(raw).digest('hex');
}

function verifyCallback(payload, secret) {
  const received = payload?.sign;
  if (!received || !secret) return false;
  const expected = buildCallbackSign(payload, secret);
  return String(received).toLowerCase() === expected.toLowerCase();
}

function buildHeaders(creds, body = {}) {
  const timestamp = Math.floor(Date.now() / 1000).toString();
  const nonce = crypto.randomBytes(12).toString('hex');
  return {
    'Content-Type': 'application/json',
    'x-api-key': creds.apiKey,
    'x-timestamp': timestamp,
    'x-nonce': nonce,
    'x-sign': sign(body, timestamp, nonce, creds.apiSecret),
  };
}

async function request(creds, method, path, body = null) {
  const url = trimBaseUrl(creds.baseUrl) + path;
  const options = {
    method,
    headers: buildHeaders(creds, body || {}),
  };
  if (body) options.body = JSON.stringify(body);

  const resp = await fetch(url, options);
  const text = await resp.text();
  let json;
  try { json = JSON.parse(text); } catch { json = { _raw: text }; }

  if (!resp.ok) {
    const err = new Error(`PGPay HTTP ${resp.status} on ${path}: ${text.slice(0, 200)}`);
    err.status = resp.status;
    err.body = json;
    throw err;
  }
  if (json.code !== 0) {
    const err = new Error(`PGPay error ${json.code}: ${json.message || 'unknown'}`);
    err.pgpayCode = json.code;
    err.body = json;
    throw err;
  }
  return json.data;
}

function normalizeMethod(value) {
  const v = String(value || '').trim().toUpperCase();
  if (!v) return 'GCASH';
  if (v === 'MAYABUS') return 'MAYA';
  return v;
}

function normalizeDepositMethod(value) {
  const method = normalizeMethod(value);
  // Keep ElitePay's merchant-facing method as GCash, but use PGPay's QRPH
  // collection route so payers receive a complete QR checkout page.
  return method === 'GCASH' ? 'QRPH' : method;
}

async function createDeposit(creds, order) {
  return request(creds, 'POST', '/api/merchant/payin/create', {
    merchantOrderNo: order.merchantOrderNo,
    countryCode: order.countryCode || creds.countryCode || 'PH',
    currency: order.currency || creds.currency || 'PHP',
    paymentMethod: normalizeDepositMethod(order.paymentMethod),
    amount: Number(order.amount),
    callbackUrl: order.callbackUrl || creds.depositCallbackUrl || undefined,
    returnUrl: order.returnUrl || undefined,
    remark: order.remark || undefined,
  });
}

async function queryDeposit(creds, merchantOrderNo) {
  return request(creds, 'POST', '/api/merchant/payin/query', { merchantOrderNo });
}

async function createPayout(creds, order) {
  return request(creds, 'POST', '/api/merchant/payout/create', {
    merchantOrderNo: order.merchantOrderNo,
    countryCode: order.countryCode || creds.countryCode || 'PH',
    currency: order.currency || creds.currency || 'PHP',
    paymentMethod: normalizeMethod(order.paymentMethod),
    amount: Number(order.amount),
    callbackUrl: order.callbackUrl || creds.payoutCallbackUrl || undefined,
    remark: order.remark || undefined,
    beneficiaryName: order.beneficiaryName || order.beneficiaryAccount,
    beneficiaryAccount: order.beneficiaryAccount,
    beneficiaryBank: order.beneficiaryBank || undefined,
    beneficiaryBankCode: order.beneficiaryBankCode || undefined,
  });
}

async function queryPayout(creds, merchantOrderNo) {
  return request(creds, 'POST', '/api/merchant/payout/query', { merchantOrderNo });
}

async function getBalance(creds, currency = null) {
  const path = currency ? `/api/merchant/balance/${encodeURIComponent(String(currency).toUpperCase())}` : '/api/merchant/balance';
  return request(creds, 'GET', path);
}

function mapStatus(status) {
  const s = String(status || '').toLowerCase();
  if (s === 'success') return 'success';
  if (s === 'failed' || s === 'cancelled' || s === 'expired') return 'failed';
  if (s === 'manual') return 'manual';
  return null;
}

// ── Daily reconciliation ─────────────────────────────────────────────────────
// Shared reconciliation contract v1: amounts are 2dp strings, statuses are
// normalized to SUCCESS|FAIL|PENDING, match key = platformOrderNo. fullChecksum
// (last page only) = sha256 over ALL items sorted by platformOrderNo, each
// serialized "bizType|merchantOrderNo|platformOrderNo|status|amount|fee",
// joined by "\n".

function reconMoney(x) {
  return Number(x || 0).toFixed(2);
}

/** Recompute the contract fullChecksum over a merged item list (integrity check). */
function reconChecksum(items) {
  const lines = (items || [])
    .map((it) => ({
      key: it.platformOrderNo == null ? '' : String(it.platformOrderNo),
      mk: it.merchantOrderNo == null ? '' : String(it.merchantOrderNo),
      it,
    }))
    .sort((a, b) => {
      if (a.key < b.key) return -1;
      if (a.key > b.key) return 1;
      if (a.mk < b.mk) return -1;
      if (a.mk > b.mk) return 1;
      return a.it.bizType < b.it.bizType ? -1 : a.it.bizType > b.it.bizType ? 1 : 0;
    })
    .map(({ key, mk, it }) =>
      [it.bizType, mk, key, it.status, reconMoney(it.amount), reconMoney(it.fee)].join('|'));
  return crypto.createHash('sha256').update(lines.join('\n'), 'utf8').digest('hex');
}

/**
 * Pull the PGPay reconciliation statement for a business day, following all
 * pages until hasMore=false and merging every item. Verifies the returned
 * fullChecksum against a locally recomputed one and throws on mismatch.
 *
 * @param {object} creds  decrypted PGPay creds (apiKey/apiSecret/baseUrl)
 * @param {object} opts
 * @param {string} opts.bizDate  'YYYY-MM-DD'
 * @param {'payin'|'payout'|'all'} [opts.bizType='all']
 * @param {string|null} [opts.cursor=null]  starting cursor (usually null)
 * @param {number} [opts.limit=1000]
 * @returns {Promise<{bizDate,currency,summary,balance,items,fullChecksum}>}
 */
async function getReconStatement(creds, { bizDate, bizType = 'all', cursor = null, limit = 1000 } = {}) {
  if (!/^\d{4}-\d{2}-\d{2}$/.test(String(bizDate || ''))) throw new Error('bizDate must be YYYY-MM-DD');
  const items = [];
  let first = null;
  let fullChecksum = null;
  let nextCursor = cursor || null;
  let pages = 0;
  const MAX_PAGES = 100000;

  do {
    const body = { bizDate, bizType, limit };
    if (nextCursor) body.cursor = nextCursor;
    const data = await request(creds, 'POST', '/api/merchant/reconcile/statement', body);
    if (!first) first = data;
    if (Array.isArray(data.items)) for (const it of data.items) items.push(it);
    if (data.fullChecksum) fullChecksum = data.fullChecksum; // present on last page only
    const page = data.page || {};
    nextCursor = (page.hasMore && page.cursor) ? page.cursor : null;
    if (++pages > MAX_PAGES) throw new Error('PGPay reconcile statement exceeded max pages');
  } while (nextCursor);

  // Integrity: the merged item set must reproduce the reported fullChecksum.
  if (fullChecksum) {
    const computed = reconChecksum(items);
    if (computed !== String(fullChecksum).toLowerCase()) {
      throw new Error(`PGPay reconcile fullChecksum mismatch: reported ${fullChecksum}, computed ${computed}`);
    }
  }

  return {
    bizDate: (first && first.bizDate) || bizDate,
    currency: (first && first.currency) || creds.currency || 'PHP',
    summary: (first && first.summary) || {},
    balance: (first && first.balance) || {},
    items,
    fullChecksum: fullChecksum || null,
  };
}

module.exports = {
  buildSignString,
  sign,
  buildCallbackSign,
  verifyCallback,
  createDeposit,
  queryDeposit,
  createPayout,
  queryPayout,
  getBalance,
  getReconStatement,
  reconChecksum,
  mapPayoutStatus: mapStatus,
  mapDepositStatus: mapStatus,
};
