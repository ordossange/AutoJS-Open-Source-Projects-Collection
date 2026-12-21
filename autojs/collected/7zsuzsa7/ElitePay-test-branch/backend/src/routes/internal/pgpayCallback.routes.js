'use strict';

const router = require('express').Router();
const db     = require('../../config/db');
const vault  = require('../../services/gateway/credentialVault.service');
const pgpay  = require('../../providers/payment/pgpay.provider');
const { transition: taskTransition, TransitionError } = require('../../services/taskTransition.service');
const { payinCredit, payoutDeduct, payoutRefund } = require('../../services/ledger.service');
const { notifyPayment, notifyPayout } = require('../../services/merchantCallback.service');

async function loadMerchantPgpayCred(merchantId) {
  const [[row]] = await db.execute(
    `SELECT c.credentials_enc, c.enc_iv, c.enc_tag
     FROM gateway_provider_credentials c
     JOIN gateway_payment_providers p ON p.id = c.provider_id
     WHERE p.code = 'pgpay' AND c.status = 'active'
       AND (c.merchant_id = ? OR c.merchant_id IS NULL)
     ORDER BY c.merchant_id IS NULL ASC
     LIMIT 1`,
    [merchantId]
  );
  if (!row) return null;
  return vault.decrypt(row.credentials_enc, row.enc_iv, row.enc_tag);
}

async function verifyWithAnyActiveCredential(body) {
  const [rows] = await db.execute(
    `SELECT c.credentials_enc, c.enc_iv, c.enc_tag
     FROM gateway_provider_credentials c
     JOIN gateway_payment_providers p ON p.id = c.provider_id
     WHERE p.code = 'pgpay' AND c.status = 'active'`
  );
  for (const row of rows) {
    try {
      const creds = vault.decrypt(row.credentials_enc, row.enc_iv, row.enc_tag);
      if (pgpay.verifyCallback(body, creds.apiSecret)) return creds;
    } catch (_) {}
  }
  return null;
}

// POST /api/internal/pgpay/payout-callback
router.post('/payout-callback', async (req, res) => {
  const body = req.body || {};

  try {
    const creds = await verifyWithAnyActiveCredential(body);
    if (!creds) {
      console.warn('[pgpay-callback/payout] signature mismatch or no active credential:', body.merchantOrderNo);
      return res.status(200).json({ ok: false });
    }

    const merchantOrderNo = body.merchantOrderNo;
    if (!merchantOrderNo) return res.status(200).json({ ok: false });

    const [[task]] = await db.execute(
      `SELECT t.id, t.status, t.amount, t.fee, t.task_no, t.merchant_id,
              t.merchant_order_no, t.notify_url, t.result_message,
              t.payout_account_no, t.finished_at,
              m.currency, m.api_secret
       FROM gateway_payout_tasks t
       JOIN gateway_merchants m ON m.id = t.merchant_id
       WHERE t.task_no = ? LIMIT 1`,
      [merchantOrderNo]
    );
    if (!task) {
      console.warn('[pgpay-callback/payout] task not found:', merchantOrderNo);
      return res.status(200).json({ ok: true });
    }

    const providerOrderNo = body.platformOrderNo || null;
    if (providerOrderNo) {
      await db.execute(
        `UPDATE gateway_payout_tasks SET provider_order_id=?, updated_at=NOW() WHERE id=?`,
        [String(providerOrderNo), task.id]
      );
    }

    const mapped = pgpay.mapPayoutStatus(body.status);
    if (!mapped) return res.status(200).json({ ok: true });

    const terminal = ['success', 'failed', 'cancelled'];
    if (terminal.includes(task.status)) return res.status(200).json({ ok: true }); // idempotent

    const msg = `PGPay payout callback: status=${body.status} platformOrderNo=${providerOrderNo || ''} remark=${body.remark || ''}`;
    try {
      await taskTransition({
        taskId:    task.id,
        to:        mapped,
        from:      task.status,
        message:   msg,
        remark:    body.remark || null,
        actorType: 'system',
        actorId:   null,
      });
    } catch (e) {
      console.error('[pgpay-callback/payout] transition error:', e.message);
      if (!(e instanceof TransitionError)) return res.status(200).json({ ok: false });
    }

    // Settle balance
    const totalDeduct = Number(task.amount) + Number(task.fee);
    const conn = await db.getConnection();
    try {
      await conn.beginTransaction();
      if (mapped === 'success') {
        await payoutDeduct(conn, {
          merchantId:   task.merchant_id,
          currency:     task.currency,
          totalDeduct,
          refId:        task.id,
          refNo:        task.task_no,
        });
      } else {
        await payoutRefund(conn, {
          merchantId:   task.merchant_id,
          currency:     task.currency,
          totalDeduct,
          refId:        task.id,
          refNo:        task.task_no,
        });
      }
      await conn.commit();
    } catch (e) {
      try { await conn.rollback(); } catch (_) {}
      console.error('[pgpay-callback/payout] ledger error:', e.message);
    } finally {
      conn.release();
    }

    // Notify merchant asynchronously
    if (task.notify_url) {
      setImmediate(() => notifyPayout(db, { ...task, status: mapped }));
    }

    res.status(200).json({ ok: true });
  } catch (e) {
    console.error('[pgpay-callback/payout] error:', e.message);
    res.status(200).json({ ok: false });
  }
});

