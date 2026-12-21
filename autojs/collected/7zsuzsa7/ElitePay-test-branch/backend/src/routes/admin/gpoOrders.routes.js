'use strict';

/**
 * Cross-account underlying GPO orders (底层订单) for 对账.
 * Lists persisted gpo_account_orders across all protocol accounts, reconciled
 * against payout tasks (provider_order_id) and manual transfers (order_no).
 */

const express = require('express');
const pool = require('../../config/db');
const adminAuth = require('../../middleware/adminAuth');

const router = express.Router();
router.use(adminAuth);

// GET /admin/gpo-orders — paginated, filterable (account_id, match, keyword).
router.get('/', async (req, res) => {
  try {
    const page = Math.max(1, Number(req.query.page) || 1);
    const size = Math.min(200, Math.max(1, Number(req.query.page_size) || 50));
    const { account_id, match, keyword, order_type, status, date_from, date_to } = req.query;

    const where = ['1=1'];
    const params = [];
    if (account_id) { where.push('o.protocol_account_id = ?'); params.push(Number(account_id)); }
    if (order_type) { where.push('o.order_type = ?'); params.push(order_type); }
    if (status) { where.push('o.status = ?'); params.push(status); }
    if (keyword) {
      where.push('(o.order_no LIKE ? OR o.receiver_no LIKE ? OR o.receiver_name LIKE ?)');
      params.push(`%${keyword}%`, `%${keyword}%`, `%${keyword}%`);
    }
    if (date_from) { where.push('o.order_at >= ?'); params.push(`${date_from} 00:00:00`); }
    if (date_to)   { where.push('o.order_at <= ?'); params.push(`${date_to} 23:59:59`); }

    // mt join is account-scoped: synthetic fund-in order numbers
    // (fundin-<date>-<amount>) repeat across accounts, so a bare order_no
    // join would cross-link another account's manual order.
    const JOINS = `
      FROM gpo_account_orders o
      LEFT JOIN gpo_protocol_accounts a  ON a.id = o.protocol_account_id
      LEFT JOIN gpo_manual_transfers  mt ON mt.order_no = o.order_no AND mt.protocol_account_id = o.protocol_account_id
      LEFT JOIN gateway_payout_tasks  pt ON pt.provider_order_id = o.order_no
      WHERE ${where.join(' AND ')}`;

    let matchWhere = '';
    if (match === 'unmatched') {
      matchWhere = " AND pt.task_no IS NULL AND mt.id IS NULL AND LOWER(o.status) IN ('completed', 'success')";
    }
    else if (match === 'duplicate') matchWhere = ' AND pt.task_no IS NOT NULL AND mt.id IS NOT NULL';
    else if (match === 'matched') matchWhere = ' AND (pt.task_no IS NOT NULL OR mt.id IS NOT NULL)';

    const [[summary]] = await pool.execute(
      `SELECT COUNT(DISTINCT o.id) AS total,
              COUNT(DISTINCT IF(pt.task_no IS NULL AND mt.id IS NULL AND LOWER(o.status) IN ('completed', 'success'), o.id, NULL)) AS unmatched,
              COUNT(DISTINCT IF(pt.task_no IS NOT NULL AND mt.id IS NOT NULL, o.id, NULL)) AS duplicate,
              SUM(o.amount) AS sum_amount, SUM(o.fee) AS sum_fee
       FROM gpo_account_orders o
       LEFT JOIN gpo_manual_transfers mt ON mt.order_no = o.order_no AND mt.protocol_account_id = o.protocol_account_id
       LEFT JOIN gateway_payout_tasks pt ON pt.provider_order_id = o.order_no
       WHERE ${where.join(' AND ')}`, params
    );

    // all=1 → export mode: skip pagination (capped) so the whole filtered set can be downloaded.
    const exportAll = req.query.all === '1';
    const limitClause = exportAll ? 'LIMIT 5000' : `LIMIT ${size} OFFSET ${(page - 1) * size}`;

    const [rows] = await pool.execute(
      `SELECT o.id, o.protocol_account_id, a.mobile_no AS account_mobile, a.gpo_code AS account_code,
              o.order_no, o.order_type, o.amount, o.fee, o.total, o.status,
              o.receiver_no, o.receiver_name, o.order_at, o.synced_at, o.raw_json,
              mt.id AS manual_id, pt.id AS task_id, pt.task_no, pt.merchant_order_no
       ${JOINS}${matchWhere}
       ORDER BY (o.order_at IS NULL), o.order_at DESC, o.id DESC
       ${limitClause}`,
      params
    );

    const list = rows.map(r => ({
      ...r,
      match_type: (r.task_no && r.manual_id) ? 'duplicate'
                : r.task_no ? 'task'
                : r.manual_id ? 'manual'
                : (['completed', 'success'].includes(String(r.status || '').toLowerCase()) ? 'unmatched' : 'failed'),
    }));

    res.ok({
      list, page, page_size: size,
      total: Number(summary.total || 0),
      unmatched: Number(summary.unmatched || 0),
      duplicate: Number(summary.duplicate || 0),
      sum_amount: Number(summary.sum_amount || 0),
      sum_fee: Number(summary.sum_fee || 0),
    });
  } catch (err) {
    res.fail(err.message || 'Failed to load GPO orders');
  }
});

