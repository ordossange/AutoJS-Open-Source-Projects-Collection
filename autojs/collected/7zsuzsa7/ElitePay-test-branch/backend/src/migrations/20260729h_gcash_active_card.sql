-- 记录每张卡"最近一次作为当前激活卡被上报"的时间，用于在卡列表标出"当前在线"的那张卡。
-- agent 每 ~13s 上报当前激活卡(sim-info)→ 匹配到的卡刷新 last_active_at；
-- 前端取每台设备 last_active_at 最新且在近窗口内的卡 = 当前在线卡。
ALTER TABLE gcash_sms_numbers ADD COLUMN IF NOT EXISTS last_active_at DATETIME NULL;
