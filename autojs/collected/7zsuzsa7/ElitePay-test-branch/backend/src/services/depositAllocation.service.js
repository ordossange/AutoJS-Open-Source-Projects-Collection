'use strict';

/**
 * GPO 代收 — 协议账号分配。规划见 docs/gpo-deposit-checkout-plan.md §7/§8。
 *
 * pickAccount() 为一笔代收(底层 Pa Cash Out)挑一个协议账号(出款方)。
 *
 * 可用性(availability):以**真实余额**为准,与派单口径一致:
 *   last_real_balance - min_balance >= cashoutAmount
 *   status='active'、channel <> 'maya'、且当前未被占用:
 *     - 无在途派单(gateway_payout_tasks pending/running/submitted/manual)—— 与代付互斥
 *     - 无在途代收尝试(gateway_deposit_attempts allocated/cashout_submitted/waiting_sms/processing)
 *     - 无活跃代收锁(gateway_account_locks deposit_processing)
 *
 * 优先级(history-strong-priority):历史成功账号只要在线+可用+余额够,先于地域回退使用;
 * 不可用时才回退,并记录 fallbackReason 与命中的 policy。
 *   1) history_merchant  同商户+同号最近成功账号
 *   2) history_global    全局同号最近成功账号(deposit_account.last_success_gpo_account_id)
 *   3) preferred         deposit_account.preferred_gpo_account_id
 *   4) same_region       同 region_key 可用账号
 *   5) cross_region      跨地域可用账号
 */

const pool = require('../config/db');
const { shiftFilterSql } = require('../utils/workShift');

// 协议账号级的锁键(区别于代付按收款号锁);deposit.service 复用同一函数。
function lockRefForAccount(accountId) {
  return `gpo_acct:${Number(accountId)}`;
}

function normRegion(v) {
  return String(v || '').trim().toUpperCase();
}

// 占用/可用性公共约束(以 pa 为协议账号别名)。
const BUSY_EXCLUSION = `
  AND NOT EXISTS (
    SELECT 1 FROM gateway_payout_tasks pt
     WHERE pt.protocol_account_id = pa.id
       AND pt.status IN ('pending','running','submitted','manual'))
  AND NOT EXISTS (
    SELECT 1 FROM gateway_deposit_attempts da
     WHERE da.gpo_account_id = pa.id
       AND da.status IN ('allocated','cashout_submitted','waiting_sms','processing'))
  AND NOT EXISTS (
    SELECT 1 FROM gateway_account_locks gl
     WHERE gl.account_ref = CONCAT('gpo_acct:', pa.id)
       AND gl.released_at IS NULL
       AND (gl.expires_at IS NULL OR gl.expires_at > NOW()))
`;

const AVAILABLE_WHERE = `
  pa.status = 'active'
  AND pa.channel <> 'maya'
  AND COALESCE(pa.deposit_enabled, 1) = 1
  AND ${shiftFilterSql('pa')}
  AND pa.last_real_balance IS NOT NULL
  AND (pa.last_real_balance - COALESCE(pa.min_balance, 0)) >= ?
  AND (pa.max_balance IS NULL OR pa.max_balance <= 0 OR (pa.last_real_balance + ?) <= pa.max_balance)
  ${BUSY_EXCLUSION}
`;

/**
 * 若指定账号当前在线+可用+余额够+未被占用,返回其行,否则 null。
 * @returns {Promise<{id:number, gpo_region:string|null}|null>}
 */
async function checkAccountAvailable(accountId, cashoutAmount) {
  if (!accountId) return null;
  const [[row]] = await pool.execute(
    `SELECT pa.id, pa.gpo_region
       FROM gpo_protocol_accounts pa
      WHERE pa.id = ?
        AND ${AVAILABLE_WHERE}
      LIMIT 1`,
    [Number(accountId), Number(cashoutAmount), Number(cashoutAmount)]
  );
  return row || null;
}

/** 某地域(region_key,匹配 gpo_region)内挑一个可用账号;region=null → 跨地域全池。 */
async function pickAvailableByRegion(cashoutAmount, regionKey) {
  const params = [Number(cashoutAmount), Number(cashoutAmount)];
  let regionSql = '';
  if (regionKey) {
    regionSql = 'AND UPPER(TRIM(pa.gpo_region)) = UPPER(TRIM(?))';
    params.push(String(regionKey));
  }
  const [[row]] = await pool.execute(
    `SELECT pa.id, pa.gpo_region
       FROM gpo_protocol_accounts pa
      WHERE ${AVAILABLE_WHERE}
        ${regionSql}
      ORDER BY (pa.last_assigned_at IS NULL) DESC, pa.last_assigned_at ASC,
               (pa.last_real_balance - COALESCE(pa.min_balance,0)) DESC, pa.id ASC
      LIMIT 1`,
    params
  );
  return row || null;
}