// POST /admin/gpo-orders/:id/match — manually link a GPO order to a payout task by
// the platform order number (task_no or merchant_order_no). Writes the GPO orderNo
// into the task's provider_order_id, so the reconciliation join picks it up.
router.post('/:id/match', async (req, res) => {
  try {
    const id = Number(req.params.id);
    const platformNo = String(req.body?.platform_order_no || '').trim();
    if (!platformNo) return res.fail('请输入平台订单号');

    const [[o]] = await pool.execute('SELECT order_no FROM gpo_account_orders WHERE id=?', [id]);
    if (!o) return res.fail('底层订单不存在');

    const [[task]] = await pool.execute(
      `SELECT id, task_no, provider_order_id FROM gateway_payout_tasks
        WHERE task_no=? OR merchant_order_no=? LIMIT 1`,
      [platformNo, platformNo]
    );
    if (!task) return res.fail('未找到该平台订单号对应的代付任务（task_no 或 商户单号）');
    if (task.provider_order_id && task.provider_order_id !== o.order_no) {
      return res.fail(`该代付任务已关联订单号 ${task.provider_order_id}，请先核对`);
    }
    await pool.execute('UPDATE gateway_payout_tasks SET provider_order_id=?, updated_at=NOW() WHERE id=?', [o.order_no, task.id]);
    res.ok({ matched: 'task', task_no: task.task_no });
  } catch (err) {
    res.fail(err.message || 'Match failed');
  }
});

// POST /admin/gpo-orders/:id/ai-match — suggest matching payout / manual orders
// for an unmatched underlying order, scored by 出款账号(account) + 收款账号(receiver)
// + amount + time proximity. Returns ranked candidates; does NOT link anything.
router.post('/:id/ai-match', async (req, res) => {
  try {
    const id = Number(req.params.id);
    const [[o]] = await pool.execute(
      `SELECT id, protocol_account_id, order_no, order_type, amount, receiver_no, order_at
         FROM gpo_account_orders WHERE id=?`, [id]);
    if (!o) return res.fail('底层订单不存在');

    const recvDigits = String(o.receiver_no || '').replace(/\D/g, '');
    const amount  = Number(o.amount);
    const orderAt = o.order_at ? new Date(o.order_at) : null;
    const WINDOW_MIN = Number(process.env.AI_MATCH_WINDOW_MINUTES || 180);

    // Time bound: window around order_at, else a broad recent window.
    const timeSql = orderAt
      ? 'AND created_at BETWEEN DATE_SUB(?, INTERVAL ? MINUTE) AND DATE_ADD(?, INTERVAL ? MINUTE)'
      : 'AND created_at >= DATE_SUB(NOW(), INTERVAL 14 DAY)';
    const timeParams = orderAt ? [orderAt, WINDOW_MIN, orderAt, WINDOW_MIN] : [];

    // Scope by underlying order type: 4=Pa-Cash In→代付, 6=Pa-Cash Out→代收.
    // Unknown/other types fall back to searching both.
    const ot = String(o.order_type ?? '').trim();
    const searchPayout = ot !== '6';
    const searchManual = ot !== '4';

    let tasks = [];
    if (searchPayout) {
      [tasks] = await pool.execute(
        `SELECT id, task_no, merchant_order_no, payout_account_no, amount, currency, status, created_at, provider_order_id
           FROM gateway_payout_tasks
          WHERE protocol_account_id = ?
            AND ABS(amount - ?) < 0.01
            AND (provider_order_id IS NULL OR provider_order_id = ?)
            ${timeSql}
          ORDER BY created_at DESC LIMIT 30`,
        [o.protocol_account_id, amount, o.order_no, ...timeParams]
      );
    }

    let manuals = [];
    if (searchManual) {
      [manuals] = await pool.execute(
        `SELECT id, order_no, receiver_no, amount, status, created_at
           FROM gpo_manual_transfers
          WHERE protocol_account_id = ?
            AND ABS(amount - ?) < 0.01
            AND (order_no IS NULL OR order_no = '' OR order_no = ?)
            ${timeSql}
          ORDER BY created_at DESC LIMIT 30`,
        [o.protocol_account_id, amount, o.order_no, ...timeParams]
      );
    }

    const score = (recv, createdAt) => {
      const reasons = ['同出款账号', '金额一致'];
      let s = 50;
      const rd = String(recv || '').replace(/\D/g, '');
      const recvMatch = recvDigits && rd && (rd === recvDigits || rd.endsWith(recvDigits) || recvDigits.endsWith(rd));
      if (recvMatch) { s += 40; reasons.push('收款账号一致'); }
      if (orderAt && createdAt) {
        const diffMin = Math.abs((orderAt - new Date(createdAt)) / 60000);
        if (diffMin <= 10)      { s += 10; reasons.push('时间接近(≤10分钟)'); }
        else if (diffMin <= 60) { s += 5;  reasons.push('时间接近(≤1小时)'); }
      }
      s = Math.min(100, s);
      return { score: s, confidence: s >= 90 ? 'high' : s >= 70 ? 'medium' : 'low', reasons };
    };

    const candidates = [];
    for (const t of tasks) {
      const sc = score(t.payout_account_no, t.created_at);
      candidates.push({ type: 'task', id: t.id, ref_no: t.task_no, merchant_order_no: t.merchant_order_no,
        receiver_no: t.payout_account_no, amount: Number(t.amount), currency: t.currency, status: t.status,
        created_at: t.created_at, already_linked: !!t.provider_order_id, ...sc });
    }
    for (const m of manuals) {
      const sc = score(m.receiver_no, m.created_at);
      candidates.push({ type: 'manual', id: m.id, ref_no: m.order_no || `manual#${m.id}`,
        receiver_no: m.receiver_no, amount: Number(m.amount), status: m.status,
        created_at: m.created_at, already_linked: !!(m.order_no && m.order_no === o.order_no), ...sc });
    }
    candidates.sort((a, b) => b.score - a.score);

    res.ok({
      order: { id: o.id, order_no: o.order_no, order_type: o.order_type, amount, receiver_no: o.receiver_no, order_at: o.order_at },
      candidates: candidates.slice(0, 10),
    });
  } catch (err) {
    res.fail(err.message || 'AI 匹配失败');
  }
});

