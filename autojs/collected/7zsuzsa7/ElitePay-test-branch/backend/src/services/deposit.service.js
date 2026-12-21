'use strict';

/**
 * GPO 代收(存款收银台)编排 + 状态机。规划见 docs/gpo-deposit-checkout-plan.md。
 *
 * 一笔代收:商户建单 → 客户在收银台填 GCash 号 → 选付款模式 →
 * 我们用某协议账号发起底层 Pa Cash Out(GCASHOUT)→ 客户在 GCash 收到 CASHOUT 确认短信、
 * 我们自动回复验证码 → GPO 完成出款、款项(金额+2%手续费)落到协议账号 →
 * 代收订单标成功 → 给商户余额上分(settle=credited*(1-deposit_fee_rate))+ 回调商户。
 *
 * 幂等硬保证:
 *   - 建单:UNIQUE(merchant_id, merchant_order_no)
 *   - 上分:订单 status 门闸(FOR UPDATE)+ 账本 UNIQUE(ref_type,ref_id,change_type)
 *
 * 安全:MPIN 绝不落日志。
 */

const crypto = require('crypto');
const http = require('http');
const https = require('https');
const pool = require('../config/db');
const depositAmount = require('./depositAmount.service');
const depositAllocation = require('./depositAllocation.service');
const protocolCashout = require('./protocolCashout.service');
const manualTransfers = require('./manualTransfer.service');
const accountLock = require('./accountLock.service');
const evidence = require('./depositEvidence.service');
const callbacks = require('./depositCallback.service');
const { makeSign } = require('../utils/hmac');
const { validateNotifyUrl } = require('../utils/urlSafety');
const { randomFilipinoName } = require('../utils/filipinoName');
const { startFastConfirm } = require('./cashoutFastConfirm.service');

const ORDER_TTL_MIN = Number(process.env.DEPOSIT_ORDER_TTL_MIN || 5);
// FIT BALANCE 的「上分金额(credited)」最低门槛(元)。低于此不提供 fit(仍可用 full credit)。
const MIN_CASHOUT = Number(process.env.DEPOSIT_MIN_CASHOUT || 50);
const LOCK_TTL_MIN = Number(process.env.DEPOSIT_LOCK_TTL_MIN || 30);
// 商户建单金额范围(元)。默认最低 10、最高 5万(可用 env 覆盖)。
const MIN_ORDER_AMOUNT = Number(process.env.DEPOSIT_MIN_ORDER_AMOUNT || 10);
const MAX_ORDER_AMOUNT = Number(process.env.DEPOSIT_MAX_ORDER_AMOUNT || 50000);

const TERMINAL = ['success', 'failed', 'expired', 'cancelled', 'manual'];
const IN_FLIGHT_ATTEMPT = ['allocated', 'cashout_submitted', 'waiting_sms', 'processing', 'confirming'];
// 一笔已经提交给 GPO、上游还没给终态的订单在这里等 —— 不是终态,也不再接受任何支付动作。
// 为什么单列一个状态:客户支付窗口(expired_at)到期和上游交易跟没跟完是两件不同的事,
// 以前被绑在同一个 'expired' 上。前者到期是正常业务规则;后者到期等于放弃一笔在飞的钱,
// 而且页面会对客户说「失败,请重试」—— 客户照做就再付一次(order#9,2026-09-07)。
const CONFIRMING = 'confirming';
// confirming 的兜底上限:超过这么久上游还没给终态,转人工复核(不是失败,更不是让客户重付)。
const CONFIRM_MAX_MIN = Number(process.env.DEPOSIT_CONFIRM_MAX_MIN || 120);
// 已提交、上游未回:凭这个判定「不许判失败」。
const SUBMITTED_OR_LATER = ['cashout_submitted', 'waiting_sms', 'processing', 'confirming'];
// 已提交出款的确认窗口:GCash CASHOUT 请求短信 5 分钟内有效,窗内禁止作废重发
// (作废只是本地记账,挡不住客户对旧短信回复 → 换账号重发会造成同卡双请求双扣)。
const CASHOUT_CONFIRM_WINDOW_MIN = Number(process.env.DEPOSIT_CASHOUT_CONFIRM_WINDOW_MIN || 6);
const SUBMITTED_ATTEMPT = ['cashout_submitted', 'waiting_sms'];

// 上一尝试的出款请求是否仍在确认窗口内(客户可能仍会回复旧短信)。
function inConfirmWindow(att) {
  return att && SUBMITTED_ATTEMPT.includes(att.status) && att.submitted_at
    && (Date.now() - new Date(att.submitted_at).getTime()) < CASHOUT_CONFIRM_WINDOW_MIN * 60 * 1000;
}

// 与 protocolAccounts.routes 同判:提交请求超时 ≠ 未提交,GPO 可能已受理。
function isGpoOrderTimeout(err) {
  return err?.timedOut && /\/ecOrder\/order/.test(err.message || '');
}

// ── 小工具 ───────────────────────────────────────────────────────────────────
function genOrderNo() {
  const d = new Date();
  const ymd = `${d.getFullYear()}${String(d.getMonth() + 1).padStart(2, '0')}${String(d.getDate()).padStart(2, '0')}`;
  const rand = crypto.randomBytes(5).toString('hex').toUpperCase(); // 10 hex chars
  return `GPD${ymd}${rand}`;
}
function genToken(bytes) { return crypto.randomBytes(bytes).toString('hex'); }

/** 归一化为 09XXXXXXXXX;接受 9.../09.../639.../+63...。无效返回 null。 */
function normalizeMobile(raw) {
  let d = String(raw || '').replace(/\D/g, '');
  if (d.startsWith('63')) d = d.slice(2);
  d = d.replace(/^0+/, '');
  const local = d ? `0${d}` : '';
  return /^09\d{9}$/.test(local) ? local : null;
}
function last10(mobile) { return String(mobile || '').replace(/\D/g, '').slice(-10); }

class DepositError extends Error {
  constructor(code, message, status = 400) { super(message); this.name = 'DepositError'; this.code = code; this.status = status; }
}

async function writeLog(conn, orderId, action, message, payload, actorType = 'system', actorId = null) {
  try {
    await (conn || pool).execute(
      `INSERT INTO gateway_deposit_order_logs (order_id, action, message, payload_json, actor_type, actor_id)
       VALUES (?,?,?,?,?,?)`,
      [orderId, action, message ? String(message).slice(0, 500) : null,
       payload != null ? JSON.stringify(payload).slice(0, 60000) : null, actorType, actorId ? String(actorId) : null]
    );
  } catch (e) { /* logging must never break the flow */ }
}

async function getMerchant(merchantId) {
  const [[m]] = await pool.execute(
    `SELECT id, merchant_name, api_key, api_secret, status, currency, deposit_enabled, deposit_fee_rate,
            deposit_fee_mode, deposit_default_mode, notify_url
       FROM gateway_merchants WHERE id=? LIMIT 1`, [merchantId]
  );
  return m || null;
}
async function getMerchantFeeRate(merchantId) {
  const m = await getMerchant(merchantId);
  return Number(m?.deposit_fee_rate || 0);
}

