-- Bump GPO app version reported to the protocol: 1.0.3/1.0.4/1.0.5/1.0.6 -> 1.0.7
-- Reason: real devices are force-updated to 1.0.7. If the server starts
-- enforcing a version check, Pa Cash Out could be rejected by risk control
-- when we still report an older versionName.
--
-- The protocol sends header `appVersion` (versionName only; versionCode is NOT
-- sent), and it is NOT part of the request signature, so this change is safe.
--
-- Precedence: cloud_phone_bindings.gpo_app_version (per-binding) overrides the
-- code/env default (now '1.0.7'). Existing rows still hold older versions, so
-- bump the known-stale values here. NULL rows are intentionally left alone:
-- they fall back to GPO_APP_VERSION / code default (1.0.7), and are
-- auto-populated with the real versionName on next binding registration/sync
-- (installed app list, or `dumpsys package ... versionName`).
-- Any row already at '1.0.7' (or newer) is left untouched.

UPDATE cloud_phone_bindings
   SET gpo_app_version = '1.0.7',
       updated_at      = NOW()
 WHERE gpo_app_version IN ('1.0.3', '1.0.4', '1.0.5', '1.0.6');

-- Verify afterwards:
--   SELECT gpo_app_version, COUNT(*) FROM cloud_phone_bindings GROUP BY gpo_app_version;
