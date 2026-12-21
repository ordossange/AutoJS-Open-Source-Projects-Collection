'use strict';

/**
 * Shared task finalization logic.
 * Called on task success from both the manual-progress endpoint and the protocol worker.
 * Handles: receiver account update, merchant balance deduction, provider commission,
 * agent commission, merchant notify_url callback.
 * All sub-steps are non-fatal — they log errors but do not throw.
 *
 * Must be called inside an active DB transaction; caller is responsible for commit/rollback.
 * The merchant callback is fired AFTER commit (passed back as a returned promise).
 */

const { upsertReceiverAccount } = require('./receiverRegionService');
const { sendPayoutCallback } = require('../utils/payoutCallback');
const protocolBalance = require('./protocolBalance.service');

/**
 * Apply all side effects for a successfully completed payout task.
 * @param {object} conn   mysql2 connection (inside transaction)
 * @param {object} task   row from gateway_payout_tasks
 * @param {string} [actorType]  'device' | 'system' | 'admin'
 * @param {number|null} [actorId]
 */
async function finalizeSuccess(conn, task, actorType = 'system', actorId = null) {
  const taskId = task.id;

  // 1. Update receiver account tracking
  if (task.payout_account_no) {
    try {
      await upsertReceiverAccount(conn, {
        accountNo:   task.payout_account_no,
        accountName: task.payout_account_name || null,
        region:      task.receiver_region || null,
        gpoCode:     task.preferred_gpo_code || null,
        gpoAccountId: null,
        taskId,
      });
    } catch (err) {
      console.error(`[finalize#${taskId}] receiver upsert failed:`, err.message);
    }
  }

  // 2. Deduct merchant balance + write balance log
  if (task.merchant_id) {
    try {
      const [[bal]] = await conn.execute(
        `SELECT available_balance, frozen_balance, currency FROM gateway_merchant_balances WHERE merchant_id=? FOR UPDATE`,
        [task.merchant_id]
      );
      const currency    = (bal && bal.currency) || 'PHP';
      const totalDeduct = Number(task.amount || 0) + Number(task.fee || 0);

      // Prefer deducting from frozen (API flow); fall back to available (admin-created tasks)
      const frozen = bal ? Number(bal.frozen_balance) : 0;
      const avail  = bal ? Number(bal.available_balance) : 0;
      const deductFromFrozen = Math.min(frozen, totalDeduct);
      const deductFromAvail  = totalDeduct - deductFromFrozen;

      if (bal) {
        await conn.execute(
          `UPDATE gateway_merchant_balances
           SET available_balance = available_balance - ?,
               frozen_balance    = GREATEST(0, frozen_balance - ?)
           WHERE merchant_id=?`,
          [deductFromAvail, deductFromFrozen, task.merchant_id]
        );
      }

      await conn.execute(
        `INSERT INTO gateway_merchant_balance_logs
           (merchant_id, currency, change_type, amount,
            balance_before, balance_after, frozen_before, frozen_after,
            ref_type, ref_id, ref_no, remark)
         VALUES (?,?,'payout_deduct',?,?,?,?,?,'payout_task',?,?,?)`,
        [task.merchant_id, currency, -totalDeduct,
         avail, avail - deductFromAvail,
         frozen, frozen - deductFromFrozen,
         taskId, task.task_no, `出款成功扣除 ${task.payout_account_no || ''}`]
      );
    } catch (err) {
      console.error(`[finalize#${taskId}] merchant balance failed:`, err.message);
    }
  }

  // 2b. Decrement the protocol account's platform balance (out) when this
  //     payout was routed through a GPO protocol account. Non-fatal.
  if (task.protocol_account_id) {
    try {
      await protocolBalance.recordMovement(conn, {
        accountId:  task.protocol_account_id,
        direction:  'out',
        changeType: 'payout',
        amount:     Number(task.amount || 0),
        refType:    'payout_task',
        refId:      taskId,
        remark:     `出款 ${task.payout_account_no || ''} (#${task.task_no || taskId})`,
      });
    } catch (err) {
      console.error(`[finalize#${taskId}] protocol platform balance failed:`, err.message);
    }
  }

  // 3. Provider commission via assigned GPO device (cloud_phone_binding_id path)
  if (task.assigned_device_id) {
    try {
      const [[dev]] = await conn.execute(
        `SELECT d.id AS device_id, d.provider_id, p.commission_rate
         FROM gateway_devices d
         JOIN gateway_account_providers p ON p.id = d.provider_id
         WHERE d.id = ? AND d.provider_id IS NOT NULL AND p.status = 'active'
         LIMIT 1`,
        [task.assigned_device_id]
      );
      if (dev) {
        const rate    = Number(dev.commission_rate);
        const commAmt = Math.round(Number(task.amount || 0) * rate * 10000) / 10000;
        if (commAmt > 0) {
          await conn.execute(
            `INSERT INTO gateway_provider_commissions
               (provider_id, device_id, payout_task_id, task_no, payout_amount, commission_rate, commission_amount)
             VALUES (?, ?, ?, ?, ?, ?, ?)`,
            [dev.provider_id, dev.device_id, taskId, task.task_no, Number(task.amount || 0), rate, commAmt]
          );
          await conn.execute(
            `UPDATE gateway_account_providers SET unsettled_commission=unsettled_commission+?, updated_at=NOW() WHERE id=?`,
            [commAmt, dev.provider_id]
          );
        }
      }
    } catch (err) {
      console.error(`[finalize#${taskId}] provider commission failed:`, err.message);
    }
  }

  // 4. Agent commission via merchant → agent relationship
  if (task.merchant_id) {
    try {
      const [[am]] = await conn.execute(
        `SELECT am.agent_id, am.payout_cost_rate, a.status AS agent_status,
                m.payout_fee_rate AS merchant_rate
         FROM gateway_merchants m
         JOIN gateway_agent_merchants am ON am.merchant_id = m.id AND am.status = 'active'
         JOIN gateway_agents a ON a.id = am.agent_id AND a.status = 'active'
         WHERE m.id = ?
         LIMIT 1`,
        [task.merchant_id]
      );
      if (am) {
        const merchantRate = Number(am.merchant_rate || 0);
        const costRate     = Number(am.payout_cost_rate || 0);
        const spread       = merchantRate - costRate;
        if (spread > 0) {
          const commAmt = Math.round(Number(task.amount || 0) * spread * 10000) / 10000;
          if (commAmt > 0) {
            await conn.execute(
              `INSERT INTO gateway_agent_commissions
                 (agent_id, merchant_id, payout_task_id, task_no, transaction_amount, merchant_rate, agent_cost_rate, commission_amount)
               VALUES (?, ?, ?, ?, ?, ?, ?, ?)`,
              [am.agent_id, task.merchant_id, taskId, task.task_no,
               Number(task.amount || 0), merchantRate, costRate, commAmt]
            );
            await conn.execute(
              `UPDATE gateway_agents SET unsettled_commission=unsettled_commission+?, updated_at=NOW() WHERE id=?`,
              [commAmt, am.agent_id]
            );
          }
        }
      }
    } catch (err) {
      console.error(`[finalize#${taskId}] agent commission failed:`, err.message);
    }
  }
}

/**
 * Fire merchant notify_url callback for a completed payout task (success or failed).
 * Call this AFTER committing the transaction so DB is consistent when merchant polls back.
 * Never throws.
 */
async function notifyPayoutResult(task) {
  if (!task?.notify_url) return;
  sendPayoutCallback(task).catch(() => {});
}

module.exports = { finalizeSuccess, notifyPayoutResult };
