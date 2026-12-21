-- 每商户 GPO 代收金额上下限(元)。NULL = 用全局默认(DEPOSIT_MIN/MAX_ORDER_AMOUNT)。
-- 可重跑:列已存在时 runner 跳过(1060)。
ALTER TABLE gateway_merchants
  ADD COLUMN IF NOT EXISTS deposit_min_amount DECIMAL(14,2) NULL COMMENT 'GPO代收单笔最低金额(NULL=全局默认)';
ALTER TABLE gateway_merchants
  ADD COLUMN IF NOT EXISTS deposit_max_amount DECIMAL(14,2) NULL COMMENT 'GPO代收单笔最高金额(NULL=全局默认)';
