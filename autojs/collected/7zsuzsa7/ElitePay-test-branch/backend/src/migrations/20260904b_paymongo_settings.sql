-- PayMongo 出款通道运行配置(系统参数,分组 paymongo)。密钥仍只在 backend/.env(PAYMONGO_SECRET_KEY),不进库。
-- 这里放的是可以在后台改的东西:回调地址、已注册的 webhook(id + 签名密钥)、低余额提醒阈值。
-- 值留空时代码退回 env(PAYMONGO_CALLBACK_URL / PAYMONGO_WEBHOOK_SECRET)。INSERT IGNORE 可重复执行。
INSERT IGNORE INTO system_settings (setting_key, setting_value, value_type, group_name, label, description) VALUES
  ('paymongo_callback_url',    '', 'string', 'paymongo', 'PayMongo 回调地址',     '公网可达的 https://<域名>/api/internal/paymongo/callback;建单时作 callback_url 传给 PayMongo,注册 webhook 也用它。空=用 env PAYMONGO_CALLBACK_URL'),
  ('paymongo_webhook_id',      '', 'string', 'paymongo', 'PayMongo Webhook ID',   '在 PayMongo 注册的 webhook(hook_xxx),由后台「注册 Webhook」按钮写入'),
  ('paymongo_webhook_secret',  '', 'string', 'paymongo', 'PayMongo Webhook 密钥', 'webhook 的 secret_key(whsk_xxx),校验 Paymongo-Signature 用;注册时自动写入。空=用 env PAYMONGO_WEBHOOK_SECRET'),
  ('paymongo_low_balance',     '0', 'number', 'paymongo', 'PayMongo 低余额提醒(₱)', '出款后钱包可用余额低于该值 → Telegram 提醒管理员;0=关闭');
