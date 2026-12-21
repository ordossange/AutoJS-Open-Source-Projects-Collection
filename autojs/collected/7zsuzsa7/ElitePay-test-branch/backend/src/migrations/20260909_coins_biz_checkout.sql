-- Coins 商务账号 Checkout 内充通道(COINS_BIZ)。
-- 与现有 COINS(coins-web 个人号池)、PAYMONGO 并行,互不影响。
-- 形态:不进池,一单一张官方收款单(链接 + App 深链),商户用 Coins 钱包直接付。
-- 幂等:官方按 requestId(= 我们的 topup_no)幂等;上分幂等仍由 channel_tx_id UNIQUE 承担。
-- 可重复执行:INSERT ... ON DUPLICATE / ADD COLUMN(runner 跳过 1050/1060/1061)。

-- 1. 注册通道,默认观测模式(auto_credit=0):先跑对账,确认无误再在页面上打开自动上分
INSERT INTO topup_channel_settings (channel, auto_credit) VALUES ('COINS_BIZ', 0)
  ON DUPLICATE KEY UPDATE channel=channel;

-- 2. 主表加通道侧单号与收款链接
--    注意不能借用 channel_tx_id 存 checkoutId:引擎把「channel_tx_id 非空」当作「已上分」
--    (topupEngine.creditTopup 里的判据),建单时就写进去会导致这单永远上不了分。
ALTER TABLE gateway_merchant_topups
  ADD COLUMN channel_order_no VARCHAR(80) NULL COMMENT '通道侧单号(Coins checkoutId)' AFTER channel_account_ref;
ALTER TABLE gateway_merchant_topups
  ADD COLUMN channel_pay_url VARCHAR(512) NULL COMMENT '收款链接(Coins checkoutUrl)' AFTER channel_order_no;
ALTER TABLE gateway_merchant_topups
  ADD COLUMN channel_deeplink VARCHAR(512) NULL COMMENT 'App 深链(Coins checkoutDeeplinkUrl)' AFTER channel_pay_url;

-- 回调按 checkoutId 反查单子要走这个索引
ALTER TABLE gateway_merchant_topups
  ADD KEY idx_channel_order_no (channel_order_no);
