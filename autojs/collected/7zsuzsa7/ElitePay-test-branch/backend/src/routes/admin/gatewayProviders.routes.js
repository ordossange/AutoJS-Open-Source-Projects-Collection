'use strict';

const router    = require('express').Router();
const pool      = require('../../config/db');
const adminAuth = require('../../middleware/adminAuth');

router.use(adminAuth);

// GET /api/admin/gateway/providers
router.get('/', async (req, res) => {
  const [rows] = await pool.execute(
    `SELECT p.*,
            COUNT(DISTINCT c.id) AS credential_count,
            COUNT(DISTINCT b.id) AS binding_count,
            COUNT(DISTINCT f.id) AS fee_count
     FROM gateway_payment_providers p
     LEFT JOIN gateway_provider_credentials c ON c.provider_id = p.id AND c.status='active'
     LEFT JOIN gateway_merchant_provider_bindings b ON b.provider_id = p.id
     LEFT JOIN gateway_fee_rules f ON f.provider_id = p.id
     GROUP BY p.id
     ORDER BY p.id`
  );
  res.ok(rows);
});

// GET /api/admin/gateway/providers/:id
router.get('/:id', async (req, res) => {
  const [[row]] = await pool.execute(
    `SELECT * FROM gateway_payment_providers WHERE id=? LIMIT 1`, [req.params.id]
  );
  if (!row) return res.fail('Provider not found', 404);
  res.ok(row);
});

// POST /api/admin/gateway/providers
router.post('/', async (req, res) => {
  const { name, code, provider_type = 'payout', status = 'inactive', config_schema, notes } = req.body;
  if (!name || !code) return res.fail('name and code are required');

  const schemaJson = config_schema ? JSON.stringify(config_schema) : null;
  try {
    const [result] = await pool.execute(
      `INSERT INTO gateway_payment_providers (name, code, provider_type, status, config_schema, notes)
       VALUES (?, ?, ?, ?, ?, ?)`,
      [name, code, provider_type, status, schemaJson, notes || null]
    );
    const [[row]] = await pool.execute(
      `SELECT * FROM gateway_payment_providers WHERE id=?`, [result.insertId]
    );
    res.ok(row);
  } catch (err) {
    if (err.code === 'ER_DUP_ENTRY') return res.fail(`Provider code '${code}' already exists`);
    throw err;
  }
});

// PATCH /api/admin/gateway/providers/:id
router.patch('/:id', async (req, res) => {
  const { name, provider_type, status, config_schema, notes } = req.body;
  const sets = [], vals = [];

  if (name          !== undefined) { sets.push('name=?');          vals.push(name); }
  if (provider_type !== undefined) { sets.push('provider_type=?'); vals.push(provider_type); }
  if (status        !== undefined) { sets.push('status=?');        vals.push(status); }
  if (notes         !== undefined) { sets.push('notes=?');         vals.push(notes); }
  if (config_schema !== undefined) { sets.push('config_schema=?'); vals.push(JSON.stringify(config_schema)); }

  if (!sets.length) return res.fail('No fields to update');
  sets.push('updated_at=NOW()');
  vals.push(req.params.id);

  const [result] = await pool.execute(
    `UPDATE gateway_payment_providers SET ${sets.join(', ')} WHERE id=?`, vals
  );
  if (result.affectedRows === 0) return res.fail('Provider not found', 404);

  const [[row]] = await pool.execute(
    `SELECT * FROM gateway_payment_providers WHERE id=?`, [req.params.id]
  );
  res.ok(row);
});

// DELETE /api/admin/gateway/providers/:id
// Guarded: refuse if anything still references this provider, so deleting a
// channel can never orphan bindings / credentials / routing / fee config.
router.delete('/:id', async (req, res) => {
  const id = req.params.id;
  const [[row]] = await pool.execute(
    `SELECT id, name FROM gateway_payment_providers WHERE id=? LIMIT 1`, [id]
  );
  if (!row) return res.fail('Provider not found', 404);

  const [[refs]] = await pool.execute(
    `SELECT
       (SELECT COUNT(*) FROM gateway_merchant_provider_bindings WHERE provider_id=?) AS bindings,
       (SELECT COUNT(*) FROM gateway_provider_credentials       WHERE provider_id=?) AS credentials,
       (SELECT COUNT(*) FROM gateway_routing_rules              WHERE provider_id=?) AS routing,
       (SELECT COUNT(*) FROM gateway_fee_rules                  WHERE provider_id=?) AS fees`,
    [id, id, id, id]
  );
  const blockers = [];
  if (refs.bindings)    blockers.push(`bindings(${refs.bindings})`);
  if (refs.credentials) blockers.push(`credentials(${refs.credentials})`);
  if (refs.routing)     blockers.push(`routing(${refs.routing})`);
  if (refs.fees)        blockers.push(`fees(${refs.fees})`);
  if (blockers.length) {
    return res.fail(`Cannot delete provider '${row.name}': still referenced by ${blockers.join(', ')}. Remove them first.`);
  }

  await pool.execute(`DELETE FROM gateway_payment_providers WHERE id=?`, [id]);
  res.ok({ deleted: true });
});

module.exports = router;
