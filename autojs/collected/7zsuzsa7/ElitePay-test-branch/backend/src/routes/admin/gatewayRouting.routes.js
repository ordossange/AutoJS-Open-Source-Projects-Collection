'use strict';

/**
 * Routing Rules Admin API
 *
 * Rules can be created, enabled/disabled, and prioritised.
 * When enabled=1, the routing engine evaluates the rule at payout creation time.
 * Dry-run simulation is available at POST /dry-run.
 */

const router    = require('express').Router();
const pool      = require('../../config/db');
const adminAuth = require('../../middleware/adminAuth');

router.use(adminAuth);

// GET /api/admin/gateway/routing?merchant_id=&channel_type=
router.get('/', async (req, res) => {
  const { merchant_id, channel_type } = req.query;
  let sql = `
    SELECT r.*, p.name AS provider_name, p.code AS provider_code,
           m.merchant_name
    FROM gateway_routing_rules r
    JOIN gateway_payment_providers p ON p.id = r.provider_id
    LEFT JOIN gateway_merchants m ON m.id = r.merchant_id
    WHERE 1=1`;
  const vals = [];
  if (merchant_id)  { sql += ' AND (r.merchant_id=? OR r.merchant_id IS NULL)'; vals.push(merchant_id); }
  if (channel_type) { sql += ' AND r.channel_type=?'; vals.push(channel_type); }
  sql += ' ORDER BY r.priority, r.id';

  const [rows] = await pool.execute(sql, vals);
  res.ok(rows);
});

// POST /api/admin/gateway/routing
router.post('/', async (req, res) => {
  const {
    rule_name, merchant_id, provider_id, channel_type,
    payment_method,
    min_amount, max_amount, currency = 'PHP',
    priority = 10, notes,
  } = req.body;

  if (!rule_name)   return res.fail('rule_name is required');
  if (!provider_id) return res.fail('provider_id is required');
  if (!channel_type) return res.fail('channel_type is required');

  const method = payment_method || null;
  const enabledVal = req.body.enabled !== undefined ? (req.body.enabled ? 1 : 0) : 0;
  const [result] = await pool.execute(
    `INSERT INTO gateway_routing_rules
       (rule_name, merchant_id, provider_id, channel_type, payment_method,
        min_amount, max_amount, currency, priority, enabled, notes)
     VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)`,
    [rule_name, merchant_id || null, provider_id, channel_type, method,
     min_amount || null, max_amount || null, currency, priority, enabledVal, notes || null]
  );
  const [[row]] = await pool.execute(
    `SELECT r.*, p.name AS provider_name, p.code AS provider_code
     FROM gateway_routing_rules r
     JOIN gateway_payment_providers p ON p.id = r.provider_id
     WHERE r.id=?`, [result.insertId]
  );
  res.ok(row);
});

// PATCH /api/admin/gateway/routing/:id
router.patch('/:id', async (req, res) => {
  const { rule_name, merchant_id, provider_id, channel_type, payment_method,
          min_amount, max_amount, currency, priority, notes } = req.body;
  const sets = [], vals = [];

  if (rule_name       !== undefined) { sets.push('rule_name=?');       vals.push(rule_name); }
  if (merchant_id     !== undefined) { sets.push('merchant_id=?');     vals.push(merchant_id || null); }
  if (provider_id     !== undefined) { sets.push('provider_id=?');     vals.push(provider_id); }
  if (channel_type    !== undefined) { sets.push('channel_type=?');    vals.push(channel_type); }
  if (payment_method  !== undefined) { sets.push('payment_method=?');  vals.push(payment_method || null); }
  if (min_amount      !== undefined) { sets.push('min_amount=?');      vals.push(min_amount || null); }
  if (max_amount      !== undefined) { sets.push('max_amount=?');      vals.push(max_amount || null); }
  if (currency        !== undefined) { sets.push('currency=?');        vals.push(currency); }
  if (priority        !== undefined) { sets.push('priority=?');        vals.push(priority); }
  if (req.body.enabled !== undefined) { sets.push('enabled=?');        vals.push(req.body.enabled ? 1 : 0); }
  if (notes           !== undefined) { sets.push('notes=?');           vals.push(notes); }

  if (!sets.length) return res.fail('No fields to update');
  sets.push('updated_at=NOW()');
  vals.push(req.params.id);

  const [result] = await pool.execute(
    `UPDATE gateway_routing_rules SET ${sets.join(', ')} WHERE id=?`, vals
  );
  if (result.affectedRows === 0) return res.fail('Rule not found', 404);
  res.ok({ id: Number(req.params.id), updated: true });
});

// DELETE /api/admin/gateway/routing/:id
router.delete('/:id', async (req, res) => {
  const [result] = await pool.execute(
    `DELETE FROM gateway_routing_rules WHERE id=?`, [req.params.id]
  );
  if (result.affectedRows === 0) return res.fail('Rule not found', 404);
  res.ok({ id: Number(req.params.id), deleted: true });
});

// POST /api/admin/gateway/routing/dry-run
// Simulate which rule would be selected for a given amount/channel — no real order
router.post('/dry-run', async (req, res) => {
  const { merchant_id, channel_type, amount, currency = 'PHP', payment_method } = req.body;
  if (!channel_type) return res.fail('channel_type is required');
  if (amount == null) return res.fail('amount is required');

  const amt = Number(amount);
  const method = payment_method || null;
  const [rules] = await pool.execute(
    `SELECT r.*, p.name AS provider_name, p.code AS provider_code
     FROM gateway_routing_rules r
     JOIN gateway_payment_providers p ON p.id = r.provider_id
     WHERE r.channel_type = ?
       AND r.currency = ?
       AND (r.merchant_id = ? OR r.merchant_id IS NULL)
       AND (r.min_amount IS NULL OR r.min_amount <= ?)
       AND (r.max_amount IS NULL OR r.max_amount >= ?)
       AND (r.payment_method IS NULL OR r.payment_method = ?)
     ORDER BY r.priority ASC, r.id ASC`,
    [channel_type, currency, merchant_id || null, amt, amt, method]
  );

  const enabled = rules.filter(r => r.enabled);
  res.ok({
    dry_run: true,
    routing_live: true,
    input: { merchant_id, channel_type, amount: amt, currency, payment_method: method },
    all_matched_rules: rules,
    enabled_rules: enabled,
    would_select: enabled[0] || null,
    note: 'Routing engine is live. Enabled rules are evaluated in priority order at payout creation.',
  });
});

module.exports = router;
