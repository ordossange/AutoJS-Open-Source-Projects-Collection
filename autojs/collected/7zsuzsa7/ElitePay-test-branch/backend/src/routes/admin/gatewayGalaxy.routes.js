'use strict';

/**
 * Admin — Galaxy (銀河系統) Operations
 */

const router    = require('express').Router();
const db        = require('../../config/db');
const adminAuth = require('../../middleware/adminAuth');
const vault     = require('../../services/gateway/credentialVault.service');
const galaxy    = require('../../providers/payment/galaxy.provider');

router.use(adminAuth);

// ── Helper ────────────────────────────────────────────────────────────────────

async function loadCreds(credentialId) {
  const [[row]] = await db.execute(
    `SELECT c.credentials_enc, c.enc_iv, c.enc_tag, c.external_id
     FROM gateway_provider_credentials c
     JOIN gateway_payment_providers p ON p.id = c.provider_id
     WHERE c.id = ?
       AND p.code = 'galaxy'
       AND c.status = 'active'
     LIMIT 1`,
    [credentialId]
  );
  if (!row) return null;
  return vault.decrypt(row.credentials_enc, row.enc_iv, row.enc_tag);
}

// ── GET /api/admin/gateway/galaxy/balance?credential_id= ─────────────────────

router.get('/balance', async (req, res) => {
  const { credential_id } = req.query;
  if (!credential_id) return res.fail('credential_id is required');

  const creds = await loadCreds(credential_id).catch(() => null);
  if (!creds) return res.fail('Active Galaxy credential not found', 404);

  try {
    const result = await galaxy.getBalance(creds);
    res.ok({ balance: result.balance, pending_balance: result.pending_balance, raw: result });
  } catch (e) {
    res.fail(e.message, 502);
  }
});

// ── POST /api/admin/gateway/galaxy/query-order ────────────────────────────────
// body: { credential_id, order_id }

router.post('/query-order', async (req, res) => {
  const { credential_id, order_id } = req.body || {};
  if (!credential_id || !order_id) return res.fail('credential_id and order_id are required');

  const creds = await loadCreds(credential_id).catch(() => null);
  if (!creds) return res.fail('Active Galaxy credential not found', 404);

  try {
    const result = await galaxy.queryOrder(creds, order_id);
    res.ok({ data: result, raw: result });
  } catch (e) {
    res.fail(e.message, 502);
  }
});

module.exports = router;
