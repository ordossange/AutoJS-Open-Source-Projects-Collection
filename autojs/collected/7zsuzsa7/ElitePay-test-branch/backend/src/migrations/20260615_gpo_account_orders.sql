-- Persisted underlying GPO orders (myKitaOrders) per protocol account, for
-- reconciliation (对账). GPO only returns recent orders and rolls old ones off,
-- so we snapshot them here. Deduped by (account, order_no) via upsert.

CREATE TABLE IF NOT EXISTS gpo_account_orders (
  id                  BIGINT UNSIGNED NOT NULL AUTO_INCREMENT PRIMARY KEY,
  protocol_account_id BIGINT UNSIGNED NOT NULL,
  order_no            VARCHAR(64)     NOT NULL COMMENT 'GPO orderNo',
  order_type          VARCHAR(16)     NULL COMMENT 'GPO type (4=Pa-Cash In, 6=Pa-Cash Out)',
  amount              DECIMAL(14,2)   NULL COMMENT 'transAmount / money',
  fee                 DECIMAL(14,2)   NULL COMMENT 'convenienceFee',
  total               DECIMAL(14,2)   NULL COMMENT 'totalAmount',
  status              VARCHAR(32)     NULL,
  receiver_no         VARCHAR(64)     NULL COMMENT 'firstField / accountNumber',
  receiver_name       VARCHAR(128)    NULL COMMENT 'identifier / accountName',
  order_at            DATETIME        NULL COMMENT 'GPO payDate + payTime',
  raw_json            TEXT            NULL COMMENT 'full raw order record',
  first_seen_at       DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP,
  synced_at           DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP,
  UNIQUE KEY uq_account_order (protocol_account_id, order_no),
  INDEX idx_account  (protocol_account_id),
  INDEX idx_order_at (order_at),
  INDEX idx_order_no (order_no)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
