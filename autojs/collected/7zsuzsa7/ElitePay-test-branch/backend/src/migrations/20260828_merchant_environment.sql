-- 商户级沙盒/正式环境开关(参考 PGPAY 095_merchant_sandbox_environment 做法):
-- 单套 API key,环境由商户开关决定。新商户默认 sandbox;本迁移执行时把存量商户
-- 一次性回填为 live(它们都是真实在跑的商户,绝不能被默认值切成沙盒)。
-- 订单表默认 live:存量单都是真实单。

ALTER TABLE gateway_merchants
  ADD COLUMN environment ENUM('sandbox','live') NOT NULL DEFAULT 'sandbox'
  AFTER status;

UPDATE gateway_merchants SET environment='live';

ALTER TABLE gateway_payout_tasks
  ADD COLUMN environment ENUM('sandbox','live') NOT NULL DEFAULT 'live'
  AFTER merchant_order_no,
  ADD KEY idx_env_created (environment, created_at);

ALTER TABLE gateway_deposit_orders
  ADD COLUMN environment ENUM('sandbox','live') NOT NULL DEFAULT 'live'
  AFTER merchant_order_no,
  ADD KEY idx_env_created (environment, created_at);

-- 旧三方代收表也加环境列(仅标记用;沙盒商户暂不放开该接口)
ALTER TABLE gateway_payment_orders
  ADD COLUMN environment ENUM('sandbox','live') NOT NULL DEFAULT 'live'
  AFTER merchant_order_no,
  ADD KEY idx_env_created (environment, created_at);
