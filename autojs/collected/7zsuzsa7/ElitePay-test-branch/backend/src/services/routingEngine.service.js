'use strict';

/**
 * Payout Routing Engine
 *
 * Selects the best available channel for a payout task and dispatches it.
 * Rules are configured in gateway_routing_rules (admin UI).
 *
 * Provider dispatch:
 *   gpo     → tag task with provider_code='gpo', leave status='pending'
 *   pgpay   → call PGPay createPayout API, set status='running'
 *   beidou  → call Beidou createPayout API, set status='running'
 *   galaxy  → call Galaxy createPayout API, set status='running'
 *   ezpay   → call EZPay createPayout API, set status='running'
 *
 * Capacity: daily_limit on the routing rule controls max amount per day.
 * NULL = unlimited. daily_used resets when daily_reset_at < today.
 */

const pgpay   = require('../providers/payment/pgpay.provider');
const beidou  = require('../providers/payment/beidou.provider');
const galaxy  = require('../providers/payment/galaxy.provider');
const ezpay   = require('../providers/payment/ezpay.provider');
const vault   = require('./gateway/credentialVault.service');
const { loadPgpayCreds } = require('./pgpayDispatch.service');
const { transition: taskTransition } = require('./taskTransition.service');
const { resolveReceiverAccount } = require('./receiverRegionService');
const { withDeadlockRetry } = require('../utils/dbRetry');

function normalizeMethod(method) {
  const m = String(method || 'GCASH').toUpperCase();
  if (m === 'MAYA' || m === 'MAYABUS') return 'MAYA';
  return 'GCASH';
}

function beidouPayType(method) {
  if (normalizeMethod(method) === 'MAYA') return { payType: '2', bnkCode: 'maya' };
  return { payType: '1', bnkCode: 'gcash' };
}

async function loadCreds(db, providerId, merchantId) {
  const [[binding]] = await db.execute(
    `SELECT b.credential_id
     FROM gateway_merchant_provider_bindings b
     WHERE b.provider_id=? AND b.merchant_id=? AND b.status='active'
     ORDER BY b.priority ASC LIMIT 1`,
    [providerId, merchantId]
  );
  if (binding?.credential_id) {
    const [[row]] = await db.execute(
      `SELECT credentials_enc, enc_iv, enc_tag
       FROM gateway_provider_credentials WHERE id=? AND status='active'`,
      [binding.credential_id]
    );
    if (row) return vault.decrypt(row.credentials_enc, row.enc_iv, row.enc_tag);
  }
  const [[row]] = await db.execute(
    `SELECT credentials_enc, enc_iv, enc_tag
     FROM gateway_provider_credentials
     WHERE provider_id=? AND merchant_id IS NULL AND status='active' LIMIT 1`,
    [providerId]
  );
  if (!row) return null;
  return vault.decrypt(row.credentials_enc, row.enc_iv, row.enc_tag);
}

// Reset daily_used if the rule's daily_reset_at is before today, then check capacity
async function checkAndReserveDailyLimit(db, ruleId, amount) {
  const today = new Date().toISOString().slice(0, 10);

  // Reset stale daily_used
  await db.execute(
    `UPDATE gateway_routing_rules
     SET daily_used = 0, daily_reset_at = ?
     WHERE id = ? AND (daily_reset_at IS NULL OR daily_reset_at < ?)`,
    [today, ruleId, today]
  );

  // Atomically check and increment — returns 0 rows if limit exceeded
  const [result] = await db.execute(
    `UPDATE gateway_routing_rules
     SET daily_used = daily_used + ?
     WHERE id = ? AND (daily_limit IS NULL OR daily_used + ? <= daily_limit)`,
    [amount, ruleId, amount]
  );

  return result.affectedRows > 0; // false = capacity exceeded
}

