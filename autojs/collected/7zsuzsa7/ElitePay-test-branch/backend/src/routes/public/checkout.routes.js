'use strict';

/**
 * Public deposit checkout (收银台) — NO auth, session_token in the URL path.
 *
 * Returns ONLY customer-facing information. Never expose the GPO account id,
 * protocol mobile, proxy, real balance, or internal error details.
 *
 * Mounted at /api/public/pay.
 */

const router = require('express').Router();
const depositAmount = require('../../services/depositAmount.service');
const deposit = require('../../services/deposit.service');
const sandbox = require('../../services/sandbox.service');

const TERMINAL = ['success', 'failed', 'expired', 'cancelled', 'manual'];
// 已提交给 GPO、上游未给终态。对客户是一个独立的界面:「已提交,正在确认到账,请勿重复支付」,
// 不给重试、不给取消 —— 客户分不清「没提交上」和「提交了正在等」,而这两者的正确操作相反。
const CONFIRMING = 'confirming';

function money2(v) { return (Math.round(Number(v || 0) * 100) / 100).toFixed(2); }

// manual(人工复核)对客户走的也是在途界面,不是结果页。到达 manual 的每一条路
// ——「过期后底层其实成功」「已提交后取消」「confirming 超时」—— 钱都可能已经动了,
// 而结果页会说「未完成,未扣款」并给一个 Retry 按钮。那正是 #44 修的那个 bug。
const IN_FLIGHT_STATUS = [CONFIRMING, 'manual'];

// 「出款已提交之后客户点了取消」是 manual 里唯一需要自己的页面的一种。
//
// 为什么不能复用另外两页:
//   · 复用 confirming 那页 → 客户点完 Cancel 页面一个像素都没变(订单 10 的现场),
//     等于系统没听见
//   · 复用「Payment Cancelled / No amount was charged」那页 → 钱可能已经在动
//     (底层 mt 此刻就是 processing),对客户说「已取消,未扣款」而实际扣了,
//     比转圈严重得多
// 所以要第三个页面,而不是把它塞进现有两个里的任何一个。
const CANCEL_REVIEW = 'cancel_review';
const CANCEL_AFTER_SUBMIT = 'CANCEL_AFTER_SUBMIT';

/**
 * 补一条订单的公开状态。需要看最近一条 attempt 的 failure_code,所以是异步的 ——
 * 每个出口都必须走它,漏一处就会出现「一个接口说 cancel_review、另一个说 confirming」
 * 的分裂。
 */
async function publicStatusOf(order) {
  if (order.status !== 'manual') return customerStatus(order.status);
  const att = await deposit.getActiveAttempt(order.id).catch(() => null);
  return att?.failure_code === CANCEL_AFTER_SUBMIT ? CANCEL_REVIEW : customerStatus(order.status);
}

/**
 * cancel_review 页那个圈能转多久。
 *
 * 无限转圈 = 页面在撒谎:manual 只有人工能推动,系统兑现不了「马上就有结果」。
 * 所以给一个真实的终点 —— 出款确认窗口(DEPOSIT_CASHOUT_CONFIRM_WINDOW_MIN)。
 * 窗口一过页面就停轮询,改说「仍在核实,客服会联系你」,并把参考号留给客户。
 * 窗口值只有后端知道,所以由后端下发,免得两边各写一个数然后飘掉。
 */
async function reviewSecondsLeft(order, publicStatus) {
  if (publicStatus !== CANCEL_REVIEW) return null;
  const att = await deposit.getActiveAttempt(order.id).catch(() => null);
  const since = att?.submitted_at ? new Date(att.submitted_at).getTime() : null;
  if (!since) return 0;
  const endsAt = since + deposit.CASHOUT_CONFIRM_WINDOW_MIN * 60 * 1000;
  return Math.max(0, Math.floor((endsAt - Date.now()) / 1000));
}

