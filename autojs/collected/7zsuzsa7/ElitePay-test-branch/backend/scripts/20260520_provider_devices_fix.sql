-- Add provider_id to gateway_devices and create index if missing

ALTER TABLE gateway_devices
  ADD COLUMN IF NOT EXISTS provider_id INT NULL AFTER id;

SET @idx_exists := (
  SELECT COUNT(1)
  FROM INFORMATION_SCHEMA.STATISTICS
  WHERE TABLE_SCHEMA = DATABASE()
    AND TABLE_NAME = 'gateway_devices'
    AND INDEX_NAME = 'idx_gateway_devices_provider_id'
);

SET @sql := IF(
  @idx_exists = 0,
  'CREATE INDEX idx_gateway_devices_provider_id ON gateway_devices(provider_id)',
  'SELECT 1'
);

PREPARE stmt FROM @sql;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;
