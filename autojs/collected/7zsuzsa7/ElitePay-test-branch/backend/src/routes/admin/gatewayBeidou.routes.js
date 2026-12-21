'use strict';

/**
 * Admin — Beidou (北斗支付) Operations
 *
 * Endpoints for manually triggering Beidou operations from the admin panel.
 * All require admin authentication.
 */

const router    = require('express').Router();
const db        = require('../../config/db');
const adminAuth = require('../../middleware/adminAuth');
const vault     = require('../../services/gateway/credentialVault.service');
const beidou    = require('../../providers/payment/beidou.provider');
const { transition: taskTransition } = require('../../services/taskTransition.service');
const { writeTaskLog } = require('../../services/taskLogService');

router.use(adminAuth);

// ── Helper: load+decrypt active Beidou credential by id ──────────────────────

async function loadCreds(credentialId) {
  const [[row]] = await db.execute(
    `SELECT c.credentials_enc, c.enc_iv, c.enc_tag, c.external_id
     FROM gateway_provider_credentials c
     JOIN gateway_payment_providers p ON p.id = c.provider_id
     WHERE c.id = ?
       AND p.code = 'beidou'
       AND c.status = 'active'
     LIMIT 1`,
    [credentialId]
  );
  if (!row) return null;
  const creds = vault.decrypt(row.credentials_enc, row.enc_iv, row.enc_tag);
  return { ...creds, external_id: row.external_id };
}

// ── GET /api/admin/gateway/beidou/balance?credential_id= ─────────────────────

router.get('/balance', async (req, res) => {
  const { credential_id } = req.query;
  if (!credential_id) return res.fail('credential_id is required');

  const creds = await loadCreds(credential_id).catch(() => null);
  if (!creds) return res.fail('Active Beidou credential not found', 404);

  try {
    const result = await beidou.getBalance(creds);
    res.ok({ balance: result.data, raw: result });
  } catch (e) {
    res.fail(e.message, 502);
  }
});

// ── POST /api/admin/gateway/beidou/query-payout ───────────────────────────────
// body: { credential_id, merchant_order_id }

router.post('/query-payout', async (req, res) => {
  const { credential_id, merchant_order_id } = req.body || {};
  if (!credential_id || !merchant_order_id) return res.fail('credential_id and merchant_order_id are required');

  const creds = await loadCreds(credential_id).catch(() => null);
  if (!creds) return res.fail('Active Beidou credential not found', 404);

  try {
    const result = await beidou.queryPayout(creds, merchant_order_id);
    res.ok({ data: result.data, raw: result });
  } catch (e) {
    res.fail(e.message, 502);
  }
});

// ── POST /api/admin/gateway/beidou/query-deposit ──────────────────────────────
// body: { credential_id, merchant_order_id }

router.post('/query-deposit', async (req, res) => {
  const { credential_id, merchant_order_id } = req.body || {};
  if (!credential_id || !merchant_order_id) return res.fail('credential_id and merchant_order_id are required');

  const creds = await loadCreds(credential_id).catch(() => null);
  if (!creds) return res.fail('Active Beidou credential not found', 404);

  try {
    const result = await beidou.queryDeposit(creds, merchant_order_id);
    res.ok({ data: result.data, raw: result });
  } catch (e) {
    res.fail(e.message, 502);
  }
});

module.exports = router;
