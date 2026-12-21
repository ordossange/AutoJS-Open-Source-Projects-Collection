'use strict';
/**
 * 配置/更新 EZPay 渠道商凭证(写入 gateway_provider_credentials,凭证 AES 加密)。
 *
 * 用法(在网关 backend 目录, 生产同机):
 *   node scripts/seed-ezpay-credential.js <私钥文件路径> <回调根域名> [merchant_id]
 * 例:
 *   node scripts/seed-ezpay-credential.js /opt/secrets/ezpay_priv.pem https://gw.yourdomain.com
 *
 * 说明:
 *  - 私钥从文件读,脚本本身不含任何密钥;merchant_id 省略=平台级共享凭证。
 *  - 幂等:同 label 已存在则更新(重新加密),否则新建。
 *  - 非密钥配置(baseUrl/appId/平台公钥/通道映射)已内置为测试环境默认,按需改下方 CONFIG。
 */
require('dotenv').config();
const fs = require('fs');
const pool = require('../src/config/db');
const vault = require('../src/services/gateway/credentialVault.service');

// ── 按需修改(测试环境默认) ─────────────────────────────────────────────
const CONFIG = {
  label:   'EZPay (dev)',
  baseUrl: 'https://api-dev.ezpaytechs.com',
  appId:   '2071477294d9492888fe01a639caac9d',
  // 平台公钥(EZPay 用于回调验签,由 EZPay 提供)
  platformPublicKey: 'MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAgSocCWMuxxROafzA4pdELi3ydNl0xmyRcv5JSWrqxhFoz/YeAfeA7Vm/ock/Cv9NM1hGEP5Rq3pwHq8lc92do6i7jD+OC71tylHDj3Po3EE0/KK2PSxt5HIe/EKeVEJUjK/l9gYbLYUc8BQu7A8xcAyzr++tZbTzQ1bDuSE4HzKLLN9N2YaOimvVh2LPAlodBsn7EjGcwmLw61yeXsnKryv6b86xKJirAtfEpZXM3HcwdAEPavNRl1yHYvHWppvkRAVqRuk16e6Fxi4iGpiGiRpTPBOiqyILhyxN6d75pP7mz0Q+pxedIpUwVD64ynTvL/9YVFI8QNAMnTkza93QdwIDAQAB',
  countryCode: 'PH',
  currency:    'PHP',
  // 代收通道映射(实测:GCash 走 QRPH 动态码可扫)
  channels: { GCASH:'PH_QRPH_DYNAMIC', MAYA:'PH_PAYMAYA_URL', GRABPAY:'PH_GRABPAY_URL', COINS:'PH_COINS_URL', QRPH:'PH_QRPH_DYNAMIC' },
  channelCode: 'PH_QRPH_DYNAMIC',
};
// ───────────────────────────────────────────────────────────────────────

(async () => {
  const [privPath, callbackBase, merchantIdArg] = process.argv.slice(2);
  if (!privPath || !callbackBase) {
    console.error('用法: node scripts/seed-ezpay-credential.js <私钥文件路径> <回调根域名> [merchant_id]');
    process.exit(1);
  }
  const privateKey = fs.readFileSync(privPath, 'utf8').trim();
  if (!privateKey) { console.error('私钥文件为空:', privPath); process.exit(1); }
  const base = String(callbackBase).replace(/\/+$/, '');
  const merchantId = merchantIdArg ? Number(merchantIdArg) : null;

  const credentials = {
    baseUrl: CONFIG.baseUrl,
    appId: CONFIG.appId,
    privateKey,
    platformPublicKey: CONFIG.platformPublicKey,
    countryCode: CONFIG.countryCode,
    currency: CONFIG.currency,
    channels: CONFIG.channels,
    channelCode: CONFIG.channelCode,
    depositCallbackUrl: `${base}/api/internal/ezpay/deposit-callback`,
    payoutCallbackUrl:  `${base}/api/internal/ezpay/payout-callback`,
    returnUrl: `${base}/`,
  };

  try {
    const [[prov]] = await pool.execute(`SELECT id FROM gateway_payment_providers WHERE code='ezpay' LIMIT 1`);
    if (!prov) { console.error('找不到 ezpay provider,请先跑迁移(启动一次服务)'); process.exit(1); }

    const { enc, iv, tag } = vault.encrypt(credentials);
    const [[exist]] = await pool.execute(
      `SELECT id FROM gateway_provider_credentials WHERE provider_id=? AND label=? AND (merchant_id <=> ?) LIMIT 1`,
      [prov.id, CONFIG.label, merchantId]
    );
    if (exist) {
      await pool.execute(
        `UPDATE gateway_provider_credentials SET credentials_enc=?, enc_iv=?, enc_tag=?, status='active', updated_at=NOW() WHERE id=?`,
        [enc, iv, tag, exist.id]
      );
      console.log(`✅ 已更新 ezpay 凭证 #${exist.id} (label="${CONFIG.label}", merchant_id=${merchantId ?? 'NULL(平台级)'})`);
    } else {
      const [r] = await pool.execute(
        `INSERT INTO gateway_provider_credentials (provider_id, merchant_id, label, credentials_enc, enc_iv, enc_tag, status)
         VALUES (?,?,?,?,?,?, 'active')`,
        [prov.id, merchantId, CONFIG.label, enc, iv, tag]
      );
      console.log(`✅ 已新建 ezpay 凭证 #${r.insertId} (label="${CONFIG.label}", merchant_id=${merchantId ?? 'NULL(平台级)'})`);
    }
    console.log(`   baseUrl=${credentials.baseUrl}  appId=${credentials.appId}`);
    console.log(`   回调: ${credentials.depositCallbackUrl} / ${credentials.payoutCallbackUrl}`);
    console.log('   下一步:EZPay 后台把 Pay out webhook 指向上面的 payout-callback;并给测试户充值后测代付。');
  } catch (e) {
    console.error('❌ 失败:', e.message);
    process.exit(1);
  } finally {
    await pool.end?.().catch(() => {});
  }
  process.exit(0);
})();
