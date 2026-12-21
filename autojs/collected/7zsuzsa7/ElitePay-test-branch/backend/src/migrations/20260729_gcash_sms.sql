-- GCash 短信自动回复(独立模块)
-- 云手机收到 GCash 短信 → 解析余额并更新号码 → 收到"充值GPO"短信则解析并自动回复。
-- 解析正则/回复模板存 gcash_sms_settings，页面可改，无需改代码。

-- 号码列表(页面主表：一行一张卡)。基础结构(sim_number 为键)；
-- 升级到 ICCID 认卡见迁移 20260729d(已部署库与全新库都经它转成新结构，保持一致)。
CREATE TABLE IF NOT EXISTS gcash_sms_numbers (
  sim_number      VARCHAR(32)  NOT NULL,          -- 我方 GCash 号(SIM 号)
  device_code     VARCHAR(64)  NULL,              -- 所在设备(关联 gateway_devices.device_code)
  device_name     VARCHAR(128) NULL,
  slot            VARCHAR(8)   NULL,
  gpo_account_id  INT UNSIGNED NULL,              -- 绑定的 GPO 账号(gpo_protocol_accounts.id)
  current_balance DECIMAL(14,2) NULL,             -- 当前 GCash 余额(可手动填/编辑，余额短信到来时自动更新)
  balance_manual  TINYINT      NOT NULL DEFAULT 0, -- 最近一次余额是否人工设置(仅标识)
  balance_at      DATETIME     NULL,              -- 余额更新时间
  balance_sms_id  BIGINT       NULL,              -- 余额来源短信 id(人工设置时为 NULL)
  last_sms_at     DATETIME     NULL,              -- 最后收到任意短信的时间
  today_count     INT          NOT NULL DEFAULT 0,
  pending_count   INT          NOT NULL DEFAULT 0, -- 待回复条数
  created_at      DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at      DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (sim_number),
  KEY idx_device (device_code)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 收件箱(收到的短信 + 解析结果 + 回复状态)
CREATE TABLE IF NOT EXISTS gcash_sms_inbox (
  id             BIGINT       NOT NULL AUTO_INCREMENT,
  device_code    VARCHAR(64)  NULL,
  device_name    VARCHAR(128) NULL,
  sim_number     VARCHAR(32)  NULL,               -- 收在哪张卡(基础;iccid 由 20260729d 加)
  slot           VARCHAR(8)   NULL,
  from_number    VARCHAR(64)  NULL,               -- 发件人
  content        TEXT         NULL,
  received_at    DATETIME     NULL,               -- 手机侧接收时间
  sms_id         VARCHAR(64)  NULL,               -- 手机侧短信 id(去重用)
  msg_type       ENUM('balance','topup','other') NOT NULL DEFAULT 'other',
  parsed_balance DECIMAL(14,2) NULL,              -- 余额短信解析出的余额
  parsed_amount  DECIMAL(14,2) NULL,              -- 充值短信解析出的金额
  parsed_ref     VARCHAR(64)  NULL,               -- 充值短信解析出的订单/参考号
  reply_status   ENUM('none','pending','replied','failed') NOT NULL DEFAULT 'none',
  reply_to       VARCHAR(64)  NULL,               -- 回复给谁
  reply_content  TEXT         NULL,
  replied_at     DATETIME     NULL,
  error          VARCHAR(255) NULL,
  gpo_credited   TINYINT      NOT NULL DEFAULT 0, -- 是否已给绑定的 GPO 账号记账(防重复)
  gpo_credit_amount DECIMAL(14,2) NULL,           -- 实际记入 GPO 的金额
  created_at     DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (id),
  UNIQUE KEY uq_sms (device_code, sms_id),        -- 同设备同短信只入一次(幂等)
  KEY idx_sim (sim_number, received_at),
  KEY idx_type (msg_type, reply_status),
  KEY idx_created (created_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 发件箱(待发的回复 = 给 agent 拉取的命令 + 审计)
CREATE TABLE IF NOT EXISTS gcash_sms_outbox (
  id           BIGINT      NOT NULL AUTO_INCREMENT,
  inbox_id     BIGINT      NULL,                  -- 回复哪条入站短信
  device_code  VARCHAR(64) NULL,                  -- 用哪台设备发(收到原短信的那台)
  sim_number   VARCHAR(32) NULL,
  to_number    VARCHAR(64) NOT NULL,
  content      TEXT        NOT NULL,
  status       ENUM('pending','sending','sent','failed') NOT NULL DEFAULT 'pending',
  error        VARCHAR(255) NULL,
  created_at   DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP,
  sent_at      DATETIME    NULL,
  PRIMARY KEY (id),
  KEY idx_poll (device_code, status, id),
  KEY idx_inbox (inbox_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 配置(单行 id=1)：解析正则 + 回复模板 + 自动回复开关。样例来了改这里即可。
CREATE TABLE IF NOT EXISTS gcash_sms_settings (
  id                 TINYINT     NOT NULL DEFAULT 1,
  auto_reply_enabled TINYINT     NOT NULL DEFAULT 0,   -- 总开关：默认关(只解析+标待回复，不真发)
  balance_sender     VARCHAR(64) NULL,                 -- 余额短信发件人过滤(如 GCash)，空=不限
  balance_regex      VARCHAR(255) NULL,                -- 余额短信正则；命名组 (?<balance>...) 或组1=余额
  topup_sender       VARCHAR(64) NULL,                 -- 充值请求短信发件人过滤，空=不限
  topup_regex        VARCHAR(255) NULL,                -- 充值请求正则；命名组 (?<amount>)(?<ref>) 可选
  reply_template     TEXT         NULL,                -- 回复模板：{amount}{ref}{from}{to}{balance}{content}
  reply_to           VARCHAR(16) NOT NULL DEFAULT 'sender', -- sender=回发件人 / 或固定号码
  cooldown_sec       INT         NOT NULL DEFAULT 60,  -- 同发件人回复冷却
  updated_at         DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 种子：按真实 GCash 短信样例预置正则/模板。auto_reply_enabled 默认 0(只解析不真发)。
--   充值请求样例: "...To proceed, reply CASHOUT 382427 within 5 mins. Ref. No 0042708726271."
--   余额样例:     "...Your new wallet balance is P1,008.64. Ref. no 0042708726271"
INSERT INTO gcash_sms_settings
  (id, auto_reply_enabled, balance_regex, topup_regex, reply_template, reply_to, cooldown_sec)
VALUES
  (1, 0,
   'balance is\\s*P?(?<balance>[0-9,]+\\.[0-9]{2})',
   'reply\\s+CASHOUT\\s+(?<code>\\d{6})',
   'CASHOUT {code}',
   'sender', 60)
ON DUPLICATE KEY UPDATE id = id;
