-- COINS_BIZ 轮巡公平性:记录每单最近一次向 Coins 查状态的时刻。
-- 原来按 id ASC 取前 N 条,待付单一多,靠后的单会长期饿死(永远轮不到查询);
-- 改成「最久没查过的优先」,并配合限流闸控制每分钟调用量。
-- 可重复执行(runner 跳过 1060/1061)。
ALTER TABLE gateway_merchant_topups
  ADD COLUMN channel_polled_at DATETIME NULL COMMENT '最近一次向通道查状态的时刻(轮巡公平用)' AFTER channel_deeplink;
ALTER TABLE gateway_merchant_topups
  ADD KEY idx_channel_poll (channel, status, channel_polled_at);
