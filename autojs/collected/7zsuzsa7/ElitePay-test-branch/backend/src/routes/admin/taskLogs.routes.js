const router = require('express').Router();
const db = require('../../config/db');
const adminAuth = require('../../middleware/adminAuth');

router.use(adminAuth);

router.get('/', async (req, res) => {
  const { task_id, action, actor_type, date_from, date_to, page = 1, page_size = 50 } = req.query;
  const limit  = Math.min(Number(page_size) || 50, 200);
  const offset = (Math.max(Number(page) || 1, 1) - 1) * limit;
  const where = []; const params = [];

  if (task_id)    { where.push('l.task_id=?');     params.push(task_id); }
  if (action)     { where.push('l.action LIKE ?');  params.push(`%${action}%`); }
  if (actor_type) { where.push('l.actor_type=?');   params.push(actor_type); }
  if (date_from)  { where.push('l.created_at>=?');  params.push(date_from + ' 00:00:00'); }
  if (date_to)    { where.push('l.created_at<=?');  params.push(date_to   + ' 23:59:59'); }

  const w = where.length ? 'WHERE ' + where.join(' AND ') : '';
  try {
    const [[{ total }]] = await db.query(
      `SELECT COUNT(*) AS total FROM gateway_task_logs l ${w}`, params
    );
    const [rows] = await db.query(
      `SELECT l.*, t.task_no, t.payout_account_no, t.merchant_order_no
       FROM gateway_task_logs l
       LEFT JOIN gateway_payout_tasks t ON t.id=l.task_id
       ${w} ORDER BY l.id DESC LIMIT ? OFFSET ?`,
      [...params, limit, offset]
    );
    res.ok({ list: rows, total, page: Number(page), page_size: limit });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

module.exports = router;
