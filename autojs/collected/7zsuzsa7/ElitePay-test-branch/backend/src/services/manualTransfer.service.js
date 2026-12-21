'use strict';

const protocolBalance = require('./protocolBalance.service');

function toJson(value) {
  if (value == null) return null;
  return typeof value === 'string' ? value : JSON.stringify(value);
}

function parseReceipt(value) {
  if (!value) return null;
  if (typeof value === 'object') return value;
  try { return JSON.parse(value); } catch { return null; }
}

function mergeReceipt(value, patch) {
  const base = parseReceipt(value) || {};
  return toJson({ ...base, ...patch });
}

function normalizeStatus(status) {
  const s = String(status || '').trim().toLowerCase();
  if (['completed', 'complete', 'success', 'successful', 'done', 'paid', 'posted', 'approved', 'confirmed', '1'].includes(s)) return 'success';
  if (['failed', 'cancelled', 'canceled', 'error', 'fail', 'rejected', 'expired', 'timeout', 'timedout', '2'].includes(s)) return 'failed';
  return 'processing';
}

async function saveManualTransfer(db, transfer) {
  const protocolAccountId = Number(transfer.protocolAccountId);
  const orderNo = transfer.orderNo || null;
  const receiverNo = transfer.receiverNo || '';
  const receiverName = transfer.receiverName || null;
  const amount = transfer.amount;
  const fee = transfer.fee ?? null;
  const total = transfer.total ?? null;
  const status = normalizeStatus(transfer.status || 'success');
  const receiptJson = toJson(transfer.receipt);
  const operatorUserId = transfer.operatorUserId ?? null;

  if (!protocolAccountId || amount == null) {
    throw new Error('protocolAccountId and amount are required');
  }

  if (orderNo) {
    const [existing] = await db.execute(
      `SELECT id FROM gpo_manual_transfers
        WHERE protocol_account_id=? AND order_no=?
        ORDER BY id ASC
        LIMIT 1`,
      [protocolAccountId, orderNo]
    );
    if (existing.length) {
      await db.execute(
        `UPDATE gpo_manual_transfers
            SET receiver_no=?,
                receiver_name=?,
                amount=?,
                fee=?,
                total=?,
                status=IF(LOWER(status)='success' AND ?<>'success', status, ?),
                gpo_receipt_json=?,
                operator_user_id=COALESCE(?, operator_user_id)
          WHERE id=?`,
        [receiverNo, receiverName, amount, fee, total, status, status, receiptJson, operatorUserId, existing[0].id]
      );
      return { id: existing[0].id, updated: true };
    }

    const [pendingNoRef] = await db.execute(
      `SELECT id FROM gpo_manual_transfers
        WHERE protocol_account_id=?
          AND (order_no IS NULL OR order_no='')
          AND LOWER(status)='processing'
          AND receiver_no=?
          AND ABS(amount - ?) < 0.01
          AND created_at > DATE_SUB(NOW(), INTERVAL 24 HOUR)
        ORDER BY id ASC
        LIMIT 1`,
      [protocolAccountId, receiverNo, amount]
    );
    if (pendingNoRef.length) {
      await db.execute(
        `UPDATE gpo_manual_transfers
            SET order_no=?,
                receiver_name=?,
                fee=?,
                total=?,
                status=IF(LOWER(status)='success' AND ?<>'success', status, ?),
                gpo_receipt_json=?,
                operator_user_id=COALESCE(?, operator_user_id)
          WHERE id=?`,
        [orderNo, receiverName, fee, total, status, status, receiptJson, operatorUserId, pendingNoRef[0].id]
      );
      return { id: pendingNoRef[0].id, updated: true, matched_no_ref: true };
    }
  }

  const [result] = await db.execute(
    `INSERT INTO gpo_manual_transfers
       (protocol_account_id, order_no, receiver_no, receiver_name, amount, fee, total, status, gpo_receipt_json, operator_user_id)
     VALUES (?,?,?,?,?,?,?,?,?,?)`,
    [protocolAccountId, orderNo, receiverNo, receiverName, amount, fee, total, status, receiptJson, operatorUserId]
  );
  return { id: result.insertId, inserted: true };
}

/**
 * Pa-Cash Out income: when a cash-out order completes, the order amount AND
 * the convenience fee both land on the protocol account, so credit
 * amount + fee to the platform balance. The ledger ref
 * (manual_cashout / transfer id) makes this idempotent — a transfer is
 * credited exactly once no matter how many paths confirm it.
 *
 * @returns {Promise<boolean>} true if a credit was written
 */
