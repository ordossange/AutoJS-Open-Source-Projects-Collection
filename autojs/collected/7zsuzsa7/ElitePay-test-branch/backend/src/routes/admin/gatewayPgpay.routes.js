'use strict';

const router    = require('express').Router();
const db        = require('../../config/db');
const adminAuth = require('../../middleware/adminAuth');
const vault     = require('../../services/gateway/credentialVault.service');
const pgpay     = require('../../providers/payment/pgpay.provider');

router.use(adminAuth);

async function loadCreds(credentialId) {
  const [[row]] = await db.execute(
    `SELECT c.credentials_enc, c.enc_iv, c.enc_tag
     FROM gateway_provider_credentials c
     JOIN gateway_payment_providers p ON p.id = c.provider_id
     WHERE c.id = ?
       AND p.code = 'pgpay'
       AND c.status = 'active'
     LIMIT 1`,
    [credentialId]
  );
  if (!row) return null;
  return vault.decrypt(row.credentials_enc, row.enc_iv, row.enc_tag);
}

router.get('/balance', async (req, res) => {
  const { credential_id, currency } = req.query;
  if (!credential_id) return res.fail('credential_id is required');

  const creds = await loadCreds(credential_id).catch(() => null);
  if (!creds) return res.fail('Active PGPay credential not found', 404);

  try {
    const result = await pgpay.getBalance(creds, currency || null);
    res.ok({ data: result });
  } catch (e) {
    res.fail(e.message, 502);
  }
});

router.post('/query-deposit', async (req, res) => {
  const { credential_id, merchant_order_no } = req.body || {};
  if (!credential_id || !merchant_order_no) return res.fail('credential_id and merchant_order_no are required');

  const creds = await loadCreds(credential_id).catch(() => null);
  if (!creds) return res.fail('Active PGPay credential not found', 404);

  try {
    const result = await pgpay.queryDeposit(creds, merchant_order_no);
    res.ok({ data: result });
  } catch (e) {
    res.fail(e.message, 502);
  }
});

router.post('/query-payout', async (req, res) => {
  const { credential_id, merchant_order_no } = req.body || {};
  if (!credential_id || !merchant_order_no) return res.fail('credential_id and merchant_order_no are required');

  const creds = await loadCreds(credential_id).catch(() => null);
  if (!creds) return res.fail('Active PGPay credential not found', 404);

  try {
    const result = await pgpay.queryPayout(creds, merchant_order_no);
    res.ok({ data: result });
  } catch (e) {
    res.fail(e.message, 502);
  }
});

module.exports = router;
