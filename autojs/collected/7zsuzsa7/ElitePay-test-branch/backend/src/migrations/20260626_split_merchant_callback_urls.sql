ALTER TABLE gateway_merchants
  ADD COLUMN IF NOT EXISTS payin_notify_url VARCHAR(500) NULL AFTER notify_url,
  ADD COLUMN IF NOT EXISTS payout_notify_url VARCHAR(500) NULL AFTER payin_notify_url;

UPDATE gateway_merchants
SET payin_notify_url=COALESCE(payin_notify_url, notify_url),
    payout_notify_url=COALESCE(payout_notify_url, notify_url)
WHERE notify_url IS NOT NULL;
