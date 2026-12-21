'use strict';

const success = s => ['completed','complete','success','successful','done','paid','posted','approved','confirmed','1'].includes(String(s || '').trim().toLowerCase());
const failed = s => ['failed','cancelled','canceled','error','fail','rejected','expired','2'].includes(String(s || '').trim().toLowerCase());
const mobile = s => String(s || '').replace(/\D/g, '').slice(-10);
const cents = v => v == null || v === '' || !Number.isFinite(Number(v)) ? null : Math.round(Number(v) * 100);

// Fail closed: a transport receipt or an SMS is not proof of arrival.
async function inspect(db, attempt) {
  let orderNo = attempt.cashout_order_no;
  if (attempt.manual_transfer_id) {
    const [[mt]] = await db.execute('SELECT * FROM gpo_manual_transfers WHERE id=?', [attempt.manual_transfer_id]);
    let receipt;
    try { receipt = JSON.parse(mt?.gpo_receipt_json || '{}'); } catch { receipt = {}; }
    if (!mt || Number(mt.protocol_account_id) !== Number(attempt.gpo_account_id)
        || Number(receipt.deposit_attempt_id) !== Number(attempt.id)
        || Number(receipt.deposit_order_id) !== Number(attempt.deposit_order_id)
        || (orderNo && mt.order_no && orderNo !== mt.order_no)) {
      return { ok: false, code: 'EVIDENCE_MISMATCH' };
    }
    orderNo = orderNo || mt.order_no;
  }
  if (!orderNo) return { ok: false, code: 'AWAITING_EVIDENCE' };
  const [[go]] = await db.execute(
    'SELECT * FROM gpo_account_orders WHERE protocol_account_id=? AND order_no=?',
    [attempt.gpo_account_id, orderNo]);
  if (!go) return { ok: false, code: 'AWAITING_EVIDENCE' };
  if (cents(go.amount) !== cents(attempt.cashout_amount) || cents(go.amount) == null
      || mobile(go.receiver_no).length !== 10 || mobile(go.receiver_no) !== mobile(attempt.customer_mobile)
      || (go.order_type && !/cash.?out/i.test(go.order_type))) {
    return { ok: false, code: 'EVIDENCE_MISMATCH', orderNo };
  }
  if (failed(go.status)) return { ok: false, code: 'GPO_FAILED', orderNo };
  if (!success(go.status)) return { ok: false, code: 'AWAITING_EVIDENCE', orderNo };
  const received = cents(go.total) ?? (cents(go.fee) == null ? null : cents(go.amount) + cents(go.fee));
  if (received == null || received !== cents(attempt.customer_pay_amount)) {
    return { ok: false, code: 'AMOUNT_MISMATCH', orderNo };
  }
  return { ok: true, orderNo };
}

async function recordIssue(db, orderId, attemptId, code, detail) {
  await db.execute(`INSERT INTO gateway_deposit_issues (order_id,attempt_id,code,detail)
    VALUES (?,?,?,?) ON DUPLICATE KEY UPDATE detail=VALUES(detail)`,
  [orderId, attemptId, code, String(detail).slice(0, 512)]);
}

module.exports = { inspect, recordIssue, success, failed };
