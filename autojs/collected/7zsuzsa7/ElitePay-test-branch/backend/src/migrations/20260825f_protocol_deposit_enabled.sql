-- 协议账号「代收」开关:关掉后该账号不再被代收(GPO 代收/存款收银台)分配选中,
-- 与「代付」开关(payout_enabled)对应、互相独立。默认开(1),口径与 payout_enabled 一致。
-- 可重跑:列已存在时 runner 跳过(1060)。
ALTER TABLE gpo_protocol_accounts
  ADD COLUMN IF NOT EXISTS deposit_enabled TINYINT(1) NOT NULL DEFAULT 1
    COMMENT '代收开关:0=不接代收分配,1=可接;与 payout_enabled 独立';
