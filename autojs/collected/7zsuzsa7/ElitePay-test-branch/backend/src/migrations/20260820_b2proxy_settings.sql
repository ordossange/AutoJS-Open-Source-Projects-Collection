-- B2Proxy 动态住宅代理(账密提取)配置。密码/账号故意留空,在管理端「系统参数(分组 b2proxy)」
-- 或服务器上填。账密提取模型与 ipdeep 一致:用户名里编码 region+粘性 session,换 IP=换 session。
-- 用户名格式(官方接口说明): [account]-zone-custom-region-{cc}-session-<8位整数>-sessTime-{≤180}:[password]
-- 代理主机 global.B2Proxy.com:10000 (http/socks5 同一 host:port)。
INSERT IGNORE INTO system_settings (setting_key, setting_value, value_type, group_name, label, description) VALUES
  ('b2proxy_host',              'hk.rrp.bestgo.work',                                             'string', 'b2proxy', 'B2Proxy 网关主机',   'B2Proxy 代理主机,后台账密提取页「代理主机」域名,默认香港 hk.rrp.bestgo.work(as/us/eu/global 可选)'),
  ('b2proxy_port',              '10000',                                                          'number', 'b2proxy', 'B2Proxy 端口',       'B2Proxy 代理端口,默认 10000(http/socks5 同端口)'),
  ('b2proxy_proxy_type',        'socks5',                                                         'string', 'b2proxy', 'B2Proxy 协议',       'socks5 或 http'),
  ('b2proxy_account',           '',                                                               'string', 'b2proxy', 'B2Proxy 子账户',     '账密提取的子账户名,如 USER286438'),
  ('b2proxy_password',          '',                                                               'string', 'b2proxy', 'B2Proxy 密码',       '该子账户的提取密码'),
  ('b2proxy_default_cc',        'PH',                                                             'string', 'b2proxy', 'B2Proxy 默认国家',   '出口国家代码(小写),默认 PH → 用户名 region-PH'),
  ('b2proxy_ttl',               '180',                                                            'number', 'b2proxy', 'B2Proxy 粘性时长',   '粘性会话 sessTime(分钟,≤180),默认 180'),
  ('b2proxy_sess_auto',         '1',                                                              'number', 'b2proxy', 'B2Proxy 提前更换IP', '1=是(IP提前掉线自动换新,避免卡死在死IP);0=否。默认 1'),
  ('b2proxy_username_template', '{account}-zone-custom-region-{cc}-session-{session}-sessTime-{ttl}-sessAuto-{auto}', 'string', 'b2proxy', 'B2Proxy 用户名模板', '支持 {account},{cc},{session},{ttl},{auto};换 IP=换 {session}(8位整数)');
