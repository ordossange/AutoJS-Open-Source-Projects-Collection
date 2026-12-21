-- Ensure existing B2Proxy dynamic proxy usernames opt into early IP replacement.
-- B2Proxy keeps sessTime sticky for the normal TTL, but sessAuto=1 lets the
-- provider replace the exit early when the current IP is unreachable.

UPDATE system_settings
   SET setting_value='1',
       description='1=是(IP提前掉线自动换新,避免卡死在死IP);0=否。默认 1'
 WHERE setting_key='b2proxy_sess_auto'
   AND (setting_value IS NULL OR setting_value='' OR setting_value<>'1');

UPDATE ip_proxies
   SET username=CONCAT(username, '-sessAuto-1'),
       updated_at=NOW()
 WHERE COALESCE(provider,'')='b2proxy'
   AND username IS NOT NULL
   AND username LIKE '%-session-%'
   AND username NOT LIKE '%-sessAuto-%';
