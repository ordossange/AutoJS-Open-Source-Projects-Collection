-- Store the GPO retailerId returned by /vj-service/rf/homepage/searchCredits.
-- Captured once on the first balance query, then shown in the protocol accounts
-- table. This is the GPO retailer/account identifier — NOT a balance.
ALTER TABLE gpo_protocol_accounts
  ADD COLUMN IF NOT EXISTS retailer_id BIGINT UNSIGNED NULL AFTER gpo_region;