/**
 * 同商户+同号最近成功代收订单的出款账号 id(policy 1)。
 */
async function historyMerchantAccount(merchantId, normalizedMobile) {
  if (!merchantId || !normalizedMobile) return null;
  const [[row]] = await pool.execute(
    `SELECT a.gpo_account_id
       FROM gateway_deposit_attempts a
       JOIN gateway_deposit_orders o ON o.id = a.deposit_order_id
      WHERE o.merchant_id = ?
        AND a.status = 'success'
        AND a.gpo_account_id IS NOT NULL
        AND RIGHT(REPLACE(REPLACE(REPLACE(a.customer_mobile,'+',''),'-',''),' ',''), 10) = ?
      ORDER BY a.paid_at DESC, a.id DESC
      LIMIT 1`,
    [Number(merchantId), String(normalizedMobile).slice(-10)]
  ).catch(() => [[]]);
  return row?.gpo_account_id || null;
}

/**
 * 挑账号。
 * @param {object} p
 * @param {number} p.cashoutAmount        底层 Pa Cash Out 金额(元)
 * @param {string} p.customerMobile       客户 GCash 号(09XXXXXXXXX)
 * @param {string} [p.regionKey]          客户/收款地域 key(匹配 gpo_region)
 * @param {number} p.merchantId
 * @param {object} [p.depositAccount]     gateway_deposit_accounts 行(含 last_success_gpo_account_id / preferred_gpo_account_id / region_key)
 * @returns {Promise<{accountId:number, policy:string, fallbackReason:string|null, accountRegion:string|null, regionMatch:boolean}|null>}
 */
async function pickAccount({ cashoutAmount, customerMobile, regionKey, merchantId, depositAccount } = {}) {
  const amount = Number(cashoutAmount);
  if (!(amount > 0)) return null;
  const normMobile = String(customerMobile || '').replace(/\D/g, '').slice(-10);
  const effectiveRegionKey = regionKey || depositAccount?.region_key || null;

  const fallbacks = [];

  // ── 历史强优先:逐个候选账号,可用即用 ──
  const historyCandidates = [];
  const merchAcc = await historyMerchantAccount(merchantId, normMobile).catch(() => null);
  if (merchAcc) historyCandidates.push({ id: merchAcc, policy: 'history_merchant' });
  if (depositAccount?.last_success_gpo_account_id) {
    historyCandidates.push({ id: depositAccount.last_success_gpo_account_id, policy: 'history_global' });
  }
  if (depositAccount?.preferred_gpo_account_id) {
    historyCandidates.push({ id: depositAccount.preferred_gpo_account_id, policy: 'preferred' });
  }

  const tried = new Set();
  for (const cand of historyCandidates) {
    const id = Number(cand.id);
    if (!id || tried.has(id)) continue;
    tried.add(id);
    const row = await checkAccountAvailable(id, amount);
    if (row) {
      return {
        accountId: row.id,
        policy: cand.policy,
        fallbackReason: fallbacks.length ? fallbacks.join('; ') : null,
        accountRegion: row.gpo_region || null,
        regionMatch: effectiveRegionKey ? normRegion(row.gpo_region) === normRegion(effectiveRegionKey) : false,
      };
    }
    fallbacks.push(`${cand.policy}#${id} unavailable`);
  }

  // ── 地域回退:同 region_key ──
  if (effectiveRegionKey) {
    const row = await pickAvailableByRegion(amount, effectiveRegionKey);
    if (row) {
      return {
        accountId: row.id,
        policy: 'same_region',
        fallbackReason: fallbacks.length ? fallbacks.join('; ') : null,
        accountRegion: row.gpo_region || null,
        regionMatch: true,
      };
    }
    fallbacks.push(`same_region(${effectiveRegionKey}) unavailable`);
  }

  // ── 跨地域全池 ──
  const cross = await pickAvailableByRegion(amount, null);
  if (cross) {
    return {
      accountId: cross.id,
      policy: 'cross_region',
      fallbackReason: fallbacks.length ? fallbacks.join('; ') : null,
      accountRegion: cross.gpo_region || null,
      regionMatch: effectiveRegionKey ? normRegion(cross.gpo_region) === normRegion(effectiveRegionKey) : false,
    };
  }

  return null;
}

module.exports = { pickAccount, checkAccountAvailable, lockRefForAccount };
