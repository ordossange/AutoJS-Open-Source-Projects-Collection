'use strict';

/**
 * Gateway Test Tool API
 *
 * Provides admin-only endpoints for:
 *   1. Routing simulation  — which rules/provider would be selected
 *   2. Channel ping        — verify provider credentials via balance query
 *   3. Deposit test        — create a real deposit via routing engine and get pay_url
 *   4. Payout test         — dispatch a real payout through the routing engine
 *
 * All operations are clearly marked test=true in responses.
 * Payout test creates a real gateway_payout_tasks row (easy to identify
 * by task_no prefix "TEST").
 */

const router    = require('express').Router();
const pool      = require('../../config/db');
const adminAuth = require('../../middleware/adminAuth');
const requirePermission = require('../../middleware/requirePermission');
const vault     = require('../../services/gateway/credentialVault.service');
const { selectRules, routeAndDispatch } = require('../../services/routingEngine.service');
const { resolveReceiverAccount, upsertReceiverAccount } = require('../../services/receiverRegionService');
const { dispatchDeposit } = require('../../services/depositDispatch.service');
const pgpay  = require('../../providers/payment/pgpay.provider');
const beidou = require('../../providers/payment/beidou.provider');
const galaxy = require('../../providers/payment/galaxy.provider');
const ezpay  = require('../../providers/payment/ezpay.provider');

router.use(adminAuth);

// ── Helpers ───────────────────────────────────────────────────────────────────

async function loadCreds(providerId, merchantId) {
  const [[row]] = await pool.execute(
    `SELECT c.credentials_enc, c.enc_iv, c.enc_tag
     FROM gateway_provider_credentials c
     WHERE c.provider_id = ?
       AND c.status = 'active'
       AND (c.merchant_id = ? OR c.merchant_id IS NULL)
     ORDER BY c.merchant_id IS NULL ASC
     LIMIT 1`,
    [providerId, merchantId || 0]
  );
  if (!row) return null;
  return vault.decrypt(row.credentials_enc, row.enc_iv, row.enc_tag);
}

// ── 1. Routing simulation ─────────────────────────────────────────────────────

// POST /api/admin/gateway/test/route
router.post('/route', async (req, res) => {
  const { merchant_id, channel_type = 'payout', amount, currency = 'PHP', payment_method } = req.body;
  if (!amount) return res.fail('amount is required');

  const rules = await selectRules(pool, {
    merchantId: merchant_id ? Number(merchant_id) : null,
    amount: Number(amount),
    currency,
    paymentMethod: payment_method || null,
    channelType: channel_type === 'deposit' ? 'deposit' : 'payout',
  });

  res.ok({
    test: true,
    input: { merchant_id: merchant_id || null, channel_type, amount: Number(amount), currency, payment_method: payment_method || null },
    matched_rules: rules,
    would_select: rules[0] || null,
    note: rules.length
      ? `${rules.length} rule(s) matched. Top priority: ${rules[0].provider_code} (${rules[0].rule_name})`
      : 'No enabled routing rules matched — task would stay pending',
  });
});

// ── 2. Channel ping ───────────────────────────────────────────────────────────

// POST /api/admin/gateway/test/ping
// body: { provider_id, merchant_id? }
router.post('/ping', async (req, res) => {
  const { provider_id, merchant_id } = req.body;
  if (!provider_id) return res.fail('provider_id is required');

  const [[prov]] = await pool.execute(
    'SELECT id, code, name FROM gateway_payment_providers WHERE id=? LIMIT 1',
    [provider_id]
  );
  if (!prov) return res.fail('Provider not found', 404);
  if (prov.code === 'gpo') {
    // GPO 是虚拟渠道,无外部余额接口;用「所有启用协议账号的总可用余额」作为渠道余额。
    // 可用 = max(实际余额 - 最低余额, 0),与协议账号页口径一致。
    const [[agg]] = await pool.execute(
      `SELECT COALESCE(SUM(GREATEST(COALESCE(last_real_balance,0) - COALESCE(min_balance,0), 0)),0) AS total
         FROM gpo_protocol_accounts WHERE status='active'`
    );
    return res.ok({ test: true, provider: 'gpo', provider_name: prov.name, credentials_ok: true,
      balance: { balance: Number(agg.total || 0).toFixed(2), currency: 'PHP' } });
  }

  const creds = await loadCreds(provider_id, merchant_id);
  if (!creds) return res.fail(`No active credential found for provider ${prov.name}`);

  let result;
  const t0 = Date.now();
  if (prov.code === 'pgpay') {
    result = await pgpay.getBalance(creds);
  } else if (prov.code === 'beidou') {
    result = await beidou.getBalance(creds);
  } else if (prov.code === 'galaxy') {
    result = await galaxy.getBalance(creds);
  } else if (prov.code === 'ezpay') {
    result = await ezpay.getBalance(creds, creds.countryCode || 'PH');
  } else {
    return res.fail(`Provider ${prov.code} ping not yet implemented`);
  }

  res.ok({
    test: true,
    provider: prov.code,
    provider_name: prov.name,
    latency_ms: Date.now() - t0,
    credentials_ok: true,
    balance: result,
  });
});

