-- IPFoxy dynamic-proxy account config (used to generate ip_proxies rows). Stored
-- as editable system settings under the 'ipfoxy' group. The password is the
-- IPFoxy proxy password; it is admin-only and used to build proxy credentials.
INSERT IGNORE INTO system_settings (setting_key, setting_value, value_type, group_name, label, description) VALUES
  ('ipfoxy_host',       'gate-sg.ipfoxy.io', 'string', 'ipfoxy', 'IPFoxy 网关主机',   'IPFoxy 加速节点主机（亚太 gate-sg.ipfoxy.io / 美洲 gate-us.ipfoxy.io）'),
  ('ipfoxy_port',       '58688',             'number', 'ipfoxy', 'IPFoxy 端口',       'IPFoxy 网关端口（默认 58688）'),
  ('ipfoxy_proxy_type', 'socks5',            'string', 'ipfoxy', 'IPFoxy 协议',       'socks5 或 http'),
  ('ipfoxy_customer',   '',                  'string', 'ipfoxy', 'IPFoxy 账号前缀',   '形如 customer-yourUserName，用于拼接代理账号'),
  ('ipfoxy_password',   '',                  'string', 'ipfoxy', 'IPFoxy 密码',       'IPFoxy 代理密码'),
  ('ipfoxy_default_cc', 'PH',                'string', 'ipfoxy', 'IPFoxy 默认国家',   '出口国家代码，默认 PH（菲律宾）'),
  ('ipfoxy_api_id',     '',                  'string', 'ipfoxy', 'IPFoxy API ID',     'IPFoxy open-api 用户 ID，用于拉取国家/州/城市列表'),
  ('ipfoxy_api_token',  '',                  'string', 'ipfoxy', 'IPFoxy API Token',  'IPFoxy open-api 代理 token，用于拉取国家/州/城市列表'),
  ('ipfoxy_ttl',        '60',                'number', 'ipfoxy', 'IPFoxy 粘性时长',   '粘性会话 TTL（分钟），拼接为 -ttl-{n}；留空使用 IPFoxy 默认值');
