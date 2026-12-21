CREATE TABLE IF NOT EXISTS gateway_telegram_bind_codes (
  id          BIGINT UNSIGNED NOT NULL AUTO_INCREMENT PRIMARY KEY,
  merchant_id BIGINT UNSIGNED NOT NULL,
  code        VARCHAR(32)     NOT NULL,
  used        TINYINT(1)      NOT NULL DEFAULT 0,
  expires_at  DATETIME        NOT NULL,
  created_at  DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP,
  UNIQUE KEY uq_tg_bind_code (code),
  KEY idx_tg_bind_merchant (merchant_id),
  KEY idx_tg_bind_expires (expires_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS gateway_telegram_bindings (
  id            BIGINT UNSIGNED NOT NULL AUTO_INCREMENT PRIMARY KEY,
  chat_id       BIGINT          NOT NULL,
  chat_username VARCHAR(255)    NULL,
  merchant_id   BIGINT UNSIGNED NOT NULL,
  status        ENUM('active','unbound') NOT NULL DEFAULT 'active',
  bound_at      DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP,
  unbound_at    DATETIME        NULL,
  UNIQUE KEY uq_tg_binding_chat (chat_id),
  KEY idx_tg_binding_merchant (merchant_id, status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS gateway_telegram_admin_chats (
  id          BIGINT UNSIGNED NOT NULL AUTO_INCREMENT PRIMARY KEY,
  chat_id     VARCHAR(64)     NOT NULL,
  chat_type   VARCHAR(32)     NULL,
  chat_title  VARCHAR(255)    NULL,
  status      ENUM('active','inactive') NOT NULL DEFAULT 'active',
  bound_at    DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP,
  unbound_at  DATETIME        NULL,
  updated_at  DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  UNIQUE KEY uq_tg_admin_chat (chat_id),
  KEY idx_tg_admin_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS gateway_telegram_merchant_chats (
  id              BIGINT UNSIGNED NOT NULL AUTO_INCREMENT PRIMARY KEY,
  merchant_id     BIGINT UNSIGNED NOT NULL,
  chat_id         VARCHAR(64)     NOT NULL,
  chat_type       VARCHAR(32)     NULL,
  chat_title      VARCHAR(255)    NULL,
  chat_username   VARCHAR(255)    NULL,
  status          ENUM('active','inactive','unbound') NOT NULL DEFAULT 'active',
  bound_at        DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP,
  unbound_at      DATETIME        NULL,
  last_seen_at    DATETIME        NULL,
  bind_code_id    BIGINT UNSIGNED NULL,
  updated_at      DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  UNIQUE KEY uq_tg_merchant_chat (chat_id),
  KEY idx_tg_merchant (merchant_id, status),
  KEY idx_tg_merchant_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS gateway_telegram_notification_logs (
  id            BIGINT UNSIGNED NOT NULL AUTO_INCREMENT PRIMARY KEY,
  merchant_id   BIGINT UNSIGNED NULL,
  chat_id       VARCHAR(64)     NOT NULL,
  event_type    VARCHAR(80)     NOT NULL,
  message_text  TEXT            NULL,
  success       TINYINT(1)      NOT NULL DEFAULT 0,
  error_message VARCHAR(500)    NULL,
  created_at    DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP,
  KEY idx_tg_log_created (created_at),
  KEY idx_tg_log_merchant (merchant_id, created_at),
  KEY idx_tg_log_event (event_type, created_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

INSERT IGNORE INTO system_settings (setting_key, setting_value, value_type, group_name, label, description) VALUES
  ('TELEGRAM_ADMIN_BIND_SECRET', '', 'string', 'telegram', 'Telegram 管理群绑定密钥', '管理群发送 /admin_bind 密钥 或 绑定管理群 密钥 完成绑定'),
  ('TELEGRAM_DAILY_REPORT_ENABLED', 'true', 'boolean', 'telegram', 'Telegram 每日报表', '是否启用 Telegram 每日报表定时推送'),
  ('TELEGRAM_DAILY_REPORT_TIME', '12:00', 'string', 'telegram', 'Telegram 每日报表时间', 'Asia/Manila 时间，格式 HH:mm，默认 12:00 推送昨日数据');

UPDATE system_settings
   SET setting_value='12:00',
       description='Asia/Manila 时间，格式 HH:mm，默认 12:00 推送昨日数据'
 WHERE setting_key='TELEGRAM_DAILY_REPORT_TIME'
   AND (setting_value IS NULL OR setting_value='' OR setting_value='00:05');

INSERT IGNORE INTO gateway_telegram_merchant_chats
  (merchant_id, chat_id, chat_type, chat_title, chat_username, status, bound_at, unbound_at, last_seen_at)
SELECT merchant_id,
       CAST(chat_id AS CHAR),
       'private',
       chat_username,
       chat_username,
       CASE WHEN status='active' THEN 'active' ELSE 'unbound' END,
       COALESCE(bound_at, NOW()),
       unbound_at,
       COALESCE(bound_at, NOW())
  FROM gateway_telegram_bindings;
