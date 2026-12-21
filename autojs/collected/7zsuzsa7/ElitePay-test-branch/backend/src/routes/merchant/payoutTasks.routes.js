'use strict';

const router = require('express').Router();
const db = require('../../config/db');
const merchantAuth = require('../../middleware/merchantAuth');

router.use(merchantAuth);

router.get('/', async (req, res) => {
  const merchantId = req.merchantUser.merchantId;
  const { status, keyword, page = 1, page_size = 20 } = req.query;
  const limit  = Math.min(Number(page_size) || 20, 100);
  const offset = (Math.max(Number(page) || 1, 1) - 1) * limit;

  const where = ['t.merchant_id=?'];
  const params = [merchantId];

  if (status) {
    const statuses = status.split(',').map(s => s.trim()).filter(Boolean);
    where.push(`t.status IN (${statuses.map(() => '?').join(',')})`);
    params.push(...statuses);
  }
  if (keyword) {
    where.push('(t.task_no LIKE ? OR t.merchant_order_no LIKE ? OR t.payout_account_no LIKE ?)');
    const kw = `%${keyword}%`;
    params.push(kw, kw, kw);
  }

  const w = where.join(' AND ');
  try {
    const [[{ total }]] = await db.execute(
      `SELECT COUNT(*) AS total FROM gateway_payout_tasks t WHERE ${w}`, params
    );
    const [rows] = await db.execute(
      `SELECT t.task_no, t.merchant_order_no, t.payout_account_no, t.payout_account_name,
              t.payout_bank_name, t.amount, t.fee, t.status, t.result_message,
              t.callback_status, t.callback_attempts, t.notify_url,
              t.created_at, t.finished_at
       FROM gateway_payout_tasks t
       WHERE ${w}
       ORDER BY t.id DESC LIMIT ? OFFSET ?`,
      [...params, limit, offset]
    );
    res.ok({ list: rows, total, page: Number(page), page_size: limit });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

router.get('/:taskNo', async (req, res) => {
  const merchantId = req.merchantUser.merchantId;
  const { taskNo } = req.params;
  try {
    const [[task]] = await db.execute(
      `SELECT t.task_no, t.merchant_order_no, t.payout_account_no, t.payout_account_name,
              t.payout_bank_name, t.amount, t.fee, t.status, t.result_message,
              t.callback_status, t.callback_attempts, t.notify_url,
              t.created_at, t.finished_at
       FROM gateway_payout_tasks t
       WHERE t.merchant_id=? AND t.task_no=? LIMIT 1`,
      [merchantId, taskNo]
    );
    if (!task) return res.fail('Task not found', 404);
    res.ok(task);
  } catch (e) {
    res.fail(e.message, 500);
  }
});

module.exports = router;
