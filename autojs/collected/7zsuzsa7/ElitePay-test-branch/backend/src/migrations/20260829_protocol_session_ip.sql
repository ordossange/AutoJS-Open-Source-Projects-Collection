-- Snapshot the exit IP an account is currently logged in from.
--
-- Login-time checkout (proxyResolver.checkoutProxyForLogin) reads this to
-- guarantee two *logged-in* accounts never share an exit IP: it probes the
-- candidate's exit IP and, if it matches any other account whose
-- gpo_session_at IS NOT NULL, rotates/re-leases before authenticating.
--
-- Written on a successful login, read only while gpo_session_at IS NOT NULL, so
-- a stale value left on a logged-out account is inert (the dedup query gates on
-- gpo_session_at). Runner skips error 1060 if the column already exists.
ALTER TABLE gpo_protocol_accounts
  ADD COLUMN gpo_session_ip VARCHAR(64) NULL AFTER gpo_session_at;
