-- Allow admin to disable a device from claiming new tasks
ALTER TABLE gateway_devices
  ADD COLUMN enabled TINYINT(1) NOT NULL DEFAULT 1 AFTER status;
