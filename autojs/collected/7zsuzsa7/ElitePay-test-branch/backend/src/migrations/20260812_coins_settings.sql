-- Coins 内充通道设置(单行)。auto_credit=1 才真上分,否则观测模式(只匹配记日志不动钱)。
-- 页面「商户内充池」上的开关写这里;轮巡器每次读它决定是否真上分。
CREATE TABLE IF NOT EXISTS coins_settings (
  id          TINYINT UNSIGNED NOT NULL PRIMARY KEY DEFAULT 1,
  auto_credit TINYINT NOT NULL DEFAULT 0 COMMENT '1=自动上分(真动钱),0=观测',
  updated_at  DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Coins 内充通道设置';

INSERT INTO coins_settings (id, auto_credit) VALUES (1, 0)
  ON DUPLICATE KEY UPDATE id = id;
