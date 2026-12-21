/**
 * GCash receiver account region assignment & same-GPO window enforcement.
 *
 * Rules:
 * 1. If the receiver had a payout within RECEIVER_SAME_GPO_WINDOW_MINUTES, the new task
 *    must use the same GPO account.
 * 2. Within that window, if the same GPO is unavailable, only the receiver's
 *    current region may be used. We do not cross regions inside the window.
 * 3. Outside the window, assign from the whole usable account pool so payouts
 *    spread across all funded accounts and regions.
 */

const pool = require('../config/db');
const { shiftFilterSql } = require('../utils/workShift');
const { SKIP_SQL: BREAKER_SKIP } = require('./gpoBreaker.service');

// 工作班次约束:只用于「候选账号选择」,不进 USABLE_ACCOUNT_WHERE(以免地域容量统计随时段波动)。
const SHIFT_EXCLUSION = `AND ${shiftFilterSql('pa')}`;

function windowMinutes() {
  return Number(process.env.RECEIVER_SAME_GPO_WINDOW_MINUTES || 30);
}

const USABLE_ACCOUNT_WHERE = `
  pa.status = 'active'
  AND pa.payout_enabled = 1
  AND pa.gpo_region IS NOT NULL
  AND pa.gpo_region <> ''
`;

// 代付/代收互斥(§8):一个协议账号正在处理代收(有在途代收尝试或活跃 deposit_processing 锁)时,
// 不可被派单选中。仅用于「候选账号选择」查询,不进 USABLE_ACCOUNT_WHERE(以免影响地域容量统计)。
const DEPOSIT_BUSY_EXCLUSION = `
  AND NOT EXISTS (
    SELECT 1 FROM gateway_deposit_attempts da
     WHERE da.gpo_account_id = pa.id
       AND da.status IN ('allocated','cashout_submitted','waiting_sms','processing'))
  AND NOT EXISTS (
    SELECT 1 FROM gateway_account_locks gl
     WHERE gl.account_ref = CONCAT('gpo_acct:', pa.id)
       AND gl.lock_type = 'deposit_processing'
       AND gl.released_at IS NULL
       AND (gl.expires_at IS NULL OR gl.expires_at > NOW()))
`;

// How many top-ranked accounts to consider per dispatch. Keep this wide enough
// that bulk order bursts can spread across the whole usable account pool.
function candidateLimit() {
  const n = Number(process.env.PROTOCOL_ASSIGN_CANDIDATE_LIMIT || 100);
  return Math.max(1, Math.min(500, n));
}

// Minimum gap before the same account may be picked again while other
// candidates exist. Randomized per attempt (default 60–120s) to match the
// randomized per-account payout pacing.
function assignGapSeconds() {
  const min = Number(process.env.PROTOCOL_ASSIGN_GAP_MIN_SECONDS || 60);
  const max = Number(process.env.PROTOCOL_ASSIGN_GAP_MAX_SECONDS || 120);
  if (max <= min) return min;
  return min + Math.floor(Math.random() * (max - min + 1));
}

/**
 * Rank usable accounts for dispatch. Ordering spreads load:
 *   1. fewest in-flight tasks
 *   2. least recently assigned (never-assigned first)
 *   3. highest balance
 */
