-- worker 心跳:api 进程的 /api/health 据此判断"作业进程还活着吗"。
-- 为什么:#16 之后 worker 是独立进程、不监听端口,api 的 health 报的是**它自己那个进程**的 jobsState。
-- 于是 worker 崩溃循环 → 代付全线停摆 → health 依然 200、jobs_ok=true,观察期和外部巡检全绿。
-- 拆分前这条是被 JOBS_FAIL_FAST 连坐覆盖的(作业挂 → 进程退出 → 健康检查连不上),拆分把连坐去掉的同时
-- 也把"可发现"一起去掉了。
-- 两台共用同一个库,所以按 host 建行:两台同时有新鲜心跳 = 脑裂,当场暴露。
CREATE TABLE IF NOT EXISTS gateway_worker_heartbeats (
  host       VARCHAR(120) NOT NULL PRIMARY KEY,
  role       VARCHAR(20)  NOT NULL,
  pid        INT UNSIGNED NOT NULL,
  jobs_ok    TINYINT(1)   NOT NULL DEFAULT 1,
  beat_at    DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
  started_at DATETIME     NULL,
  KEY idx_beat_at (beat_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
