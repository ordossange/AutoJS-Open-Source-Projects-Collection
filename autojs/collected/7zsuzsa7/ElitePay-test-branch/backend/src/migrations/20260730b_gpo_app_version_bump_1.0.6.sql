-- Bump GPO app version reported to the protocol: 1.0.5 -> 1.0.6
-- Reason: real devices are force-updated to 1.0.6 (versionCode 57).
-- The protocol sends header `appVersion` (versionName only; versionCode is NOT sent),
-- and it is NOT part of the request signature, so this change is safe.
--
-- 1.0.6 is a display-only client update (adds a "QRPh" transaction-type filter/label
-- in history; QRPh code = decrypt("GGgw")). Protocol/URLs/cert-pins are byte-identical
-- to 1.0.5, so backend integration needs no change beyond the reported version string.
-- There is NO QRPh cash-in flow in 1.0.6 (confirmed on real device); QRPh receiving is
-- gated server-side by GCash per merchant.
--
-- Precedence: cloud_phone_bindings.gpo_app_version (per-binding) overrides the
-- code/env default (now '1.0.6'). Existing rows still hold '1.0.5', so bump them here.
-- NULL rows are intentionally left alone: they fall back to GPO_APP_VERSION / code
-- default (1.0.6), and will be auto-populated with the real versionName on next
-- binding registration/sync (dumpsys package ... versionName).

UPDATE cloud_phone_bindings
   SET gpo_app_version = '1.0.6',
       updated_at      = NOW()
 WHERE gpo_app_version = '1.0.5';

-- Verify afterwards:
--   SELECT gpo_app_version, COUNT(*) FROM cloud_phone_bindings GROUP BY gpo_app_version;
