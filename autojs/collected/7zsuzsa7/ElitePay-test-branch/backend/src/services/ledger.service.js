'use strict';

/**
 * Centralized balance ledger service.
 *
 * All operations are atomic (transaction-scoped) and idempotent via
 * UNIQUE KEY (ref_type, ref_id, change_type) on gateway_merchant_balance_logs.
 *
 * Callers must pass a live connection (conn) from db.getConnection() that
 * is already inside a BEGIN transaction. The ledger writes within that
 * same transaction so the balance and log rows commit or roll back together.
 *
 * change_types:
 *   deposit_credit  — payin settled, credit net amount to available
 *   payout_freeze   — payout created, move amount+fee from available to frozen
 *   payout_deduct   — payout succeeded, deduct frozen balance permanently
 *   payout_refund   — payout failed/cancelled, unfreeze amount+fee back to available
 *   adjustment      — manual admin credit or debit
 */

async function _readBalance(conn, merchantId, currency) {
  const [[row]] = await conn.execute(
    `SELECT available_balance, frozen_balance
     FROM gateway_merchant_balances
     WHERE merchant_id=? AND currency=? FOR UPDATE`,
    [merchantId, currency]
  );
  return row
    ? { available: Number(row.available_balance), frozen: Number(row.frozen_balance) }
    : { available: 0, frozen: 0 };
}

async function _ensureBalanceRow(conn, merchantId, currency) {
  await conn.execute(
    `INSERT IGNORE INTO gateway_merchant_balances (merchant_id, currency) VALUES (?, ?)`,
    [merchantId, currency]
  );
}

async function _writeLog(conn, { merchantId, currency, changeType, amount,
                                  availBefore, availAfter, frozenBefore, frozenAfter,
                                  refType, refId, refNo, remark }) {
  await conn.execute(
    `INSERT INTO gateway_merchant_balance_logs
       (merchant_id, currency, change_type, amount,
        balance_before, balance_after, frozen_before, frozen_after,
        ref_type, ref_id, ref_no, remark)
     VALUES (?,?,?,?,?,?,?,?,?,?,?,?)`,
    [merchantId, currency, changeType, amount,
     availBefore, availAfter, frozenBefore, frozenAfter,
     refType, refId, refNo || null, remark || null]
  );
}

/**
 * Credit net deposit amount to merchant available balance.
 * @param {object} conn      - DB connection inside a transaction
 * @param {object} opts
 * @param {number} opts.merchantId
 * @param {string} opts.currency
 * @param {number} opts.netAmount   - amount credited (after platform fee)
 * @param {string} opts.refType     - e.g. 'payment_order'
 * @param {number} opts.refId       - DB id of the order row
 * @param {string} opts.refNo       - order_no string
 * @param {string} [opts.remark]
 */
async function payinCredit(conn, { merchantId, currency, netAmount, refType, refId, refNo, remark }) {
  await _ensureBalanceRow(conn, merchantId, currency);
  const bal = await _readBalance(conn, merchantId, currency);

  await conn.execute(
    `UPDATE gateway_merchant_balances
     SET available_balance = available_balance + ?
     WHERE merchant_id=? AND currency=?`,
    [netAmount, merchantId, currency]
  );

  await _writeLog(conn, {
    merchantId, currency,
    changeType: 'deposit_credit',
    amount: netAmount,
    availBefore: bal.available,
    availAfter:  bal.available + netAmount,
    frozenBefore: bal.frozen,
    frozenAfter:  bal.frozen,
    refType, refId, refNo,
    remark: remark || `代收入账 ${refNo}`,
  });
}

/**
 * Freeze amount+fee from available balance when a payout task is created.
 * @param {object} conn
 * @param {object} opts
 * @param {number} opts.merchantId
 * @param {string} opts.currency
 * @param {number} opts.totalDeduct  - amount + fee
 * @param {number} opts.refId        - payout_task.id
 * @param {string} opts.refNo        - task_no
 * @param {string} [opts.remark]
 * @returns {Promise<{available: number, frozen: number}>}  balances before freeze
 */
async function payoutFreeze(conn, { merchantId, currency, totalDeduct, refId, refNo, remark, refType = 'payout_task' }) {
  await _ensureBalanceRow(conn, merchantId, currency);
  const bal = await _readBalance(conn, merchantId, currency);

  if (bal.available < totalDeduct) {
    throw Object.assign(new Error(`Insufficient balance (available: ${bal.available.toFixed(2)}, required: ${totalDeduct.toFixed(2)})`), { code: 'INSUFFICIENT_BALANCE', balance: bal.available });
  }

  await conn.execute(
    `UPDATE gateway_merchant_balances
     SET available_balance = available_balance - ?,
         frozen_balance    = frozen_balance    + ?
     WHERE merchant_id=? AND currency=?`,
    [totalDeduct, totalDeduct, merchantId, currency]
  );

  await _writeLog(conn, {
    merchantId, currency,
    changeType: 'payout_freeze',
    amount: -totalDeduct,
    availBefore:  bal.available,
    availAfter:   bal.available - totalDeduct,
    frozenBefore: bal.frozen,
    frozenAfter:  bal.frozen + totalDeduct,
    refType, refId, refNo,
    remark: remark || `冻结出款 ${refNo}`,
  });

  return bal;
}

/**
 * Deduct frozen balance permanently after payout succeeds.
 * @param {object} conn
 * @param {object} opts
 * @param {number} opts.merchantId
 * @param {string} opts.currency
 * @param {number} opts.totalDeduct  - amount + fee (same as freeze amount)
 * @param {number} opts.refId
 * @param {string} opts.refNo
 * @param {string} [opts.remark]
 */