function stepOf(o, publicStatus) {
  if (publicStatus === CANCEL_REVIEW) return CANCEL_REVIEW;
  if (IN_FLIGHT_STATUS.includes(o.status)) return 'confirming';
  if (TERMINAL.includes(o.status)) return 'result';
  if (['waiting_sms', 'processing', 'reviewing'].includes(o.status)) return 'waiting';
  return o.customer_mobile ? 'choose' : 'mobile'; // created
}
// 客户可见状态(收敛内部细分态)。cancel_review 由 publicStatusOf 在这之上再分一次。
function customerStatus(s) {
  if (s === 'created' || s === 'reviewing') return 'pending';
  if (IN_FLIGHT_STATUS.includes(s)) return CONFIRMING;
  if (s === 'waiting_sms' || s === 'processing') return 'processing';
  return s; // success/failed/expired/cancelled
}
function secondsLeft(o) {
  if (TERMINAL.includes(o.status)) return null;
  // 在途不再有倒计时:客户的支付窗口已经关了,现在等的是上游,而不是等客户做什么。
  if (IN_FLIGHT_STATUS.includes(o.status)) return null;
  if (!o.expired_at) return null;
  const ms = new Date(o.expired_at).getTime() - Date.now();
  return ms > 0 ? Math.floor(ms / 1000) : 0;
}

// 在途期间对任何"再付一次/作废重发"的动作统一拒绝,并且话要说清楚。
const IN_FLIGHT_MESSAGE = 'Your payment has been submitted and we are confirming it. Please do not pay again.';

async function loadOrder(req, res) {
  const order = await deposit.getBySessionToken(req.params.token);
  if (!order) { res.status(404).json({ ok: false, message: 'Not found' }); return null; }
  return order;
}

// GET /:token — full checkout state
router.get('/:token', async (req, res) => {
  try {
    const order = await loadOrder(req, res);
    if (!order) return;

    const merchant = await deposit.getMerchant(order.merchant_id);
    const feeRate = Number(merchant?.deposit_fee_rate || 0);
    const q = depositAmount.quote(order.amount, feeRate);
    const fitFits = depositAmount.fitBalanceAvailable(order.amount, deposit.MIN_CASHOUT);

    // 每商户付款模式:both=二选;full_credit/fit_balance=只提供该一种。
    const offer = ['both', 'full_credit', 'fit_balance'].includes(merchant?.deposit_fee_mode) ? merchant.deposit_fee_mode : 'both';
    const defaultMode = ['full_credit', 'fit_balance'].includes(merchant?.deposit_default_mode) ? merchant.deposit_default_mode : null;
    // 商户只提供某一种时,另一种标记不可用;fit 还需满足上分门槛。
    const fullAvailable = offer !== 'fit_balance';
    const fitAvailable = offer !== 'full_credit' && !!fitFits;
    const publicStatus = await publicStatusOf(order);
    res.json({
      ok: true,
      data: {
        // 客户得知道自己在给**谁**付钱。原来这页只有一个订单号,看不出是哪家店。
        // 只给展示名 —— merchant 对象里还有 api_secret,一个字段都不许多传。
        merchant: merchant?.merchant_name || null,
        // 对客户只给商户自己的订单号(客户认得),不暴露平台内部单号 GPD...(规划 §3)
        reference: order.merchant_order_no || null,
        amount: money2(order.amount),
        currency: order.currency,
        environment: order.environment || 'live',
        status: publicStatus,
        step: stepOf(order, publicStatus),
        review_seconds_left: await reviewSecondsLeft(order, publicStatus),
        customer_mobile: order.customer_mobile || null,
        fee_mode_config: { offer, default: defaultMode },
        // cashout_amount = 真正打给 GCash 的本金。没有它,收银台的金额明细就凑不出一条
        // 加得起来的账:本金 + GCash 手续费 = 客户实付。原来只有 pay/get/fee 三个数,
        // 而 pay 和 get 恒等,于是明细里两行同一个数、中间夹一行手续费(实测 1020/20/1020)。
        quote: {
          full_credit: {
            principal: q.full_credit.cashout_amount_str,
            pay: q.full_credit.customer_pay_amount_str,
            get: q.full_credit.credited_amount_str,
            cashout_fee: q.full_credit.cashout_fee_str,
            available: fullAvailable,
          },
          fit_balance: {
            principal: q.fit_balance.cashout_amount_str,
            pay: q.fit_balance.customer_pay_amount_str,
            get: q.fit_balance.credited_amount_str,
            cashout_fee: q.fit_balance.cashout_fee_str,
            available: fitAvailable,
          },
        },
        credited_amount: order.credited_amount != null ? money2(order.credited_amount) : null,
        // 成功页给客户一个能和自己 GCash 记录对上的号。只有成功态才查 —— 其它状态
        // 页面不显示它,没必要为此多跑一条 JOIN。
        receipt_ref: order.status === 'success' ? await deposit.getReceiptRef(order.id) : null,
        fee_mode: order.fee_mode || null,
        seconds_left: secondsLeft(order),
        // 商户返回页(仅结果态用,展示「返回商户」按钮);是商户自己的 URL,非内部信息。
        return_url: (TERMINAL.includes(order.status) && order.return_url) ? order.return_url : null,
      },
    });
  } catch (e) {
    res.status(500).json({ ok: false, message: 'Server error' });
  }
});

