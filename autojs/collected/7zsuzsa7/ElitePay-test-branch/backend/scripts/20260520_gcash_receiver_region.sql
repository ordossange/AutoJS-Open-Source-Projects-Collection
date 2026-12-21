-- GCash Receiver Region & Same-GPO Window Feature
-- Run once against gpo_payout_gateway database.

-- 1. Receiver account profile table
CREATE TABLE IF NOT EXISTS gateway_receiver_accounts (
  id                  BIGINT       AUTO_INCREMENT PRIMARY KEY,
  account_no          VARCHAR(50)  NOT NULL,
  account_name        VARCHAR(100) NULL,
  region              VARCHAR(100) NULL,
  status              VARCHAR(20)  NOT NULL DEFAULT 'active',
  last_gpo_code       VARCHAR(100) NULL,
  last_gpo_account_id BIGINT       NULL,
  last_payout_at      DATETIME     NULL,
  last_payout_task_id BIGINT       NULL,
  first_seen_at       DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
  created_at          DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at          DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  UNIQUE KEY uk_account_no (account_no),
  KEY idx_region (region),
  KEY idx_status (status),
  KEY idx_last_gpo_code (last_gpo_code)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- 2. Add region snapshot + hold fields to gateway_payout_tasks
ALTER TABLE gateway_payout_tasks
  ADD COLUMN IF NOT EXISTS receiver_region    VARCHAR(100) NULL AFTER payout_bank_name,
  ADD COLUMN IF NOT EXISTS preferred_gpo_code VARCHAR(64)  NULL AFTER receiver_region,
  ADD COLUMN IF NOT EXISTS hold_reason        VARCHAR(80)  NULL AFTER preferred_gpo_code,
  ADD COLUMN IF NOT EXISTS hold_until         DATETIME     NULL AFTER hold_reason;

-- Index for scheduler query
ALTER TABLE gateway_payout_tasks
  ADD KEY IF NOT EXISTS idx_hold_until (hold_until);

-- 3. Add gpo_region cache to cloud_phone_bindings
ALTER TABLE cloud_phone_bindings
  ADD COLUMN IF NOT EXISTS gpo_region VARCHAR(100) NULL AFTER gpo_login_mobile;
