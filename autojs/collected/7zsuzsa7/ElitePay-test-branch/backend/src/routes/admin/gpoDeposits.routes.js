'use strict';

/**
 * Admin — GPO 代收订单 (deposit orders) management & 对账.
 * Mounted at /api/admin/gpo-deposits.
 */

const express = require('express');
const pool = require('../../config/db');
const adminAuth = require('../../middleware/adminAuth');
const requirePermission = require('../../middleware/requirePermission');
const deposit = require('../../services/deposit.service');
const sandbox = require('../../services/sandbox.service');

const router = express.Router();
router.use(adminAuth);

// 沙盒测试单只允许 模拟/重发回调:manual-success 会给商户真实上分,必须挡住。
async function isSandboxOrder(id) {
  const [[o]] = await pool.execute(`SELECT environment FROM gateway_deposit_orders WHERE id=? LIMIT 1`, [Number(id)]);
  return o?.environment === 'sandbox';
}

// GET / — paginated, filterable list
router.get('/', async (req, res) => {
  try {
    const page = Math.max(1, Number(req.query.page) || 1);
    const size = Math.min(200, Math.max(1, Number(req.query.page_size) || 50));
    const { status, merchant_id, date_from, date_to, order_no, merchant_order_no, customer_mobile, environment } = req.query;

    const where = ['1=1'];
    const params = [];
    if (status) { where.push('o.status = ?'); params.push(status); }
    if (environment) { where.push('o.environment = ?'); params.push(environment === 'sandbox' ? 'sandbox' : 'live'); }
    if (merchant_id) { where.push('o.merchant_id = ?'); params.push(Number(merchant_id)); }
    if (order_no) { where.push('o.order_no LIKE ?'); params.push(`%${order_no}%`); }
    if (merchant_order_no) { where.push('o.merchant_order_no LIKE ?'); params.push(`%${merchant_order_no}%`); }
    if (customer_mobile) { where.push('o.customer_mobile LIKE ?'); params.push(`%${customer_mobile}%`); }
    if (date_from) { where.push('o.created_at >= ?'); params.push(`${date_from} 00:00:00`); }
    if (date_to) { where.push('o.created_at <= ?'); params.push(`${date_to} 23:59:59`); }

    const whereSql = where.join(' AND ');
    const [[summary]] = await pool.execute(
      `SELECT COUNT(*) AS total, COALESCE(SUM(o.settle_amount),0) AS sum_settle
         FROM gateway_deposit_orders o WHERE ${whereSql}`, params
    );

    const exportAll = req.query.all === '1';
    const limitClause = exportAll ? 'LIMIT 5000' : `LIMIT ${size} OFFSET ${(page - 1) * size}`;

    const [rows] = await pool.execute(
      `SELECT o.id, o.order_no, o.merchant_id, m.merchant_name, o.merchant_order_no, o.environment,
              o.amount, o.currency, o.status, o.customer_mobile, o.fee_mode,
              o.cashout_amount, o.cashout_fee, o.customer_pay_amount, o.credited_amount,
              o.merchant_fee, o.settle_amount, o.notify_status, o.notify_count,
              o.created_at, o.paid_at, o.expired_at,
              a.gpo_account_id, a.allocation_policy, a.allocation_fallback_reason, a.region_match,
              a.cashout_order_no, a.failure_code, a.failure_reason,
              pa.mobile_no AS account_mobile, pa.gpo_code AS account_code
         FROM gateway_deposit_orders o
         LEFT JOIN gateway_merchants m ON m.id = o.merchant_id
         LEFT JOIN gateway_deposit_attempts a ON a.id = (
           SELECT x.id FROM gateway_deposit_attempts x WHERE x.deposit_order_id = o.id ORDER BY x.id DESC LIMIT 1)
         LEFT JOIN gpo_protocol_accounts pa ON pa.id = a.gpo_account_id
        WHERE ${whereSql}
        ORDER BY o.id DESC
        ${limitClause}`, params
    );

    res.ok({ list: rows, total: Number(summary.total || 0), page, page_size: size, sum_settle: Number(summary.sum_settle || 0) });
  } catch (err) {
    res.fail(err.message || 'Failed to load deposit orders');
  }
});