// POST /:token/mobile — set customer GCash mobile
router.post('/:token/mobile', async (req, res) => {
  try {
    const order = await loadOrder(req, res);
    if (!order) return;
    // 手机号只能在开始出款前设置:在途/终态一律拒绝(避免与已发起 cashout 的收款号不一致)。
    if (!['created', 'reviewing'].includes(order.status)) {
      return res.status(400).json({ ok: false, message: 'This payment can no longer be changed' });
    }

    const { order: updated } = await deposit.setCustomerMobile(order, req.body?.mobile);
    res.json({ ok: true, data: { mobile: updated.customer_mobile } });
  } catch (e) {
    if (e.code === 'BAD_MOBILE') return res.status(400).json({ ok: false, message: 'Please enter a valid GCash mobile number' });
    res.status(400).json({ ok: false, message: 'Could not save mobile number' });
  }
});

// POST /:token/start — begin the cash-out for the chosen fee mode
router.post('/:token/start', async (req, res) => {
  try {
    const order = await loadOrder(req, res);
    if (!order) return;
    const feeMode = req.body?.fee_mode;
    if (!['full_credit', 'fit_balance'].includes(feeMode)) {
      return res.status(400).json({ ok: false, message: 'Please choose a payment option' });
    }
    if (!order.customer_mobile) return res.status(400).json({ ok: false, message: 'Please enter your GCash number first' });
    // 在途判断要排在终态判断**之前**:manual 名义上是终态,但对客户是在途,
    // 说「Order is already finalized」等于告诉他这事结了 —— 而钱可能还在动。
    if (IN_FLIGHT_STATUS.includes(order.status)) return res.status(409).json({ ok: false, message: IN_FLIGHT_MESSAGE });
    if (TERMINAL.includes(order.status)) return res.status(400).json({ ok: false, message: 'Order is already finalized' });
    if (order.status === 'waiting_sms' || order.status === 'processing') {
      return res.json({ ok: true, data: { status: 'waiting_sms', seconds_left: secondsLeft(order) } });
    }

    const r = await deposit.startAttempt(order, feeMode);
    res.json({ ok: true, data: { status: 'waiting_sms', seconds_left: secondsLeft(r.order) } });
  } catch (e) {
    // Internal reasons (no account / submit failed / fit unavailable) are logged
    // inside the service; the customer only ever sees a generic message.
    if (e.code === 'FIT_UNAVAILABLE') {
      return res.status(400).json({ ok: false, message: 'This option is not available for this amount. Please choose the other option.' });
    }
    if (e.code === 'EXPIRED') return res.status(400).json({ ok: false, message: 'This payment has expired. Please start a new one.' });
    console.warn(`[checkout] start failed for order ${req.params.token?.slice(0, 8)}…: ${e.code || ''} ${e.message}`);
    res.status(200).json({ ok: false, message: 'Payment is temporarily unavailable. Please try again later.' });
  }
});

