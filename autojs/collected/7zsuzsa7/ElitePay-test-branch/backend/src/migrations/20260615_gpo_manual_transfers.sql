-- Manual GPO → GCash transfers (协议账号「手动转账」做的订单).
-- These are direct admin Pa-Cash In transfers (not merchant payout tasks); this table
-- lets the 订单管理 → 手动订单 page list them with a receipt, like payout tasks.
-- Auto-applied by the migration runner (backend/src/services/migrationRunner.service.js).

CREATE TABLE IF NOT EXISTS gpo_manual_transfers (
  id                  BIGINT UNSIGNED NOT NULL AUTO_INCREMENT PRIMARY KEY,
  protocol_account_id BIGINT UNSIGNED NOT NULL,
  order_no            VARCHAR(64)     NULL COMMENT 'GPO orderNo',
  receiver_no         VARCHAR(32)     NOT NULL COMMENT 'receiver GCash mobile',
  receiver_name       VARCHAR(128)    NULL COMMENT 'receiver account name (GPO-resolved when available)',
  amount              DECIMAL(14,2)   NOT NULL COMMENT 'transfer (cash-in) amount',
  fee                 DECIMAL(14,2)   NULL COMMENT 'convenience fee',
  total               DECIMAL(14,2)   NULL COMMENT 'total charged (amount + fee)',
  status              VARCHAR(32)     NOT NULL DEFAULT 'success',
  gpo_receipt_json    TEXT            NULL COMMENT 'raw GPO order response for receipt rendering',
  operator_user_id    BIGINT UNSIGNED NULL,
  created_at          DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP,
  INDEX idx_account  (protocol_account_id),
  INDEX idx_created  (created_at),
  INDEX idx_receiver (receiver_no)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
