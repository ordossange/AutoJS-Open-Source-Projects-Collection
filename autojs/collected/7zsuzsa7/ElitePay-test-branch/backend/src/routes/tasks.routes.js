const express = require('express');
const pool = require('../config/db');
const { writeTaskLog } = require('../services/taskLogService');
const { resolveReceiverAccount } = require('../services/receiverRegionService');
const { finalizeSuccess, notifyPayoutResult } = require('../services/taskFinalization.service');
const { transition: taskTransition, TransitionError } = require('../services/taskTransition.service');
const adminAuth = require('../middleware/adminAuth');

const router = express.Router();

const TASK_STATUSES = new Set(['pending', 'running', 'submitted', 'success', 'failed', 'manual', 'cancelled']);
const ACTIVE_TASK_STATUSES = ['running', 'submitted']; // manual is terminal — never re-claim it

const toDb = v => (v === undefined ? null : v);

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

function toDecimal(value, fallback = null) {
  if (value === null || value === undefined || value === '') return fallback;
  const number = Number(String(value).replace(/,/g, '').trim());
  return Number.isFinite(number) ? number : fallback;
}

function publicTask(row) {
  if (!row) return null;
  return {
    id: row.id,
    task_no: row.task_no,
    merchant_id: row.merchant_id,
    merchant_order_no: row.merchant_order_no,
    payout_account_name: row.payout_account_name,
    payout_account_no: row.payout_account_no,
    payout_bank_name: row.payout_bank_name,
    amount: Number(row.amount || 0),
    fee: Number(row.fee || 0),
    status: row.status,
    priority: row.priority,
    remark: row.remark,
    assigned_device_id: row.assigned_device_id,
    protocol_account_id: row.protocol_account_id,
    provider: row.provider,
    cloud_phone_id: row.cloud_phone_id,
    claimed_at: row.claimed_at,
    submitted_at: row.submitted_at,
    finished_at: row.finished_at,
    created_at: row.created_at,
    updated_at: row.updated_at
  };
}

async function ensureDevice(conn, deviceCode) {
  await conn.execute(
    `INSERT INTO gateway_devices (device_code, status, last_seen_at, created_at, updated_at)
     VALUES (?, 'idle', NOW(), NOW(), NOW())
     ON DUPLICATE KEY UPDATE last_seen_at=NOW(), updated_at=NOW()`,
    [deviceCode]
  );
  const [[device]] = await conn.execute(
    `SELECT id, device_code, device_name, status, enabled, current_task_id FROM gateway_devices WHERE device_code = ? LIMIT 1 FOR UPDATE`,
    [deviceCode]
  );
  return device;
}

router.post('/', adminAuth, async (req, res, next) => {
  const conn = await pool.getConnection();
  try {
    const {
      merchant_id = null,
      merchant_order_no = '',
      payout_account_name: rawAccountName = '',
      payout_account_no = '',
      payout_bank_name = '',
      payment_method = 'GCASH',
      receiver_name = '',
      amount,
      fee = 0,
      priority = 100,
      remark = '',
      provider = null,
      cloud_phone_id = null
    } = req.body || {};
    const payout_account_name = rawAccountName || receiver_name;

    const amountNum = toDecimal(amount);
    const feeNum = toDecimal(fee, 0);
    if (!payout_account_no) return res.fail('payout_account_no is required');
    if (!amountNum || amountNum <= 0) return res.fail('amount must be greater than 0');

    await conn.beginTransaction();

    // Resolve region and preferred GPO binding for this receiver account
    const accountNo = String(payout_account_no).trim();
    const resolved = await resolveReceiverAccount(conn, accountNo, amountNum);

    const effectiveAccountId = resolved.account_id || null;

    const taskNo = `GW${Date.now()}${Math.floor(Math.random() * 1000).toString().padStart(3, '0')}`;
    const [result] = await conn.execute(
      `INSERT INTO gateway_payout_tasks
       (task_no, merchant_id, merchant_order_no, payout_account_name, payout_account_no,
        payout_bank_name, payment_method, receiver_region, preferred_gpo_code, hold_reason, hold_until,
        amount, fee, status, priority, assigned_device_id,
        protocol_account_id, provider, cloud_phone_id, remark, created_at, updated_at)
       VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, 'pending', ?, NULL, ?, ?, ?, ?, NOW(), NOW())`,
      [
        taskNo,
        merchant_id || null,
        merchant_order_no || null,
        payout_account_name || null,
        accountNo,
        payout_bank_name || null,
        payment_method || 'GCASH',
        resolved.region || null,
        resolved.gpo_code || null,
        resolved.hold_reason || null,
        resolved.hold_until || null,
        amountNum,
        feeNum,
        Number(priority || 100),
        effectiveAccountId,
        provider || null,
        cloud_phone_id || null,
        remark || null
      ]
    );

    await writeTaskLog(conn, result.insertId, 'created', 'Task created by admin', req.body, 'admin', null);
    await conn.commit();
    res.ok({ id: result.insertId, task_no: taskNo, held: !!resolved.hold_until }, 'created');
  } catch (err) {
    try { await conn.rollback(); } catch (_) {}
    next(err);
  } finally {
    conn.release();
  }
});

