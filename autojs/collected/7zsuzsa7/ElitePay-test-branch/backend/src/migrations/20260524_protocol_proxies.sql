-- GPO Protocol Accounts
-- Stores GPO/GCash/Maya accounts used in protocol-mode automatic payouts.
-- MPIN is AES-256-GCM encrypted (same vault as gateway credentials).
CREATE TABLE IF NOT EXISTS gpo_protocol_accounts (
  id               INT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
  mobile_no        VARCHAR(30)  NOT NULL COMMENT 'GPO/GCash/Maya phone number',
  account_name     VARCHAR(100) NOT NULL,
  channel          ENUM('gcash','maya','gpo') NOT NULL DEFAULT 'gpo',
  region           VARCHAR(50)  NULL,
  mpin_enc         TEXT         NULL COMMENT 'AES-256-GCM ciphertext (base64)',
  mpin_iv          VARCHAR(64)  NULL,
  mpin_tag         VARCHAR(64)  NULL,
  daily_amount_limit  DECIMAL(14,2) NULL,
  daily_count_limit   INT UNSIGNED  NULL,
  status           ENUM('active','inactive','suspended') NOT NULL DEFAULT 'active',
  notes            TEXT         NULL,
  last_used_at     DATETIME     NULL,
  created_at       DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at       DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  UNIQUE KEY uq_mobile_channel (mobile_no, channel)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- IP Proxy Pool
-- Stores HTTP/SOCKS5 proxies used to route GPO API traffic.
-- Proxy passwords are AES-256-GCM encrypted.
CREATE TABLE IF NOT EXISTS ip_proxies (
  id               INT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
  label            VARCHAR(100) NOT NULL,
  host             VARCHAR(255) NOT NULL,
  port             SMALLINT UNSIGNED NOT NULL,
  proxy_type       ENUM('http','https','socks5') NOT NULL DEFAULT 'http',
  username         VARCHAR(100) NULL,
  password_enc     TEXT         NULL COMMENT 'AES-256-GCM ciphertext (base64)',
  password_iv      VARCHAR(64)  NULL,
  password_tag     VARCHAR(64)  NULL,
  region           VARCHAR(50)  NULL COMMENT 'e.g. PH, SG, US',
  status           ENUM('active','inactive') NOT NULL DEFAULT 'active',
  last_checked_at  DATETIME     NULL,
  last_check_ok    TINYINT(1)   NULL COMMENT '1=pass 0=fail NULL=untested',
  notes            TEXT         NULL,
  created_at       DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at       DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Bind each GPO protocol account to a fixed IP proxy (must run after both tables above exist).
-- Split into separate statements for MariaDB compatibility (ADD CONSTRAINT IF NOT EXISTS unsupported).
-- Runner handles errno 1060/1061/1826 (already exists) gracefully.
ALTER TABLE gpo_protocol_accounts
  ADD COLUMN IF NOT EXISTS proxy_id INT UNSIGNED NULL DEFAULT NULL
    COMMENT 'Fixed IP proxy for this GPO account login';
ALTER TABLE gpo_protocol_accounts
  ADD UNIQUE KEY uq_protocol_proxy (proxy_id);
ALTER TABLE gpo_protocol_accounts
  ADD CONSTRAINT fk_protocol_account_proxy
    FOREIGN KEY (proxy_id) REFERENCES ip_proxies(id)
    ON DELETE SET NULL ON UPDATE CASCADE;
