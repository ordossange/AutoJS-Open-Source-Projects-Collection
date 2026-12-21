-- GCash 号余额来源标记 + 补款到账估算余额。
-- 余额来源:sms(余额短信解析)/ manual(人工填)/ funding(补款到账后按金额估算,等下一条余额短信校正)。
-- 补款单加 balance_applied,保证一笔补款只把余额加一次。
-- 余额短信正则默认值放宽:GCash 收款短信写 "Your new balance is PHP 1,500.00",旧默认只认 "P1,500.00"。
-- 幂等:ADD COLUMN 已存在(1060)由 runner 跳过;UPDATE 只改仍是旧默认的行。

ALTER TABLE gcash_sms_numbers
  ADD COLUMN balance_source VARCHAR(16) NULL COMMENT '余额来源 sms|manual|funding' AFTER balance_manual;

ALTER TABLE gcash_funding_requests
  ADD COLUMN balance_applied TINYINT NOT NULL DEFAULT 0 COMMENT '1=到账后已把金额加到该号 current_balance(估算)' AFTER status;

UPDATE gcash_sms_settings
   SET balance_regex = 'balance is\\s*(?:PHP|P)?\\s*(?<balance>[0-9,]+\\.[0-9]{2})'
 WHERE balance_regex = 'balance is\\s*P?(?<balance>[0-9,]+\\.[0-9]{2})';
