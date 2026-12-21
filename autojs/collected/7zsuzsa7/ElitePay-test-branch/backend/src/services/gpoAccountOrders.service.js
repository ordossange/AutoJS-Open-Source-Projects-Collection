'use strict';

/**
 * Persist underlying GPO orders (from getOrders / myKitaOrders) for reconciliation.
 * Normalizes the GPO record (field names vary) and upserts by (account, order_no),
 * so repeated fetches / scheduled syncs never duplicate rows.
 */

const pool = require('../config/db');
const manualTransfer = require('./manualTransfer.service');

function pick(o, keys) {
  for (const k of keys) {
    if (o[k] != null && o[k] !== '') return o[k];
  }
  return null;
}

function num(v) {
  if (v == null || v === '') return null;
  const n = Number(String(v).replace(/[^0-9.\-]/g, ''));
  return Number.isFinite(n) ? n : null;
}

// Canonical key for a PH mobile: the last 10 digits (the national number),
// which is identical across 09XXXXXXXXX / 639XXXXXXXXX / +63 formats.
// Shorter strings (masked numbers) keep their digits and simply won't match.
function mobileKey(v) {
  const d = String(v || '').replace(/\D/g, '');
  return d.length >= 10 ? d.slice(-10) : d;
}

// GPO returns the order list in different shapes depending on endpoint/version.
function extractList(raw) {
  if (Array.isArray(raw)) return raw;
  if (!raw || typeof raw !== 'object') return [];
  // myKitaOrders returns the list under `orders`; other shapes use records/list/rows.
  return raw.orders || raw.records || raw.list || raw.rows
      || raw.data?.orders || raw.data?.records || raw.data?.list || raw.data?.rows
      || (Array.isArray(raw.data) ? raw.data : [])
      || [];
}

function normalize(o) {
  if (!o || typeof o !== 'object') return null;
  const orderNo = pick(o, ['orderNo', 'order_no', 'orderId', 'id']);
  if (!orderNo) return null;

  const payDate = pick(o, ['payDate', 'transDate', 'createDate', 'date', 'orderDate']);
  const payTime = pick(o, ['payTime', 'transTime', 'time']);
  let order_at = null;
  if (payDate) {
    // GPO times are Manila wall-clock with no timezone. Pin to +08:00 so the stored
    // instant is correct regardless of the server's own timezone.
    const str = String(payTime ? `${payDate} ${payTime}` : payDate);
    let d = new Date(`${str} GMT+0800`);
    if (isNaN(d.getTime())) d = new Date(str); // fallback if the suffix isn't parseable
    if (!isNaN(d.getTime())) order_at = d;
  }

  return {
    order_no:      String(orderNo),
    order_type:    pick(o, ['type', 'orderType', 'transType', 'productName']),
    amount:        num(pick(o, ['transAmount', 'amount', 'money'])),
    fee:           num(pick(o, ['convenienceFee', 'fee', 'serviceFee'])),
    total:         num(pick(o, ['totalAmount', 'total', 'money'])),
    status:        pick(o, ['status', 'statusName', 'state', 'dealStatus', 'orderStatus', 'transactionStatus', 'resultStatus']),
    receiver_no:   pick(o, ['firstField', 'accountNumber', 'customerMobile', 'receiverNo', 'mobile']),
    receiver_name: pick(o, ['identifier', 'accountName', 'secondField', 'receiverName']),
    order_at,
    raw_json:      JSON.stringify(o),
  };
}

/**
 * Map a raw GPO order status to the gpo_manual_transfers status enum.
 * Unknown values stay 'processing'.
 */
function mapGpoStatus(status) {
  const s = String(status || '').trim().toLowerCase();
  if (['completed', 'complete', 'success', 'successful', 'done', 'paid', 'posted', 'approved', 'confirmed', '1'].includes(s)) return 'success';
  if (['failed', 'cancelled', 'canceled', 'error', 'fail', 'rejected', 'expired', '2'].includes(s)) return 'failed';
  return 'processing';
}

/**
 * Upsert all orders from a getOrders() response for one account.
 * @returns {Promise<number>} number of rows upserted
 */
