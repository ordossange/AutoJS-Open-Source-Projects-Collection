'use strict';

/**
 * StarPay (stario.org) Callback Receiver
 *
 * StarPay sends callbacks as JSON POST.
 * Respond HTTP 200 text "success" — StarPay retries on any other response.
 *
 * Deposit callbacks (sts: submit/paying/fail/success/close)
 *   POST /api/internal/starpay/pay/callback       (Starpay native path)
 *   POST /api/internal/starpay/deposit-callback   (our dispatch service path)
 *
 * Payout callbacks (sts: submit/process/success/fail)
 *   POST /api/internal/starpay/remit/callback
 *
 * Auth: MD5 signature verified via starpay.verifyCallback (excludes 'extend' field)
 * Credential lookup: by body.merid matching gateway_provider_credentials.external_id
 */

const router   = require('express').Router();
const db       = require('../../config/db');
const vault    = require('../../services/gateway/credentialVault.service');
const starpay  = require('../../providers/payment/starpay.provider');
const { transition: taskTransition, TransitionError } = require('../../services/taskTransition.service');
const { payinCredit, payoutDeduct, payoutRefund } = require('../../services/ledger.service');
const { notifyPayment, notifyPayout } = require('../../services/merchantCallback.service');

// ── Credential helpers ────────────────────────────────────────────────────────

async function resolveCredsByMerid(merid) {
  const [[row]] = await db.execute(
    `SELECT c.credentials_enc, c.enc_iv, c.enc_tag
     FROM gateway_provider_credentials c
     JOIN gateway_payment_providers p ON p.id = c.provider_id
     WHERE p.code = 'starpay'
       AND c.external_id = ?
       AND c.status = 'active'
     LIMIT 1`,
    [String(merid)]
  );
  if (!row) return null;
  return vault.decrypt(row.credentials_enc, row.enc_iv, row.enc_tag);
}

async function verifyWithAnyActiveCredential(body) {
  const [rows] = await db.execute(
    `SELECT c.credentials_enc, c.enc_iv, c.enc_tag
     FROM gateway_provider_credentials c
     JOIN gateway_payment_providers p ON p.id = c.provider_id
     WHERE p.code = 'starpay' AND c.status = 'active'`
  );
  for (const row of rows) {
    try {
      const creds = vault.decrypt(row.credentials_enc, row.enc_iv, row.enc_tag);
      if (starpay.verifyCallback(body, creds.apiKey)) return creds;
    } catch (_) {}
  }
  return null;
}

// ── Deposit handler (shared logic) ───────────────────────────────────────────

