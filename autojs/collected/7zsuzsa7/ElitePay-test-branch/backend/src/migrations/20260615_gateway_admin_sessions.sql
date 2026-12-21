-- Admin auth tables (online sessions + login audit log).
-- These were created manually on the dev DB but never had a migration, so fresh
-- environments hit "Table 'gateway_admin_sessions' doesn't exist". IF NOT EXISTS
-- keeps this safe where the tables already exist.
-- Columns derived from backend/src/middleware/adminAuth.js and
-- backend/src/routes/admin/auth.routes.js.

CREATE TABLE IF NOT EXISTS gateway_admin_sessions (
  id            BIGINT UNSIGNED NOT NULL AUTO_INCREMENT PRIMARY KEY,
  admin_user_id BIGINT UNSIGNED NULL,
  username      VARCHAR(128)    NULL,
  ip            VARCHAR(64)     NULL,
  user_agent    VARCHAR(512)    NULL,
  revoked       TINYINT(1)      NOT NULL DEFAULT 0,
  created_at    DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP,
  last_seen_at  DATETIME        NULL     DEFAULT CURRENT_TIMESTAMP,
  expires_at    DATETIME        NOT NULL,
  INDEX idx_active   (revoked, expires_at),
  INDEX idx_user     (admin_user_id),
  INDEX idx_lastseen (last_seen_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS gateway_admin_login_logs (
  id            BIGINT UNSIGNED NOT NULL AUTO_INCREMENT PRIMARY KEY,
  admin_user_id BIGINT UNSIGNED NULL,
  username      VARCHAR(128)    NULL,
  ip            VARCHAR(64)     NULL,
  user_agent    VARCHAR(512)    NULL,
  success       TINYINT(1)      NOT NULL DEFAULT 0,
  fail_reason   VARCHAR(255)    NULL,
  created_at    DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP,
  INDEX idx_user    (admin_user_id),
  INDEX idx_created (created_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
