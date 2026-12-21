'use strict';
/**
 * Coins 商务账号(官方 Open API)连通自检。不动钱,只读。
 *
 * 用法(在网关 backend 目录):
 *   node scripts/check-coins-biz.js
 *
 * 依次检查:配置 → 连通(ping)→ 时钟漂移 → 账户余额(签名接口)。
 * 任一步失败都直接告诉你是白名单、时钟还是权限的问题,不用逐个试。
 * 密钥只从 .env 读,全程不打印(key 只打码显示尾 4 位)。
 */
require('dotenv').config();
const coinsBiz = require('../src/services/coinsBiz.service');

const mask = (s) => (s && s.length > 8 ? `${'*'.repeat(6)}${s.slice(-4)}` : s ? '******' : '(空)');

(async () => {
  console.log('base       :', coinsBiz.base());
  console.log('api key    :', mask(process.env.COINS_BIZ_API_KEY || ''));
  console.log('recvWindow :', coinsBiz.recvWindow(), 'ms');
  if (!coinsBiz.configured()) {
    console.error('\n✗ 未配置:.env 里 COINS_BIZ_API_KEY / COINS_BIZ_API_SECRET 都要有值');
    process.exit(1);
  }

  try {
    await coinsBiz.ping();
    console.log('\n✓ 连通    : ping 通');
  } catch (e) {
    console.error('\n✗ 连不上  :', e.message);
    console.error('  → 出网被挡,或 base 地址不对');
    process.exit(1);
  }

  try {
    const drift = await coinsBiz.clockDrift();
    const bad = Math.abs(drift) > coinsBiz.recvWindow() / 2;
    console.log(`${bad ? '⚠' : '✓'} 时钟    : 本机比 Coins 服务器${drift >= 0 ? '快' : '慢'} ${Math.abs(drift)}ms`);
    if (bad) console.log(`  → 已超过 recvWindow(${coinsBiz.recvWindow()}ms)的一半,签名会随机 401,先校时钟(ntp)`);
  } catch (e) {
    console.error('⚠ 时钟    : 取服务器时间失败:', e.message);
  }

  try {
    const balances = await coinsBiz.balances({ all: true });
    const nonZero = balances.filter((b) => b.total > 0);
    console.log('\n✓ 签名+权限: 账户读取成功');
    console.log(`  资产 ${balances.length} 项,有余额的 ${nonZero.length} 项:`);
    for (const b of (nonZero.length ? nonZero : balances.slice(0, 5))) {
      console.log(`    ${String(b.asset).padEnd(8)} 可用 ${b.free}  冻结 ${b.locked}`);
    }
  } catch (e) {
    console.error('\n✗ 账户读取失败:', e.message);
    console.error('  code:', e.code, '| status:', e.status);
    console.error('  → IP 不在白名单 / Read only 不含账户读取(需另建带 Enable Account 的 key)/ 时钟超窗,三者之一');
    if (e.body) console.error('  原始返回:', JSON.stringify(e.body).slice(0, 300));
    process.exit(1);
  }
  process.exit(0);
})();
