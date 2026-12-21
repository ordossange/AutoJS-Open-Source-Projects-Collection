-- COINS_BIZ 返工(PR #54 review):异常持久化、官方状态留痕、跨进程速率预算。
-- 可重复执行:CREATE TABLE IF NOT EXISTS / ADD COLUMN(runner 跳过 1050/1060/1061)。

-- ── 1. 内充异常/待复核(不复用 gateway_recon_diff:那是对账差异,语义不同)──────
-- 证据对不上、观测模式下的官方成功、晚到的成功,都落这里:后台可见、可解决、可去重。
-- 唯一键 (topup_id, issue_type) = 同一单同一类问题只有一行,轮询重复发现只累加计数,
-- 不会每轮建新行、也不会反复轰炸 Telegram(只有首次插入才告警)。
CREATE TABLE IF NOT EXISTS gateway_topup_issues (
  id            BIGINT UNSIGNED NOT NULL AUTO_INCREMENT PRIMARY KEY,
  topup_id      BIGINT UNSIGNED NOT NULL,
  topup_no      VARCHAR(64)  NOT NULL,
  channel       VARCHAR(16)  NOT NULL,
  issue_type    VARCHAR(32)  NOT NULL COMMENT 'evidence_mismatch / late_success / observed_success',
  detail        VARCHAR(1000) NULL COMMENT '只放单号/字段名/打码信息,不放密钥签名与完整 payload',
  status        ENUM('open','resolved') NOT NULL DEFAULT 'open',
  occurrences   INT UNSIGNED NOT NULL DEFAULT 1,
  first_seen_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  last_seen_at  DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  resolved_at   DATETIME NULL,
  resolved_by   BIGINT UNSIGNED NULL,
  resolve_note  VARCHAR(500) NULL,
  UNIQUE KEY uq_topup_issue (topup_id, issue_type),
  KEY idx_open (status, channel, last_seen_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='内充异常/待人工复核';

-- ── 2. 主表:官方状态留痕 + 下次该查的时间(退避与公平轮询共用一个机制)────────
ALTER TABLE gateway_merchant_topups
  ADD COLUMN channel_status VARCHAR(24) NULL COMMENT '通道侧最近一次查到的状态(官方原值)' AFTER channel_polled_at;
ALTER TABLE gateway_merchant_topups
  ADD COLUMN channel_completed_at DATETIME NULL COMMENT '通道侧终态时刻(官方 completedAt)' AFTER channel_status;
ALTER TABLE gateway_merchant_topups
  ADD COLUMN channel_check_note VARCHAR(500) NULL COMMENT '最近一次证据校验结果(通过/哪几项不符)' AFTER channel_completed_at;
ALTER TABLE gateway_merchant_topups
  ADD COLUMN channel_next_check_at DATETIME NULL COMMENT '下次允许向通道查状态的时刻(退避+去抖)' AFTER channel_check_note;
ALTER TABLE gateway_merchant_topups
  ADD KEY idx_channel_next_check (channel, status, channel_next_check_at);

-- ── 3. 跨进程速率预算(API 与 worker 是两个进程,进程内计数不算全局)──────────
-- 每分钟一个滑动窗口;paused_until 用于收到官方 429/418 后的退避与暂停。
CREATE TABLE IF NOT EXISTS gateway_api_rate_budget (
  bucket            VARCHAR(32) NOT NULL PRIMARY KEY COMMENT '预算桶名,如 coins_biz',
  window_started_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  used              INT UNSIGNED NOT NULL DEFAULT 0,
  paused_until      DATETIME NULL COMMENT '非空且未到点 = 暂停一切主动调用(429 退避 / 418 封禁)',
  pause_reason      VARCHAR(200) NULL,
  updated_at        DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='上游 API 速率预算(跨进程)';

INSERT INTO gateway_api_rate_budget (bucket, window_started_at, used) VALUES ('coins_biz', NOW(), 0)
  ON DUPLICATE KEY UPDATE bucket=bucket;
