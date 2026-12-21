const express = require('express');
const https = require('https');
const http = require('http');
const db = require('../../config/db');
const adminAuth = require('../../middleware/adminAuth');
const requirePermission = require('../../middleware/requirePermission');

const router = express.Router();

function getGpoBaseUrl() {
  return process.env.GPO_MANAGEMENT_URL || '';
}

function getInternalSecret() {
  return process.env.INTERNAL_API_SECRET || '';
}

// Push expense to GPO Management
async function pushToGpoExpense(body) {
  const baseUrl = getGpoBaseUrl();
  const secret = getInternalSecret();
  if (!baseUrl || !secret) throw new Error('GPO_MANAGEMENT_URL or INTERNAL_API_SECRET not configured');

  const url = new URL('/api/internal/paygpo/admin-expense', baseUrl);
  const isHttps = url.protocol === 'https:';
  const payload = JSON.stringify(body);

  return new Promise((resolve, reject) => {
    const options = {
      hostname: url.hostname,
      port: url.port || (isHttps ? 443 : 80),
      path: url.pathname,
      method: 'POST',
      headers: {
        'Content-Type': 'application/json',
        'Content-Length': Buffer.byteLength(payload),
        'x-internal-secret': secret
      }
    };

    const req = (isHttps ? https : http).request(options, (resp) => {
      let data = '';
      resp.on('data', chunk => { data += chunk; });
      resp.on('end', () => {
        try {
          const parsed = JSON.parse(data);
          if (!parsed.ok) return reject(new Error(parsed.message || 'GPO expense push failed'));
          resolve(parsed);
        } catch {
          reject(new Error('Invalid response from GPO Management'));
        }
      });
    });
    req.on('error', reject);
    req.setTimeout(10000, () => { req.destroy(); reject(new Error('Request timeout')); });
    req.write(payload);
    req.end();
  });
}

// List settlements
router.get('/', adminAuth, async (req, res, next) => {
  try {
    const { party_type = '', status = '', page = 1, page_size = 50 } = req.query;
    const pageNum = Math.max(1, Number(page));
    const pageSize = Math.min(200, Math.max(1, Number(page_size)));
    const offset = (pageNum - 1) * pageSize;

    const where = ['1=1'];
    const params = [];
    if (party_type) { where.push('s.party_type = ?'); params.push(party_type); }
    if (status) { where.push('s.status = ?'); params.push(status); }

    const w = where.join(' AND ');

    const [[{ total }]] = await db.query(
      `SELECT COUNT(*) AS total FROM gateway_settlements s WHERE ${w}`, params
    );
    const [rows] = await db.query(
      `SELECT s.* FROM gateway_settlements s WHERE ${w} ORDER BY s.id DESC LIMIT ? OFFSET ?`,
      [...params, pageSize, offset]
    );
    const [[agg]] = await db.query(
      `SELECT
         COALESCE(SUM(CASE WHEN status='pending' THEN total_commission ELSE 0 END), 0) AS total_pending_amount,
         COALESCE(SUM(CASE WHEN status='paid'    THEN total_commission ELSE 0 END), 0) AS total_paid_amount
       FROM gateway_settlements s WHERE ${w}`,
      params
    );

    res.ok({ list: rows, total, page: pageNum, page_size: pageSize,
             total_pending_amount: Number(agg.total_pending_amount),
             total_paid_amount: Number(agg.total_paid_amount) });
  } catch (e) { next(e); }
});

// Preview pending commissions for a party
router.get('/preview', adminAuth, async (req, res, next) => {
  try {
    const { party_type, party_id } = req.query;
    if (!party_type || !party_id) return res.fail('party_type and party_id are required');

    if (party_type === 'account_provider') {
      const [[summary]] = await db.query(
        `SELECT COUNT(*) AS commission_count, COALESCE(SUM(commission_amount),0) AS total_commission
         FROM gateway_provider_commissions
         WHERE provider_id=? AND status='pending'`,
        [party_id]
      );
      const [[provider]] = await db.query(
        'SELECT provider_name, settle_method, settle_account_no, settle_account_name FROM gateway_account_providers WHERE id=?',
        [party_id]
      );
      res.ok({ ...summary, ...provider });
    } else if (party_type === 'agent') {
      const [[summary]] = await db.query(
        `SELECT COUNT(*) AS commission_count, COALESCE(SUM(commission_amount),0) AS total_commission
         FROM gateway_agent_commissions
         WHERE agent_id=? AND status='pending'`,
        [party_id]
      );
      const [[agent]] = await db.query(
        'SELECT agent_name, settle_method, settle_account_no, settle_account_name FROM gateway_agents WHERE id=?',
        [party_id]
      );
      res.ok({ ...summary, agent_name: agent?.agent_name, settle_method: agent?.settle_method,
               settle_account_no: agent?.settle_account_no, settle_account_name: agent?.settle_account_name });
    } else {
      res.fail('Invalid party_type');
    }
  } catch (e) { next(e); }
});

