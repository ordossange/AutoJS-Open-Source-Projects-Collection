'use strict';

/**
 * Channel cost fee rules — tracks what the platform pays to providers.
 * provider_id is required (these are provider-specific cost records).
 * For merchant-facing fee configuration, see gatewayMerchantFees.routes.js.
 */

const router    = require('express').Router();
const pool      = require('../../config/db');
const adminAuth = require('../../middleware/adminAuth');

router.use(adminAuth);

// GET /api/admin/gateway/fees?provider_id=&channel_type=
router.get('/', async (req, res) => {
  const { provider_id, channel_type } = req.query;
  let sql = `
    SELECT f.*, p.name AS provider_name, p.code AS provider_code
    FROM gateway_fee_rules f
    LEFT JOIN gateway_payment_providers p ON p.id = f.provider_id
    WHERE 1=1`;
  const vals = [];
  if (provider_id)  { sql += ' AND f.provider_id=?';   vals.push(provider_id); }
  if (channel_type) { sql += ' AND f.channel_type=?';  vals.push(channel_type); }
  sql += ' ORDER BY f.channel_type, f.provider_id, f.id';

  const [rows] = await pool.execute(sql, vals);
  res.ok(rows);
});

// POST /api/admin/gateway/fees
router.post('/', async (req, res) => {
  const {
    provider_id, channel_type, payment_method,
    fee_type = 'fixed', fixed_fee = 0, percent_fee = 0,
    min_fee, max_fee, currency = 'PHP', enabled = 1, notes,
  } = req.body;

  if (!provider_id)  return res.fail('provider_id is required');
  if (!channel_type) return res.fail('channel_type is required');

  const [result] = await pool.execute(
    `INSERT INTO gateway_fee_rules
       (provider_id, channel_type, payment_method, fee_type,
        fixed_fee, percent_fee, min_fee, max_fee, currency, enabled, notes)
     VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)`,
    [provider_id, channel_type, payment_method || null, fee_type,
     fixed_fee, percent_fee, min_fee || null, max_fee || null,
     currency, enabled ? 1 : 0, notes || null]
  );
  const [[row]] = await pool.execute(
    `SELECT f.*, p.name AS provider_name, p.code AS provider_code
     FROM gateway_fee_rules f
     LEFT JOIN gateway_payment_providers p ON p.id = f.provider_id
     WHERE f.id=?`, [result.insertId]
  );
  res.ok(row);
});

// PATCH /api/admin/gateway/fees/:id
router.patch('/:id', async (req, res) => {
  const { fee_type, fixed_fee, percent_fee, min_fee, max_fee,
          payment_method, currency, enabled, notes } = req.body;
  const sets = [], vals = [];

  if (payment_method !== undefined) { sets.push('payment_method=?'); vals.push(payment_method || null); }
  if (fee_type       !== undefined) { sets.push('fee_type=?');       vals.push(fee_type); }
  if (fixed_fee      !== undefined) { sets.push('fixed_fee=?');      vals.push(fixed_fee); }
  if (percent_fee    !== undefined) { sets.push('percent_fee=?');    vals.push(percent_fee); }
  if (min_fee        !== undefined) { sets.push('min_fee=?');        vals.push(min_fee || null); }
  if (max_fee        !== undefined) { sets.push('max_fee=?');        vals.push(max_fee || null); }
  if (currency       !== undefined) { sets.push('currency=?');       vals.push(currency); }
  if (enabled        !== undefined) { sets.push('enabled=?');        vals.push(enabled ? 1 : 0); }
  if (notes          !== undefined) { sets.push('notes=?');          vals.push(notes); }

  if (!sets.length) return res.fail('No fields to update');
  sets.push('updated_at=NOW()');
  vals.push(req.params.id);

  const [result] = await pool.execute(
    `UPDATE gateway_fee_rules SET ${sets.join(', ')} WHERE id=?`, vals
  );
  if (result.affectedRows === 0) return res.fail('Fee rule not found', 404);
  res.ok({ id: Number(req.params.id), updated: true });
});

// DELETE /api/admin/gateway/fees/:id
router.delete('/:id', async (req, res) => {
  const [result] = await pool.execute(
    `DELETE FROM gateway_fee_rules WHERE id=?`, [req.params.id]
  );
  if (result.affectedRows === 0) return res.fail('Fee rule not found', 404);
  res.ok({ id: Number(req.params.id), deleted: true });
});

module.exports = router;
