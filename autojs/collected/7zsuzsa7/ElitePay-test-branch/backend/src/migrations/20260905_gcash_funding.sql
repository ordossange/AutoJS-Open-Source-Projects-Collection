-- GCash 号补款申请:从「GCash内充」某个号发起,选金额 + 渠道,由渠道(PayMongo;Coins Business API 预留)打款到该号。
-- 与渠道自身的出款记录(paymongo_transfers)分开建模:这张表回答"哪个号、谁、什么时候、走哪个渠道、到没到",
-- 渠道表回答"渠道侧的单号/手续费/错误"。channel_ref_id 指向渠道表主键,状态由渠道表同步过来。
-- 幂等/可重跑:CREATE TABLE IF NOT EXISTS。

CREATE TABLE IF NOT EXISTS gcash_funding_requests (
  id                BIGINT UNSIGNED NOT NULL AUTO_INCREMENT PRIMARY KEY,
  request_no        VARCHAR(40)   NOT NULL COMMENT '补款单号 GF...',
  sim_number        VARCHAR(32)   NOT NULL COMMENT '目标 GCash 号(gcash_sms_numbers.sim_number)',
  dest_number       VARCHAR(20)   NOT NULL COMMENT '规整后的收款手机号 09XXXXXXXXX',
  dest_name         VARCHAR(128)  NOT NULL COMMENT '收款人姓名(GCash 实名)',
  amount            DECIMAL(14,2) NOT NULL,
  channel           VARCHAR(16)   NOT NULL COMMENT 'PAYMONGO | COINS(预留)',
  channel_ref_id    BIGINT UNSIGNED NULL COMMENT '渠道记录主键(PAYMONGO → paymongo_transfers.id)',
  channel_order_id  VARCHAR(64)   NULL COMMENT '渠道侧单号(tr_xxx / Coins orderId)',
  status            VARCHAR(16)   NOT NULL DEFAULT 'created' COMMENT 'created|pending|succeeded|failed|error',
  fee               DECIMAL(14,2) NULL,
  error_detail      VARCHAR(512)  NULL,
  requested_by      VARCHAR(64)   NULL COMMENT '发起的后台账号',
  approved_by       VARCHAR(64)   NULL COMMENT '预留:审批人(当前直接出款,为空)',
  note              VARCHAR(255)  NULL,
  completed_at      DATETIME      NULL,
  created_at        DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at        DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  UNIQUE KEY uq_request_no (request_no),
  KEY idx_sim (sim_number, id),
  KEY idx_status (status),
  KEY idx_channel_ref (channel, channel_ref_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='GCash 号补款申请';
