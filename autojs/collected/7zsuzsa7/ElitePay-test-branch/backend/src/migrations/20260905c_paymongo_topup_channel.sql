-- 商户内充新增 PAYMONGO 通道(pool 模式,池里唯一账号 = PayMongo 钱包;商户 InstaPay/PESONet 转入,轮巡入账自动上分)。
-- 默认观测模式(auto_credit=0);钱包账号由后台「商户内充池 → PayMongo → 同步钱包」从 PayMongo 拉取写入 topup_accounts。
INSERT INTO topup_channel_settings (channel, auto_credit) VALUES ('PAYMONGO', 0)
  ON DUPLICATE KEY UPDATE channel = channel;
