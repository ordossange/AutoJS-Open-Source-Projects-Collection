-- GCash 号码的真实持卡人姓名(手动填)。内充 Pa-Cash-Out 时用作收款人名,比随机名靠谱。
ALTER TABLE gcash_sms_numbers ADD COLUMN IF NOT EXISTS holder_name VARCHAR(64) NULL COMMENT '真实持卡人姓名(手填)';
