'use strict';

const router = require('express').Router();
const db = require('../../config/db');
const adminAuth = require('../../middleware/adminAuth');
const requirePermission = require('../../middleware/requirePermission');
const { securityAlert } = require('../../utils/securityAlert');
const { writeTaskLog } = require('../../services/taskLogService');
const ledger = require('../../services/ledger.service');
const { notifyPayoutResult } = require('../../services/taskFinalization.service');
const { transition: taskTransition, TransitionError } = require('../../services/taskTransition.service');
const { getGpoCredentials } = require('../../utils/gpoManagementApi');
const { executeTask: executeProtocolTask } = require('../../services/gpoProtocol.service');
const { resolveProxyForMobile } = require('../../utils/proxyResolver');
const { sendPayoutCallback } = require('../../utils/payoutCallback');
const vault  = require('../../services/gateway/credentialVault.service');
const beidou = require('../../providers/payment/beidou.provider');
const galaxy = require('../../providers/payment/galaxy.provider');
const pgpay  = require('../../providers/payment/pgpay.provider');
const telegramNotify = require('../../services/telegramNotify.service');

router.use(adminAuth);
// 按动作权限码授权(super_admin 直通),不再看账号类型。放在 router.param('id') 之前:
// 否则沙盒单会先被 param 钩子以 400 拦下,权限闸门根本没机会执行。
const ACTION_BY_OP = {
  'force-complete': 'action.payout.force_success',
  'force-cancel': 'action.payout.cancel',
  'reverse': 'action.payout.reverse',
  'requeue': 'action.payout.requeue',
  'execute-protocol': 'action.payout.execute',
  'execute-beidou': 'action.payout.execute',
  'execute-galaxy': 'action.payout.execute',
  'execute-pgpay': 'action.payout.execute',
  'retry-callback': 'action.orders.payout.callback',
};
// 默认拒绝:路径不在 ACTION_BY_OP 里(比如新加了路由忘了登记)一律 403,而不是悄悄放行。
router.use((req, res, next) => {
  const m = (req.path || '').match(/^\/[^/]+\/([a-z-]+)\/?$/);
  const code = m && ACTION_BY_OP[m[1]];
  if (!code) return res.fail(`该操作未登记权限映射(${req.method} ${req.originalUrl.split('?')[0]}),已拒绝;请在 taskOperations.routes.js 的 ACTION_BY_OP 登记`, 403);
  return requirePermission(code)(req, res, next);
});

// 沙盒测试单不允许任何真实操作(强制完成会扣真实余额、execute-* 会发真实出款)。
// 终态模拟走列表的「模拟成功/模拟失败」(gatewayPayoutTasks /:id/sandbox-simulate);
// 仅放行 retry-callback(重发回调对沙盒同样有意义)。
router.param('id', async (req, res, next, id) => {
  try {
    const [[t]] = await db.execute(
      `SELECT environment FROM gateway_payout_tasks WHERE id=? LIMIT 1`, [Number(id)]
    );
    if (t && t.environment === 'sandbox' && !/retry-callback$/.test(req.path || '')) {
      return res.fail('沙盒测试单不可执行真实操作,请使用「模拟成功/模拟失败」', 400);
    }
    next();
  } catch (e) { next(e); }
});

// ── Force complete ────────────────────────────────────────────────────────────
// POST /api/admin/tasks/:id/force-complete
// Routes through unified state machine — invalid transitions are rejected.

router.post('/:id/force-complete', async (req, res) => {
  const taskId = Number(req.params.id);
  const { remark = '' } = req.body || {};
  securityAlert(
    `强制完成代付任务\n任务ID：<code>${taskId}</code>\n操作人：${req.admin?.username || req.admin?.id}\n备注：${remark || '无'}`
  ).catch(() => {});
  try {
    await taskTransition({
      taskId,
      to:        'success',
      message:   remark || 'Forced success by admin',
      remark,
      actorType: 'admin',
      actorId:   req.admin?.id || null,
    });
    res.ok({ id: taskId, status: 'success' });
  } catch (err) {
    if (err instanceof TransitionError) return res.fail(err.message, 400);
    res.fail(err.message, 500);
  }
});

// ── Force cancel ──────────────────────────────────────────────────────────────
// POST /api/admin/tasks/:id/force-cancel
// Balance unfreeze is handled inside taskTransition for cancelled transitions.

