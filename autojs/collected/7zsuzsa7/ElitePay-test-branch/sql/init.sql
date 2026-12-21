CREATE DATABASE IF NOT EXISTS gpo_payout_gateway
  DEFAULT CHARACTER SET utf8mb4
  DEFAULT COLLATE utf8mb4_unicode_ci;

USE gpo_payout_gateway;

CREATE TABLE IF NOT EXISTS gateway_merchants (
  id BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
  merchant_code VARCHAR(64) NOT NULL,
  merchant_name VARCHAR(160) NOT NULL,
  status ENUM('active','disabled') NOT NULL DEFAULT 'active',
  api_key VARCHAR(128) NULL,
  callback_url VARCHAR(500) NULL,
  remark VARCHAR(500) NULL,
  created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  UNIQUE KEY uk_merchant_code (merchant_code),
  INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS gateway_admin_users (
  id BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
  username VARCHAR(80) NOT NULL,
  password_hash VARCHAR(255) NOT NULL,
  role ENUM('admin','operator') NOT NULL DEFAULT 'admin',
  status ENUM('active','disabled') NOT NULL DEFAULT 'active',
  last_login_at DATETIME NULL,
  created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  UNIQUE KEY uk_username (username),
  INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS gateway_devices (
  id BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
  device_code VARCHAR(120) NOT NULL,
  device_name VARCHAR(160) NULL,
  agent_version VARCHAR(80) NULL,
  battery_level INT NULL,
  status ENUM('idle','running','offline','error','manual') NOT NULL DEFAULT 'offline',
  current_task_id BIGINT UNSIGNED NULL,
  metadata_json JSON NULL,
  last_seen_at DATETIME NULL,
  created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  UNIQUE KEY uk_device_code (device_code),
  INDEX idx_status (status),
  INDEX idx_last_seen_at (last_seen_at),
  INDEX idx_current_task_id (current_task_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS gateway_payout_tasks (
  id BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
  task_no VARCHAR(64) NOT NULL,
  merchant_id BIGINT UNSIGNED NULL,
  merchant_order_no VARCHAR(120) NULL,
  payout_account_name VARCHAR(160) NULL,
  payout_account_no VARCHAR(180) NOT NULL,
  payout_bank_name VARCHAR(160) NULL,
  amount DECIMAL(15,2) NOT NULL,
  fee DECIMAL(15,2) NOT NULL DEFAULT 0.00,
  status ENUM('pending','running','submitted','success','failed','manual','cancelled') NOT NULL DEFAULT 'pending',
  priority INT NOT NULL DEFAULT 100,
  assigned_device_id BIGINT UNSIGNED NULL,
  remark VARCHAR(500) NULL,
  result_message VARCHAR(500) NULL,
  result_payload_json JSON NULL,
  claimed_at DATETIME NULL,
  submitted_at DATETIME NULL,
  finished_at DATETIME NULL,
  created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  UNIQUE KEY uk_task_no (task_no),
  UNIQUE KEY uk_merchant_order (merchant_id, merchant_order_no),
  INDEX idx_status_priority (status, priority, id),
  INDEX idx_assigned_device_status (assigned_device_id, status),
  INDEX idx_created_at (created_at),
  CONSTRAINT fk_gateway_tasks_merchant
    FOREIGN KEY (merchant_id) REFERENCES gateway_merchants(id)
    ON DELETE SET NULL,
  CONSTRAINT fk_gateway_tasks_device
    FOREIGN KEY (assigned_device_id) REFERENCES gateway_devices(id)
    ON DELETE SET NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS gateway_task_logs (
  id BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
  task_id BIGINT UNSIGNED NOT NULL,
  action VARCHAR(80) NOT NULL,
  message VARCHAR(500) NULL,
  payload_json JSON NULL,
  actor_type ENUM('system','admin','device','merchant') NOT NULL DEFAULT 'system',
  actor_id BIGINT UNSIGNED NULL,
  created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  INDEX idx_task_id (task_id, id),
  INDEX idx_created_at (created_at),
  CONSTRAINT fk_gateway_logs_task
    FOREIGN KEY (task_id) REFERENCES gateway_payout_tasks(id)
    ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

INSERT INTO gateway_merchants (merchant_code, merchant_name, status)
VALUES ('DEFAULT', 'Default Merchant', 'active')
ON DUPLICATE KEY UPDATE merchant_name=VALUES(merchant_name);

INSERT INTO gateway_admin_users (username, password_hash, role, status)
VALUES ('admin', 'CHANGE_ME_IN_APPLICATION_AUTH_LATER', 'admin', 'active')
ON DUPLICATE KEY UPDATE username=VALUES(username);
