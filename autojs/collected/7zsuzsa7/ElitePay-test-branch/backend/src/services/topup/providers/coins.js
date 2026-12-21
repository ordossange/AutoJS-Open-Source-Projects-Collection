'use strict';

/**
 * Coins 内充 Provider —— pool 模式,自动拉入账。
 * 只实现通道专属三件事:拉入账 / 匹配 / (幂等键由 match 返回的 txId 承载)。
 * 池分配、记账、上分、回调全在 topupEngine 通用主干。
 */

const coinsWeb = require('../../coinsWeb.service');

const AMOUNT_EPSILON = 0.01;            // 金额匹配容差(元)
const MATCH_GRACE_MS = 15 * 60 * 1000; // 入账可早于建单时刻的宽限(抵消时钟/时区偏差)
const RECEIVED_DAYS = 2;
const RECEIVED_PAGES = 2;

module.exports = {
  channel: 'COINS',
  mode: 'pool',
  autoPoll: true,
  configured: () => coinsWeb.configured(),

  // 拉某 coins 账号最近入账,归一成 Incoming{txId,amount,time}
  async fetchIncoming(accountRef) {
    const list = await coinsWeb.received(accountRef, RECEIVED_DAYS, RECEIVED_PAGES);
    if (!Array.isArray(list)) return [];
    return list
      .map((tx) => ({ txId: tx.txId, amount: Number(tx.amount), time: tx.time, raw: tx }))
      .filter((x) => x.txId);
  },

  // 金额 ±容差 + 入账不早于建单时刻(留宽限);used 去重同轮已占用的 tx
  match(order, list, used) {
    const want = Number(order.amount);
    const fromMs = order.created_at ? new Date(order.created_at).getTime() : 0;
    return (
      list.find((tx) => {
        if (!tx || !tx.txId || used.has(tx.txId)) return false;
        if (Math.abs(Number(tx.amount) - want) > AMOUNT_EPSILON) return false;
        const txMs = tx.time ? new Date(tx.time).getTime() : 0;
        return txMs >= fromMs - MATCH_GRACE_MS;
      }) || null
    );
  },
};
