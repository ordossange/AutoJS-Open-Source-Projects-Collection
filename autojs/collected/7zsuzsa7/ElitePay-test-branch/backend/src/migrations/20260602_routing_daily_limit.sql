-- Add daily capacity tracking to routing rules (replaces hardcoded GPO_DAILY_CAPACITY)
ALTER TABLE gateway_routing_rules
  ADD COLUMN IF NOT EXISTS daily_limit  DECIMAL(18,2) NULL DEFAULT NULL COMMENT 'Max daily payout amount; NULL = unlimited',
  ADD COLUMN IF NOT EXISTS daily_used   DECIMAL(18,2) NOT NULL DEFAULT 0 COMMENT 'Total amount dispatched today',
  ADD COLUMN IF NOT EXISTS daily_reset_at DATE NULL DEFAULT NULL COMMENT 'Date of last daily_used reset';
