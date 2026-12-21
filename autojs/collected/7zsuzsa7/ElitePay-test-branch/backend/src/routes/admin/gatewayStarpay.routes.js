'use strict';

/**
 * Admin — StarPay (stario.org) Operations
 */

const router    = require('express').Router();
const db        = require('../../config/db');
const adminAuth = require('../../middleware/adminAuth');
const vault     = require('../../services/gateway/credentialVault.service');
const starpay   = require('../../providers/payment/starpay.provider');

router.use(adminAuth);

// ── Helper ────────────────────────────────────────────────────────────────────

async function loadCreds(credentialId) {
  const [[row]] = await db.execute(
    `SELECT c.credentials_enc, c.enc_iv, c.enc_tag, c.external_id
     FROM gateway_provider_credentials c
     JOIN gateway_payment_providers p ON p.id = c.provider_id
     WHERE c.id = ?
       AND p.code = 'starpay'
       AND c.status = 'active'
     LIMIT 1`,
    [credentialId]
  );
  if (!row) return null;
  return vault.decrypt(row.credentials_enc, row.enc_iv, row.enc_tag);
}

// ── GET /api/admin/gateway/starpay/balance?credential_id=&currency= ───────────

router.get('/balance', async (req, res) => {
  const { credential_id, currency } = req.query;
  if (!credential_id) return res.fail('credential_id is required');

  const creds = await loadCreds(credential_id).catch(() => null);
  if (!creds) return res.fail('Active StarPay credential not found', 404);

  try {
    const result = await starpay.getBalance(creds, currency || null);
    res.ok({ data: result });
  } catch (e) {
    res.fail(e.message, 502);
  }
});

// ── POST /api/admin/gateway/starpay/query-deposit ────────────────────────────
// body: { credential_id, sn }

router.post('/query-deposit', async (req, res) => {
  const { credential_id, sn } = req.body || {};
  if (!credential_id || !sn) return res.fail('credential_id and sn are required');

  const creds = await loadCreds(credential_id).catch(() => null);
  if (!creds) return res.fail('Active StarPay credential not found', 404);

  try {
    const result = await starpay.queryDeposit(creds, sn);
    res.ok({ data: result });
  } catch (e) {
    res.fail(e.message, 502);
  }
});

// ── POST /api/admin/gateway/starpay/query-payout ─────────────────────────────
// body: { credential_id, sn }

router.post('/query-payout', async (req, res) => {
  const { credential_id, sn } = req.body || {};
  if (!credential_id || !sn) return res.fail('credential_id and sn are required');

  const creds = await loadCreds(credential_id).catch(() => null);
  if (!creds) return res.fail('Active StarPay credential not found', 404);

  try {
    const result = await starpay.queryPayout(creds, sn);
    res.ok({ data: result });
  } catch (e) {
    res.fail(e.message, 502);
  }
});

module.exports = router;
