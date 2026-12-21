'use strict';

// 开放 API:商户服务端创建 Coins 内充单并拿回收款账号,轮巡到账后自动上分。
// 鉴权与代收/代付一致:api_key + timestamp + nonce + sign(HMAC over params using api_secret)。
const router = require('express').Router();
const db = require('../../config/db');
const { verifySign, checkTimestamp, checkAndInsertNonce } = require('../../utils/hmac');
const { validateNotifyUrl } = require('../../utils/urlSafety');
const topupEngine = require('../../services/topupEngine.service');
const coinsBizTopup = require('../../services/coinsBizTopup.service');

async function logApi(merchantId, path, method, reqBody, resStatus, resBody, ip) {
  try {
    await db.query(
      'INSERT INTO gateway_api_logs (merchant_id,path,method,request_body,response_status,response_body,ip) VALUES (?,?,?,?,?,?,?)',
      [merchantId, path, method, JSON.stringify(reqBody), resStatus, JSON.stringify(resBody), ip]
    );
  } catch {}
}
function genTopupNo() {
  const d = new Date().toISOString().slice(0, 10).replace(/-/g, '');
  return 'TU' + d + Date.now().toString(36).toUpperCase() + Math.random().toString(36).slice(2, 5).toUpperCase();
}

// 通用:校验 api_key+timestamp+nonce+sign,返回 merchant 或 null(已写好错误响应)
async function authMerchant(req, res, path) {
  const ip = req.headers['x-forwarded-for'] || req.ip;
  const { api_key, sign, nonce } = req.body || {};
  if (!api_key || !sign || !nonce || !req.body?.timestamp) {
    const body = { ok: false, message: 'Missing required fields: api_key, timestamp, nonce, sign' };
    await logApi(null, path, 'POST', req.body, 400, body, ip); res.status(400).json(body); return null;
  }
  const tsErr = checkTimestamp(req.body.timestamp);
  if (tsErr) { const body = { ok: false, message: tsErr }; await logApi(null, path, 'POST', req.body, 400, body, ip); res.status(400).json(body); return null; }
  const [rows] = await db.query(
    'SELECT id, api_secret, status, currency AS def_currency, notify_url FROM gateway_merchants WHERE api_key=? LIMIT 1', [api_key]
  );
  const merchant = rows[0];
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

// 创建 Coins 内充单 → 分配收款账号
router.post('/create', async (req, res) => {
  const ip = req.headers['x-forwarded-for'] || req.ip;
  const path = '/v1/topup/create';
  const merchant = await authMerchant(req, res, path);
  if (!merchant) return;

  const amountNum = Number(req.body.amount);
  if (!Number.isFinite(amountNum) || amountNum <= 0) {
    const body = { ok: false, message: 'amount must be a positive number' };
    await logApi(merchant.id, path, 'POST', req.body, 400, body, ip); return res.status(400).json(body);
  }
  const currency = req.body.currency || merchant.def_currency || 'PHP';
  const remark = req.body.remark || req.body.merchant_order_no || null;
  // 收款通道:COINS(默认,兼容旧接法)| PAYMONGO(InstaPay/PESONet 转到 PayMongo 钱包)
  const channel = String(req.body.channel || req.body.payment_method || 'COINS').toUpperCase();
  if (!['COINS', 'PAYMONGO', 'COINS_BIZ'].includes(channel)) {
    const body = { ok: false, message: 'channel must be COINS, COINS_BIZ or PAYMONGO' };
    await logApi(merchant.id, path, 'POST', req.body, 400, body, ip); return res.status(400).json(body);
  }
  // Coins checkout 固定按 PHP 收款,而这里的 currency 是商户传的。
  // 不拦的话会出现「实收 ₱100、按 USD 上分 100」—— 直接的资金损失。
  if (channel === 'COINS_BIZ' && String(currency).trim().toUpperCase() !== 'PHP') {
    const body = { ok: false, message: 'COINS_BIZ only supports PHP' };
    await logApi(merchant.id, path, 'POST', req.body, 400, body, ip); return res.status(400).json(body);
  }
  const notifyUrl = req.body.notify_url || merchant.notify_url || null;
  if (notifyUrl) {
    const urlErr = validateNotifyUrl(notifyUrl);
    if (urlErr) { const body = { ok: false, message: urlErr }; await logApi(merchant.id, path, 'POST', req.body, 400, body, ip); return res.status(400).json(body); }
  }

  try {
    const topupNo = genTopupNo();
    // COINS_BIZ 的收款链接官方最长只给 30 分钟,单子的过期时间必须跟它对齐 ——
    // 否则会出现「平台单还没过期、链接已经打不开」,商户点开是死的。
    const expireAt = new Date(Date.now() + (channel === 'COINS_BIZ' ? coinsBizTopup.CONFIRM_DEADLINE_SEC * 1000 : 60 * 60 * 1000));
    const [r] = await db.query(
      `INSERT INTO gateway_merchant_topups (topup_no,merchant_id,amount,currency,status,expire_at,remark,payment_method,channel,notify_url)
       VALUES (?,?,?,?,'pending',?,?,?,?,?)`,
      [topupNo, merchant.id, amountNum, currency, expireAt, remark, channel, channel, notifyUrl]
    );
    const topupId = r.insertId;

    // Coins 商务账号:不进池,按单建一张官方收款单,返回链接 + App 深链
    if (channel === 'COINS_BIZ') {
      let co;
      try { co = await coinsBizTopup.createForTopup(topupId); }
      catch (e) {
        const body = { ok: false, message: 'Failed to create Coins checkout: ' + e.message, topup_no: topupNo };
        await logApi(merchant.id, path, 'POST', req.body, 503, body, ip); return res.status(503).json(body);
      }
      // 两个时间必须分开,且 expire_at 的语义是「还能付款到什么时候」——
      // 老客户端读的就是它,给成内部宽限(35 分钟)会让商户以为链接那时还能打开。
      const payExpireAt = new Date(Date.now() + coinsBizTopup.EXPIRE_SEC * 1000);
      const body = {
        ok: true, topup_no: topupNo, amount: amountNum, currency, status: 'waiting_payment',
        channel, pay_url: co.checkout_url, deeplink_url: co.deeplink_url,
        expire_at: payExpireAt.toISOString(),        // 付款截止(= 链接失效),老客户端读这个
        pay_expire_at: payExpireAt.toISOString(),    // 同上,语义更明确的别名
        confirm_deadline: expireAt.toISOString(),    // 内部:等官方终态的截止,比付款截止晚
      };
      await logApi(merchant.id, path, 'POST', req.body, 200, body, ip);
      return res.json(body);
    }

    let recv;
    try { recv = await topupEngine.assign(topupId); }
    catch (e) {
      const body = { ok: false, message: `No available ${channel} receiving account, try later: ` + e.message, topup_no: topupNo };
      await logApi(merchant.id, path, 'POST', req.body, 503, body, ip); return res.status(503).json(body);
    }
    const body = {
      ok: true, topup_no: topupNo, amount: amountNum, currency, status: 'waiting_payment',
      channel, receiver_bank: channel === 'PAYMONGO' ? 'PayMongo' : 'Coins',
      receiver_account: recv?.receiver_account || recv?.receiver_phone || null, receiver_name: recv?.receiver_name || null,
      expire_at: expireAt.toISOString(),
    };
    await logApi(merchant.id, path, 'POST', req.body, 200, body, ip);
    res.json(body);
  } catch (e) {
    const body = { ok: false, message: e.message };
    await logApi(merchant.id, path, 'POST', req.body, 500, body, ip); res.status(500).json(body);
  }
});

// 查询内充单状态
router.post('/query', async (req, res) => {
  const ip = req.headers['x-forwarded-for'] || req.ip;
  const path = '/v1/topup/query';
  const merchant = await authMerchant(req, res, path);
  if (!merchant) return;
  const { topup_no } = req.body;
  if (!topup_no) { const body = { ok: false, message: 'topup_no required' }; await logApi(merchant.id, path, 'POST', req.body, 400, body, ip); return res.status(400).json(body); }
  try {
    const [[t]] = await db.query(
      `SELECT topup_no,amount,currency,status,received_amount,fee_amount,credit_amount,
              assigned_account_no AS receiver_account, channel_pay_url AS pay_url, channel_deeplink AS deeplink_url,
              completed_at, created_at
         FROM gateway_merchant_topups WHERE topup_no=? AND merchant_id=?`,
      [topup_no, merchant.id]
    );
    if (!t) { const body = { ok: false, message: 'Topup not found' }; await logApi(merchant.id, path, 'POST', req.body, 404, body, ip); return res.status(404).json(body); }
    const body = { ok: true, ...t };
    await logApi(merchant.id, path, 'POST', req.body, 200, body, ip);
    res.json(body);
  } catch (e) {
    const body = { ok: false, message: e.message };
    await logApi(merchant.id, path, 'POST', req.body, 500, body, ip); res.status(500).json(body);
  }
});

module.exports = router;