// ── 建单 ─────────────────────────────────────────────────────────────────────
async function createOrder({ merchantId, merchantOrderNo, amount, currency = 'PHP', notifyUrl = null, returnUrl = null, checkoutDomain = null, environment = 'live' }) {
  const amountNum = Number(amount);
  if (!merchantId) throw new DepositError('BAD_REQUEST', 'merchantId required');
  if (!merchantOrderNo) throw new DepositError('BAD_REQUEST', 'merchant_order_no required');
  if (!Number.isFinite(amountNum) || amountNum <= 0) throw new DepositError('BAD_REQUEST', 'amount must be a positive number');
  // 金额范围校验:每商户限额优先,未设则用全局默认。过低则两种付款模式底层 cashout
  // 都低于通道最低、注定失败;过高多为误填。
  const [[mLim]] = await pool.execute(
    `SELECT deposit_min_amount, deposit_max_amount FROM gateway_merchants WHERE id=? LIMIT 1`, [merchantId]
  );
  const minAmt = mLim?.deposit_min_amount != null ? Number(mLim.deposit_min_amount) : MIN_ORDER_AMOUNT;
  const maxAmt = mLim?.deposit_max_amount != null ? Number(mLim.deposit_max_amount) : MAX_ORDER_AMOUNT;
  if (amountNum < minAmt) throw new DepositError('AMOUNT_TOO_SMALL', `amount must be at least ${minAmt} ${currency || 'PHP'}`);
  if (amountNum > maxAmt) throw new DepositError('AMOUNT_TOO_LARGE', `amount must not exceed ${maxAmt} ${currency || 'PHP'}`);

  // Idempotency on (merchant_id, merchant_order_no)
  const [[existing]] = await pool.execute(
    `SELECT * FROM gateway_deposit_orders WHERE merchant_id=? AND merchant_order_no=? LIMIT 1`,
    [merchantId, merchantOrderNo]
  );
  if (existing) {
    const sameAmount = Math.abs(Number(existing.amount) - amountNum) < 0.005;
    const sameCurrency = String(existing.currency) === String(currency || 'PHP');
    if (sameAmount && sameCurrency) return existing;
    throw new DepositError('DUPLICATE_ORDER',
      `merchant_order_no already exists with different params (existing amount ${existing.amount} ${existing.currency})`, 409);
  }

  const orderNo = genOrderNo();
  const sessionToken = genToken(24) + genToken(8); // 64 hex chars (>=48)
  const publicToken = genToken(12); // 24 hex chars
  const expiredAt = new Date(Date.now() + ORDER_TTL_MIN * 60 * 1000);

  try {
    const env = environment === 'sandbox' ? 'sandbox' : 'live';
    const [ins] = await pool.execute(
      `INSERT INTO gateway_deposit_orders
         (order_no, merchant_id, merchant_order_no, environment, amount, currency, status,
          public_token, session_token, checkout_domain, notify_url, return_url,
          notify_status, expired_at)
       VALUES (?,?,?,?,?,?, 'created', ?,?,?,?,?, 'none', ?)`,
      [orderNo, merchantId, merchantOrderNo, env, amountNum, currency || 'PHP',
       publicToken, sessionToken, checkoutDomain || null, notifyUrl || null, returnUrl || null, expiredAt]
    );
    const orderId = ins.insertId;
    await writeLog(pool, orderId, 'created', `Deposit order created via merchant API${env === 'sandbox' ? ' (sandbox)' : ''}`, { amount: amountNum, currency, merchantOrderNo, environment: env }, 'merchant', merchantId);
    const [[order]] = await pool.execute(`SELECT * FROM gateway_deposit_orders WHERE id=?`, [orderId]);
    return order;
  } catch (e) {
    if (e.code === 'ER_DUP_ENTRY') {
      // Concurrent create with same merchant_order_no — return the winner
      const [[row]] = await pool.execute(
        `SELECT * FROM gateway_deposit_orders WHERE merchant_id=? AND merchant_order_no=? LIMIT 1`,
        [merchantId, merchantOrderNo]
      );
      if (row) return row;
    }
    throw e;
  }
}

// ── 查询 ─────────────────────────────────────────────────────────────────────
async function getBySessionToken(token) {
  if (!token) return null;
  const [[o]] = await pool.execute(`SELECT * FROM gateway_deposit_orders WHERE session_token=? LIMIT 1`, [token]);
  return o || null;
}
async function getByOrderNo(orderNo) {
  if (!orderNo) return null;
  const [[o]] = await pool.execute(`SELECT * FROM gateway_deposit_orders WHERE order_no=? LIMIT 1`, [orderNo]);
  return o || null;
}
async function getForMerchant(merchantId, { orderNo, merchantOrderNo } = {}) {
  if (orderNo) {
    const [[o]] = await pool.execute(`SELECT * FROM gateway_deposit_orders WHERE merchant_id=? AND order_no=? LIMIT 1`, [merchantId, orderNo]);
    return o || null;
  }
  if (merchantOrderNo) {
    const [[o]] = await pool.execute(`SELECT * FROM gateway_deposit_orders WHERE merchant_id=? AND merchant_order_no=? LIMIT 1`, [merchantId, merchantOrderNo]);
    return o || null;
  }
  return null;
}
async function getDepositAccount(id) {
  if (!id) return null;
  const [[a]] = await pool.execute(`SELECT * FROM gateway_deposit_accounts WHERE id=? LIMIT 1`, [id]);
  return a || null;
}
async function getActiveAttempt(orderId) {
  const [[a]] = await pool.execute(
    `SELECT * FROM gateway_deposit_attempts WHERE deposit_order_id=? ORDER BY id DESC LIMIT 1`, [orderId]
  );
  return a || null;
}

// ── 设置客户手机号 → upsert 存款账号 ─────────────────────────────────────────
async function setCustomerMobile(order, rawMobile) {
  const local = normalizeMobile(rawMobile);
  if (!local) throw new DepositError('BAD_MOBILE', 'Invalid GCash mobile number');
  const norm = last10(local);

  // 1) 已有存款账号?
  let [[acct]] = await pool.execute(`SELECT * FROM gateway_deposit_accounts WHERE normalized_mobile=? LIMIT 1`, [norm]);

  if (!acct) {
    // 2) 从同号收款账号复制基础信息(仅 mobile/name/region/region_key/receiver_account_id)
    const [[rcv]] = await pool.execute(
      `SELECT id, account_no, account_name, region
         FROM gateway_receiver_accounts
        WHERE RIGHT(REPLACE(REPLACE(REPLACE(account_no,'+',''),'-',''),' ',''), 10) = ?
        ORDER BY id ASC LIMIT 1`, [norm]
    ).catch(() => [[]]);
    const region = rcv?.region || null;
    const [ins] = await pool.execute(
      `INSERT INTO gateway_deposit_accounts
         (mobile_no, normalized_mobile, account_name, region, region_key, receiver_account_id, status)
       VALUES (?,?,?,?,?,?, 'active')
       ON DUPLICATE KEY UPDATE
         account_name = COALESCE(gateway_deposit_accounts.account_name, VALUES(account_name)),
         region       = COALESCE(gateway_deposit_accounts.region, VALUES(region)),
         region_key   = COALESCE(gateway_deposit_accounts.region_key, VALUES(region_key)),
         receiver_account_id = COALESCE(gateway_deposit_accounts.receiver_account_id, VALUES(receiver_account_id))`,
      [local, norm, rcv?.account_name || null, region, region || null, rcv?.id || null]
    );
    [[acct]] = await pool.execute(`SELECT * FROM gateway_deposit_accounts WHERE normalized_mobile=? LIMIT 1`, [norm]);
    void ins;
  }

  await pool.execute(
    `UPDATE gateway_deposit_orders SET customer_mobile=?, customer_name=COALESCE(?, customer_name), deposit_account_id=? WHERE id=?`,
    [local, acct?.account_name || null, acct?.id || null, order.id]
  );
  await writeLog(pool, order.id, 'mobile_set', `Customer mobile set ${local}`, { deposit_account_id: acct?.id || null }, 'customer', null);

  const [[updated]] = await pool.execute(`SELECT * FROM gateway_deposit_orders WHERE id=?`, [order.id]);
  return { order: updated, account: acct };
}

