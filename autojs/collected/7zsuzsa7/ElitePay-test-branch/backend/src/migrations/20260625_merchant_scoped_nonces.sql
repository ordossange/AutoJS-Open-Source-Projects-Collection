-- Scope API anti-replay nonces per merchant instead of globally.
-- Older deployments created PRIMARY KEY(nonce); replace it with
-- PRIMARY KEY(merchant_id, nonce) so two merchants can use the same nonce value
-- without colliding.
ALTER TABLE gateway_api_nonces
  ADD COLUMN IF NOT EXISTS merchant_id BIGINT UNSIGNED NOT NULL DEFAULT 0 FIRST;

ALTER TABLE gateway_api_nonces
  DROP PRIMARY KEY;

ALTER TABLE gateway_api_nonces
  ADD PRIMARY KEY (merchant_id, nonce);
