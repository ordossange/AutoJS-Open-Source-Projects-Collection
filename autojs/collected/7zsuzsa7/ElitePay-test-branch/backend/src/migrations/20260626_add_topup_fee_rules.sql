ALTER TABLE gateway_merchant_fee_rules
  MODIFY COLUMN channel_type ENUM('deposit','payout','topup') NOT NULL;