/**
 * 把 /start 这一段的分段耗时落下来。客户点了支付之后干等的就是它。
 * 一行日志能直接回答「这 50 秒里哪一段最长」,同时写进订单日志以便事后查询。
 * best-effort:埋点不能把下单打挂。
 */
function logStages(order, attemptId, accountId, stages, t0, outcome) {
  try {
    const total = Date.now() - t0;
    const sessionKind = stages.session_cached === true ? 'cached'
      : stages.session_cached === false ? 'login' : 'n/a';
    const line = `alloc=${stages.alloc_ms ?? '-'}ms lock=${stages.lock_ms ?? '-'}ms ` +
      `proxy=${stages.proxy_ms ?? '-'}ms session=${stages.session_ms ?? '-'}ms(${sessionKind}) ` +
      `submit=${stages.submit_ms ?? '-'}ms total=${total}ms`;
    console.log(`[deposit] order#${order.id} attempt#${attemptId} account#${accountId} /start ${outcome}: ${line}`);
    writeLog(pool, order.id, 'timing', `startAttempt ${outcome}: ${line}`,
      { attempt_id: attemptId, gpo_account_id: accountId, outcome, total_ms: total, ...stages }, 'system')
      .catch(() => {});
  } catch (_) { /* 埋点绝不能把下单打挂 */ }
}

