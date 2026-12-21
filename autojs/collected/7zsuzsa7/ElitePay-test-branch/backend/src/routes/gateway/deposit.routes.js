'use strict';

/**
 * Merchant Deposit (代收 / GPO deposit checkout) Gateway API
 *
 * POST /api/v1/deposit/create  — create a deposit order, returns a checkout_url
 * POST /api/v1/deposit/query   — query a deposit order status
 *
 * HMAC auth mirrors payout.routes.js: api_key / sign / nonce / timestamp,
 * merchant looked up by api_key, verifySign(req.body, merchant.api_secret).
 */

const router = require('express').Router();
const db = require('../../config/db');
const { verifySign, checkTimestamp, checkAndInsertNonce } = require('../../utils/hmac');
const { validateNotifyUrl } = require('../../utils/urlSafety');
const deposit = require('../../services/deposit.service');

function getClientIp(req) {
  return String(req.headers['x-forwarded-for'] || req.headers['x-real-ip'] || req.ip || '')
    .split(',')[0].trim();
}
function isIpAllowed(ip, whitelist) {
  if (!whitelist || !whitelist.trim()) return true;
  const allowed = whitelist.split(/[,\n]+/).map(s => s.trim()).filter(Boolean);
  return allowed.includes(ip);
}
async function logApi(merchantId, path, method, reqBody, resStatus, resBody, ip) {
  try {
    await db.query(
      'INSERT INTO gateway_api_logs (merchant_id,path,method,request_body,response_status,response_body,ip) VALUES (?,?,?,?,?,?,?)',
      [merchantId, path, method, JSON.stringify(reqBody), resStatus, JSON.stringify(resBody), ip]
    );
  } catch {}
}
function money2(v) { return (Math.round(Number(v || 0) * 100) / 100).toFixed(2); }

// 商户对外状态映射(内部细分态收敛为商户可理解的少数态)
function merchantStatus(internal) {
  switch (internal) {
    case 'created':
    case 'reviewing': return 'pending';
    case 'waiting_sms':
    case 'processing':
    case 'manual': return 'processing';
    case 'success': return 'success';
    case 'failed': return 'failed';
    case 'expired': return 'expired';
    case 'cancelled': return 'cancelled';
    default: return internal;
  }
}

function checkoutBase(req, order) {
  const configured = String(process.env.CHECKOUT_DOMAIN || '').trim().replace(/\/+$/, '');
  if (order?.checkout_domain) return String(order.checkout_domain).trim().replace(/\/+$/, '');
  if (configured) return configured;
  return `${req.protocol}://${req.get('host')}`;
}

// ── POST /api/v1/deposit/create ───────────────────────────────────────────────
router.post('/create', async (req, res) => {
  const { api_key, sign, nonce, merchant_order_no, amount, currency, notify_url, return_url } = req.body || {};
  const ip = getClientIp(req);
  const path = '/v1/deposit/create';

  if (!api_key || !sign || !merchant_order_no || amount == null) {
    const body = { ok: false, message: 'Missing required fields: api_key, sign, merchant_order_no, amount' };
    await logApi(null, path, 'POST', req.body, 400, body, ip);
    return res.status(400).json(body);
  }
  const tsErr = checkTimestamp(req.body?.timestamp);
  if (tsErr) { const body = { ok: false, message: tsErr }; await logApi(null, path, 'POST', req.body, 400, body, ip); return res.status(400).json(body); }

  const amountNum = Number(amount);
  if (!Number.isFinite(amountNum) || amountNum <= 0) {
    const body = { ok: false, message: 'amount must be a positive number' };
    await logApi(null, path, 'POST', req.body, 400, body, ip); return res.status(400).json(body);
  }
  if (notify_url) {
    const urlErr = validateNotifyUrl(notify_url);
    if (urlErr) { const body = { ok: false, message: urlErr }; await logApi(null, path, 'POST', req.body, 400, body, ip); return res.status(400).json(body); }
  }

  try {
    const [[merchant]] = await db.execute(
      `SELECT id, api_secret, status, currency, environment, ip_whitelist, deposit_enabled, notify_url
         FROM gateway_merchants WHERE api_key=? LIMIT 1`, [api_key]
    );
    if (!merchant || merchant.status !== 'active') {
      const body = { ok: false, message: 'Invalid api_key or merchant disabled' };
      await logApi(null, path, 'POST', req.body, 401, body, ip); return res.status(401).json(body);
    }
    if (!isIpAllowed(ip, merchant.ip_whitelist)) {
      const body = { ok: false, message: 'IP not in whitelist' };
      await logApi(merchant.id, path, 'POST', req.body, 403, body, ip); return res.status(403).json(body);
    }
    if (!verifySign(req.body, merchant.api_secret)) {
      const body = { ok: false, message: 'Invalid signature' };
      await logApi(merchant.id, path, 'POST', req.body, 401, body, ip); return res.status(401).json(body);
    }
    const nonceErr = await checkAndInsertNonce(db, nonce, merchant.id).catch(() => null);
    if (nonceErr) { const body = { ok: false, message: nonceErr }; await logApi(merchant.id, path, 'POST', req.body, 400, body, ip); return res.status(400).json(body); }
    if (!merchant.deposit_enabled) {
      const body = { ok: false, message: 'Deposit service not enabled for this merchant' };
      await logApi(merchant.id, path, 'POST', req.body, 403, body, ip); return res.status(403).json(body);
    }

    const effectiveNotify = notify_url || merchant.notify_url || null;
    const order = await deposit.createOrder({
      merchantId: merchant.id,
      merchantOrderNo: String(merchant_order_no),
      amount: amountNum,
      currency: currency || merchant.currency || 'PHP',
      notifyUrl: effectiveNotify,
      returnUrl: return_url || null,
      environment: merchant.environment === 'sandbox' ? 'sandbox' : 'live',
    });

    const checkout_url = `${checkoutBase(req, order)}/p/${order.session_token}`;
    const body = {
      ok: true,
      data: {
        order_no: order.order_no,
        merchant_order_no: order.merchant_order_no,
        amount: money2(order.amount),
        currency: order.currency,
        status: merchantStatus(order.status),
        environment: order.environment || 'live',
        checkout_url,
      },
    };
    await logApi(merchant.id, path, 'POST', req.body, 200, body, ip);
    res.json(body);
  } catch (e) {
    const status = e.status || (e.code === 'DUPLICATE_ORDER' ? 409 : 500);
    const body = { ok: false, message: e.message };
    await logApi(null, path, 'POST', req.body, status, body, ip);
    res.status(status).json(body);
  }
});

