-- Exit-IP ownership ledger ("类似地域绑定").
--
-- Pins each exit IP to at most one protocol account within a sliding TTL, so an
-- IP that GPO ever saw from account A is not later handed to account B — a
-- stronger anti-correlation guarantee than "not currently shared by two online
-- accounts". Checkout consults this: an IP owned by a *different* account whose
-- last_used_at is within PROXY_IP_OWNER_TTL_DAYS is refused; an IP owned by the
-- same account is preferred (give the account back its old IP).
--
-- last_used_at is refreshed on every use, so an actively-used IP effectively
-- stays bound to its account; a truly idle IP's ownership lapses after the TTL
-- and returns to the common pool. Idempotent: CREATE TABLE IF NOT EXISTS.
CREATE TABLE IF NOT EXISTS proxy_exit_ip_owners (
  exit_ip      VARCHAR(64)     NOT NULL,
  account_id   BIGINT UNSIGNED NOT NULL,
  last_used_at DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP,
  created_at   DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (exit_ip),
  KEY idx_owner_account (account_id),
  KEY idx_owner_last_used (last_used_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
