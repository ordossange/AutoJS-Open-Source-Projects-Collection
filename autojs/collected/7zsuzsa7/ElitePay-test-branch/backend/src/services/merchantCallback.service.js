'use strict';

/**
 * Unified merchant notification service.
 *
 * Fires a signed POST to the merchant's notify_url with the order/task result,
 * then persists the attempt in gateway_callbacks and updates the
 * callback_status / callback_attempts / last_callback_at fields on the record.
 *
 * Usage:
 *   await notifyPayment(db, order);   // payment order (deposit)
 *   await notifyPayout(db, task);     // payout task
 *
 * The caller is responsible for passing a fully-populated row that includes
 * api_secret and notify_url.  Both functions are safe to call with
 * notify_url = null (no-op).
 */

const https = require('https');
const http  = require('http');
const { makeSign } = require('../utils/hmac');
const { validateNotifyUrl } = require('../utils/urlSafety');
const { sendPayoutCallback } = require('../utils/payoutCallback');
const telegramNotify = require('./telegramNotify.service');

async function _post(url, payload) {
  const ssrfErr = validateNotifyUrl(url);
  if (ssrfErr) {
    console.warn('[merchantCallback] Blocked unsafe notify_url:', url, '-', ssrfErr);
    return { status: 0, body: ssrfErr };
  }
  const data   = JSON.stringify(payload);
  const parsed = new URL(url);
  const lib    = parsed.protocol === 'https:' ? https : http;

  return new Promise((resolve) => {
    const rq = lib.request(
      {
        hostname: parsed.hostname,
        port:     parsed.port || (parsed.protocol === 'https:' ? 443 : 80),
        path:     parsed.pathname + parsed.search,
        method:   'POST',
        headers: { 'Content-Type': 'application/json', 'Content-Length': Buffer.byteLength(data) },
      },
      (rs) => {
        let b = '';
        rs.on('data', c => b += c);
        rs.on('end', () => resolve({ status: rs.statusCode, body: b }));
      }
    );
    rq.on('error', (e) => resolve({ status: 0, body: e.message }));
    rq.setTimeout(12000, () => { rq.destroy(); resolve({ status: 0, body: 'timeout' }); });
    rq.write(data);
    rq.end();
  });
}

async function _persist(db, { orderId, orderNo, merchantId, notifyUrl, payload, result }) {
  const success  = result.status >= 200 && result.status < 300;
  const cbStatus = success ? 'success' : 'failed';

  await Promise.all([
    db.execute(
      `INSERT INTO gateway_callbacks
         (order_id, order_no, merchant_id, notify_url, request_body, response_status, response_body, success)
       VALUES (?,?,?,?,?,?,?,?)`,
      [orderId, orderNo, merchantId, notifyUrl,
       JSON.stringify(payload), result.status || null,
       (result.body || '').slice(0, 500), success ? 1 : 0]
    ).catch(() => {}),

    db.execute(
      `UPDATE gateway_payment_orders
       SET callback_status=?, callback_attempts=callback_attempts+1, last_callback_at=NOW(), updated_at=NOW()
       WHERE id=?`,
      [cbStatus, orderId]
    ).catch(() => {}),
  ]);

  return success;
}

/**
 * Notify merchant about a payment order (deposit) outcome.
 * @param {object} db
 * @param {object} order - must include: id, order_no, merchant_id, merchant_order_no,
 *                         amount, fee_amount, net_amount, currency, status, notify_url, api_secret
 */
async function notifyPayment(db, order) {
  if (!order.notify_url) return;

  // Only these fields are included in the signature (documented set).
  // order_no is appended after signing so it doesn't affect sign computation.
  const signFields = {
    merchant_order_no: order.merchant_order_no,
    status:            order.status,
    amount:            String(order.amount),
    fee_amount:        String(order.fee_amount || 0),
    net_amount:        String(order.net_amount || 0),
    currency:          order.currency,
  };
  const withSign = { order_no: order.order_no, ...signFields, sign: makeSign(signFields, order.api_secret) };

  let result = { status: 0, body: 'not_sent' };
  try { result = await _post(order.notify_url, withSign); } catch (e) { result = { status: 0, body: e.message }; }

  await _persist(db, {
    orderId:    order.id,
    orderNo:    order.order_no,
    merchantId: order.merchant_id,
    notifyUrl:  order.notify_url,
    payload:    withSign,
    result,
  });
  if (!(result.status >= 200 && result.status < 300)) {
    telegramNotify.notifyAdmin('callback_failed', [
      '⚠️ <b>代收回调失败 / Payin Callback Failed</b>',
      `单号 / Order: <code>${telegramNotify.escapeHtml(order.order_no)}</code>`,
      `原因 / Reason: HTTP ${telegramNotify.escapeHtml(result.status || 0)} · ${telegramNotify.escapeHtml(String(result.body || '').slice(0, 120))}`,
    ].join('\n')).catch(() => {});
  }
}

/**
 * Notify merchant about a payout task outcome.
 * @param {object} db
 * @param {object} task - must include: id, task_no, merchant_id, merchant_order_no,
 *                        amount, fee, currency, status, notify_url, api_secret
 */
async function notifyPayout(db, task) {
  await sendPayoutCallback(task);
}

/**
 * Notify merchant about a Coins top-up credited.
 * @param {object} db
 * @param {object} topup - must include: id, topup_no, merchant_id, amount, received_amount,
 *                         fee_amount, credit_amount, currency, notify_url, api_secret
 * @returns {Promise<boolean>} whether the callback was accepted (2xx)
 */
async function notifyTopup(db, topup) {
  if (!topup.notify_url) return false;
  const signFields = {
    topup_no:        topup.topup_no,
    status:          topup.status || 'success',   // success / expired / failed
    amount:          String(topup.amount),
    received_amount: String(topup.received_amount || 0),
    fee_amount:      String(topup.fee_amount || 0),
    credit_amount:   String(topup.credit_amount || 0),
    currency:        topup.currency,
  };
  const withSign = { ...signFields, sign: makeSign(signFields, topup.api_secret) };

  let result = { status: 0, body: 'not_sent' };
  try { result = await _post(topup.notify_url, withSign); } catch (e) { result = { status: 0, body: e.message }; }
  const success = result.status >= 200 && result.status < 300;

  await db.execute(
    `UPDATE gateway_merchant_topups
       SET callback_status=?, callback_attempts=callback_attempts+1, last_callback_at=NOW()
     WHERE id=?`,
    [success ? 'success' : 'failed', topup.id]
  ).catch(() => {});
  if (!success) {
    telegramNotify.notifyAdmin('callback_failed', [
      '⚠️ <b>内充回调失败 / Topup Callback Failed</b>',
      `单号 / Topup: <code>${telegramNotify.escapeHtml(topup.topup_no)}</code>`,
      `原因 / Reason: HTTP ${telegramNotify.escapeHtml(result.status || 0)} · ${telegramNotify.escapeHtml(String(result.body || '').slice(0, 120))}`,
    ].join('\n')).catch(() => {});
  }
  return success;
}

module.exports = { notifyPayment, notifyPayout, notifyTopup };
