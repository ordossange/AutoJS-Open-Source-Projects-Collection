'use strict';

/**
 * Merchant Payout Gateway API
 *
 * POST /api/v1/payout/create  — create a payout task
 * POST /api/v1/payout/query   — query payout task status
 */

const router = require('express').Router();
const db = require('../../config/db');
const { verifySign, checkTimestamp, checkAndInsertNonce } = require('../../utils/hmac');
const { resolveReceiverAccount } = require('../../services/receiverRegionService');
const { writeTaskLog } = require('../../services/taskLogService');
const { routeAndDispatch } = require('../../services/routingEngine.service');
const { payoutFreeze } = require('../../services/ledger.service');
const { validateNotifyUrl } = require('../../utils/urlSafety');
const { isRetriableLockError } = require('../../utils/dbRetry');

const LIVE_PAYOUT_MAX_ATTEMPTS = 3;
const RETRY_BUSY_MESSAGE = '系统繁忙，请稍后重试';
const BUSINESS_ERROR_CODES = new Set([
  'INSUFFICIENT_BALANCE',
]);

function getClientIp(req) {
  return String(req.headers['x-forwarded-for'] || req.headers['x-real-ip'] || req.ip || '')
    .split(',')[0]
    .trim();
}

function isIpAllowed(ip, whitelist) {
  if (!whitelist || !whitelist.trim()) return true;
  const allowed = whitelist.split(/[,\n]+/).map(s => s.trim()).filter(Boolean);
  return allowed.includes(ip);
}

function dispatchPayoutInBackground(payload) {
  setImmediate(() => {
    routeAndDispatch(db, payload).catch(async (err) => {
      const message = err?.message || String(err);
      console.error(`[payout/create] async dispatch failed for ${payload.taskNo}: ${message}`);
      await writeTaskLog(
        db,
        payload.taskId,
        'dispatch_error',
        message,
        { error: message },
        'system',
        null
      ).catch(() => {});
    });
  });
}

async function logApi(merchantId, path, method, reqBody, resStatus, resBody, ip) {
  try {
    await db.query(
      'INSERT INTO gateway_api_logs (merchant_id,path,method,request_body,response_status,response_body,ip) VALUES (?,?,?,?,?,?,?)',
      [merchantId, path, method, JSON.stringify(reqBody), resStatus, JSON.stringify(resBody), ip]
    );
  } catch {}
}

function genTaskNo() {
  return `GPW${Date.now()}${Math.floor(Math.random() * 1000).toString().padStart(3, '0')}`;
}

function isBusinessError(err) {
  return BUSINESS_ERROR_CODES.has(err?.code);
}

// 同一商户的 merchant_order_no 是幂等键(uk_merchant_order)。上游没收到首次响应就重试时会撞这个唯一键;
// 这种情况不是错误——订单已经真实存在——必须返回 200 + 原单信息,上游才会把它当作"已受理"停止重试。
// 回 4xx/5xx 都会让上游把订单判失败(2026-09-05 PGPay 因此把 3 笔已建单判 rejected,两边账目分叉)。
function isDuplicateMerchantOrder(err) {
  return err?.code === 'ER_DUP_ENTRY' && /uk_merchant_order/.test(String(err.sqlMessage || err.message || ''));
}

async function findExistingTask(merchantId, merchantOrderNo) {
  const [[t]] = await db.execute(
    `SELECT task_no, merchant_order_no, status, amount, fee, currency, environment, hold_until
       FROM gateway_payout_tasks WHERE merchant_id=? AND merchant_order_no=? LIMIT 1`,
    [merchantId, merchantOrderNo]
  );
  return t || null;
}

// 幂等命中:返回与首次创建成功时结构一致的 200 响应(多一个 duplicated:true 供上游区分,忽略它也不影响受理)。
// 返回 false 表示没查到原单(理论上不会发生),交给调用方按原逻辑处理。
async function respondExistingTask(req, res, merchant, merchantOrderNo, path, ip) {
  const t = await findExistingTask(merchant.id, merchantOrderNo);
  if (!t) return false;
  const body = {
    ok: true,
    duplicated: true,
    data: {
      task_no:           t.task_no,
      merchant_order_no: t.merchant_order_no,
      status:            t.status,
      amount:            Number(t.amount),
      fee:               Number(t.fee || 0),
      currency:          t.currency,
      environment:       t.environment || 'live',
      held:              !!t.hold_until,
    },
  };
  await logApi(merchant.id, path, 'POST', req.body, 200, body, ip);
  res.status(200).json(body);
  return true;
}