async function fetchAccountCandidates(conn, { region = null, excludeRegions = [], amount = 0, limit = candidateLimit() }) {
  const params = [];
  const regionSql = region ? 'AND pa.gpo_region = ?' : '';
  if (region) params.push(region);

  const excluded = excludeRegions.map((r) => String(r || '').trim()).filter(Boolean);
  const excludedSql = excluded.length
    ? `AND UPPER(TRIM(pa.gpo_region)) NOT IN (${excluded.map(() => 'UPPER(TRIM(?))').join(',')})`
    : '';
  params.push(...excluded, amount);

  const [rows] = await conn.execute(
    `SELECT pa.id, pa.gpo_code, pa.id AS gpo_account_id, pa.gpo_region,
            pa.platform_balance, pa.last_real_balance, pa.min_balance, pa.max_balance, pa.last_assigned_at,
            COALESCE(t.active_tasks, 0) AS active_tasks
     FROM gpo_protocol_accounts pa
     LEFT JOIN (
       SELECT protocol_account_id, COUNT(*) AS active_tasks
       FROM gateway_payout_tasks
       WHERE status IN ('pending','running','submitted')
       GROUP BY protocol_account_id
     ) t ON t.protocol_account_id = pa.id
     WHERE ${USABLE_ACCOUNT_WHERE}
       ${regionSql}
       ${excludedSql}
       ${DEPOSIT_BUSY_EXCLUSION}
       ${SHIFT_EXCLUSION}
       AND ${BREAKER_SKIP}
       AND (pa.next_available_at IS NULL OR pa.next_available_at <= NOW())
       -- 派单以实际余额为准：可用余额(实际余额 - 最低余额) >= 订单金额。
       -- 实际余额未知(NULL)时不派，避免超派。
       AND pa.last_real_balance IS NOT NULL
       AND (pa.last_real_balance - COALESCE(pa.min_balance, 0)) >= ?
       AND (pa.daily_amount_limit IS NULL OR pa.daily_amount_limit = 0 OR
            (SELECT COALESCE(SUM(td.amount), 0) FROM gateway_payout_tasks td
              WHERE td.protocol_account_id = pa.id AND td.status = 'success'
                AND DATE(td.created_at) = CURDATE()) < pa.daily_amount_limit)
       AND (pa.daily_count_limit IS NULL OR pa.daily_count_limit = 0 OR
            (SELECT COUNT(*) FROM gateway_payout_tasks td
              WHERE td.protocol_account_id = pa.id AND td.status = 'success'
                AND DATE(td.created_at) = CURDATE()) < pa.daily_count_limit)
       -- One order per account at a time: an account with ANY in-flight task
       -- (pending/running/submitted) is not eligible for a new order until its
       -- current one finishes. No batch-loading a single account.
       AND COALESCE(t.active_tasks, 0) = 0
       -- Pause an account while it has an unresolved manual task: its true
       -- balance is uncertain until a human settles it, so don't dispatch more.
       AND NOT EXISTS (
            SELECT 1 FROM gateway_payout_tasks mt
             WHERE mt.protocol_account_id = pa.id AND mt.status = 'manual')
     ORDER BY
       COALESCE(t.active_tasks, 0) ASC,
       (pa.max_balance IS NOT NULL AND pa.max_balance > 0 AND pa.last_real_balance > pa.max_balance) DESC,
       (pa.last_assigned_at IS NULL) DESC,
       pa.last_assigned_at ASC,
       pa.last_real_balance DESC,
       pa.id ASC
     LIMIT ${Number(limit) || candidateLimit()}`,
    params
  );
  return rows;
}

/**
 * Claim one of the ranked candidates for dispatch.
 *
 * The conditional UPDATE only succeeds if the account was not assigned within
 * the last 60–120s (randomized per attempt via PROTOCOL_ASSIGN_GAP_MIN/MAX_SECONDS).
 * Concurrent order creations therefore claim different accounts instead of all
 * landing on the top-ranked one (a competing claim commits and releases
 * immediately, so the next attempt sees the fresh last_assigned_at and moves
 * to another candidate). If every candidate was claimed recently, fall back to
 * the best one so payouts are never blocked.
 *
 * IMPORTANT: these UPDATEs run on the pool (autocommit), NOT the caller's
 * payout transaction. last_assigned_at is only a dispatch-spreading hint, so
 * it must not hold gpo_protocol_accounts row locks for the life of the
 * merchant transaction — doing so deadlocked concurrent orders and blocked
 * every other writer of that table (worker cooldowns, balance credits).
 */
async function claimAccount(candidates) {
  for (const acc of candidates) {
    const gap = assignGapSeconds();
    const [r] = await pool.execute(
      `UPDATE gpo_protocol_accounts
       SET last_assigned_at = NOW()
       WHERE id = ?
         AND (last_assigned_at IS NULL OR last_assigned_at <= DATE_SUB(NOW(), INTERVAL ${gap} SECOND))`,
      [acc.id]
    );
    if (r.affectedRows > 0) return acc;
  }
  const isOverMax = (x) => (x?.max_balance != null && Number(x.max_balance) > 0 && Number(x.last_real_balance || 0) > Number(x.max_balance)) ? 1 : 0;
  const fallbackPool = candidates.slice().sort((a, b) => {
    const activeDiff = Number(a.active_tasks || 0) - Number(b.active_tasks || 0);
    if (activeDiff !== 0) return activeDiff;
    const overDiff = isOverMax(b) - isOverMax(a);
    if (overDiff !== 0) return overDiff;
    const aTime = a.last_assigned_at ? new Date(a.last_assigned_at).getTime() : 0;
    const bTime = b.last_assigned_at ? new Date(b.last_assigned_at).getTime() : 0;
    if (aTime !== bTime) return aTime - bTime;
    return Number(b.last_real_balance || 0) - Number(a.last_real_balance || 0);
  });
  const leastActive = Number(fallbackPool[0]?.active_tasks || 0);
  const bestIsOverMax = isOverMax(fallbackPool[0]);
  const tied = fallbackPool.filter(a =>
    Number(a.active_tasks || 0) === leastActive &&
    isOverMax(a) === bestIsOverMax
  );
  const fallback = tied.length ? tied[Math.floor(Math.random() * tied.length)] : null;
  if (fallback) {
    await pool.execute(
      `UPDATE gpo_protocol_accounts SET last_assigned_at = NOW() WHERE id = ?`,
      [fallback.id]
    );
  }
  return fallback;
}

