'use strict';

/**
 * Provider Credential Vault API
 *
 * Credentials are stored AES-256-GCM encrypted.
 * Plaintext is NEVER returned after creation — only metadata.
 * To verify credentials, use the test endpoint.
 */

const router    = require('express').Router();
const pool      = require('../../config/db');
const adminAuth = require('../../middleware/adminAuth');
const vault     = require('../../services/gateway/credentialVault.service');

router.use(adminAuth);

// GET /api/admin/gateway/credentials?provider_id=&merchant_id=
router.get('/', async (req, res) => {
  const { provider_id, merchant_id } = req.query;
  let sql = `SELECT c.id, c.provider_id, c.merchant_id, c.label, c.external_id, c.status, c.created_by, c.created_at, c.updated_at,
                    p.name AS provider_name, p.code AS provider_code
             FROM gateway_provider_credentials c
             JOIN gateway_payment_providers p ON p.id = c.provider_id
             WHERE 1=1`;
  const vals = [];
  if (provider_id) { sql += ' AND c.provider_id=?'; vals.push(provider_id); }
  if (merchant_id) { sql += ' AND c.merchant_id=?'; vals.push(merchant_id); }
  sql += ' ORDER BY c.id DESC';

  const [rows] = await pool.execute(sql, vals);
  res.ok(rows);
});

// POST /api/admin/gateway/credentials
// body: { provider_id, merchant_id?, label, external_id?, credentials: { key: value, ... } }
router.post('/', async (req, res) => {
  const { provider_id, merchant_id, label, external_id, credentials } = req.body;
  if (!provider_id) return res.fail('provider_id is required');
  if (!label)       return res.fail('label is required');
  if (!credentials || typeof credentials !== 'object') return res.fail('credentials object is required');

  // Verify provider exists
  const [[prov]] = await pool.execute(
    `SELECT id FROM gateway_payment_providers WHERE id=? LIMIT 1`, [provider_id]
  );
  if (!prov) return res.fail('Provider not found', 404);

  const { enc, iv, tag } = vault.encrypt(credentials);

  const [result] = await pool.execute(
    `INSERT INTO gateway_provider_credentials
       (provider_id, merchant_id, label, external_id, credentials_enc, enc_iv, enc_tag, status, created_by)
     VALUES (?, ?, ?, ?, ?, ?, ?, 'active', ?)`,
    [provider_id, merchant_id || null, label, external_id || null, enc, iv, tag, req.admin?.id || null]
  );

  res.ok({ id: result.insertId, provider_id, merchant_id: merchant_id || null, label, external_id: external_id || null, status: 'active' });
});

// PATCH /api/admin/gateway/credentials/:id
// Can update label, status, external_id, or re-encrypt new credentials
router.patch('/:id', async (req, res) => {
  const { label, status, external_id, credentials } = req.body;
  const sets = [], vals = [];

  if (label       !== undefined) { sets.push('label=?');       vals.push(label); }
  if (status      !== undefined) { sets.push('status=?');      vals.push(status); }
  if (external_id !== undefined) { sets.push('external_id=?'); vals.push(external_id || null); }
  if (credentials !== undefined && typeof credentials === 'object') {
    const { enc, iv, tag } = vault.encrypt(credentials);
    sets.push('credentials_enc=?', 'enc_iv=?', 'enc_tag=?');
    vals.push(enc, iv, tag);
  }
  if (!sets.length) return res.fail('No fields to update');
  sets.push('updated_at=NOW()');
  vals.push(req.params.id);

  const [result] = await pool.execute(
    `UPDATE gateway_provider_credentials SET ${sets.join(', ')} WHERE id=?`, vals
  );
  if (result.affectedRows === 0) return res.fail('Credential not found', 404);

  res.ok({ id: Number(req.params.id), updated: true });
});

// DELETE /api/admin/gateway/credentials/:id  (soft delete — set inactive)
router.delete('/:id', async (req, res) => {
  const [result] = await pool.execute(
    `UPDATE gateway_provider_credentials SET status='inactive', updated_at=NOW() WHERE id=?`,
    [req.params.id]
  );
  if (result.affectedRows === 0) return res.fail('Credential not found', 404);
  res.ok({ id: Number(req.params.id), status: 'inactive' });
});

module.exports = router;
