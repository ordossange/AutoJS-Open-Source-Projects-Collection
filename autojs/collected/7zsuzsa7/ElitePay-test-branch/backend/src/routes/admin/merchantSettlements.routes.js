'use strict';

/**
 * Merchant balance disbursement (下发) — two-step: freeze → pay.
 *  - POST /            create a settlement; freezes amount from available balance (pending)
 *  - POST /:id/pay     mark paid; deducts the frozen amount (money sent off-platform)
 *  - POST /:id/cancel  cancel; refunds the frozen amount back to available
 * The ledger (gateway_merchant_balances / _logs) is the single source of truth;
 * settlements reference it with ref_type='merchant_settlement'.
 */

const router    = require('express').Router();
const pool      = require('../../config/db');
const adminAuth = require('../../middleware/adminAuth');
const ledger    = require('../../services/ledger.service');

router.use(adminAuth);

// GET /api/admin/merchant-settlements?merchant_id=&status=
router.get('/', async (req, res) => {
  const { merchant_id, status } = req.query;
  let sql = `
    SELECT s.*, m.merchant_name
    FROM gateway_merchant_settlements s
    LEFT JOIN gateway_merchants m ON m.id = s.merchant_id
    WHERE 1=1`;
  const vals = [];
  if (merchant_id) { sql += ' AND s.merchant_id=?'; vals.push(merchant_id); }
  if (status)      { sql += ' AND s.status=?';      vals.push(status); }
  sql += ' ORDER BY s.id DESC LIMIT 200';
  const [rows] = await pool.execute(sql, vals);
  res.ok(rows);
});

// POST /api/admin/merchant-settlements  { merchant_id, amount, settle_method?, settle_account?, remark? }
router.post('/', async (req, res) => {
  const { merchant_id, amount, settle_method, settle_account, remark } = req.body;
  if (!merchant_id) return res.fail('merchant_id is required');
  const amt = Number(amount);
  if (!amt || amt <= 0) return res.fail('amount must be greater than 0');

  const [[merchant]] = await pool.execute(
    'SELECT id, currency FROM gateway_merchants WHERE id=? LIMIT 1', [merchant_id]
  );
  if (!merchant) return res.fail('Merchant not found', 404);
  const currency = merchant.currency || 'PHP';

  const conn = await pool.getConnection();
  try {
    await conn.beginTransaction();
    const [result] = await conn.execute(
      `INSERT INTO gateway_merchant_settlements
         (merchant_id, amount, currency, status, settle_method, settle_account, remark, created_by)
       VALUES (?, ?, ?, 'pending', ?, ?, ?, ?)`,
      [merchant_id, amt, currency, settle_method || null, settle_account || null, remark || null, req.user?.id ?? null]
    );
    const settlementId = result.insertId;
    await ledger.payoutFreeze(conn, {
      merchantId: Number(merchant_id), currency, totalDeduct: amt,
      refType: 'merchant_settlement', refId: settlementId, refNo: `SETTLE-${settlementId}`,
      remark: remark || `下发冻结 SETTLE-${settlementId}`,
    });
    await conn.commit();
    res.ok({ id: settlementId });
  } catch (err) {
    await conn.rollback();
    if (err.code === 'INSUFFICIENT_BALANCE') return res.fail(err.message);
    res.fail(err.message, 500);
  } finally {
    conn.release();
  }
});

// POST /api/admin/merchant-settlements/:id/pay
router.post('/:id/pay', async (req, res) => {
  const conn = await pool.getConnection();
  try {
    await conn.beginTransaction();
    const [[s]] = await conn.execute(
      'SELECT * FROM gateway_merchant_settlements WHERE id=? FOR UPDATE', [req.params.id]
    );
    if (!s) { await conn.rollback(); return res.fail('Settlement not found', 404); }
    if (s.status !== 'pending') { await conn.rollback(); return res.fail(`Cannot pay a ${s.status} settlement`); }

    await ledger.payoutDeduct(conn, {
      merchantId: s.merchant_id, currency: s.currency, totalDeduct: Number(s.amount),
      refType: 'merchant_settlement', refId: s.id, refNo: `SETTLE-${s.id}`,
      remark: `下发打款 SETTLE-${s.id}`,
    });
    await conn.execute(
      `UPDATE gateway_merchant_settlements SET status='paid', paid_at=NOW(), paid_by=? WHERE id=?`,
      [req.user?.id ?? null, s.id]
    );
    await conn.commit();
    res.ok({ paid: true });
  } catch (err) {
    await conn.rollback();
    res.fail(err.message, 500);
  } finally {
    conn.release();
  }
});

// POST /api/admin/merchant-settlements/:id/cancel
router.post('/:id/cancel', async (req, res) => {
  const conn = await pool.getConnection();
  try {
    await conn.beginTransaction();
    const [[s]] = await conn.execute(
      'SELECT * FROM gateway_merchant_settlements WHERE id=? FOR UPDATE', [req.params.id]
    );
    if (!s) { await conn.rollback(); return res.fail('Settlement not found', 404); }
    if (s.status !== 'pending') { await conn.rollback(); return res.fail(`Cannot cancel a ${s.status} settlement`); }

    await ledger.payoutRefund(conn, {
      merchantId: s.merchant_id, currency: s.currency, totalDeduct: Number(s.amount),
      refType: 'merchant_settlement', refId: s.id, refNo: `SETTLE-${s.id}`,
      remark: `下发取消退回 SETTLE-${s.id}`,
    });
    await conn.execute(
      `UPDATE gateway_merchant_settlements SET status='cancelled' WHERE id=?`, [s.id]
    );
    await conn.commit();
    res.ok({ cancelled: true });
  } catch (err) {
    await conn.rollback();
    res.fail(err.message, 500);
  } finally {
    conn.release();
  }
});

module.exports = router;
