-- Speed up manual Pa-Cash-Out reconciliation by SMS claim and status.

ALTER TABLE gpo_manual_transfers
  ADD INDEX idx_manual_transfer_sms_status (gcash_inbox_id, status);

ALTER TABLE gpo_manual_transfers
  ADD INDEX idx_manual_transfer_match (protocol_account_id, receiver_no, amount, status, created_at);
