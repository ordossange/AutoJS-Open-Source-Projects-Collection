'use strict';

/**
 * Admin — 存款账号 (deposit accounts) management.
 * Customer GCash numbers used for deposits, their history and allocation prefs.
 * Mounted at /api/admin/deposit-accounts.
 */

const express = require('express');
const pool = require('../../config/db');
const adminAuth = require('../../middleware/adminAuth');

const router = express.Router();
router.use(adminAuth);

// GET / — list with filters
router.get('/', async (req, res) => {
  try {
    const page = Math.max(1, Number(req.query.page) || 1);
    const size = Math.min(200, Math.max(1, Number(req.query.page_size) || 50));
    const { mobile, region_key, status, has_history, preferred } = req.query;

    const where = ['1=1'];
    const params = [];
    if (mobile) { where.push('(d.mobile_no LIKE ? OR d.normalized_mobile LIKE ?)'); params.push(`%${mobile}%`, `%${String(mobile).replace(/\D/g, '')}%`); }
    if (region_key) { where.push('d.region_key = ?'); params.push(region_key); }
    if (status) { where.push('d.status = ?'); params.push(status); }
    if (has_history === '1') where.push('(d.success_count > 0 OR d.last_success_gpo_account_id IS NOT NULL)');
    if (preferred === '1') where.push('d.preferred_gpo_account_id IS NOT NULL');

    const whereSql = where.join(' AND ');
    const [[summary]] = await pool.execute(`SELECT COUNT(*) AS total FROM gateway_deposit_accounts d WHERE ${whereSql}`, params);
    const [rows] = await pool.execute(
      `SELECT d.*, pa.mobile_no AS preferred_account_mobile, pa.gpo_code AS preferred_account_code,
              lpa.mobile_no AS last_success_account_mobile
         FROM gateway_deposit_accounts d
         LEFT JOIN gpo_protocol_accounts pa ON pa.id = d.preferred_gpo_account_id
         LEFT JOIN gpo_protocol_accounts lpa ON lpa.id = d.last_success_gpo_account_id
        WHERE ${whereSql}
        ORDER BY d.id DESC
        LIMIT ${size} OFFSET ${(page - 1) * size}`, params
    );
    res.ok({ list: rows, total: Number(summary.total || 0), page, page_size: size });
  } catch (err) {
    res.fail(err.message || 'Failed to load deposit accounts');
  }
});

// GET /:id — detail + deposit history
router.get('/:id', async (req, res) => {
  try {
    const id = Number(req.params.id);
    const [[account]] = await pool.execute(
      `SELECT d.*, pa.mobile_no AS preferred_account_mobile, lpa.mobile_no AS last_success_account_mobile
         FROM gateway_deposit_accounts d
         LEFT JOIN gpo_protocol_accounts pa ON pa.id = d.preferred_gpo_account_id
         LEFT JOIN gpo_protocol_accounts lpa ON lpa.id = d.last_success_gpo_account_id
        WHERE d.id=?`, [id]
    );
    if (!account) return res.fail('存款账号不存在', 404);
    const [history] = await pool.execute(
      `SELECT id, order_no, merchant_id, merchant_order_no, amount, currency, status, fee_mode,
              credited_amount, settle_amount, created_at, paid_at
         FROM gateway_deposit_orders WHERE deposit_account_id=? ORDER BY id DESC LIMIT 100`, [id]
    );
    res.ok({ account, history });
  } catch (err) {
    res.fail(err.message || 'Failed to load deposit account');
  }
});

// PUT /:id — edit region / preferred account / status / remark
router.put('/:id', async (req, res) => {
  try {
    const id = Number(req.params.id);
    const { region, region_key, preferred_gpo_account_id, status, remark } = req.body || {};
    const [r] = await pool.execute(
      `UPDATE gateway_deposit_accounts
          SET region = COALESCE(?, region),
              region_key = COALESCE(?, region_key),
              preferred_gpo_account_id = ?,
              status = COALESCE(?, status),
              remark = COALESCE(?, remark)
        WHERE id=?`,
      [region ?? null, region_key ?? null,
       preferred_gpo_account_id != null && preferred_gpo_account_id !== '' ? Number(preferred_gpo_account_id) : null,
       status ?? null, remark ?? null, id]
    );
    if (!r.affectedRows) return res.fail('存款账号不存在', 404);
    const [[account]] = await pool.execute(`SELECT * FROM gateway_deposit_accounts WHERE id=?`, [id]);
    res.ok({ account });
  } catch (err) {
    res.fail(err.message || 'Update failed');
  }
});

// POST /:id/sync-from-receiver — copy base info from gateway_receiver_accounts by mobile
router.post('/:id/sync-from-receiver', async (req, res) => {
  try {
    const id = Number(req.params.id);
    const [[account]] = await pool.execute(`SELECT * FROM gateway_deposit_accounts WHERE id=?`, [id]);
    if (!account) return res.fail('存款账号不存在', 404);
    const norm10 = String(account.normalized_mobile || '').slice(-10);
    const [[rcv]] = await pool.execute(
      `SELECT id, account_name, region FROM gateway_receiver_accounts
        WHERE RIGHT(REPLACE(REPLACE(REPLACE(account_no,'+',''),'-',''),' ',''),10)=?
        ORDER BY id ASC LIMIT 1`, [norm10]
    );
    if (!rcv) return res.fail('未找到同号收款账号', 404);
    await pool.execute(
      `UPDATE gateway_deposit_accounts
          SET account_name = COALESCE(account_name, ?),
              region = COALESCE(region, ?),
              region_key = COALESCE(region_key, ?),
              receiver_account_id = ?
        WHERE id=?`,
      [rcv.account_name || null, rcv.region || null, rcv.region || null, rcv.id, id]
    );
    const [[updated]] = await pool.execute(`SELECT * FROM gateway_deposit_accounts WHERE id=?`, [id]);
    res.ok({ account: updated, synced_from_receiver_id: rcv.id });
  } catch (err) {
    res.fail(err.message || 'Sync failed');
  }
});

module.exports = router;