// ── 发起一次尝试(底层 Pa Cash Out) ─────────────────────────────────────────
async function startAttempt(order, feeMode) {
  if (!['full_credit', 'fit_balance'].includes(feeMode)) throw new DepositError('BAD_FEE_MODE', 'Invalid fee_mode');
  // 刷新订单
  const fresh = await getByOrderNo(order.order_no) || order;
  // 沙盒单绝不发真实 Pa Cash Out(终态由沙盒收银台按钮/后台模拟触发)
  if (fresh.environment === 'sandbox') throw new DepositError('SANDBOX', 'Sandbox order — use the sandbox checkout simulate buttons');
  if (TERMINAL.includes(fresh.status)) throw new DepositError('BAD_STATE', `Order is ${fresh.status}`);
  if (['waiting_sms', 'processing', CONFIRMING].includes(fresh.status)) throw new DepositError('ALREADY_STARTED', 'A cash-out is already in progress');
  if (!fresh.customer_mobile) throw new DepositError('NO_MOBILE', 'Customer mobile not set');
  if (fresh.expired_at && new Date(fresh.expired_at) < new Date()) {
    await expireOrder(fresh.id).catch(() => {});
    throw new DepositError('EXPIRED', 'Order expired');
  }

  const merchant = await getMerchant(fresh.merchant_id);
  // 商户付款模式限制:只提供某一种时,拒绝另一种(防绕过前端直接调 /start)。
  const offer = ['both', 'full_credit', 'fit_balance'].includes(merchant?.deposit_fee_mode) ? merchant.deposit_fee_mode : 'both';
  if (offer !== 'both' && offer !== feeMode) {
    throw new DepositError('MODE_NOT_ALLOWED', 'This payment option is not available');
  }
  const feeRate = Number(merchant?.deposit_fee_rate || 0);
  const amt = depositAmount.compute(fresh.amount, feeMode, feeRate);

  // FIT 门槛针对上分金额(credited),而非底层 cashout —— 允许底层因扣 2% 略低于门槛。
  if (feeMode === 'fit_balance' && amt.credited_amount < MIN_CASHOUT) {
    throw new DepositError('FIT_UNAVAILABLE', 'Fit-balance mode is not available for this amount');
  }

  // ⚠️ 原子占位:把订单从 created/reviewing 抢占到 processing。并发 /start(双击/恶意)
  // 只会有一个抢占成功,其余立即 ALREADY_STARTED —— 否则它们会各自分配不同账号、
  // 对同一订单发起多笔 cashout(重复出款)。抢占后若分配/加锁/提交失败,再回退到 created。
  const [claim] = await pool.execute(
    `UPDATE gateway_deposit_orders SET status='processing', fee_mode=? WHERE id=? AND status IN ('created','reviewing')`,
    [feeMode, fresh.id]
  );
  if (!claim.affectedRows) throw new DepositError('ALREADY_STARTED', 'A cash-out is already in progress');
  const revertToCreated = () => pool.execute(
    `UPDATE gateway_deposit_orders SET status='created' WHERE id=? AND status='processing'`, [fresh.id]
  ).catch(() => {});

  const depositAcct = await getDepositAccount(fresh.deposit_account_id);

  // GCASHOUT 需要收款人姓名(AMLA)。收银台只收手机号,故姓名为空时生成随机菲名,
  // 并持久化到存款账号 —— 重试/多次尝试复用同一姓名,与手动代取一致。
  let cashoutName = (depositAcct?.account_name || '').trim();
  if (!cashoutName) {
    cashoutName = randomFilipinoName();
    if (fresh.deposit_account_id) {
      await pool.execute(
        `UPDATE gateway_deposit_accounts SET account_name=COALESCE(account_name, ?) WHERE id=?`,
        [cashoutName, fresh.deposit_account_id]
      ).catch(() => {});
    }
    await pool.execute(
      `UPDATE gateway_deposit_orders SET customer_name=COALESCE(customer_name, ?) WHERE id=?`,
      [cashoutName, fresh.id]
    ).catch(() => {});
  }

  // 分段耗时:客户点了支付之后干等的就是这一段。只有 created_at / submitted_at
  // 两个时间戳倒推不出「50 秒里哪一段最长」,所以按阶段记时长。
  // session 那段还要分「命中缓存」和「真登录」—— 这两个的意义完全不同。
  const stages = { source: `deposit:/start:order#${fresh.id}` };
  const t0 = Date.now();

  // 分配账号
  const tAlloc = Date.now();
  const alloc = await depositAllocation.pickAccount({
    cashoutAmount: amt.cashout_amount,
    customerMobile: fresh.customer_mobile,
    regionKey: depositAcct?.region_key || null,
    merchantId: fresh.merchant_id,
    depositAccount: depositAcct,
  });
  if (!alloc) {
    await writeLog(pool, fresh.id, 'alloc_failed', 'No protocol account available for deposit', { cashout_amount: amt.cashout_amount, fee_mode: feeMode }, 'system');
    await revertToCreated();
    throw new DepositError('NO_ACCOUNT', 'No available account', 503);
  }

  stages.alloc_ms = Date.now() - tAlloc;

  // 获取协议账号级独占锁(与代付/其他代收互斥),task_id=订单 id(便于终态释放)
  const lockRef = depositAllocation.lockRefForAccount(alloc.accountId);
  const tLock = Date.now();
  try {
    await accountLock.acquire(lockRef, fresh.id, 'deposit_processing', `deposit:${fresh.order_no}`, LOCK_TTL_MIN);
  } catch (lockErr) {
    await writeLog(pool, fresh.id, 'alloc_failed', `Account ${alloc.accountId} lock failed: ${lockErr.code || lockErr.message}`, null, 'system');
    await revertToCreated();
    throw new DepositError('NO_ACCOUNT', 'No available account', 503);
  }

  stages.lock_ms = Date.now() - tLock;

  // 尝试号
  const [[cnt]] = await pool.execute(`SELECT COUNT(*) AS n FROM gateway_deposit_attempts WHERE deposit_order_id=?`, [fresh.id]);
  const attemptNo = Number(cnt?.n || 0) + 1;
  const attemptExpire = new Date(Date.now() + ORDER_TTL_MIN * 60 * 1000);

  // 建尝试行(allocated)——先落库,配合锁把账号从并发分配中排除
  const [attIns] = await pool.execute(
    `INSERT INTO gateway_deposit_attempts
       (deposit_order_id, attempt_no, fee_mode, customer_mobile,
        cashout_amount, cashout_fee_rate, cashout_fee, customer_pay_amount, credited_amount,
        merchant_fee_rate, merchant_fee, settle_amount,
        gpo_account_id, status, allocation_policy, allocation_fallback_reason,
        receiver_region, account_region, region_match, expires_at)
     VALUES (?,?,?,?, ?,?,?,?,?, ?,?,?, ?, 'allocated', ?,?, ?,?,?, ?)`,
    [fresh.id, attemptNo, feeMode, fresh.customer_mobile,
     amt.cashout_amount, amt.cashout_fee_rate, amt.cashout_fee, amt.customer_pay_amount, amt.credited_amount,
     amt.merchant_fee_rate, amt.merchant_fee, amt.settle_amount,
     alloc.accountId, alloc.policy, alloc.fallbackReason,
     depositAcct?.region_key || null, alloc.accountRegion || null, alloc.regionMatch ? 1 : 0, attemptExpire]
  );
  const attemptId = attIns.insertId;

  await pool.execute(`UPDATE gateway_deposit_orders SET status='processing', fee_mode=? WHERE id=?`, [feeMode, fresh.id]);
  await writeLog(pool, fresh.id, 'attempt_start',
    `Attempt #${attemptNo} account#${alloc.accountId} policy=${alloc.policy} cashout=${amt.cashout_amount}`,
    { attempt_id: attemptId, allocation: alloc, amounts: amt }, 'customer');

  // 发起底层 Pa Cash Out
  let result;
  try {
    result = await protocolCashout.submitCashoutForAccount(alloc.accountId, {
      customerMobile: fresh.customer_mobile,
      amount: amt.cashout_amount,
      accountName: cashoutName,
    }, {}, stages);
  } catch (err) {
    logStages(fresh, attemptId, alloc.accountId, stages, t0, 'failed');
    // 提交超时 ≠ 未提交:GPO 可能已受理并向客户发出 CASHOUT 请求短信。此时不能退回
    // created 放行重试(那会换账号再发一笔 → 同卡同金额双请求双扣)。保留尝试为
    // waiting_sms + 落 processing 手动单(带 deposit 溯源),交给底层订单同步确认成败;
    // 锁也保留,由订单终态释放。
    if (isGpoOrderTimeout(err)) {
      let ph = null;
      try {
        ph = await manualTransfers.saveManualTransfer(pool, {
          protocolAccountId: alloc.accountId,
          orderNo: null,
          receiverNo: fresh.customer_mobile,
          receiverName: cashoutName,
          amount: amt.cashout_amount,
          fee: amt.cashout_fee,
          total: Math.round((amt.cashout_amount + amt.cashout_fee) * 100) / 100,
          status: 'processing',
          receipt: {
            _type: 'cashout', productName: 'GCASHOUT',
            timeout: true, message: String(err.message || '').slice(0, 300),
            source_type: 'gateway_deposit',
            deposit_order_no: fresh.order_no, deposit_order_id: fresh.id,
            deposit_attempt_id: attemptId,
            merchant_id: fresh.merchant_id, merchant_order_no: fresh.merchant_order_no,
            fee_mode: feeMode, credited_amount: amt.credited_amount,
          },
          operatorUserId: null,
        });
      } catch (e2) { console.error('[deposit] timeout placeholder save failed:', e2.message); }
      await pool.execute(
        `UPDATE gateway_deposit_attempts
            SET status='waiting_sms', manual_transfer_id=?, submitted_at=NOW(), failure_reason=?
          WHERE id=?`,
        [ph?.id || null, `SUBMIT_UNCONFIRMED: ${String(err.message || '').slice(0, 300)}`, attemptId]
      );
      await pool.execute(`UPDATE gateway_deposit_orders SET status='waiting_sms' WHERE id=? AND status='processing'`, [fresh.id]);
      await writeLog(pool, fresh.id, 'cashout_submitted',
        'Pa Cash Out submit timed out — kept as waiting_sms for reconciliation (may have gone through)',
        { attempt_id: attemptId, manual_transfer_id: ph?.id || null }, 'system');
      if (ph?.id) startFastConfirm(alloc.accountId, ph.id);
      const [[uo]] = await pool.execute(`SELECT * FROM gateway_deposit_orders WHERE id=?`, [fresh.id]);
      return { order: uo, attemptId, amounts: amt, gpoOrderNo: null, unconfirmed: true };
    }

    const reason = err.body ? JSON.stringify(err.body).slice(0, 480) : (err.message || 'submit failed');
    await pool.execute(
      `UPDATE gateway_deposit_attempts SET status='failed', failure_code=?, failure_reason=? WHERE id=?`,
      ['SUBMIT_FAILED', reason, attemptId]
    );
    // 回退订单到可再试状态,释放锁
    await pool.execute(`UPDATE gateway_deposit_orders SET status='created' WHERE id=? AND status='processing'`, [fresh.id]);
    await accountLock.release(lockRef, fresh.id, 'submit_failed').catch(() => {});
    await writeLog(pool, fresh.id, 'submit_failed', `Pa Cash Out submit failed: ${reason}`, { attempt_id: attemptId }, 'system');
    throw new DepositError('SUBMIT_FAILED', 'Payment could not be submitted, please try again', 503);
  }

  // 落底层手动订单(带 deposit 溯源,防被 GCash 内充认领器误领)
  const orderNoGpo = result?.orderNo || result?.order_no || null;
  const st = String(result?.status || result?.orderStatus || '').toLowerCase();
  const isCompleted = ['completed', 'success', 'done', '1'].includes(st);

  let savedTransfer = null;
  try {
    savedTransfer = await manualTransfers.saveManualTransfer(pool, {
      protocolAccountId: alloc.accountId,
      orderNo: orderNoGpo,
      receiverNo: fresh.customer_mobile,
      receiverName: cashoutName,
      amount: amt.cashout_amount,
      fee: amt.cashout_fee,
      total: Math.round((amt.cashout_amount + amt.cashout_fee) * 100) / 100,
      status: isCompleted ? 'success' : 'processing',
      receipt: {
        ...result,
        _type: 'cashout',
        productName: 'GCASHOUT',
        source_type: 'gateway_deposit',
        deposit_order_no: fresh.order_no,
        deposit_order_id: fresh.id,
        deposit_attempt_id: attemptId,
        merchant_id: fresh.merchant_id,
        merchant_order_no: fresh.merchant_order_no,
        fee_mode: feeMode,
        credited_amount: amt.credited_amount,
      },
      operatorUserId: null,
    });
  } catch (e) {
    console.error('[deposit] saveManualTransfer failed:', e.message);
  }

  await pool.execute(
    `UPDATE gateway_deposit_attempts
        SET status=?, manual_transfer_id=?, cashout_order_no=?, submitted_at=NOW()
      WHERE id=?`,
    [isCompleted ? 'success' : 'waiting_sms', savedTransfer?.id || null, orderNoGpo, attemptId]
  );
  await pool.execute(`UPDATE gateway_deposit_orders SET status='waiting_sms' WHERE id=? AND status='processing'`, [fresh.id]);
  await writeLog(pool, fresh.id, 'cashout_submitted',
    `Pa Cash Out submitted order=${orderNoGpo || 'n/a'} status=${st || 'pending'}`,
    { attempt_id: attemptId, manual_transfer_id: savedTransfer?.id || null, gpo_order_no: orderNoGpo }, 'system');

  // 立即完成(少见)→ 结算协议账号余额,并经 hook 触发代收上分
  if (isCompleted && savedTransfer?.id) {
    await manualTransfers.creditCashOutSuccess(pool, savedTransfer.id).catch(e => console.error('[deposit] immediate credit failed:', e.message));
  }
  // 未即时完成:趁提交会话还热,短周期轮询查收(严格闸门也靠底层订单确认放行)
  logStages(fresh, attemptId, alloc.accountId, stages, t0, 'submitted');

  if (savedTransfer?.id && !isCompleted) startFastConfirm(alloc.accountId, savedTransfer.id);

  const [[updatedOrder]] = await pool.execute(`SELECT * FROM gateway_deposit_orders WHERE id=?`, [fresh.id]);
  return { order: updatedOrder, attemptId, amounts: amt, gpoOrderNo: orderNoGpo };
}