function sleep(ms) {
  return new Promise((resolve) => setTimeout(resolve, ms));
}

function retryDelayMs() {
  return 50 + Math.floor(Math.random() * 101);
}

async function createLivePayoutTaskOnce({
  merchant,
  merchant_order_no,
  payout_account_no,
  payout_account_name,
  payout_bank_name,
  payment_method,
  amountNum,
  effectiveNotifyUrl,
  feeNum,
  feeRuleId,
  totalDeduct,
  remark,
}) {
  const conn = await db.getConnection();
  try {
    await conn.beginTransaction();

    const accountNo = String(payout_account_no).trim();
    const resolved = await resolveReceiverAccount(conn, accountNo, amountNum);

    // task_no and insertId are generated inside this transaction. If MySQL
    // aborts the transaction for a deadlock, this row is rolled back with the
    // balance freeze and the next retry starts from a clean transaction.
    const taskNo = genTaskNo();
    const [ins] = await conn.execute(
      `INSERT INTO gateway_payout_tasks
         (task_no, merchant_id, merchant_order_no, notify_url,
          payout_account_name, payout_account_no, payout_bank_name, payment_method,
          receiver_region, preferred_gpo_code, protocol_account_id, hold_reason, hold_until,
          amount, currency, fee, fee_rule_id, status, priority, remark, created_at, updated_at)
       VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,'pending',100,?,NOW(),NOW())`,
      [
        taskNo,
        merchant.id,
        merchant_order_no,
        effectiveNotifyUrl,
        payout_account_name || null,
        accountNo,
        payout_bank_name || null,
        payment_method || 'GCASH',
        resolved.region || null,
        resolved.gpo_code || null,
        resolved.account_id || null,
        resolved.hold_reason || null,
        resolved.hold_until || null,
        amountNum,
        merchant.currency,
        feeNum,
        feeRuleId,
        remark || null,
      ]
    );
    const taskId = ins.insertId;

    await payoutFreeze(conn, {
      merchantId: merchant.id,
      currency: merchant.currency,
      totalDeduct,
      refId: taskId,
      refNo: taskNo,
      remark: `冻结出款 ${accountNo} (${amountNum})`,
    });

    await writeTaskLog(conn, taskId, 'created', 'Task created via merchant API', null, 'merchant', merchant.id);
    await conn.commit();

    return { taskId, taskNo, resolved, accountNo };
  } catch (err) {
    try { await conn.rollback(); } catch (_) {}
    throw err;
  } finally {
    conn.release();
  }
}

// ── POST /api/v1/payout/create ────────────────────────────────────────────────