/**
 * Find an active protocol account in a region.
 * Returns the account row or null.
 */
async function selectAccountFromRegion(conn, region, amount = 0) {
  const canonicalRegion = await canonicalizeProtocolRegion(conn, region);
  if (!canonicalRegion) return null;
  const candidates = await fetchAccountCandidates(conn, { region: canonicalRegion, amount, limit: 1 });
  return candidates[0] || null;
}

async function getProtocolRegionOptions(conn) {
  const [rows] = await conn.execute(
    `SELECT
        pa.gpo_region AS region,
        COUNT(DISTINCT pa.id) AS protocol_account_count
     FROM gpo_protocol_accounts pa
     WHERE ${USABLE_ACCOUNT_WHERE}
     GROUP BY pa.gpo_region
     ORDER BY pa.gpo_region`
  );
  return rows.map((r) => ({
    region: r.region,
    protocol_account_count: Number(r.protocol_account_count) || 0,
  }));
}

async function canonicalizeProtocolRegion(conn, region) {
  const value = String(region || '').trim();
  if (!value) return null;

  const [[row]] = await conn.execute(
    `SELECT pa.gpo_region AS region
     FROM gpo_protocol_accounts pa
     WHERE ${USABLE_ACCOUNT_WHERE}
       AND UPPER(TRIM(pa.gpo_region)) = UPPER(TRIM(?))
     ORDER BY (pa.gpo_region = ?) DESC, pa.gpo_region ASC
     LIMIT 1`,
    [value, value]
  );

  return row?.region || null;
}

/**
 * Determine which region to assign a new receiver to using load balance.
 * load_ratio = receiver_account_count / protocol_account_count (lower = better).
 * Returns a region string or null if no regions are configured.
 */
async function assignRegion(conn) {
  const regionOptions = await getProtocolRegionOptions(conn);
  if (!regionOptions.length) return null;

  const [receiverCounts] = await conn.execute(
    `SELECT UPPER(TRIM(region)) AS region_key, COUNT(*) AS receiver_count
     FROM gateway_receiver_accounts
     WHERE status = 'active' AND region IS NOT NULL AND region <> ''
     GROUP BY UPPER(TRIM(region))`
  );

  const rcMap = {};
  receiverCounts.forEach((r) => { rcMap[r.region_key] = Number(r.receiver_count); });

  let bestRegion = null;
  let bestRatio = Infinity;
  for (const opt of regionOptions) {
    const rc = rcMap[String(opt.region).trim().toUpperCase()] || 0;
    const capacity = opt.protocol_account_count || 1;
    const ratio = rc / capacity;
    if (ratio < bestRatio) {
      bestRatio = ratio;
      bestRegion = opt.region;
    }
  }
  return bestRegion;
}

/**
 * Resolve the GPO protocol account and region for a payout task.
 *
 * Returns:
 *   { account_id, gpo_code, gpo_account_id, region, hold_until, hold_reason }
 *
 * hold_until is set when the receiver is within the same-GPO window but the
 * preferred account is currently unavailable.
 * All fields may be null if no protocol accounts are configured.
 */