// POST /api/internal/pgpay/deposit-callback
router.post('/deposit-callback', async (req, res) => {
  const body = req.body || {};
  console.log('[pgpay-callback/deposit] received body:', JSON.stringify(body));

  try {
    const merchantOrderNo = body.merchantOrderNo;
    if (!merchantOrderNo) {
      console.warn('[pgpay-callback/deposit] missing merchantOrderNo, body keys:', Object.keys(body));
      return res.status(200).json({ ok: false });
    }

    const [[orderLookup]] = await db.execute(
      `SELECT id, merchant_id FROM gateway_payment_orders WHERE order_no = ? LIMIT 1`,
      [merchantOrderNo]
    );
    console.log('[pgpay-callback/deposit] order lookup:', merchantOrderNo, '→', orderLookup ? `found id=${orderLookup.id}` : 'NOT FOUND');

    const creds = await verifyWithAnyActiveCredential(body);
    if (!creds) {
      console.warn('[pgpay-callback/deposit] signature mismatch or no active credential:', merchantOrderNo);
      return res.status(200).json({ ok: false });
    }

    const mapped = pgpay.mapDepositStatus(body.status) || 'pending';
    if (!['success', 'failed', 'expired'].includes(mapped)) {
      await db.execute(
        `UPDATE gateway_payment_orders
         SET status=?, provider_order_id=COALESCE(?,provider_order_id), updated_at=NOW()
         WHERE order_no=?`,
        [mapped, body.platformOrderNo || null, merchantOrderNo]
      ).catch(() => {});
      return res.status(200).json({ ok: true });
    }

    // Fetch full order for balance credit + callback
    const [[order]] = await db.execute(
      `SELECT o.id, o.order_no, o.merchant_id, o.merchant_order_no,
              o.amount, o.fee_amount, o.net_amount, o.currency,
              o.notify_url, o.status AS cur_status,
              m.api_secret, m.currency AS merchant_currency
       FROM gateway_payment_orders o
       JOIN gateway_merchants m ON m.id = o.merchant_id
       WHERE o.order_no = ? LIMIT 1`,
      [merchantOrderNo]
    );
    if (!order) return res.status(200).json({ ok: true });
    if (order.cur_status === 'success') return res.status(200).json({ ok: true }); // idempotent

    const conn = await db.getConnection();
    try {
      await conn.beginTransaction();

      await conn.execute(
        `UPDATE gateway_payment_orders
         SET status=?, provider_order_id=COALESCE(?,provider_order_id),
             completed_at=IF(?='success',NOW(),NULL), updated_at=NOW()
         WHERE order_no=?`,
        [mapped, body.platformOrderNo || null, mapped, merchantOrderNo]
      );

      if (mapped === 'success') {
        const netAmt   = Number(order.net_amount || 0);
        const currency = order.currency || order.merchant_currency || 'PHP';
        await payinCredit(conn, {
          merchantId: order.merchant_id,
          currency,
          netAmount:  netAmt,
          refType:    'payment_order',
          refId:      order.id,
          refNo:      order.order_no,
        });
      }

      await conn.commit();
    } catch (e) {
      try { await conn.rollback(); } catch (_) {}
      console.error('[pgpay-callback/deposit] DB error:', e.message);
      return res.status(200).json({ ok: false });
    } finally {
      conn.release();
    }

    // Notify merchant asynchronously
    if (order.notify_url) {
      setImmediate(() => notifyPayment(db, { ...order, status: mapped }));
    }

    res.status(200).json({ ok: true });
  } catch (e) {
    console.error('[pgpay-callback/deposit] error:', e.message);
    res.status(200).json({ ok: false });
  }
});

module.exports = router;
