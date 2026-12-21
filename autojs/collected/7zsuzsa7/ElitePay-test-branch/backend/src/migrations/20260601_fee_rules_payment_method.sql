-- gateway_fee_rules: add payment_method filter + make provider_id optional
--
-- NULL provider_id = rule applies regardless of which payment provider is used.
-- NULL payment_method = rule applies to all payment methods.
-- Priority at lookup time: merchant-specific > global, method-specific > any.

ALTER TABLE gateway_fee_rules
  MODIFY COLUMN provider_id BIGINT(20) NULL DEFAULT NULL
    COMMENT 'NULL=任意通道; 设置则限定该通道',
  ADD COLUMN IF NOT EXISTS payment_method VARCHAR(20) NULL DEFAULT NULL
    COMMENT 'NULL=不限; GCASH; MAYA; BANK' AFTER channel_type;
