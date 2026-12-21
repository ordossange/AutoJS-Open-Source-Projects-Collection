-- T25-a / T25-b:被收款人锁挡住的出款单自动重试,以及"转人工 N 分钟仍未恢复才告警"。
--
-- auto_retry_count   系统自己重试了几次。必须有个上限,否则一笔单会在队列里无声地转圈。
--                    它和人工 requeue 分开计数:以后要能一眼数出"多少笔是系统救回来的、多少笔是人救的"。
-- manual_at          进入 manual 的时刻。不能用 updated_at —— 任何一次更新都会动它,
--                    "卡了多久"就永远算不准。
-- manual_alerted_at  这次 manual 已经告警过。用独立列而不是 remark:remark 是人也在写的字段,
--                    拿它当状态位,迟早被一次手工备注清掉。
ALTER TABLE gateway_payout_tasks
  ADD COLUMN auto_retry_count INT NOT NULL DEFAULT 0
  COMMENT 'T25-a 系统自动重试次数(不含人工 requeue)';

ALTER TABLE gateway_payout_tasks
  ADD COLUMN manual_at DATETIME NULL
  COMMENT 'T25-b 进入 manual 的时刻;离开 manual 时清空';

ALTER TABLE gateway_payout_tasks
  ADD COLUMN manual_alerted_at DATETIME NULL
  COMMENT 'T25-b 本次 manual 已发过告警的时刻;重新进入 manual 时清空';

-- 告警扫描每 60 秒跑一次,条件是 status='manual' AND manual_at < NOW()-N分钟 AND manual_alerted_at IS NULL。
-- 没有索引的话它会全表扫 gateway_payout_tasks(线上 9 万多行)。
ALTER TABLE gateway_payout_tasks
  ADD KEY idx_manual_alert (status, manual_at, manual_alerted_at);
