-- P0-③ GPO 上游熔断:协议账号连续超时/未登录达到阈值后,在冷却期内不再被派单器选中。
-- 状态放在库里而不是内存:派单发生在 API 进程(商户递单同步派)和 worker 进程(排队派单器)两边,
-- 且要能扛住重启。
-- 四条都带 IF NOT EXISTS:DDL 在 MySQL/MariaDB 里不回滚,跑到第 3 条挂掉时前两列已经加上、
-- 而这个文件不会被记为已执行 —— 手工用 mysql 客户端重跑就会卡在 Duplicate column。仓库里 45 个迁移已是这个写法。
ALTER TABLE gpo_protocol_accounts ADD COLUMN IF NOT EXISTS breaker_failures INT NOT NULL DEFAULT 0 COMMENT '连续超时/100005 次数,成功即清零';
ALTER TABLE gpo_protocol_accounts ADD COLUMN IF NOT EXISTS breaker_open_until DATETIME NULL COMMENT '熔断到期时间;非空且未到期=不派单';
ALTER TABLE gpo_protocol_accounts ADD COLUMN IF NOT EXISTS breaker_reason VARCHAR(255) NULL COMMENT '最近一次熔断原因';
ALTER TABLE gpo_protocol_accounts ADD KEY IF NOT EXISTS idx_breaker_open_until (breaker_open_until);
