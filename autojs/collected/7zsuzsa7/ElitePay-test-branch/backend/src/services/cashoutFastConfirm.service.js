'use strict';

/**
 * Pa-Cash Out 提交后的「热会话快速查收」。
 *
 * 痛点:GCASHOUT 的确认依赖登录态抓单——提交超时的单没有 order_no,只能靠订单列表
 * 回填;而周期同步(60s)赶上会话失效/重登失败(OTP)就彻底卡住,要人工登录抓单。
 * 但提交那一刻我们的会话必然是活的(刚用它下了单)。所以提交后立刻用同一会话短周期
 * 轮询:有 order_no 走 getOrderStatus,没有就抓 type=6 订单列表;upsertOrders 落库后
 * 由既有链路完成 手动单确认 + 严格闸门入账。
 *
 * 原则:绝不主动登录(会话过期就停,交周期同步/人工),轮到终态或超时即停。
 */

const pool = require('../config/db');
const gpo = require('../providers/gpo/gpo-api.provider');
const { resolveProxyForMobile } = require('../utils/proxyResolver');
const { upsertOrders } = require('./gpoAccountOrders.service');

// CASHOUT 请求短信的 OTP 有效期就是 5 分钟 —— 窗口内没确认就不会再有结果了,
// 之后交周期同步兜底(压哨回复导致的延迟完成也能被它用同一热会话确认)。
const FAST_MINUTES = Number(process.env.CASHOUT_FAST_CONFIRM_MINUTES || 5);
const FAST_INTERVAL_MS = Number(process.env.CASHOUT_FAST_CONFIRM_INTERVAL_MS || 20_000);
const SESSION_TTL_MIN = 110;   // 与 autoFetch/walletHistorySync 同口径:只复用还活着的会话

const _active = new Set();     // transferId 去重,防重复轮询

function isSessionExpired(err) {
  return Number(err?.body?.code ?? err?.gpoCode) === 100005 || /not logged in/i.test(err?.message || '');
}

/**
 * 启动一笔手动单的快速查收轮询(幂等:同单只跑一个)。
 * @param {number} accountId 协议账号 id
 * @param {number|null} transferId gpo_manual_transfers.id
 */
function startFastConfirm(accountId, transferId) {
  accountId = Number(accountId); transferId = Number(transferId);
  if (!accountId || !transferId || _active.has(transferId)) return;
  _active.add(transferId);
  const deadline = Date.now() + FAST_MINUTES * 60 * 1000;
  console.log(`[fastConfirm] transfer#${transferId} account#${accountId} 热会话快速查收启动(${FAST_MINUTES}min/每${Math.round(FAST_INTERVAL_MS / 1000)}s)`);

  const stop = (why) => {
    _active.delete(transferId);
    console.log(`[fastConfirm] transfer#${transferId} 停止:${why}`);
  };

  const tick = async () => {
    try {
      const [[t]] = await pool.execute(
        `SELECT id, status, order_no FROM gpo_manual_transfers WHERE id=? LIMIT 1`, [transferId]
      );
      if (!t) return stop('单不存在');
      if (String(t.status).toLowerCase() !== 'processing') return stop(`已终态 ${t.status}`);

      const [[acc]] = await pool.execute(
        `SELECT id, mobile_no, gpo_session_token FROM gpo_protocol_accounts
          WHERE id=? AND status='active' AND gpo_session_token IS NOT NULL
            AND gpo_session_at IS NOT NULL
            AND gpo_session_at > DATE_SUB(NOW(), INTERVAL ${SESSION_TTL_MIN} MINUTE)`,
        [accountId]
      );
      if (!acc) return stop('会话不可用,交周期同步/人工');

      let proxy = null;
      try { proxy = await resolveProxyForMobile(acc.mobile_no); } catch (_) {}
      const opts = { proxyUrl: proxy?.url || null };

      if (t.order_no) {
        const detail = await gpo.getOrderStatus(acc.gpo_session_token, t.order_no, opts);
        if (detail && typeof detail === 'object') await upsertOrders(accountId, [detail]);
      } else {
        // 无单号:抓 Pa-Cash Out 列表,靠 upsertOrders 的收款号+金额回填匹配补单号/状态
        const data = await gpo.getOrders(acc.gpo_session_token,
          { condition: '', current: '1', size: '20', timeSlot: '1', startTime: '', endTime: '', type: '6' }, opts);
        await upsertOrders(accountId, data);
      }
    } catch (err) {
      if (isSessionExpired(err)) return stop('会话已过期,交周期同步/人工');
      console.warn(`[fastConfirm] transfer#${transferId} 轮询失败(继续): ${err.message}`);
    }
    if (Date.now() < deadline) setTimeout(tick, FAST_INTERVAL_MS);
    else stop('超时未确认,交周期同步');
  };

  setTimeout(tick, FAST_INTERVAL_MS);
}

module.exports = { startFastConfirm };
