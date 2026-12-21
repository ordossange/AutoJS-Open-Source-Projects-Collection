-- Account Provider (卡商) and Agent (代理) modules
-- Run once against gpo_payout_gateway database.

-- 1. Account Providers
CREATE TABLE IF NOT EXISTS gateway_account_providers (
  id                   INT           AUTO_INCREMENT PRIMARY KEY,
  provider_code        VARCHAR(50)   NOT NULL,
  provider_name        VARCHAR(100)  NOT NULL,
  contact_name         VARCHAR(100)  NULL,
  contact_phone        VARCHAR(50)   NULL,
  status               VARCHAR(20)   NOT NULL DEFAULT 'active',
  commission_rate      DECIMAL(8,4)  NOT NULL DEFAULT 0,
  unsettled_commission DECIMAL(15,2) NOT NULL DEFAULT 0,
  total_settled        DECIMAL(15,2) NOT NULL DEFAULT 0,
  settle_method        VARCHAR(50)   NULL DEFAULT 'gcash',
  settle_account_no    VARCHAR(100)  NULL,
  settle_account_name  VARCHAR(100)  NULL,
  settle_bank_name     VARCHAR(100)  NULL,
  remark               TEXT          NULL,
  created_at           DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at           DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  UNIQUE KEY uk_provider_code (provider_code)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- 2. Agents
CREATE TABLE IF NOT EXISTS gateway_agents (
  id                   INT           AUTO_INCREMENT PRIMARY KEY,
  agent_code           VARCHAR(50)   NOT NULL,
  agent_name           VARCHAR(100)  NOT NULL,
  contact_name         VARCHAR(100)  NULL,
  contact_phone        VARCHAR(50)   NULL,
  status               VARCHAR(20)   NOT NULL DEFAULT 'active',
  default_cost_rate    DECIMAL(8,4)  NOT NULL DEFAULT 0,
  unsettled_commission DECIMAL(15,2) NOT NULL DEFAULT 0,
  total_settled        DECIMAL(15,2) NOT NULL DEFAULT 0,
  settle_method        VARCHAR(50)   NULL DEFAULT 'gcash',
  settle_account_no    VARCHAR(100)  NULL,
  settle_account_name  VARCHAR(100)  NULL,
  settle_bank_name     VARCHAR(100)  NULL,
  remark               TEXT          NULL,
  created_at           DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at           DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  UNIQUE KEY uk_agent_code (agent_code)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- 3. Agent-Merchant links
CREATE TABLE IF NOT EXISTS gateway_agent_merchants (
  id              INT          AUTO_INCREMENT PRIMARY KEY,
  agent_id        INT          NOT NULL,
  merchant_id     INT          NOT NULL,
  payout_cost_rate DECIMAL(8,4) NOT NULL DEFAULT 0,
  status          VARCHAR(20)  NOT NULL DEFAULT 'active',
  created_at      DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
  UNIQUE KEY uk_agent_merchant (agent_id, merchant_id),
  KEY idx_merchant_id (merchant_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- 4. Provider commissions (auto-created on payout success)
CREATE TABLE IF NOT EXISTS gateway_provider_commissions (
  id                   BIGINT        AUTO_INCREMENT PRIMARY KEY,
  provider_id          INT           NOT NULL,
  receiver_account_id  BIGINT        NULL,
  payout_task_id       BIGINT        NULL,
  task_no              VARCHAR(100)  NULL,
  payout_amount        DECIMAL(15,2) NOT NULL DEFAULT 0,
  commission_rate      DECIMAL(8,4)  NOT NULL DEFAULT 0,
  commission_amount    DECIMAL(15,2) NOT NULL DEFAULT 0,
  status               VARCHAR(20)   NOT NULL DEFAULT 'pending',
  settlement_id        INT           NULL,
  settled_at           DATETIME      NULL,
  created_at           DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP,
  KEY idx_provider_id (provider_id),
  KEY idx_status (status),
  KEY idx_payout_task_id (payout_task_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- 5. Agent commissions (auto-created on payout success for merchant with agent)
CREATE TABLE IF NOT EXISTS gateway_agent_commissions (
  id                   BIGINT        AUTO_INCREMENT PRIMARY KEY,
  agent_id             INT           NOT NULL,
  merchant_id          INT           NULL,
  payout_task_id       BIGINT        NULL,
  task_no              VARCHAR(100)  NULL,
  transaction_amount   DECIMAL(15,2) NOT NULL DEFAULT 0,
  merchant_rate        DECIMAL(8,4)  NOT NULL DEFAULT 0,
  agent_cost_rate      DECIMAL(8,4)  NOT NULL DEFAULT 0,
  commission_amount    DECIMAL(15,2) NOT NULL DEFAULT 0,
  status               VARCHAR(20)   NOT NULL DEFAULT 'pending',
  settlement_id        INT           NULL,
  settled_at           DATETIME      NULL,
  created_at           DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP,
  KEY idx_agent_id (agent_id),
  KEY idx_status (status),
  KEY idx_payout_task_id (payout_task_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- 6. Settlements (for both providers and agents)
CREATE TABLE IF NOT EXISTS gateway_settlements (
  id                   INT           AUTO_INCREMENT PRIMARY KEY,
  party_type           VARCHAR(30)   NOT NULL,
  party_id             INT           NOT NULL,
  party_name           VARCHAR(100)  NULL,
  commission_count     INT           NOT NULL DEFAULT 0,
  total_commission     DECIMAL(15,2) NOT NULL DEFAULT 0,
  status               VARCHAR(20)   NOT NULL DEFAULT 'pending',
  settle_method        VARCHAR(50)   NULL,
  settle_account_no    VARCHAR(100)  NULL,
  settle_account_name  VARCHAR(100)  NULL,
  gpo_expense_id       INT           NULL,
  paid_at              DATETIME      NULL,
  remark               TEXT          NULL,
  created_by           INT           NULL,
  created_at           DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at           DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  KEY idx_party (party_type, party_id),
  KEY idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- 7. Add provider_id to receiver accounts
ALTER TABLE gateway_receiver_accounts
  ADD COLUMN IF NOT EXISTS provider_id INT NULL DEFAULT NULL AFTER status;

-- 8. Add agent_id to merchants
ALTER TABLE gateway_merchants
  ADD COLUMN IF NOT EXISTS agent_id INT NULL DEFAULT NULL;
