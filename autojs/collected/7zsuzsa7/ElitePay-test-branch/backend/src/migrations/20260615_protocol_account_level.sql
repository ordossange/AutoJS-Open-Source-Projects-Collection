-- GPO account level / KYC tier (e.g. "Basic User" / "Full User"), shown on the
-- homepage (searchCredits) response. Captured when balance is fetched.

ALTER TABLE gpo_protocol_accounts
  ADD COLUMN IF NOT EXISTS account_level VARCHAR(32) NULL COMMENT 'GPO account tier, e.g. Basic User / Full User'
    AFTER retailer_id;
