-- Drop redundant account_name column from gpo_protocol_accounts.
-- GPO code already uniquely identifies the account; account_name adds no information.
ALTER TABLE gpo_protocol_accounts
  DROP COLUMN IF EXISTS account_name;
