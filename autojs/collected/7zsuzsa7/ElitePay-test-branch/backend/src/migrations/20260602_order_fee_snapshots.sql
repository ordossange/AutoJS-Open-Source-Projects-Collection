-- Fee snapshots: store the fee rule id used at creation time for audit trail
ALTER TABLE gateway_payment_orders
  ADD COLUMN IF NOT EXISTS fee_rule_id INT UNSIGNED NULL DEFAULT NULL COMMENT 'gateway_merchant_fee_rules.id used';

ALTER TABLE gateway_payout_tasks
  ADD COLUMN IF NOT EXISTS fee_rule_id INT UNSIGNED NULL DEFAULT NULL COMMENT 'gateway_merchant_fee_rules.id used';