// GET /:token/status — lightweight polling
router.get('/:token/status', async (req, res) => {
  try {
    const order = await loadOrder(req, res);
    if (!order) return;
    const statusForPoll = await publicStatusOf(order);
    res.json({
      ok: true,
      data: {
        status: statusForPoll,
        credited_amount: order.credited_amount != null ? money2(order.credited_amount) : null,
        seconds_left: secondsLeft(order),
        review_seconds_left: await reviewSecondsLeft(order, statusForPoll),
        return_url: (TERMINAL.includes(order.status) && order.return_url) ? order.return_url : null,
      },
    });
  } catch (e) {
    res.status(500).json({ ok: false, message: 'Server error' });
  }
});

// POST /:token/cancel
router.post('/:token/cancel', async (req, res) => {
  try {
    const order = await loadOrder(req, res);
    if (!order) return;
    if (IN_FLIGHT_STATUS.includes(order.status)) return res.status(409).json({ ok: false, message: IN_FLIGHT_MESSAGE });
    const r = await deposit.cancelOrder(order);
    // 取消成功后立刻把新状态给回去 —— 客户点完到页面变化之间不能有「什么都没发生」
    // 的空窗,那正是订单 10 的现场。
    const fresh = await deposit.getByOrderNo(order.order_no).catch(() => null);
    const publicStatus = fresh ? await publicStatusOf(fresh) : customerStatus(r.status || order.status);
    res.json({ ok: true, data: {
      status: publicStatus,
      step: stepOf(fresh || order, publicStatus),
      review_seconds_left: fresh ? await reviewSecondsLeft(fresh, publicStatus) : null,
    } });
  } catch (e) {
    if (e.code === 'IN_FLIGHT') return res.status(409).json({ ok: false, message: IN_FLIGHT_MESSAGE });
    res.status(400).json({ ok: false, message: 'Could not cancel this payment' });
  }
});

// POST /:token/sandbox-pay {result:'success'|'failed'} — 沙盒收银台模拟支付。
// 仅 environment='sandbox' 的订单可用;真实单一律拒绝。发真实签名的商户回调。
router.post('/:token/sandbox-pay', async (req, res) => {
  try {
    const order = await loadOrder(req, res);
    if (!order) return;
    if (order.environment !== 'sandbox') {
      return res.status(400).json({ ok: false, message: 'Not a sandbox order' });
    }
    const result = req.body?.result === 'failed' ? 'failed' : 'success';
    const r = await sandbox.finishSandboxDeposit(order.id, result, { actorType: 'customer' });
    if (!r.ok) return res.status(400).json({ ok: false, message: r.reason === 'terminal' ? 'Order is already finalized' : 'Cannot simulate this order' });
    const fresh = await deposit.getByOrderNo(order.order_no);
    res.json({ ok: true, data: { status: await publicStatusOf(fresh), return_url: fresh.return_url || null } });
  } catch (e) {
    res.status(500).json({ ok: false, message: 'Server error' });
  }
});

// POST /:token/retry
router.post('/:token/retry', async (req, res) => {
  try {
    const order = await loadOrder(req, res);
    if (!order) return;
    if (IN_FLIGHT_STATUS.includes(order.status)) return res.status(409).json({ ok: false, message: IN_FLIGHT_MESSAGE });
    await deposit.retry(order);
    res.json({ ok: true, data: { status: 'created', step: 'choose' } });
  } catch (e) {
    if (e.code === 'IN_FLIGHT') return res.status(409).json({ ok: false, message: IN_FLIGHT_MESSAGE });
    if (e.code === 'EXPIRED') return res.status(400).json({ ok: false, message: 'This payment has expired. Please start a new one.' });
    if (e.code === 'CONFIRM_WINDOW') return res.status(429).json({ ok: false, message: e.message });
    res.status(400).json({ ok: false, message: 'Could not retry this payment' });
  }
});

module.exports = router;
