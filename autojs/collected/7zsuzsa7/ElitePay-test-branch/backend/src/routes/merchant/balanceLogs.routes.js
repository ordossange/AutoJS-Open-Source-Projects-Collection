const router = require('express').Router();
const db = require('../../config/db');
const merchantAuth = require('../../middleware/merchantAuth');

router.use(merchantAuth);

router.get('/', async (req, res) => {
  const { change_type, date_from, date_to, keyword, page = 1, page_size = 50 } = req.query;
  const limit = Math.min(Number(page_size) || 50, 200);
  const currentPage = Math.max(Number(page) || 1, 1);
  const offset = (currentPage - 1) * limit;
  const where = ['l.merchant_id=?'];
  const params = [req.merchantUser.merchantId];

  if (change_type) {
    where.push('l.change_type=?');
    params.push(change_type);
  }
  if (date_from) {
    where.push('l.created_at>=?');
    params.push(`${date_from} 00:00:00`);
  }
  if (date_to) {
    where.push('l.created_at<=?');
    params.push(`${date_to} 23:59:59`);
  }
  if (keyword) {
    where.push('(l.ref_no LIKE ? OR l.remark LIKE ?)');
    params.push(`%${keyword}%`, `%${keyword}%`);
  }

  const w = `WHERE ${where.join(' AND ')}`;

  try {
    const [[{ total }]] = await db.query(
      `SELECT COUNT(*) AS total FROM gateway_merchant_balance_logs l ${w}`,
      params
    );
    const [rows] = await db.query(
      `SELECT l.id,l.currency,l.change_type,l.amount,l.balance_before,l.balance_after,
              l.frozen_before,l.frozen_after,l.ref_type,l.ref_id,l.ref_no,l.remark,l.created_at
       FROM gateway_merchant_balance_logs l
       ${w}
       ORDER BY l.id DESC
       LIMIT ? OFFSET ?`,
      [...params, limit, offset]
    );

    res.ok({ list: rows, total, page: currentPage, page_size: limit });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

module.exports = router;