// ── 标成功(唯一幂等入口) ────────────────────────────────────────────────────
async function markDepositSuccess(orderId, { via = 'manual', actor = null, attemptId = null, reason = null } = {}) {
  const conn = await pool.getConnection();
  let committed = false;
  let releaseRef = null;
  try {
    await conn.beginTransaction();
    const [[order]] = await conn.execute(`SELECT * FROM gateway_deposit_orders WHERE id=? FOR UPDATE`, [orderId]);
    if (!order) { await conn.rollback(); return { ok: false, notFound: true }; }
    if (order.status === 'success') { await conn.rollback(); return { ok: true, already: true }; }

    // 取一条尝试作为金额快照来源:优先成功尝试,否则最近一条在途/任意
    const [[att]] = attemptId
      ? await conn.execute('SELECT * FROM gateway_deposit_attempts WHERE id=? AND deposit_order_id=? FOR UPDATE', [attemptId, orderId])
      : await conn.execute(
        `SELECT * FROM gateway_deposit_attempts
          WHERE deposit_order_id=?
          ORDER BY (status='success') DESC,
                   FIELD(status,'processing','waiting_sms','cashout_submitted','allocated') DESC,
                   id DESC
          LIMIT 1`, [orderId]
      );
    if (!att) { await conn.rollback(); throw new DepositError('NO_ATTEMPT', 'No attempt to settle'); }
    const proof = via === 'test' ? { ok: true, orderNo: att.cashout_order_no } : await evidence.inspect(conn, att);
    if (!proof.ok) {
      if (proof.code !== 'AWAITING_EVIDENCE') await evidence.recordIssue(conn, orderId, att.id, proof.code, 'Official evidence does not support settlement');
      await conn.commit();
      return { ok: false, pending: true, code: proof.code };
    }

    // 快照金额到订单
    await conn.execute(
      `UPDATE gateway_deposit_orders
          SET status='success', paid_at=NOW(),
              fee_mode=?, cashout_amount=?, cashout_fee=?, customer_pay_amount=?,
              credited_amount=?, merchant_fee=?, settle_amount=?,
              notify_status = IF(notify_url IS NULL OR notify_url='', 'none', 'pending')
        WHERE id=?`,
      [att.fee_mode, att.cashout_amount, att.cashout_fee, att.customer_pay_amount,
       att.credited_amount, att.merchant_fee, att.settle_amount, orderId]
    );
    // 转终态时把失败字段清掉。order#9 被救成 success 之后,它的 attempt 上还留着
    // failure_code='EXPIRED' / failure_reason='Order expired' —— 同一行同时说「成功」
    // 和「因过期失败」,事后查问题的人会被它误导。
    await conn.execute(
      `UPDATE gateway_deposit_attempts
          SET status='success', paid_at=NOW(), failure_code=NULL, failure_reason=NULL
        WHERE id=?`, [att.id]);

    // 商户余额上分 + 账本(uk_ref 幂等)
    const orderForCredit = {
      ...order,
      credited_amount: att.credited_amount,
      merchant_fee: att.merchant_fee,
      settle_amount: att.settle_amount,
    };
    await creditDeposit(conn, orderForCredit);

    // 更新存款账号成功统计 / 最近成功账号
    if (order.deposit_account_id) {
      await conn.execute(
        `UPDATE gateway_deposit_accounts
            SET success_count = success_count + 1, last_success_at = NOW(),
                last_success_gpo_account_id = COALESCE(?, last_success_gpo_account_id)
          WHERE id=?`,
        [att.gpo_account_id || null, order.deposit_account_id]
      ).catch(() => {});
    }

    await writeLog(conn, orderId, 'success', `Deposit marked success via ${via}`,
      { attempt_id: att.id, gpo_account_id: att.gpo_account_id, settle_amount: att.settle_amount, reason: reason || null }, via === 'manual' ? 'admin' : 'system', actor);

    await callbacks.enqueue(conn, orderId, `success:${orderId}`);
    // 真的上分了,这笔就不用人看了。注意上面证据不足那条路是 return,走不到这里 ——
    // 只有确实结清才关 issue。
    await resolveOpenIssues(conn, orderId, `auto-resolved: settled via ${via}`);
    await conn.commit();
    committed = true;
    releaseRef = att.gpo_account_id ? depositAllocation.lockRefForAccount(att.gpo_account_id) : null;
  } catch (e) {
    await conn.rollback().catch(() => {});
    throw e;
  } finally {
    conn.release();
  }

  // 提交后:释放锁 + 回调
  if (releaseRef) await accountLock.release(releaseRef, orderId, 'deposit_success').catch(() => {});
  fireCallback(orderId).catch(() => {});
  return { ok: true, credited: true };
}

// ── 内部:商户上分 + 账本 ────────────────────────────────────────────────────
async function creditDeposit(conn, order) {
  const credited = Number(order.credited_amount || 0);
  const settle = order.settle_amount != null
    ? Number(order.settle_amount)
    : Math.round((credited - Number(order.merchant_fee || 0)) * 100) / 100;
  if (!(settle > 0)) return; // 无可上分金额

  const currency = order.currency || 'PHP';
  const [[bal]] = await conn.execute(
    `SELECT available_balance FROM gateway_merchant_balances WHERE merchant_id=? AND currency=? FOR UPDATE`,
    [order.merchant_id, currency]
  );
  const before = bal ? Number(bal.available_balance) : 0;
  const after = Math.round((before + settle) * 100) / 100;
  if (bal) {
    await conn.execute(`UPDATE gateway_merchant_balances SET available_balance=? WHERE merchant_id=? AND currency=?`,
      [after, order.merchant_id, currency]);
  } else {
    await conn.execute(`INSERT INTO gateway_merchant_balances (merchant_id, currency, available_balance) VALUES (?,?,?)`,
      [order.merchant_id, currency, after]);
  }
  try {
    await conn.execute(
      `INSERT INTO gateway_merchant_balance_logs
         (merchant_id, currency, change_type, amount, balance_before, balance_after, ref_type, ref_id, ref_no, remark)
       VALUES (?,?,'deposit_success',?,?,?,'deposit_order',?,?,?)`,
      [order.merchant_id, currency, settle, before, after, order.id, order.order_no,
       `代收上分 ${order.order_no} (credited ${credited}, settle ${settle})`]
    );
  } catch (e) {
    if (e.code === 'ER_DUP_ENTRY') return; // 已上分过 → 幂等 no-op
    throw e;
  }
}

// ── 失败 / 过期 / 取消 / 重试 ────────────────────────────────────────────────
/**
 * @param {string[]} [fromTerminal] 允许从这些**终态**再往下走的白名单。默认空 ——
 *   终态就是终态。唯一的例外是 'manual':它名义上是终态,实际是「等人看」,而上游
 *   之后完全可能给出真正的终态。对账作业拿到上游证据时要能把它收口,否则一笔单
 *   进了 manual 就再没有任何东西会看它(见 reconcileManualOrders)。
 */
