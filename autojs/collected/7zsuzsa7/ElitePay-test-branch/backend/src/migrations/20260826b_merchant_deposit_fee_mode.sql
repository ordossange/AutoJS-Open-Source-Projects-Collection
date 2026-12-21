-- 每商户 GPO 代收「付款模式」配置:
--   deposit_fee_mode:     both = 客户可二选;full_credit / fit_balance = 只提供该一种
--   deposit_default_mode: both 时的默认(预选并排左侧);NULL = 不预选(客户必须点一个)
-- 可重跑:列已存在时 runner 跳过(1060)。
ALTER TABLE gateway_merchants
  ADD COLUMN IF NOT EXISTS deposit_fee_mode VARCHAR(16) NOT NULL DEFAULT 'both'
    COMMENT 'both|full_credit|fit_balance';
ALTER TABLE gateway_merchants
  ADD COLUMN IF NOT EXISTS deposit_default_mode VARCHAR(16) NULL
    COMMENT 'both 模式的默认预选:full_credit|fit_balance|NULL(不预选)';
