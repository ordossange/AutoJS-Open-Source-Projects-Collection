'use strict';

const router = require('express').Router();
const db = require('../../config/db');
const { verifySign, checkTimestamp, checkAndInsertNonce } = require('../../utils/hmac');
const { dispatchDeposit } = require('../../services/depositDispatch.service');
const { calcFee } = require('../../services/feeCalculation.service');
const { validateNotifyUrl } = require('../../utils/urlSafety');

async function logApi(merchantId, path, method, reqBody, resStatus, resBody, ip) {
  try {
    await db.query(
      'INSERT INTO gateway_api_logs (merchant_id,path,method,request_body,response_status,response_body,ip) VALUES (?,?,?,?,?,?,?)',
      [merchantId, path, method, JSON.stringify(reqBody), resStatus, JSON.stringify(resBody), ip]
    );
  } catch {}
}

function genOrderNo() {
  const d = new Date().toISOString().slice(0, 10).replace(/-/g, '');
  return 'PO' + d + Date.now().toString(36).toUpperCase() + Math.random().toString(36).slice(2, 5).toUpperCase();
}

router.post('/create', async (req, res) => {
  const { api_key, merchant_order_no, amount, sign, nonce } = req.body;
  const ip = req.headers['x-forwarded-for'] || req.ip;

  if (!api_key || !merchant_order_no || !amount || !sign || !nonce || !req.body?.timestamp) {
    const body = { ok: false, message: 'Missing required fields: api_key, merchant_order_no, amount, timestamp, nonce, sign' };
    await logApi(null, '/v1/payment/create', 'POST', req.body, 400, body, ip);
    return res.status(400).json(body);
  }

  const tsErr = checkTimestamp(req.body?.timestamp);
  if (tsErr) {
    const body = { ok: false, message: tsErr };
    await logApi(null, '/v1/payment/create', 'POST', req.body, 400, body, ip);
    return res.status(400).json(body);
  }

  const amountNum = Number(amount);
  if (!Number.isFinite(amountNum) || amountNum <= 0) {
    const body = { ok: false, message: 'amount must be a positive number' };
    await logApi(null, '/v1/payment/create', 'POST', req.body, 400, body, ip);
    return res.status(400).json(body);
  }

  try {
    const [rows] = await db.query(
      `SELECT id, api_secret, status, environment, currency AS def_currency, deposit_enabled, payin_notify_url, notify_url
       FROM gateway_merchants WHERE api_key=? LIMIT 1`,
      [api_key]
    );
    const merchant = rows[0];

    if (!merchant || merchant.status !== 'active') {
      const body = { ok: false, message: 'Invalid api_key or merchant disabled' };
      await logApi(null, '/v1/payment/create', 'POST', req.body, 401, body, ip);
      return res.status(401).json(body);
    }

    // 旧三方代收暂不支持沙盒:沙盒商户在此建单会打到真实上游,直接拒绝。
    if (merchant.environment === 'sandbox') {
      const body = { ok: false, message: 'Sandbox is not supported on this endpoint. Use /v1/deposit (GPO checkout) for sandbox testing, or switch the merchant to live.' };
      await logApi(merchant.id, '/v1/payment/create', 'POST', req.body, 403, body, ip);
      return res.status(403).json(body);
    }

    if (!verifySign(req.body, merchant.api_secret)) {
      const body = { ok: false, message: 'Invalid signature' };
      await logApi(merchant.id, '/v1/payment/create', 'POST', req.body, 401, body, ip);
      return res.status(401).json(body);
    }

    // Nonce check AFTER signature verify
    const nonceErr = await checkAndInsertNonce(db, nonce, merchant.id).catch(() => null);
    if (nonceErr) {
      const body = { ok: false, message: nonceErr };
      await logApi(merchant.id, '/v1/payment/create', 'POST', req.body, 400, body, ip);
      return res.status(400).json(body);
    }

    if (!merchant.deposit_enabled) {
      const body = { ok: false, message: 'Deposit service not enabled for this merchant' };
      await logApi(merchant.id, '/v1/payment/create', 'POST', req.body, 403, body, ip);
      return res.status(403).json(body);
    }

    const { currency = merchant.def_currency || 'PHP', payment_method, payer_name, payer_mobile, payer_email, notify_url, remark } = req.body;
    const effectiveNotifyUrl = notify_url || merchant.payin_notify_url || merchant.notify_url || null;

    if (effectiveNotifyUrl) {
      const urlErr = validateNotifyUrl(effectiveNotifyUrl);
      if (urlErr) {
        const body = { ok: false, message: urlErr };
        await logApi(merchant.id, '/v1/payment/create', 'POST', req.body, 400, body, ip);
        return res.status(400).json(body);
      }
    }

    const method  = payment_method || 'GCASH';
    const orderNo = genOrderNo();
    const expireAt = new Date(Date.now() + 30 * 60 * 1000);

    // Fee lookup: gateway_merchant_fee_rules, fall back to 0
    // Use the resolved method (with default) so rules tied to a specific payment_method are matched
    // even when the merchant omits payment_method from the request.
    const feeResult = await calcFee(db, {
      merchantId:    merchant.id,
      channelType:   'deposit',
      paymentMethod: method,
      amount:        amountNum,
      currency,
    });
    const feeAmount = feeResult ? feeResult.fee : 0;
    const feeRuleId = feeResult?.rule?.id || null;
    const netAmount = Math.round((amountNum - feeAmount) * 100) / 100;

    try {
      await db.query(
        `INSERT INTO gateway_payment_orders
           (order_no,merchant_id,merchant_order_no,amount,fee_amount,net_amount,currency,
            payment_method,payer_name,payer_mobile,payer_email,notify_url,expire_at,remark,fee_rule_id,status)
         VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,'pending')`,
        [orderNo, merchant.id, merchant_order_no, amountNum, feeAmount, netAmount, currency,
         method, payer_name||null, payer_mobile||null, payer_email||null,
         effectiveNotifyUrl, expireAt, remark||null, feeRuleId]
      );
    } catch (e) {
      if (e.code === 'ER_DUP_ENTRY') {
        const body = { ok: false, message: 'Duplicate merchant_order_no' };
        await logApi(merchant.id, '/v1/payment/create', 'POST', req.body, 400, body, ip);
        return res.status(400).json(body);
      }
      throw e;
    }

    // Auto-dispatch via routing engine (PGPay / Starpay / ...)
    const callbackBase = (process.env.BASE_URL || '').replace(/\/$/, '');
    let payUrl = null;
    try {
      const dispatched = await dispatchDeposit(db, {
        merchantId:    merchant.id,
        orderNo,
        amount:        amountNum,
        currency,
        paymentMethod: method,
        // notifyUrl is built after we know the provider; dispatch service receives a builder fn
        notifyUrlBase: callbackBase,
        remark:        remark || merchant_order_no || undefined,
      });
      const actualNotifyUrl = `${callbackBase}/api/internal/${dispatched.providerCode}/deposit-callback`;

      payUrl = dispatched.payUrl || null;
      await db.query(
        `UPDATE gateway_payment_orders
         SET provider_code=?, provider_order_id=?, pay_url=?, status='processing', updated_at=NOW()
         WHERE order_no=?`,
        [dispatched.providerCode, dispatched.providerOrderId || null, payUrl, orderNo]
      );

      // Store the actual notify URL used (for reference/retry)
      await db.query(
        `UPDATE gateway_payment_orders SET provider_notify_url=? WHERE order_no=?`,
        [actualNotifyUrl, orderNo]
      ).catch(() => {}); // column may not exist yet — safe to ignore
    } catch (dispatchErr) {
      console.error('[payment/create] dispatch failed for', orderNo, ':', dispatchErr.message);
      await db.query(
        `UPDATE gateway_payment_orders SET status='failed', updated_at=NOW() WHERE order_no=?`,
        [orderNo]
      );
      const body = { ok: false, message: `Payment channel error: ${dispatchErr.message}` };
      await logApi(merchant.id, '/v1/payment/create', 'POST', req.body, 502, body, ip);
      return res.status(502).json(body);
    }

    const body = {
      ok: true,
      data: {
        order_no: orderNo, merchant_order_no,
        amount: amountNum, fee_amount: feeAmount, net_amount: netAmount,
        currency, payment_method: method,
        status: 'processing', pay_url: payUrl, expire_at: expireAt,
      },
    };
    await logApi(merchant.id, '/v1/payment/create', 'POST', req.body, 200, body, ip);
    return res.json(body);
  } catch (e) {
    const body = { ok: false, message: e.message };
    await logApi(null, '/v1/payment/create', 'POST', req.body, 500, body, ip);
    res.status(500).json(body);
  }
});

