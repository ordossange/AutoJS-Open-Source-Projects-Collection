-- Raise the IPDeep sticky-session TTL from 5 to 10 minutes.
--
-- A worst-case payout spans nearly the whole 5-minute window: order submit can
-- take GPO_ORDER_TIMEOUT_MS (55s) and pollOrderStatus runs 5s x 36 = 3 min on
-- top of login and the receiver check. At ttl=5 the exit IP could recycle
-- between the submit and its confirmation, so GPO would see one session arrive
-- from two addresses. 10 minutes leaves roughly double headroom while staying
-- inside the range the vendor recommends for stability.
--
-- Only touches the value if it is still the old default, so a hand-tuned
-- setting is never clobbered.
UPDATE system_settings
   SET setting_value='10',
       description='粘性会话 TTL（分钟），如模板使用 {ttl} 会带入。官方建议 5-10 分钟，超过 10 分钟稳定性下降；不要低于 5，单笔代付最坏耗时接近 5 分钟（下单 55s + 轮询 3min）。'
 WHERE setting_key='ipdeep_ttl' AND setting_value='5';

-- Existing IPDeep proxies carry the old ttl inside their username
-- ({account}-res-country-PH-session-{n}-sessiontime-5). Rewrite the suffix so
-- they pick up the new window; this recycles their exit IP once, same as a
-- manual rotate.
UPDATE ip_proxies
   SET username=CONCAT(SUBSTRING(username, 1, CHAR_LENGTH(username) - CHAR_LENGTH('-sessiontime-5')), '-sessiontime-10'),
       updated_at=NOW()
 WHERE provider='ipdeep'
   AND username LIKE '%-sessiontime-5';
