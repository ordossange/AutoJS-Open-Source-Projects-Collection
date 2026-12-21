'use strict';

/**
 * Merchant Balance Query API
 *
 * POST /api/v1/balance/query  — query merchant account balance
 *
 * Signed with HMAC-SHA256 same as payment/payout APIs.
 */

const router = require('express').Router();
const db = require('../../config/db');
const { verifySign, checkTimestamp } = require('../../utils/hmac');

async function logApi(merchantId, path, method, reqBody, resStatus, resBody, ip) {
  try {
    await db.query(
      'INSERT INTO gateway_api_logs (merchant_id,path,method,request_body,response_status,response_body,ip) VALUES (?,?,?,?,?,?,?)',
      [merchantId, path, method, JSON.stringify(reqBody), resStatus, JSON.stringify(resBody), ip]
    );
  } catch {}
}

router.post('/query', async (req, res) => {
  const { api_key, sign } = req.body || {};
  const ip = req.headers['x-forwarded-for'] || req.ip;
  const path = '/v1/balance/query';

  if (!api_key || !sign) {
    const body = { ok: false, message: 'Missing required fields: api_key, sign' };
    await logApi(null, path, 'POST', req.body, 400, body, ip);
    return res.status(400).json(body);
  }

  const tsErr = checkTimestamp(req.body?.timestamp);
  if (tsErr) {
    const body = { ok: false, message: tsErr };
    await logApi(null, path, 'POST', req.body, 400, body, ip);
    return res.status(400).json(body);
  }

  try {
    const [[merchant]] = await db.execute(
      `SELECT id, api_secret, status, currency FROM gateway_merchants WHERE api_key=? LIMIT 1`,
      [api_key]
    );
    if (!merchant || merchant.status !== 'active') {
      const body = { ok: false, message: 'Invalid api_key or merchant disabled' };
      await logApi(null, path, 'POST', req.body, 401, body, ip);
      return res.status(401).json(body);
    }
    if (!verifySign(req.body, merchant.api_secret)) {
      const body = { ok: false, message: 'Invalid signature' };
      await logApi(merchant.id, path, 'POST', req.body, 401, body, ip);
      return res.status(401).json(body);
    }

    const [[bal]] = await db.execute(
      `SELECT available_balance, frozen_balance FROM gateway_merchant_balances
       WHERE merchant_id=? AND currency=? LIMIT 1`,
      [merchant.id, merchant.currency]
    );

    const available = bal ? Number(bal.available_balance) : 0;
    const frozen    = bal ? Number(bal.frozen_balance) : 0;

    const body = {
      ok: true,
      data: {
        currency:          merchant.currency,
        available_balance: available.toFixed(2),
        frozen_balance:    frozen.toFixed(2),
        total_balance:     (available + frozen).toFixed(2),
      },
    };
    await logApi(merchant.id, path, 'POST', req.body, 200, body, ip);
    res.json(body);
  } catch (e) {
    const body = { ok: false, message: e.message };
    await logApi(null, path, 'POST', req.body, 500, body, ip);
    res.status(500).json(body);
  }
});

module.exports = router;
