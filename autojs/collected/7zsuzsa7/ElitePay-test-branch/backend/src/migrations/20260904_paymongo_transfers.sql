-- PayMongo 出款记录(PayMongo Wallet → GCash/银行,InstaPay/PESONet)。
-- 用途:跟 Coins 转账一样,把资金打到本站 GCash 号(短信池),GCash 再用于 GPO 内充。
-- 每笔出款本地留痕:我方 reference_number(幂等键)+ PayMongo transfer_id + 状态;
-- 状态由 webhook(callback_url)推动 + 轮询兜底,最终以 GET /v2/transfers/{id} 为准。
-- 幂等/可重跑:CREATE TABLE IF NOT EXISTS。

CREATE TABLE IF NOT EXISTS paymongo_transfers (
  id                        BIGINT UNSIGNED NOT NULL AUTO_INCREMENT PRIMARY KEY,
  reference_number          VARCHAR(40)   NOT NULL COMMENT '我方单号(=PayMongo reference_number / Idempotency-Key)',
  transfer_id               VARCHAR(64)   NULL COMMENT 'PayMongo tr_xxx',
  batch_transfer_id         VARCHAR(64)   NULL COMMENT 'PayMongo batch_tr_xxx',
  wallet_id                 VARCHAR(64)   NULL COMMENT '出款钱包 wallet_xxx',
  provider                  VARCHAR(16)   NOT NULL DEFAULT 'instapay' COMMENT 'instapay|pesonet|paymongo',
  amount                    DECIMAL(14,2) NOT NULL COMMENT '打款金额(₱,不含手续费)',
  fee                       DECIMAL(14,2) NULL COMMENT 'PayMongo 收取的手续费(₱)',
  currency                  VARCHAR(8)    NOT NULL DEFAULT 'PHP',
  dest_type                 VARCHAR(16)   NOT NULL DEFAULT 'external' COMMENT 'onsite=本站GCash号(短信池) | external=外部账号',
  dest_number               VARCHAR(64)   NOT NULL COMMENT '收款账号(GCash 手机号/银行账号)',
  dest_name                 VARCHAR(128)  NOT NULL COMMENT '收款人姓名',
  dest_bic                  VARCHAR(16)   NOT NULL COMMENT '收款机构 BIC(GCash=GXCHPHM2XXX)',
  dest_bank_name            VARCHAR(128)  NULL,
  gcash_sim_number          VARCHAR(32)   NULL COMMENT '本站 GCash 号(gcash_sms_numbers.sim_number),外部账号为 NULL',
  status                    VARCHAR(16)   NOT NULL DEFAULT 'created'
                              COMMENT 'created=已落库未确认提交 | pending=PayMongo 处理中 | succeeded | failed | error=提交失败/未确认',
  provider_reference_number VARCHAR(64)   NULL COMMENT '清算网络流水号(对账用)',
  error_code                VARCHAR(64)   NULL,
  error_detail              VARCHAR(512)  NULL,
  description               VARCHAR(255)  NULL,
  operator                  VARCHAR(64)   NULL COMMENT '发起的后台账号',
  raw_response              TEXT          NULL COMMENT '最近一次 PayMongo 返回(JSON)',
  submitted_at              DATETIME      NULL,
  callback_at               DATETIME      NULL COMMENT '最近一次收到 webhook',
  synced_at                 DATETIME      NULL COMMENT '最近一次主动查询',
  completed_at              DATETIME      NULL,
  created_at                DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at                DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  UNIQUE KEY uq_reference (reference_number),
  UNIQUE KEY uq_transfer (transfer_id),
  KEY idx_status (status),
  KEY idx_dest (dest_number),
  KEY idx_sim (gcash_sim_number),
  KEY idx_created (created_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='PayMongo 出款记录';
