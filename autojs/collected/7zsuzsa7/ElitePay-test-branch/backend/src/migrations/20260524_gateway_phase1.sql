-- ============================================================
-- Phase 1: Four-Party Payment Gateway — Configuration Tables
-- Created: 2026-05-24
--
-- Phase 1 scope: config/management only.
-- No routing, no real fund movement, no impact on existing payout flow.
-- All new features default to inactive/disabled.
-- ============================================================

-- Payment provider catalog
CREATE TABLE IF NOT EXISTS gateway_payment_providers (
  id            BIGINT        NOT NULL AUTO_INCREMENT,
  name          VARCHAR(100)  NOT NULL,
  code          VARCHAR(50)   NOT NULL,
  provider_type ENUM('deposit','payout','both') NOT NULL DEFAULT 'payout',
  status        ENUM('active','inactive','testing') NOT NULL DEFAULT 'inactive',
  config_schema JSON          NULL COMMENT 'JSON object describing required credential fields',
  notes         TEXT          NULL,
  created_at    DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at    DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (id),
  UNIQUE KEY uniq_code (code)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Seed: Mock Provider (always first, used for testing)
INSERT IGNORE INTO gateway_payment_providers (code, name, provider_type, status, notes)
VALUES ('mock', 'Mock Provider', 'both', 'testing', 'Simulated provider for dev/test — never processes real money');

-- Provider credentials (encrypted, per-merchant or system-wide)
CREATE TABLE IF NOT EXISTS gateway_provider_credentials (
  id              BIGINT        NOT NULL AUTO_INCREMENT,
  provider_id     BIGINT        NOT NULL,
  merchant_id     BIGINT        NULL COMMENT 'NULL = system-level credential',
  label           VARCHAR(100)  NOT NULL,
  credentials_enc TEXT          NOT NULL COMMENT 'AES-256-GCM encrypted JSON blob',
  enc_iv          VARCHAR(64)   NOT NULL COMMENT 'Hex-encoded GCM IV (12 bytes)',
  enc_tag         VARCHAR(64)   NOT NULL COMMENT 'Hex-encoded GCM auth tag (16 bytes)',
  status          ENUM('active','inactive') NOT NULL DEFAULT 'active',
  created_by      BIGINT        NULL,
  created_at      DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at      DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (id),
  KEY idx_provider   (provider_id),
  KEY idx_merchant   (merchant_id),
  KEY idx_status     (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Merchant <-> provider channel bindings
CREATE TABLE IF NOT EXISTS gateway_merchant_provider_bindings (
  id            BIGINT       NOT NULL AUTO_INCREMENT,
  merchant_id   BIGINT       NOT NULL,
  provider_id   BIGINT       NOT NULL,
  credential_id BIGINT       NULL COMMENT 'Which credential set to use; NULL = use system default',
  channel_type  ENUM('deposit','payout') NOT NULL,
  priority      INT          NOT NULL DEFAULT 10 COMMENT 'Lower = higher priority in routing',
  min_amount    DECIMAL(20,4) NULL,
  max_amount    DECIMAL(20,4) NULL,
  currency      VARCHAR(10)  NOT NULL DEFAULT 'PHP',
  status        ENUM('active','inactive') NOT NULL DEFAULT 'inactive',
  notes         TEXT         NULL,
  created_at    DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at    DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (id),
  UNIQUE KEY uniq_binding (merchant_id, provider_id, channel_type),
  KEY idx_merchant  (merchant_id),
  KEY idx_provider  (provider_id),
  KEY idx_status    (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Routing rules for automatic channel selection (Phase 1: all disabled)
CREATE TABLE IF NOT EXISTS gateway_routing_rules (
  id            BIGINT       NOT NULL AUTO_INCREMENT,
  rule_name     VARCHAR(100) NOT NULL,
  merchant_id   BIGINT       NULL COMMENT 'NULL = global rule',
  provider_id   BIGINT       NOT NULL,
  channel_type  ENUM('deposit','payout') NOT NULL,
  min_amount    DECIMAL(20,4) NULL,
  max_amount    DECIMAL(20,4) NULL,
  currency      VARCHAR(10)  NOT NULL DEFAULT 'PHP',
  priority      INT          NOT NULL DEFAULT 10,
  enabled       TINYINT(1)   NOT NULL DEFAULT 0 COMMENT 'Phase 1: always 0 — routing not live',
  notes         TEXT         NULL,
  created_at    DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at    DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (id),
  KEY idx_merchant (merchant_id),
  KEY idx_provider (provider_id),
  KEY idx_enabled  (enabled, channel_type)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Fee rules per provider/merchant channel
CREATE TABLE IF NOT EXISTS gateway_fee_rules (
  id            BIGINT        NOT NULL AUTO_INCREMENT,
  provider_id   BIGINT        NOT NULL,
  merchant_id   BIGINT        NULL COMMENT 'NULL = default for all merchants on this provider',
  channel_type  ENUM('deposit','payout') NOT NULL,
  fee_type      ENUM('fixed','percent','mixed') NOT NULL DEFAULT 'fixed',
  fixed_fee     DECIMAL(20,4) NOT NULL DEFAULT 0.0000,
  percent_fee   DECIMAL(10,6) NOT NULL DEFAULT 0.000000 COMMENT 'e.g. 0.015 = 1.5%',
  min_fee       DECIMAL(20,4) NULL,
  max_fee       DECIMAL(20,4) NULL,
  currency      VARCHAR(10)   NOT NULL DEFAULT 'PHP',
  enabled       TINYINT(1)    NOT NULL DEFAULT 1,
  notes         TEXT          NULL,
  created_at    DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at    DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (id),
  KEY idx_provider (provider_id),
  KEY idx_merchant (merchant_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
