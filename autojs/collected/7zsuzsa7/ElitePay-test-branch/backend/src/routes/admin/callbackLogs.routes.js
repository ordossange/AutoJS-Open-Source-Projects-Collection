const router  = require('express').Router();
const https   = require('https');
const http    = require('http');
const { URL } = require('url');
const db      = require('../../config/db');
const adminAuth = require('../../middleware/adminAuth');

router.use(adminAuth);

router.get('/', async (req, res) => {
  const { merchant_id, order_no, success, date_from, date_to, page = 1, page_size = 50 } = req.query;
  const limit  = Math.min(Number(page_size) || 50, 200);
  const offset = (Math.max(Number(page) || 1, 1) - 1) * limit;
  const where = []; const params = [];

  if (merchant_id)         { where.push('c.merchant_id=?'); params.push(merchant_id); }
  if (order_no)            { where.push('c.order_no LIKE ?'); params.push(`%${order_no}%`); }
  if (success !== undefined && success !== '') {
    where.push('c.success=?'); params.push(success === 'true' || success === '1' ? 1 : 0);
  }
  if (date_from) { where.push('c.created_at>=?'); params.push(date_from + ' 00:00:00'); }
  if (date_to)   { where.push('c.created_at<=?'); params.push(date_to   + ' 23:59:59'); }

  const w = where.length ? 'WHERE ' + where.join(' AND ') : '';
  try {
    const [[{ total }]] = await db.query(
      `SELECT COUNT(*) AS total FROM gateway_callbacks c ${w}`, params
    );
    const [rows] = await db.query(
      `SELECT c.*, m.merchant_name
       FROM gateway_callbacks c
       LEFT JOIN gateway_merchants m ON m.id=c.merchant_id
       ${w} ORDER BY c.id DESC LIMIT ? OFFSET ?`,
      [...params, limit, offset]
    );
    res.ok({ list: rows, total, page: Number(page), page_size: limit });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

// Manual retry
router.post('/:id/retry', async (req, res) => {
  try {
    const [rows] = await db.query(
      `SELECT c.*, o.merchant_order_no, o.amount, o.fee_amount, o.net_amount,
              o.status AS order_status, o.currency, o.payer_name, o.receipt_no
       FROM gateway_callbacks c
       JOIN gateway_payment_orders o ON o.id=c.order_id
       WHERE c.id=?`,
      [req.params.id]
    );
    if (!rows[0]) return res.fail('Callback not found', 404);
    const cb = rows[0];

    const payload = JSON.stringify({
      order_no:          cb.order_no,
      merchant_order_no: cb.merchant_order_no,
      amount:            cb.amount,
      fee_amount:        cb.fee_amount,
      net_amount:        cb.net_amount,
      status:            cb.order_status,
      currency:          cb.currency,
      payer_name:        cb.payer_name,
      receipt_no:        cb.receipt_no,
    });

    const result = await new Promise((resolve) => {
      try {
        const u = new URL(cb.notify_url);
        const mod = u.protocol === 'https:' ? https : http;
        const reqOpts = {
          hostname: u.hostname,
          port: u.port || (u.protocol === 'https:' ? 443 : 80),
          path: u.pathname + u.search,
          method: 'POST',
          headers: { 'Content-Type': 'application/json', 'Content-Length': Buffer.byteLength(payload) },
          timeout: 10000,
        };
        const r = mod.request(reqOpts, (resp) => {
          let body = '';
          resp.on('data', d => { body += d; });
          resp.on('end', () => resolve({ status: resp.statusCode, body, success: resp.statusCode === 200 }));
        });
        r.on('error', e => resolve({ status: 0, body: '', error: e.message, success: false }));
        r.on('timeout', () => { r.destroy(); resolve({ status: 0, body: '', error: 'timeout', success: false }); });
        r.write(payload);
        r.end();
      } catch (e) {
        resolve({ status: 0, body: '', error: e.message, success: false });
      }
    });

    await db.query(
      `UPDATE gateway_callbacks
       SET response_status=?, response_body=?, success=?, error_message=?,
           request_body=?, created_at=NOW()
       WHERE id=?`,
      [result.status, result.body?.slice(0, 2000) || null,
       result.success ? 1 : 0,
       result.error || null,
       payload,
       cb.id]
    );

    await db.query(
      `UPDATE gateway_payment_orders
       SET callback_status=?, callback_attempts=callback_attempts+1, last_callback_at=NOW()
       WHERE id=?`,
      [result.success ? 'success' : 'failed', cb.order_id]
    );

    res.ok({ success: result.success, response_status: result.status, error: result.error });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

module.exports = router;
