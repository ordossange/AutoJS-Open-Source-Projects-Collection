-- Merchant billing type:
--   topup_fee  : fee deducted at topup time, balance += amount - fee. Payout fee = 0.
--   payout_fee : full topup amount added to balance, fee charged per payout transaction.
ALTER TABLE gateway_merchants
  ADD COLUMN merchant_type  ENUM('topup_fee','payout_fee') NOT NULL DEFAULT 'topup_fee' AFTER fee_rate,
  ADD COLUMN payout_fee_rate DECIMAL(8,6) NOT NULL DEFAULT 0 AFTER merchant_type;