async function explainNoProtocolBinding(db, taskId) {
  const [[task]] = await db.execute(
    `SELECT receiver_region, preferred_gpo_code
     FROM gateway_payout_tasks
     WHERE id=? LIMIT 1`,
    [taskId]
  );
  const region = String(task?.receiver_region || '').trim();
  if (!region) return 'No protocol region assigned to this receiver';

  const [[summary]] = await db.execute(
    `SELECT
       COUNT(DISTINCT pa.id) AS region_accounts,
       COUNT(DISTINCT CASE WHEN pa.status='active' THEN pa.id END) AS active_accounts,
       COUNT(DISTINCT b.id) AS bindings,
       COUNT(DISTINCT CASE WHEN b.status='active' THEN b.id END) AS active_bindings,
       COUNT(DISTINCT CASE WHEN b.status='active' AND b.dispatch_mode IN ('protocol','maya') THEN b.id END) AS mode_bindings,
       COUNT(DISTINCT CASE WHEN b.status='active' AND b.dispatch_mode='protocol' AND b.gpo_device_id IS NOT NULL THEN b.id END) AS protocol_ready_bindings,
       COUNT(DISTINCT CASE WHEN b.status='active' AND b.dispatch_mode='maya' THEN b.id END) AS maya_ready_bindings,
       COUNT(DISTINCT CASE WHEN pa.status='active' AND b.status='active' AND b.dispatch_mode IN ('protocol','maya')
          AND ((b.dispatch_mode='protocol' AND b.gpo_device_id IS NOT NULL) OR b.dispatch_mode='maya') THEN b.id END) AS worker_ready_bindings,
       COUNT(DISTINCT CASE WHEN pa.status='active' AND b.status='active' AND b.dispatch_mode IN ('protocol','maya')
          AND ((b.dispatch_mode='protocol' AND b.gpo_device_id IS NOT NULL) OR b.dispatch_mode='maya')
          AND (pa.next_available_at IS NULL OR pa.next_available_at <= NOW()) THEN b.id END) AS not_cooling_bindings
     FROM gpo_protocol_accounts pa
     LEFT JOIN cloud_phone_bindings b ON b.protocol_account_id = pa.id
     WHERE UPPER(TRIM(pa.gpo_region)) = UPPER(TRIM(?))`,
    [region]
  );

  const s = summary || {};
  const counts = {
    accounts: Number(s.region_accounts || 0),
    activeAccounts: Number(s.active_accounts || 0),
    bindings: Number(s.bindings || 0),
    activeBindings: Number(s.active_bindings || 0),
    modeBindings: Number(s.mode_bindings || 0),
    protocolReady: Number(s.protocol_ready_bindings || 0),
    mayaReady: Number(s.maya_ready_bindings || 0),
    workerReady: Number(s.worker_ready_bindings || 0),
    notCooling: Number(s.not_cooling_bindings || 0),
  };

  if (counts.accounts === 0) return `No protocol account in receiver region "${region}"`;
  if (counts.activeAccounts === 0) return `Protocol accounts in "${region}" are not active`;
  if (counts.bindings === 0) return `Protocol accounts in "${region}" have no cloud phone binding`;
  if (counts.activeBindings === 0) return `Cloud phone bindings in "${region}" are not active`;
  if (counts.modeBindings === 0) return `Bindings in "${region}" are not set to protocol/maya dispatch mode`;
  if (counts.protocolReady + counts.mayaReady === 0) return `Protocol bindings in "${region}" have no captured device id`;
  if (counts.workerReady === 0) return `No worker-ready active protocol binding in "${region}"`;
  if (counts.notCooling === 0) return `Protocol accounts in "${region}" are cooling down`;

  const [[capacity]] = await db.execute(
    `SELECT
        COUNT(DISTINCT CASE
          WHEN pa.last_real_balance IS NOT NULL
           AND (pa.last_real_balance - COALESCE(pa.min_balance, 0)) >= t.amount
          THEN b.id
        END) AS capacity_ready_bindings,
        COUNT(DISTINCT CASE
          WHEN pa.last_real_balance IS NULL THEN b.id
        END) AS unknown_balance_bindings,
        COUNT(DISTINCT CASE
          WHEN pa.last_real_balance IS NOT NULL
           AND (pa.last_real_balance - COALESCE(pa.min_balance, 0)) < t.amount
          THEN b.id
        END) AS insufficient_balance_bindings,
        MAX(pa.last_real_balance) AS max_real_balance
     FROM gpo_protocol_accounts pa
     JOIN cloud_phone_bindings b ON b.protocol_account_id = pa.id
     JOIN gateway_payout_tasks t ON t.id = ?
     WHERE pa.status = 'active'
       AND pa.payout_enabled = 1
       AND b.status = 'active'
       AND b.dispatch_mode IN ('protocol', 'maya')
       AND ((b.dispatch_mode = 'protocol' AND b.gpo_device_id IS NOT NULL) OR b.dispatch_mode = 'maya')
       AND (pa.breaker_open_until IS NULL OR pa.breaker_open_until <= NOW())
       AND (pa.next_available_at IS NULL OR pa.next_available_at <= NOW())
       AND (pa.daily_amount_limit IS NULL OR pa.daily_amount_limit = 0 OR
            (SELECT COALESCE(SUM(td.amount), 0)
               FROM gateway_payout_tasks td
               JOIN cloud_phone_bindings bd ON bd.id = td.cloud_phone_binding_id
              WHERE bd.protocol_account_id = pa.id
                AND td.status = 'success'
                AND DATE(td.created_at) = CURDATE()) < pa.daily_amount_limit)
       AND (pa.daily_count_limit IS NULL OR pa.daily_count_limit = 0 OR
            (SELECT COUNT(*)
               FROM gateway_payout_tasks td
               JOIN cloud_phone_bindings bd ON bd.id = td.cloud_phone_binding_id
              WHERE bd.protocol_account_id = pa.id
                AND td.status = 'success'
                AND DATE(td.created_at) = CURDATE()) < pa.daily_count_limit)
       AND UPPER(TRIM(pa.gpo_region)) = UPPER(TRIM(?))`,
    [taskId, region]
  );
  if (Number(capacity?.capacity_ready_bindings || 0) === 0) {
    if (Number(capacity?.insufficient_balance_bindings || 0) > 0 || Number(capacity?.unknown_balance_bindings || 0) > 0) {
      return `Protocol accounts in "${region}" have no usable available balance for this payout (max real balance: ${capacity?.max_real_balance ?? 'unknown'}; required: real balance − min balance ≥ amount; accounts with unknown real balance are blocked until refreshed)`;
    }
    return `Protocol accounts in "${region}" reached their daily payout amount or count limit`;
  }
  return `No available protocol account binding for receiver region "${region}"`;
}

