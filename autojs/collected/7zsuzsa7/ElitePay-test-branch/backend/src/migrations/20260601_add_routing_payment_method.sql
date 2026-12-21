-- Add payment_method filter to gateway_routing_rules
-- NULL = matches any method; 'GCASH' / 'MAYA' = method-specific rules

ALTER TABLE gateway_routing_rules
  ADD COLUMN IF NOT EXISTS payment_method VARCHAR(20) NULL DEFAULT NULL
    COMMENT 'NULL=any, GCASH, MAYA' AFTER channel_type;
