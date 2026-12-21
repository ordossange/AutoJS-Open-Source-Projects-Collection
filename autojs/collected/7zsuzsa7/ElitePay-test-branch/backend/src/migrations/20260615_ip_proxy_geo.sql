-- Detected geo info for IP proxies.
-- The proxy test now routes a request through the proxy to a geo-IP service and
-- records the real exit IP + country/region, so the 区域 column can show the
-- actual location instead of only the manually-entered region. IF NOT EXISTS
-- keeps it idempotent (MariaDB).

ALTER TABLE ip_proxies
  ADD COLUMN IF NOT EXISTS exit_ip     VARCHAR(64) NULL COMMENT 'Detected exit IP from last test'         AFTER region,
  ADD COLUMN IF NOT EXISTS geo_country VARCHAR(8)  NULL COMMENT 'Detected ISO country code from last test' AFTER exit_ip,
  ADD COLUMN IF NOT EXISTS geo_region  VARCHAR(64) NULL COMMENT 'Detected region/state name from last test' AFTER geo_country;