router.post('/:id/force-cancel', async (req, res) => {
  const taskId = Number(req.params.id);
  const { remark = '' } = req.body || {};
  try {
    await taskTransition({
      taskId,
      to:        'cancelled',
      message:   remark || 'Forced cancellation by admin',
      remark,
      actorType: 'admin',
      actorId:   req.admin?.id || null,
    });
    res.ok({ id: taskId, status: 'cancelled' });
  } catch (err) {
    if (err instanceof TransitionError) return res.fail(err.message, 400);
    res.fail(err.message, 500);
  }
});

// ── Reverse a succeeded payout (回冲 / chargeback) ──────────────────────────────
// POST /api/admin/tasks/:id/reverse
// success → failed, and refund amount+fee back to the merchant's available
// balance (success already deducted it). Idempotent per task via the
// payout_reversal ledger key + the status guard.
router.post('/:id/reverse', async (req, res) => {
  const taskId = Number(req.params.id);
  const { remark = '' } = req.body || {};
  const conn = await db.getConnection();
  try {
    await conn.beginTransaction();
    const [[task]] = await conn.execute(
      `SELECT id, task_no, merchant_id, currency, amount, fee, status, notify_url
         FROM gateway_payout_tasks WHERE id=? FOR UPDATE`, [taskId]);
    if (!task) { await conn.rollback(); conn.release(); return res.fail('任务不存在', 404); }
    if (task.status !== 'success') { await conn.rollback(); conn.release(); return res.fail('只有成功的代付订单才能回冲'); }

    const total = Number(task.amount) + Number(task.fee || 0);
    await conn.execute(
      `UPDATE gateway_payout_tasks
          SET status='failed', result_message=?, finished_at=NOW(),
              lock_version=lock_version+1, updated_at=NOW()
        WHERE id=?`,
      [remark || '代付回冲（成功→失败）', taskId]);
    await ledger.payoutReversal(conn, {
      merchantId: task.merchant_id, currency: task.currency || 'PHP',
      totalDeduct: total, refId: task.id, refNo: task.task_no,
      remark: `代付回冲 ${task.task_no}${remark ? '：' + remark : ''}`,
    });
    await writeTaskLog(conn, taskId, 'status_reversed',
      `代付回冲：成功→失败，退回 ${total} 到商户可用余额${remark ? '（' + remark + '）' : ''}`,
      null, 'admin', req.admin?.id || null);
    await conn.commit();
  } catch (err) {
    try { await conn.rollback(); } catch (_) {}
    conn.release();
    if (err?.code === 'ER_DUP_ENTRY') return res.fail('该订单已回冲，请勿重复操作');
    return res.fail(err.message, 500);
  }
  conn.release();

  // Notify the merchant of the reversal (best-effort).
  try {
    const [[t]] = await db.execute('SELECT * FROM gateway_payout_tasks WHERE id=?', [taskId]);
    if (t?.notify_url) sendPayoutCallback(t).catch(() => {});
    if (t?.merchant_id) {
      const text = [
        '↩️ <b>代付回冲 / Payout Reversal</b>',
        `平台订单 / Task: <code>${telegramNotify.escapeHtml(t.task_no)}</code>`,
        `商户订单 / Merchant Order: <code>${telegramNotify.escapeHtml(t.merchant_order_no || '-')}</code>`,
        `退回金额 / Refunded: ${telegramNotify.escapeHtml(t.currency || 'PHP')} ${telegramNotify.money(Number(t.amount || 0) + Number(t.fee || 0))}`,
        remark ? `备注 / Remark: ${telegramNotify.escapeHtml(remark)}` : '',
        `时间 / Time: ${telegramNotify.manilaTime()}`,
      ].filter(Boolean).join('\n');
      telegramNotify.notifyMerchant(t.merchant_id, 'payout_reversal', text).catch(() => {});
      telegramNotify.notifyAdmin('payout_reversal', text).catch(() => {});
    }
  } catch (_) {}
  res.ok({ id: taskId, status: 'failed' });
});

// ── Requeue task to pending ───────────────────────────────────────────────────
// POST /api/admin/tasks/:id/requeue
// Only allowed from manual or failed status (enforced by state machine).

router.post('/:id/requeue', async (req, res) => {
  const taskId = Number(req.params.id);
  const { remark = '' } = req.body || {};
  try {
    await taskTransition({
      taskId,
      to:        'pending',
      message:   null,
      remark:    remark || 'Task requeued by admin',
      actorType: 'admin',
      actorId:   req.admin?.id || null,
    });
    res.ok({ id: taskId, status: 'pending' });
  } catch (err) {
    if (err instanceof TransitionError) return res.fail(err.message, 400);
    res.fail(err.message, 500);
  }
});

