-- 协议账号工作班次(马尼拉时间三段:0-8 / 8-16 / 16-24,CSV 存储,如 '0-8,16-24')。
-- 每账号应选 1-2 段(不允许 24 小时运营,UI 强制);NULL/空 = 存量未配置,
-- 分配时暂按全天处理并在后台红标提醒,避免部署瞬间全部账号退出分配。
-- 取代从未生效的 online_hours_limit(列保留不删,仅停用)。

ALTER TABLE gpo_protocol_accounts
  ADD COLUMN work_shifts VARCHAR(32) NULL DEFAULT NULL AFTER online_hours_limit;

-- 工作日排班(马尼拉时间,周一=1..周日=7,CSV 如 '1,2,3,4,5' = 周末休)。
-- NULL/空 = 每天工作。休息日不参与代付派单/代收分配(手动不限)。
ALTER TABLE gpo_protocol_accounts
  ADD COLUMN work_days VARCHAR(32) NULL DEFAULT NULL AFTER work_shifts;
