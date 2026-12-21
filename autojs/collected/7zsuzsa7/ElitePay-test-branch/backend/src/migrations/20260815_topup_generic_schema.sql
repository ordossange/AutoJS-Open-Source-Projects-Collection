-- 内充通道通用化 Phase 0:通用底座(纯加表/加列 + 回填,不删旧列,可重复执行)。
-- 设计见 docs/topup-channels-design.md。
-- 迁移 runner 会跳过"已存在"(表/列/键);回填用 ON DUPLICATE / WHERE ... IS NULL 保证幂等。

-- ── 1. 通用收款账号池(取代 coins_topup_accounts) ─────────────────────────────
CREATE TABLE IF NOT EXISTS topup_accounts (
  id               BIGINT UNSIGNED NOT NULL AUTO_INCREMENT PRIMARY KEY,
  channel          VARCHAR(16)  NOT NULL COMMENT '通道: COINS/BANK/USDT',
  account_ref      VARCHAR(64)  NOT NULL COMMENT '通道内账号引用:coins acc id / 银行账号 / usdt 地址',
  label            VARCHAR(64)  NULL,
  receiver_name    VARCHAR(120) NULL,
  receiver_phone   VARCHAR(64)  NULL COMMENT 'Coins 收款手机号',
  receiver_bank    VARCHAR(64)  NULL COMMENT '银行名',
  receiver_account VARCHAR(64)  NULL COMMENT '银行账号 / USDT 地址',
  meta             JSON         NULL COMMENT '通道特有扩展',
  enabled          TINYINT      NOT NULL DEFAULT 1,
  bound_topup_id   BIGINT UNSIGNED NULL COMMENT 'pool 独占绑定的内充单',
  bound_at         DATETIME     NULL,
  last_assigned_at DATETIME     NULL COMMENT 'LRU 分散',
  daily_limit      DECIMAL(18,2) NULL COMMENT '单账号当日收款上限(通道币种);NULL=不限',
  monthly_limit    DECIMAL(18,2) NULL COMMENT '单账号当月收款上限(通道币种);NULL=不限',
  created_at       DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at       DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  UNIQUE KEY uq_channel_ref (channel, account_ref),
  KEY idx_free (channel, enabled, bound_topup_id, last_assigned_at),
  KEY idx_bound (bound_topup_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='通用内充收款账号池(多通道)';

-- ── 2. 通用通道设置(取代单行 coins_settings) ───────────────────────────────
CREATE TABLE IF NOT EXISTS topup_channel_settings (
  channel     VARCHAR(16) NOT NULL PRIMARY KEY,
  enabled     TINYINT NOT NULL DEFAULT 1 COMMENT '通道总开关',
  auto_credit TINYINT NOT NULL DEFAULT 0 COMMENT '1=自动上分(真动钱) 0=观测',
  config      JSON    NULL,
  updated_at  DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='通用内充通道设置';

INSERT INTO topup_channel_settings (channel, auto_credit) VALUES ('COINS',0),('BANK',0),('USDT',0)
  ON DUPLICATE KEY UPDATE channel=channel;

-- ── 3. 主表通用列(取代 coins_account_id/coins_tx_id;让 usdt hash 归一) ──────
ALTER TABLE gateway_merchant_topups
  ADD COLUMN channel             VARCHAR(16) NULL COMMENT '通道 COINS/BANK/USDT' AFTER payment_method;
ALTER TABLE gateway_merchant_topups
  ADD COLUMN channel_account_ref VARCHAR(64) NULL COMMENT '分配/绑定的收款账号引用' AFTER channel;
ALTER TABLE gateway_merchant_topups
  ADD COLUMN channel_tx_id       VARCHAR(80) NULL COMMENT '通道入账幂等键(coins txId/usdt hash/银行流水号)' AFTER channel_account_ref;
ALTER TABLE gateway_merchant_topups
  ADD UNIQUE KEY uq_channel_tx (channel_tx_id);
-- 支撑账号日/月限额聚合
ALTER TABLE gateway_merchant_topups
  ADD KEY idx_acct_window (channel, channel_account_ref, status, confirmed_at);

-- ── 4. 回填(幂等) ──────────────────────────────────────────────────────────
-- 4a. Coins 账号池 → 通用池
INSERT INTO topup_accounts
  (channel, account_ref, label, receiver_phone, receiver_name, enabled, bound_topup_id, bound_at, last_assigned_at, created_at)
SELECT 'COINS', coins_account_id, label, receiver_phone, receiver_name, enabled, bound_topup_id, bound_at, last_assigned_at, created_at
  FROM coins_topup_accounts
ON DUPLICATE KEY UPDATE
  label=VALUES(label), receiver_phone=VALUES(receiver_phone),
  receiver_name=VALUES(receiver_name), enabled=VALUES(enabled);

-- 4b. 主表 channel 归类(仅填空值,不覆盖)
UPDATE gateway_merchant_topups SET channel='COINS' WHERE channel IS NULL AND payment_method='COINS';
UPDATE gateway_merchant_topups SET channel='USDT'  WHERE channel IS NULL AND payment_method='USDT';
UPDATE gateway_merchant_topups SET channel='BANK'  WHERE channel IS NULL AND assigned_bank_name IS NOT NULL;

-- 4c. 账号引用 + 幂等键归一(仅填空值)
UPDATE gateway_merchant_topups SET channel_account_ref = coins_account_id
  WHERE channel_account_ref IS NULL AND coins_account_id IS NOT NULL;
UPDATE gateway_merchant_topups SET channel_tx_id = coins_tx_id
  WHERE channel_tx_id IS NULL AND coins_tx_id IS NOT NULL;
UPDATE gateway_merchant_topups SET channel_tx_id = usdt_tx_hash
  WHERE channel_tx_id IS NULL AND usdt_tx_hash IS NOT NULL;

-- 4d. Coins 自动上分开关 → 通用通道设置
INSERT INTO topup_channel_settings (channel, auto_credit)
SELECT 'COINS', auto_credit FROM coins_settings WHERE id=1
ON DUPLICATE KEY UPDATE auto_credit=VALUES(auto_credit);