router.post('/create', async (req, res) => {
  const {
    api_key, sign, nonce,
    merchant_order_no,
    payout_account_no, payout_account_name, payout_bank_name,
    payment_method,
    amount, notify_url, remark,
  } = req.body || {};
  const ip = getClientIp(req);
  const path = '/v1/payout/create';

  if (!api_key || !sign || !merchant_order_no || !payout_account_no || !amount) {
    const body = { ok: false, message: 'Missing required fields: api_key, sign, merchant_order_no, payout_account_no, amount' };
    await logApi(null, path, 'POST', req.body, 400, body, ip);
    return res.status(400).json(body);
  }

  const tsErr = checkTimestamp(req.body?.timestamp);
  if (tsErr) {
    const body = { ok: false, message: tsErr };
    await logApi(null, path, 'POST', req.body, 400, body, ip);
    return res.status(400).json(body);
  }

  const amountNum = Number(amount);
  if (!Number.isFinite(amountNum) || amountNum <= 0) {
    const body = { ok: false, message: 'amount must be a positive number' };
    await logApi(null, path, 'POST', req.body, 400, body, ip);
    return res.status(400).json(body);
  }

  if (notify_url) {
    const urlErr = validateNotifyUrl(notify_url);
    if (urlErr) {
      const body = { ok: false, message: urlErr };
      await logApi(null, path, 'POST', req.body, 400, body, ip);
      return res.status(400).json(body);
    }
  }

  // 取连接必须在 try 里面:Express 4 不接管 async handler 的 rejection,
  // 放在外面的话库一不可用,这一句的 ECONNREFUSED 就是一个没人接的 rejection —— 进程直接被打死。
  // 实测(2026-09-06):库停掉后**一个**请求就够,而且商户拿到的是连接被断,不是任何状态码。
  let conn;
  try {
    conn = await db.getConnection();
  } catch (err) {
    console.error('[payout/create] cannot get a database connection:', err.code || err.message);
    const body = { ok: false, code: 'db_unavailable', message: 'Service temporarily unavailable, please retry' };
    await logApi(null, path, 'POST', req.body, 503, body, ip).catch(() => {});
    return res.status(503).json(body);
  }

  let merchant = null;   // 提到 try 外:外层 catch 处理沙盒路径的重复单号时需要它
  try {
    // 1. Authenticate merchant
    [[merchant]] = await conn.execute(
      `SELECT id, api_secret, status, currency, environment,
              ip_whitelist, payout_enabled, payout_notify_url, notify_url
       FROM gateway_merchants WHERE api_key=? LIMIT 1`,
      [api_key]
    );
    if (!merchant || merchant.status !== 'active') {
      const body = { ok: false, message: 'Invalid api_key or merchant disabled' };
      await logApi(null, path, 'POST', req.body, 401, body, ip);
      return res.status(401).json(body);
    }
    if (!isIpAllowed(ip, merchant.ip_whitelist)) {
      const body = { ok: false, message: 'IP not in whitelist' };
      await logApi(merchant.id, path, 'POST', req.body, 403, body, ip);
      return res.status(403).json(body);
    }
    if (!verifySign(req.body, merchant.api_secret)) {
      const body = { ok: false, message: 'Invalid signature' };
      await logApi(merchant.id, path, 'POST', req.body, 401, body, ip);
      return res.status(401).json(body);
    }

    // Nonce check AFTER signature verify
    const nonceErr = await checkAndInsertNonce(db, nonce, merchant.id).catch(() => null);
    if (nonceErr) {
      const body = { ok: false, message: nonceErr };
      await logApi(merchant.id, path, 'POST', req.body, 400, body, ip);
      return res.status(400).json(body);
    }

    if (!merchant.payout_enabled) {
      const body = { ok: false, message: 'Payout service not enabled for this merchant' };
      await logApi(merchant.id, path, 'POST', req.body, 403, body, ip);
      return res.status(403).json(body);
    }

    const effectiveNotifyUrl = notify_url || merchant.payout_notify_url || merchant.notify_url || null;
    if (effectiveNotifyUrl) {
      const urlErr = validateNotifyUrl(effectiveNotifyUrl);
      if (urlErr) return res.status(400).json({ ok: false, message: urlErr });
    }

    // GPO payout rule: merchant balance movement is exactly the payout amount.
    // Upstream GPO may charge its own convenience fee, but this gateway ignores
    // platform payout fees for GPO tasks.
    const feeNum = 0;
    const feeRuleId = null;
    const totalDeduct = amountNum;

    const environment = merchant.environment === 'sandbox' ? 'sandbox' : 'live';

    // ── 沙盒:同一接口/同一签名,只建测试单 —— 不冻结余额、不解析收款人、不路由、
    //    不发 GPO。终态由 sandboxAutoComplete job 自动模拟(N秒成功;.01结尾金额失败),
    //    或后台「模拟成功/失败」提前触发,并照常发商户回调。(做法对齐 PGPAY 沙盒)
    if (environment === 'sandbox') {
      const taskNo = genTaskNo();
      const [ins] = await conn.execute(
        `INSERT INTO gateway_payout_tasks
           (task_no, merchant_id, merchant_order_no, environment, notify_url,
            payout_account_name, payout_account_no, payout_bank_name, payment_method,
            amount, currency, fee, status, priority, remark, result_message, created_at, updated_at)
         VALUES (?,?,?,'sandbox',?,?,?,?,?,?,?,?,'running',100,?,?,NOW(),NOW())`,
        [taskNo, merchant.id, merchant_order_no, effectiveNotifyUrl,
         payout_account_name || null, String(payout_account_no).trim(), payout_bank_name || null,
         payment_method || 'GCASH', amountNum, merchant.currency, feeNum,
         remark || null, 'Sandbox payout — will auto-complete, or simulate from admin']
      );
      await writeTaskLog(conn, ins.insertId, 'created', 'Sandbox task created via merchant API (no real payout)', { sandbox: true }, 'merchant', merchant.id);
      const body = {
        ok: true,
        data: {
          task_no: taskNo,
          merchant_order_no,
          status: 'running',
          amount: amountNum,
          fee: feeNum,
          currency: merchant.currency,
          environment: 'sandbox',
        },
      };
      await logApi(merchant.id, path, 'POST', req.body, 200, body, ip);
      return res.json(body);
    }

    let created;
    let lastLockErr = null;
    for (let attempt = 1; attempt <= LIVE_PAYOUT_MAX_ATTEMPTS; attempt += 1) {
      try {
        created = await createLivePayoutTaskOnce({
          merchant,
          merchant_order_no,
          payout_account_no,
          payout_account_name,
          payout_bank_name,
          payment_method,
          amountNum,
          effectiveNotifyUrl,
          feeNum,
          feeRuleId,
          totalDeduct,
          remark,
        });
        break;
      } catch (err) {
        // 重复单号既不是业务错误也不是可重试的锁错误,不先拦会掉进下面的 500 兜底(PR #8 引入的回归)。
        if (isDuplicateMerchantOrder(err)) {
          if (await respondExistingTask(req, res, merchant, merchant_order_no, path, ip)) return;
        }

        if (isBusinessError(err)) {
          const body = { ok: false, message: err.message };
          await logApi(merchant.id, path, 'POST', req.body, 400, body, ip);
          return res.status(400).json(body);
        }

        // 库不可用要和"内部错误"分开报:上游(PGPay)拿到 503 + 明确 code 才能立刻重试或转其他通道,
        // 而 500「Internal server error」它只能当成"这笔可能已经进去了"而不敢重发。
        // 2026-09-06 那天更糟 —— 请求在池里无限排队,上游拿到的是 15 秒超时,连状态码都没有。
        if (db.isDbUnavailable(err)) {
          console.error(`[payout/create] database unavailable for merchant ${merchant.id}:`, err.code || err.message);
          const body = { ok: false, code: 'db_unavailable', message: 'Service temporarily unavailable, please retry' };
          await logApi(merchant.id, path, 'POST', req.body, 503, body, ip).catch(() => {});
          return res.status(503).json(body);
        }

        if (!isRetriableLockError(err)) {
          console.error(`[payout/create] failed for merchant ${merchant.id}:`, err);
          const body = { ok: false, message: 'Internal server error' };
          await logApi(merchant.id, path, 'POST', req.body, 500, body, ip);
          return res.status(500).json(body);
        }

        lastLockErr = err;
        const retryNo = attempt;
        const retriesLeft = LIVE_PAYOUT_MAX_ATTEMPTS - attempt;
        console.warn(`[payout/create] lock conflict for merchant ${merchant.id}, order ${merchant_order_no}, retry ${retryNo}/${LIVE_PAYOUT_MAX_ATTEMPTS - 1}`);
        await logApi(
          merchant.id,
          path,
          'POST',
          req.body,
          retriesLeft > 0 ? 0 : 503,
          { ok: false, message: RETRY_BUSY_MESSAGE, retrying: retriesLeft > 0, retry_attempt: retryNo },
          ip
        );
        if (retriesLeft <= 0) break;
        await sleep(retryDelayMs());
      }
    }

    if (!created) {
      console.error(`[payout/create] lock retries exhausted for merchant ${merchant.id}, order ${merchant_order_no}:`, lastLockErr);
      const body = { ok: false, message: RETRY_BUSY_MESSAGE };
      return res.status(503).json(body);
    }

    const { taskId, taskNo, resolved, accountNo } = created;

    // 6. Route and dispatch after response so upstream callers are not blocked by
    // provider/GPO latency. The task status can be polled via the query endpoint.
    const taskStatus = 'pending';
    if (!resolved.hold_until) {
      dispatchPayoutInBackground({
        taskId,
        taskNo,
        merchantId:        merchant.id,
        currency:          merchant.currency,
        amount:            amountNum,
        paymentMethod:     payment_method || 'GCASH',
        payoutAccountNo:   accountNo,
        payoutAccountName: payout_account_name || null,
        remark:            remark || null,
      });
    }

    const body = {
      ok: true,
      data: {
        task_no:           taskNo,
        merchant_order_no,
        status:            taskStatus,
        amount:            amountNum,
        fee:               feeNum,
        currency:          merchant.currency,
        environment:       'live',
        held:              !!resolved.hold_until,
      },
    };
    await logApi(merchant.id, path, 'POST', req.body, 200, body, ip);
    res.json(body);
  } catch (e) {
    try { await conn.rollback(); } catch (_) {}
    if (e.code === 'ER_DUP_ENTRY') {
      // 沙盒路径的 INSERT 在这个 try 里,重复单号会到这里:同样按幂等返回原单(200)
      if (isDuplicateMerchantOrder(e) && merchant) {
        try { if (await respondExistingTask(req, res, merchant, merchant_order_no, path, ip)) return; } catch (_) {}
      }
      const body = { ok: false, message: 'Duplicate merchant_order_no' };
      await logApi(merchant?.id || null, path, 'POST', req.body, 400, body, ip);
      return res.status(400).json(body);
    }
    console.error('[payout/create] unexpected error:', e);
    const body = { ok: false, message: 'Internal server error' };
    await logApi(null, path, 'POST', req.body, 500, body, ip);
    res.status(500).json(body);
  } finally {
    conn.release();
  }
});