async function upsertOrders(accountId, raw) {
  const list = extractList(raw);
  let saved = 0;
  for (const o of list) {
    const n = normalize(o);
    if (!n) continue;
    await pool.execute(
      `INSERT INTO gpo_account_orders
         (protocol_account_id, order_no, order_type, amount, fee, total, status,
          receiver_no, receiver_name, order_at, raw_json, synced_at)
       VALUES (?,?,?,?,?,?,?,?,?,?,?,NOW())
       ON DUPLICATE KEY UPDATE
         order_type=VALUES(order_type), amount=VALUES(amount), fee=VALUES(fee),
         total=VALUES(total), status=VALUES(status), receiver_no=VALUES(receiver_no),
         receiver_name=VALUES(receiver_name), order_at=VALUES(order_at),
         raw_json=VALUES(raw_json), synced_at=NOW()`,
      [accountId, n.order_no, n.order_type, n.amount, n.fee, n.total, n.status,
       n.receiver_no, n.receiver_name, n.order_at, n.raw_json]
    );
    saved++;

    // Sync status of matching manual transfers if they are in 'processing' status
    if (n.order_no) {
      const mappedStatus = mapGpoStatus(n.status);
      if (mappedStatus !== 'processing') {
        const allowedCurrent = mappedStatus === 'success'
          ? `LOWER(status) IN ('processing','failed')`
          : `LOWER(status)='processing'`;
        try {
          const [flip] = await pool.execute(
            `UPDATE gpo_manual_transfers
                SET status=?, updated_at=NOW()
              WHERE protocol_account_id=? AND order_no=? AND ${allowedCurrent}`,
            [mappedStatus, accountId, n.order_no]
          );
          if (flip.affectedRows === 0 && n.receiver_no && n.amount != null) {
            // Receiver formats differ between what the operator typed
            // (09.../639.../+63...) and what GPO echoes back (11-digit
            // firstField), so compare the significant last-10 digits in JS
            // instead of exact SQL string equality.
            // submit_failed 行(GPO 明确拒单,什么都没提交)绝不能吸附别的订单;
            // processing 优先于 failed(超时判败) —— 纯 id ASC 会让重试场景里
            // 最早的失败行抢走真成功订单,失败单显示成功、成功单反而超时判败。
            // 成功订单还可回填到「已 success(如短信认领)但没有 order_no」的行,
            // 补上底层订单证据后严格入账闸门才会放行。
            const candStatuses = mappedStatus === 'success'
              ? `('processing','success','failed')`
              : `('processing','failed')`;
            const [cands] = await pool.execute(
              `SELECT id, receiver_no, gpo_receipt_json, created_at
                 FROM gpo_manual_transfers
                WHERE protocol_account_id=?
                  AND (order_no IS NULL OR order_no='')
                  AND LOWER(status) IN ${candStatuses}
                  AND gpo_receipt_json NOT LIKE '%submit_failed%'
                  AND ABS(amount - ?) < 0.01
                  AND created_at > DATE_SUB(NOW(), INTERVAL 24 HOUR)
                ORDER BY CASE LOWER(status) WHEN 'processing' THEN 0 WHEN 'success' THEN 1 ELSE 2 END, id ASC`,
              [accountId, n.amount]
            );
            const matching = cands.filter(c => mobileKey(c.receiver_no) && mobileKey(c.receiver_no) === mobileKey(n.receiver_no));
            const eligible = matching.filter(c => {
              const meta = manualTransfer.parseReceipt(c.gpo_receipt_json);
              if (meta?.source_type !== 'gateway_deposit') return true;
              // Without a returned request id, time + amount + mobile must be unique.
              const orderTime = n.order_at?.getTime();
              const submitted = new Date(c.created_at).getTime();
              return orderTime != null && orderTime >= submitted - 5000 && orderTime <= submitted + 30 * 60 * 1000;
            });
            const hasDeposit = matching.some(c => manualTransfer.parseReceipt(c.gpo_receipt_json)?.source_type === 'gateway_deposit');
            const hit = hasDeposit ? (eligible.length === 1 ? eligible[0] : null) : eligible[0];
            if (hit) {
              // Merge the raw GPO order over the stored receipt instead of
              // replacing it: replacing dropped local meta like _type='cashout'
              // (the 手动订单 tab filter) and the precreated/sms markers.
              let base = null;
              try { base = JSON.parse(hit.gpo_receipt_json); } catch {}
              const merged = JSON.stringify({ ...(base || {}), ...o });
              await pool.execute(
                `UPDATE gpo_manual_transfers
                    SET order_no=?,
                        receiver_name=COALESCE(?, receiver_name),
                        fee=COALESCE(?, fee),
                        total=COALESCE(?, total),
                        status=?,
                        gpo_receipt_json=?,
                        updated_at=NOW()
                  WHERE id=? AND (order_no IS NULL OR order_no='')`,
                [n.order_no, n.receiver_name, n.fee, n.total, mappedStatus, merged, hit.id]
              );
            }
          }

          // Cash-out completed → credit amount+fee onto the platform balance
          // (creditCashOutSuccess is a no-op for non-cashout rows and is
          // idempotent via the ledger ref, so re-syncs never double-credit).
          // 不看 changedRows:行可能早已 success(短信认领)但因严格闸门还没入账,
          // 底层订单确认到达的这一刻就是补入账的时机。
          if (mappedStatus === 'success') {
            const [[mt]] = await pool.execute(
              `SELECT id FROM gpo_manual_transfers
                WHERE protocol_account_id=? AND order_no=? AND status='success'
                ORDER BY id ASC LIMIT 1`,
              [accountId, n.order_no]
            );
            if (mt) {
              await manualTransfer.creditCashOutSuccess(pool, mt.id)
                .catch((err) => console.error('[upsertOrders] cash-out credit failed:', err.message));
            }
          }
        } catch (err) {
          console.error('[upsertOrders] manual-transfer status sync failed:', err.message);
        }
      }
    }

    // Backfill the real receiver name onto the 收款账号. We first send a random
    // Filipino name when none is known; GPO resolves the actual GCash holder name
    // and returns it as identifier/accountName (NOT secondField, which echoes what
    // we sent). Only overwrite existing receiver rows — don't create new ones here.
    const realName = pick(o, ['identifier', 'accountName']);
    if (n.receiver_no && realName && String(realName).trim()) {
      await pool.execute(
        `UPDATE gateway_receiver_accounts
            SET account_name=?, updated_at=NOW()
          WHERE account_no=? AND (account_name IS NULL OR account_name <> ?)`,
        [String(realName).trim(), n.receiver_no, String(realName).trim()]
      ).catch(() => {});
    }
  }
  return saved;
}

module.exports = { upsertOrders, extractList, normalize, mapGpoStatus };
