'use strict';

/**
 * PayMongo 内充 Provider —— pool 模式(池里只有一个账号:PayMongo 钱包),自动拉入账。
 *
 * 商户把钱 InstaPay/PESONet 转到我们的 PayMongo 钱包账号(收款机构选 PayMongo),
 * 这里拉钱包的入账流水(inward transfer),按「金额 + 建单时间」匹配内充单;
 * 池分配、记账、上分、回调全在 topupEngine 通用主干。同一笔入账全局只上分一次(channel_tx_id 唯一)。
 *
 * 入账流水来源:GET /v2/transfers/?direction=inward;接口若忽略该参数则退回全量再按
 * "收款账号 = 我们的钱包账号 且 状态 succeeded" 过滤。上线先观测模式跑几天再开自动上分。
 */

const pm = require('../../paymongo.service');

const AMOUNT_EPSILON = 0.01;
const MATCH_GRACE_MS = 15 * 60 * 1000;
const FETCH_LIMIT = 100;

let _wallet = { at: 0, w: null };
async function wallet() {
  if (_wallet.w && Date.now() - _wallet.at < 60_000) return _wallet.w;
  _wallet = { at: Date.now(), w: await pm.defaultWallet() };
  return _wallet.w;
}

function toMs(v) {
  if (v == null || v === '') return 0;
  if (typeof v === 'number') return v < 1e12 ? v * 1000 : v;
  const n = Number(v);
  if (Number.isFinite(n)) return n < 1e12 ? n * 1000 : n;
  const d = new Date(v).getTime();
  return Number.isFinite(d) ? d : 0;
}

// 是否为打到我们钱包的入账(排除自己的出款)
function isInward(t, ourNo) {
  const raw = t.raw || {};
  const dir = String(raw.direction || raw.transfer_direction || raw.flow || '').toLowerCase();
  if (dir.includes('inward') || dir.includes('inbound') || dir.includes('credit')) return true;
  if (dir.includes('outward') || dir.includes('outbound') || dir.includes('debit')) return false;
  const dst = t.destination_account?.number || raw.receiver?.bank_account_number;
  const src = t.source_account?.number || raw.sender?.bank_account_number;
  return !!ourNo && dst === ourNo && src !== ourNo;
}

module.exports = {
  channel: 'PAYMONGO',
  mode: 'pool',
  autoPoll: true,
  configured: () => pm.configured(),

  // accountRef = 钱包 id(池里那条账号的 account_ref);拉该钱包最近入账,归一成 Incoming{txId,amount,time}
  async fetchIncoming() {
    const w = await wallet();
    const ourNo = w?.source_account?.number || null;
    let list = [];
    try { list = await pm.listTransfers({ direction: 'inward', limit: FETCH_LIMIT }); } catch { list = []; }
    if (!list.length) { try { list = await pm.listTransfers({ limit: FETCH_LIMIT }); } catch { list = []; } }
    return list
      .filter((t) => t && t.id && t.status === 'succeeded' && Number(t.amount) > 0 && isInward(t, ourNo))
      .map((t) => ({
        txId: t.id,
        amount: Number(t.amount),
        time: toMs(t.created_at) || Date.now(),
        sender: t.source_account?.number || null,
        senderName: t.source_account?.name || null,
        raw: t.raw,
      }));
  },

  // 金额 ±容差 + 入账不早于建单时刻(留宽限);used 去重同轮已占用的 tx
  match(order, list, used) {
    const want = Number(order.amount);
    const fromMs = order.created_at ? new Date(order.created_at).getTime() : 0;
    return (
      list.find((tx) => {
        if (!tx || !tx.txId || used.has(tx.txId)) return false;
        if (Math.abs(Number(tx.amount) - want) > AMOUNT_EPSILON) return false;
        return toMs(tx.time) >= fromMs - MATCH_GRACE_MS;
      }) || null
    );
  },
};
