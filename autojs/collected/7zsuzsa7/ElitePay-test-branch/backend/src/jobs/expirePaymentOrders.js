'use strict';

/**
 * Background job: fail payin orders that never completed.
 *
 * Payment orders carry expire_at (created_at + 30min, set at creation).
 * Orders still pending/processing past that deadline are marked failed
 * and the merchant is notified. If the provider later reports success
 * anyway, the deposit callback handlers still flip the order to success
 * and credit the balance, so no money is lost to the timeout.
 *
 * Runs every minute.
 */

const pool = require('../config/db');
const { notifyPayment } = require('../services/merchantCallback.service');

const INTERVAL_MS = 60 * 1000;
const BATCH_LIMIT = 50;
const FALLBACK_TIMEOUT_MINUTES = 30; // for legacy rows without expire_at

let _startedAt = null;
let _lastRunAt = null;
let _expiredTotal = 0;

async function expireOrders() {
  _lastRunAt = new Date();
  try {
    const [rows] = await pool.execute(
      `SELECT o.id, o.order_no, o.merchant_id, o.merchant_order_no,
              o.amount, o.fee_amount, o.net_amount, o.currency,
              o.notify_url, m.api_secret
       FROM gateway_payment_orders o
       JOIN gateway_merchants m ON m.id = o.merchant_id
       WHERE o.status IN ('pending','processing')
         AND (
           (o.expire_at IS NOT NULL AND o.expire_at < NOW())
           OR (o.expire_at IS NULL AND o.created_at < DATE_SUB(NOW(), INTERVAL ${FALLBACK_TIMEOUT_MINUTES} MINUTE))
         )
       ORDER BY o.id
       LIMIT ${BATCH_LIMIT}`
    );

    for (const order of rows) {
      // Conditional update so a success callback landing right now wins the race
      const [result] = await pool.execute(
        `UPDATE gateway_payment_orders
         SET status='failed', updated_at=NOW()
         WHERE id=? AND status IN ('pending','processing')`,
        [order.id]
      );
      if (result.affectedRows === 0) continue;

      _expiredTotal += 1;
      console.log(`[expirePaymentOrders] order ${order.order_no} timed out → failed`);

      if (order.notify_url) {
        notifyPayment(pool, { ...order, status: 'failed' }).catch(err => {
          console.warn(`[expirePaymentOrders] merchant notify failed for ${order.order_no}: ${err.message}`);
        });
      }
    }
  } catch (err) {
    console.error('[expirePaymentOrders] Error:', err.message);
  }
}

function start() {
  _startedAt = new Date();
  setInterval(expireOrders, INTERVAL_MS);
  console.log('[expirePaymentOrders] Scheduler started (interval: 1min)');
  expireOrders(); // Run immediately on start
}

function getStatus() {
  return {
    started_at: _startedAt,
    last_run_at: _lastRunAt,
    interval_seconds: INTERVAL_MS / 1000,
    expired_total: _expiredTotal,
  };
}

module.exports = { start, getStatus };
