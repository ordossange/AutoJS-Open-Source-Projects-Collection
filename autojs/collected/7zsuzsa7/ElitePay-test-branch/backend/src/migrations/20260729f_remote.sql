-- 远程看屏/点控命令队列。后台下发(截图/点击/滑动)→ agent 无障碍执行 → 回报。
CREATE TABLE IF NOT EXISTS gcash_remote_cmd (
  id           BIGINT      NOT NULL AUTO_INCREMENT,
  device_code  VARCHAR(64) NOT NULL,
  type         ENUM('screenshot','tap','swipe','key','back','home') NOT NULL,
  payload      TEXT        NULL,                -- JSON: {x,y} / {x1,y1,x2,y2,ms} / {key}
  status       ENUM('pending','sent','done','failed') NOT NULL DEFAULT 'pending',
  result       VARCHAR(255) NULL,
  created_at   DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP,
  completed_at DATETIME    NULL,
  PRIMARY KEY (id),
  KEY idx_poll (device_code, status, id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 每台设备的最新截图元信息(图片文件存 uploads/remote/<device_code>.jpg)。
CREATE TABLE IF NOT EXISTS gcash_remote_screen (
  device_code VARCHAR(64) NOT NULL,
  width       INT NULL,
  height      INT NULL,
  updated_at  DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (device_code)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
