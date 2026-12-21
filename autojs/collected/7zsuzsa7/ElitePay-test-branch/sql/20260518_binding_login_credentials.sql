-- Add login credentials to cloud_phone_bindings
-- mpin_encrypted: v0.1 stores plaintext; TODO: encrypt with server secret before production
ALTER TABLE cloud_phone_bindings
  ADD COLUMN login_mobile_no VARCHAR(50) NULL AFTER remark,
  ADD COLUMN mpin_encrypted  TEXT        NULL AFTER login_mobile_no;
