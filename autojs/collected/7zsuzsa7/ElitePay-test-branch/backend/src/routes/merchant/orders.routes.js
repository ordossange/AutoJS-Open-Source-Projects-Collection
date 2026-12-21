const router = require('express').Router();
const db = require('../../config/db');
const merchantAuth = require('../../middleware/merchantAuth');

router.use(merchantAuth);

router.get('/', async (req, res) => {
  const merchantId = req.merchantUser.merchantId;
  const { status, keyword, page = 1, page_size = 20 } = req.query;
  const limit = Math.min(Number(page_size) || 20, 100);
  const offset = (Math.max(Number(page) || 1, 1) - 1) * limit;
  const where = ['merchant_id=?']; const params = [merchantId];
  if (status) { where.push('status=?'); params.push(status); }
  if (keyword) {
    where.push('(order_no LIKE ? OR merchant_order_no LIKE ?)');
    params.push(`%${keyword}%`, `%${keyword}%`);
  }
  try {
    const [rows] = await db.query(
      `SELECT id,order_no,merchant_order_no,payment_method,amount,fee_amount,net_amount,currency,
              payer_name,payer_mobile,status,callback_status,callback_attempts,
              last_callback_at,receipt_no,expire_at,created_at
       FROM gateway_payment_orders WHERE ${where.join(' AND ')}
       ORDER BY id DESC LIMIT ? OFFSET ?`,
      [...params, limit, offset]
    );
    const [[{ total }]] = await db.query(
      `SELECT COUNT(*) AS total FROM gateway_payment_orders WHERE ${where.join(' AND ')}`, params
    );
    res.ok({ list: rows, total, page: Number(page), page_size: limit });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

router.get('/:id', async (req, res) => {
  const merchantId = req.merchantUser.merchantId;
  try {
    const [rows] = await db.query(
      'SELECT * FROM gateway_payment_orders WHERE id=? AND merchant_id=?',
      [req.params.id, merchantId]
    );
    if (!rows[0]) return res.fail('Not found', 404);
    const [callbacks] = await db.query(
      `SELECT id,notify_url,response_status,success,error_message,created_at
       FROM gateway_callbacks WHERE order_id=? ORDER BY id DESC LIMIT 20`,
      [rows[0].id]
    );
    res.ok({ ...rows[0], callback_logs: callbacks });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

module.exports = router;
