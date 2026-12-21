-- 2026-09-07
-- 代收「已提交、等待上游终态」独立状态 confirming。
--
-- 为什么:客户支付窗口(expired_at)到期只代表不再接受新的支付动作;一笔已经提交给 GPO
-- 的出款不能因此被判成 expired —— 那会让客户看到「失败,请重试」并再付一次(order#9)。
-- 「客户还能不能付」和「上游交易跟没跟完」是两件事,以前绑在同一个状态上。

ALTER TABLE gateway_deposit_orders
  MODIFY COLUMN status VARCHAR(16) NOT NULL DEFAULT 'created'
    COMMENT 'created|reviewing|waiting_sms|processing|confirming|success|failed|expired|cancelled|manual';

ALTER TABLE gateway_deposit_orders
  ADD COLUMN confirming_at DATETIME NULL COMMENT '进入 confirming(已提交待上游终态)的时间' AFTER expired_at;

ALTER TABLE gateway_deposit_attempts
  MODIFY COLUMN status VARCHAR(20) NOT NULL DEFAULT 'created'
    COMMENT 'created|allocated|cashout_submitted|waiting_sms|processing|confirming|success|failed|expired|cancelled';