// ── POST /api/v1/payout/query ─────────────────────────────────────────────────

router.post('/query', async (req, res) => {
  const { api_key, sign, task_no, merchant_order_no } = req.body || {};
  const ip = getClientIp(req);
  const path = '/v1/payout/query';

  if (!api_key || !sign || (!task_no && !merchant_order_no)) {
    const body = { ok: false, message: 'Missing required fields: api_key, sign, and task_no or merchant_order_no' };
    await logApi(null, path, 'POST', req.body, 400, body, ip);
    return res.status(400).json(body);
  }

  const tsErr = checkTimestamp(req.body?.timestamp);
  if (tsErr) {
    const body = { ok: false, message: tsErr };
    await logApi(null, path, 'POST', req.body, 400, body, ip);
    return res.status(400).json(body);
  }

  try {
    const [[merchant]] = await db.execute(
      'SELECT id, api_secret, status FROM gateway_merchants WHERE api_key=? LIMIT 1',
      [api_key]
    );
    if (!merchant || merchant.status !== 'active') {
      const body = { ok: false, message: 'Invalid api_key or merchant disabled' };
      await logApi(null, path, 'POST', req.body, 401, body, ip);
      return res.status(401).json(body);
    }
    if (!verifySign(req.body, merchant.api_secret)) {
      const body = { ok: false, message: 'Invalid signature' };
      await logApi(merchant.id, path, 'POST', req.body, 401, body, ip);
      return res.status(401).json(body);
    }

    const col = task_no ? 'task_no' : 'merchant_order_no';
    const val = task_no || merchant_order_no;
    const [[task]] = await db.execute(
      `SELECT task_no, merchant_order_no, environment, status, amount, fee, payout_account_no,
              result_message, finished_at, created_at
       FROM gateway_payout_tasks
       WHERE merchant_id=? AND ${col}=? LIMIT 1`,
      [merchant.id, val]
    );
    if (!task) {
      const body = { ok: false, message: 'Task not found' };
      await logApi(merchant.id, path, 'POST', req.body, 404, body, ip);
      return res.status(404).json(body);
    }
    const body = {
      ok: true,
      data: {
        task_no:           task.task_no,
        merchant_order_no: task.merchant_order_no,
        environment:       task.environment || 'live',
        status:            task.status,
        amount:            Number(task.amount),
        fee:               Number(task.fee),
        payout_account_no: task.payout_account_no,
        result_message:    task.result_message || '',
        finished_at:       task.finished_at,
        created_at:        task.created_at,
      },
    };
    await logApi(merchant.id, path, 'POST', req.body, 200, body, ip);
    res.json(body);
  } catch (e) {
    const body = { ok: false, message: e.message };
    await logApi(null, path, 'POST', req.body, 500, body, ip);
    res.status(500).json(body);
  }
});

module.exports = router;
