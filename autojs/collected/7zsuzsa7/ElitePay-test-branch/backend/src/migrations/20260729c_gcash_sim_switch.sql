-- 卡多宝切卡命令队列:后端下发"切到第N槽" → agent(STK 多号切换)执行 → 回报 ICCID/是否变化。
CREATE TABLE IF NOT EXISTS gcash_sim_switch (
  id             BIGINT      NOT NULL AUTO_INCREMENT,
  device_code    VARCHAR(64) NOT NULL,
  slot           INT         NOT NULL,          -- 目标卡槽 1..16
  status         ENUM('pending','sent','success','failed') NOT NULL DEFAULT 'pending',
  result_iccid   VARCHAR(32) NULL,              -- 切换后活动卡 ICCID
  result_changed TINYINT     NULL,              -- ICCID 是否真的变了(空槽/同卡=0)
  error          VARCHAR(255) NULL,
  created_at     DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP,
  sent_at        DATETIME    NULL,
  completed_at   DATETIME    NULL,
  PRIMARY KEY (id),
  KEY idx_poll (device_code, status, id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