async function payoutDeduct(conn, { merchantId, currency, totalDeduct, refId, refNo, remark, refType = 'payout_task' }) {
  const bal = await _readBalance(conn, merchantId, currency);

  await conn.execute(
    `UPDATE gateway_merchant_balances
     SET frozen_balance = frozen_balance - ?
     WHERE merchant_id=? AND currency=?`,
    [totalDeduct, merchantId, currency]
  );

  await _writeLog(conn, {
    merchantId, currency,
    changeType: 'payout_deduct',
    amount: -totalDeduct,
    availBefore:  bal.available,
    availAfter:   bal.available,
    frozenBefore: bal.frozen,
    frozenAfter:  bal.frozen - totalDeduct,
    refType, refId, refNo,
    remark: remark || `出款成功扣除冻结 ${refNo}`,
  });
}

/**
 * Unfreeze amount+fee back to available after payout fails or is cancelled.
 * @param {object} conn
 * @param {object} opts
 * @param {number} opts.merchantId
 * @param {string} opts.currency
 * @param {number} opts.totalDeduct  - amount + fee to unfreeze
 * @param {number} opts.refId
 * @param {string} opts.refNo
 * @param {string} [opts.remark]
 */
async function payoutRefund(conn, { merchantId, currency, totalDeduct, refId, refNo, remark, refType = 'payout_task' }) {
  const bal = await _readBalance(conn, merchantId, currency);

  await conn.execute(
    `UPDATE gateway_merchant_balances
     SET available_balance = available_balance + ?,
         frozen_balance    = frozen_balance    - ?
     WHERE merchant_id=? AND currency=?`,
    [totalDeduct, totalDeduct, merchantId, currency]
  );

  await _writeLog(conn, {
    merchantId, currency,
    changeType: 'payout_refund',
    amount: totalDeduct,
    availBefore:  bal.available,
    availAfter:   bal.available + totalDeduct,
    frozenBefore: bal.frozen,
    frozenAfter:  bal.frozen - totalDeduct,
    refType, refId, refNo,
    remark: remark || `出款失败退款 ${refNo}`,
  });
}

/**
 * Reverse a SUCCEEDED payout (chargeback / 回冲): the amount+fee was already
 * deducted at success, so credit it back to available. Distinct change_type
 * ('payout_reversal') makes it idempotent per task (uk_ref) and separate from
 * the pre-success payout_refund (which also moves frozen).
 */
async function payoutReversal(conn, { merchantId, currency, totalDeduct, refId, refNo, remark, refType = 'payout_task' }) {
  await _ensureBalanceRow(conn, merchantId, currency);
  const bal = await _readBalance(conn, merchantId, currency);

  await conn.execute(
    `UPDATE gateway_merchant_balances
     SET available_balance = available_balance + ?
     WHERE merchant_id=? AND currency=?`,
    [totalDeduct, merchantId, currency]
  );

  await _writeLog(conn, {
    merchantId, currency,
    changeType: 'payout_reversal',
    amount: totalDeduct,
    availBefore:  bal.available,
    availAfter:   bal.available + totalDeduct,
    frozenBefore: bal.frozen,
    frozenAfter:  bal.frozen,
    refType, refId, refNo,
    remark: remark || `代付回冲退款 ${refNo}`,
  });
}

/**
 * Reverse a SUCCEEDED deposit (未到账冲正): the net amount was credited at
 * success, so debit it back out. Allowed to go negative (real clawback —
 * the merchant received money that never actually arrived). Idempotent per
 * order via change_type 'deposit_reversal'.
 */
async function depositReversal(conn, { merchantId, currency, netAmount, refId, refNo, remark, refType = 'payment_order' }) {
  await _ensureBalanceRow(conn, merchantId, currency);
  const bal = await _readBalance(conn, merchantId, currency);

  await conn.execute(
    `UPDATE gateway_merchant_balances
     SET available_balance = available_balance - ?
     WHERE merchant_id=? AND currency=?`,
    [netAmount, merchantId, currency]
  );

  await _writeLog(conn, {
    merchantId, currency,
    changeType: 'deposit_reversal',
    amount: netAmount,
    availBefore:  bal.available,
    availAfter:   bal.available - netAmount,
    frozenBefore: bal.frozen,
    frozenAfter:  bal.frozen,
    refType, refId, refNo,
    remark: remark || `代收冲正扣回 ${refNo}`,
  });
}

/**
 * Manual admin adjustment (credit or debit).
 * @param {object} conn
 * @param {object} opts
 * @param {number} opts.merchantId
 * @param {string} opts.currency
 * @param {number} opts.amount      - positive = credit, negative = debit
 * @param {number} opts.adminId
 * @param {string} [opts.remark]
 */
async function manualAdjust(conn, { merchantId, currency, amount, adminId, remark }) {
  await _ensureBalanceRow(conn, merchantId, currency);
  const bal = await _readBalance(conn, merchantId, currency);

  await conn.execute(
    `UPDATE gateway_merchant_balances
     SET available_balance = available_balance + ?
     WHERE merchant_id=? AND currency=?`,
    [amount, merchantId, currency]
  );

  await _writeLog(conn, {
    merchantId, currency,
    changeType: 'adjustment',
    amount,
    availBefore:  bal.available,
    availAfter:   bal.available + amount,
    frozenBefore: bal.frozen,
    frozenAfter:  bal.frozen,
    refType: 'admin', refId: adminId || 0, refNo: null,
    remark: remark || 'Admin manual adjustment',
  });
}

module.exports = { payinCredit, payoutFreeze, payoutDeduct, payoutRefund, payoutReversal, depositReversal, manualAdjust };
