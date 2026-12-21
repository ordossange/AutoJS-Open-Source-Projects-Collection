'use strict';

/**
 * 通道 Provider 注册表。
 * 每个 Provider 只实现通道专属逻辑(拉入账/匹配/固定地址解析),通用主干在 topupEngine。
 * 新增通道:在此注册即可。银行(pool)、USDT(fixed_address)待建。
 */

const coins = require('./coins');
const paymongo = require('./paymongo');

const REGISTRY = {
  COINS: coins,
  PAYMONGO: paymongo,   // pool,池里唯一账号 = PayMongo 钱包,拉钱包入账自动上分
  // BANK: require('./bank'),   // pool,先人工确认(autoPoll=false),后接入账源
  // USDT: require('./usdt'),   // fixed_address,每商户一地址,先人工 hash,后链上自动
};

function get(channel) {
  return REGISTRY[String(channel || '').toUpperCase()] || null;
}
function all() {
  return Object.values(REGISTRY);
}
// 参与自动轮巡的通道:autoPoll=true 且(无 configured 或已就绪)
function autoPollChannels() {
  return all().filter((p) => p.autoPoll && p.fetchIncoming && (!p.configured || p.configured()));
}

module.exports = { get, all, autoPollChannels };
