-- Coins 内充回调:内充单存商户回调地址 + 回调状态(上分成功后 POST 通知商户,失败重试)。
ALTER TABLE gateway_merchant_topups
  ADD COLUMN notify_url VARCHAR(500) NULL COMMENT '商户回调地址(API 建单时传)' AFTER remark;
ALTER TABLE gateway_merchant_topups
  ADD COLUMN callback_status VARCHAR(16) NOT NULL DEFAULT 'none' COMMENT 'none/pending/success/failed';
ALTER TABLE gateway_merchant_topups
  ADD COLUMN callback_attempts INT NOT NULL DEFAULT 0;
ALTER TABLE gateway_merchant_topups
  ADD COLUMN last_callback_at DATETIME NULL;
