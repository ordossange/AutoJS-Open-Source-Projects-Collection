-- 给 GCash 内充卡加「备注」和「标签」字段(手动)。可重复执行:列已存在时报 1060,
-- 由 migrationRunner 跳过。tags 存为逗号分隔的短标签串(前端拆分成彩色标签片)。
ALTER TABLE gcash_sms_numbers
  ADD COLUMN IF NOT EXISTS remark VARCHAR(255) NULL COMMENT '手动备注';
ALTER TABLE gcash_sms_numbers
  ADD COLUMN IF NOT EXISTS tags VARCHAR(255) NULL COMMENT '手动标签(逗号分隔)';
