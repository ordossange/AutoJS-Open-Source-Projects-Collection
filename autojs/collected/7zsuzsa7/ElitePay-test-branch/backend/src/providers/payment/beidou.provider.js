'use strict';

/**
 * 北斗支付 (Beidou) API Provider — Philippines
 *
 * Base URL : https://phapi.paybeidous.com/api/
 * Auth     : MD5 signature — all params (excl. sign) sorted by key ASCII asc,
 *            formatted as key=val&…&secretKey, then MD5 hex.
 *
 * Endpoints implemented:
 *   getBalance        POST /order/amount/balance
 *   createDeposit     POST /order/api/payOrder/publicCreatePayOrder
 *   queryDeposit      POST /order/api/payOrder/queryPayOrder
 *   createPayout      POST /order/api/order/publicWithdrawal
 *   queryPayout       POST /order/api/order/queryWithdrawalOrder
 *
 * Payout order statuses:  1=处理中  2=待审核  3=已完成  4=已退款  5=代付失败
 * Deposit order statuses: 0=初始化  1=待支付  3=已完成  4=已退款  5=支付失败
 */

const crypto = require('crypto');

const BASE_URL = 'https://phapi.paybeidous.com/api';

// ── Signature ─────────────────────────────────────────────────────────────────

/**
 * Build MD5 sign for outbound requests.
 * Null/undefined values are excluded; empty strings are included if present.
 */
function buildSign(params, secretKey) {
  const sorted = Object.keys(params)
    .filter(k => k !== 'sign' && params[k] != null)
    .sort();
  const raw = sorted.map(k => `${k}=${params[k]}`).join('&') + '&' + secretKey;
  return crypto.createHash('md5').update(raw, 'utf8').digest('hex');
}

/**
 * Verify an inbound callback signature.
 * All fields in the body except `sign` are included (even empty strings).
 */
function verifyCallback(body, secretKey) {
  const received = body.sign;
  if (!received) return false;
  const params = { ...body };
  delete params.sign;
  // Include all fields (including empty strings) — matches Beidou's callback signing
  const sorted = Object.keys(params).sort();
  const raw = sorted.map(k => `${k}=${params[k] ?? ''}`).join('&') + '&' + secretKey;
  const expected = crypto.createHash('md5').update(raw, 'utf8').digest('hex');
  return received.toLowerCase() === expected.toLowerCase();
}

// ── HTTP ──────────────────────────────────────────────────────────────────────

async function post(path, params, secretKey) {
  const sign = buildSign(params, secretKey);
  const body = { ...params, sign };

  const resp = await fetch(BASE_URL + path, {
    method:  'POST',
    headers: { 'Content-Type': 'application/json' },
    body:    JSON.stringify(body),
  });

  const text = await resp.text();
  let json;
  try { json = JSON.parse(text); } catch { json = { _raw: text }; }

  if (!resp.ok) {
    const err = new Error(`Beidou HTTP ${resp.status} on ${path}`);
    err.body = json;
    throw err;
  }
  if (json.code !== 200) {
    const err = new Error(`Beidou error ${json.code}: ${json.msg || 'unknown error'}`);
    err.body = json;
    err.beidouCode = json.code;
    throw err;
  }
  return json;
}

// ── API calls ─────────────────────────────────────────────────────────────────

/**
 * @param {{ merchantId, secretKey }} creds
 */
async function getBalance(creds) {
  return post('/order/amount/balance', {
    merchantId: creds.merchantId,
  }, creds.secretKey);
}

/**
 * Create a deposit (代收) order.
 * Returns { data: "https://..." } — the payment page URL.
 *
 * @param {object} creds
 * @param {object} order
 * @param {string} order.merchantOrderId  our unique order ID
 * @param {number} order.amount           PHP amount
 * @param {number} [order.payType=1]      1=GCash 2=Maya 10=mayaBus 101=QRPH
 * @param {string} [order.ip]             customer IP
 * @param {string} [order.orderRemark]
 * @param {string} [order.callbackUrl]
 */
async function createDeposit(creds, order) {
  const params = {
    merchantId:      creds.merchantId,
    merchantOrderId: order.merchantOrderId,
    transAmt:        order.amount,
    payType:         order.payType ?? 1,
    ip:              order.ip || '127.0.0.1',
  };
  if (order.orderRemark)                    params.orderRemark = order.orderRemark;
  const cbUrl = order.callbackUrl || creds.depositCallbackUrl;
  if (cbUrl) params.callbackUrl = cbUrl;

  return post('/order/api/payOrder/publicCreatePayOrder', params, creds.secretKey);
}

/**
 * Query deposit order status.
 */
async function queryDeposit(creds, merchantOrderId) {
  return post('/order/api/payOrder/queryPayOrder', {
    merchantId:      creds.merchantId,
    merchantOrderId,
  }, creds.secretKey);
}

/**
 * Create a payout (代付) order.
 * Returns { code:200, msg:'', data:'' } on success.
 *
 * @param {object} creds
 * @param {object} order
 * @param {string} order.merchantOrderId  our unique order/task ID
 * @param {number} order.amount
 * @param {string} order.account          target GCash / Maya number
 * @param {string} order.name             account holder real name
 * @param {string} [order.payType='1']    1=GCash 2=Maya 10=mayaBus
 * @param {string} [order.bnkCode='gcash']
 * @param {string} [order.ip]
 * @param {string} [order.remark]
 * @param {string} [order.callbackUrl]
 */
async function createPayout(creds, order) {
  const params = {
    merchantId:      creds.merchantId,
    merchantOrderId: order.merchantOrderId,
    amount:          order.amount,
    account:         order.account,
    name:            order.name,
    payType:         order.payType ?? '1',
    bnkCode:         order.bnkCode ?? 'gcash',
    ip:              order.ip || process.env.SERVER_PUBLIC_IP || '127.0.0.1',
  };
  if (order.remark) params.remark = order.remark;
  const cbUrl = order.callbackUrl || creds.payoutCallbackUrl;
  if (cbUrl) params.callbackUrl = cbUrl;

  return post('/order/api/order/publicWithdrawal', params, creds.secretKey);
}

/**
 * Query payout order status.
 */
async function queryPayout(creds, merchantOrderId) {
  return post('/order/api/order/queryWithdrawalOrder', {
    merchantId:      creds.merchantId,
    merchantOrderId,
  }, creds.secretKey);
}

// ── Status mapping ────────────────────────────────────────────────────────────

/**
 * Map Beidou payout orderStatus → our internal task status.
 * 1=处理中  2=待审核  3=已完成  4=已退款  5=代付失败
 * Returns 'running' | 'manual' | 'success' | 'failed' | null (still pending)
 */
function mapPayoutStatus(orderStatus) {
  const s = Number(orderStatus);
  if (s === 3) return 'success';
  if (s === 4 || s === 5) return 'failed';
  if (s === 2) return 'manual';
  return null; // 1 = still processing
}

/**
 * Map Beidou deposit orderStatus → simple status string.
 * 0=初始化  1=待支付  3=已完成  4=已退款  5=支付失败
 */
function mapDepositStatus(orderStatus) {
  const s = Number(orderStatus);
  if (s === 3) return 'success';
  if (s === 4 || s === 5) return 'failed';
  return 'pending';
}

module.exports = {
  buildSign,
  verifyCallback,
  getBalance,
  createDeposit,
  queryDeposit,
  createPayout,
  queryPayout,
  mapPayoutStatus,
  mapDepositStatus,
};
