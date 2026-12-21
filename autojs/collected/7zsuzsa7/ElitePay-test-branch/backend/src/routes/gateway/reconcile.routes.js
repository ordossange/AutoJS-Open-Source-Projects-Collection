'use strict';

/**
 * Merchant Daily Reconciliation API
 *
 * POST /api/v1/reconcile/statement — pull the T-1 (or given bizDate) statement:
 *   per-order items + summary + balance snapshot, paginated with a cursor.
 *
 * Auth: body-based api_key/timestamp/nonce/sign, HMAC-SHA256 over the request
 * params (same scheme as coins-topup / payment / payout). Gated behind the
 * per-merchant `daily_recon_enabled` flag: disabled merchants get HTTP 403.
 *
 * Response envelope: { ok:true, data:{...} } on success, { ok:false, message }
 * on error — identical to the other /api/v1 gateway endpoints.
 */

const router = require('express').Router();
const db = require('../../config/db');
const { verifySign, checkTimestamp, checkAndInsertNonce } = require('../../utils/hmac');
const { buildStatement } = require('../../services/reconStatement.service');

async function logApi(merchantId, path, method, reqBody, resStatus, resBody, ip) {
  try {
    await db.query(
      'INSERT INTO gateway_api_logs (merchant_id,path,method,request_body,response_status,response_body,ip) VALUES (?,?,?,?,?,?,?)',
      [merchantId, path, method, JSON.stringify(reqBody), resStatus, JSON.stringify(resBody), ip]
    );
  } catch {}
}

// Authenticate merchant from body-signed request. Returns the merchant row
// (including daily_recon_enabled) or null after writing the error response.
async function authMerchant(req, res, path, ip) {
  const { api_key, sign, nonce } = req.body || {};
  if (!api_key || !sign || !nonce || !req.body?.timestamp) {
    const body = { ok: false, message: 'Missing required fields: api_key, timestamp, nonce, sign' };
    await logApi(null, path, 'POST', req.body, 400, body, ip); res.status(400).json(body); return null;
  }
  const tsErr = checkTimestamp(req.body.timestamp);
  if (tsErr) { const body = { ok: false, message: tsErr }; await logApi(null, path, 'POST', req.body, 400, body, ip); res.status(400).json(body); return null; }

  const [[merchant]] = await db.query(
    'SELECT id, api_secret, status, currency, daily_recon_enabled FROM gateway_merchants WHERE api_key=? LIMIT 1',
    [api_key]
  );
  if (!merchant || merchant.status !== 'active') {
    const body = { ok: false, message: 'Invalid api_key or merchant disabled' };
    await logApi(null, path, 'POST', req.body, 401, body, ip); res.status(401).json(body); return null;
  }
  if (!verifySign(req.body, merchant.api_secret)) {
    const body = { ok: false, message: 'Invalid signature' };
    await logApi(merchant.id, path, 'POST', req.body, 401, body, ip); res.status(401).json(body); return null;
  }
  const nonceErr = await checkAndInsertNonce(db, nonce, merchant.id).catch(() => null);
  if (nonceErr) { const body = { ok: false, message: nonceErr }; await logApi(merchant.id, path, 'POST', req.body, 400, body, ip); res.status(400).json(body); return null; }

  return merchant;
}

// ── POST /api/v1/reconcile/statement ─────────────────────────────────────────
router.post('/statement', async (req, res) => {
  const ip = req.headers['x-forwarded-for'] || req.ip;
  const path = '/v1/reconcile/statement';

  const merchant = await authMerchant(req, res, path, ip);
  if (!merchant) return;

  // Gate on the per-merchant daily reconciliation switch.
  if (!merchant.daily_recon_enabled) {
    const body = { ok: false, message: 'reconciliation not enabled' };
    await logApi(merchant.id, path, 'POST', req.body, 403, body, ip);
    return res.status(403).json(body);
  }

  const { bizDate, bizType, cursor, limit } = req.body || {};
  if (!/^\d{4}-\d{2}-\d{2}$/.test(String(bizDate || ''))) {
    const body = { ok: false, message: 'bizDate is required (YYYY-MM-DD)' };
    await logApi(merchant.id, path, 'POST', req.body, 400, body, ip);
    return res.status(400).json(body);
  }
  if (bizType != null && !['payin', 'payout', 'all'].includes(bizType)) {
    const body = { ok: false, message: "bizType must be one of payin|payout|all" };
    await logApi(merchant.id, path, 'POST', req.body, 400, body, ip);
    return res.status(400).json(body);
  }

  try {
    const data = await buildStatement(
      merchant.id,
      bizDate,
      bizType || 'all',
      cursor || null,
      limit
    );
    const body = { ok: true, data };
    await logApi(merchant.id, path, 'POST', req.body, 200, body, ip);
    res.json(body);
  } catch (e) {
    const body = { ok: false, message: e.message };
    await logApi(merchant.id, path, 'POST', req.body, 500, body, ip);
    res.status(500).json(body);
  }
});

module.exports = router;
