-- 2026-09-07
-- 上游(GPO)整体不可用的取证与去重告警。
--
-- 2026-09-07 21:07~21:30,GPO 的 /vj-member/rfd/init/detection 持续返回
-- 100105 "Services are temporarily unavailable. Please try again later"。
-- 8 个账号、8 个不同出口 IP 同时中招 —— 是 GPO 自己不可用,不是我们某个 IP 被封。
-- 而 42 分钟里系统零告警,是人看到红框才发现的。
--
-- failures 是滑动窗口(判"是不是全局故障"要看**几个不同账号**中招);
-- incidents 是去重载体(一次故障一条告警,不是每个账号一条、更不是每次失败一条)。

CREATE TABLE IF NOT EXISTS gpo_upstream_failures (
  id          BIGINT UNSIGNED NOT NULL AUTO_INCREMENT PRIMARY KEY,
  account_id  BIGINT UNSIGNED NULL,
  task_id     BIGINT       NULL,
  exit_ip     VARCHAR(64)  NULL COMMENT '实际生效的代理出口,用来证明"不是某个 IP 被封"',
  gpo_code    VARCHAR(16)  NULL,
  detail      VARCHAR(255) NULL,
  created_at  DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
  KEY idx_created (created_at),
  KEY idx_account_created (account_id, created_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='GPO 上游不可用的单次失败(滑动窗口判据)';

CREATE TABLE IF NOT EXISTS gpo_upstream_incidents (
  id                   BIGINT UNSIGNED NOT NULL AUTO_INCREMENT PRIMARY KEY,
  started_at           DATETIME NOT NULL COMMENT '窗口内最早一次失败的时间',
  detected_at          DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '判定为全局故障的时间',
  last_failure_at      DATETIME NULL,
  account_count        INT UNSIGNED NOT NULL DEFAULT 0,
  exit_ip_count        INT UNSIGNED NOT NULL DEFAULT 0,
  task_count           INT UNSIGNED NOT NULL DEFAULT 0,
  alerted_at           DATETIME NULL COMMENT '发过开始告警的时刻 —— 去重就靠它',
  recovered_at         DATETIME NULL,
  recovered_alerted_at DATETIME NULL,
  KEY idx_open (recovered_at, detected_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='GPO 上游整体故障事件(一次故障一条,用于告警去重)';
