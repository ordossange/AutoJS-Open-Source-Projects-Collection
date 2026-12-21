'use strict';

const router = require('express').Router();
const db = require('../../config/db');
const vault = require('../../services/gateway/credentialVault.service');
const ezpay = require('../../providers/payment/ezpay.provider');
const { transition: taskTransition, TransitionError } = require('../../services/taskTransition.service');
const { payinCredit } = require('../../services/ledger.service');
const { notifyPayment } = require('../../services/merchantCallback.service');

async function parseWithAnyActiveCredential(body) {
  const [rows] = await db.execute(
    `SELECT c.credentials_enc, c.enc_iv, c.enc_tag
       FROM gateway_provider_credentials c
       JOIN gateway_payment_providers p ON p.id = c.provider_id
      WHERE p.code='ezpay' AND c.status='active'`
  );
  for (const row of rows) {
    try {
      const creds = vault.decrypt(row.credentials_enc, row.enc_iv, row.enc_tag);
      const parsed = ezpay.parseCallback(body, creds.platformPublicKey);
      if (parsed) return { creds, parsed };
    } catch (_) {}
  }
  return null;
}

async function handlePayout(body, data, res) {
  const merchantOrderNo = data.mchOrderId;
  if (!merchantOrderNo) return res.status(200).json({ code: 10000, message: 'Success' });

  const [[task]] = await db.execute(
    `SELECT id, status, task_no FROM gateway_payout_tasks WHERE task_no=? LIMIT 1`,
    [merchantOrderNo]
  );
  if (!task) {
    console.warn('[ezpay-callback/payout] task not found:', merchantOrderNo);
    return res.status(200).json({ code: 10000, message: 'Success' });
  }

  const providerOrderId = data.transactionId || null;
  if (providerOrderId) {
    await db.execute(
      `UPDATE gateway_payout_tasks SET provider_order_id=?, updated_at=NOW() WHERE id=?`,
      [providerOrderId, task.id]
    );
  }

  const mapped = ezpay.mapPayoutStatus(data.transactionStatus);
  if (!mapped) return res.status(200).json({ code: 10000, message: 'Success' });
  if (['success', 'failed', 'cancelled'].includes(task.status)) {
    return res.status(200).json({ code: 10000, message: 'Success' });
  }

  const msg = `EZPay payout callback: status=${data.transactionStatus} transactionId=${providerOrderId || ''} failedCode=${data.failedCode || ''} failedMessage=${data.failedMessage || ''}`;
  try {
    await taskTransition({
      taskId: task.id,
      to: mapped,
      from: task.status,
      message: msg,
      remark: data.remark || data.failedMessage || null,
      actorType: 'system',
      actorId: null,
    });
  } catch (e) {
    console.error('[ezpay-callback/payout] transition error:', e.message);
    if (!(e instanceof TransitionError)) return res.status(200).json({ code: 21000, message: 'Failed' });
  }

  return res.status(200).json({ code: 10000, message: 'Success' });
}

async function handleDeposit(body, data, res) {
  const merchantOrderNo = data.mchOrderId;
  if (!merchantOrderNo) return res.status(200).json({ code: 10000, message: 'Success' });

  const mapped = ezpay.mapDepositStatus(data.transactionStatus) || 'pending';
  const providerOrderId = data.transactionId || null;
  if (!['success', 'failed', 'expired'].includes(mapped)) {
    await db.execute(
      `UPDATE gateway_payment_orders
          SET status=?, provider_order_id=COALESCE(?, provider_order_id), updated_at=NOW()
        WHERE order_no=? AND provider_code='ezpay'`,
      [mapped, providerOrderId, merchantOrderNo]
    ).catch(() => {});
    return res.status(200).json({ code: 10000, message: 'Success' });
  }

  const [[order]] = await db.execute(
    `SELECT o.id, o.order_no, o.merchant_id, o.merchant_order_no,
            o.amount, o.fee_amount, o.net_amount, o.currency,
            o.notify_url, o.status AS cur_status,
            m.api_secret, m.currency AS merchant_currency
       FROM gateway_payment_orders o
       JOIN gateway_merchants m ON m.id=o.merchant_id
      WHERE o.order_no=? AND o.provider_code='ezpay'
      LIMIT 1`,
    [merchantOrderNo]
  );
  if (!order) {
    console.warn('[ezpay-callback/deposit] order not found:', merchantOrderNo);
    return res.status(200).json({ code: 10000, message: 'Success' });
  }
  if (order.cur_status === 'success') return res.status(200).json({ code: 10000, message: 'Success' });

  const conn = await db.getConnection();
  try {
    await conn.beginTransaction();
    await conn.execute(
      `UPDATE gateway_payment_orders
          SET status=?, provider_order_id=COALESCE(?, provider_order_id),
              completed_at=IF(?='success', NOW(), NULL), updated_at=NOW()
        WHERE id=?`,
      [mapped, providerOrderId, mapped, order.id]
    );
    if (mapped === 'success') {
      await payinCredit(conn, {
        merchantId: order.merchant_id,
        currency: order.currency || order.merchant_currency || 'PHP',
        netAmount: Number(order.net_amount || 0),
        refType: 'payment_order',
        refId: order.id,
        refNo: order.order_no,
      });
    }
    await conn.commit();
  } catch (e) {
    try { await conn.rollback(); } catch (_) {}
    console.error('[ezpay-callback/deposit] DB error:', e.message);
    return res.status(200).json({ code: 21000, message: 'Failed' });
  } finally {
    conn.release();
  }

  if (order.notify_url) setImmediate(() => notifyPayment(db, { ...order, status: mapped }));
  return res.status(200).json({ code: 10000, message: 'Success' });
}

router.post(['/callback', '/payout-callback', '/deposit-callback'], async (req, res) => {
  const body = req.body || {};
  try {
    const verified = await parseWithAnyActiveCredential(body);
    if (!verified) {
      console.warn('[ezpay-callback] signature mismatch or no active credential');
      return res.status(200).json({ code: 21001, message: 'Request sign error' });
    }
    const data = verified.parsed;
    const eventName = String(data.eventName || '').toLowerCase();
    if (eventName.startsWith('disbursement.') || req.path.includes('payout')) {
      return handlePayout(body, data, res);
    }
    return handleDeposit(body, data, res);
  } catch (e) {
    console.error('[ezpay-callback] error:', e.message);
    return res.status(200).json({ code: 21000, message: 'Failed' });
  }
});

module.exports = router;