async function resolveReceiverAccount(conn, accountNo, amount = 0) {
  const wm = windowMinutes();

  const [[receiver]] = await conn.execute(
    `SELECT * FROM gateway_receiver_accounts WHERE account_no = ? LIMIT 1 FOR UPDATE`,
    [accountNo]
  );

  if (receiver && receiver.last_payout_at) {
    const windowCutoff = new Date(Date.now() - wm * 60 * 1000);
    if (new Date(receiver.last_payout_at) > windowCutoff) {
      // Within same-GPO window — must reuse last GPO
      if (receiver.last_gpo_code) {
        const [[account]] = await conn.execute(
          `SELECT pa.id, pa.gpo_code, pa.id AS gpo_account_id, pa.gpo_region
           FROM gpo_protocol_accounts pa
           WHERE ${USABLE_ACCOUNT_WHERE}
             AND pa.gpo_code = ?
             AND ${BREAKER_SKIP}
             AND pa.last_real_balance IS NOT NULL
             AND (pa.last_real_balance - COALESCE(pa.min_balance, 0)) >= ?
             ${DEPOSIT_BUSY_EXCLUSION}
       ${SHIFT_EXCLUSION}
           LIMIT 1`,
          [receiver.last_gpo_code, amount]
        );

        if (account) {
          // Same-GPO window forces this exact account — record the assignment
          // so LRU ordering stays accurate for other receivers. Runs on the
          // pool (autocommit) so it doesn't hold a lock in the payout txn.
          await pool.execute(
            `UPDATE gpo_protocol_accounts SET last_assigned_at = NOW() WHERE id = ?`,
            [account.id]
          );
          return {
            account_id: account.id,
            gpo_code: account.gpo_code,
            gpo_account_id: account.gpo_account_id || null,
            region: account.gpo_region || receiver.region,
            hold_until: null,
            hold_reason: null,
          };
        }

        // Preferred GPO unavailable — try another account in the same region.
        // Do not cross regions inside the same-GPO window.
        console.log(`[receiverRegion] same-GPO ${receiver.last_gpo_code} unavailable for ${accountNo}, trying other accounts in region`);
      }

      const lockedRegion = await canonicalizeProtocolRegion(conn, receiver.region);
      if (lockedRegion) {
        const candidates = await fetchAccountCandidates(conn, { region: lockedRegion, amount });
        const regionalAccount = await claimAccount(candidates);
        if (regionalAccount) {
          return {
            account_id: regionalAccount.id,
            gpo_code: regionalAccount.gpo_code,
            gpo_account_id: regionalAccount.gpo_account_id || null,
            region: regionalAccount.gpo_region || lockedRegion,
            hold_until: null,
            hold_reason: null,
          };
        }
      }

      // Same-GPO region is dry (no usable/idle account there). Rather than
      // failing, fall through to cross-region assignment from the whole usable
      // pool — a recent payout shouldn't strand the order when its region has
      // no funded account. (If the whole pool is busy, it returns null and the
      // dispatch queue waits for a free account.)
      console.log(`[receiverRegion] ${accountNo}: same-GPO region "${lockedRegion || receiver.region || ''}" dry — falling back to cross-region pool`);
    }
  }

  // Outside window, preferred GPO unavailable, or first-time account — spread
  // across the whole usable account pool instead of pinning to the receiver's
  // old region forever.
  let account = await claimAccount(await fetchAccountCandidates(conn, { amount }));
  if (!account) {
    const opts = await getProtocolRegionOptions(conn);
    console.warn(`[receiverRegion] no available protocol account for ${accountNo}; active region options: ${JSON.stringify(opts)}`);
    return { account_id: null, gpo_code: null, gpo_account_id: null, region: null, hold_until: null, hold_reason: null };
  }
  return {
    account_id: account?.id || null,
    gpo_code: account?.gpo_code || null,
    gpo_account_id: account?.gpo_account_id || null,
    region: account?.gpo_region || null,
    hold_until: null,
    hold_reason: null,
  };
}

/**
 * Upsert gateway_receiver_accounts after a non-held task is created.
 * Call this only when hold_until is null (task is actually being assigned).
 */
async function upsertReceiverAccount(conn, { accountNo, accountName, region, gpoCode, gpoAccountId, taskId }) {
  await conn.execute(
    `INSERT INTO gateway_receiver_accounts
       (account_no, account_name, region, last_gpo_code, last_gpo_account_id, last_payout_at, last_payout_task_id)
     VALUES (?, ?, ?, ?, ?, NOW(), ?)
     ON DUPLICATE KEY UPDATE
       account_name        = COALESCE(VALUES(account_name), account_name),
       region              = COALESCE(VALUES(region), region),
       last_gpo_code       = COALESCE(VALUES(last_gpo_code), last_gpo_code),
       last_gpo_account_id = COALESCE(VALUES(last_gpo_account_id), last_gpo_account_id),
       last_payout_at      = NOW(),
       last_payout_task_id = VALUES(last_payout_task_id),
       updated_at          = NOW()`,
    [accountNo, accountName || null, region || null, gpoCode || null, gpoAccountId || null, taskId]
  );
}

module.exports = {
  resolveReceiverAccount,
  upsertReceiverAccount,
  selectAccountFromRegion,
  getProtocolRegionOptions,
  canonicalizeProtocolRegion,
};
