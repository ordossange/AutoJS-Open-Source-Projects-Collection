-- Phase 1: GPO Direct API — device params + session cache on cloud_phone_bindings
--
-- gpo_device_id    : 16-hex deviceId from GPO app on GeeLark phone (set once after onboarding)
-- gpo_lat/lng      : GPS coordinates from GeeLark phone (for API header consistency)
-- gpo_app_version  : Installed GPO app version (update when app updates)
-- gpo_session_token: Cached JWT — server-side only, never exposed to frontend
-- gpo_session_at   : When session was established (used to decide if re-login needed)

ALTER TABLE cloud_phone_bindings
  ADD COLUMN IF NOT EXISTS gpo_device_id    VARCHAR(32)  NULL DEFAULT NULL COMMENT 'GPO app deviceId from GeeLark phone'    AFTER gpo_login_mobile,
  ADD COLUMN IF NOT EXISTS gpo_lat          VARCHAR(20)  NULL DEFAULT NULL COMMENT 'GeeLark phone GPS latitude'              AFTER gpo_device_id,
  ADD COLUMN IF NOT EXISTS gpo_lng          VARCHAR(20)  NULL DEFAULT NULL COMMENT 'GeeLark phone GPS longitude'             AFTER gpo_lat,
  ADD COLUMN IF NOT EXISTS gpo_app_version  VARCHAR(20)  NULL DEFAULT NULL COMMENT 'GPO app version installed on phone'      AFTER gpo_lng,
  ADD COLUMN IF NOT EXISTS gpo_session_token TEXT        NULL DEFAULT NULL COMMENT 'Cached JWT — server-side only'           AFTER gpo_app_version,
  ADD COLUMN IF NOT EXISTS gpo_session_at   DATETIME     NULL DEFAULT NULL COMMENT 'When session token was last obtained'    AFTER gpo_session_token;
