-- gateway_payment_orders — canonical base schema
-- Must run before 20260525c (callback columns) and 20260601 (service upgrade).
-- The 20260601 file also has a CREATE TABLE IF NOT EXISTS for this table with
-- incorrect field names; because this file runs first, that statement becomes a no-op.

CREATE TABLE IF NOT EXISTS gateway_payment_orders (
  id                  BIGINT UNSIGNED  NOT NULL AUTO_INCREMENT,
  order_no            VARCHAR(64)      NOT NULL COMMENT '平台订单号',
  merchant_id         BIGINT UNSIGNED  NOT NULL,
  merchant_order_no   VARCHAR(120)     NOT NULL,
  provider_code       VARCHAR(50)      NULL     COMMENT '渠道提供商 pgpay/beidou/galaxy',
  provider_order_id   VARCHAR(128)     NULL     COMMENT '渠道侧订单号',
  currency            CHAR(3)          NOT NULL DEFAULT 'PHP',
  payment_method      VARCHAR(50)      NULL     COMMENT 'GCASH|MAYA|BANK',
  amount              DECIMAL(18,2)    NOT NULL,
  fee_amount          DECIMAL(18,2)    NOT NULL DEFAULT 0.00,
  net_amount          DECIMAL(18,2)    NOT NULL DEFAULT 0.00 COMMENT '实际到账金额',
  payer_name          VARCHAR(160)     NULL,
  payer_mobile        VARCHAR(40)      NULL,
  payer_email         VARCHAR(160)     NULL,
  pay_url             VARCHAR(2000)    NULL     COMMENT '收款页面URL',
  notify_url          VARCHAR(500)     NULL     COMMENT '商户回调地址',
  status              ENUM('pending','processing','success','failed','expired','cancelled')
                        NOT NULL DEFAULT 'pending',
  receipt_no          VARCHAR(128)     NULL     COMMENT '收据/凭证号',
  callback_status     ENUM('pending','success','failed') NOT NULL DEFAULT 'pending',
  callback_attempts   INT              NOT NULL DEFAULT 0,
  last_callback_at    DATETIME         NULL,
  expire_at           DATETIME         NULL,
  completed_at        DATETIME         NULL,
  remark              VARCHAR(500)     NULL,
  extra_json          JSON             NULL,
  created_at          DATETIME         NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at          DATETIME         NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (id),
  UNIQUE KEY uk_order_no (order_no),
  UNIQUE KEY uk_merchant_order (merchant_id, merchant_order_no),
  KEY idx_status      (status),
  KEY idx_merchant    (merchant_id, created_at),
  KEY idx_created     (created_at),
  CONSTRAINT fk_gpo_merchant FOREIGN KEY (merchant_id) REFERENCES gateway_merchants(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='代收订单';
