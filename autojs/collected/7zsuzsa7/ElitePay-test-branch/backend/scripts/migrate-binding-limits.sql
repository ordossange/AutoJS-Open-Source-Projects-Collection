-- Add daily limits and online hours to cloud_phone_bindings
ALTER TABLE cloud_phone_bindings
  ADD COLUMN daily_amount_limit  DECIMAL(12,2) DEFAULT NULL AFTER gpo_code,
  ADD COLUMN daily_count_limit   INT           DEFAULT NULL AFTER daily_amount_limit,
  ADD COLUMN online_hours_limit  INT           DEFAULT NULL AFTER daily_count_limit;
