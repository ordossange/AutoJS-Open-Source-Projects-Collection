-- Fix: add totp_secret to gateway_merchant_users (needed for 2FA reset feature)
ALTER TABLE gateway_merchant_users
  ADD COLUMN totp_secret VARCHAR(255) NULL;

-- Add extended merchant settings
ALTER TABLE gateway_merchants
  ADD COLUMN tg_group             VARCHAR(255)  NULL          AFTER ip_whitelist,
  ADD COLUMN payout_min_limit     DECIMAL(15,2) NULL          AFTER tg_group,
  ADD COLUMN payout_max_limit     DECIMAL(15,2) NULL          AFTER payout_min_limit,
  ADD COLUMN login_ip_restriction TINYINT(1)    NOT NULL DEFAULT 0 AFTER payout_max_limit,
  ADD COLUMN login_ip_whitelist   TEXT          NULL          AFTER login_ip_restriction;
