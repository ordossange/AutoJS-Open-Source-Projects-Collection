-- Telegram 管理群「一次性绑定码」。拆自 20260815_telegram_groups.sql(该文件已在早前部署中执行,
-- 按文件名去重不会重跑,故新增内容必须放独立新迁移,才能落到已部署环境)。

CREATE TABLE IF NOT EXISTS gateway_telegram_admin_bind_codes (
  id           BIGINT UNSIGNED NOT NULL AUTO_INCREMENT PRIMARY KEY,
  code         VARCHAR(32)     NOT NULL,
  used         TINYINT(1)      NOT NULL DEFAULT 0,
  expires_at   DATETIME        NOT NULL,
  created_by   BIGINT UNSIGNED NULL,
  used_chat_id VARCHAR(64)     NULL,
  created_at   DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP,
  used_at      DATETIME        NULL,
  UNIQUE KEY uq_tg_admin_bind_code (code),
  KEY idx_tg_admin_bind_expires (expires_at),
  KEY idx_tg_admin_bind_used (used, expires_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 旧绑定密钥设置项标注废弃(改用一次性绑定码)。INSERT IGNORE 不更新既有行,故用 UPDATE。
UPDATE system_settings
   SET description = '已废弃:现在请在后台生成一次性管理群绑定码'
 WHERE setting_key = 'TELEGRAM_ADMIN_BIND_SECRET';
