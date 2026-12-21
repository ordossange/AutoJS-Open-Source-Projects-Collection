'use strict';

/**
 * Galaxy (銀河系統) Callback Receiver
 *
 * Galaxy sends callbacks as FormData (application/x-www-form-urlencoded).
 * Respond "SUCCESS" on success; Galaxy retries up to 10 times (1 min interval).
 *
 * Shared callback endpoint for both payout and deposit — differentiated by
 * looking up which table contains the order_id.
 *
 * Auth: MD5 signature (verified via galaxy.verifyCallback)
 * Credential lookup: gateway_provider_credentials.external_id = body.merchant
 */

const router  = require('express').Router();
const db      = require('../../config/db');
const vault   = require('../../services/gateway/credentialVault.service');
const galaxy  = require('../../providers/payment/galaxy.provider');
const { transition: taskTransition, TransitionError } = require('../../services/taskTransition.service');

// Galaxy sends FormData — ensure urlencoded body is parsed
router.use(require('express').urlencoded({ extended: false }));

// ── Helper: resolve credentials by merchant ID ────────────────────────────────

async function resolveCredsByMerchant(merchant) {
  const [[row]] = await db.execute(
    `SELECT c.credentials_enc, c.enc_iv, c.enc_tag
     FROM gateway_provider_credentials c
     JOIN gateway_payment_providers p ON p.id = c.provider_id
     WHERE p.code = 'galaxy'
       AND c.external_id = ?
       AND c.status = 'active'
     LIMIT 1`,
    [String(merchant)]
  );
  if (!row) return null;
  return vault.decrypt(row.credentials_enc, row.enc_iv, row.enc_tag);
}

// ── Unified callback ──────────────────────────────────────────────────────────
// POST /api/internal/galaxy/callback
//
// Galaxy body: merchant, order_id, amount, status, message, [remark], sign

router.post('/callback', async (req, res) => {
  const body = req.body || {};

  try {
    const creds = await resolveCredsByMerchant(body.merchant);
    if (!creds) {
      console.warn('[galaxy-callback] unknown merchant:', body.merchant);
      return res.status(200).send('FAIL');
    }

    if (!galaxy.verifyCallback(body, creds.secretKey)) {
      console.warn('[galaxy-callback] signature mismatch for merchant:', body.merchant);
      return res.status(200).send('FAIL');
    }

    const orderId = body.order_id;
    if (!orderId) return res.status(200).send('FAIL');

    // Try payout task first
    const [[task]] = await db.execute(
      `SELECT id, status FROM gateway_payout_tasks WHERE task_no = ? LIMIT 1`,
      [orderId]
    );

    if (task) {
      const mapped = galaxy.mapPayoutStatus(body.status);
      if (!mapped) return res.status(200).send('SUCCESS');

      const terminal = ['success', 'failed', 'cancelled'];
      if (!terminal.includes(task.status)) {
        const msg = `Galaxy callback: status=${body.status} msg=${body.message || ''}${body.remark ? ' remark=' + body.remark : ''}`;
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
          console.error('[galaxy-callback] transition error:', e.message);
          if (!(e instanceof TransitionError)) return res.status(200).send('FAIL');
        }
      }
      return res.status(200).send('SUCCESS');
    }

    // Fall through to deposit orders
    const mapped = galaxy.mapDepositStatus(body.status);
    await db.execute(
      `UPDATE gateway_payment_orders
       SET status = ?,
           updated_at = NOW()
       WHERE order_no = ?`,
      [mapped, orderId]
    ).catch(() => {});

    res.status(200).send('SUCCESS');
  } catch (e) {
    console.error('[galaxy-callback] error:', e.message);
    res.status(200).send('FAIL');
  }
});

module.exports = router;
