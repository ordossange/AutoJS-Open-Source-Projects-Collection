-- Raise the IPDeep sticky window from 10 to 30 minutes.
--
-- Measured, not assumed: six sessions held open for 65 minutes, three asking for
-- 30 and three for 60.
--   30min — all three honoured the window exactly (every one moved at the 30 and
--           60 minute marks), with zero unreachable probes across 65 minutes.
--   60min — one held cleanly, one died at ~50min and was unreachable for a full
--           10 minutes, and one never became sticky at all, hopping addresses on
--           every probe.
-- So the vendor's "stability drops past 10 minutes" shows up at 60, not at 30.
--
-- Only rewrites the setting if it still holds the previous default.
UPDATE system_settings
   SET setting_value='30',
       description='粘性会话 TTL（分钟）。实测 30 分钟稳定（窗口精确、无掉线），60 分钟不可用（3 条里 2 条中途掉线或根本没粘住）。不要低于 5——单笔代付最坏耗时接近 5 分钟。'
 WHERE setting_key='ipdeep_ttl' AND setting_value='10';

-- Existing proxies carry the old window inside their username; rewrite the
-- suffix so they pick up the new one. Recycles each exit IP once, same as a
-- manual rotate.
UPDATE ip_proxies
   SET username=CONCAT(SUBSTRING(username, 1, CHAR_LENGTH(username) - CHAR_LENGTH('-sessiontime-10')), '-sessiontime-30'),
       exit_ip=NULL,
       last_check_ok=NULL,
       last_checked_at=NULL,
       updated_at=NOW()
 WHERE provider='ipdeep'
   AND username LIKE '%-sessiontime-10';
