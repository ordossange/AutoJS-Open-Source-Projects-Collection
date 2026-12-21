-- GCash 卡额度管理与手动覆盖
-- monthly_limit: 月度总限额(默认 500,000)
-- used_limit_override: 手动修正已用额度(NULL 则自动计算)

ALTER TABLE gcash_sms_numbers
  ADD COLUMN monthly_limit DECIMAL(14,2) NOT NULL DEFAULT 500000.00 COMMENT '月度总限额',
  ADD COLUMN used_limit_override DECIMAL(14,2) NULL DEFAULT NULL COMMENT '手动指定的已用额度覆盖值';
