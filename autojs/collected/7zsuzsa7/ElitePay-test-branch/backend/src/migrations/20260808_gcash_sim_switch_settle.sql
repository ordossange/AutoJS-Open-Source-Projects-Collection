-- 扫卡切卡后沉淀时间(ms):读到新卡 ICCID 后再等这么久,让卡注册上网 + 短信中继读到号码/短信,
-- 再切下一张。扫卡连切太快会漏读,后台可调。经 /devices/sim-switch 响应下发给 agent。
ALTER TABLE gcash_sms_settings ADD COLUMN IF NOT EXISTS sim_switch_settle_ms INT NOT NULL DEFAULT 9000;
