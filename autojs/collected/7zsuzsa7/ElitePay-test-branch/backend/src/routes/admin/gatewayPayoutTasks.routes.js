'use strict';

const router = require('express').Router();
const db = require('../../config/db');
const adminAuth = require('../../middleware/adminAuth');
const { notifyPayout } = require('../../services/merchantCallback.service');
const { finishSandboxPayout } = require('../../services/sandbox.service');

router.use(adminAuth);

function failureReasonSql(taskAlias = 't') {
  return `COALESCE(
    CASE
      WHEN ${taskAlias}.status IN ('manual','failed','cancelled') THEN NULLIF(${taskAlias}.result_message, '')
      ELSE NULL
    END,
    (
      SELECT NULLIF(q.reason, '')
      FROM gateway_manual_fallback_queue q
      WHERE q.task_id = ${taskAlias}.id
      ORDER BY q.id DESC
      LIMIT 1
    ),
    (
      SELECT NULLIF(l.message, '')
      FROM gateway_task_logs l
      WHERE l.task_id = ${taskAlias}.id
        AND (
          l.action IN (
            'manual_failure_detail',
            'manual',
            'failed',
            'force_cancel',
            'cancel',
            'status_manual',
            'status_failed',
            'status_cancelled'
          )
        )
      ORDER BY l.id DESC
      LIMIT 1
    )
  )`;
}

