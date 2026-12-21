-- 每日日报改为日切整点(00:00 Asia/Manila)发送前一日数据。
-- 之前默认 12:00;此处一次性把设置值改为 00:00(独立新迁移,勿改旧文件)。
-- 若行不存在(极端情况)则插入。之后仍可在系统设置页随时调整。

INSERT INTO system_settings (setting_key, setting_value, value_type, group_name, label, description)
VALUES ('TELEGRAM_DAILY_REPORT_TIME', '00:00', 'string', 'telegram', 'Telegram 每日报表时间',
        'Asia/Manila 时间,格式 HH:mm,日切整点发送前一日数据')
ON DUPLICATE KEY UPDATE setting_value = '00:00';