async function creditCashOutSuccess(db, transferId) {
  const [[t]] = await db.execute(
    `SELECT id, protocol_account_id, order_no, amount, fee, total, status, gpo_receipt_json
       FROM gpo_manual_transfers
      WHERE id=? LIMIT 1`,
    [transferId]
  );
  if (!t || t.status !== 'success') return false;

  const receipt = parseReceipt(t.gpo_receipt_json);
  const isCashOut = receipt?._type === 'cashout' || receipt?.productName === 'GCASHOUT';
  if (!isCashOut) return false;

  // ── 严格到账闸门 ──────────────────────────────────────────────────────────
  // 平台余额入账必须有 GPO 底层订单确认(order_no 存在且底层订单状态为成功)。
  // 短信确认/提交回执都不算数:短信只证明钱离开了卡,不证明到了这个账号;
  // 提交回执可能是误报。没有底层订单佐证的单留给同步 job 拿到证据后再入账,
  // 或走「待人工确认」人工入账(confirmReviewCredit 不经此闸门,由操作员判断)。
  if (!t.order_no) {
    console.log(`[manualTransfer] cash-out #${t.id} success but no order_no — credit deferred until GPO order confirms`);
    return false;
  }
  const [[gpoOrder]] = await db.execute(
    `SELECT status FROM gpo_account_orders WHERE protocol_account_id=? AND order_no=? LIMIT 1`,
    [t.protocol_account_id, t.order_no]
  );
  if (!gpoOrder || normalizeStatus(gpoOrder.status) !== 'success') {
    console.log(`[manualTransfer] cash-out #${t.id} order ${t.order_no} not GPO-confirmed (${gpoOrder ? gpoOrder.status : 'no order row'}) — credit deferred`);
    return false;
  }

  // GPO 代收:这笔 Pa Cash Out 是某代收订单的底层出款,已成功 → 触发代收订单上分/回调。
  // 走懒加载 require 避免与 deposit.service 形成加载期循环依赖;markDepositSuccess 幂等,重复触发无害。
  // 注意:即便本函数因平台余额已入账(ledger dup)提前 return,代收侧仍由 depositStatusSync 兜底。
  if (receipt?.source_type === 'gateway_deposit') {
    const depOrderId = receipt.deposit_order_id || null;
    if (depOrderId) {
      try {
        const depositService = require('./deposit.service');
        await depositService.markDepositSuccess(Number(depOrderId), { via: 'gpo_status', actor: 'system:cashout-credit', attemptId: receipt.deposit_attempt_id });
      } catch (e) {
        console.error('[manualTransfer] deposit markDepositSuccess hook failed:', e.message);
      }
    }
  }

  const [[dup]] = await db.execute(
    `SELECT id FROM protocol_account_ledger WHERE ref_type='manual_cashout' AND ref_id=? LIMIT 1`,
    [t.id]
  );
  if (dup) return false;

  const credit = t.total != null ? Number(t.total) : Number(t.amount || 0) + Number(t.fee || 0);
  if (!(credit > 0)) return false;

  await protocolBalance.recordMovement(db, {
    accountId: t.protocol_account_id,
    direction: 'in',
    changeType: 'topup',
    amount: credit,
    refType: 'manual_cashout',
    refId: t.id,
    remark: `Pa-Cash Out ${t.order_no || ''} 成功入账（金额+手续费）`,
  });
  console.log(`[manualTransfer] cash-out #${t.id} (${t.order_no || 'no-order-no'}) credited ${credit} to account#${t.protocol_account_id}`);
  return true;
}

async function confirmCashOutBySms(db, transferId, sms) {
  const [[t]] = await db.execute(
    `SELECT id, protocol_account_id, order_no, amount, fee, total, status, gpo_receipt_json
       FROM gpo_manual_transfers
      WHERE id=? LIMIT 1`,
    [transferId]
  );
  if (!t) return false;

  // 兜底闸门:GPO 明确拒单(什么都没提交)或底层订单已确认失败的单,
  // 不允许被短信确认翻成 success —— 钱不可能是这笔单收的,强行翻会
  // 造成「失败的内充显示成功」+ 双记账。留给人工核对。
  const receipt0 = parseReceipt(t.gpo_receipt_json);
  if (receipt0?.submit_failed) {
    console.warn(`[manualTransfer] transfer#${t.id} submit_failed, refuse SMS confirm (inbox#${sms?.id || '-'})`);
    return false;
  }
  if (t.order_no) {
    const [[o]] = await db.execute(
      `SELECT status FROM gpo_account_orders
        WHERE protocol_account_id=? AND order_no=? LIMIT 1`,
      [t.protocol_account_id, t.order_no]
    );
    if (o && normalizeStatus(o.status) === 'failed') {
      console.warn(`[manualTransfer] transfer#${t.id} order ${t.order_no} GPO-failed, refuse SMS confirm (inbox#${sms?.id || '-'})`);
      return false;
    }
  }

  const amount = Number(t.amount || 0);
  const fee = t.fee != null ? Number(t.fee) : Math.round(amount * 0.02 * 100) / 100;
  const total = t.total != null ? Number(t.total) : amount + fee;
  const receiptJson = mergeReceipt(t.gpo_receipt_json, {
    _type: 'cashout',
    productName: 'GCASHOUT',
    sms_confirmed: true,
    sms_inbox_id: sms?.id || null,
    sms_ref: sms?.parsed_ref || null,
    sms_amount: sms?.parsed_amount != null ? Number(sms.parsed_amount) : null,
    sms_received_at: sms?.received_at || null,
  });

  await db.execute(
    `UPDATE gpo_manual_transfers
        SET gcash_inbox_id=COALESCE(gcash_inbox_id, ?),
            status='success',
            fee=COALESCE(fee, ?),
            total=COALESCE(total, ?),
            gpo_receipt_json=?,
            updated_at=NOW()
      WHERE id=?`,
    [sms?.id || null, fee, total, receiptJson, transferId]
  );

  await creditCashOutSuccess(db, transferId);
  return true;
}

module.exports = { parseReceipt, saveManualTransfer, creditCashOutSuccess, confirmCashOutBySms, normalizeStatus };
