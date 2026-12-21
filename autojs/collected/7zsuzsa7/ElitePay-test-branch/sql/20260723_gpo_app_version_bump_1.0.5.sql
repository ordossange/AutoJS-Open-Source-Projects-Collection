-- Bump GPO app version reported to the protocol: 1.0.3 -> 1.0.5
-- Reason: real devices are force-updated to 1.0.5 (versionCode 53).
-- The protocol sends header `appVersion` (versionName only; versionCode is NOT sent),
-- and it is NOT part of the request signature, so this change is safe.
--
-- Precedence: cloud_phone_bindings.gpo_app_version (per-binding) overrides the
-- code/env default (now '1.0.5'). Existing rows still hold '1.0.3', so bump them here.
-- NULL rows are intentionally left alone: they fall back to GPO_APP_VERSION / code
-- default (1.0.5), and will be auto-populated with the real versionName on next
-- binding registration/sync (dumpsys package ... versionName).

UPDATE cloud_phone_bindings
   SET gpo_app_version = '1.0.5',
       updated_at      = NOW()
 WHERE gpo_app_version = '1.0.3';

-- Verify afterwards:
--   SELECT gpo_app_version, COUNT(*) FROM cloud_phone_bindings GROUP BY gpo_app_version;
