'use strict';

/**
 * Coins Checkout 回调(内充)。
 *
 * POST /api/internal/coins-biz/checkout-callback
 *
 * **回调只当触发器,不作凭据。** 收到之后不看 payload 里的 status,而是回头调官方
 * status-check 确认,确认 SUCCEEDED 才上分(见 coinsBizTopup.syncOne)。理由:
 *   · 官方文档没写回调签名放在哪个 header,验不了签;
 *   · 就算能验,拿官方接口回查也更稳 —— 伪造回调最多让我们多查一次接口,上不了分。
 *
 * 回调注册是人工的(把 UID / API key / 本地址 / 启用功能发给 Coins techops)。
 * 首次收到时会把 header 名打一份日志(不打值),用来找出签名头叫什么,以后要验签就有依据了。
 *
 * 官方要求的应答体是固定结构,不是单纯 200:
 *   {"received": true, "errorCode": "", "errorMsg": "", "data": {}}
 */

const router = require('express').Router();
const rateLimit = require('express-rate-limit');
const coinsBizTopup = require('../../services/coinsBizTopup.service');

const ACK = { received: true, errorCode: '', errorMsg: '', data: {} };
let _headersLogged = false;

// 入口限频:这个端点没有验签(官方没给签名 header 名),任何人都能打。
// 真正的资金判定在官方 status-check,伪造回调上不了分;但不限频的话可以拿它
// 消耗我们的官方调用额度、把出口 IP 打进 429/418。故此处先挡一道,
// 同一单的重复触发再由 syncOne 的去抖(channel_next_check_at)收敛成一次官方调用。
const callbackLimiter = rateLimit({
  windowMs: 60 * 1000,
  max: Number(process.env.COINS_BIZ_CALLBACK_RPM) || 120,
  standardHeaders: true,
  legacyHeaders: false,
  // 超限也回 ACK:对方看到非 2xx 会重推,反而更凶
  handler: (req, res) => res.json(ACK),
});

router.post('/checkout-callback', callbackLimiter, async (req, res) => {
  const b = req.body || {};
  const requestId = b.requestId || b.request_id || null;
  const checkoutId = b.checkoutId || b.checkout_id || null;

  // 先应答再干活:对方 12s 超时就会重推,我们不让它等查询和上分
  res.json(ACK);

  try {
    if (!_headersLogged) {
      _headersLogged = true;
      console.log('[coinsBizCallback] 首次回调,header 名单(供确认签名头叫什么):', Object.keys(req.headers).join(', '));
    }
    console.log(`[coinsBizCallback] requestId=${requestId} checkoutId=${checkoutId} status(仅参考)=${b.status || ''}`);
    if (!requestId && !checkoutId) return;

    // 未知 reference 直接丢弃 —— 绝不能让它触发官方查询,否则这个端点就成了额度消耗器
    const topupId = await coinsBizTopup.findByRef({ checkoutId, requestId });
    if (!topupId) {
      console.warn(`[coinsBizCallback] 未知 reference,不触发官方查询 requestId=${requestId} checkoutId=${checkoutId}`);
      return;
    }
    // 真正的判定在这里:回官方接口查,不信回调里的 status
    const out = await coinsBizTopup.syncOne(topupId);
    console.log('[coinsBizCallback] 处理结果:', JSON.stringify(out));
  } catch (e) {
    console.error('[coinsBizCallback] 处理失败:', e.message);
  }
});

module.exports = router;
