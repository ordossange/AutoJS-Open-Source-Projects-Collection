-- Add detected city to IP proxies (the 区域 column should show city granularity,
-- e.g. Manila, not just the country). Idempotent (MariaDB).

ALTER TABLE ip_proxies
  ADD COLUMN IF NOT EXISTS geo_city VARCHAR(64) NULL COMMENT 'Detected city from last test' AFTER geo_region;
