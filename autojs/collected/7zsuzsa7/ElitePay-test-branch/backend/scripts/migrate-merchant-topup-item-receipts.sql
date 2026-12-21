ALTER TABLE gateway_merchant_topup_items
  ADD COLUMN payment_proof_url VARCHAR(500) NULL AFTER receiver_phone;

ALTER TABLE gateway_merchant_topup_items
  ADD COLUMN merchant_paid_at DATETIME NULL AFTER payment_proof_url;

ALTER TABLE gateway_merchant_topup_items
  ADD COLUMN paid_submitted_at DATETIME NULL AFTER merchant_paid_at;

ALTER TABLE gateway_merchant_topup_items
  MODIFY status ENUM('assigned','paid_submitted','confirmed','cancelled') NOT NULL DEFAULT 'assigned';