async function dispatchGpo(db, taskId, taskNo) {
  const [[task]] = await db.execute(
    `SELECT protocol_account_id, payout_account_no, amount
     FROM gateway_payout_tasks
     WHERE id=? LIMIT 1`,
    [taskId]
  );

  await db.execute(
    `UPDATE gateway_payout_tasks
     SET provider_code='gpo', protocol_enabled=1, updated_at=NOW()
     WHERE id=?`,
    [taskId]
  );

  let accountId = task?.protocol_account_id;

  // No account was assigned at creation (e.g. all accounts were inactive /
  // region-less at that moment). Re-resolve now — accounts may have recovered —
  // before giving up to manual. Rescues tasks that would otherwise be stuck on
  // "No protocol region assigned to this receiver".
  if (!accountId && task?.payout_account_no) {
    try {
      // Retry on deadlock: this txn locks the receiver row (FOR UPDATE) and the
      // task row, which can race with concurrent payout creation / finalization.
      accountId = await withDeadlockRetry(`gpoReResolve#${taskId}`, async () => {
        const conn = await db.getConnection();
        try {
          await conn.beginTransaction();
          const resolved = await resolveReceiverAccount(conn, String(task.payout_account_no).trim(), Number(task.amount) || 0);
          if (!resolved?.account_id) { await conn.rollback(); return null; }
          await conn.execute(
            `UPDATE gateway_payout_tasks
                SET protocol_account_id=?,
                    receiver_region=COALESCE(?, receiver_region),
                    preferred_gpo_code=COALESCE(?, preferred_gpo_code),
                    updated_at=NOW()
              WHERE id=?`,
            [resolved.account_id, resolved.region || null, resolved.gpo_code || null, taskId]
          );
          await conn.commit();
          return resolved.account_id;
        } catch (e) {
          try { await conn.rollback(); } catch (_) {}
          throw e;
        } finally {
          conn.release();
        }
      });
      if (accountId) console.log(`[routing] task ${taskNo} → re-resolved GPO account #${accountId}`);
    } catch (e) {
      console.warn(`[routing] task ${taskNo} GPO re-resolve failed: ${e.message}`);
      accountId = null;
    }
  }

  if (!accountId) {
    // No IDLE account right now (one-order-per-account). If usable accounts
    // exist and are just busy, leave the task pending so the payout-dispatch
    // queue assigns it when an account frees. Only fall to manual when there is
    // genuinely no usable account (config problem).
    // 这条计数**故意不加熔断过滤**(其他四处选账号的查询都加了,这里没加不是遗漏)。
    // 它回答的是"是不是根本没有可用账号(配置问题)",而不是"现在有没有账号能马上接单"。
    // 熔断只有 5 分钟且账号会自己恢复:如果把熔断中的账号算作不可用,一次上游抽风就会把当时
    // 所有在途单推给人工 —— 那会制造一堆需要人工核对的单子(还多一层重复付款风险),
    // 比让它们在队列里等 5 分钟糟糕得多。派单器本来就只在账号可用时才真正分配。
    const [[cap]] = await db.execute(
      `SELECT COUNT(*) AS usable
         FROM gpo_protocol_accounts pa
        WHERE pa.status='active' AND pa.payout_enabled = 1 AND pa.gpo_region IS NOT NULL AND pa.gpo_region <> ''
          AND pa.last_real_balance IS NOT NULL
          AND (pa.last_real_balance - COALESCE(pa.min_balance, 0)) >= ?`,
      [Number(task?.amount) || 0]
    );
    if (Number(cap?.usable || 0) > 0) {
      console.log(`[routing] task ${taskNo} → queued (all usable accounts busy; waiting for a free account)`);
      return 'pending';
    }
    const reason = await explainNoProtocolBinding(db, taskId);
    await taskTransition({
      taskId,
      from: 'pending',
      to: 'manual',
      message: reason,
      actorType: 'system',
      actorId: null,
    });
    console.log(`[routing] task ${taskNo} → GPO manual (${reason})`);
    return 'manual';
  }

  console.log(`[routing] task ${taskNo} → GPO queue (pending)`);
  return 'pending';
}

