-- Merchant fee rules: configurable per channel_type + payment_method
-- This is separate from gateway_fee_rules (which tracks channel/provider costs)
CREATE TABLE IF NOT EXISTS gateway_merchant_fee_rules (
  id            BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
  merchant_id   BIGINT UNSIGNED NOT NULL,
  channel_type  ENUM('deposit','payout') NOT NULL,
  payment_method VARCHAR(20) NULL DEFAULT NULL COMMENT 'NULL = any method',
  currency      VARCHAR(10) NOT NULL DEFAULT 'PHP',
  min_amount    DECIMAL(18,2) NULL DEFAULT NULL,
  max_amount    DECIMAL(18,2) NULL DEFAULT NULL,
  fee_type      ENUM('percent','fixed','mixed') NOT NULL DEFAULT 'percent',
  percent_fee   DECIMAL(10,6) NOT NULL DEFAULT 0 COMMENT 'e.g. 0.006 = 0.6%',
  fixed_fee     DECIMAL(18,2) NOT NULL DEFAULT 0,
  min_fee       DECIMAL(18,2) NULL DEFAULT NULL,
  max_fee       DECIMAL(18,2) NULL DEFAULT NULL,
  priority      INT NOT NULL DEFAULT 0 COMMENT 'higher = evaluated first',
  enabled       TINYINT(1) NOT NULL DEFAULT 1,
  notes         VARCHAR(255) NULL DEFAULT NULL,
  created_at    DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at    DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  INDEX idx_merchant_channel (merchant_id, channel_type, enabled),
  CONSTRAINT fk_mfr_merchant FOREIGN KEY (merchant_id) REFERENCES gateway_merchants(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Migrate existing fee_rate / payout_fee_rate as default rules (percent type)
INSERT INTO gateway_merchant_fee_rules
  (merchant_id, channel_type, currency, fee_type, percent_fee, priority, notes)
SELECT id, 'deposit', currency, 'percent', fee_rate, 0, 'Migrated from merchant.fee_rate'
FROM gateway_merchants
WHERE fee_rate > 0;

INSERT INTO gateway_merchant_fee_rules
  (merchant_id, channel_type, currency, fee_type, percent_fee, priority, notes)
SELECT id, 'payout', currency, 'percent', payout_fee_rate, 0, 'Migrated from merchant.payout_fee_rate'
FROM gateway_merchants
WHERE payout_fee_rate > 0;
