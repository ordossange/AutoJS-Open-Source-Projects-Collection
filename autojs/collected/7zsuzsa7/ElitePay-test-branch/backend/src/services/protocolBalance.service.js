'use strict';

/**
 * Protocol account platform-balance service.
 *
 * "Platform balance" (平台余额) is our own running record of what each GPO
 * protocol account holds. It is maintained independently of the official GPO
 * balance (真实余额, from searchCredits) so the two can be compared — a drift
 * means something needs checking, and 归正 (reconcile) snaps the platform
 * balance back to the official figure.
 *
 * Every movement is written to protocol_account_ledger AND applied to
 * gpo_protocol_accounts.platform_balance in the same statement scope. The
 * ledger is the source of truth for the 收支 (income/expense) report.
 */

const pool = require('../config/db');

/**
 * Record one money movement for a protocol account and update its running
 * platform_balance atomically.
 *
 * @param {object}  exec        a mysql2 connection (inside a txn) OR the pool
 * @param {object}  m
 * @param {number}  m.accountId
 * @param {'in'|'out'} m.direction
 * @param {string}  m.changeType  payout|transfer|topup|reconcile|adjust
 * @param {number}  m.amount      positive magnitude
 * @param {string}  [m.refType]
 * @param {number}  [m.refId]
 * @param {string}  [m.remark]
 * @returns {Promise<number|null>} platform_balance after the movement (null if uninitialized)
 */
async function recordMovement(exec, { accountId, direction, changeType, amount, refType = null, refId = null, remark = null }) {
  const mag = Math.abs(Number(amount) || 0);
  if (!accountId || !mag) return null;
  const signed = direction === 'out' ? -mag : mag;

  // Apply to the running balance. Treat NULL as 0 so the first movement
  // initializes the balance rather than staying NULL.
  await exec.execute(
    `UPDATE gpo_protocol_accounts
        SET platform_balance = COALESCE(platform_balance, 0) + ?, updated_at = NOW()
      WHERE id = ?`,
    [signed, accountId]
  );

  const [[row]] = await exec.execute(
    `SELECT platform_balance FROM gpo_protocol_accounts WHERE id = ?`,
    [accountId]
  );
  const balanceAfter = row ? Number(row.platform_balance) : null;

  await exec.execute(
    `INSERT INTO protocol_account_ledger
       (protocol_account_id, direction, change_type, amount, balance_after, ref_type, ref_id, remark)
     VALUES (?,?,?,?,?,?,?,?)`,
    [accountId, direction, changeType, mag, balanceAfter, refType, refId, remark]
  );

  return balanceAfter;
}

/**
 * Reconcile (归正) the platform balance to the official GPO real balance.
 * Sets platform_balance = realBalance and records the delta as a 'reconcile'
 * ledger entry (direction reflects whether we adjusted up or down).
 *
 * @param {number}  accountId
 * @param {number}  realBalance   official GPO creditsBalance
 * @param {string}  [remark]
 * @returns {Promise<{before:number|null, after:number, delta:number}>}
 */
async function reconcile(accountId, realBalance, remark = null) {
  const target = Number(realBalance) || 0;
  const conn = await pool.getConnection();
  try {
    await conn.beginTransaction();

    const [[row]] = await conn.execute(
      `SELECT platform_balance FROM gpo_protocol_accounts WHERE id = ? FOR UPDATE`,
      [accountId]
    );
    const before = row && row.platform_balance != null ? Number(row.platform_balance) : null;
    const delta  = target - (before ?? 0);

    await conn.execute(
      `UPDATE gpo_protocol_accounts SET platform_balance = ?, updated_at = NOW() WHERE id = ?`,
      [target, accountId]
    );

    if (delta !== 0) {
      await conn.execute(
        `INSERT INTO protocol_account_ledger
           (protocol_account_id, direction, change_type, amount, balance_after, ref_type, remark)
         VALUES (?,?,?,?,?,?,?)`,
        [accountId, delta >= 0 ? 'in' : 'out', 'reconcile', Math.abs(delta), target, 'reconcile',
         remark || `归正平台余额: ${before ?? '—'} → ${target}`]
      );
    }

    await conn.commit();
    return { before, after: target, delta };
  } catch (err) {
    await conn.rollback();
    throw err;
  } finally {
    conn.release();
  }
}

/**
 * Today's and this-month's in/out totals for an account, from the ledger.
 * "Today" / "month" are evaluated in the DB session timezone.
 * @param {number} accountId
 */
async function getStats(accountId) {
  const [[r]] = await pool.execute(
    `SELECT
       COALESCE(SUM(CASE WHEN direction='in'  AND DATE(created_at)=CURDATE() THEN amount END),0) AS today_in,
       COALESCE(SUM(CASE WHEN direction='out' AND DATE(created_at)=CURDATE() THEN amount END),0) AS today_out,
       COALESCE(SUM(CASE WHEN direction='in'  AND YEAR(created_at)=YEAR(CURDATE()) AND MONTH(created_at)=MONTH(CURDATE()) THEN amount END),0) AS month_in,
       COALESCE(SUM(CASE WHEN direction='out' AND YEAR(created_at)=YEAR(CURDATE()) AND MONTH(created_at)=MONTH(CURDATE()) THEN amount END),0) AS month_out,
       COUNT(CASE WHEN direction='out' AND DATE(created_at)=CURDATE() THEN 1 END) AS today_out_count,
       COUNT(CASE WHEN direction='out' AND YEAR(created_at)=YEAR(CURDATE()) AND MONTH(created_at)=MONTH(CURDATE()) THEN 1 END) AS month_out_count
     FROM protocol_account_ledger
     WHERE protocol_account_id = ?`,
    [accountId]
  );
  return {
    today_in:        Number(r.today_in),
    today_out:       Number(r.today_out),
    month_in:        Number(r.month_in),
    month_out:       Number(r.month_out),
    today_out_count: Number(r.today_out_count),
    month_out_count: Number(r.month_out_count),
  };
}

module.exports = { recordMovement, reconcile, getStats };
