'use strict';

const router    = require('express').Router();
const pool      = require('../../config/db');
const adminAuth = require('../../middleware/adminAuth');

router.use(adminAuth);

// GET /api/admin/gateway/bindings?merchant_id=&provider_id=&channel_type=
router.get('/', async (req, res) => {
  const { merchant_id, provider_id, channel_type } = req.query;
  let sql = `
    SELECT b.*,
           m.merchant_name,
           p.name AS provider_name, p.code AS provider_code, p.provider_type,
           c.label AS credential_label
    FROM gateway_merchant_provider_bindings b
    LEFT JOIN gateway_merchants m ON m.id = b.merchant_id
    JOIN gateway_payment_providers p ON p.id = b.provider_id
    LEFT JOIN gateway_provider_credentials c ON c.id = b.credential_id
    WHERE 1=1`;
  const vals = [];
  if (merchant_id)  { sql += ' AND b.merchant_id=?';  vals.push(merchant_id); }
  if (provider_id)  { sql += ' AND b.provider_id=?';  vals.push(provider_id); }
  if (channel_type) { sql += ' AND b.channel_type=?'; vals.push(channel_type); }
  sql += ' ORDER BY b.merchant_id, b.priority, b.id';

  const [rows] = await pool.execute(sql, vals);
  res.ok(rows);
});

// POST /api/admin/gateway/bindings
router.post('/', async (req, res) => {
  const {
    merchant_id, provider_id, credential_id,
    channel_type, priority = 10,
    min_amount, max_amount, currency = 'PHP',
    status = 'inactive', notes,
  } = req.body;

  if (!merchant_id)  return res.fail('merchant_id is required');
  if (!provider_id)  return res.fail('provider_id is required');
  if (!channel_type) return res.fail('channel_type is required');

  try {
    const [result] = await pool.execute(
      `INSERT INTO gateway_merchant_provider_bindings
         (merchant_id, provider_id, credential_id, channel_type, priority,
          min_amount, max_amount, currency, status, notes)
       VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)`,
      [merchant_id, provider_id, credential_id || null, channel_type, priority,
       min_amount || null, max_amount || null, currency, status, notes || null]
    );
    const [[row]] = await pool.execute(
      `SELECT b.*, m.merchant_name, p.name AS provider_name, p.code AS provider_code
       FROM gateway_merchant_provider_bindings b
       JOIN gateway_merchants m ON m.id = b.merchant_id
       JOIN gateway_payment_providers p ON p.id = b.provider_id
       WHERE b.id=?`, [result.insertId]
    );
    res.ok(row);
  } catch (err) {
    if (err.code === 'ER_DUP_ENTRY') {
      return res.fail('Binding already exists for this merchant/provider/channel_type combination');
    }
    throw err;
  }
});

// PATCH /api/admin/gateway/bindings/:id
router.patch('/:id', async (req, res) => {
  const { credential_id, priority, min_amount, max_amount, currency, status, notes } = req.body;
  const sets = [], vals = [];

  if (credential_id !== undefined) { sets.push('credential_id=?'); vals.push(credential_id || null); }
  if (priority      !== undefined) { sets.push('priority=?');      vals.push(priority); }
  if (min_amount    !== undefined) { sets.push('min_amount=?');     vals.push(min_amount || null); }
  if (max_amount    !== undefined) { sets.push('max_amount=?');     vals.push(max_amount || null); }
  if (currency      !== undefined) { sets.push('currency=?');       vals.push(currency); }
  if (status        !== undefined) { sets.push('status=?');         vals.push(status); }
  if (notes         !== undefined) { sets.push('notes=?');          vals.push(notes); }

  if (!sets.length) return res.fail('No fields to update');
  sets.push('updated_at=NOW()');
  vals.push(req.params.id);

  const [result] = await pool.execute(
    `UPDATE gateway_merchant_provider_bindings SET ${sets.join(', ')} WHERE id=?`, vals
  );
  if (result.affectedRows === 0) return res.fail('Binding not found', 404);
  res.ok({ id: Number(req.params.id), updated: true });
});

// DELETE /api/admin/gateway/bindings/:id
router.delete('/:id', async (req, res) => {
  const [result] = await pool.execute(
    `DELETE FROM gateway_merchant_provider_bindings WHERE id=?`, [req.params.id]
  );
  if (result.affectedRows === 0) return res.fail('Binding not found', 404);
  res.ok({ id: Number(req.params.id), deleted: true });
});

module.exports = router;