// GET /stats — 代收数据概览（必须在 /:id 之前注册，否则被当作 id）
router.get('/stats', async (req, res) => {
  try { res.ok(await deposit.stats()); }
  catch (err) { res.fail(err.message || 'Failed to load stats'); }
});

// GET /issues — 待复核队列(必须在 /:id 之前注册,否则被当作 id)。
// 单笔详情里早就带 issues 了,但那要先知道该看哪一笔;这条给的是「有哪些要看」。
router.get('/issues', async (req, res) => {
  try {
    const resolved = String(req.query.resolved || '0') === '1';
    const size = Math.min(200, Math.max(1, Number(req.query.page_size) || 50));
    const [rows] = await pool.execute(
      `SELECT i.id, i.order_id, i.attempt_id, i.code, i.detail,
              i.resolved_at, i.resolved_by, i.resolution, i.created_at,
              o.order_no, o.merchant_order_no, o.status AS order_status,
              o.amount, o.currency, o.customer_mobile, o.merchant_id,
              a.cashout_order_no, a.gpo_account_id
         FROM gateway_deposit_issues i
         JOIN gateway_deposit_orders o ON o.id = i.order_id
         LEFT JOIN gateway_deposit_attempts a ON a.id = i.attempt_id
        WHERE i.resolved_at IS ${resolved ? 'NOT NULL' : 'NULL'}
        ORDER BY i.id DESC
        LIMIT ${size}`
    );
    res.ok({ items: rows, resolved });
  } catch (err) {
    res.fail(err.message || 'Failed to load deposit issues');
  }
});

// GET /:id — full detail
router.get('/:id', async (req, res) => {
  try {
    const id = Number(req.params.id);
    const [[order]] = await pool.execute(
      `SELECT o.*, m.merchant_name FROM gateway_deposit_orders o
         LEFT JOIN gateway_merchants m ON m.id=o.merchant_id WHERE o.id=?`, [id]
    );
    if (!order) return res.fail('代收订单不存在', 404);

    const [attempts] = await pool.execute(
      `SELECT a.*, pa.mobile_no AS account_mobile, pa.gpo_code AS account_code
         FROM gateway_deposit_attempts a
         LEFT JOIN gpo_protocol_accounts pa ON pa.id = a.gpo_account_id
        WHERE a.deposit_order_id=? ORDER BY a.id ASC`, [id]
    );
    const [logs] = await pool.execute(
      `SELECT id, action, message, payload_json, actor_type, actor_id, created_at
         FROM gateway_deposit_order_logs WHERE order_id=? ORDER BY id ASC`, [id]
    );
    const norm10 = String(order.customer_mobile || '').replace(/\D/g, '').slice(-10);
    let sms = [];
    if (norm10) {
      [sms] = await pool.execute(
        `SELECT id, device_code, sim_number, from_number, content, msg_type, parsed_amount, parsed_ref,
                reply_status, received_at
           FROM gcash_sms_inbox
          WHERE RIGHT(REPLACE(REPLACE(REPLACE(COALESCE(from_number,''),'+',''),'-',''),' ',''),10)=?
             OR RIGHT(REPLACE(REPLACE(REPLACE(COALESCE(sim_number,''),'+',''),'-',''),' ',''),10)=?
          ORDER BY id DESC LIMIT 50`, [norm10, norm10]
      ).catch(() => [[]]);
    }
    const [merchant_ledger] = await pool.execute(
      `SELECT id, change_type, amount, balance_before, balance_after, ref_type, ref_id, ref_no, remark, created_at
         FROM gateway_merchant_balance_logs WHERE ref_type='deposit_order' AND ref_id=? ORDER BY id ASC`, [id]
    );
    const [issues] = await pool.execute('SELECT * FROM gateway_deposit_issues WHERE order_id=? ORDER BY id DESC', [id]);
    const [callback_events] = await pool.execute('SELECT id,event_key,status,attempts,last_error,next_retry_at,sent_at FROM gateway_deposit_callbacks WHERE order_id=? ORDER BY id DESC', [id]);
    const callbacks = logs.filter(l => l.action === 'callback');

    res.ok({ order, attempts, logs, sms, merchant_ledger, callbacks, issues, callback_events });
  } catch (err) {
    res.fail(err.message || 'Failed to load deposit order');
  }
});

