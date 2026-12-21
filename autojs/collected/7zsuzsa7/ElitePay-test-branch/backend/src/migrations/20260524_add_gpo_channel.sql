-- Add 'gpo' to the channel ENUM and change default to 'gpo'
-- Run this if gpo_protocol_accounts was already created without the 'gpo' channel.
ALTER TABLE gpo_protocol_accounts
  MODIFY COLUMN channel ENUM('gcash','maya','gpo') NOT NULL DEFAULT 'gpo';