// ── GPO Direct-Protocol execution (admin-triggered) ───────────────────────────
// POST /api/admin/tasks/:id/execute-protocol

router.post('/:id/execute-protocol', async (req, res) => {
  const taskId = Number(req.params.id);

  const conn = await db.getConnection();
  let taskRow;
  try {
    await conn.beginTransaction();
    const [[row]] = await conn.execute(
      `SELECT t.*,
              pa.id AS protocol_account_id,
              pa.gpo_code, pa.mobile_no AS gpo_login_mobile,
              pa.gpo_session_token, pa.gpo_session_at,
              b.id AS b_id, b.gpo_device_id, b.gpo_lat, b.gpo_lng, b.gpo_app_version
       FROM gateway_payout_tasks t
       JOIN gpo_protocol_accounts pa ON pa.id = t.protocol_account_id
       LEFT JOIN cloud_phone_bindings b
         ON b.protocol_account_id = pa.id AND b.status = 'active' AND b.gpo_device_id IS NOT NULL
       WHERE t.id = ? LIMIT 1 FOR UPDATE`,
      [taskId]
    );
    if (!row) { await conn.rollback(); return res.fail('Task not found', 404); }
    if (!row.protocol_account_id) { await conn.rollback(); return res.fail('Task has no protocol account'); }
    if (!['pending', 'manual'].includes(row.status)) {
      await conn.rollback();
      return res.fail(`Task status is "${row.status}", must be pending or manual`);
    }
    taskRow = row;
    await conn.commit();
  } catch (e) {
    try { await conn.rollback(); } catch (_) {}
    return res.fail(e.message, 500);
  } finally {
    conn.release();
  }

  try {
    await taskTransition({
      taskId,
      to:        'running',
      from:      taskRow.status,
      message:   'Protocol execution triggered by admin',
      actorType: 'admin',
      actorId:   req.admin?.id || null,
    });
  } catch (err) {
    if (err instanceof TransitionError) return res.fail(err.message, 400);
    return res.fail(err.message, 500);
  }

  const creds = await getGpoCredentials(taskRow.gpo_code).catch(() => null);
  if (!creds?.mpin) {
    await taskTransition({ taskId, to: 'manual', message: 'MPIN not available from GPO Management', actorType: 'admin', actorId: req.admin?.id || null }).catch(() => {});
    return res.fail('MPIN not available from GPO Management');
  }

  const binding = {
    id:                  taskRow.b_id,
    protocol_account_id: taskRow.protocol_account_id,
    gpo_device_id:       taskRow.gpo_device_id,
    gpo_login_mobile:    taskRow.gpo_login_mobile,
    gpo_lat:             taskRow.gpo_lat,
    gpo_lng:             taskRow.gpo_lng,
    gpo_app_version:     taskRow.gpo_app_version,
  };

  const proxy = await resolveProxyForMobile(taskRow.gpo_login_mobile).catch(() => null);

  let result;
  try {
    result = await executeProtocolTask(binding, taskRow, creds.mpin, proxy?.url || null);
  } catch (err) {
    result = { status: 'manual', message: 'Protocol error: ' + err.message };
  }

  // lock_retry 是**只对 worker 有意义**的中间结果:worker 那条路径靠 hold_until + auto_retry_count
  // + 下一轮认领来兜住,而一次同步的 HTTP 点击背后没有队列,没有任何东西会再来跑它。
  // 状态机也不认识这个值 —— 直接送进去会被拒,任务停在 running,而 claimNextTask 有
  // 「同一个协议账号已有 running 就不认领」的条件,那个 GPO 账号会白白停摆 30 分钟
  // (直到 releaseHeldPayoutTasks 的卡死清扫)。所以在进状态机之前收敛成 manual。
  // 对管理员来说「收款人正被另一笔单占用,已转人工」是准确且可行动的;一个卡住的任务不是。
  let lockDetail = null;
  if (result.status === 'lock_retry') {
    lockDetail = result.message;   // "Account locked: Account 09xx is locked (task 123, type ..., expires ...)"
    // 完整原因进任务时间线(只有后台看得到),**不进 result_message** ——
    // 后者会被 gateway/payout.routes.js 的订单查询接口原样返回给商户,里面带着另一笔单的 id
    // 和锁的内部细节,没有必要交出去。protocolWorker 的 manual 分支已经在守这条纪律,这里跟上。
    await writeTaskLog(db, taskId, 'manual_failure_detail', lockDetail, {
      protocol_account_id: taskRow.protocol_account_id,
      gpo_code: taskRow.gpo_code,
      receiver: taskRow.payout_account_no,
      trigger: 'admin execute-protocol',
    }, 'admin', req.admin?.id || null).catch(err => console.error(`[execute-protocol task#${taskId}] detail log error:`, err.message));
    result = { status: 'manual', message: '收款人正被另一笔出款占用,已转人工;等对方完成后再点一次即可' };
  }

  try {
    await taskTransition({
      taskId,
      to:        result.status,
      from:      'running',
      message:   result.message,
      actorType: 'admin',
      actorId:   req.admin?.id || null,
    });
  } catch (err) {
    // 原来这里是 .catch(console.error):状态机拒绝了,接口照样 res.ok —— 于是"任务卡在 running"
    // 只留下一行没人看的日志,前端拿到的是一个从未真正发生的状态。转移失败必须让这次请求失败。
    if (err instanceof TransitionError) return res.fail(err.message, 400);
    return res.fail(err.message, 500);
  }

  // detail 只在这条响应里给点按钮的管理员,不落到任何商户可见的字段上
  res.ok({ id: taskId, status: result.status, message: result.message, ...(lockDetail ? { detail: lockDetail } : {}) });
});