// ── POST /api/v1/deposit/query ────────────────────────────────────────────────
router.post('/query', async (req, res) => {
  const { api_key, sign, order_no, merchant_order_no } = req.body || {};
  const ip = getClientIp(req);
  const path = '/v1/deposit/query';

  if (!api_key || !sign || (!order_no && !merchant_order_no)) {
    const body = { ok: false, message: 'Missing required fields: api_key, sign, and order_no or merchant_order_no' };
    await logApi(null, path, 'POST', req.body, 400, body, ip); return res.status(400).json(body);
  }
  const tsErr = checkTimestamp(req.body?.timestamp);
  if (tsErr) { const body = { ok: false, message: tsErr }; await logApi(null, path, 'POST', req.body, 400, body, ip); return res.status(400).json(body); }

  try {
    const [[merchant]] = await db.execute(
      'SELECT id, api_secret, status FROM gateway_merchants WHERE api_key=? LIMIT 1', [api_key]
    );
    if (!merchant || merchant.status !== 'active') {
      const body = { ok: false, message: 'Invalid api_key or merchant disabled' };
      await logApi(null, path, 'POST', req.body, 401, body, ip); return res.status(401).json(body);
    }
    if (!verifySign(req.body, merchant.api_secret)) {
      const body = { ok: false, message: 'Invalid signature' };
      await logApi(merchant.id, path, 'POST', req.body, 401, body, ip); return res.status(401).json(body);
    }

    const order = await deposit.getForMerchant(merchant.id, { orderNo: order_no, merchantOrderNo: merchant_order_no });
    if (!order) {
      const body = { ok: false, message: 'Order not found' };
      await logApi(merchant.id, path, 'POST', req.body, 404, body, ip); return res.status(404).json(body);
    }
    const body = {
      ok: true,
      data: {
        order_no: order.order_no,
        merchant_order_no: order.merchant_order_no,
        amount: money2(order.amount),
        fee_mode: order.fee_mode || null,
        cashout_amount: order.cashout_amount != null ? money2(order.cashout_amount) : null,
        cashout_fee: order.cashout_fee != null ? money2(order.cashout_fee) : null,
        customer_pay_amount: order.customer_pay_amount != null ? money2(order.customer_pay_amount) : null,
        credited_amount: order.credited_amount != null ? money2(order.credited_amount) : null,
        merchant_fee: order.merchant_fee != null ? money2(order.merchant_fee) : null,
        settle_amount: order.settle_amount != null ? money2(order.settle_amount) : null,
        currency: order.currency,
        status: merchantStatus(order.status),
        environment: order.environment || 'live',
        paid_at: order.paid_at || null,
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
