-- 方案一:业务闭环确认。客户端上报"发送成功"只代表提交成功(盒子接受任务),不等于业务成功。
-- reply_status 增加 'submitted'(已提交待确认):待同卡同 ref 的 GCash 成功确认短信
-- (或订单状态佐证)到达才标 'replied' 并触发记账;超时未确认自动标 failed + 告警。
ALTER TABLE gcash_sms_inbox
  MODIFY COLUMN reply_status ENUM('none','pending','submitted','replied','failed') NOT NULL DEFAULT 'none';

ALTER TABLE gcash_sms_inbox ADD COLUMN submitted_at DATETIME NULL AFTER replied_at;
