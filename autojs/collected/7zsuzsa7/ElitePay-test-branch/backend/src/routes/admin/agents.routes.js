const express = require('express');
const db = require('../../config/db');
const adminAuth = require('../../middleware/adminAuth');

const router = express.Router();

// List agents
router.get('/', adminAuth, async (req, res, next) => {
  try {
    const { keyword = '', status = '', page = 1, page_size = 50 } = req.query;
    const pageNum = Math.max(1, Number(page));
    const pageSize = Math.min(200, Math.max(1, Number(page_size)));
    const offset = (pageNum - 1) * pageSize;

    const where = ['1=1'];
    const params = [];

    if (keyword) {
      where.push('(a.agent_code LIKE ? OR a.agent_name LIKE ? OR a.contact_name LIKE ? OR a.contact_phone LIKE ?)');
      const k = `%${keyword}%`;
      params.push(k, k, k, k);
    }
    if (status) { where.push('a.status = ?'); params.push(status); }

    const w = where.join(' AND ');

    const [[{ total }]] = await db.query(`SELECT COUNT(*) AS total FROM gateway_agents a WHERE ${w}`, params);
    const [rows] = await db.query(
      `SELECT a.*,
        (SELECT COUNT(*) FROM gateway_agent_merchants am WHERE am.agent_id = a.id AND am.status='active') AS merchant_count,
        (SELECT COUNT(*) FROM gateway_agent_commissions ac WHERE ac.agent_id = a.id AND ac.status='pending') AS pending_count
       FROM gateway_agents a
       WHERE ${w}
       ORDER BY a.id DESC
       LIMIT ? OFFSET ?`,
      [...params, pageSize, offset]
    );

    res.ok({ list: rows, total, page: pageNum, page_size: pageSize });
  } catch (e) { next(e); }
});

// Get single agent
router.get('/:id', adminAuth, async (req, res, next) => {
  try {
    const [[row]] = await db.query('SELECT * FROM gateway_agents WHERE id=? LIMIT 1', [req.params.id]);
    if (!row) return res.fail('Not found', 404);
    res.ok(row);
  } catch (e) { next(e); }
});

// Create agent
router.post('/', adminAuth, async (req, res, next) => {
  try {
    const {
      agent_code, agent_name, contact_name = null, contact_phone = null,
      status = 'active', default_cost_rate = 0,
      settle_method = 'gcash', settle_account_no = null, settle_account_name = null,
      settle_bank_name = null, remark = null
    } = req.body;

    if (!agent_code || !agent_name) return res.fail('agent_code and agent_name are required');

    const [result] = await db.query(
      `INSERT INTO gateway_agents
         (agent_code, agent_name, contact_name, contact_phone, status, default_cost_rate,
          settle_method, settle_account_no, settle_account_name, settle_bank_name, remark)
       VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)`,
      [agent_code, agent_name, contact_name, contact_phone, status,
       Number(default_cost_rate) || 0,
       settle_method, settle_account_no, settle_account_name, settle_bank_name, remark]
    );

    res.ok({ id: result.insertId });
  } catch (e) {
    if (e.code === 'ER_DUP_ENTRY') return res.fail('Agent code already exists');
    next(e);
  }
});

// Update agent
router.put('/:id', adminAuth, async (req, res, next) => {
  try {
    const {
      agent_name, contact_name, contact_phone, status, default_cost_rate,
      settle_method, settle_account_no, settle_account_name, settle_bank_name, remark
    } = req.body;

    await db.query(
      `UPDATE gateway_agents SET
         agent_name=COALESCE(?,agent_name),
         contact_name=?,
         contact_phone=?,
         status=COALESCE(?,status),
         default_cost_rate=COALESCE(?,default_cost_rate),
         settle_method=COALESCE(?,settle_method),
         settle_account_no=?,
         settle_account_name=?,
         settle_bank_name=?,
         remark=?,
         updated_at=NOW()
       WHERE id=?`,
      [agent_name ?? null, contact_name ?? null, contact_phone ?? null,
       status ?? null, default_cost_rate != null ? Number(default_cost_rate) : null,
       settle_method ?? null, settle_account_no ?? null, settle_account_name ?? null,
       settle_bank_name ?? null, remark ?? null,
       req.params.id]
    );

    res.ok({});
  } catch (e) { next(e); }
});

// List agent's merchants
router.get('/:id/merchants', adminAuth, async (req, res, next) => {
  try {
    const [rows] = await db.query(
      `SELECT am.*, m.merchant_name, m.merchant_code, m.status AS merchant_status,
              m.payout_fee_rate AS merchant_payout_rate
       FROM gateway_agent_merchants am
       JOIN gateway_merchants m ON m.id = am.merchant_id
       WHERE am.agent_id = ?
       ORDER BY am.id DESC`,
      [req.params.id]
    );
    res.ok({ list: rows });
  } catch (e) { next(e); }
});

// Assign merchant to agent
router.post('/:id/merchants', adminAuth, async (req, res, next) => {
  try {
    const { merchant_id, payout_cost_rate } = req.body;
    if (!merchant_id) return res.fail('merchant_id is required');

    const [[m]] = await db.query('SELECT id FROM gateway_merchants WHERE id=? LIMIT 1', [merchant_id]);
    if (!m) return res.fail('Merchant not found', 404);

    await db.query(
      `INSERT INTO gateway_agent_merchants (agent_id, merchant_id, payout_cost_rate)
       VALUES (?, ?, ?)
       ON DUPLICATE KEY UPDATE payout_cost_rate=VALUES(payout_cost_rate), status='active'`,
      [req.params.id, merchant_id, Number(payout_cost_rate) || 0]
    );

    // Update merchant's agent_id
    await db.query('UPDATE gateway_merchants SET agent_id=? WHERE id=?', [req.params.id, merchant_id]);

    res.ok({});
  } catch (e) { next(e); }
});

// Remove merchant from agent
router.delete('/:id/merchants/:merchantId', adminAuth, async (req, res, next) => {
  try {
    await db.query(
      `UPDATE gateway_agent_merchants SET status='inactive' WHERE agent_id=? AND merchant_id=?`,
      [req.params.id, req.params.merchantId]
    );
    await db.query(
      `UPDATE gateway_merchants SET agent_id=NULL WHERE id=? AND agent_id=?`,
      [req.params.merchantId, req.params.id]
    );
    res.ok({});
  } catch (e) { next(e); }
});

// List agent's commissions
router.get('/:id/commissions', adminAuth, async (req, res, next) => {
  try {
    const { status = '', page = 1, page_size = 50 } = req.query;
    const pageNum = Math.max(1, Number(page));
    const pageSize = Math.min(200, Math.max(1, Number(page_size)));
    const offset = (pageNum - 1) * pageSize;

    const where = ['ac.agent_id = ?'];
    const params = [req.params.id];
    if (status) { where.push('ac.status = ?'); params.push(status); }

    const w = where.join(' AND ');

    const [[{ total }]] = await db.query(
      `SELECT COUNT(*) AS total FROM gateway_agent_commissions ac WHERE ${w}`, params
    );
    const [rows] = await db.query(
      `SELECT ac.*, m.merchant_name, m.merchant_code
       FROM gateway_agent_commissions ac
       LEFT JOIN gateway_merchants m ON m.id = ac.merchant_id
       WHERE ${w}
       ORDER BY ac.id DESC
       LIMIT ? OFFSET ?`,
      [...params, pageSize, offset]
    );

    res.ok({ list: rows, total, page: pageNum, page_size: pageSize });
  } catch (e) { next(e); }
});

module.exports = router;
