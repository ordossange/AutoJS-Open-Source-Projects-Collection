'use strict';

/**
 * Beidou (北斗支付) Callback Receiver
 *
 * Beidou retries callbacks 8 times if the response is not exactly "success".
 * Both payout and deposit callbacks arrive here.
 *
 * Auth: MD5 signature (verified via beidou.verifyCallback)
 * Credential lookup: gateway_provider_credentials.external_id = body.merchantId
 */

const router = require('express').Router();
const db     = require('../../config/db');
const vault  = require('../../services/gateway/credentialVault.service');
const beidou = require('../../providers/payment/beidou.provider');
const { transition: taskTransition, TransitionError } = require('../../services/taskTransition.service');
const { writeTaskLog } = require('../../services/taskLogService');

// ── Helpers ───────────────────────────────────────────────────────────────────

async function resolveCredsByMerchantId(merchantId) {
  const [[row]] = await db.execute(
    `SELECT c.credentials_enc, c.enc_iv, c.enc_tag
     FROM gateway_provider_credentials c
     JOIN gateway_payment_providers p ON p.id = c.provider_id
     WHERE p.code = 'beidou'
       AND c.external_id = ?
       AND c.status = 'active'
     LIMIT 1`,
    [String(merchantId)]
  );
  if (!row) return null;
  return vault.decrypt(row.credentials_enc, row.enc_iv, row.enc_tag);
}

// ── Payout callback ───────────────────────────────────────────────────────────
// POST /api/internal/beidou/payout-callback
//
// Beidou sends: merchantId, merchantOrderId, orderId, orderStatus, amount,
//               account, name, remark, sign

router.post('/payout-callback', async (req, res) => {
  const body = req.body || {};

  try {
    const creds = await resolveCredsByMerchantId(body.merchantId);
    if (!creds) {
      console.warn('[beidou-callback/payout] unknown merchantId:', body.merchantId);
      return res.status(200).send('fail');
    }

    if (!beidou.verifyCallback(body, creds.secretKey)) {
      console.warn('[beidou-callback/payout] signature mismatch for merchantId:', body.merchantId);
      return res.status(200).send('fail');
    }

    const merchantOrderId = body.merchantOrderId;
    if (!merchantOrderId) return res.status(200).send('fail');

    const [[task]] = await db.execute(
      `SELECT id, status, task_no FROM gateway_payout_tasks WHERE task_no = ? LIMIT 1`,
      [merchantOrderId]
    );
    if (!task) {
      console.warn('[beidou-callback/payout] task not found for merchantOrderId:', merchantOrderId);
      return res.status(200).send('success');
    }

    const mapped = beidou.mapPayoutStatus(body.orderStatus);
    const orderId = body.orderId || null;

    // Store provider_order_id regardless of status
    if (orderId) {
      await db.execute(
        `UPDATE gateway_payout_tasks SET provider_order_id=?, updated_at=NOW() WHERE id=?`,
        [orderId, task.id]
      );
    }

    if (!mapped) {
      // Still processing — acknowledge without state change
      return res.status(200).send('success');
    }

    const terminal = ['success', 'failed', 'cancelled'];
    if (terminal.includes(task.status)) {
      return res.status(200).send('success');
    }

    const toStatus = mapped === 'manual' ? 'manual' : mapped;
    const msg = `Beidou callback: orderStatus=${body.orderStatus} orderId=${orderId || ''}`;

    try {
      await taskTransition({
        taskId:    task.id,
        to:        toStatus,
        from:      task.status,
        message:   msg,
        actorType: 'system',
        actorId:   null,
      });
    } catch (e) {
      console.error('[beidou-callback/payout] transition error:', e.message);
      // If transition is invalid (e.g. race → already terminal), it's safe to ack.
      // For any other error (DB failure, balance error), tell Beidou to retry.
      if (!(e instanceof TransitionError)) return res.status(200).send('fail');
    }

    res.status(200).send('success');
  } catch (e) {
    console.error('[beidou-callback/payout] error:', e.message);
    res.status(200).send('fail');
  }
});

// ── Deposit callback ──────────────────────────────────────────────────────────
// POST /api/internal/beidou/deposit-callback
//
// Beidou sends: merchantId, merchantOrderId, orderId, orderStatus, transAmt,
//               payType, sign

router.post('/deposit-callback', async (req, res) => {
  const body = req.body || {};

  try {
    const creds = await resolveCredsByMerchantId(body.merchantId);
    if (!creds) {
      console.warn('[beidou-callback/deposit] unknown merchantId:', body.merchantId);
      return res.status(200).send('fail');
    }

    if (!beidou.verifyCallback(body, creds.secretKey)) {
      console.warn('[beidou-callback/deposit] signature mismatch for merchantId:', body.merchantId);
      return res.status(200).send('fail');
    }

    const merchantOrderId = body.merchantOrderId;
    const orderId         = body.orderId || null;
    const mapped          = beidou.mapDepositStatus(body.orderStatus);

    if (!merchantOrderId) return res.status(200).send('fail');

    await db.execute(
      `UPDATE gateway_payment_orders
       SET status = ?,
           provider_order_id = COALESCE(?, provider_order_id),
           updated_at = NOW()
       WHERE order_no = ?`,
      [mapped, orderId, merchantOrderId]
    ).catch(() => {});

    res.status(200).send('success');
  } catch (e) {
    console.error('[beidou-callback/deposit] error:', e.message);
    res.status(200).send('fail');
  }
});

module.exports = router;