router.post('/claim', async (req, res, next) => {
  // Cloud phone / Device task claiming has been disabled in GPO gateway
  res.ok({ task: null });
});

router.post('/:id/progress', async (req, res, next) => {
  const taskId = Number(req.params.id);
  const { status = 'running', message = '', payload = null } = req.body || {};
  if (!TASK_STATUSES.has(status)) return res.fail('invalid task status');

  const terminalStatuses = new Set(['success', 'failed', 'manual', 'cancelled']);

  // Terminal state changes MUST go through the state machine to prevent double finalization.
  if (terminalStatuses.has(status)) {
    try {
      await taskTransition({
        taskId,
        to:        status,
        message:   message || null,
        actorType: 'device',
        actorId:   null,
      });
      return res.ok({ id: taskId, status });
    } catch (err) {
      if (err instanceof TransitionError) {
        // INVALID_TRANSITION = task already moved to terminal, idempotent — return ok
        if (err.code === 'INVALID_TRANSITION') return res.ok({ id: taskId, status, skipped: true });
        return res.fail(err.message, 400);
      }
      return next(err);
    }
  }

  // Non-terminal (running / submitted): direct update with idempotency guard.
  const conn = await pool.getConnection();
  try {
    await conn.beginTransaction();
    const [[task]] = await conn.execute(
      `SELECT id, status, assigned_device_id FROM gateway_payout_tasks WHERE id=? LIMIT 1 FOR UPDATE`,
      [taskId]
    );
    if (!task) { await conn.rollback(); return res.fail('task not found', 404); }

    // Skip silently if task already reached a terminal state.
    if (terminalStatuses.has(task.status)) {
      await conn.rollback();
      return res.ok({ id: taskId, status: task.status, skipped: true });
    }

    await conn.execute(
      `UPDATE gateway_payout_tasks
       SET status=?, result_message=?, result_payload_json=?,
           submitted_at=IF(?='submitted' AND submitted_at IS NULL, NOW(), submitted_at),
           updated_at=NOW()
       WHERE id=?`,
      [status, message || null, payload ? JSON.stringify(payload) : null, status, taskId]
    );
    await writeTaskLog(conn, taskId, `status_${status}`,
      message || `Status → ${status}`, payload, 'device', task.assigned_device_id || null);
    await conn.commit();
    return res.ok({ id: taskId, status });
  } catch (err) {
    try { await conn.rollback(); } catch (_) {}
    return next(err);
  } finally {
    conn.release();
  }
});

router.get('/stats', adminAuth, async (req, res, next) => {
  try {
    const gpoWhere = req.query.channel === 'gpo'
      ? `WHERE (provider_code='gpo' OR provider_code IS NULL OR provider_code='')`
      : '';
    const [[row]] = await pool.execute(
      `SELECT
         SUM(status='pending')   AS pending,
         SUM(status='running')   AS running,
         SUM(status='submitted') AS submitted,
         SUM(status='manual')    AS manual,
         SUM(status='cancelled') AS cancelled,
         SUM(status='success' AND DATE(finished_at)=CURDATE())  AS today_success,
         SUM(status='failed'  AND DATE(finished_at)=CURDATE())  AS today_failed,
         SUM(status='cancelled' AND DATE(finished_at)=CURDATE()) AS today_cancelled,
         SUM(status='success' AND DATE(finished_at)=CURDATE() AND protocol_enabled = 1) AS today_protocol_success,
         SUM(IF(status='success' AND DATE(finished_at)=CURDATE(), amount, 0)) AS today_volume,
         SUM(notify_url IS NOT NULL AND callback_status='failed') AS callback_failed
       FROM gateway_payout_tasks ${gpoWhere}`
    );
    res.ok({
      pending:          Number(row.pending  || 0),
      running:          Number(row.running  || 0),
      submitted:        Number(row.submitted|| 0),
      manual:           Number(row.manual   || 0),
      cancelled:        Number(row.cancelled|| 0),
      today_success:    Number(row.today_success  || 0),
      today_failed:     Number(row.today_failed   || 0),
      today_cancelled:  Number(row.today_cancelled|| 0),
      today_protocol_success: Number(row.today_protocol_success || 0),
      today_volume:     Number(row.today_volume || 0),
      callback_failed:  Number(row.callback_failed || 0),
    });
  } catch (err) { next(err); }
});

