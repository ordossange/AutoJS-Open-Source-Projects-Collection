-- Security hardening migration (2026-05-24)
-- Adds: lock_version, protocol_enabled, account locks, manual fallback queue

-- 1. Optimistic locking + protocol flag on payout tasks
ALTER TABLE gateway_payout_tasks
  ADD COLUMN IF NOT EXISTS lock_version INT NOT NULL DEFAULT 0
    COMMENT 'Optimistic lock — increment on every status transition',
  ADD COLUMN IF NOT EXISTS protocol_enabled TINYINT(1) NOT NULL DEFAULT 0
    COMMENT '1 = handled by dedicated protocol worker, not geelarkWorker';

-- 2. Account locks — one active lock per receiver account at a time
CREATE TABLE IF NOT EXISTS gateway_account_locks (
  id           BIGINT        NOT NULL AUTO_INCREMENT,
  account_ref  VARCHAR(180)  NOT NULL COMMENT 'GCash mobile / receiver account number',
  task_id      BIGINT        NULL,
  lock_type    VARCHAR(40)   NOT NULL DEFAULT 'protocol_processing'
    COMMENT 'protocol_processing | manual_waiting | manual_processing',
  locked_by    VARCHAR(80)   NULL     COMMENT 'actor identifier',
  locked_at    DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP,
  expires_at   DATETIME      NULL     COMMENT 'auto-expire time; NULL = never expires',
  released_at  DATETIME      NULL,
  release_reason VARCHAR(200) NULL,
  PRIMARY KEY (id),
  KEY idx_account_active (account_ref, released_at),
  KEY idx_task_id        (task_id),
  KEY idx_expires_at     (expires_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Exclusive locks per receiver account';

-- 3. Manual fallback queue — structured human review queue
CREATE TABLE IF NOT EXISTS gateway_manual_fallback_queue (
  id                BIGINT       NOT NULL AUTO_INCREMENT,
  task_id           BIGINT       NOT NULL,
  reason            VARCHAR(200) NULL     COMMENT 'why this task needs manual attention',
  assigned_admin_id BIGINT       NULL,
  assigned_at       DATETIME     NULL,
  completed_at      DATETIME     NULL,
  status            ENUM('waiting','processing','done','skipped') NOT NULL DEFAULT 'waiting',
  result_status     VARCHAR(20)  NULL     COMMENT 'success | failed | cancelled',
  result_remark     TEXT         NULL,
  evidence_url      VARCHAR(500) NULL     COMMENT 'screenshot or proof URL',
  created_at        DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at        DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (id),
  UNIQUE KEY uniq_task (task_id),
  KEY idx_status (status),
  KEY idx_assigned (assigned_admin_id, status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Manual fallback processing queue';
