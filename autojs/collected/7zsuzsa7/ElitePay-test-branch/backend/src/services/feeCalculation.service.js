'use strict';

/**
 * Merchant fee calculation service.
 *
 * Queries gateway_merchant_fee_rules for the best matching rule, then
 * computes the fee owed by the merchant to the platform.
 *
 * Rule priority (highest → lowest):
 *   1. same payment_method, higher priority value
 *   2. any payment_method (NULL), higher priority value
 *   Within same specificity, higher priority INT wins; ties broken by id ASC.
 *
 * Returns null when no enabled rule matches — callers fall back to 0 fee.
 *
 * @param {object} db
 * @param {object} opts
 * @param {number} opts.merchantId
 * @param {'deposit'|'payout'} opts.channelType
 * @param {string|null} [opts.paymentMethod]
 * @param {number} opts.amount
 * @param {string} [opts.currency]
 *
 * @returns {Promise<{fee: number, net: number, rule: object}|null>}
 */
async function calcFee(db, { merchantId, channelType, paymentMethod, amount, currency = 'PHP' }) {
  const method = paymentMethod ? String(paymentMethod).toUpperCase() : null;

  // 内充(上分)费率:按商户 topup_fee_rate 单一百分比直接算,不走 fee_rules。
  if (channelType === 'topup') {
    const [[m]] = await db.execute('SELECT topup_fee_rate FROM gateway_merchants WHERE id=?', [merchantId]);
    const rate = m ? Number(m.topup_fee_rate) || 0 : 0;
    const fee = Math.round(Number(amount) * rate * 100) / 100;
    const net = Math.round((Number(amount) - fee) * 100) / 100;
    return { fee, net, rule: { fee_type: 'percent', percent_fee: rate, source: 'merchant.topup_fee_rate' } };
  }

  const [rules] = await db.execute(
    `SELECT * FROM gateway_merchant_fee_rules
     WHERE enabled = 1
       AND merchant_id = ?
       AND channel_type = ?
       AND currency = ?
       AND (min_amount IS NULL OR min_amount <= ?)
       AND (max_amount IS NULL OR max_amount >= ?)
       AND (payment_method = ? OR payment_method IS NULL)
     ORDER BY
       (payment_method IS NOT NULL) DESC,
       priority DESC,
       id ASC
     LIMIT 1`,
    [merchantId, channelType, currency, amount, amount, method]
  );

  if (!rules.length) {
    console.warn('[calcFee] no rule matched:', { merchantId, channelType, method, currency, amount });
    return null;
  }

  const rule = rules[0];
  let fee = 0;

  if (rule.fee_type === 'fixed') {
    fee = Number(rule.fixed_fee);
  } else if (rule.fee_type === 'percent') {
    fee = amount * Number(rule.percent_fee);
  } else {
    // mixed: percent + fixed
    fee = amount * Number(rule.percent_fee) + Number(rule.fixed_fee);
  }

  if (rule.min_fee != null) fee = Math.max(fee, Number(rule.min_fee));
  if (rule.max_fee != null) fee = Math.min(fee, Number(rule.max_fee));

  fee = Math.round(fee * 100) / 100;
  const net = Math.round((amount - fee) * 100) / 100;

  return { fee, net, rule };
}

module.exports = { calcFee };