// POST /admin/gpo-orders/:id/ai-match/confirm — link the chosen candidate.
// body: { candidate_type: 'task'|'manual', candidate_id }
router.post('/:id/ai-match/confirm', async (req, res) => {
  try {
    const id   = Number(req.params.id);
    const type = String(req.body?.candidate_type || '');
    const cid  = Number(req.body?.candidate_id);
    if (!cid || !['task', 'manual'].includes(type)) return res.fail('参数错误');

    const [[o]] = await pool.execute('SELECT order_no FROM gpo_account_orders WHERE id=?', [id]);
    if (!o) return res.fail('底层订单不存在');

    if (type === 'task') {
      const [[task]] = await pool.execute('SELECT id, task_no, provider_order_id FROM gateway_payout_tasks WHERE id=?', [cid]);
      if (!task) return res.fail('代付任务不存在');
      if (task.provider_order_id && task.provider_order_id !== o.order_no) {
        return res.fail(`该任务已关联订单号 ${task.provider_order_id}，请先核对`);
      }
      await pool.execute('UPDATE gateway_payout_tasks SET provider_order_id=?, updated_at=NOW() WHERE id=?', [o.order_no, task.id]);
      return res.ok({ matched: 'task', ref_no: task.task_no });
    }

    const [[mt]] = await pool.execute('SELECT id, order_no FROM gpo_manual_transfers WHERE id=?', [cid]);
    if (!mt) return res.fail('代收/手动订单不存在');
    if (mt.order_no && mt.order_no !== o.order_no) {
      return res.fail(`该订单已关联 ${mt.order_no}，请先核对`);
    }
    await pool.execute('UPDATE gpo_manual_transfers SET order_no=?, updated_at=NOW() WHERE id=?', [o.order_no, mt.id]);
    res.ok({ matched: 'manual', ref_no: o.order_no });
  } catch (err) {
    res.fail(err.message || '关联失败');
  }
});

// GET /admin/gpo-orders/accounts — accounts that have stored orders, for the filter.
router.get('/accounts', async (req, res) => {
  try {
    const [rows] = await pool.execute(
      // last_synced_at:这个账号的底层订单快照是什么时候拉的。
      // 界面必须显示它——这张表是判断"钱到底出没出去"的依据,一个会过期的数字如果不显示多旧,迟早有人拿它做资金判断。
      `SELECT o.protocol_account_id AS id, a.mobile_no, a.gpo_code,
              MAX(o.synced_at) AS last_synced_at,
              TIMESTAMPDIFF(MINUTE, MAX(o.synced_at), NOW()) AS synced_age_minutes
         FROM gpo_account_orders o
         LEFT JOIN gpo_protocol_accounts a ON a.id = o.protocol_account_id
        GROUP BY o.protocol_account_id, a.mobile_no, a.gpo_code
        ORDER BY a.mobile_no`
    );
    res.ok(rows);
  } catch (err) {
    res.fail(err.message || 'Failed to load accounts');
  }
});

module.exports = router;
