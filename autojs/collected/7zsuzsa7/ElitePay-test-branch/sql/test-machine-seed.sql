-- 测试机(T29)的假数据。**只在环境标记为 test 的机器上跑**,由 scripts/test-machine-bootstrap.sh 调用。
--
-- 为什么不是从生产 dump:生产库里是真实商户、真实收款人手机号、真实金额。
-- 这台机器要交给同事随便折腾,把用户数据复制过去就是把泄漏面从"一台生产机"扩大到"一台玩具机"。
--
-- 这里只造**一个 sandbox 商户**。别的业务数据请在后台自己建 —— 手工建一遍也是在测被测的那套流程,
-- 而预置一堆看起来像真的数据,只会让人分不清哪些是自己造的、哪些是别人留下的。
--
-- environment='sandbox' 不是装饰:taskOperations.routes.js 的 router.param('id') 会拒绝
-- 对 sandbox 单执行真实操作,这条是测试机上最后一道"别真的把钱发出去"的闸门。

INSERT INTO `gateway_merchants`
  (`merchant_code`, `merchant_name`, `status`, `environment`,
   `api_key`, `api_secret`, `currency`,
   `notify_url`, `payin_notify_url`, `payout_notify_url`,
   `deposit_enabled`, `payout_enabled`, `remark`)
VALUES
  ('TESTM001', '测试商户(假数据)', 'active', 'sandbox',
   'test_key_not_a_real_credential', 'test_secret_not_a_real_credential', 'PHP',
   -- 回调指向本机黑洞:测试机绝不能往外发回调。指向 127.0.0.1 的话,发出去也只是打到自己,
   -- 而且连不上会在日志里留下明显痕迹 —— 比静默丢弃更容易发现"它其实想发回调"。
   'http://127.0.0.1:9/blackhole', 'http://127.0.0.1:9/blackhole', 'http://127.0.0.1:9/blackhole',
   1, 1, 'seeded by scripts/test-machine-bootstrap.sh — 假数据,勿当真')
ON DUPLICATE KEY UPDATE `merchant_name` = VALUES(`merchant_name`);
