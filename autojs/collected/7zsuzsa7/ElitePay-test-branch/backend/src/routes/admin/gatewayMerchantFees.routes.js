'use strict';

const router    = require('express').Router();
const pool      = require('../../config/db');
const adminAuth = require('../../middleware/adminAuth');
const { calcFee } = require('../../services/feeCalculation.service');

router.use(adminAuth);

// GET /api/admin/gateway/merchant-fees?merchant_id=&channel_type=&payment_method=
router.get('/', async (req, res) => {
  const { merchant_id, channel_type, payment_method } = req.query;

  let sql = `
    SELECT f.*, m.merchant_name
    FROM gateway_merchant_fee_rules f
    JOIN gateway_merchants m ON m.id = f.merchant_id
    WHERE 1=1`;
  const vals = [];
  if (merchant_id)    { sql += ' AND f.merchant_id=?';    vals.push(merchant_id); }
  if (channel_type)   { sql += ' AND f.channel_type=?';   vals.push(channel_type); }
  if (payment_method) { sql += ' AND f.payment_method=?'; vals.push(payment_method); }
  sql += ' ORDER BY f.merchant_id, f.channel_type, (f.payment_method IS NULL), f.priority DESC, f.id';

  const [rows] = await pool.execute(sql, vals);
  res.ok(rows);
});

// POST /api/admin/gateway/merchant-fees
router.post('/', async (req, res) => {
  const {
    merchant_id, channel_type, payment_method,
    currency = 'PHP',
    min_amount, max_amount,
    fee_type = 'percent', percent_fee = 0, fixed_fee = 0,
    min_fee, max_fee,
    priority = 0, enabled = 1, notes,
  } = req.body;

  if (!merchant_id) return res.fail('merchant_id is required');
  if (!channel_type) return res.fail('channel_type is required');

  const [result] = await pool.execute(
    `INSERT INTO gateway_merchant_fee_rules
       (merchant_id, channel_type, payment_method, currency,
        min_amount, max_amount, fee_type, percent_fee, fixed_fee,
        min_fee, max_fee, priority, enabled, notes)
     VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)`,
    [merchant_id, channel_type, payment_method || null, currency,
     min_amount || null, max_amount || null,
     fee_type, percent_fee, fixed_fee,
     min_fee || null, max_fee || null,
     priority, enabled ? 1 : 0, notes || null]
  );
  const [[row]] = await pool.execute(
    `SELECT f.*, m.merchant_name
     FROM gateway_merchant_fee_rules f
     JOIN gateway_merchants m ON m.id = f.merchant_id
     WHERE f.id=?`, [result.insertId]
  );
  res.ok(row);
});

// PATCH /api/admin/gateway/merchant-fees/:id
router.patch('/:id', async (req, res) => {
  const {
    payment_method, currency, min_amount, max_amount,
    fee_type, percent_fee, fixed_fee, min_fee, max_fee,
    priority, enabled, notes,
  } = req.body;
  const sets = [], vals = [];

  if (payment_method !== undefined) { sets.push('payment_method=?'); vals.push(payment_method || null); }
  if (currency       !== undefined) { sets.push('currency=?');       vals.push(currency); }
  if (min_amount     !== undefined) { sets.push('min_amount=?');     vals.push(min_amount || null); }
  if (max_amount     !== undefined) { sets.push('max_amount=?');     vals.push(max_amount || null); }
  if (fee_type       !== undefined) { sets.push('fee_type=?');       vals.push(fee_type); }
  if (percent_fee    !== undefined) { sets.push('percent_fee=?');    vals.push(percent_fee); }
  if (fixed_fee      !== undefined) { sets.push('fixed_fee=?');      vals.push(fixed_fee); }
  if (min_fee        !== undefined) { sets.push('min_fee=?');        vals.push(min_fee || null); }
  if (max_fee        !== undefined) { sets.push('max_fee=?');        vals.push(max_fee || null); }
  if (priority       !== undefined) { sets.push('priority=?');       vals.push(priority); }
  if (enabled        !== undefined) { sets.push('enabled=?');        vals.push(enabled ? 1 : 0); }
  if (notes          !== undefined) { sets.push('notes=?');          vals.push(notes); }

  if (!sets.length) return res.fail('No fields to update');
  sets.push('updated_at=NOW()');
  vals.push(req.params.id);

  const [result] = await pool.execute(
    `UPDATE gateway_merchant_fee_rules SET ${sets.join(', ')} WHERE id=?`, vals
  );
  if (result.affectedRows === 0) return res.fail('Fee rule not found', 404);
  res.ok({ id: Number(req.params.id), updated: true });
});

// DELETE /api/admin/gateway/merchant-fees/:id
router.delete('/:id', async (req, res) => {
  const [result] = await pool.execute(
    `DELETE FROM gateway_merchant_fee_rules WHERE id=?`, [req.params.id]
  );
  if (result.affectedRows === 0) return res.fail('Fee rule not found', 404);
  res.ok({ id: Number(req.params.id), deleted: true });
});

// POST /api/admin/gateway/merchant-fees/calculate
router.post('/calculate', async (req, res) => {
  const { merchant_id, channel_type, payment_method, amount, currency = 'PHP' } = req.body;
  if (!merchant_id || !channel_type || amount == null) {
    return res.fail('merchant_id, channel_type and amount are required');
  }

  const amt = Number(amount);
  const result = await calcFee(pool, {
    merchantId:    Number(merchant_id),
    channelType:   channel_type,
    paymentMethod: payment_method || null,
    amount:        amt,
    currency,
  });

  if (!result) {
    return res.ok({ amount: amt, fee: 0, net: amt, currency, rule: null, note: 'No fee rule matched — fee will be 0' });
  }

  res.ok({ amount: amt, fee: result.fee, net: result.net, currency, rule: result.rule });
});

module.exports = router;
