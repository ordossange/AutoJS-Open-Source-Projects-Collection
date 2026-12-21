const router = require('express').Router();
const db = require('../../config/db');
const adminAuth = require('../../middleware/adminAuth');

router.use(adminAuth);

// Merged admin + merchant login logs, newest first
router.get('/', async (req, res) => {
  const { type, success, keyword, date_from, date_to, page = 1, page_size = 50 } = req.query;
  const limit  = Math.min(Number(page_size) || 50, 200);
  const offset = (Math.max(Number(page) || 1, 1) - 1) * limit;

  const adminWhere = []; const adminParams = [];
  const mchWhere   = []; const mchParams   = [];

  if (success !== undefined && success !== '') {
    const s = success === 'true' || success === '1' ? 1 : 0;
    adminWhere.push('success=?'); adminParams.push(s);
    mchWhere.push('success=?');   mchParams.push(s);
  }
  if (keyword) {
    adminWhere.push('username LIKE ?'); adminParams.push(`%${keyword}%`);
    mchWhere.push('username LIKE ?');   mchParams.push(`%${keyword}%`);
  }
  if (date_from) {
    adminWhere.push('created_at>=?'); adminParams.push(date_from + ' 00:00:00');
    mchWhere.push('created_at>=?');   mchParams.push(date_from  + ' 00:00:00');
  }
  if (date_to) {
    adminWhere.push('created_at<=?'); adminParams.push(date_to + ' 23:59:59');
    mchWhere.push('created_at<=?');   mchParams.push(date_to  + ' 23:59:59');
  }

  const aw = adminWhere.length ? 'WHERE ' + adminWhere.join(' AND ') : '';
  const mw = mchWhere.length   ? 'WHERE ' + mchWhere.join(' AND ')   : '';

  const adminSql = `SELECT id, 'admin' AS type, username, ip, success, fail_reason, created_at FROM gateway_admin_login_logs ${aw}`;
  const mchSql   = `SELECT id, 'merchant' AS type, username, ip, success, fail_reason, created_at FROM gateway_merchant_login_logs ${mw}`;

  try {
    let unionSql, unionParams;
    if (type === 'admin') {
      unionSql = adminSql; unionParams = adminParams;
    } else if (type === 'merchant') {
      unionSql = mchSql; unionParams = mchParams;
    } else {
      unionSql = `(${adminSql}) UNION ALL (${mchSql})`;
      unionParams = [...adminParams, ...mchParams];
    }

    const [[{ total }]] = await db.query(`SELECT COUNT(*) AS total FROM (${unionSql}) AS t`, unionParams);
    const [rows] = await db.query(
      `SELECT * FROM (${unionSql}) AS t ORDER BY created_at DESC LIMIT ? OFFSET ?`,
      [...unionParams, limit, offset]
    );
    res.ok({ list: rows, total, page: Number(page), page_size: limit });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

module.exports = router;