async function _terminate(orderId, newStatus, { code, reason, actor, allowFrom, fromTerminal } = {}) {
  const conn = await pool.getConnection();
  let releaseRef = null;
  let didChange = false;
  try {
    await conn.beginTransaction();
    const [[order]] = await conn.execute(`SELECT * FROM gateway_deposit_orders WHERE id=? FOR UPDATE`, [orderId]);
    if (!order) { await conn.rollback(); return { ok: false, notFound: true }; }
    const reopening = Array.isArray(fromTerminal) && fromTerminal.includes(order.status);
    if (TERMINAL.includes(order.status) && !reopening) { await conn.rollback(); return { ok: true, already: true, status: order.status }; }
    if (allowFrom && !allowFrom.includes(order.status)) { await conn.rollback(); throw new DepositError('BAD_STATE', `Cannot ${newStatus} from ${order.status}`); }

    const [[att]] = await conn.execute(
      `SELECT * FROM gateway_deposit_attempts WHERE deposit_order_id=? ORDER BY id DESC LIMIT 1`, [orderId]
    );
    const notifyClause = (newStatus === 'failed' || newStatus === 'expired')
      ? `, notify_status = IF(notify_url IS NULL OR notify_url='', 'none', 'pending')` : '';
    await conn.execute(`UPDATE gateway_deposit_orders SET status=?${notifyClause} WHERE id=?`, [newStatus, orderId]);

    if (att && IN_FLIGHT_ATTEMPT.includes(att.status)) {
      const attStatus = newStatus === 'manual' ? att.status : (newStatus === 'cancelled' ? 'cancelled' : (newStatus === 'expired' ? 'expired' : 'failed'));
      await conn.execute(
        `UPDATE gateway_deposit_attempts SET status=?, failure_code=COALESCE(?, failure_code), failure_reason=COALESCE(?, failure_reason) WHERE id=?`,
        [attStatus, code || null, reason || null, att.id]
      );
    }
    if (att?.gpo_account_id) releaseRef = depositAllocation.lockRefForAccount(att.gpo_account_id);

    await writeLog(conn, orderId, newStatus, reason || `Order ${newStatus}`, { code: code || null }, actor ? 'admin' : 'system', actor);
    if (['failed','expired','cancelled'].includes(newStatus)) await callbacks.enqueue(conn, orderId, `${newStatus}:${orderId}`);

    // 转 manual = 「这笔要人看」。以前只有 markDepositSuccess 证据不足那条路会写
    // gateway_deposit_issues,CANCEL_AFTER_SUBMIT / LATE_SUCCESS / CONFIRM_TIMEOUT
    // 三条路一条都不写 —— 表建好了 0 行,后台无从知道该看哪一笔。载体建好了没人用,
    // 等于没建。同事务内写,和状态一起成立或一起不成立。
    if (newStatus === 'manual' && att?.id) {
      await evidence.recordIssue(conn, orderId, att.id, code || 'MANUAL_REVIEW',
        reason || 'Order moved to manual review');
    }
    // 反过来:manual 被上游证据收口成真正的终态时,把它名下未处理的 issue 一并关掉,
    // 否则「待复核」里全是早就了结的条目,没人会再信它。
    if (reopening) {
      await resolveOpenIssues(conn, orderId, `auto-resolved: order ${newStatus}${code ? ` (${code})` : ''}`);
    }
    await conn.commit();
    didChange = true;
  } catch (e) {
    await conn.rollback().catch(() => {});
    throw e;
  } finally {
    conn.release();
  }

  if (releaseRef) await accountLock.release(releaseRef, orderId, `deposit_${newStatus}`).catch(() => {});
  if (didChange && (newStatus === 'failed' || newStatus === 'expired')) fireCallback(orderId).catch(() => {});
  return { ok: true, status: newStatus };
}

async function markFailed(orderId, { code = 'FAILED', reason = null, actor = null, fromTerminal } = {}) {
  return _terminate(orderId, 'failed', { code, reason, actor, fromTerminal });
}

/** 关掉一笔订单名下所有未处理的 issue。调用方自带事务连接。 */
async function resolveOpenIssues(conn, orderId, resolution) {
  await conn.execute(
    `UPDATE gateway_deposit_issues
        SET resolved_at = NOW(), resolved_by = 'system', resolution = ?
      WHERE order_id = ? AND resolved_at IS NULL`,
    [String(resolution || 'auto-resolved').slice(0, 512), orderId]
  );
}
/** 转人工复核(§15.2 过期后底层却成功 / §15.3 取消后已出款)。不自动上分。 */
async function markManual(orderId, { code = 'MANUAL_REVIEW', reason = null, actor = null } = {}) {
  return _terminate(orderId, 'manual', { code, reason, actor });
}
/**
 * 把「已提交给 GPO、上游未给终态」的订单移到独立的在途状态 confirming。
 *
 * 只有真的提交过才允许(有 cashout_order_no,或提交已超时但可能已受理 —— 那种同样
 * 不能判失败)。没提交过的单该过期就过期,那是正常业务规则。
 * 幂等:已经在 confirming / 已终态都直接返回。
 */
async function markConfirming(orderId, { reason = 'Cash-out submitted — waiting for the upstream result' } = {}) {
  const conn = await pool.getConnection();
  try {
    await conn.beginTransaction();
    const [[order]] = await conn.execute(`SELECT * FROM gateway_deposit_orders WHERE id=? FOR UPDATE`, [orderId]);
    if (!order) { await conn.rollback(); return { ok: false, notFound: true }; }
    if (TERMINAL.includes(order.status)) { await conn.rollback(); return { ok: true, already: true, status: order.status }; }
    if (order.status === CONFIRMING) { await conn.rollback(); return { ok: true, already: true, status: CONFIRMING }; }

    const [[att]] = await conn.execute(
      `SELECT * FROM gateway_deposit_attempts WHERE deposit_order_id=? ORDER BY id DESC LIMIT 1`, [orderId]
    );
    if (!isSubmitted(att)) { await conn.rollback(); return { ok: false, notSubmitted: true }; }

    await conn.execute(`UPDATE gateway_deposit_orders SET status=?, confirming_at=COALESCE(confirming_at, NOW()) WHERE id=?`, [CONFIRMING, orderId]);
    await conn.execute(`UPDATE gateway_deposit_attempts SET status=? WHERE id=? AND status IN ('cashout_submitted','waiting_sms','processing')`, [CONFIRMING, att.id]);
    await writeLog(conn, orderId, CONFIRMING, reason,
      { attempt_id: att.id, cashout_order_no: att.cashout_order_no || null }, 'system');
    await conn.commit();
  } catch (e) {
    await conn.rollback().catch(() => {});
    throw e;
  } finally {
    conn.release();
  }
  return { ok: true, status: CONFIRMING };
}

/**
 * 这笔尝试是不是已经把钱推给 GPO 了。
 * cashout_order_no 有值 = 确定提交过;submitted_at 有值但没单号 = 提交请求超时,
 * GPO 可能已受理 —— 同样**不能**当成没提交。
 */
function isSubmitted(att) {
  return !!att && SUBMITTED_OR_LATER.includes(att.status) && (!!att.cashout_order_no || !!att.submitted_at);
}

/**
 * 客户支付窗口到期。**只对没提交出款的单生效** —— 已经提交的走 confirming,
 * 因为「客户还能不能付」和「上游交易跟没跟完」是两件事,不能共用一个到期判定。
 */
