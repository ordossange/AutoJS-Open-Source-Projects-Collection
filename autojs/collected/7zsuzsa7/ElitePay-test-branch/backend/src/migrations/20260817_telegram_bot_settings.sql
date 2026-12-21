-- Telegram Bot 核心配置项 seed。此前只 seed 了绑定/日报相关项,漏了 bot 本身的 token/开关/webhook 密钥,
-- 导致系统设置页里没有这几项、无法配置,Bot 状态一直显示「未配置」。补 seed(独立新迁移,勿改旧文件)。

INSERT IGNORE INTO system_settings (setting_key, setting_value, value_type, group_name, label, description) VALUES
  ('TELEGRAM_BOT_TOKEN',      '',      'string',  'telegram', 'Telegram Bot Token',   'BotFather 分配的 bot token,配置并启用后即可连接'),
  ('TELEGRAM_BOT_ENABLED',    'false', 'boolean', 'telegram', 'Telegram Bot 启用',    '开启后 bot 才会响应命令、推送通知'),
  ('TELEGRAM_WEBHOOK_SECRET', '',      'string',  'telegram', 'Telegram Webhook 密钥', '设置 webhook 时的校验密钥(可选,留空则不校验)');