// ── Beidou 代付 execution (admin-triggered) ───────────────────────────────────
// POST /api/admin/tasks/:id/execute-beidou
// body: { credential_id }  — ID of the active Beidou gateway_provider_credentials row

router.post('/:id/execute-beidou', async (req, res) => {
  const taskId = Number(req.params.id);
  const { credential_id } = req.body || {};
  if (!credential_id) return res.fail('credential_id is required');

  // Load + decrypt credential
  const [[credRow]] = await db.execute(
    `SELECT c.credentials_enc, c.enc_iv, c.enc_tag, c.external_id
     FROM gateway_provider_credentials c
     JOIN gateway_payment_providers p ON p.id = c.provider_id
     WHERE c.id = ?
       AND p.code = 'beidou'
       AND c.status = 'active'
     LIMIT 1`,
    [credential_id]
  );
  if (!credRow) return res.fail('Active Beidou credential not found', 404);
  const creds = vault.decrypt(credRow.credentials_enc, credRow.enc_iv, credRow.enc_tag);

  // Lock + validate task
  const conn = await db.getConnection();
  let taskRow;
  try {
    await conn.beginTransaction();
    const [[row]] = await conn.execute(
      `SELECT id, task_no, status, amount, payout_account_no, payout_account_name,
              payout_channel, provider_code, provider_order_id
       FROM gateway_payout_tasks WHERE id=? LIMIT 1 FOR UPDATE`,
      [taskId]
    );
    if (!row) { await conn.rollback(); return res.fail('Task not found', 404); }
    if (!['pending', 'manual'].includes(row.status)) {
      await conn.rollback();
      return res.fail(`Task status is "${row.status}", must be pending or manual`);
    }
    taskRow = row;
    await conn.execute(
      `UPDATE gateway_payout_tasks
       SET status='running', provider_code='beidou', claimed_at=NOW(), lock_version=lock_version+1, updated_at=NOW()
       WHERE id=?`,
      [taskId]
    );
    await writeTaskLog(conn, taskId, 'claimed', 'Beidou payout triggered by admin',
      null, 'admin', req.admin?.id || null);
    await conn.commit();
  } catch (e) {
    try { await conn.rollback(); } catch (_) {}
    return res.fail(e.message, 500);
  } finally {
    conn.release();
  }

  // Dispatch payout to Beidou
  let result;
  try {
    const channel = taskRow.payout_channel || 'gcash';
    const payTypeMap = { gcash: '1', maya: '2', mayabus: '10' };
    const bnkCodeMap = { gcash: 'gcash', maya: 'paymaya', mayabus: 'paymayabus' };
    const payType = payTypeMap[channel.toLowerCase()] || '1';
    const bnkCode = bnkCodeMap[channel.toLowerCase()] || 'gcash';

    const resp = await beidou.createPayout(creds, {
      merchantOrderId: taskRow.task_no,
      amount:          Number(taskRow.amount),
      account:         taskRow.payout_account_no,
      name:            taskRow.payout_account_name || taskRow.payout_account_no,
      payType,
      bnkCode,
    });

    const orderId = resp?.data || null;
    if (orderId) {
      await db.execute(
        `UPDATE gateway_payout_tasks SET provider_order_id=?, updated_at=NOW() WHERE id=?`,
        [String(orderId), taskId]
      );
    }
    result = { status: 'running', message: `Submitted to Beidou${orderId ? ` orderId=${orderId}` : ''}` };
  } catch (err) {
    result = { status: 'manual', message: 'Beidou error: ' + err.message };
  }

  if (result.status !== 'running') {
    await taskTransition({
      taskId,
      to:        result.status,
      from:      'running',
      message:   result.message,
      actorType: 'admin',
      actorId:   req.admin?.id || null,
    }).catch(e => console.error(`[execute-beidou task#${taskId}] transition error:`, e.message));
  }

  res.ok({ id: taskId, status: result.status, message: result.message });
});

