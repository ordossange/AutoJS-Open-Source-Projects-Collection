/**
 * One-time migration: system_settings table and default values.
 * Usage: node backend/scripts/run-system-management-migration.js
 * Safe to run multiple times (CREATE TABLE IF NOT EXISTS + INSERT IGNORE).
 */
require('dotenv').config({ path: require('path').join(__dirname, '../.env') });
const db = require('../src/config/db');

const steps = [
  {
    name: 'Create system_settings table',
    sql: `CREATE TABLE IF NOT EXISTS system_settings (
  id           BIGINT        AUTO_INCREMENT PRIMARY KEY,
  setting_key  VARCHAR(120)  NOT NULL UNIQUE,
  setting_value TEXT          NULL,
  value_type   VARCHAR(30)   NOT NULL DEFAULT 'string',
  group_name   VARCHAR(80)   NULL,
  label        VARCHAR(160)  NULL,
  description  VARCHAR(255)  NULL,
  is_public    TINYINT(1)    NOT NULL DEFAULT 0,
  is_enabled   TINYINT(1)    NOT NULL DEFAULT 1,
  created_at   DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at   DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  KEY idx_group_name (group_name),
  KEY idx_is_enabled (is_enabled)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci`,
  },
  {
    name: 'Seed RECEIVER_SAME_GPO_WINDOW_MINUTES',
    sql: `INSERT IGNORE INTO system_settings (setting_key,setting_value,value_type,group_name,label,description)
          VALUES ('RECEIVER_SAME_GPO_WINDOW_MINUTES','30','number','receiver','Same-GPO Window (minutes)','Same GPO receiver reuse window in minutes')`,
  },
  {
    name: 'Seed RECEIVER_REGION_FALLBACK_ENABLED',
    sql: `INSERT IGNORE INTO system_settings (setting_key,setting_value,value_type,group_name,label,description)
          VALUES ('RECEIVER_REGION_FALLBACK_ENABLED','true','boolean','receiver','Region Fallback Enabled','Allow fallback when same-region receiver is unavailable')`,
  },
  {
    name: 'Seed RECEIVER_HOLD_RELEASE_INTERVAL_SECONDS',
    sql: `INSERT IGNORE INTO system_settings (setting_key,setting_value,value_type,group_name,label,description)
          VALUES ('RECEIVER_HOLD_RELEASE_INTERVAL_SECONDS','60','number','scheduler','Hold Release Interval (seconds)','Release held payout task scheduler interval')`,
  },
  {
    name: 'Seed PAYOUT_TASK_CLAIM_LIMIT',
    sql: `INSERT IGNORE INTO system_settings (setting_key,setting_value,value_type,group_name,label,description)
          VALUES ('PAYOUT_TASK_CLAIM_LIMIT','10','number','payout','Task Claim Limit','Max payout tasks claimed per device request')`,
  },
  {
    name: 'Seed USDT_MONITOR_INTERVAL_MS',
    sql: `INSERT IGNORE INTO system_settings (setting_key,setting_value,value_type,group_name,label,description)
          VALUES ('USDT_MONITOR_INTERVAL_MS','60000','number','usdt','USDT Monitor Interval (ms)','USDT on-chain monitor poll interval in milliseconds')`,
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