async function dispatchPgpay(db, task, merchantId) {
  const creds = await loadPgpayCreds(db, merchantId, 'payout');
  if (!creds) throw new Error('No active PGPay credential');
  const result = await pgpay.createPayout(creds, {
    merchantOrderNo:    task.taskNo,
    currency:           task.currency,
    paymentMethod:      normalizeMethod(task.paymentMethod),
    amount:             task.amount,
    beneficiaryAccount: task.payoutAccountNo,
    beneficiaryName:    task.payoutAccountName || task.payoutAccountNo,
    remark:             task.remark,
  });
  await db.execute(
    `UPDATE gateway_payout_tasks
     SET provider_code='pgpay', provider_order_id=?, status='running', updated_at=NOW()
     WHERE id=?`,
    [result?.platformOrderNo || null, task.taskId]
  );
  console.log(`[routing] task ${task.taskNo} → PGPay running (providerOrderNo=${result?.platformOrderNo})`);
  return 'running';
}

async function dispatchBeidou(db, task, providerId, merchantId) {
  const creds = await loadCreds(db, providerId, merchantId);
  if (!creds) throw new Error('No active Beidou credential');
  const { payType, bnkCode } = beidouPayType(task.paymentMethod);
  const result = await beidou.createPayout(creds, {
    merchantOrderId: task.taskNo,
    amount:          task.amount,
    account:         task.payoutAccountNo,
    name:            task.payoutAccountName || task.payoutAccountNo,
    payType,
    bnkCode,
    remark:          task.remark,
  });
  if (!result || result.code !== 200) {
    throw new Error(`Beidou error: ${result?.msg || 'unknown'}`);
  }
  const beidouOrderId = typeof result?.data === 'string' ? result.data : (result?.data?.orderId || null);
  await db.execute(
    `UPDATE gateway_payout_tasks
     SET provider_code='beidou', provider_order_id=?, status='running', updated_at=NOW()
     WHERE id=?`,
    [beidouOrderId || null, task.taskId]
  );
  console.log(`[routing] task ${task.taskNo} → Beidou running (orderId=${beidouOrderId})`);
  return 'running';
}

