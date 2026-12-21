-- Rename payout limit columns to min/max naming.
-- Run this if migrate-merchant-settings.sql was already executed with the old column names.
ALTER TABLE gateway_merchants
  CHANGE COLUMN payout_single_limit payout_max_limit DECIMAL(15,2) NULL,
  CHANGE COLUMN payout_daily_limit  payout_min_limit DECIMAL(15,2) NULL;
