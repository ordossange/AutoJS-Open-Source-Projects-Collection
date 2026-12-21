'use strict';

/**
 * 商户沙盒环境:沙盒订单的终态模拟(做法对齐 PGPAY)。
 *
 * 原则:沙盒单绝不动真实资金 —— 不冻结/扣减商户余额、不走路由、不发 GPO、
 * 不写协议账号账本;只改订单状态并发真实签名的商户回调,供商户联调
 * 签名/建单/查单/回调/状态流转。
 */

const pool = require('../config/db');
const { writeTaskLog } = require('./taskLogService');
const { sendPayoutCallback } = require('../utils/payoutCallback');
const depositAmount = require('./depositAmount.service');

const DEPOSIT_TERMINAL = ['success', 'failed', 'expired', 'cancelled', 'manual'];

/**
 * 结束一笔沙盒代付任务(success/failed),并发商户回调。幂等:非沙盒/已终态不动。
 * @returns {Promise<boolean>} 是否发生了状态翻转
 */
async function finishSandboxPayout(taskId, result, { actorType = 'system', actorId = null, message = null } = {}) {
  const ok = result === 'success';
  const [upd] = await pool.execute(
    `UPDATE gateway_payout_tasks
        SET status=?, result_message=?, finished_at=NOW(), updated_at=NOW()
      WHERE id=? AND environment='sandbox' AND status IN ('pending','processing','running')`,
    [ok ? 'success' : 'failed',
     message || (ok ? 'Sandbox simulated success' : 'Sandbox simulated failure'),
     taskId]
  );
  if (!upd.affectedRows) return false;
  await writeTaskLog(pool, taskId, ok ? 'status_success' : 'status_failed',
    `Sandbox simulate ${result}`, { sandbox: true }, actorType, actorId).catch(() => {});
  const [[task]] = await pool.execute(`SELECT * FROM gateway_payout_tasks WHERE id=? LIMIT 1`, [taskId]);
  if (task?.notify_url) {
    await sendPayoutCallback(task).catch(e => console.error(`[sandbox] payout#${taskId} callback failed:`, e.message));
  }
  console.log(`[sandbox] payout task#${taskId} simulated ${result}`);
  return true;
}

/**
 * 结束一笔沙盒代收订单(success/failed),补齐金额快照字段并发商户回调。
 * 不动商户余额(gateway_merchant_balances)。
 * @returns {Promise<{ok:boolean, reason?:string}>}
 */
async function finishSandboxDeposit(orderId, result, { actorType = 'system', actorId = null } = {}) {
  const deposit = require('./deposit.service');
  const callbacks = require('./depositCallback.service');
  const conn = await pool.getConnection();
  try {
    await conn.beginTransaction();
    const [[o]] = await conn.execute('SELECT * FROM gateway_deposit_orders WHERE id=? FOR UPDATE',[orderId]);
    if (!o || o.environment !== 'sandbox') { await conn.rollback(); return {ok:false,reason:'not_sandbox'}; }
    if (DEPOSIT_TERMINAL.includes(o.status)) { await conn.rollback(); return {ok:false,reason:'terminal'}; }
    if (result === 'success') {
      const rate = await deposit.getMerchantFeeRate(o.merchant_id);
      const q = depositAmount.compute(o.amount,o.fee_mode === 'fit_balance'?'fit_balance':'full_credit',rate);
      await conn.execute(`UPDATE gateway_deposit_orders SET status='success',paid_at=NOW(),fee_mode=COALESCE(fee_mode,'full_credit'),
        cashout_amount=?,cashout_fee=?,customer_pay_amount=?,credited_amount=?,merchant_fee=?,settle_amount=?,
        notify_status=IF(notify_url IS NULL OR notify_url='', 'none','pending') WHERE id=?`,
      [q.cashout_amount,q.cashout_fee,q.customer_pay_amount,q.credited_amount,q.merchant_fee,q.settle_amount,orderId]);
    } else {
      await conn.execute(`UPDATE gateway_deposit_orders SET status='failed',notify_status=IF(notify_url IS NULL OR notify_url='', 'none','pending') WHERE id=?`,[orderId]);
    }
    await conn.execute(`INSERT INTO gateway_deposit_order_logs (order_id,action,message,payload_json,actor_type,actor_id)
      VALUES (?,?,?,?,?,?)`,[orderId,result,`Sandbox simulated ${result}`,JSON.stringify({sandbox:true}),actorType,actorId?String(actorId):null]);
    await callbacks.enqueue(conn,orderId,`sandbox:${orderId}:${result}`);
    await conn.commit();
  } catch (err) { await conn.rollback(); throw err; }
  finally { conn.release(); }
  await deposit.fireCallback(orderId).catch(() => {});
  return {ok:true};
}

module.exports = { finishSandboxPayout, finishSandboxDeposit };