// ── Galaxy 代付 execution (admin-triggered) ───────────────────────────────────
// POST /api/admin/tasks/:id/execute-galaxy
// body: { credential_id }

router.post('/:id/execute-galaxy', async (req, res) => {
  const taskId = Number(req.params.id);
  const { credential_id } = req.body || {};
  if (!credential_id) return res.fail('credential_id is required');

  const [[credRow]] = await db.execute(
    `SELECT c.credentials_enc, c.enc_iv, c.enc_tag, c.external_id
     FROM gateway_provider_credentials c
     JOIN gateway_payment_providers p ON p.id = c.provider_id
     WHERE c.id = ?
       AND p.code = 'galaxy'
       AND c.status = 'active'
     LIMIT 1`,
    [credential_id]
  );
  if (!credRow) return res.fail('Active Galaxy credential not found', 404);
  const creds = vault.decrypt(credRow.credentials_enc, credRow.enc_iv, credRow.enc_tag);

  const conn = await db.getConnection();
  let taskRow;
  try {
    await conn.beginTransaction();
    const [[row]] = await conn.execute(
      `SELECT id, task_no, status, amount, payout_account_no, payout_account_name, payout_channel
       FROM gateway_payout_tasks WHERE id=? LIMIT 1 FOR UPDATE`,
      [taskId]
    );
    if (!row) { await conn.rollback(); return res.fail('Task not found', 404); }
    if (!['pending', 'manual'].includes(row.status)) {
      await conn.rollback();
      return res.fail(`Task status is "${row.status}", must be pending or manual`);
    }
    taskRow = row;
    await conn.execute(
      `UPDATE gateway_payout_tasks
       SET status='running', provider_code='galaxy', claimed_at=NOW(), lock_version=lock_version+1, updated_at=NOW()
       WHERE id=?`,
      [taskId]
    );
    await writeTaskLog(conn, taskId, 'claimed', 'Galaxy payout triggered by admin',
      null, 'admin', req.admin?.id || null);
    await conn.commit();
  } catch (e) {
    try { await conn.rollback(); } catch (_) {}
    return res.fail(e.message, 500);
  } finally {
    conn.release();
  }

  let result;
  try {
    const channel = taskRow.payout_channel || 'gcash';
    const bankMap = { gcash: 'gcash', maya: 'PMP', mayabus: 'PMP' };
    const bank = bankMap[channel.toLowerCase()] || channel;

    await galaxy.createPayout(creds, {
      orderId:  taskRow.task_no,
      amount:   Number(taskRow.amount),
      account:  taskRow.payout_account_no,
      name:     taskRow.payout_account_name || taskRow.payout_account_no,
      bank,
    });

    await db.execute(
      `UPDATE gateway_payout_tasks SET provider_order_id=?, updated_at=NOW() WHERE id=?`,
      [taskRow.task_no, taskId]
    );
    result = { status: 'running', message: `Submitted to Galaxy` };
  } catch (err) {
    result = { status: 'manual', message: 'Galaxy error: ' + err.message };
  }

  if (result.status !== 'running') {
    await taskTransition({
      taskId,
      to:        result.status,
      from:      'running',
      message:   result.message,
      actorType: 'admin',
      actorId:   req.admin?.id || null,
    }).catch(e => console.error(`[execute-galaxy task#${taskId}] transition error:`, e.message));
  }

  res.ok({ id: taskId, status: result.status, message: result.message });
});

// ── PGPay 代付 execution (admin-triggered) ───────────────────────────────────
// POST /api/admin/tasks/:id/execute-pgpay
// body: { credential_id }

