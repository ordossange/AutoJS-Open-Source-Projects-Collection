'use strict';

/**
 * PayMongo 出款回调(公开,无后台鉴权)。
 * 两种来源都接:
 *   · 建单时带的 callback_url —— PayMongo 在 transfer 终态时直推 transfer / wallet_transaction 对象
 *   · Dashboard/API 注册的 Webhook —— 事件信封 { data: { type:'event', attributes:{ type:'transfer.outward.successful', data:{...} } } }
 *
 * 安全:配置了 PAYMONGO_WEBHOOK_SECRET 就校验 Paymongo-Signature(HMAC-SHA256 `${t}.${rawBody}`);
 *       无论是否校验,载荷只用来定位本地单,状态一律回查 GET /v2/transfers/{id} 后再落库,
 *       伪造回调最多触发一次查询,改不了状态。
 * 永远 200 应答(PayMongo 非 2xx 会退避重试)。
 */

const router = require('express').Router();
const pm = require('../../services/paymongo.service');
const xfer = require('../../services/paymongoTransfer.service');

function extract(body) {
  const d = body?.data || body || {};
  const isEvent = d.type === 'event' || (d.attributes && d.attributes.data);
  const eventType = isEvent ? d.attributes?.type : null;
  const obj = isEvent ? d.attributes?.data : d;
  const t = pm.normalizeTransfer(obj);
  return { eventType, transferId: t?.id || null, referenceNumber: t?.reference_number || null, status: t?.status || null };
}

router.post('/callback', async (req, res) => {
  const sig = req.get('Paymongo-Signature');
  const { webhook_secret } = await pm.getSettings().catch(() => ({ webhook_secret: '' }));
  const verified = pm.verifySignature(sig, req.rawBody, webhook_secret);
  if (verified === false) {
    console.warn('[paymongo-callback] 签名校验失败,忽略');
    return res.status(200).json({ ok: false, message: 'invalid signature' });
  }
  let info;
  try { info = extract(req.body); }
  catch (e) { return res.status(200).json({ ok: false, message: 'bad payload' }); }
  if (!info.transferId && !info.referenceNumber) return res.status(200).json({ ok: true, message: 'ignored' });

  console.log(`[paymongo-callback] ${info.eventType || 'callback_url'} tr=${info.transferId || '-'} ref=${info.referenceNumber || '-'} status=${info.status || '-'} sig=${verified === null ? 'unverified' : 'ok'}`);
  try {
    const row = await xfer.syncByRemote({ transferId: info.transferId, referenceNumber: info.referenceNumber });
    res.status(200).json({ ok: true, matched: !!row, status: row?.status || null });
  } catch (e) {
    console.error('[paymongo-callback] sync error:', e.message);
    res.status(200).json({ ok: false, message: e.message });
  }
});

module.exports = router;