// Create settlement (freeze pending commissions into a settlement record)
router.post('/', adminAuth, requirePermission('action.settlements.create'), async (req, res, next) => {
  const conn = await db.getConnection();
  try {
    const { party_type, party_id, remark = null } = req.body;
    if (!party_type || !party_id) return res.fail('party_type and party_id are required');

    await conn.beginTransaction();

    let partyName, settleMethod, settleAccountNo, settleAccountName, commissionCount, totalCommission;

    if (party_type === 'account_provider') {
      const [[p]] = await conn.execute(
        'SELECT * FROM gateway_account_providers WHERE id=? LIMIT 1 FOR UPDATE', [party_id]
      );
      if (!p) { await conn.rollback(); return res.fail('Provider not found', 404); }

      const [[s]] = await conn.execute(
        `SELECT COUNT(*) AS cnt, COALESCE(SUM(commission_amount),0) AS total
         FROM gateway_provider_commissions WHERE provider_id=? AND status='pending'`,
        [party_id]
      );
      if (!Number(s.cnt)) { await conn.rollback(); return res.fail('No pending commissions'); }

      partyName = p.provider_name;
      settleMethod = p.settle_method;
      settleAccountNo = p.settle_account_no;
      settleAccountName = p.settle_account_name;
      commissionCount = Number(s.cnt);
      totalCommission = Number(s.total);
    } else if (party_type === 'agent') {
      const [[a]] = await conn.execute(
        'SELECT * FROM gateway_agents WHERE id=? LIMIT 1 FOR UPDATE', [party_id]
      );
      if (!a) { await conn.rollback(); return res.fail('Agent not found', 404); }

      const [[s]] = await conn.execute(
        `SELECT COUNT(*) AS cnt, COALESCE(SUM(commission_amount),0) AS total
         FROM gateway_agent_commissions WHERE agent_id=? AND status='pending'`,
        [party_id]
      );
      if (!Number(s.cnt)) { await conn.rollback(); return res.fail('No pending commissions'); }

      partyName = a.agent_name;
      settleMethod = a.settle_method;
      settleAccountNo = a.settle_account_no;
      settleAccountName = a.settle_account_name;
      commissionCount = Number(s.cnt);
      totalCommission = Number(s.total);
    } else {
      await conn.rollback();
      return res.fail('Invalid party_type');
    }

    const [result] = await conn.execute(
      `INSERT INTO gateway_settlements
         (party_type, party_id, party_name, commission_count, total_commission,
          settle_method, settle_account_no, settle_account_name, remark, created_by)
       VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)`,
      [party_type, party_id, partyName, commissionCount, totalCommission,
       settleMethod, settleAccountNo, settleAccountName, remark, req.admin?.id || null]
    );

    const settlementId = result.insertId;

    if (party_type === 'account_provider') {
      await conn.execute(
        `UPDATE gateway_provider_commissions SET status='settled', settlement_id=?, settled_at=NOW()
         WHERE provider_id=? AND status='pending'`,
        [settlementId, party_id]
      );
      await conn.execute(
        `UPDATE gateway_account_providers
         SET unsettled_commission=0, total_settled=total_settled+?, updated_at=NOW()
         WHERE id=?`,
        [totalCommission, party_id]
      );
    } else {
      await conn.execute(
        `UPDATE gateway_agent_commissions SET status='settled', settlement_id=?, settled_at=NOW()
         WHERE agent_id=? AND status='pending'`,
        [settlementId, party_id]
      );
      await conn.execute(
        `UPDATE gateway_agents
         SET unsettled_commission=0, total_settled=total_settled+?, updated_at=NOW()
         WHERE id=?`,
        [totalCommission, party_id]
      );
    }

    await conn.commit();
    res.ok({ id: settlementId, total_commission: totalCommission });
  } catch (e) {
    try { await conn.rollback(); } catch {}
    next(e);
  } finally {
    conn.release();
  }
});