async function handleDepositCallback(req, res) {
  const body = req.body || {};
  const ack  = () => res.status(200).send('success');

  try {
    const tno = body.tno; // our internal order_no
    if (!tno) return ack();

    // Verify signature — try merid-specific first, then any active credential
    let creds = body.merid ? await resolveCredsByMerid(body.merid) : null;
    if (!creds) creds = await verifyWithAnyActiveCredential(body);
    if (!creds) {
      console.warn('[starpay-callback/deposit] signature mismatch for tno:', tno, 'merid:', body.merid);
      return ack(); // always ack to prevent retry storm
    }

    const mapped = starpay.mapDepositStatus(body.sts);

    // Non-terminal status — just update provider fields
    if (!['success', 'failed'].includes(mapped)) {
      await db.execute(
        `UPDATE gateway_payment_orders
         SET provider_order_id=COALESCE(?,provider_order_id), status=?, updated_at=NOW()
         WHERE order_no=? AND provider_code='starpay'`,
        [body.sn || null, mapped || 'processing', tno]
      ).catch(() => {});
      return ack();
    }

    // Terminal — fetch full order
    const [[order]] = await db.execute(
      `SELECT o.id, o.order_no, o.merchant_id, o.merchant_order_no,
              o.amount, o.fee_amount, o.net_amount, o.currency,
              o.notify_url, o.status AS cur_status,
              m.currency AS merchant_currency
       FROM gateway_payment_orders o
       JOIN gateway_merchants m ON m.id = o.merchant_id
       WHERE o.order_no = ? AND o.provider_code = 'starpay'
       LIMIT 1`,
      [tno]
    );

    if (!order) {
      console.warn('[starpay-callback/deposit] order not found or wrong provider:', tno);
      return ack();
    }
    if (order.cur_status === 'success') return ack(); // idempotent

    const conn = await db.getConnection();
    try {
      await conn.beginTransaction();

      await conn.execute(
        `UPDATE gateway_payment_orders
         SET status=?, provider_order_id=COALESCE(?,provider_order_id),
             completed_at=IF(?='success',NOW(),NULL), updated_at=NOW()
         WHERE order_no=?`,
        [mapped, body.sn || null, mapped, tno]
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
      console.error('[starpay-callback/deposit] DB error:', e.message);
      return ack();
    } finally {
      conn.release();
    }

    if (order.notify_url) {
      setImmediate(() => notifyPayment(db, { ...order, status: mapped }));
    }

    return ack();
  } catch (e) {
    console.error('[starpay-callback/deposit] unexpected error:', e.message);
    return ack();
  }
}

// ── Routes ────────────────────────────────────────────────────────────────────

// Starpay native deposit callback path (configured in Starpay portal)
router.post('/pay/callback', handleDepositCallback);

// Our dispatch service uses this path for starpay deposits
router.post('/deposit-callback', handleDepositCallback);

// ── Payout callback ───────────────────────────────────────────────────────────
// POST /api/internal/starpay/remit/callback
// body: merid, sn, tno, amt, cur, sett_amt, sts, sign, [extend]

router.post('/remit/callback', async (req, res) => {
  const body = req.body || {};

  try {
    const creds = await resolveCredsByMerid(body.merid);
    if (!creds) {
      console.warn('[starpay-callback/payout] unknown merid:', body.merid);
      return res.status(200).send('success');
    }

    if (!starpay.verifyCallback(body, creds.apiKey)) {
      console.warn('[starpay-callback/payout] signature mismatch for merid:', body.merid);
      return res.status(200).send('success');
    }

    const tno = body.tno;
    if (!tno) return res.status(200).send('success');

    const [[task]] = await db.execute(
      `SELECT t.id, t.status, t.amount, t.fee, t.task_no, t.merchant_id,
              t.merchant_order_no, t.notify_url, t.result_message,
              t.payout_account_no, t.finished_at,
              m.currency
       FROM gateway_payout_tasks t
       JOIN gateway_merchants m ON m.id = t.merchant_id
       WHERE t.task_no = ? LIMIT 1`,
      [tno]
    );

    if (!task) {
      console.warn('[starpay-callback/payout] tno not found:', tno);
      return res.status(200).send('success');
    }

    const mapped = starpay.mapPayoutStatus(body.sts);
    if (!mapped) return res.status(200).send('success');

    const terminal = ['success', 'failed', 'cancelled'];
    if (terminal.includes(task.status)) return res.status(200).send('success'); // idempotent

    const msg = `StarPay payout callback: sts=${body.sts} sn=${body.sn || ''} sett_amt=${body.sett_amt || ''}`;
    try {
      await taskTransition({
        taskId:    task.id,
        to:        mapped,
        from:      task.status,
        message:   msg,
        actorType: 'system',
        actorId:   null,
      });
    } catch (e) {
      console.error('[starpay-callback/payout] transition error:', e.message);
      if (!(e instanceof TransitionError)) return res.status(200).send('success');
    }

    // Settle balance
    const totalDeduct = Number(task.amount) + Number(task.fee);
    const conn = await db.getConnection();
    try {
      await conn.beginTransaction();
      if (mapped === 'success') {
        await payoutDeduct(conn, {
          merchantId:  task.merchant_id,
          currency:    task.currency,
          totalDeduct,
          refId:       task.id,
          refNo:       task.task_no,
        });
      } else {
        await payoutRefund(conn, {
          merchantId:  task.merchant_id,
          currency:    task.currency,
          totalDeduct,
          refId:       task.id,
          refNo:       task.task_no,
        });
      }
      await conn.commit();
    } catch (e) {
      try { await conn.rollback(); } catch (_) {}
      console.error('[starpay-callback/payout] ledger error:', e.message);
    } finally {
      conn.release();
    }

    if (task.notify_url) {
      setImmediate(() => notifyPayout(db, { ...task, status: mapped }));
    }

    res.status(200).send('success');
  } catch (e) {
    console.error('[starpay-callback/payout] error:', e.message);
    res.status(200).send('success');
  }
});

module.exports = router;
