const router = require('express').Router();
const db = require('../../config/db');
const adminAuth = require('../../middleware/adminAuth');
const { notifyPayment } = require('../../services/merchantCallback.service');
const ledger = require('../../services/ledger.service');

router.use(adminAuth);

// ── Stats ─────────────────────────────────────────────────────────────────────
router.get('/stats', async (req, res) => {
  try {
    const { is_test, date_from, date_to, merchant_id } = req.query;
    const where = [];
    if (is_test === '1') where.push("order_no LIKE 'TEST%'");
    if (is_test === '0') where.push("order_no NOT LIKE 'TEST%'");
    const w = where.length ? 'WHERE ' + where.join(' AND ') : '';
    const [[row]] = await db.query(
      `SELECT
         COUNT(*)                                                          AS total,
         SUM(status='pending')                                             AS pending,
         SUM(status='processing')                                          AS processing,
         SUM(status='failed')                                              AS failed,
         SUM(status='success' AND DATE(created_at)=CURDATE())             AS today_count,
         COALESCE(SUM(CASE WHEN status='success' AND DATE(created_at)=CURDATE() THEN amount END), 0)
                                                                           AS today_amount
       FROM gateway_payment_orders ${w}`
    );

    // 选定范围汇总(与列表筛选一致:created_at 日期范围 + 商户 + is_test)
    const rW = [...where]; const rP = [];
    if (date_from)   { rW.push('created_at>=?');  rP.push(`${date_from} 00:00:00`); }
    if (date_to)     { rW.push('created_at<=?');  rP.push(`${date_to} 23:59:59`); }
    if (merchant_id) { rW.push('merchant_id=?');  rP.push(merchant_id); }
    const rw = rW.length ? 'WHERE ' + rW.join(' AND ') : '';
    const [[range]] = await db.query(
      `SELECT COUNT(*) AS count,
              SUM(status='success')                                        AS success_count,
              COALESCE(SUM(CASE WHEN status='success' THEN amount END),0)  AS success_amount,
              COALESCE(SUM(CASE WHEN status='success' THEN fee_amount END),0) AS fee,
              SUM(status='failed')                                         AS failed_count
         FROM gateway_payment_orders ${rw}`, rP
    );
    res.ok({ ...row, range: { ...range, date_from: date_from || null, date_to: date_to || null } });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

// ── List ──────────────────────────────────────────────────────────────────────
router.get('/', async (req, res) => {
  const { merchant_id, status, callback_status, keyword, is_test, date_from, date_to, page = 1, page_size = 20 } = req.query;
  const limit = Math.min(Number(page_size) || 20, 100);
  const offset = (Math.max(Number(page) || 1, 1) - 1) * limit;
  const where = []; const params = [];
  if (merchant_id) { where.push('o.merchant_id=?'); params.push(merchant_id); }
  if (status)      { where.push('o.status=?');      params.push(status); }
  if (callback_status) { where.push('o.callback_status=?'); params.push(callback_status); }
  if (date_from)   { where.push('o.created_at>=?'); params.push(`${date_from} 00:00:00`); }
  if (date_to)     { where.push('o.created_at<=?'); params.push(`${date_to} 23:59:59`); }
  if (keyword) {
    where.push('(o.order_no LIKE ? OR o.merchant_order_no LIKE ?)');
    params.push(`%${keyword}%`, `%${keyword}%`);
  }
  if (is_test === '1')  { where.push("o.order_no LIKE 'TEST%'"); }
  if (is_test === '0')  { where.push("o.order_no NOT LIKE 'TEST%'"); }
  const w = where.length ? 'WHERE ' + where.join(' AND ') : '';
  try {
    const exportAll = req.query.all === '1';
    const limitClause = exportAll ? 'LIMIT 5000' : 'LIMIT ? OFFSET ?';
    const listParams = exportAll ? params : [...params, limit, offset];
    const [rows] = await db.query(
      `SELECT o.id, o.order_no, o.merchant_order_no, o.amount, o.fee_amount, o.net_amount,
              o.currency, o.provider_code, o.notify_url,
              o.payer_name, o.payer_mobile, o.status, o.callback_status,
              o.callback_attempts, o.last_callback_at, o.expire_at, o.created_at, o.completed_at,
              m.merchant_name,
              t.id AS task_id, t.payout_account_no, t.payout_account_name, t.payout_bank_name
       FROM gateway_payment_orders o
       JOIN gateway_merchants m ON m.id=o.merchant_id
       LEFT JOIN gateway_payout_tasks t ON t.merchant_order_no = o.merchant_order_no AND t.merchant_id = o.merchant_id
       ${w} ORDER BY o.id DESC ${limitClause}`,
      listParams
    );
    const [[{ total }]] = await db.query(
      `SELECT COUNT(*) AS total FROM gateway_payment_orders o JOIN gateway_merchants m ON m.id=o.merchant_id ${w}`,
      params
    );
    res.ok({ list: rows, total, page: Number(page), page_size: limit });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

// ── Detail ────────────────────────────────────────────────────────────────────
router.get('/:id', async (req, res) => {
  try {
    const [rows] = await db.query(
      `SELECT o.*, m.merchant_name,
              t.id AS task_id, t.payout_account_no, t.payout_account_name, t.payout_bank_name
       FROM gateway_payment_orders o
       JOIN gateway_merchants m ON m.id=o.merchant_id
       LEFT JOIN gateway_payout_tasks t ON t.merchant_order_no = o.merchant_order_no AND t.merchant_id = o.merchant_id
       WHERE o.id=?`,
      [req.params.id]
    );
    if (!rows[0]) return res.fail('Not found', 404);
    const [callbacks] = await db.query(
      `SELECT id, notify_url, response_status, success, error_message, created_at
       FROM gateway_callbacks WHERE order_id=? ORDER BY id DESC LIMIT 30`,
      [rows[0].id]
    );
    res.ok({ ...rows[0], callback_logs: callbacks });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

// ── Resend callback ───────────────────────────────────────────────────────────
router.post('/:id/resend-callback', async (req, res) => {
  try {
    const [[order]] = await db.query(
      `SELECT o.id, o.order_no, o.merchant_order_no, o.merchant_id,
              o.amount, o.fee_amount, o.net_amount, o.currency, o.status, o.notify_url,
              m.api_secret
       FROM gateway_payment_orders o
       JOIN gateway_merchants m ON m.id = o.merchant_id
       WHERE o.id = ? LIMIT 1`,
      [req.params.id]
    );
    if (!order) return res.fail('Order not found', 404);
    if (!order.notify_url) return res.fail('Order has no notify_url configured');
    if (!['success', 'failed', 'expired'].includes(order.status)) {
      return res.fail(`Cannot resend callback for order in status "${order.status}"`);
    }

    await notifyPayment(db, order);
    res.ok({ message: 'Callback resent', order_no: order.order_no, notify_url: order.notify_url });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

// ── Reverse a succeeded deposit (未到账冲正) ────────────────────────────────────
// POST /admin/payment-orders/:id/reverse
// success → failed, and debit the credited net amount from the merchant's
// available balance (may go negative — real clawback). Idempotent per order
// via the deposit_reversal ledger key + the status guard.
router.post('/:id/reverse', async (req, res) => {
  const id = Number(req.params.id);
  const { remark = '' } = req.body || {};
  const conn = await db.getConnection();
  try {
    await conn.beginTransaction();
    const [[o]] = await conn.execute(
      `SELECT id, order_no, merchant_id, currency, net_amount, status
         FROM gateway_payment_orders WHERE id=? FOR UPDATE`, [id]);
    if (!o) { await conn.rollback(); conn.release(); return res.fail('订单不存在', 404); }
    if (o.status !== 'success') { await conn.rollback(); conn.release(); return res.fail('只有成功的代收订单才能冲正'); }

    await conn.execute(
      `UPDATE gateway_payment_orders SET status='failed', updated_at=NOW() WHERE id=?`, [id]);
    await ledger.depositReversal(conn, {
      merchantId: o.merchant_id, currency: o.currency || 'PHP',
      netAmount: Number(o.net_amount), refId: o.id, refNo: o.order_no,
      remark: `代收冲正 ${o.order_no}${remark ? '：' + remark : ''}`,
    });
    await conn.commit();
  } catch (err) {
    try { await conn.rollback(); } catch (_) {}
    conn.release();
    if (err?.code === 'ER_DUP_ENTRY') return res.fail('该订单已冲正，请勿重复操作');
    return res.fail(err.message, 500);
  }
  conn.release();
  res.ok({ id, status: 'failed' });
});

module.exports = router;
