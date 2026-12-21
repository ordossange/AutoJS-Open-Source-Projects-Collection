-- CASHOUT 码强制 6 位：把已部署库里仍是旧默认(4-8位)的 topup_regex 升级为 6 位。
-- 仅当当前值等于旧默认时更新，绝不覆盖用户在页面上自定义的正则。
UPDATE gcash_sms_settings
   SET topup_regex = 'reply\\s+CASHOUT\\s+(?<code>\\d{6})'
 WHERE id = 1
   AND topup_regex = 'reply\\s+CASHOUT\\s+(?<code>\\d{4,8})';
