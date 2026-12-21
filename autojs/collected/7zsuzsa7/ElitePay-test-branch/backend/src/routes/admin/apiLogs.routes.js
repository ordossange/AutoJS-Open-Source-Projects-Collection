const router = require('express').Router();
const db = require('../../config/db');
const adminAuth = require('../../middleware/adminAuth');

router.use(adminAuth);

router.get('/', async (req, res) => {
  const { merchant_id, path: pathFilter, response_status, date_from, date_to, keyword, page = 1, page_size = 50 } = req.query;
  const limit  = Math.min(Number(page_size) || 50, 200);
  const offset = (Math.max(Number(page) || 1, 1) - 1) * limit;
  const where = []; const params = [];

  if (merchant_id)     { where.push('l.merchant_id=?');       params.push(merchant_id); }
  if (pathFilter)      { where.push('l.path LIKE ?');          params.push(`%${pathFilter}%`); }
  if (response_status) { where.push('l.response_status=?');    params.push(response_status); }
  if (date_from)       { where.push('l.created_at>=?');        params.push(date_from + ' 00:00:00'); }
  if (date_to)         { where.push('l.created_at<=?');        params.push(date_to   + ' 23:59:59'); }
  if (keyword) {
    where.push('(l.path LIKE ? OR l.ip LIKE ?)');
    params.push(`%${keyword}%`, `%${keyword}%`);
  }

  const w = where.length ? 'WHERE ' + where.join(' AND ') : '';
  try {
    const [[{ total }]] = await db.query(
      `SELECT COUNT(*) AS total FROM gateway_api_logs l ${w}`, params
    );
    const [rows] = await db.query(
      `SELECT l.id, l.merchant_id, l.path, l.method, l.response_status,
              l.ip, l.latency_ms, l.created_at, m.merchant_name, m.merchant_code
       FROM gateway_api_logs l
       LEFT JOIN gateway_merchants m ON m.id=l.merchant_id
       ${w} ORDER BY l.id DESC LIMIT ? OFFSET ?`,
      [...params, limit, offset]
    );
    res.ok({ list: rows, total, page: Number(page), page_size: limit });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

router.get('/:id', async (req, res) => {
  try {
    const [[row]] = await db.query(
      `SELECT l.*, m.merchant_name FROM gateway_api_logs l
       LEFT JOIN gateway_merchants m ON m.id=l.merchant_id
       WHERE l.id=?`,
      [req.params.id]
    );
    if (!row) return res.fail('Not found', 404);
    res.ok(row);
  } catch (e) {
    res.fail(e.message, 500);
  }
});

module.exports = router;
