-- Exclusive leases over the shared standby proxy pool.
--
-- Standby proxies are not bound to an account — they sit idle until the primary
-- vendor is declared degraded, then any account may borrow one. "Shared" must
-- not mean "simultaneous", though: two GPO accounts exiting from one address at
-- the same moment is exactly the correlation a risk engine looks for.
--
-- So a borrower takes a short exclusive lease. A row is available when its lease
-- is absent, expired, or already held by the same account (which both extends it
-- and keeps that account on one exit for the whole outage).
ALTER TABLE ip_proxies
  ADD COLUMN IF NOT EXISTS lease_account_id INT UNSIGNED NULL DEFAULT NULL
    COMMENT 'Protocol account currently borrowing this proxy as a standby';

ALTER TABLE ip_proxies
  ADD COLUMN IF NOT EXISTS lease_until DATETIME NULL DEFAULT NULL
    COMMENT 'Standby lease expiry; NULL or past means the row is free';

ALTER TABLE ip_proxies
  ADD INDEX idx_ip_proxies_lease (lease_until);
