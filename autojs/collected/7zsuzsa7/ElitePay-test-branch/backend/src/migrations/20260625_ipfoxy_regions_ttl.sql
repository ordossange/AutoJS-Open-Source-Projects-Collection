-- IPFoxy region-list API credentials and sticky-session TTL.
-- Kept as a separate migration because 20260616_ipfoxy_settings.sql may
-- already have run on existing deployments.
INSERT IGNORE INTO system_settings (setting_key, setting_value, value_type, group_name, label, description) VALUES
  ('ipfoxy_api_id',     '',   'string', 'ipfoxy', 'IPFoxy API ID',     'IPFoxy open-api 用户 ID，用于拉取国家/州/城市列表'),
  ('ipfoxy_api_token',  '',   'string', 'ipfoxy', 'IPFoxy API Token',  'IPFoxy open-api 代理 token，用于拉取国家/州/城市列表'),
  ('ipfoxy_ttl',        '60', 'number', 'ipfoxy', 'IPFoxy 粘性时长',   '粘性会话 TTL（分钟），拼接为 -ttl-{n}；留空使用 IPFoxy 默认值');
