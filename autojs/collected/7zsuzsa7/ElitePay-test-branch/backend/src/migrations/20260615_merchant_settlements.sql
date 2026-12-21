-- Merchant balance disbursement (下发). A settlement freezes the amount from the
-- merchant's available balance (pending), then deducts it on pay or refunds it on
-- cancel. The actual money transfer is done off-platform; this only records it and
-- moves the ledger.
CREATE TABLE IF NOT EXISTS gateway_merchant_settlements (
  id             BIGINT AUTO_INCREMENT PRIMARY KEY,
  merchant_id    BIGINT NOT NULL,
  amount         DECIMAL(18,2) NOT NULL,
  currency       VARCHAR(8) NOT NULL DEFAULT 'PHP',
  status         ENUM('pending','paid','cancelled') NOT NULL DEFAULT 'pending',
  settle_method  VARCHAR(32) NULL,
  settle_account VARCHAR(255) NULL,
  remark         VARCHAR(500) NULL,
  created_by     BIGINT NULL,
  paid_by        BIGINT NULL,
  created_at     DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  paid_at        DATETIME NULL,
  INDEX idx_merchant_status (merchant_id, status)
);
