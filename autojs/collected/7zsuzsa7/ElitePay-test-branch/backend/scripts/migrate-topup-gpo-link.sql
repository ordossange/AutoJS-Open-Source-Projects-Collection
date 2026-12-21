-- Add GPO Management link fields and multi-card items table to merchant topups.
ALTER TABLE gateway_merchant_topups
  ADD COLUMN gpo_order_id    INT           NULL AFTER remark,
  ADD COLUMN gpo_order_no    VARCHAR(50)   NULL AFTER gpo_order_id,
  ADD COLUMN received_amount DECIMAL(15,2) NULL AFTER gpo_order_no,
  ADD COLUMN fee_amount      DECIMAL(15,2) NULL AFTER received_amount,
  ADD COLUMN credit_amount   DECIMAL(15,2) NULL AFTER fee_amount;

CREATE TABLE IF NOT EXISTS gateway_merchant_topup_items (
  id               INT AUTO_INCREMENT PRIMARY KEY,
  topup_id         INT            NOT NULL,
  bank_name        VARCHAR(100)   NOT NULL,
  account_name     VARCHAR(100)   NULL,
  account_no       VARCHAR(50)    NOT NULL,
  receiver_phone   VARCHAR(30)    NULL,
  allocated_amount DECIMAL(15,2)  NOT NULL,
  received_amount  DECIMAL(15,2)  NULL,
  status           ENUM('assigned','confirmed','cancelled') NOT NULL DEFAULT 'assigned',
  created_at       DATETIME       DEFAULT CURRENT_TIMESTAMP,
  KEY idx_topup_id (topup_id)
);
