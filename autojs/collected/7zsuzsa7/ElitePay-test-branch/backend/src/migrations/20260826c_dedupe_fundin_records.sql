-- 清理 fund-in 抓取产生的重复记录。
-- 根因:GPO searchCreditsDeal 返回的 transId 两次抓取间可能不同,历史上同一笔内充
-- 每次抓取都会插入新行(gpo_account_orders + gpo_manual_transfers 各一行)。
-- 代码侧已改为按内容键(账号+金额+入账时间)复用旧 order_no;此迁移清掉存量重复:
-- 同(账号, Fund In 类型, 金额, 入账时间)只保留最早一行。幂等可重跑。
-- 安全边界:只删 Fund In 行;手动订单侧另要求无短信认领、无记账引用,绝不动 CASHOUT/代收数据。

-- 1) 先清手动订单表的重复(要借助订单快照的 order_at 分组,故先于快照清理)
DELETE mt FROM gpo_manual_transfers mt
  JOIN gpo_account_orders o
    ON o.protocol_account_id = mt.protocol_account_id AND o.order_no = mt.order_no
  JOIN gpo_account_orders k
    ON k.protocol_account_id = o.protocol_account_id
   AND k.order_type = o.order_type
   AND ABS(k.amount - o.amount) < 0.01
   AND k.order_at = o.order_at
   AND k.id < o.id
 WHERE o.order_type LIKE 'Fund In%'
   AND o.order_at IS NOT NULL
   AND mt.gcash_inbox_id IS NULL
   AND NOT EXISTS (SELECT 1 FROM protocol_account_ledger l
                    WHERE l.ref_type = 'manual_cashout' AND l.ref_id = mt.id);

-- 2) 再清订单快照表的重复
DELETE o FROM gpo_account_orders o
  JOIN gpo_account_orders k
    ON k.protocol_account_id = o.protocol_account_id
   AND k.order_type = o.order_type
   AND ABS(k.amount - o.amount) < 0.01
   AND k.order_at = o.order_at
   AND k.id < o.id
 WHERE o.order_type LIKE 'Fund In%'
   AND o.order_at IS NOT NULL;