async function expireOrder(orderId) {
  const att = await getActiveAttempt(orderId);
  if (isSubmitted(att)) {
    const r = await markConfirming(orderId, { reason: 'Payment window closed while the cash-out was still in flight — not a failure' });
    if (r.ok) return { ok: true, status: r.status || CONFIRMING };
  }
  return _terminate(orderId, 'expired', { code: 'EXPIRED', reason: 'Order expired' });
}
async function cancelOrder(order) {
  const id = order.id || order;
  const fresh = await pool.execute(`SELECT status FROM gateway_deposit_orders WHERE id=?`, [id]).then(([r]) => r[0]);
  // confirming = 已提交、等上游;manual = 已经在等人看。两者都不接受再点取消 ——
  // 客户点了会以为「没付成」,转头再付一次。manual 走到这里本来也会被
  // _terminate 的 TERMINAL 判断静默吞掉返回 already:true,行为上没坏,
  // 但入口校验应该说实话。
  if (fresh?.status === CONFIRMING || fresh?.status === 'manual') {
    throw new DepositError('IN_FLIGHT',
      'Your payment has been submitted and is being confirmed. Please do not pay again.', 409);
  }
  const att = await getActiveAttempt(id);
  // §15.3 已发起底层出款后取消 → 转人工复核(款可能已在途),否则直接取消。
  //
  // 判据用 isSubmitted 而不是只看 cashout_order_no:提交请求超时的那种
  // (submitted_at 有值、没拿到单号)GPO 可能已受理,同样不能对客户说
  // 「已取消,未扣款」—— 那句话比一个转圈严重得多。
  if (isSubmitted(att)) {
    return _terminate(id, 'manual', { code: 'CANCEL_AFTER_SUBMIT', reason: 'Customer cancelled after cash-out submitted — needs review' });
  }
  return _terminate(id, 'cancelled', { code: 'CANCELLED', reason: 'Customer cancelled' });
}

/**
 * 后台重新分配/重发(运营用):把一笔卡住或失败的订单重开 → 立即用同一付款模式
 * 重新分配协议账号、重发底层 Pa Cash Out。不需要客户参与。已成功的订单拒绝。
 * @param {number} orderId
 * @param {{actor?:string, feeMode?:string}} opts
 * @returns {Promise<{ok:boolean, order?:object, attemptId?:number}>}
 */
async function redispatch(orderId, { actor = null, feeMode = null, force = false } = {}) {
  const conn = await pool.getConnection();
  let releaseRef = null;
  let feeModeResolved = feeMode;
  try {
    await conn.beginTransaction();
    const [[o]] = await conn.execute(`SELECT * FROM gateway_deposit_orders WHERE id=? FOR UPDATE`, [orderId]);
    if (!o) { await conn.rollback(); return { ok: false, notFound: true }; }
    if (o.environment === 'sandbox') { await conn.rollback(); throw new DepositError('SANDBOX', '沙盒测试单不可重派,请用「模拟成功/模拟失败」'); }
    if (o.status === 'success') { await conn.rollback(); throw new DepositError('BAD_STATE', 'Order already succeeded'); }
    if (!o.customer_mobile) { await conn.rollback(); throw new DepositError('NO_MOBILE', 'Order has no customer mobile'); }

    // 付款模式:显式 > 订单 > 最近一笔尝试 > full_credit
    if (!feeModeResolved) feeModeResolved = o.fee_mode;
    const [[lastAtt]] = await conn.execute(
      `SELECT id, status, fee_mode, gpo_account_id, submitted_at FROM gateway_deposit_attempts WHERE deposit_order_id=? ORDER BY id DESC LIMIT 1`, [orderId]
    );
    // 上一尝试仍在确认窗内 → 默认拒绝重派,防同卡双请求双扣;运营确认后可 force 强制。
    if (!force && inConfirmWindow(lastAtt)) {
      await conn.rollback();
      throw new DepositError('CONFIRM_WINDOW',
        `上一笔出款请求仍在确认窗口内(约${CASHOUT_CONFIRM_WINDOW_MIN}分钟,客户可能正要回复短信),强制重发可能造成重复扣款`, 409);
    }
    if (!feeModeResolved) feeModeResolved = lastAtt?.fee_mode;
    if (!feeModeResolved) feeModeResolved = 'full_credit';

    // 结束残留在途尝试 + 释放锁
    if (lastAtt && IN_FLIGHT_ATTEMPT.includes(lastAtt.status)) {
      await conn.execute(`UPDATE gateway_deposit_attempts SET status='failed', failure_code='REDISPATCH', failure_reason='Superseded by admin re-dispatch' WHERE id=?`, [lastAtt.id]);
      if (lastAtt.gpo_account_id) releaseRef = depositAllocation.lockRefForAccount(lastAtt.gpo_account_id);
    }
    // 重开:回到 created 并续期(否则 startAttempt 会因过期拒绝)
    const newExpiry = new Date(Date.now() + ORDER_TTL_MIN * 60 * 1000);
    await conn.execute(`UPDATE gateway_deposit_orders SET status='created', expired_at=? WHERE id=?`, [newExpiry, orderId]);
    await writeLog(conn, orderId, 'redispatch', `Admin re-dispatch (fee_mode=${feeModeResolved})`, { fee_mode: feeModeResolved }, actor ? 'admin' : 'system', actor);
    await conn.commit();
  } catch (e) {
    await conn.rollback().catch(() => {});
    throw e;
  } finally {
    conn.release();
  }
  if (releaseRef) await accountLock.release(releaseRef, orderId, 'deposit_redispatch').catch(() => {});

  // 重新分配 + 重发(复用 startAttempt 的完整链路;失败(如无可用账号)向上抛)
  const [[oNo]] = await pool.execute(`SELECT order_no FROM gateway_deposit_orders WHERE id=?`, [orderId]);
  const fresh = await getByOrderNo(oNo.order_no);
  return await startAttempt(fresh, feeModeResolved);
}

/** 重试:回到 created(choose),释放锁,标残留在途尝试为 failed。仅非终态成功时允许。 */
async function retry(order) {
  const id = order.id || order;
  const conn = await pool.getConnection();
  let releaseRef = null;
  try {
    await conn.beginTransaction();
    const [[o]] = await conn.execute(`SELECT * FROM gateway_deposit_orders WHERE id=? FOR UPDATE`, [id]);
    if (!o) { await conn.rollback(); return { ok: false, notFound: true }; }
    if (o.status === 'success') { await conn.rollback(); throw new DepositError('BAD_STATE', 'Order already succeeded'); }
    // 在途期间不给任何重试入口:钱已经推给 GPO 了,再开一笔就是第二次扣款。
    if (o.status === CONFIRMING) {
      await conn.rollback();
      throw new DepositError('IN_FLIGHT',
        'Your payment has been submitted and is being confirmed. Please do not pay again.', 409);
    }
    if (o.expired_at && new Date(o.expired_at) < new Date()) { await conn.rollback(); throw new DepositError('EXPIRED', 'Order expired'); }

    const [[att]] = await conn.execute(`SELECT * FROM gateway_deposit_attempts WHERE deposit_order_id=? ORDER BY id DESC LIMIT 1`, [id]);
    // 已提交的出款请求仍在确认窗内 → 禁止作废重发(客户可能马上回复旧短信;
    // 此刻重开会换账号再发一笔,同卡同金额双请求 → 双扣)。窗口过后才允许重试。
    if (inConfirmWindow(att)) {
      await conn.rollback();
      throw new DepositError('CONFIRM_WINDOW',
        'Previous payment request is still awaiting confirmation. Please reply to the SMS you received, or retry in a few minutes.', 429);
    }
    if (att && IN_FLIGHT_ATTEMPT.includes(att.status)) {
      await conn.execute(`UPDATE gateway_deposit_attempts SET status='failed', failure_code='RETRY', failure_reason='Superseded by retry' WHERE id=?`, [att.id]);
      if (att.gpo_account_id) releaseRef = depositAllocation.lockRefForAccount(att.gpo_account_id);
    }
    await conn.execute(`UPDATE gateway_deposit_orders SET status='created' WHERE id=?`, [id]);
    await writeLog(conn, id, 'retry', 'Customer retry — reset to choose', null, 'customer');
    await conn.commit();
  } catch (e) {
    await conn.rollback().catch(() => {});
    throw e;
  } finally {
    conn.release();
  }
  if (releaseRef) await accountLock.release(releaseRef, id, 'deposit_retry').catch(() => {});
  return { ok: true, status: 'created' };
}

