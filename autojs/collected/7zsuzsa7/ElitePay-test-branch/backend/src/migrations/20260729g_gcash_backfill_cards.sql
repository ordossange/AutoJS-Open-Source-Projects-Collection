-- 采集端是普通 app，读不到 ICCID(Android 10+ 需特权权限)，历史入站短信 iccid 为空、且没建卡，
-- 导致卡列表为空。用手机号合成稳定卡键('S'+号码数字)回填：短信、卡表、绑定、记账归一到同一键。
-- 幂等：UPDATE 有 WHERE 守卫，INSERT IGNORE 不覆盖已有卡。

-- 1) 历史入站短信：iccid 为空但有号码 → 补合成键
UPDATE gcash_sms_inbox
   SET iccid = CONCAT('S', REGEXP_REPLACE(sim_number, '[^0-9]', ''))
 WHERE (iccid IS NULL OR iccid = '')
   AND sim_number IS NOT NULL AND sim_number <> '';

-- 2) 从入站短信回填卡列表(每个 iccid+号码建一张卡，取最近设备号)
INSERT IGNORE INTO gcash_sms_numbers (iccid, sim_number, device_code, today_count, last_sms_at)
SELECT iccid, sim_number, MAX(device_code), 0, MAX(received_at)
  FROM gcash_sms_inbox
 WHERE iccid IS NOT NULL AND iccid <> '' AND sim_number IS NOT NULL AND sim_number <> ''
 GROUP BY iccid, sim_number;

-- 3) 刷新每张卡的待回复数
UPDATE gcash_sms_numbers n
   SET pending_count = (
     SELECT COUNT(*) FROM gcash_sms_inbox i
      WHERE i.iccid = n.iccid AND i.msg_type = 'topup' AND i.reply_status IN ('pending','failed')
   );
