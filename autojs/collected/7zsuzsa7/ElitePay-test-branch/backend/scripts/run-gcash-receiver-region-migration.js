/**
 * One-time migration: GCash receiver region & same-GPO window feature.
 * Usage: node backend/scripts/run-gcash-receiver-region-migration.js
 */
require('dotenv').config({ path: require('path').join(__dirname, '../.env') });
const db = require('../src/config/db');

const steps = [
  {
    name: 'Create gateway_receiver_accounts table',
    sql: `CREATE TABLE IF NOT EXISTS gateway_receiver_accounts (
  id                  BIGINT       AUTO_INCREMENT PRIMARY KEY,
  account_no          VARCHAR(50)  NOT NULL,
  account_name        VARCHAR(100) NULL,
  region              VARCHAR(100) NULL,
  status              VARCHAR(20)  NOT NULL DEFAULT 'active',
  last_gpo_code       VARCHAR(100) NULL,
  last_gpo_account_id BIGINT       NULL,
  last_payout_at      DATETIME     NULL,
  last_payout_task_id BIGINT       NULL,
  first_seen_at       DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
  created_at          DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at          DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  UNIQUE KEY uk_account_no (account_no),
  KEY idx_region (region),
  KEY idx_status (status),
  KEY idx_last_gpo_code (last_gpo_code)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci`,
  },
  {
    name: 'Add receiver_region to gateway_payout_tasks',
    sql: `ALTER TABLE gateway_payout_tasks ADD COLUMN IF NOT EXISTS receiver_region VARCHAR(100) NULL AFTER payout_bank_name`,
  },
  {
    name: 'Add preferred_gpo_code to gateway_payout_tasks',
    sql: `ALTER TABLE gateway_payout_tasks ADD COLUMN IF NOT EXISTS preferred_gpo_code VARCHAR(64) NULL AFTER receiver_region`,
  },
  {
    name: 'Add hold_reason to gateway_payout_tasks',
    sql: `ALTER TABLE gateway_payout_tasks ADD COLUMN IF NOT EXISTS hold_reason VARCHAR(80) NULL AFTER preferred_gpo_code`,
  },
  {
    name: 'Add hold_until to gateway_payout_tasks',
    sql: `ALTER TABLE gateway_payout_tasks ADD COLUMN IF NOT EXISTS hold_until DATETIME NULL AFTER hold_reason`,
  },
  {
    name: 'Add idx_hold_until index to gateway_payout_tasks',
    sql: `ALTER TABLE gateway_payout_tasks ADD KEY IF NOT EXISTS idx_hold_until (hold_until)`,
  },
  {
    name: 'Add gpo_region to cloud_phone_bindings',
    sql: `ALTER TABLE cloud_phone_bindings ADD COLUMN IF NOT EXISTS gpo_region VARCHAR(100) NULL AFTER gpo_login_mobile`,
  },
];

(async () => {
  for (const step of steps) {
    try {
      await db.query(step.sql);
      console.log('✓', step.name);
    } catch (e) {
      console.error('✗', step.name, ':', e.message);
      process.exit(1);
    }
  }
  console.log('\nMigration complete.');
  process.exit(0);
})();