// ── 3. Deposit test ───────────────────────────────────────────────────────────

// POST /api/admin/gateway/test/deposit
// body: { merchant_id, amount, payment_method?, merchant_order_no? }
router.post('/deposit', async (req, res) => {
  const { merchant_id, amount, payment_method = 'GCASH', merchant_order_no, provider_code } = req.body;
  if (!merchant_id) return res.fail('merchant_id is required');
  if (!amount)      return res.fail('amount is required');

  try {
    const [[merchant]] = await pool.execute(
      'SELECT id, merchant_name, currency FROM gateway_merchants WHERE id=? LIMIT 1',
      [merchant_id]
    );
    if (!merchant) return res.fail('Merchant not found', 404);

    const amt       = Number(amount);
    const currency  = merchant.currency || 'PHP';
    const orderNo   = merchant_order_no || `TEST${Date.now()}`;
    const expireAt  = new Date(Date.now() + 30 * 60 * 1000);
    const notifyUrlBase = (process.env.BASE_URL || process.env.API_BASE_URL || '').replace(/\/$/, '');

    await pool.execute(
      `INSERT INTO gateway_payment_orders
         (order_no, merchant_id, merchant_order_no, amount, fee_amount, net_amount, currency,
          payment_method, remark, expire_at, status)
       VALUES (?, ?, ?, ?, 0, ?, ?, ?, 'TEST', ?, 'pending')`,
      [orderNo, merchant_id, orderNo, amt, amt, currency, payment_method, expireAt]
    );

    let result;
    try {
      result = await dispatchDeposit(pool, {
        merchantId:    Number(merchant_id),
        orderNo,
        amount:        amt,
        currency,
        paymentMethod: payment_method,
        notifyUrlBase,
        forceProviderCode: provider_code || undefined,   // 测试指定渠道:绕过路由强制走该渠道
      });

      await pool.execute(
        `UPDATE gateway_payment_orders
           SET provider_code=?, provider_order_id=?, pay_url=?, status='processing', updated_at=NOW()
         WHERE order_no=?`,
        [result.providerCode, result.providerOrderId || null, result.payUrl || null, orderNo]
      );
    } catch (dispatchErr) {
      await pool.execute(
        `UPDATE gateway_payment_orders SET status='failed', updated_at=NOW() WHERE order_no=?`,
        [orderNo]
      );
      return res.fail(`Dispatch failed: ${dispatchErr.message}`, 502);
    }

    res.ok({
      test: true,
      provider: result.providerCode,
      order_no: orderNo,
      merchant_order_no: orderNo,
      amount: amt,
      payment_method,
      pay_url: result.payUrl || null,
      provider_order_id: result.providerOrderId || null,
      raw_response: result.raw,
    });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

// ── 4. Payout test ────────────────────────────────────────────────────────────

// POST /api/admin/gateway/test/payout
// body: { merchant_id, amount, payment_method?, account_no?, account_name?, dry_run? }
// dry_run=true  → only show routing result, no real dispatch
// dry_run=false → create a real task (task_no starts with TEST) and dispatch
router.post('/payout', requirePermission('action.gateway_test.run'), async (req, res) => {
  const {
    merchant_id, amount, payment_method = 'GCASH',
    account_no, account_name, remark,
    dry_run = true, provider_code,
  } = req.body;
  if (!merchant_id) return res.fail('merchant_id is required');
  if (!amount)      return res.fail('amount is required');

  const [[merchant]] = await pool.execute(
    'SELECT id, merchant_name, currency FROM gateway_merchants WHERE id=? LIMIT 1',
    [merchant_id]
  );
  if (!merchant) return res.fail('Merchant not found', 404);

  const currency = merchant.currency || 'PHP';
  const amt = Number(amount);

  // Always show routing result. Pass payment_method so the test mirrors
  // production routing (routeAndDispatch passes it too) — otherwise a
  // payment-method-specific rule is wrongly reported as "no match".
  const rules = await selectRules(pool, { merchantId: Number(merchant_id), amount: amt, currency, paymentMethod: payment_method });

  if (dry_run) {
    return res.ok({
      test: true,
      dry_run: true,
      input: { merchant_id, amount: amt, payment_method, currency },
      matched_rules: rules,
      would_select: rules[0] || null,
      note: rules.length
        ? `Would dispatch to: ${rules[0].provider_code} (${rules[0].rule_name})`
        : 'No enabled rules — task would stay pending',
    });
  }

  // Real dispatch: requires account_no
  if (!account_no) return res.fail('account_no is required for real payout test (or set dry_run=true)');

  const taskNo = `TEST${Date.now()}`;
  const conn = await pool.getConnection();
  let taskId;
  try {
    await conn.beginTransaction();
    const accountNo = String(account_no).trim();
    const resolved = await resolveReceiverAccount(conn, accountNo, amt);
    console.log(`[gatewayTest] resolved:`, JSON.stringify(resolved));

    const [ins] = await conn.execute(
      `INSERT INTO gateway_payout_tasks
         (task_no, merchant_id, merchant_order_no, amount, fee, currency,
          payout_account_no, payout_account_name, payment_method,
          receiver_region, preferred_gpo_code, protocol_account_id,
          hold_reason, hold_until,
          remark, status, created_at, updated_at)
       VALUES (?, ?, ?, ?, 0, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, 'pending', NOW(), NOW())`,
      [taskNo, merchant_id, taskNo, amt, currency,
       accountNo, account_name || null, payment_method,
       resolved.region || null, resolved.gpo_code || null, resolved.account_id || null,
       resolved.hold_reason || null, resolved.hold_until || null,
       remark || 'test']
    );
    taskId = ins.insertId;

    if (!resolved.hold_until && resolved.account_id) {
      await upsertReceiverAccount(conn, {
        accountNo,
        accountName: account_name || null,
        region: resolved.region,
        gpoCode: resolved.gpo_code,
        gpoAccountId: resolved.gpo_account_id,
        taskId,
      });
    }
    await conn.commit();
  } catch (e) {
    await conn.rollback();
    throw e;
  } finally {
    conn.release();
  }

  const finalStatus = await routeAndDispatch(pool, {
    taskId, taskNo,
    merchantId: Number(merchant_id),
    currency, amount: amt,
    paymentMethod: payment_method,
    payoutAccountNo: account_no,
    payoutAccountName: account_name || null,
    remark: remark || 'test',
    forceProviderCode: provider_code || undefined,   // 测试指定渠道:绕过路由强制走该渠道
  });

  const [[task]] = await pool.execute(
    'SELECT id, task_no, status, provider_code, provider_order_id FROM gateway_payout_tasks WHERE id=?',
    [taskId]
  );

  res.ok({
    test: true,
    dry_run: false,
    task_id: taskId,
    task_no: taskNo,
    matched_rules: rules,
    dispatched_to: task.provider_code || null,
    final_status: finalStatus,
    provider_order_id: task.provider_order_id || null,
    note: 'Real task created — find it in 代付任务 list by task_no prefix TEST',
  });
});

// ── 5. GPO 代收测试（独立收银台，绕过四方路由/凭证）──────────────────────────
// 直接调 deposit.service 建一笔代收订单并返回 checkout_url，后台一键即可测试
// 新的 GPO 代收链路（协议账号发 Pa Cash Out），无需商户签名。
router.post('/gpo-deposit', async (req, res) => {
  try {
    const { merchant_id, amount, merchant_order_no } = req.body || {};
    if (!merchant_id) return res.fail('merchant_id required');
    if (!amount || Number(amount) <= 0) return res.fail('amount must be positive');

    const deposit = require('../../services/deposit.service');
    const [[m]] = await pool.execute(
      `SELECT id, currency FROM gateway_merchants WHERE id=? LIMIT 1`, [Number(merchant_id)]
    );
    if (!m) return res.fail('merchant not found', 404);

    const order = await deposit.createOrder({
      merchantId: Number(merchant_id),
      merchantOrderNo: merchant_order_no || `TESTDEP${Date.now()}`,
      amount: Number(amount),
      currency: m.currency || 'PHP',
      notifyUrl: null,
      returnUrl: null,
      checkoutDomain: null,
    });

    // 组装对外收银台 URL（与商户 API 同口径：CHECKOUT_DOMAIN 或请求 origin）
    const base = (process.env.CHECKOUT_DOMAIN || `${req.protocol}://${req.get('host')}`).replace(/\/$/, '');
    const checkoutUrl = `${base}/p/${order.session_token}`;

    res.ok({
      test: true,
      order_no: order.order_no,
      merchant_order_no: order.merchant_order_no,
      amount: Number(amount),
      status: order.status,
      checkout_url: checkoutUrl,
      note: '打开 checkout_url 走英文收银台（输手机号→选付款模式→等短信确认）。可在「GPO代收订单」查看。',
    });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

module.exports = router;