router.get('/', adminAuth, async (req, res, next) => {
  try {
    const { status = '', device_id = '', merchant_id = '', keyword = '', callback_status = '', date_from = '', date_to = '', channel = '', page = 1, page_size = 50 } = req.query;
    const pageNum = Math.max(1, Number(page || 1));
    const pageSize = Math.max(1, Math.min(200, Number(page_size || 50)));
    const offset = (pageNum - 1) * pageSize;
    const where = [];
    const params = [];

    // GPO channel ops view: only tasks routed to GPO (provider_code='gpo') plus
    // ops/manually-created ones (no provider_code). Four-party tasks are excluded.
    if (channel === 'gpo') where.push(`(t.provider_code='gpo' OR t.provider_code IS NULL OR t.provider_code='')`);

    // Support comma-separated multi-status: e.g. status=pending,manual
    if (status) {
      const statuses = status.split(',').map(s => s.trim()).filter(s => TASK_STATUSES.has(s));
      if (statuses.length === 1) {
        where.push('t.status=?'); params.push(statuses[0]);
      } else if (statuses.length > 1) {
        where.push(`t.status IN (${statuses.map(() => '?').join(',')})`);
        params.push(...statuses);
      }
    }
    if (device_id)       { where.push('t.assigned_device_id=?'); params.push(Number(device_id)); }
    if (merchant_id)     { where.push('t.merchant_id=?');        params.push(Number(merchant_id)); }
    if (callback_status) { where.push('t.callback_status=?');    params.push(callback_status); }
    if (date_from) { where.push('t.created_at >= ?'); params.push(`${date_from} 00:00:00`); }
    if (date_to)   { where.push('t.created_at <= ?'); params.push(`${date_to} 23:59:59`); }
    if (keyword) {
      where.push('(t.task_no LIKE ? OR t.merchant_order_no LIKE ? OR t.payout_account_no LIKE ?)');
      const kw = `%${keyword}%`;
      params.push(kw, kw, kw);
    }

    const whereSql = where.length ? `WHERE ${where.join(' AND ')}` : '';
    const [[{ total }]] = await pool.execute(`SELECT COUNT(*) AS total FROM gateway_payout_tasks t ${whereSql}`, params);

    // all=1 → export mode (skip pagination, capped)
    const exportAll = req.query.all === '1';
    const limitSql = exportAll ? 'LIMIT 5000' : 'LIMIT ? OFFSET ?';
    const limitParams = exportAll ? [] : [pageSize, offset];

    const [rows] = await pool.execute(
      `SELECT t.*, d.device_code, d.device_name,
              t.protocol_enabled AS binding_is_protocol,
              ${failureReasonSql('t')} AS failure_reason,
              pa.gpo_code AS protocol_gpo_code,
              m.merchant_name
       FROM gateway_payout_tasks t
       LEFT JOIN gateway_devices d ON d.id=t.assigned_device_id
       LEFT JOIN gpo_protocol_accounts pa ON pa.id=t.protocol_account_id
       LEFT JOIN gateway_merchants m ON m.id=t.merchant_id
       ${whereSql}
       ORDER BY t.id DESC
       ${limitSql}`,
      [...params, ...limitParams]
    );
    res.ok({ list: rows, total: Number(total), page: pageNum, page_size: pageSize });
  } catch (err) {
    next(err);
  }
});

router.get('/:id', adminAuth, async (req, res, next) => {
  try {
    const taskId = Number(req.params.id);
    const [[task]] = await pool.execute(
      `SELECT t.*, d.device_code, d.device_name,
              t.protocol_enabled AS binding_is_protocol,
              ${failureReasonSql('t')} AS failure_reason,
              pa.gpo_code AS protocol_gpo_code,
              m.merchant_name
       FROM gateway_payout_tasks t
       LEFT JOIN gateway_devices d ON d.id=t.assigned_device_id
       LEFT JOIN gpo_protocol_accounts pa ON pa.id=t.protocol_account_id
       LEFT JOIN gateway_merchants m ON m.id=t.merchant_id
       WHERE t.id=? LIMIT 1`,
      [taskId]
    );
    if (!task) return res.fail('task not found', 404);

    const [logs] = await pool.execute(
      `SELECT * FROM gateway_task_logs WHERE task_id=? ORDER BY id ASC`,
      [taskId]
    );
    res.ok({ task, logs });
  } catch (err) {
    next(err);
  }
});

router.post('/:id/release-device', adminAuth, async (req, res, next) => {
  const conn = await pool.getConnection();
  try {
    const taskId = Number(req.params.id);
    await conn.beginTransaction();

    const [[task]] = await conn.execute(
      `SELECT id, assigned_device_id, status FROM gateway_payout_tasks WHERE id=? LIMIT 1`,
      [taskId]
    );
    if (!task) { await conn.rollback(); return res.fail('task not found', 404); }

    if (task.assigned_device_id) {
      await conn.execute(
        `UPDATE gateway_devices SET current_task_id=NULL, status='idle', updated_at=NOW() WHERE id=?`,
        [task.assigned_device_id]
      );
    }

    await writeTaskLog(conn, taskId, 'device_released', 'Device released manually', null, 'system', null);
    await conn.commit();
    res.ok({ id: taskId, task_status: task.status });
  } catch (err) {
    try { await conn.rollback(); } catch (_) {}
    next(err);
  } finally {
    conn.release();
  }
});

module.exports = router;
