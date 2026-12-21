'use strict';

/**
 * CASHOUT 回复"已提交(submitted)"的确认超时清扫。
 *
 * 方案一(业务闭环):客户端上报发送成功只标 submitted,真正的成功由
 * 「同卡同 ref 的 GCash 成功确认短信」(gcashSms.matchCashoutConfirm,ingest 内联)
 * 或本 job 的订单佐证闭环。提交超过 TIMEOUT_MIN 分钟两个信号都没来 →
 * 标 failed + Telegram 告警,操作员可在页面重试;晚到的确认短信仍会把
 * failed 行翻回 replied 并补记账(confirmReplyDelivered 接受 failed 态)。
 */

const pool = require('../config/db');
const gcashSms = require('../services/gcashSms.service');
const telegramNotify = require('../services/telegramNotify.service');

const INTERVAL_MS = Number(process.env.GCASH_REPLY_SWEEP_INTERVAL_MS || 60_000);
const TIMEOUT_MIN = Number(process.env.GCASH_REPLY_CONFIRM_TIMEOUT_MIN || 10);

// 号码归一化为末 10 位(与 gcashSms.service 同口径)
function normMobile10(s) {
  const d = String(s || '').replace(/\D/g, '');
  return d.length >= 10 ? d.slice(-10) : (d || null);
}

/** 佐证 2:绑定账号有一笔成功的 GCASHOUT 手动订单能对上(金额一致+收款号一致+提交前后时间窗)。 */
async function orderCorroborates(m) {
  const [[num]] = await pool.query(
    `SELECT gpo_account_id FROM gcash_sms_numbers WHERE ${m.iccid ? 'iccid=?' : 'sim_number=?'} LIMIT 1`,
    [m.iccid || m.sim_number]
  );
  if (!num?.gpo_account_id) return false;
  const [cands] = await pool.query(
    `SELECT id, receiver_no FROM gpo_manual_transfers
      WHERE protocol_account_id=? AND LOWER(status)='success'
        AND ABS(amount-?)<0.01
        AND gpo_receipt_json LIKE '%GCASHOUT%'
        AND gpo_receipt_json NOT LIKE '%gateway_deposit%'
        AND (gcash_inbox_id IS NULL OR gcash_inbox_id=?)
        AND updated_at >= DATE_SUB(?, INTERVAL 10 MINUTE)
      ORDER BY id ASC LIMIT 10`,
    [num.gpo_account_id, Number(m.parsed_amount) || 0, m.id, m.submitted_at]
  );
  const cardKey = normMobile10(m.sim_number);
  if (!cardKey) return cands.length > 0;
  return cands.some(c => normMobile10(c.receiver_no) === cardKey);
}

async function sweepOnce() {
  const [rows] = await pool.query(
    `SELECT id, iccid, sim_number, parsed_amount, parsed_ref, submitted_at
       FROM gcash_sms_inbox
      WHERE msg_type='topup' AND reply_status='submitted'
        AND submitted_at IS NOT NULL
        AND submitted_at < DATE_SUB(NOW(), INTERVAL ? MINUTE)
      ORDER BY id ASC LIMIT 50`,
    [TIMEOUT_MIN]
  );
  for (const m of rows) {
    try {
      if (await orderCorroborates(m)) {
        await gcashSms.confirmReplyDelivered(m.id, 'order');
        continue;
      }
      const [r] = await pool.query(
        `UPDATE gcash_sms_inbox
            SET reply_status='failed', error='已提交但超时未收到 GCash 成功确认短信'
          WHERE id=? AND reply_status='submitted'`,
        [m.id]
      );
      if (!r.affectedRows) continue;  // 并发中已被确认短信闭环
      await gcashSms.refreshPendingByIccid(m.iccid, m.sim_number).catch(() => {});
      console.warn(`[gcashReplySweep] inbox#${m.id} 提交${TIMEOUT_MIN}分钟未确认 → 标失败`);
      telegramNotify.notifyAdmin('gcash_reply_unconfirmed',
        `⚠️ CASHOUT 回复未确认\n卡 ${m.sim_number || m.iccid} · ₱${m.parsed_amount}\n原因: 提交${TIMEOUT_MIN}分钟无 GCash 确认短信,已标失败`
      ).catch(() => {});
    } catch (e) {
      console.warn(`[gcashReplySweep] inbox#${m.id}:`, e.message);
    }
  }
}

function start() {
  console.log(`[gcashReplySweep] started, timeout=${TIMEOUT_MIN}min, every ${INTERVAL_MS / 1000}s`);
  setInterval(() => sweepOnce().catch(e => console.error('[gcashReplySweep] error:', e.message)), INTERVAL_MS);
  setTimeout(() => sweepOnce().catch(() => {}), 20_000);
}

module.exports = { start, sweepOnce };