// POST /:id/sandbox-simulate {result:'success'|'failed'} — 仅沙盒单,模拟支付结果并回调
router.post('/:id/sandbox-simulate', async (req, res) => {
  try {
    const result = req.body?.result === 'failed' ? 'failed' : 'success';
    const r = await sandbox.finishSandboxDeposit(Number(req.params.id), result,
      { actorType: 'admin', actorId: req.admin?.id || null });
    if (!r.ok) return res.fail(r.reason === 'terminal' ? '订单已是终态' : '非沙盒单', 400);
    res.ok({ ok: true, result });
  } catch (err) {
    res.fail(err.message || 'Sandbox simulate failed');
  }
});

// POST /:id/manual-success — force credit (idempotent)
router.post('/:id/manual-success', requirePermission('action.gpo_deposit.manual'), async (req, res) => {
  try {
    if (await isSandboxOrder(req.params.id)) return res.fail('沙盒测试单请用「模拟成功/模拟失败」', 400);
    const r = await deposit.markDepositSuccess(Number(req.params.id), { via: 'manual', actor: req.admin?.id || 'admin', attemptId: req.body?.attempt_id, reason: req.body?.reason });
    if (r?.notFound) return res.fail('代收订单不存在', 404);
    if (!r.ok) return res.fail(`官方到账尚未核实: ${r.code || 'pending'}`, 409);
    res.ok(r);
  } catch (err) {
    res.fail(err.message || 'Manual success failed');
  }
});

// POST /:id/manual-fail {reason}
router.post('/:id/manual-fail', requirePermission('action.gpo_deposit.manual'), async (req, res) => {
  try {
    const reason = String(req.body?.reason || '').slice(0, 480) || 'Manually failed by admin';
    const r = await deposit.markFailed(Number(req.params.id), { code: 'MANUAL_FAIL', reason, actor: req.admin?.id || 'admin' });
    if (r?.notFound) return res.fail('代收订单不存在', 404);
    res.ok(r);
  } catch (err) {
    res.fail(err.message || 'Manual fail failed');
  }
});

// POST /:id/re-notify — resend merchant callback
router.post('/:id/re-notify', async (req, res) => {
  try {
    const ok = await deposit.fireCallback(Number(req.params.id));
    res.ok({ sent: ok });
  } catch (err) {
    res.fail(err.message || 'Re-notify failed');
  }
});

// POST /:id/redispatch {fee_mode?} — 运营重新分配账号并重发底层 Pa Cash Out
router.post('/:id/redispatch', async (req, res) => {
  try {
    const feeMode = ['full_credit', 'fit_balance'].includes(req.body?.fee_mode) ? req.body.fee_mode : null;
    const r = await deposit.redispatch(Number(req.params.id), { actor: req.admin?.id || 'admin', feeMode, force: req.body?.force === true });
    if (r?.notFound) return res.fail('代收订单不存在', 404);
    res.ok({ ok: true, order_no: r?.order?.order_no, status: r?.order?.status, attempt_id: r?.attemptId });
  } catch (err) {
    res.fail(err.message || '重新分配失败', err.status || 400);
  }
});

module.exports = router;
