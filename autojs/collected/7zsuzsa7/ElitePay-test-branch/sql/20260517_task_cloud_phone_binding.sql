ALTER TABLE gateway_payout_tasks
  ADD COLUMN cloud_phone_binding_id BIGINT NULL AFTER assigned_device_id,
  ADD COLUMN provider VARCHAR(50) NULL AFTER cloud_phone_binding_id,
  ADD COLUMN cloud_phone_id VARCHAR(100) NULL AFTER provider,
  ADD INDEX idx_cloud_phone_binding_id (cloud_phone_binding_id),
  ADD INDEX idx_provider_cloud_phone_id (provider, cloud_phone_id);
