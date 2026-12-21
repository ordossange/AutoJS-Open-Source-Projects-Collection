-- Bump GPO app version reported to the protocol: 1.0.6 -> 1.0.7
-- Reason: real devices updated to 1.0.7. appVersion header is versionName only
-- (versionCode is NOT sent) and is NOT part of the request signature, so bumping
-- the reported string is safe.
--
-- Precedence: cloud_phone_bindings.gpo_app_version (per-binding) overrides the
-- code/env default (now '1.0.7'); real devices auto-populate the true versionName
-- on next binding registration/sync (dumpsys package ... versionName). Existing
-- rows still hold '1.0.6', so bump them here. NULL rows are left alone (they fall
-- back to GPO_APP_VERSION / code default 1.0.7).
--
-- NOTE: treated as a display-only version bump like 1.0.5->1.0.6. If 1.0.7 changed
-- the protocol (signature/fields/cert-pins/URLs), that needs a fresh capture — this
-- migration alone would not cover it.

UPDATE cloud_phone_bindings
   SET gpo_app_version = '1.0.7',
       updated_at      = NOW()
 WHERE gpo_app_version = '1.0.6';

-- Verify afterwards:
--   SELECT gpo_app_version, COUNT(*) FROM cloud_phone_bindings GROUP BY gpo_app_version;
