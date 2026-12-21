-- GPO 代收(存款收银台)数据模型。规划见 docs/gpo-deposit-checkout-plan.md。
-- 与代付任务/收款账号独立建模,不共用业务表;底层复用 Pa Cash Out(GCASHOUT)。
-- 幂等/可重跑:CREATE TABLE IF NOT EXISTS;ADD COLUMN/KEY 已存在时由 runner 跳过(1050/1060/1061)。

-- ── 商户代收费率(独立于 topup_fee_rate,口径清晰) ─────────────────────────────
-- 注:实际商户表为 gateway_merchants(全库统一,见 payout/topup 各路由与 20260810 迁移);
-- 原稿误写 merchants(该表不存在,ALTER 会以 1146 中止整支迁移)。已改到正确表。
ALTER TABLE gateway_merchants
  ADD COLUMN IF NOT EXISTS deposit_fee_rate DECIMAL(10,6) NOT NULL DEFAULT 0
    COMMENT '代收费率(rate,如0.01=1%);商户余额增加 = credited_amount*(1-该费率)';

-- ── 存款账号:客户 GCash 号的入款历史与分配偏好(独立于 gateway_receiver_accounts) ──
CREATE TABLE IF NOT EXISTS gateway_deposit_accounts (
  id                        BIGINT UNSIGNED NOT NULL AUTO_INCREMENT PRIMARY KEY,
  mobile_no                 VARCHAR(20)  NOT NULL COMMENT '客户 GCash 手机号(存 09XXXXXXXXX)',
  normalized_mobile         VARCHAR(20)  NOT NULL COMMENT '规整键(末10位),用于匹配',
  account_name              VARCHAR(128) NULL,
  region                    VARCHAR(64)  NULL COMMENT '地域显示名',
  region_key                VARCHAR(64)  NULL COMMENT '标准地域 key(与协议账号统一)',
  receiver_account_id       BIGINT UNSIGNED NULL COMMENT '来源收款账号 id(复制基础信息用)',
  preferred_gpo_account_id  BIGINT UNSIGNED NULL COMMENT '优先协议账号',
  last_success_gpo_account_id BIGINT UNSIGNED NULL COMMENT '最近成功协议账号',
  last_success_at           DATETIME     NULL,
  success_count             INT UNSIGNED NOT NULL DEFAULT 0,
  failed_count              INT UNSIGNED NOT NULL DEFAULT 0,
  last_failed_at            DATETIME     NULL,
  status                    VARCHAR(16)  NOT NULL DEFAULT 'active' COMMENT 'active|blocked',
  remark                    VARCHAR(255) NULL,
  created_at                DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at                DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  UNIQUE KEY uq_norm (normalized_mobile),
  KEY idx_region (region_key),
  KEY idx_last_success (last_success_gpo_account_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ── 代收订单 ─────────────────────────────────────────────────────────────────
CREATE TABLE IF NOT EXISTS gateway_deposit_orders (
  id                 BIGINT UNSIGNED NOT NULL AUTO_INCREMENT PRIMARY KEY,
  order_no           VARCHAR(40)  NOT NULL COMMENT '平台订单号 GPD...',
  merchant_id        BIGINT UNSIGNED NOT NULL,
  merchant_order_no  VARCHAR(64)  NOT NULL,
  amount             DECIMAL(14,2) NOT NULL COMMENT '订单金额(基础金额)',
  currency           VARCHAR(8)   NOT NULL DEFAULT 'PHP',
  status             VARCHAR(16)  NOT NULL DEFAULT 'created'
                       COMMENT 'created|reviewing|waiting_sms|processing|success|failed|expired|cancelled|manual',
  customer_mobile    VARCHAR(20)  NULL,
  customer_name      VARCHAR(128) NULL,
  deposit_account_id BIGINT UNSIGNED NULL,
  -- 金额口径快照(成功时定稿,回调/商户后台展示用)
  fee_mode           VARCHAR(16)  NULL COMMENT 'full_credit|fit_balance',
  cashout_amount     DECIMAL(14,2) NULL,
  cashout_fee        DECIMAL(14,2) NULL,
  customer_pay_amount DECIMAL(14,2) NULL,
  credited_amount    DECIMAL(14,2) NULL COMMENT '客户上分金额',
  merchant_fee       DECIMAL(14,2) NULL,
  settle_amount      DECIMAL(14,2) NULL COMMENT '商户余额实际增加',
  -- 收银台令牌 / 域名
  public_token       VARCHAR(48)  NULL COMMENT '对外短令牌(可选二段跳)',
  session_token      VARCHAR(64)  NOT NULL COMMENT '收银台会话令牌(URL 用)',
  checkout_domain    VARCHAR(128) NULL,
  -- 回调
  notify_url         VARCHAR(512) NULL,
  return_url         VARCHAR(512) NULL,
  notify_status      VARCHAR(16)  NOT NULL DEFAULT 'none' COMMENT 'none|pending|success|failed',
  notify_count       INT UNSIGNED NOT NULL DEFAULT 0,
  notify_last_error  VARCHAR(512) NULL,
  expired_at         DATETIME     NULL,
  paid_at            DATETIME     NULL,
  created_at         DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at         DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  UNIQUE KEY uq_order_no (order_no),
  UNIQUE KEY uq_session (session_token),
  UNIQUE KEY uq_public (public_token),
  UNIQUE KEY uq_merchant_order (merchant_id, merchant_order_no),
  KEY idx_status (status),
  KEY idx_created (created_at),
  KEY idx_mobile (customer_mobile)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ── 代收尝试(一次 Pa Cash Out 分配) ──────────────────────────────────────────
CREATE TABLE IF NOT EXISTS gateway_deposit_attempts (
  id                 BIGINT UNSIGNED NOT NULL AUTO_INCREMENT PRIMARY KEY,
  deposit_order_id   BIGINT UNSIGNED NOT NULL,
  attempt_no         INT UNSIGNED NOT NULL DEFAULT 1,
  fee_mode           VARCHAR(16)  NOT NULL COMMENT 'full_credit|fit_balance',
  customer_mobile    VARCHAR(20)  NOT NULL,
  cashout_amount     DECIMAL(14,2) NOT NULL,
  cashout_fee_rate   DECIMAL(10,6) NOT NULL DEFAULT 0.02,
  cashout_fee        DECIMAL(14,2) NOT NULL,
  customer_pay_amount DECIMAL(14,2) NOT NULL,
  credited_amount    DECIMAL(14,2) NOT NULL,
  merchant_fee_rate  DECIMAL(10,6) NOT NULL DEFAULT 0,
  merchant_fee       DECIMAL(14,2) NOT NULL DEFAULT 0,
  settle_amount      DECIMAL(14,2) NOT NULL DEFAULT 0,
  gpo_account_id     BIGINT UNSIGNED NULL,
  manual_transfer_id BIGINT UNSIGNED NULL COMMENT '底层 Pa Cash Out 手动订单 id',
  cashout_order_no   VARCHAR(64)  NULL COMMENT 'GPO orderNo',
  cashout_ref        VARCHAR(64)  NULL COMMENT 'SMS/参考号',
  status             VARCHAR(20)  NOT NULL DEFAULT 'created'
                       COMMENT 'created|allocated|cashout_submitted|waiting_sms|processing|success|failed|expired|cancelled',
  failure_code       VARCHAR(40)  NULL,
  failure_reason     VARCHAR(512) NULL,
  allocation_policy  VARCHAR(40)  NULL COMMENT 'history_merchant|history_global|preferred|same_region|cross_region',
  allocation_fallback_reason VARCHAR(255) NULL,
  receiver_region    VARCHAR(64)  NULL,
  account_region     VARCHAR(64)  NULL,
  region_match       TINYINT(1)   NULL,
  expires_at         DATETIME     NULL,
  submitted_at       DATETIME     NULL,
  paid_at            DATETIME     NULL,
  created_at         DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at         DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  KEY idx_order (deposit_order_id),
  KEY idx_status (status),
  KEY idx_account (gpo_account_id),
  KEY idx_manual (manual_transfer_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ── 代收订单日志 ─────────────────────────────────────────────────────────────
CREATE TABLE IF NOT EXISTS gateway_deposit_order_logs (
  id           BIGINT UNSIGNED NOT NULL AUTO_INCREMENT PRIMARY KEY,
  order_id     BIGINT UNSIGNED NOT NULL,
  action       VARCHAR(48)  NOT NULL,
  message      VARCHAR(512) NULL,
  payload_json TEXT         NULL,
  actor_type   VARCHAR(24)  NULL COMMENT 'system|admin|merchant|customer',
  actor_id     VARCHAR(64)  NULL,
  created_at   DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
  KEY idx_order (order_id),
  KEY idx_created (created_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
