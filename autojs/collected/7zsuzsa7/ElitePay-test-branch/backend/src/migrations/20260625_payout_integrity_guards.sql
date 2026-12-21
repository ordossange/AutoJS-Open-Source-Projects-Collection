-- Integrity guards for GPO payout flow.
-- These objects also exist in older standalone sql/scripts; keep them here so
-- the automatic migration runner can bring fresh deployments to the same shape.

CREATE TABLE IF NOT EXISTS gateway_receiver_accounts (
  id                  BIGINT       NOT NULL AUTO_INCREMENT,
  account_no          VARCHAR(180) NOT NULL,
  account_name        VARCHAR(160) NULL,
  region              VARCHAR(100) NULL,
  status              ENUM('active','disabled') NOT NULL DEFAULT 'active',
  last_gpo_code       VARCHAR(100) NULL,
  last_gpo_account_id BIGINT       NULL,
  last_payout_at      DATETIME     NULL,
  last_payout_task_id BIGINT       NULL,
  notes               TEXT         NULL,
  created_at          DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at          DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (id),
  UNIQUE KEY uk_account_no (account_no),
  KEY idx_region (region),
  KEY idx_status (status),
  KEY idx_last_gpo_code (last_gpo_code)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

ALTER TABLE gateway_payout_tasks
  ADD UNIQUE KEY IF NOT EXISTS uk_merchant_order (merchant_id, merchant_order_no);
