-- Graceful transition from permanent 1:1 proxy bindings to the checkout/lease
-- model. Treat every EXISTING binding as if it were just checked out, so accounts
-- in use keep their proxy and exit IP, and only genuinely idle / off-shift / empty
-- accounts release naturally over the following hours — no one-time mass unbind.
--
-- Why this is needed: legacy bindings have ip_proxies.lease_until = NULL. Without
-- this backfill, proxyLeaseSweep reads a NULL lease as "expired" and would release
-- every non-keep-online account on its first pass (~1 min after deploy).
--
-- Idempotent: guarded WHERE / INSERT IGNORE. Runs once (recorded by filename).

-- 1) Stamp a fresh 3h hold window + lease owner on every currently-bound proxy.
--    Active accounts re-login within the 2h token TTL and refresh this via the
--    checkout reuse path (same proxy, no IP change); idle ones lapse after 3h.
UPDATE ip_proxies p
  JOIN gpo_protocol_accounts a ON a.proxy_id = p.id
   SET p.lease_account_id = a.id,
       p.lease_until = DATE_ADD(NOW(), INTERVAL 3 HOUR)
 WHERE p.lease_account_id IS NULL OR p.lease_until IS NULL OR p.lease_until < NOW();

-- 2) Seed the exit-IP ownership ledger from existing bindings so each account
--    keeps affinity to the IP it already uses and no other account can take it.
--    If two legacy bindings already share an exit IP, INSERT IGNORE records one
--    owner; the other moves to a clean IP on its next login (checkout dedup).
INSERT IGNORE INTO proxy_exit_ip_owners (exit_ip, account_id, last_used_at)
SELECT p.exit_ip, a.id, NOW()
  FROM gpo_protocol_accounts a
  JOIN ip_proxies p ON p.id = a.proxy_id
 WHERE p.exit_ip IS NOT NULL AND p.exit_ip <> '';

-- 3) Seed the online exit-IP snapshot for accounts already logged in, so cross-
--    account dedup has a basis immediately (only where the IP is known).
UPDATE gpo_protocol_accounts a
  JOIN ip_proxies p ON p.id = a.proxy_id
   SET a.gpo_session_ip = p.exit_ip
 WHERE a.gpo_session_at IS NOT NULL
   AND a.gpo_session_ip IS NULL
   AND p.exit_ip IS NOT NULL AND p.exit_ip <> '';
