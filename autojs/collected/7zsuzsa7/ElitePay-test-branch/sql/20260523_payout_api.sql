-- Merchant Payout API support
-- Adds notify_url + callback tracking columns to gateway_payout_tasks,
-- and creates the gateway_payout_callbacks log table.

ALTER TABLE gateway_payout_tasks
  ADD COLUMN notify_url          VARCHAR(512) NULL          AFTER merchant_order_no,
  ADD COLUMN callback_status     ENUM('none','pending','success','failed') NOT NULL DEFAULT 'none' AFTER result_message,
  ADD COLUMN callback_attempts   TINYINT UNSIGNED NOT NULL DEFAULT 0 AFTER callback_status,
  ADD COLUMN last_callback_at    DATETIME NULL AFTER callback_attempts;

ALTER TABLE gateway_payout_tasks
  ADD INDEX idx_callback_status (callback_status, finished_at);

CREATE TABLE IF NOT EXISTS gateway_payout_callbacks (
  id              BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
  task_id         BIGINT UNSIGNED NOT NULL,
  task_no         VARCHAR(64)     NOT NULL,
  notify_url      VARCHAR(512)    NOT NULL,
  payload_json    JSON            NULL,
  response_status SMALLINT        NULL,
  response_body   TEXT            NULL,
  success         TINYINT(1)      NOT NULL DEFAULT 0,
  error_message   VARCHAR(500)    NULL,
  created_at      DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP,
  INDEX idx_task_id (task_id),
  CONSTRAINT fk_payout_cb_task
    FOREIGN KEY (task_id) REFERENCES gateway_payout_tasks(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
