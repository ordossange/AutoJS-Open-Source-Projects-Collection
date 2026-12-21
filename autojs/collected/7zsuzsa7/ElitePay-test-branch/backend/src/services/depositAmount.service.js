'use strict';

/**
 * GPO 代收金额口径。规划见 docs/gpo-deposit-checkout-plan.md §5。
 *
 * 官方 Pa Cash Out 收 2% 服务费(该费用实际由我们收到)。客户需明确看到:
 *   Pay = 客户 GCash 实际支付;  Get(credited) = 商户给客户上分。
 *
 * 两种付款模式:
 *   FULL CREDIT — 余额充足:cashout_amount = 订单金额,客户支付 = 金额*(1+2%),上分 = 客户支付。
 *   FIT BALANCE — 只有基础金额:客户支付 = 订单金额,上分 = 订单金额,
 *                 实际 Pa Cash Out 金额向下取 2 位(确保客户实付不超过页面展示)。
 *
 * 所有计算用整数分(cents)避免浮点误差,对外再转回 2 位小数字符串/数字。
 */

const CASHOUT_FEE_RATE = 0.02; // 官方 GCASHOUT 服务费率

// —— 分/元互转(四舍五入到分;floor 版单独提供) ——
function toCents(v) { return Math.round(Number(v) * 100); }
function centsRound(cents) { return Math.round(cents); }
function centsFloor(cents) { return Math.floor(cents + 1e-6); } // 容忍浮点毛刺后向下取整
function money(cents) { return Math.round(cents) / 100; }       // number, 2dp
function money2(cents) { return (Math.round(cents) / 100).toFixed(2); } // string "x.xx"

/**
 * @param {number|string} orderAmount 订单基础金额(元)
 * @param {'full_credit'|'fit_balance'} feeMode
 * @param {number} [merchantFeeRate] 商户代收费率(rate,如 0.01)
 * @returns {{
 *   fee_mode, cashout_amount, cashout_fee, cashout_fee_rate,
 *   customer_pay_amount, credited_amount, merchant_fee_rate, merchant_fee, settle_amount
 * }} 各字段为 number(2dp);另附 *_str 字符串版
 */
function compute(orderAmount, feeMode, merchantFeeRate = 0) {
  const amountC = toCents(orderAmount);
  if (!(amountC > 0)) throw new Error('order amount must be positive');
  const feeRate = Number(merchantFeeRate) || 0;

  let cashoutC, feeC, payC, creditedC;

  if (feeMode === 'full_credit') {
    // 客户支付 = 金额 + 金额*2%;上分 = 客户支付;底层 cashout = 订单金额
    cashoutC = amountC;
    feeC = centsRound(amountC * CASHOUT_FEE_RATE);
    payC = amountC + feeC;
    creditedC = payC;
  } else if (feeMode === 'fit_balance') {
    // 客户支付 = 订单金额;上分 = 订单金额;
    // 底层 cashout 向下取 2 位: cashout = floor(pay / 1.02); fee = pay - cashout
    payC = amountC;
    creditedC = amountC;
    cashoutC = centsFloor(payC / (1 + CASHOUT_FEE_RATE));
    feeC = payC - cashoutC;
  } else {
    throw new Error(`unknown fee_mode: ${feeMode}`);
  }

  // 商户手续费按 credited_amount 计;商户余额增加 = credited - merchant_fee
  const merchantFeeC = centsRound(creditedC * feeRate);
  const settleC = creditedC - merchantFeeC;

  const out = {
    fee_mode: feeMode,
    cashout_fee_rate: CASHOUT_FEE_RATE,
    cashout_amount: money(cashoutC),
    cashout_fee: money(feeC),
    customer_pay_amount: money(payC),
    credited_amount: money(creditedC),
    merchant_fee_rate: feeRate,
    merchant_fee: money(merchantFeeC),
    settle_amount: money(settleC),
  };
  // 字符串版(回调/展示,避免 JSON number 精度)
  out.cashout_amount_str = money2(cashoutC);
  out.cashout_fee_str = money2(feeC);
  out.customer_pay_amount_str = money2(payC);
  out.credited_amount_str = money2(creditedC);
  out.merchant_fee_str = money2(merchantFeeC);
  out.settle_amount_str = money2(settleC);
  return out;
}

/**
 * 两种模式一起算,给收银台选择页用。
 * @returns {{ full_credit: object, fit_balance: object }}
 */
function quote(orderAmount, merchantFeeRate = 0) {
  return {
    full_credit: compute(orderAmount, 'full_credit', merchantFeeRate),
    fit_balance: compute(orderAmount, 'fit_balance', merchantFeeRate),
  };
}

/**
 * FIT BALANCE 是否可用:最低门槛针对「上分金额(credited)」,而非底层 cashout。
 * FIT 下 credited = 订单金额,所以等价于「订单金额 >= 门槛」。允许底层 cashout
 * 因扣 2% 而略低于门槛(业务上以客户实得的上分金额为准)。
 * @param {number|string} orderAmount
 * @param {number} minCredited 最低上分金额(元)
 */
function fitBalanceAvailable(orderAmount, minCredited) {
  const r = compute(orderAmount, 'fit_balance');
  return r.credited_amount >= Number(minCredited || 0);
}

module.exports = { CASHOUT_FEE_RATE, compute, quote, fitBalanceAvailable, money, money2 };