router.post('/query', async (req, res) => {
  const { api_key, order_no, merchant_order_no, sign } = req.body;
  const ip = req.headers['x-forwarded-for'] || req.ip;

  if (!api_key || !sign || (!order_no && !merchant_order_no)) {
    const body = { ok: false, message: 'Missing required fields' };
    await logApi(null, '/v1/payment/query', 'POST', req.body, 400, body, ip);
    return res.status(400).json(body);
  }

  const tsErr = checkTimestamp(req.body?.timestamp);
  if (tsErr) {
    const body = { ok: false, message: tsErr };
    await logApi(null, '/v1/payment/query', 'POST', req.body, 400, body, ip);
    return res.status(400).json(body);
  }

  try {
    const [rows] = await db.query(
      'SELECT id,api_secret,status AS merchant_status FROM gateway_merchants WHERE api_key=? LIMIT 1',
      [api_key]
    );
    const merchant = rows[0];
    if (!merchant || merchant.merchant_status !== 'active') {
      const body = { ok: false, message: 'Invalid api_key' };
      await logApi(null, '/v1/payment/query', 'POST', req.body, 401, body, ip);
      return res.status(401).json(body);
    }

    if (!verifySign(req.body, merchant.api_secret)) {
      const body = { ok: false, message: 'Invalid signature' };
      await logApi(merchant.id, '/v1/payment/query', 'POST', req.body, 401, body, ip);
      return res.status(401).json(body);
    }

    const col = order_no ? 'order_no' : 'merchant_order_no';
    const val = order_no || merchant_order_no;
    const [orders] = await db.query(
      `SELECT order_no,merchant_order_no,amount,fee_amount,net_amount,currency,
              payment_method,pay_url,status,
              callback_status,callback_attempts,receipt_no,expire_at,completed_at,created_at
       FROM gateway_payment_orders WHERE merchant_id=? AND ${col}=? LIMIT 1`,
      [merchant.id, val]
    );
    if (!orders[0]) {
      const body = { ok: false, message: 'Order not found' };
      await logApi(merchant.id, '/v1/payment/query', 'POST', req.body, 404, body, ip);
      return res.status(404).json(body);
    }
    const body = { ok: true, data: orders[0] };
    await logApi(merchant.id, '/v1/payment/query', 'POST', req.body, 200, body, ip);
    res.json(body);
  } catch (e) {
    const body = { ok: false, message: e.message };
    await logApi(null, '/v1/payment/query', 'POST', req.body, 500, body, ip);
    res.status(500).json(body);
  }
});

module.exports = router;
