-- 协议账号「代付」开关:关掉后该账号不再被派单(接单),用于手动内充期间临时停接。默认开(1)。
-- 与 status 独立:status 是账号整体启停,payout_enabled 只控制是否接派单。
ALTER TABLE gpo_protocol_accounts ADD COLUMN IF NOT EXISTS payout_enabled TINYINT(1) NOT NULL DEFAULT 1;
