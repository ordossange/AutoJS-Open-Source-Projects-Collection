const router = require('express').Router();
const db = require('../../config/db');
const adminAuth = require('../../middleware/adminAuth');

router.use(adminAuth);

router.get('/', async (req, res) => {
  const { merchant_id, change_type, date_from, date_to, keyword, page = 1, page_size = 50 } = req.query;
  const limit  = Math.min(Number(page_size) || 50, 200);
  const offset = (Math.max(Number(page) || 1, 1) - 1) * limit;
  const where = []; const params = [];

  if (merchant_id)  { where.push('l.merchant_id=?');  params.push(merchant_id); }
  if (change_type)  { where.push('l.change_type=?');   params.push(change_type); }
  if (date_from)    { where.push('l.created_at>=?');   params.push(date_from + ' 00:00:00'); }
  if (date_to)      { where.push('l.created_at<=?');   params.push(date_to + ' 23:59:59'); }
  if (keyword) {
    where.push('(l.ref_no LIKE ? OR l.remark LIKE ?)');
    params.push(`%${keyword}%`, `%${keyword}%`);
  }
  const w = where.length ? 'WHERE ' + where.join(' AND ') : '';

  try {
    const [[{ total }]] = await db.query(
      `SELECT COUNT(*) AS total FROM gateway_merchant_balance_logs l ${w}`, params
    );
    const [rows] = await db.query(
      `SELECT l.*, m.merchant_name, m.merchant_code
       FROM gateway_merchant_balance_logs l
       LEFT JOIN gateway_merchants m ON m.id = l.merchant_id
       ${w} ORDER BY l.id DESC LIMIT ? OFFSET ?`,
      [...params, limit, offset]
    );
    res.ok({ list: rows, total, page: Number(page), page_size: limit });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

module.exports = router;
