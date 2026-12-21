-- Track which vendor each ip_proxies row belongs to.
--
-- Until now the vendor was inferred from the free-text `notes` column
-- (/ipdeep/i.test(notes) in the rotate routes), which breaks as soon as notes
-- is edited — the rotate call then builds a username with the wrong vendor's
-- template. Store it explicitly so rotate, filtering and bulk migration can
-- rely on it.
ALTER TABLE ip_proxies
  ADD COLUMN IF NOT EXISTS provider VARCHAR(20) NULL
    COMMENT 'ipfoxy | ipdeep | manual — dynamic proxy vendor';

ALTER TABLE ip_proxies
  ADD INDEX idx_ip_proxies_provider (provider);

-- Backfill from the vendor-specific username shapes, most specific first:
--   IPFoxy:  {customer}-cc-PH-st-...-sessid-{n}-ttl-{n}
--   IPDeep:  {account}-res-country-PH-session-{n}-sessiontime-{n}
UPDATE ip_proxies
   SET provider='ipfoxy'
 WHERE provider IS NULL
   AND (username LIKE '%-sessid-%' OR host LIKE '%ipfoxy%' OR notes LIKE '%ipfoxy%');

UPDATE ip_proxies
   SET provider='ipdeep'
 WHERE provider IS NULL
   AND (username LIKE '%-res-country-%' OR username LIKE '%-session-%' OR notes LIKE '%ipdeep%');

-- Anything left is a hand-imported / static proxy: no session in the username,
-- so it cannot be rotated by either vendor's template.
UPDATE ip_proxies SET provider='manual' WHERE provider IS NULL;

-- Which vendor the auto-refill pool creates from when it runs dry.
INSERT IGNORE INTO system_settings (setting_key, setting_value, value_type, group_name, label, description) VALUES
  ('proxy_auto_provider', 'ipdeep', 'string', 'proxy', '自动补池供应商', '代理池不足时自动创建哪家的动态代理：ipdeep 或 ipfoxy。另一家仍作为失败时的兜底。');
