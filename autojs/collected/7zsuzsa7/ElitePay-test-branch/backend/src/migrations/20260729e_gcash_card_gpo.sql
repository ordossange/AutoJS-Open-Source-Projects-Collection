-- 一张 GCash 卡 ↔ 多个 GPO 账号(多对多绑定) + 手动充值任务队列。
-- 原 gcash_sms_numbers.gpo_account_id 保留作"默认账号"(CASHOUT 自动记账用单一默认);
-- 多绑定放这张表，手动充值时从中选目标账号。

CREATE TABLE IF NOT EXISTS gcash_card_gpo (
  id             BIGINT      NOT NULL AUTO_INCREMENT,
  iccid          VARCHAR(32) NOT NULL,           -- GCash 卡
  gpo_account_id INT UNSIGNED NOT NULL,          -- 绑定的 GPO 账号
  created_at     DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (id),
  UNIQUE KEY uq_card_gpo (iccid, gpo_account_id),
  KEY idx_iccid (iccid)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 手动充值任务:该 GCash 卡给某个 GPO 账号充值 X。第一步只下单排队；
-- 第二步接 GCash Pera Outlet 自动化真正划钱后回报 executed/failed。
CREATE TABLE IF NOT EXISTS gcash_topup_task (
  id             BIGINT      NOT NULL AUTO_INCREMENT,
  iccid          VARCHAR(32) NOT NULL,           -- 出款的 GCash 卡
  sim_number     VARCHAR(32) NULL,
  device_code    VARCHAR(64) NULL,               -- 持卡的设备
  gpo_account_id INT UNSIGNED NOT NULL,          -- 充值目标 GPO 账号
  amount         DECIMAL(14,2) NOT NULL,
  status         ENUM('pending','sent','executing','success','failed') NOT NULL DEFAULT 'pending',
  ref_no         VARCHAR(64) NULL,               -- GCash 交易参考号(自动化回报)
  error          VARCHAR(255) NULL,
  created_by     VARCHAR(64) NULL,               -- 下单操作员(可选)
  created_at     DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP,
  sent_at        DATETIME    NULL,
  completed_at   DATETIME    NULL,
  PRIMARY KEY (id),
  KEY idx_poll (device_code, status, id),
  KEY idx_iccid (iccid, status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