router.post('/:id/execute-pgpay', async (req, res) => {
  const taskId = Number(req.params.id);
  const { credential_id } = req.body || {};
  if (!credential_id) return res.fail('credential_id is required');

  const [[credRow]] = await db.execute(
    `SELECT c.credentials_enc, c.enc_iv, c.enc_tag, c.external_id
     FROM gateway_provider_credentials c
     JOIN gateway_payment_providers p ON p.id = c.provider_id
     WHERE c.id = ?
       AND p.code = 'pgpay'
       AND c.status = 'active'
     LIMIT 1`,
    [credential_id]
  );
  if (!credRow) return res.fail('Active PGPay credential not found', 404);
  const creds = vault.decrypt(credRow.credentials_enc, credRow.enc_iv, credRow.enc_tag);

  const conn = await db.getConnection();
  let taskRow;
  try {
    await conn.beginTransaction();
    const [[row]] = await conn.execute(
      `SELECT id, task_no, status, amount, payout_account_no, payout_account_name,
              payout_bank_name, payout_channel, remark
       FROM gateway_payout_tasks WHERE id=? LIMIT 1 FOR UPDATE`,
      [taskId]
    );
    if (!row) { await conn.rollback(); return res.fail('Task not found', 404); }
    if (!['pending', 'manual'].includes(row.status)) {
      await conn.rollback();
      return res.fail(`Task status is "${row.status}", must be pending or manual`);
    }
    taskRow = row;
    await conn.execute(
      `UPDATE gateway_payout_tasks
       SET status='running', provider_code='pgpay', claimed_at=NOW(), lock_version=lock_version+1, updated_at=NOW()
       WHERE id=?`,
      [taskId]
    );
    await writeTaskLog(conn, taskId, 'claimed', 'PGPay payout triggered by admin',
      null, 'admin', req.admin?.id || null);
    await conn.commit();
  } catch (e) {
    try { await conn.rollback(); } catch (_) {}
    return res.fail(e.message, 500);
  } finally {
    conn.release();
  }

  let result;
  try {
    const channel = String(taskRow.payout_channel || 'gcash').toLowerCase();
    const methodMap = {
      gcash: 'GCASH',
      maya: 'MAYA',
      mayabus: 'MAYA',
    };
    const paymentMethod = methodMap[channel] || channel.toUpperCase();

    const resp = await pgpay.createPayout(creds, {
      merchantOrderNo:      taskRow.task_no,
      amount:               Number(taskRow.amount),
      currency:             creds.currency || 'PHP',
      countryCode:          creds.countryCode || 'PH',
      paymentMethod,
      callbackUrl:          creds.payoutCallbackUrl,
      remark:               taskRow.remark || undefined,
      beneficiaryName:      taskRow.payout_account_name || taskRow.payout_account_no,
      beneficiaryAccount:   taskRow.payout_account_no,
      beneficiaryBank:      taskRow.payout_bank_name || paymentMethod,
      beneficiaryBankCode:  taskRow.payout_bank_name || paymentMethod,
    });

    const providerOrderNo = resp?.platformOrderNo || resp?.providerOrderNo || null;
    if (providerOrderNo) {
      await db.execute(
        `UPDATE gateway_payout_tasks SET provider_order_id=?, updated_at=NOW() WHERE id=?`,
        [String(providerOrderNo), taskId]
      );
    }
    result = { status: 'running', message: `Submitted to PGPay${providerOrderNo ? ` platformOrderNo=${providerOrderNo}` : ''}` };
  } catch (err) {
    result = { status: 'manual', message: 'PGPay error: ' + err.message };
  }

  if (result.status !== 'running') {
    await taskTransition({
      taskId,
      to:        result.status,
      from:      'running',
      message:   result.message,
      actorType: 'admin',
      actorId:   req.admin?.id || null,
    }).catch(e => console.error(`[execute-pgpay task#${taskId}] transition error:`, e.message));
  }

  res.ok({ id: taskId, status: result.status, message: result.message });
});

// ── Retry payout callback ─────────────────────────────────────────────────────
// POST /api/admin/tasks/:id/retry-callback

router.post('/:id/retry-callback', async (req, res) => {
  const taskId = Number(req.params.id);
  try {
    const [[task]] = await db.execute(
      `SELECT * FROM gateway_payout_tasks WHERE id=? LIMIT 1`, [taskId]
    );
    if (!task) return res.fail('Task not found', 404);
    if (!task.notify_url) return res.fail('Task has no notify_url');
    if (!['success', 'failed', 'cancelled'].includes(task.status)) {
      return res.fail(`Cannot retry callback for task in status "${task.status}" — must be terminal`);
    }
    await sendPayoutCallback(task);
    res.ok({ id: taskId, message: 'Callback fired' });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

module.exports = router;
