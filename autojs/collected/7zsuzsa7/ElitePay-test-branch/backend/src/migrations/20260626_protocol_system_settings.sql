-- Protocol feature flags in system_settings (editable from admin UI).

INSERT IGNORE INTO system_settings (setting_key, setting_value, value_type, group_name, label, description, is_enabled)
VALUES
('PROTOCOL_MODE_ENABLED', 'false', 'boolean', 'protocol', 'Protocol Mode Enabled', 'Enable/disable GPO protocol auto-payout execution', 1),
('PROTOCOL_WORKER_ENABLED', 'false', 'boolean', 'protocol', 'Protocol Worker Enabled', 'Enable/disable the protocol worker that polls and processes pending tasks', 1),
('PROTOCOL_DRY_RUN', 'true', 'boolean', 'protocol', 'Protocol Dry Run', 'When enabled, protocol orders are simulated but not actually submitted to GPO', 1);
