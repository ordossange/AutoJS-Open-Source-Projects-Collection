-- Coins 内充通道:独立 coins-web 账号池 + 订单绑定 + txId 幂等。
--
-- 模型(专号:一账号一时段一单):
--   商户提内充(payment_method='COINS')→ 从池里挑一个空闲 Coins 账号(LRU 分散)独占绑定到该单
--   → 展示该账号收款手机号给商户付款 → 轮巡器查该账号 Coins 入账(USER_TRANSFER_IN)
--   → 金额+时间窗匹配到该单 → 自动上分(按 topup_fee_rate 扣费)→ 释放账号。
--   幂等:一笔 Coins 入账 txId 只能给一个内充单上分一次(coins_tx_id 唯一)。
--
-- 上分/记账在网关侧;coins-web 只负责登录会话 + 提供入账数据(内网 COINS_WEB_URL 调用)。

CREATE TABLE IF NOT EXISTS coins_topup_accounts (
  id               BIGINT UNSIGNED NOT NULL AUTO_INCREMENT PRIMARY KEY,
  coins_account_id VARCHAR(32)  NOT NULL COMMENT 'coins-web 账号池 id,如 acc1',
  label            VARCHAR(64)  NULL     COMMENT '展示用别名',
  receiver_phone   VARCHAR(64)  NULL     COMMENT '展示给商户的 Coins 收款手机号',
  receiver_name    VARCHAR(120) NULL     COMMENT 'Coins 账号持有人名',
  enabled          TINYINT      NOT NULL DEFAULT 1 COMMENT '是否参与分配',
  bound_topup_id   BIGINT UNSIGNED NULL  COMMENT '当前占用的内充单 id(专号:非空即占用)',
  bound_at         DATETIME     NULL     COMMENT '本次绑定时间(匹配入账的时间窗起点)',
  last_assigned_at DATETIME     NULL     COMMENT '最近一次分配时间(LRU 分散)',
  created_at       DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at       DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  UNIQUE KEY uq_coins_account (coins_account_id),
  KEY idx_free (enabled, bound_topup_id, last_assigned_at),
  KEY idx_bound (bound_topup_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Coins 内充收款账号池(专号绑定)';

-- 内充单上记住:分配了哪个 Coins 账号、由哪笔 Coins 入账上分(幂等)。
ALTER TABLE gateway_merchant_topups
  ADD COLUMN coins_account_id VARCHAR(32) NULL COMMENT 'Coins 通道:分配的 coins-web 账号' AFTER assigned_receiver_phone;
ALTER TABLE gateway_merchant_topups
  ADD COLUMN coins_tx_id VARCHAR(64) NULL COMMENT 'Coins 入账 txId(幂等防重复上分)' AFTER coins_account_id;
-- txId 唯一:一笔 Coins 入账只能上分一次(NULL 不受约束,允许多行 NULL)。
ALTER TABLE gateway_merchant_topups
  ADD UNIQUE KEY uq_coins_tx (coins_tx_id);
