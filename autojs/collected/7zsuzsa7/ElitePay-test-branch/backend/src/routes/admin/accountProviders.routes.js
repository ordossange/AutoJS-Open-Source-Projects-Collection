const express = require('express');
const db = require('../../config/db');
const adminAuth = require('../../middleware/adminAuth');

const router = express.Router();

// List providers
router.get('/', adminAuth, async (req, res, next) => {
  try {
    const { keyword = '', status = '', page = 1, page_size = 50 } = req.query;
    const pageNum = Math.max(1, Number(page));
    const pageSize = Math.min(200, Math.max(1, Number(page_size)));
    const offset = (pageNum - 1) * pageSize;

    const where = ['1=1'];
    const params = [];

    if (keyword) {
      where.push('(p.provider_code LIKE ? OR p.provider_name LIKE ? OR p.contact_name LIKE ? OR p.contact_phone LIKE ?)');
      const k = `%${keyword}%`;
      params.push(k, k, k, k);
    }
    if (status) { where.push('p.status = ?'); params.push(status); }

    const w = where.join(' AND ');

    const [[{ total }]] = await db.query(`SELECT COUNT(*) AS total FROM gateway_account_providers p WHERE ${w}`, params);
    const [rows] = await db.query(
      `SELECT p.*,
        (SELECT COUNT(*) FROM gateway_devices d WHERE d.provider_id = p.id) AS device_count,
        (SELECT COUNT(*) FROM gateway_provider_commissions pc WHERE pc.provider_id = p.id AND pc.status = 'pending') AS pending_count
       FROM gateway_account_providers p
       WHERE ${w}
       ORDER BY p.id DESC
       LIMIT ? OFFSET ?`,
      [...params, pageSize, offset]
    );

    res.ok({ list: rows, total, page: pageNum, page_size: pageSize });
  } catch (e) { next(e); }
});

// Get single provider
router.get('/:id', adminAuth, async (req, res, next) => {
  try {
    const [[row]] = await db.query('SELECT * FROM gateway_account_providers WHERE id=? LIMIT 1', [req.params.id]);
    if (!row) return res.fail('Not found', 404);
    res.ok(row);
  } catch (e) { next(e); }
});

// Create provider
router.post('/', adminAuth, async (req, res, next) => {
  try {
    const {
      provider_code, provider_name, contact_name = null, contact_phone = null,
      status = 'active', commission_rate = 0,
      settle_method = 'gcash', settle_account_no = null, settle_account_name = null,
      settle_bank_name = null, remark = null
    } = req.body;

    if (!provider_code || !provider_name) return res.fail('provider_code and provider_name are required');

    const [result] = await db.query(
      `INSERT INTO gateway_account_providers
         (provider_code, provider_name, contact_name, contact_phone, status, commission_rate,
          settle_method, settle_account_no, settle_account_name, settle_bank_name, remark)
       VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)`,
      [provider_code, provider_name, contact_name, contact_phone, status,
       Number(commission_rate) || 0,
       settle_method, settle_account_no, settle_account_name, settle_bank_name, remark]
    );

    res.ok({ id: result.insertId });
  } catch (e) {
    if (e.code === 'ER_DUP_ENTRY') return res.fail('Provider code already exists');
    next(e);
  }
});

// Update provider
router.put('/:id', adminAuth, async (req, res, next) => {
  try {
    const {
      provider_name, contact_name, contact_phone, status, commission_rate,
      settle_method, settle_account_no, settle_account_name, settle_bank_name, remark
    } = req.body;

    await db.query(
      `UPDATE gateway_account_providers SET
         provider_name=COALESCE(?,provider_name),
         contact_name=?,
         contact_phone=?,
         status=COALESCE(?,status),
         commission_rate=COALESCE(?,commission_rate),
         settle_method=COALESCE(?,settle_method),
         settle_account_no=?,
         settle_account_name=?,
         settle_bank_name=?,
         remark=?,
         updated_at=NOW()
       WHERE id=?`,
      [provider_name ?? null, contact_name ?? null, contact_phone ?? null,
       status ?? null, commission_rate != null ? Number(commission_rate) : null,
       settle_method ?? null, settle_account_no ?? null, settle_account_name ?? null,
       settle_bank_name ?? null, remark ?? null,
       req.params.id]
    );

    res.ok({});
  } catch (e) { next(e); }
});

// List provider's linked GPO devices
router.get('/:id/devices', adminAuth, async (req, res, next) => {
  try {
    const [rows] = await db.query(
      `SELECT d.id, d.device_code, d.device_name, d.status, d.enabled, d.last_seen_at,
              pa.mobile_no AS gpo_login_mobile
       FROM gateway_devices d
       LEFT JOIN gpo_protocol_accounts pa ON pa.gpo_code = d.device_code
       WHERE d.provider_id = ?
       ORDER BY d.id DESC`,
      [req.params.id]
    );
    res.ok({ list: rows });
  } catch (e) { next(e); }
});

// Assign a device to this provider (by device_code)
router.post('/:id/devices', adminAuth, async (req, res, next) => {
  try {
    const { device_code } = req.body || {};
    if (!device_code) return res.fail('device_code is required');

    const [[device]] = await db.query(
      'SELECT id, device_code, device_name FROM gateway_devices WHERE device_code = ? LIMIT 1',
      [String(device_code).trim()]
    );
    if (!device) return res.fail('Device not found');

    await db.query(
      'UPDATE gateway_devices SET provider_id = ?, updated_at = NOW() WHERE id = ?',
      [req.params.id, device.id]
    );

    res.ok({ device_id: device.id, device_code: device.device_code });
  } catch (e) { next(e); }
});

// Unassign a device from this provider
router.delete('/:id/devices/:deviceId', adminAuth, async (req, res, next) => {
  try {
    await db.query(
      'UPDATE gateway_devices SET provider_id = NULL, updated_at = NOW() WHERE id = ? AND provider_id = ?',
      [req.params.deviceId, req.params.id]
    );
    res.ok({});
  } catch (e) { next(e); }
});

// List provider's commissions
router.get('/:id/commissions', adminAuth, async (req, res, next) => {
  try {
    const { status = '', page = 1, page_size = 50 } = req.query;
    const pageNum = Math.max(1, Number(page));
    const pageSize = Math.min(200, Math.max(1, Number(page_size)));
    const offset = (pageNum - 1) * pageSize;

    const where = ['pc.provider_id = ?'];
    const params = [req.params.id];
    if (status) { where.push('pc.status = ?'); params.push(status); }

    const w = where.join(' AND ');

    const [[{ total }]] = await db.query(`SELECT COUNT(*) AS total FROM gateway_provider_commissions pc WHERE ${w}`, params);
    const [rows] = await db.query(
      `SELECT pc.*, d.device_code, d.device_name
       FROM gateway_provider_commissions pc
       LEFT JOIN gateway_devices d ON d.id = pc.device_id
       WHERE ${w}
       ORDER BY pc.id DESC
       LIMIT ? OFFSET ?`,
      [...params, pageSize, offset]
    );

    res.ok({ list: rows, total, page: pageNum, page_size: pageSize });
  } catch (e) { next(e); }
});

module.exports = router;
