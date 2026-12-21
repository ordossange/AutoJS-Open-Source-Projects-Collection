-- IPDeep dynamic-proxy config. Secrets are intentionally blank; configure them
-- from the admin System Settings page or environment variables on the server.
INSERT IGNORE INTO system_settings (setting_key, setting_value, value_type, group_name, label, description) VALUES
  ('ipdeep_host',              '',                                            'string', 'ipdeep', 'IPDeep 网关主机',     'IPDeep 代理服务器主机，例如后台提取页显示的 server/host'),
  ('ipdeep_port',              '',                                            'number', 'ipdeep', 'IPDeep 端口',         'IPDeep 代理端口'),
  ('ipdeep_proxy_type',        'socks5',                                      'string', 'ipdeep', 'IPDeep 协议',         'socks5 或 http'),
  ('ipdeep_account',           '',                                            'string', 'ipdeep', 'IPDeep 账号前缀',     '用于拼接代理用户名的账号/客户前缀'),
  ('ipdeep_password',          '',                                            'string', 'ipdeep', 'IPDeep 提取密码',     'IPDeep 动态代理提取密码'),
  ('ipdeep_default_cc',        'PH',                                          'string', 'ipdeep', 'IPDeep 默认国家',     '出口国家代码，默认 PH'),
  ('ipdeep_default_state',     '',                                            'string', 'ipdeep', 'IPDeep 默认州/省',    '默认州/省，自动补 IP 时使用；住宅国家代理可留空'),
  ('ipdeep_default_city',      '',                                            'string', 'ipdeep', 'IPDeep 默认城市',     '默认城市，自动补 IP 时使用；住宅国家代理可留空'),
  ('ipdeep_ttl',               '5',                                           'number', 'ipdeep', 'IPDeep 粘性时长',     '粘性会话 TTL（分钟），如模板使用 {ttl} 会带入'),
  ('ipdeep_username_template', '{account}-res-country-{cc}-session-{session}-sessiontime-{ttl}', 'string', 'ipdeep', 'IPDeep 用户名模板', '支持 {account},{cc},{state},{city},{session},{ttl} 占位'),
  ('ipdeep_api_base',          'https://openapi.ipdeep.com',                  'string', 'ipdeep', 'IPDeep OpenAPI',      'IPDeep OpenAPI 根地址'),
  ('ipdeep_api_key',           '',                                            'string', 'ipdeep', 'IPDeep API Key',      '可留空；也可使用服务器环境变量 IPDEEP_API_KEY'),
  ('ipdeep_api_secret',        '',                                            'string', 'ipdeep', 'IPDeep API Secret',   '可留空；也可使用服务器环境变量 IPDEEP_API_SECRET');
