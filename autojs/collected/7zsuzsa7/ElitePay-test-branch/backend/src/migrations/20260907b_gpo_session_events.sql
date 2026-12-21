-- 2026-09-07
-- 会话事件埋点:每次建立会话 / 每次被 GPO 判 100005 都留一行。
--
-- 为什么:事故当天 1878 次 100005、82 次代理出口 IP 轮换、观测到会话建立后 9–12 秒即失效,
-- 但三者之间的因果**只是推断,没有证据** —— 现有日志既没记发起方,也没记那次调用实际走的
-- 出口 IP。跑一天就能判:100005 是不是总跟在该账号出口 IP 变化之后。
-- token 只存 sha256 前 8 位,永不存明文。

CREATE TABLE IF NOT EXISTS gpo_session_events (
  id             BIGINT UNSIGNED NOT NULL AUTO_INCREMENT PRIMARY KEY,
  account_id     BIGINT UNSIGNED NOT NULL,
  binding_id     BIGINT UNSIGNED NULL,
  event          VARCHAR(24)  NOT NULL COMMENT 'login | rejected',
  exit_ip        VARCHAR(64)  NULL COMMENT '实际生效的代理出口 IP(探测值,不是配置值)',
  session_ip     VARCHAR(64)  NULL COMMENT 'rejected 时:该会话登录时记录的出口 IP,用来和 exit_ip 比对',
  token_fp       VARCHAR(16)  NULL COMMENT 'token 的 sha256 前 8 位',
  source         VARCHAR(64)  NULL COMMENT '发起方:job/路由名',
  detail         VARCHAR(255) NULL,
  created_at     DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
  KEY idx_account_created (account_id, created_at),
  KEY idx_event_created (event, created_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='GPO 会话建立/被拒事件取证';