// ── 商户回调(签名 + 落库 notify_status/notify_count/notify_last_error) ────────
function _post(url, payload) {
  const ssrfErr = validateNotifyUrl(url);
  if (ssrfErr) return Promise.resolve({ status: 0, body: `unsafe url: ${ssrfErr}` });
  const data = JSON.stringify(payload);
  let parsed;
  try { parsed = new URL(url); } catch { return Promise.resolve({ status: 0, body: 'invalid url' }); }
  const lib = parsed.protocol === 'https:' ? https : http;
  return new Promise((resolve) => {
    const rq = lib.request({
      hostname: parsed.hostname,
      port: parsed.port || (parsed.protocol === 'https:' ? 443 : 80),
      path: parsed.pathname + parsed.search,
      method: 'POST',
      headers: { 'Content-Type': 'application/json', 'Content-Length': Buffer.byteLength(data) },
    }, (rs) => { let b = ''; rs.on('data', c => b += c); rs.on('end', () => resolve({ status: rs.statusCode, body: b })); });
    rq.on('error', (e) => resolve({ status: 0, body: e.message }));
    rq.setTimeout(12000, () => { rq.destroy(); resolve({ status: 0, body: 'timeout' }); });
    rq.write(data); rq.end();
  });
}

function money2(v) { return (Math.round(Number(v || 0) * 100) / 100).toFixed(2); }

async function fireCallback(orderId) {
  return callbacks.sendForOrder(orderId, { force: true });
}

/** 回调重试(退避):notify_status pending/failed 且距上次更新有间隔的订单再发。 */
async function retryCallbacks(limit = 20, maxAttempts = 8) {
  return callbacks.retryDue(limit, maxAttempts);
}

/**
 * 代收数据概览(后台)。今日 + 全部的按状态计数、成功率、金额合计。
 * 时间窗按 Asia/Manila(+08:00)当日。
 */
async function stats() {
  const todayExpr = `CONVERT_TZ(created_at,'+00:00','+08:00') >= CONCAT(DATE(CONVERT_TZ(NOW(),'+00:00','+08:00')),' 00:00:00')`;
  const [[all]] = await pool.execute(
    `SELECT
        COUNT(*) AS total,
        SUM(status='success') AS success,
        SUM(status IN ('waiting_sms','processing','created','reviewing')) AS pending,
        SUM(status IN ('failed','expired','cancelled')) AS failed,
        SUM(status='manual') AS manual,
        COALESCE(SUM(CASE WHEN status='success' THEN settle_amount END),0) AS settle_sum,
        COALESCE(SUM(CASE WHEN status='success' THEN credited_amount END),0) AS credited_sum
       FROM gateway_deposit_orders`
  );
  const [[today]] = await pool.execute(
    `SELECT
        COUNT(*) AS total,
        SUM(status='success') AS success,
        SUM(status IN ('waiting_sms','processing','created','reviewing')) AS pending,
        SUM(status IN ('failed','expired','cancelled')) AS failed,
        SUM(status='manual') AS manual,
        COALESCE(SUM(CASE WHEN status='success' THEN settle_amount END),0) AS settle_sum,
        COALESCE(SUM(CASE WHEN status='success' THEN credited_amount END),0) AS credited_sum
       FROM gateway_deposit_orders WHERE ${todayExpr}`
  );
  const rate = (r) => { const done = Number(r.success) + Number(r.failed); return done > 0 ? Math.round((Number(r.success) / done) * 1000) / 10 : null; };
  const norm = (r) => ({
    total: Number(r.total || 0), success: Number(r.success || 0), pending: Number(r.pending || 0),
    failed: Number(r.failed || 0), manual: Number(r.manual || 0),
    settle_sum: Number(r.settle_sum || 0), credited_sum: Number(r.credited_sum || 0),
    success_rate: rate(r),
  });
  // 失败分析(近7天):按失败码、按失败最多的协议账号。用于定位问题账号/原因。
  const [byCode] = await pool.execute(
    `SELECT COALESCE(NULLIF(failure_code,''),'UNKNOWN') AS code, COUNT(*) AS n
       FROM gateway_deposit_attempts
      WHERE status='failed' AND created_at >= (NOW() - INTERVAL 7 DAY)
      GROUP BY code ORDER BY n DESC LIMIT 8`
  );
  const [byAccount] = await pool.execute(
    `SELECT a.gpo_account_id, pa.mobile_no, pa.gpo_code, COUNT(*) AS n
       FROM gateway_deposit_attempts a
       LEFT JOIN gpo_protocol_accounts pa ON pa.id = a.gpo_account_id
      WHERE a.status='failed' AND a.gpo_account_id IS NOT NULL AND a.created_at >= (NOW() - INTERVAL 7 DAY)
      GROUP BY a.gpo_account_id ORDER BY n DESC LIMIT 8`
  );
  const failures = {
    by_code: byCode.map(r => ({ code: r.code, count: Number(r.n) })),
    by_account: byAccount.map(r => ({ account_id: r.gpo_account_id, mobile: r.mobile_no, gpo_code: r.gpo_code, count: Number(r.n) })),
  };

  return { today: norm(today), all: norm(all), failures };
}

/**
 * 收据号 —— GPO 订单详情里的 orderNo,形如 "2607-245E-CDEA-614F"。
 * 这是这笔 Pa-Cash Out 在上游的唯一凭据,客服拿它就能查到整条记录
 * (金额 / 时间 / 状态 / 对方号码),所以放到成功页上给客户留底。
 *
 * 提交成功就有(startAttempt 落 cashout_order_no),不像短信 ref 那样只在
 * 走短信确认那条路时才存在。查不到就返回 null,页面整行不显示 —— 不编号。
 */
async function getReceiptRef(orderId) {
  const [rows] = await pool.execute(
    `SELECT cashout_order_no AS ref
       FROM gateway_deposit_attempts
      WHERE deposit_order_id=? AND cashout_order_no IS NOT NULL AND cashout_order_no <> ''
      ORDER BY (status='success') DESC, id DESC
      LIMIT 1`,
    [orderId]
  ).catch(() => [[]]);
  return rows[0]?.ref || null;
}

module.exports = {
  DepositError,
  normalizeMobile, last10,
  createOrder,
  getBySessionToken, getByOrderNo, getForMerchant, getDepositAccount, getActiveAttempt,
  getMerchant, getMerchantFeeRate, getReceiptRef,
  setCustomerMobile,
  startAttempt,
  markDepositSuccess,
  creditDeposit,
  markFailed, markManual, expireOrder, markConfirming, isSubmitted, cancelOrder, retry, redispatch,
  CONFIRMING, CONFIRM_MAX_MIN,
  fireCallback, retryCallbacks, stats,
  MIN_CASHOUT, ORDER_TTL_MIN, CASHOUT_CONFIRM_WINDOW_MIN,
};
