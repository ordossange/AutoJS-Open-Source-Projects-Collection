-- Retire the IPFoxy proxy vendor.
-- IPFoxy has been abandoned; all IPFoxy code paths (service, pool refill,
-- health-check rotate, admin generate/migrate, frontend UI) were removed.
-- This migration retires the leftover data so no account keeps dispatching
-- through a dead IPFoxy exit. Rows are DEACTIVATED, not deleted, to preserve
-- history (and to respect the gpo_protocol_accounts.proxy_id FK).
-- Idempotent: every statement is guarded by provider/key filters.

-- 1) Unbind any protocol account still pointing at an IPFoxy proxy so it can be
--    reassigned to a live proxy by the resolver/health-check auto-failover.
UPDATE gpo_protocol_accounts
   SET proxy_id = NULL
 WHERE proxy_id IN (SELECT id FROM (
         SELECT id FROM ip_proxies WHERE provider = 'ipfoxy'
       ) AS x);

-- 2) Deactivate the IPFoxy proxy rows (resolveProxy / health-check only pick
--    status='active', so these stop being dispatched immediately).
UPDATE ip_proxies
   SET status = 'inactive',
       updated_at = NOW()
 WHERE provider = 'ipfoxy'
   AND status <> 'inactive';

-- 3) If the auto-refill vendor was set to ipfoxy, fall back to ipdeep — ipfoxy
--    is no longer a valid POOL_REFILL target and would silently be ignored.
UPDATE system_settings
   SET setting_value = 'ipdeep'
 WHERE setting_key = 'proxy_auto_provider'
   AND setting_value = 'ipfoxy';

-- 4) Remove the now-unused IPFoxy config group from system parameters.
DELETE FROM system_settings WHERE group_name = 'ipfoxy';

-- Verify afterwards:
--   SELECT status, COUNT(*) FROM ip_proxies WHERE provider='ipfoxy' GROUP BY status;
--   SELECT COUNT(*) FROM system_settings WHERE group_name='ipfoxy';   -- expect 0
