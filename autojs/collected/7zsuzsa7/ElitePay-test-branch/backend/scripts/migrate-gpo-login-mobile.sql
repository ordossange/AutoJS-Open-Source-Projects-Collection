-- Cache GPO account phone number fetched from GPO Management
ALTER TABLE cloud_phone_bindings
  ADD COLUMN gpo_login_mobile VARCHAR(50) DEFAULT NULL AFTER gpo_code;
