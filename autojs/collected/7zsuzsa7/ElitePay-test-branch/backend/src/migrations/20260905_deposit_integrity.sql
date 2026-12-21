-- Deploy before the new deposit workers; stop old workers during rollout.
CREATE TABLE IF NOT EXISTS gateway_deposit_issues (
  id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT PRIMARY KEY,
  order_id BIGINT UNSIGNED NOT NULL,
  attempt_id BIGINT UNSIGNED NOT NULL,
  code VARCHAR(40) NOT NULL,
  detail VARCHAR(512) NOT NULL,
  resolved_at DATETIME NULL,
  resolved_by VARCHAR(64) NULL,
  resolution VARCHAR(512) NULL,
  created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  UNIQUE KEY uq_attempt_code (attempt_id, code),
  KEY idx_open (resolved_at, created_at),
  KEY idx_order (order_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS gateway_deposit_callbacks (
  id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT PRIMARY KEY,
  order_id BIGINT UNSIGNED NOT NULL,
  event_key VARCHAR(96) NOT NULL,
  notify_url VARCHAR(512) NOT NULL,
  payload_json TEXT NOT NULL,
  status VARCHAR(16) NOT NULL DEFAULT 'pending',
  attempts INT UNSIGNED NOT NULL DEFAULT 0,
  next_retry_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  lease_token VARCHAR(64) NULL,
  lease_until DATETIME NULL,
  last_error VARCHAR(512) NULL,
  created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  sent_at DATETIME NULL,
  UNIQUE KEY uq_event (event_key),
  KEY idx_due (status, next_retry_at, lease_until),
  KEY idx_order (order_id, id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
