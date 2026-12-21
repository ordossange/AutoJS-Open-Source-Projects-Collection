-- 升级到 ICCID 认卡：给 gcash_sms_numbers / gcash_sms_inbox 加 iccid，
-- 并把号码表主键从 sim_number 改为 id(sim_number 变可空标签，iccid 唯一)。
-- 已部署库(sim_number 为主键、无 iccid)与全新库(20260729 基础结构)都经此转成新结构，一致。

-- ── inbox：加 iccid ─────────────────────────────────────────────────────────
ALTER TABLE gcash_sms_inbox
  ADD COLUMN IF NOT EXISTS iccid VARCHAR(32) NULL AFTER device_name;
ALTER TABLE gcash_sms_inbox
  ADD COLUMN IF NOT EXISTS gpo_credited TINYINT NOT NULL DEFAULT 0;
ALTER TABLE gcash_sms_inbox
  ADD COLUMN IF NOT EXISTS gpo_credit_amount DECIMAL(14,2) NULL;
CREATE INDEX idx_inbox_iccid ON gcash_sms_inbox (iccid);

-- ── numbers：加 iccid + 主键从 sim_number 改为 id ───────────────────────────
ALTER TABLE gcash_sms_numbers
  ADD COLUMN IF NOT EXISTS iccid VARCHAR(32) NULL AFTER sim_number;
ALTER TABLE gcash_sms_numbers
  ADD COLUMN IF NOT EXISTS gpo_account_id INT UNSIGNED NULL;
ALTER TABLE gcash_sms_numbers
  ADD COLUMN IF NOT EXISTS balance_manual TINYINT NOT NULL DEFAULT 0;

-- sim_number: 去掉主键约束、改为可空(Smart 卡读得到号，但 iccid 才是唯一键)
ALTER TABLE gcash_sms_numbers DROP PRIMARY KEY;
ALTER TABLE gcash_sms_numbers MODIFY sim_number VARCHAR(32) NULL;
ALTER TABLE gcash_sms_numbers
  ADD COLUMN id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY FIRST;
ALTER TABLE gcash_sms_numbers ADD UNIQUE KEY uq_iccid (iccid);
ALTER TABLE gcash_sms_numbers ADD KEY idx_sim (sim_number);