async function dispatchGalaxy(db, task, providerId, merchantId) {
  const creds = await loadCreds(db, providerId, merchantId);
  if (!creds) throw new Error('No active Galaxy credential');
  const bank = normalizeMethod(task.paymentMethod) === 'MAYA' ? 'maya' : 'gcash';
  const result = await galaxy.createPayout(creds, {
    orderId:  task.taskNo,
    amount:   task.amount,
    account:  task.payoutAccountNo,
    name:     task.payoutAccountName || task.payoutAccountNo,
    bank,
  });
  if (!result || result.code !== 200) {
    throw new Error(`Galaxy error: ${result?.msg || 'unknown'}`);
  }
  const galaxyOrderId = typeof result?.data === 'string' ? result.data : (result?.data?.order_id || result?.data?.orderId || null);
  await db.execute(
    `UPDATE gateway_payout_tasks
     SET provider_code='galaxy', provider_order_id=?, status='running', updated_at=NOW()
     WHERE id=?`,
    [galaxyOrderId || null, task.taskId]
  );
  console.log(`[routing] task ${task.taskNo} → Galaxy running (orderId=${galaxyOrderId})`);
  return 'running';
}

async function dispatchEzpay(db, task, providerId, merchantId) {
  const creds = await loadCreds(db, providerId, merchantId);
  if (!creds) throw new Error('No active EZPay credential');
  const result = await ezpay.createPayout(creds, {
    merchantOrderNo:     task.taskNo,
    currency:            task.currency,
    paymentMethod:       normalizeMethod(task.paymentMethod),
    amount:              task.amount,
    beneficiaryAccount:  task.payoutAccountNo,
    beneficiaryName:     task.payoutAccountName || task.payoutAccountNo,
    beneficiaryBank:     task.beneficiaryBank,
    beneficiaryBankCode: task.beneficiaryBankCode,
    remark:              task.remark,
  });
  await db.execute(
    `UPDATE gateway_payout_tasks
     SET provider_code='ezpay', provider_order_id=?, status='running', updated_at=NOW()
     WHERE id=?`,
    [result?.transactionId || null, task.taskId]
  );
  console.log(`[routing] task ${task.taskNo} → EZPay running (transactionId=${result?.transactionId || ''})`);
  return 'running';
}

async function selectRules(db, { merchantId, amount, currency, paymentMethod, channelType = 'payout' }) {
  const method = paymentMethod ? String(paymentMethod).toUpperCase() : null;
  const [rules] = await db.execute(
    `SELECT r.id, r.rule_name, r.priority, r.min_amount, r.max_amount, r.payment_method,
            r.daily_limit, r.daily_used, r.channel_type,
            p.id AS provider_id, p.code AS provider_code, p.name AS provider_name
     FROM gateway_routing_rules r
     JOIN gateway_payment_providers p ON p.id = r.provider_id
     WHERE r.enabled = 1
       AND r.channel_type = ?
       AND r.currency = ?
       AND (r.min_amount IS NULL OR r.min_amount <= ?)
       AND (r.max_amount IS NULL OR r.max_amount >= ?)
       AND (r.merchant_id IS NULL OR r.merchant_id = ?)
       AND (r.payment_method IS NULL OR r.payment_method = ?)
     ORDER BY
       (r.merchant_id IS NOT NULL) DESC,
       r.priority ASC,
       r.id ASC`,
    [channelType, currency, amount, amount, merchantId, method]
  );
  return rules;
}

