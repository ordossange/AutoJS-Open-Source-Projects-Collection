-- Speed up idempotent manual-transfer saves by protocol account + GPO order number.
ALTER TABLE gpo_manual_transfers
  ADD INDEX idx_manual_transfer_account_order (protocol_account_id, order_no);
