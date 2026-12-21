'use strict';
const crypto = require('crypto');
const pool = require('../config/db');
const { makeSign } = require('../utils/hmac');
const webhook = require('../utils/safeWebhook');
const money = v => v == null ? '' : Number(v).toFixed(2);
const MAX_ATTEMPTS = 8;

async function enqueue(db, orderId, eventKey) {
  const [[o]] = await db.execute(`SELECT o.*,m.api_secret FROM gateway_deposit_orders o
    JOIN gateway_merchants m ON m.id=o.merchant_id WHERE o.id=?`, [orderId]);
  if (!o?.notify_url || !['success','failed','expired','cancelled'].includes(o.status)) return;
  // Preserve the merchant signature contract; no secret is persisted in the outbox.
  const fields = { order_no:o.order_no, merchant_order_no:o.merchant_order_no, status:o.status,
    amount:money(o.amount),fee_mode:o.fee_mode || '',cashout_amount:money(o.cashout_amount),
    customer_pay_amount:money(o.customer_pay_amount),credited_amount:money(o.credited_amount),
    merchant_fee:money(o.merchant_fee),settle_amount:money(o.settle_amount),currency:o.currency,
    paid_at:o.paid_at ? new Date(o.paid_at).toISOString() : '' };
  const payload = { ...fields, sign:makeSign(fields,o.api_secret) };
  await db.execute(`INSERT INTO gateway_deposit_callbacks (order_id,event_key,notify_url,payload_json)
    VALUES (?,?,?,?) ON DUPLICATE KEY UPDATE notify_url=VALUES(notify_url),payload_json=VALUES(payload_json)`, [orderId,eventKey,o.notify_url,JSON.stringify(payload)]);
}

async function deliver(id, force = false) {
  const token = crypto.randomBytes(16).toString('hex');
  const [claim] = await pool.execute(`UPDATE gateway_deposit_callbacks SET lease_token=?,lease_until=DATE_ADD(NOW(),INTERVAL 30 SECOND),status='sending'
    WHERE id=? AND (lease_until IS NULL OR lease_until<NOW())
    ${force ? '' : "AND status IN ('pending','failed','sending') AND next_retry_at<=NOW() AND attempts<8"}`,
  [token,id]);
  if (!claim.affectedRows) return false;
  const [[event]] = await pool.execute('SELECT * FROM gateway_deposit_callbacks WHERE id=? AND lease_token=?', [id,token]);
  let result;
  try {
    result = await webhook.post(event.notify_url, JSON.parse(event.payload_json));
  } catch (err) {
    // Treat transport failures like any other failed delivery so the lease is
    // cleared, the attempt is counted, and the scheduler can retry with backoff.
    result = { status: 0, body: String(err?.message || 'Callback transport failed') };
  }
  const ok = result.status >= 200 && result.status < 300;
  const n = Number(event.attempts) + 1;
  const delay = Math.min(3600, 60 * (2 ** Math.min(n - 1, 6)));
  const conn = await pool.getConnection();
  try {
    await conn.beginTransaction();
    const [updated] = await conn.execute(`UPDATE gateway_deposit_callbacks SET status=?,attempts=attempts+1,
      last_error=?,next_retry_at=DATE_ADD(NOW(),INTERVAL ? SECOND),sent_at=IF(?,NOW(),sent_at),lease_until=NULL,lease_token=NULL
      WHERE id=? AND lease_token=?`, [ok?'success':'failed',ok?null:String(result.body).slice(0,512),delay,ok,id,token]);
    if (updated.affectedRows) {
      // Serialize with state transitions; an older callback must not overwrite newer event summary.
      await conn.execute('SELECT id FROM gateway_deposit_orders WHERE id=? FOR UPDATE', [event.order_id]);
      const [[latest]] = await conn.execute('SELECT id FROM gateway_deposit_callbacks WHERE order_id=? ORDER BY id DESC LIMIT 1', [event.order_id]);
      if (Number(latest.id) === Number(id)) await conn.execute(`UPDATE gateway_deposit_orders SET notify_status=?,notify_count=?,notify_last_error=? WHERE id=?`,
        [ok?'success':'failed',n,ok?null:String(result.body).slice(0,500),event.order_id]);
      await conn.execute(`INSERT INTO gateway_deposit_order_logs (order_id,action,message,payload_json,actor_type)
        VALUES (?,'callback',?,?,'system')`, [event.order_id,`Callback ${ok?'ok':'failed'} http=${result.status}`,
        JSON.stringify({ event_id:id,attempt:n,exhausted:!ok && n>=MAX_ATTEMPTS,status:result.status })]);
    }
    await conn.commit();
  } catch (err) { await conn.rollback(); throw err; }
  finally { conn.release(); }
  return ok;
}

async function ensureLegacyEvent(orderId) {
  const conn = await pool.getConnection();
  try {
    await conn.beginTransaction();
    const [[o]] = await conn.execute('SELECT * FROM gateway_deposit_orders WHERE id=? FOR UPDATE',[orderId]);
    const [[exists]] = await conn.execute('SELECT id FROM gateway_deposit_callbacks WHERE order_id=? LIMIT 1',[orderId]);
    if (o && !exists) await enqueue(conn,orderId,`legacy:${orderId}:${o.status}`);
    await conn.commit();
  } catch (err) { await conn.rollback(); throw err; }
  finally { conn.release(); }
}
async function sendForOrder(orderId, { force = false } = {}) {
  await ensureLegacyEvent(orderId);
  const [[event]] = await pool.execute('SELECT id FROM gateway_deposit_callbacks WHERE order_id=? ORDER BY id DESC LIMIT 1',[orderId]);
  return event ? deliver(event.id,force) : false;
}
async function retryDue(limit = 20) {
  const safeLimit = Math.max(1,Math.min(100,Number(limit)||20));
  const [legacy] = await pool.execute(`SELECT o.id FROM gateway_deposit_orders o
    WHERE o.notify_status IN ('pending','failed') AND o.status IN ('success','failed','expired','cancelled')
    AND NOT EXISTS (SELECT 1 FROM gateway_deposit_callbacks c WHERE c.order_id=o.id) LIMIT ${safeLimit}`);
  for (const o of legacy) await ensureLegacyEvent(o.id);
  const [rows] = await pool.execute(`SELECT id FROM gateway_deposit_callbacks
    WHERE status IN ('pending','failed','sending') AND attempts<8 AND next_retry_at<=NOW()
    AND (lease_until IS NULL OR lease_until<NOW()) ORDER BY next_retry_at,id LIMIT ${safeLimit}`);
  for (const row of rows) await deliver(row.id);
  return rows.length;
}
module.exports = { enqueue,deliver,sendForOrder,retryDue };