// ── Stats ─────────────────────────────────────────────────────────────────────
router.get('/stats', async (req, res) => {
  try {
    const { is_test, date_from, date_to, merchant_id } = req.query;
    const where = [];
    if (is_test === '1') where.push("task_no LIKE 'TEST%'");
    if (is_test === '0') where.push("task_no NOT LIKE 'TEST%'");
    const w = where.length ? 'WHERE ' + where.join(' AND ') : '';
    const [[row]] = await db.execute(
      `SELECT
         SUM(status='pending')                                                            AS pending,
         SUM(status='running')                                                            AS running,
         SUM(status='manual')                                                             AS manual,
         SUM(status='failed')                                                             AS failed,
         SUM(status='success' AND DATE(created_at)=CURDATE())                            AS today_count,
         COALESCE(SUM(CASE WHEN status='success' AND DATE(created_at)=CURDATE() THEN amount END), 0)
                                                                                          AS today_amount,
         SUM(status='cancelled' AND DATE(created_at)=CURDATE())                          AS today_cancelled
       FROM gateway_payout_tasks ${w}`
    );

    // 选定范围汇总(与列表筛选一致:created_at 日期范围 + 商户 + is_test)
    const rW = [...where]; const rP = [];
    if (date_from)   { rW.push('created_at>=?');  rP.push(`${date_from} 00:00:00`); }
    if (date_to)     { rW.push('created_at<=?');  rP.push(`${date_to} 23:59:59`); }
    if (merchant_id) { rW.push('merchant_id=?');  rP.push(merchant_id); }
    const rw = rW.length ? 'WHERE ' + rW.join(' AND ') : '';
    const [[range]] = await db.execute(
      `SELECT COUNT(*) AS count,
              SUM(status='success')                                        AS success_count,
              COALESCE(SUM(CASE WHEN status='success' THEN amount END),0)  AS success_amount,
              COALESCE(SUM(CASE WHEN status='success' THEN fee END),0)     AS fee,
              SUM(status='failed')                                         AS failed_count
         FROM gateway_payout_tasks ${rw}`, rP
    );
    res.ok({ ...row, range: { ...range, date_from: date_from || null, date_to: date_to || null } });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

// ── List ──────────────────────────────────────────────────────────────────────
router.get('/', async (req, res) => {
  const { status, merchant_id, provider_code, callback_status, keyword, payout_account_no, protocol_account_id, is_test, environment, date_from, date_to, page = 1, page_size = 20 } = req.query;
  const limit  = Math.min(Number(page_size) || 20, 100);
  const offset = (Math.max(Number(page) || 1, 1) - 1) * limit;
  const where  = [];
  const params = [];

  if (status)        { where.push('t.status=?');        params.push(status); }
  if (merchant_id)   { where.push('t.merchant_id=?');   params.push(merchant_id); }
  if (provider_code) { where.push('t.provider_code=?'); params.push(provider_code); }
  if (callback_status) { where.push('t.callback_status=?'); params.push(callback_status); }
  if (date_from)     { where.push('t.created_at>=?');   params.push(`${date_from} 00:00:00`); }
  if (date_to)       { where.push('t.created_at<=?');   params.push(`${date_to} 23:59:59`); }
  if (keyword) {
    where.push('(t.task_no LIKE ? OR t.merchant_order_no LIKE ?)');
    params.push(`%${keyword}%`, `%${keyword}%`);
  }
  if (payout_account_no) {
    where.push('t.payout_account_no LIKE ?');
    params.push(`%${payout_account_no}%`);
  }
  if (protocol_account_id) {
    where.push('t.protocol_account_id=?');
    params.push(protocol_account_id);
  }
  if (is_test === '1')  { where.push("t.task_no LIKE 'TEST%'"); }
  if (is_test === '0')  { where.push("t.task_no NOT LIKE 'TEST%'"); }
  if (environment)      { where.push('t.environment=?'); params.push(environment === 'sandbox' ? 'sandbox' : 'live'); }

  const w = where.length ? 'WHERE ' + where.join(' AND ') : '';

  try {
    const exportAll = req.query.all === '1';
    const limitClause = exportAll ? 'LIMIT 5000' : 'LIMIT ? OFFSET ?';
    const listParams = exportAll ? params : [...params, limit, offset];
    const [rows] = await db.execute(
      `SELECT t.id, t.task_no, t.merchant_id, t.merchant_order_no, t.environment,
              t.amount, t.fee, COALESCE(t.currency, m.currency, 'PHP') AS currency,
              t.payout_account_no, t.payout_account_name, t.payout_bank_name,
              t.payment_method,
              t.status, t.result_message, t.provider_code, t.provider_order_id,
              ${failureReasonSql('t')} AS failure_reason,
              t.notify_url, t.callback_status,
              t.protocol_enabled, t.protocol_account_id,
              t.remark, t.priority,
              t.created_at, t.updated_at, t.claimed_at, t.lock_version,
              m.merchant_name, m.merchant_code, m.notify_url
       FROM gateway_payout_tasks t
       JOIN gateway_merchants m ON m.id = t.merchant_id
       ${w}
       ORDER BY t.id DESC
       ${limitClause}`,
      listParams
    );

    const [[{ total }]] = await db.execute(
      `SELECT COUNT(*) AS total
       FROM gateway_payout_tasks t
       JOIN gateway_merchants m ON m.id = t.merchant_id
       ${w}`,
      params
    );

    res.ok({ list: rows, total, page: Number(page), page_size: limit });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

// ── Sandbox simulate ─────────────────────────────────────────────────────────
// POST /:id/sandbox-simulate {result:'success'|'failed'} — 仅沙盒单可用,发商户回调。
router.post('/:id/sandbox-simulate', async (req, res) => {
  const result = req.body?.result === 'failed' ? 'failed' : 'success';
  try {
    const flipped = await finishSandboxPayout(Number(req.params.id), result,
      { actorType: 'admin', actorId: req.admin?.id || null });
    if (!flipped) return res.fail('非沙盒单或已是终态', 400);
    res.ok({ ok: true, result });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

// ── Detail ────────────────────────────────────────────────────────────────────
router.get('/:id', async (req, res) => {
  try {
    const [rows] = await db.execute(
      `SELECT t.*,
              ${failureReasonSql('t')} AS failure_reason,
              m.merchant_name, m.merchant_code,
              (SELECT o.raw_json FROM gpo_account_orders o
                WHERE o.order_no = t.provider_order_id
                ORDER BY o.id DESC LIMIT 1) AS gpo_order_raw
       FROM gateway_payout_tasks t
       JOIN gateway_merchants m ON m.id = t.merchant_id
       WHERE t.id = ?
       LIMIT 1`,
      [req.params.id]
    );
    if (!rows[0]) return res.fail('Not found', 404);

    const [logs] = await db.execute(
      `SELECT l.id, l.action, l.message, l.payload_json, l.actor_type, l.actor_id, l.created_at
       FROM gateway_task_logs l
       WHERE l.task_id = ?
       ORDER BY l.id ASC`,
      [rows[0].id]
    );

    res.ok({ ...rows[0], task_logs: logs });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

// ── Resend callback ───────────────────────────────────────────────────────────
router.post('/:id/resend-callback', async (req, res) => {
  try {
    const [[task]] = await db.execute(
      `SELECT t.id, t.task_no, t.merchant_id, t.merchant_order_no,
              t.amount, t.fee, t.currency, t.status,
              t.notify_url, t.payout_account_no, t.result_message, t.finished_at,
              m.api_secret
       FROM gateway_payout_tasks t
       JOIN gateway_merchants m ON m.id = t.merchant_id
       WHERE t.id = ? LIMIT 1`,
      [req.params.id]
    );
    if (!task) return res.fail('Task not found', 404);
    if (!task.notify_url) return res.fail('Task has no notify_url configured');
    if (!['success', 'failed', 'cancelled'].includes(task.status)) {
      return res.fail(`Cannot resend callback for task in status "${task.status}"`);
    }

    await notifyPayout(db, task);
    res.ok({ message: 'Callback resent', task_no: task.task_no, notify_url: task.notify_url });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

module.exports = router;