// Mark settlement as paid + optionally push to GPO admin expenses
router.post('/:id/pay', adminAuth, requirePermission('action.settlements.approve'), async (req, res, next) => {
  const conn = await db.getConnection();
  try {
    const { push_to_gpo = false } = req.body;

    await conn.beginTransaction();

    const [[s]] = await conn.execute(
      'SELECT * FROM gateway_settlements WHERE id=? LIMIT 1 FOR UPDATE', [req.params.id]
    );
    if (!s) { await conn.rollback(); return res.fail('Settlement not found', 404); }
    if (s.status === 'paid') { await conn.rollback(); return res.fail('Already paid'); }

    await conn.execute(
      `UPDATE gateway_settlements SET status='paid', paid_at=NOW(), updated_at=NOW() WHERE id=?`,
      [req.params.id]
    );

    await conn.commit();

    let gpoExpenseId = null;
    if (push_to_gpo) {
      try {
        const typeLabel = s.party_type === 'account_provider' ? '卡商' : '代理';
        const gpoResult = await pushToGpoExpense({
          expense_date: new Date().toISOString().replace('T', ' ').slice(0, 19),
          category: 'Commission',
          currency: 'PHP',
          amount: Number(s.total_commission),
          receiver_name: s.party_name,
          receiver_type: s.settle_method === 'bank' ? 'Bank' : 'GCash',
          receiver_account_no: s.settle_account_no || '',
          remarks: `PayGPO ${typeLabel}佣金结算 - ${s.party_name} (结算单#${s.id})`
        });
        gpoExpenseId = gpoResult.expense_id;
        await db.query(
          'UPDATE gateway_settlements SET gpo_expense_id=? WHERE id=?',
          [gpoExpenseId, req.params.id]
        );
      } catch (pushErr) {
        // Non-fatal: settlement is paid, GPO push failed
        return res.ok({ paid: true, gpo_push: false, gpo_error: pushErr.message, gpo_expense_id: null });
      }
    }

    res.ok({ paid: true, gpo_push: !!gpoExpenseId, gpo_expense_id: gpoExpenseId });
  } catch (e) {
    try { await conn.rollback(); } catch {}
    next(e);
  } finally {
    conn.release();
  }
});

// Push existing paid settlement to GPO (retry)
router.post('/:id/push-gpo', adminAuth, requirePermission('action.settlements.approve'), async (req, res, next) => {
  try {
    const [[s]] = await db.query('SELECT * FROM gateway_settlements WHERE id=? LIMIT 1', [req.params.id]);
    if (!s) return res.fail('Settlement not found', 404);
    if (s.status !== 'paid') return res.fail('Settlement must be paid first');
    if (s.gpo_expense_id) return res.fail('Already pushed to GPO (expense #' + s.gpo_expense_id + ')');

    const typeLabel = s.party_type === 'account_provider' ? '卡商' : '代理';
    const gpoResult = await pushToGpoExpense({
      expense_date: (s.paid_at || new Date()).toISOString?.().replace('T', ' ').slice(0, 19)
                    || new Date().toISOString().replace('T', ' ').slice(0, 19),
      category: 'Commission',
      currency: 'PHP',
      amount: Number(s.total_commission),
      receiver_name: s.party_name,
      receiver_type: s.settle_method === 'bank' ? 'Bank' : 'GCash',
      receiver_account_no: s.settle_account_no || '',
      remarks: `PayGPO ${typeLabel}佣金结算 - ${s.party_name} (结算单#${s.id})`
    });

    await db.query('UPDATE gateway_settlements SET gpo_expense_id=? WHERE id=?', [gpoResult.expense_id, s.id]);
    res.ok({ gpo_expense_id: gpoResult.expense_id });
  } catch (e) { next(e); }
});

module.exports = router;
