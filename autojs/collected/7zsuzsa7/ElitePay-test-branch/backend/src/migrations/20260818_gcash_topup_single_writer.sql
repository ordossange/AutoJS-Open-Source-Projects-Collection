-- GCash 内充「双写重复加款 / 手动订单漏记」根治：把短信确认与手动 Pa-Cash-Out 收敛为单一记账写手。
--
-- 背景：给 GPO 平台余额记 GCASHOUT 内充历来有两个独立写手——
--   manual_cashout/transferId(手动+底层订单同步) 与 gcash_sms/inbox_id(短信确认)，
--   两者仅靠「金额+30分钟」启发式关联：匹配失败→双记(余额凭空多增)，手动卡 processing→漏记。
-- 修法：短信确认「认领」到对应手动订单(1:1)，命中即只经 manual_cashout 记账(与同步幂等)；
--       认领不到则不自动记账，标待人工确认。以下列支撑该链接与状态。
--
-- 迁移由 migrationRunner 按文件名顺序自动执行；ADD COLUMN/ADD INDEX 已存在(1060/1061)会被跳过。

-- ① 手动订单被哪条短信认领(NULL=未认领)。保证一笔手动订单只被一条确认短信认领。
ALTER TABLE gpo_manual_transfers
  ADD COLUMN gcash_inbox_id BIGINT UNSIGNED NULL COMMENT '认领本单的 gcash_sms_inbox.id(短信确认)';
ALTER TABLE gpo_manual_transfers
  ADD INDEX idx_gcash_inbox (gcash_inbox_id);

-- ② 短信确认认领/入账了哪笔手动订单;以及是否待人工确认(认领不到手动订单的外部/异常单)。
ALTER TABLE gcash_sms_inbox
  ADD COLUMN credited_transfer_id BIGINT UNSIGNED NULL COMMENT '本短信认领/入账的 gpo_manual_transfers.id';
ALTER TABLE gcash_sms_inbox
  ADD COLUMN credit_review TINYINT(1) NOT NULL DEFAULT 0 COMMENT '1=收到CASHOUT确认但无可认领手动订单,待人工核对入账';
ALTER TABLE gcash_sms_inbox
  ADD INDEX idx_credit_review (credit_review);
