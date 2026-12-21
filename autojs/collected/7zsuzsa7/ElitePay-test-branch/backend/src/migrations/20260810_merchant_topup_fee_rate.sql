-- 商户内充(上分)费率。内充时:上分金额 = 实收金额 - 实收金额*topup_fee_rate。
-- 存费率(rate),如 0.03 = 3%,与 fee_rate/payout_fee_rate 一致。
ALTER TABLE gateway_merchants
  ADD COLUMN IF NOT EXISTS topup_fee_rate DECIMAL(10,6) NOT NULL DEFAULT 0 COMMENT '内充费率(rate,如0.03=3%)' AFTER payout_fee_rate;