/**
 * Select the best channel and dispatch the payout task.
 *
 * @returns {Promise<'pending'|'running'|'manual'>}
 */
async function routeAndDispatch(db, opts) {
  const { taskId, taskNo, merchantId, currency, amount, paymentMethod,
          payoutAccountNo, payoutAccountName, remark, forceProviderCode } = opts;

  const task = { taskId, taskNo, currency, amount, paymentMethod,
                 payoutAccountNo, payoutAccountName, remark };

  // 强制指定渠道(测试用):绕过路由规则,直接派给该渠道。
  if (forceProviderCode) {
    const code = String(forceProviderCode).trim();
    const [[prov]] = await db.execute(`SELECT id FROM gateway_payment_providers WHERE code=? LIMIT 1`, [code]);
    const providerId = prov?.id || null;
    console.log(`[routing] task ${taskNo}: FORCED provider=${code}`);
    if (code === 'gpo')    return await dispatchGpo(db, taskId, taskNo);
    if (code === 'pgpay')  return await dispatchPgpay(db, task, merchantId);
    if (code === 'beidou') return await dispatchBeidou(db, task, providerId, merchantId);
    if (code === 'galaxy') return await dispatchGalaxy(db, task, providerId, merchantId);
    if (code === 'ezpay')  return await dispatchEzpay(db, task, providerId, merchantId);
    throw new Error(`Forced provider "${code}" not supported for payout`);
  }

  const rules = await selectRules(db, { merchantId, amount, currency, paymentMethod });

  if (!rules.length) {
    console.warn(`[routing] no enabled rules for merchant=${merchantId} amount=${amount} ${currency} method=${paymentMethod || 'any'} — task ${taskNo} stays pending`);
    return 'pending';
  }

  for (const rule of rules) {
    const code = rule.provider_code;
    console.log(`[routing] task ${taskNo}: evaluating rule "${rule.rule_name}" → provider=${code}`);

    // External providers are reserved before dispatch. GPO only queues the task;
    // its real success volume is enforced by protocol-account limits, so do not
    // pre-consume routing daily_used for a task that may remain pending/manual.
    const reservesDailyLimit = code !== 'gpo' && rule.daily_limit !== null && rule.daily_limit !== undefined;
    if (reservesDailyLimit) {
      const hasCapacity = await checkAndReserveDailyLimit(db, rule.id, amount);
      if (!hasCapacity) {
        console.log(`[routing] rule "${rule.rule_name}" daily limit reached (${rule.daily_used}/${rule.daily_limit}), skipping`);
        continue;
      }
    }

    try {
      if (code === 'gpo')    return await dispatchGpo(db, taskId, taskNo);
      if (code === 'pgpay')  return await dispatchPgpay(db, task, merchantId);
      if (code === 'beidou') return await dispatchBeidou(db, task, rule.provider_id, merchantId);
      if (code === 'galaxy') return await dispatchGalaxy(db, task, rule.provider_id, merchantId);
      if (code === 'ezpay')  return await dispatchEzpay(db, task, rule.provider_id, merchantId);

      console.warn(`[routing] provider "${code}" not yet wired in routing engine — skipping`);
    } catch (err) {
      // If we reserved daily_limit but dispatch failed, roll it back
      if (reservesDailyLimit) {
        await db.execute(
          `UPDATE gateway_routing_rules SET daily_used = GREATEST(0, daily_used - ?) WHERE id=?`,
          [amount, rule.id]
        ).catch(() => {});
      }
      console.warn(`[routing] task ${taskNo}: provider ${code} failed: ${err.message} — trying next rule`);
    }
  }

  console.warn(`[routing] task ${taskNo}: all ${rules.length} rule(s) exhausted — task stays pending`);
  return 'pending';
}

module.exports = { routeAndDispatch, selectRules, dispatchGpo };   // dispatchGpo 导出供测试锁定"全部熔断时落 pending 而不是 manual"
