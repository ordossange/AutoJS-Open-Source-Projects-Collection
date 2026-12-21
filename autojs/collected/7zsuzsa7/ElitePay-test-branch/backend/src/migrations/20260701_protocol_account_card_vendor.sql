ALTER TABLE gpo_protocol_accounts
  ADD COLUMN IF NOT EXISTS card_vendor VARCHAR(100) NULL AFTER channel;

CREATE INDEX IF NOT EXISTS idx_protocol_card_vendor ON gpo_protocol_accounts(card_vendor);
