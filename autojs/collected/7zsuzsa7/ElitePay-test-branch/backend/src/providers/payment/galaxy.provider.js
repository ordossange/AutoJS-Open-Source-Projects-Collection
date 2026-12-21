'use strict';

/**
 * 銀河系統 (Galaxy) API Provider — Philippines
 *
 * Base URL : configurable per-credential (stored as creds.baseUrl)
 * Auth     : MD5 signature — non-empty params (excl. sign) sorted by key ASCII asc,
 *            formatted as key=val&...&key={secretKey}, then MD5 hex lowercase.
 *
 * Endpoints:
 *   getBalance    POST /api/me
 *   createDeposit POST /api/transfer
 *   createPayout  POST /api/daifu
 *   queryOrder    POST /api/query   (shared for deposit + payout)
 *
 * Callback format: FormData (application/x-www-form-urlencoded), respond "SUCCESS"
 * Callback status: 5=成功  3=失败
 * Query status:    0=error  1=waiting  2/6/10=in progress  3=failed  5=success
 */

const crypto = require('crypto');

// ── Signature ─────────────────────────────────────────────────────────────────

/**
 * Build MD5 sign. Empty strings are excluded; 0 is included.
 * Galaxy appends &key={secretKey} (not just &secretKey like Beidou).
 */
function buildSign(params, secretKey) {
  const sorted = Object.keys(params)
    .filter(k => k !== 'sign' && params[k] != null && params[k] !== '')
    .sort();
  const raw = sorted.map(k => `${k}=${params[k]}`).join('&') + `&key=${secretKey}`;
  return crypto.createHash('md5').update(raw, 'utf8').digest('hex');
}

/**
 * Verify an inbound callback signature.
 * Galaxy callbacks are FormData — all fields except sign are included (even empty strings).
 */
function verifyCallback(body, secretKey) {
  const received = body.sign;
  if (!received) return false;
  const params = { ...body };
  delete params.sign;
  const sorted = Object.keys(params).sort();
  const raw = sorted.map(k => `${k}=${params[k] ?? ''}`).join('&') + `&key=${secretKey}`;
  const expected = crypto.createHash('md5').update(raw, 'utf8').digest('hex');
  return received.toLowerCase() === expected.toLowerCase();
}

// ── HTTP ──────────────────────────────────────────────────────────────────────

async function post(baseUrl, path, params, secretKey) {
  const sign = buildSign(params, secretKey);
  const body = { ...params, sign };

  const resp = await fetch(baseUrl + path, {
    method:  'POST',
    headers: { 'Content-Type': 'application/json' },
    body:    JSON.stringify(body),
  });

  const text = await resp.text();
  let json;
  try { json = JSON.parse(text); } catch { json = { _raw: text }; }

  if (!resp.ok) {
    const err = new Error(`Galaxy HTTP ${resp.status} on ${path}`);
    err.body = json;
    throw err;
  }
  // Galaxy returns status=1 for success on most endpoints
  if (json.status !== undefined && String(json.status) === '0') {
    const err = new Error(`Galaxy error: ${json.message || 'unknown error'}`);
    err.body = json;
    throw err;
  }
  return json;
}

// ── API calls ─────────────────────────────────────────────────────────────────

/**
 * @param {{ merchant, secretKey, baseUrl }} creds
 */
async function getBalance(creds) {
  return post(creds.baseUrl, '/api/me', {
    merchant: creds.merchant,
  }, creds.secretKey);
}

/**
 * Create a deposit order.
 * Returns { redirect_url, qrcode_url }
 *
 * @param {object} creds
 * @param {object} order
 * @param {string} order.orderId       merchant order ID
 * @param {number} order.amount
 * @param {string} [order.paymentType] '1'=QR '3'=direct '7'=native
 * @param {string} [order.bankCode]    gcash|PMP|GOT|mya
 * @param {string} [order.callbackUrl]
 * @param {string} [order.returnUrl]
 */
async function createDeposit(creds, order) {
  const params = {
    merchant:     creds.merchant,
    order_id:     order.orderId,
    amount:       order.amount,
    payment_type: order.paymentType ?? '1',
    bank_code:    order.bankCode ?? 'gcash',
    callback_url: order.callbackUrl || creds.depositCallbackUrl || '',
    return_url:   order.returnUrl || creds.depositCallbackUrl || '',
  };
  return post(creds.baseUrl, '/api/transfer', params, creds.secretKey);
}

/**
 * Create a payout order.
 *
 * For GCash: bank='gcash', bank_card_name=phone, bank_card_account=phone, bank_card_remark=phone
 * For bank:  bank=bankCode, bank_card_name=realName, bank_card_account=accountNo, bank_card_remark='no'
 *
 * @param {object} creds
 * @param {object} order
 * @param {string} order.orderId
 * @param {number} order.amount
 * @param {string} order.account          GCash phone or bank account no
 * @param {string} order.name             account holder name
 * @param {string} [order.bank]           'gcash' | bank code
 * @param {string} [order.callbackUrl]
 */
async function createPayout(creds, order) {
  const bank = order.bank || 'gcash';
  const isGcash = bank.toLowerCase() === 'gcash';
  const params = {
    merchant:          creds.merchant,
    order_id:          order.orderId,
    total_amount:      order.amount,
    bank:              bank,
    bank_card_name:    isGcash ? order.account : order.name,
    bank_card_account: order.account,
    bank_card_remark:  isGcash ? order.account : 'no',
    callback_url:      order.callbackUrl || creds.payoutCallbackUrl || '',
  };
  return post(creds.baseUrl, '/api/daifu', params, creds.secretKey);
}

/**
 * Query a single order (deposit or payout — same endpoint).
 */
async function queryOrder(creds, orderId) {
  return post(creds.baseUrl, '/api/query', {
    merchant: creds.merchant,
    order_id: orderId,
  }, creds.secretKey);
}

// ── Status mapping ────────────────────────────────────────────────────────────

/**
 * Map Galaxy query/callback status → internal task status.
 * Query:    0=error  1=waiting  2/6/10=in progress  3=failed  5=success
 * Callback: 5=success  3=failed
 * Returns 'success' | 'failed' | null (still processing)
 */
function mapPayoutStatus(status) {
  const s = Number(status);
  if (s === 5) return 'success';
  if (s === 3 || s === 0) return 'failed';
  return null; // 1, 2, 6, 10 = still processing
}

/**
 * Map Galaxy deposit status.
 */
function mapDepositStatus(status) {
  const s = Number(status);
  if (s === 5) return 'success';
  if (s === 3 || s === 0) return 'failed';
  return 'pending';
}

module.exports = {
  buildSign,
  verifyCallback,
  getBalance,
  createDeposit,
  createPayout,
  queryOrder,
  mapPayoutStatus,
  mapDepositStatus,
};
