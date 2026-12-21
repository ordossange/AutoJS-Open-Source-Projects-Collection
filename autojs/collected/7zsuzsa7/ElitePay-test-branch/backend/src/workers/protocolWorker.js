'use strict';

/**
 * Protocol Worker — automatic task processing for GPO protocol bindings.
 *
 * Polls for pending payout tasks assigned to a cloud_phone_binding that has
 * gpo_device_id set (i.e. a full set of GeeLark device fingerprint was captured).
 * Uses the stored device params (device_id, lat, lng, app_version) to perform
 * protocol login and submit orders directly without any GeeLark UI automation.
 *
 * Start condition: PROTOCOL_WORKER_ENABLED=true in environment.
 * Poll interval:   PROTOCOL_WORKER_INTERVAL_MS (default 10 000ms).
 */

const db             = require('../config/db');
const vault          = require('../services/gateway/credentialVault.service');
const { getGpoCredentials }                  = require('../utils/gpoManagementApi');
const {
  executeTask: executeProtocolTask,
  clearSession,
  ensureSession,
  isSessionRejected,
  isProxyNetworkError,
} = require('../services/gpoProtocol.service');
const gpo = require('../providers/gpo/gpo-api.provider');
const { upsertOrders } = require('../services/gpoAccountOrders.service');
const { executeTask: executeMayaTask }       = require('../services/mayaProtocol.service');
const { resolveProxyForMobile, failoverProxyForAccount, releaseProxy } = require('../utils/proxyResolver');
const { transition: taskTransition }         = require('../services/taskTransition.service');
const { writeTaskLog }                       = require('../services/taskLogService');
const { withDeadlockRetry }                  = require('../utils/dbRetry');

const POLL_MS = Number(process.env.PROTOCOL_WORKER_INTERVAL_MS || 10_000);
const WORKER_CONCURRENCY = Math.max(1, Math.min(50, Number(process.env.PROTOCOL_WORKER_CONCURRENCY || 10)));
const lifecycle = require('../lifecycle');
const { SKIP_SQL: BREAKER_SKIP } = require('../services/gpoBreaker.service');

let _running        = false;
let _timer          = null;
let _startedAt      = null;
let _tasksProcessed = 0;
let _lastError      = null;
let _lastRunAt      = null;

// ── Task claim ────────────────────────────────────────────────────────────────

async function claimNextTask() {
  const conn = await db.getConnection();
  try {
    await conn.beginTransaction();

    const [[row]] = await conn.execute(
      `SELECT t.*,
              pa.id              AS protocol_account_id,
              pa.channel         AS account_channel,
              pa.gpo_code,
              pa.mobile_no       AS gpo_login_mobile,
              pa.gpo_session_token,
              pa.gpo_session_at,
              pa.gpo_region,
              pa.platform_balance,
              pa.last_real_balance,
              pa.min_balance,
              pa.mpin_enc,
              pa.mpin_iv,
              pa.mpin_tag,
              pa.min_interval_sec,
              pa.max_interval_sec,
              b.id               AS b_id,
              b.gpo_device_id,
              b.gpo_lat,
              b.gpo_lng,
              b.gpo_app_version,
              p.host AS proxy_host,
              p.port AS proxy_port,
              p.last_check_ok AS proxy_online
       FROM gateway_payout_tasks t
       JOIN gpo_protocol_accounts pa ON pa.id = t.protocol_account_id
       LEFT JOIN cloud_phone_bindings b
         ON b.protocol_account_id = pa.id AND b.status = 'active' AND b.gpo_device_id IS NOT NULL
       LEFT JOIN ip_proxies p ON p.id = pa.proxy_id
       WHERE t.status = 'pending'
         AND t.protocol_enabled = 1
         AND pa.status = 'active'
         AND (t.hold_until IS NULL OR t.hold_until <= NOW())
         AND ${BREAKER_SKIP}
         AND (pa.next_available_at IS NULL OR pa.next_available_at <= NOW())
         AND pa.last_real_balance IS NOT NULL
         AND (pa.last_real_balance - COALESCE(pa.min_balance, 0)) >= t.amount
         AND NOT EXISTS (
           SELECT 1
           FROM gateway_payout_tasks rt
           WHERE rt.protocol_account_id = t.protocol_account_id
             AND rt.status = 'running'
         )
         AND (pa.daily_amount_limit IS NULL OR pa.daily_amount_limit = 0 OR
              (SELECT COALESCE(SUM(td.amount), 0) FROM gateway_payout_tasks td
                WHERE td.protocol_account_id = pa.id AND td.status = 'success'
                  AND DATE(td.created_at) = CURDATE()) < pa.daily_amount_limit)
         AND (pa.daily_count_limit IS NULL OR pa.daily_count_limit = 0 OR
              (SELECT COUNT(*) FROM gateway_payout_tasks td
                WHERE td.protocol_account_id = pa.id AND td.status = 'success'
                  AND DATE(td.created_at) = CURDATE()) < pa.daily_count_limit)
       ORDER BY t.priority ASC, t.id ASC
       LIMIT 1 FOR UPDATE SKIP LOCKED`
    );

    if (!row) {
      await conn.commit();
      return null;
    }

    await conn.execute(
      `UPDATE gateway_payout_tasks
       SET status='running', claimed_at=NOW(), lock_version=lock_version+1, updated_at=NOW()
       WHERE id=?`,
      [row.id]
    );
    await writeTaskLog(conn, row.id, 'claimed', 'Claimed by protocol worker', null, 'system', null);
    await conn.commit();
    return row;
  } catch (e) {
    try { await conn.rollback(); } catch (_) {}
    throw e;
  } finally {
    conn.release();
  }
}

// ── T25-a 自动重试参数 ────────────────────────────────────────────────────────
// 上限 5:今天观测到的锁持有时长在 25 秒左右,5 次 × 45 秒 ≈ 3.75 分钟。
// 取这个数是因为它要同时满足两头 —— 够长,能盖住"同一个收款人连着来两三笔"这种正常情况;
// 又要短于 T25-b 的告警延迟能容忍的范围,否则一笔真卡住的单会被重试拖到很久之后才有人知道。
// 非法值回落默认(#23 那次 NaN 进 SQL 的教训:环境变量一律不能直接信)。
function positiveIntEnv(name, fallback) {
  const raw = process.env[name];
  const v = Number(raw);
  if (raw !== undefined && raw !== '' && !(Number.isFinite(v) && v > 0)) {
    console.warn(`[protocolWorker] ${name}="${raw}" is not a positive number — falling back to ${fallback}`);
  }
  return Number.isFinite(v) && v > 0 ? Math.floor(v) : fallback;
}
const LOCK_RETRY_MAX      = positiveIntEnv('PAYOUT_LOCK_RETRY_MAX', 5);
const LOCK_RETRY_DELAY_MS = positiveIntEnv('PAYOUT_LOCK_RETRY_DELAY_MS', 45_000);
// 上游不可用的退避重试。GPO 已经明说 "Please try again later" —— 照做,而且指数退避:
// 上游喊"稍后再试"的时候,重试打得越凶越糟。60s / 120s / 240s / 480s / 600s(封顶)。
const UPSTREAM_RETRY_MAX      = positiveIntEnv('PAYOUT_UPSTREAM_RETRY_MAX', 5);
const UPSTREAM_RETRY_BASE_MS  = positiveIntEnv('PAYOUT_UPSTREAM_RETRY_BASE_MS', 60_000);
const UPSTREAM_RETRY_CAP_MS   = positiveIntEnv('PAYOUT_UPSTREAM_RETRY_CAP_MS', 600_000);

/**
 * 被锁挡住之后:再试一次,还是转人工?
 * 单独抽出来是为了能直接断言"上限用完必须转人工" —— 兜底不能被自愈吃掉,
 * 而这条判断如果只存在于 processClaimed 中间,就只能靠构造一整条 GPO 调用链才测得到。
 */
function planLockRetry(taskRow) {
  const attempt = Number(taskRow && taskRow.auto_retry_count || 0) + 1;
  return attempt <= LOCK_RETRY_MAX
    ? { action: 'retry',  attempt, delayMs: LOCK_RETRY_DELAY_MS, max: LOCK_RETRY_MAX }
    : { action: 'manual', attempt, delayMs: 0,                   max: LOCK_RETRY_MAX };
}

/**
 * 上游说"稍后再试"之后:退避多久再来,还是转人工?
 * 和 planLockRetry 一样单独抽出来,好直接断言"上限用完必须转人工" ——
 * 自愈不能把兜底吃掉:上游要是一直不好,总得有人知道。
 *
 * 复用 auto_retry_count(和锁重试同一个计数器):它的含义是"这笔单已经被自动救过几次",
 * 两种自愈共享一个上限是有意的 —— 一笔被反复自动重试的单,不管因为什么,都该有人看一眼。
 */
function planUpstreamRetry(taskRow) {
  const attempt = Number(taskRow && taskRow.auto_retry_count || 0) + 1;
  if (attempt > UPSTREAM_RETRY_MAX) {
    return { action: 'manual', attempt, delayMs: 0, max: UPSTREAM_RETRY_MAX };
  }
  const delayMs = Math.min(UPSTREAM_RETRY_CAP_MS, UPSTREAM_RETRY_BASE_MS * (2 ** (attempt - 1)));
  return { action: 'retry', attempt, delayMs, max: UPSTREAM_RETRY_MAX };
}

// ── Process one task ──────────────────────────────────────────────────────────

async function processOne() {
  // 先占位再认领。排水中(进程收到 SIGTERM)begin() 返回 null,直接不认领 ——
  // 认领了就要向 GPO 提交,被 SIGKILL 打断会留下钱出了状态没更新的坏账。
  //
  // 为什么是"先占位"而不是"先查 isDraining()":认领是一次数据库往返,只查一次的话,
  // 一个已经越过检查、正卡在认领里的 processOne 会让 drain() 看到 inflight=0 立刻返回 done,
  // 而那笔任务在库里已经是 running。占位之后 drain() 会等它,窗口就没有了。
  const slot = lifecycle.begin('claiming a task');
  if (!slot) return false;

  let taskRow;
  try {
    // 测试钩子(仅测试用):把认领这一步人为拉长,用来构造"认领还没回来、排水已经开始"的时序。
    if (process.env.PROTOCOL_TEST_CLAIM_DELAY_MS) {
      await new Promise((r) => setTimeout(r, Number(process.env.PROTOCOL_TEST_CLAIM_DELAY_MS) || 0));
    }
    taskRow = await claimNextTask();
  } catch (e) {
    slot.end();
    console.error('[protocolWorker] claim error:', e.message);
    return false;
  }
  if (!taskRow) { slot.end(); return false; }

  // 认到了才知道任务号:换个名字,超时放弃时告警才点得出是哪一笔
  slot.label(`task#${taskRow.id} ${taskRow.task_no || ''}`.trim());
  try {
    return await processClaimed(taskRow);
  } finally {
    slot.end();
  }
}

async function processClaimed(taskRow) {
  const taskId = taskRow.id;
  const gpoCode = taskRow.gpo_code;

  // Resolve MPIN: local vault first, then GPO Management API as fallback
  let mpin = null;
  const mpinSource = { local: false, gpo: false };

  if (taskRow.mpin_enc) {
    try {
      const dec = vault.decrypt(taskRow.mpin_enc, taskRow.mpin_iv, taskRow.mpin_tag);
      if (dec?.mpin) { mpin = dec.mpin; mpinSource.local = true; }
    } catch { /* vault error — try GPO Management next */ }
  }

  if (!mpin && gpoCode) {
    const creds = await getGpoCredentials(gpoCode).catch(() => null);
    if (creds?.mpin) { mpin = creds.mpin; mpinSource.gpo = true; }
  }

  if (!mpin) {
    console.warn(`[protocolWorker] task#${taskId} — MPIN unavailable (no local MPIN, gpo_code=${gpoCode || 'none'}), reverting to manual`);
    await taskTransition({
      taskId,
      to:        'manual',
      message:   'MPIN not available — set it on the protocol account or configure GPO Management',
      actorType: 'system',
    }).catch(err => console.error(`[protocolWorker] task#${taskId} transition error:`, err.message));
    return true;
  }

  console.log(`[protocolWorker] task#${taskId} — MPIN source: ${mpinSource.local ? 'local' : 'gpo-management'}`);

  const isMaya = taskRow.account_channel === 'maya';

  let result;

  if (isMaya) {
    // Maya Direct API — no cloud phone, no device fingerprint needed
    const mayaAccount = {
      id:               taskRow.protocol_account_id,
      mobile_no:        taskRow.gpo_login_mobile,
      gpo_session_token: taskRow.gpo_session_token,
      gpo_session_at:   taskRow.gpo_session_at,
    };

    try {
      result = await executeMayaTask(mayaAccount, taskRow, mpin);
    } catch (err) {
      result = { status: 'manual', message: 'Maya protocol error: ' + err.message };
    }
  } else {
    // GPO/GCash Direct API — needs cloud phone device fingerprint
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

    try {
      result = await executeProtocolTask(binding, taskRow, mpin, proxy?.url || null);
    } catch (err) {
      result = { status: 'manual', message: 'Protocol error: ' + err.message };
    }
  }

  // ── T25-a:被收款人锁挡住 → 退回队列稍后再试,不惊动人 ─────────────────────
  // 这条路径在任何 GPO 调用之前就返回了,provider_order_id 为空、GPO 侧不存在这笔单,
  // 所以重试不可能造成重复付款(状态机里还有一道 provider_order_id 的守卫兜着)。
  if (result.status === 'lock_retry') {
    const plan = planLockRetry(taskRow);
    const attempt = plan.attempt;
    if (plan.action === 'retry') {
      await taskTransition({
        taskId,
        to:            'pending',
        from:          'running',
        requeueReason: 'account_lock',
        logAction:     'auto_retry_lock',   // 和人工 requeue 分开,便于事后统计谁救的
        message:       `自动重试 ${attempt}/${LOCK_RETRY_MAX}:${result.message}`,
        actorType:     'system',
        extras: {
          auto_retry_count: attempt,
          // 锁实测持有 25 秒左右;等它自然释放再回来,而不是立刻回队列和自己抢。
          hold_until:  new Date(Date.now() + plan.delayMs),
          hold_reason: 'account_lock_retry',
        },
      }).catch(err => console.error(`[protocolWorker] task#${taskId} auto-retry transition error:`, err.message));
      console.log(`[protocolWorker] task#${taskId} — account lock held, auto retry ${attempt}/${LOCK_RETRY_MAX} in ${plan.delayMs / 1000}s`);
      await applyOrderCooldown(taskRow);
      _tasksProcessed++;
      return true;
    }
    // 上限用完:说明这不是一次普通争抢(锁没被释放、或者同一个收款人被反复打单),
    // 这时必须转人工 —— 兜底不能被"自愈"吃掉。
    console.warn(`[protocolWorker] task#${taskId} — account lock still held after ${LOCK_RETRY_MAX} auto retries, going manual`);
    result = { status: 'manual', message: `${result.message}(已自动重试 ${LOCK_RETRY_MAX} 次仍被占用)` };
  }

  // 上游整体不可用,而且是在**提交出款之前**失败的(gpoProtocol 已经确认过阶段)。
  // 退回队列 + 退避,不烧成人工单:这是环境的临时状态,不是这一单的结局。
  // 安全性不靠这里 —— taskTransition 在状态机里强制校验 provider_order_id 为空。
  if (result.status === 'upstream_retry') {
    const plan = planUpstreamRetry(taskRow);
    if (plan.action === 'retry') {
      await taskTransition({
        taskId,
        to:            'pending',
        from:          'running',
        requeueReason: 'upstream_unavailable',
        logAction:     'auto_retry_upstream',
        message:       `上游暂时不可用,自动重试 ${plan.attempt}/${UPSTREAM_RETRY_MAX}(${Math.round(plan.delayMs / 1000)}s 后)`,
        actorType:     'system',
        extras: {
          auto_retry_count: plan.attempt,
          hold_until:  new Date(Date.now() + plan.delayMs),
          hold_reason: 'upstream_unavailable_retry',
        },
      }).catch(err => console.error(`[protocolWorker] task#${taskId} upstream-retry transition error:`, err.message));
      console.warn(`[protocolWorker] task#${taskId} — GPO 上游暂时不可用,退回队列,${Math.round(plan.delayMs / 1000)}s 后重试 ${plan.attempt}/${UPSTREAM_RETRY_MAX}`);
      _tasksProcessed++;
      return true;
    }
    // 上限用完:上游一直没好,这时候才该喊人。
    console.warn(`[protocolWorker] task#${taskId} — GPO 上游在 ${UPSTREAM_RETRY_MAX} 次退避重试后仍不可用,转人工`);
    result = { status: 'manual', message: `${result.message}(已退避重试 ${UPSTREAM_RETRY_MAX} 次,上游持续不可用)` };
  }

  if (result.status === 'manual') {
    const rawReason = result.message;                              // 底层原始错误
    const shortReason = classifyManualReason(rawReason);           // 一句话原因(群通知/任务状态/商户可见)
    const detail = buildManualFailureMessage(taskRow, rawReason);  // 完整诊断(仅任务日志)
    result.message = shortReason;                                  // 任务状态 = 简短原因,不泄露内部诊断
    await writeTaskLog(db, taskId, 'manual_failure_detail', detail, {
      protocol_account_id: taskRow.protocol_account_id,
      gpo_code: taskRow.gpo_code,
      gpo_mobile: taskRow.gpo_login_mobile,
      account_channel: taskRow.account_channel,
      receiver_region: taskRow.receiver_region,
      account_region: taskRow.gpo_region,
      amount: taskRow.amount,
      platform_balance: taskRow.platform_balance,
      last_real_balance: taskRow.last_real_balance,
      min_balance: taskRow.min_balance,
      gpo_session_at: taskRow.gpo_session_at,
      binding_id: taskRow.b_id,
      gpo_device_id: taskRow.gpo_device_id,
      proxy: {
        host: taskRow.proxy_host,
        port: taskRow.proxy_port,
        online: taskRow.proxy_online,
      },
      reason: detail,
    }, 'system', null).catch(err => console.error(`[protocolWorker] task#${taskId} detail log error:`, err.message));
    // T25-b:这里**不再**同步发群通知。
    // 转 manual 的那一刻发,等于每一次转人工都响一次 —— 而 T25-a 之后,有一部分转人工
    // 会在几十秒内自己好。改由 releaseHeldPayoutTasks 每 60 秒扫一次:
    // "进入 manual 超过 N 分钟(默认 3)且还是 manual"才发,且只发一次。
    // 注意这不是"按原因静默":没自己好的单一条都不会少发,只是晚 N 分钟。
  }

  // Auto-failed with an internal detail (e.g. recipient invalid) — keep the raw
  // GPO reason on the task timeline while the merchant gets the clean message.
  if (result.status === 'failed' && result.detail) {
    await writeTaskLog(db, taskId, 'auto_failed_detail', result.detail, {
      protocol_account_id: taskRow.protocol_account_id,
      gpo_code: taskRow.gpo_code,
      account_no: taskRow.payout_account_no,
      amount: taskRow.amount,
    }, 'system', null).catch(err => console.error(`[protocolWorker] task#${taskId} fail-detail log error:`, err.message));
  }

  console.log(`[protocolWorker] task#${taskId} → ${result.status}: ${result.message}`);

  // On a successful GPO payout, persist the raw order response as the receipt (for the
  // 收据 button) and adopt the GPO-resolved (masked) account name onto the receiver.
  if (result.status === 'success' && result.orderData) {
    try {
      // Store the GPO orderNo in provider_order_id so it can be reconciled against
      // the persisted underlying orders (gpo_account_orders).
      const gpoOrderNo = result.orderNo || result.orderData.orderNo || null;
      await db.execute(
        `UPDATE gateway_payout_tasks SET gpo_receipt_json=?, provider_order_id=COALESCE(provider_order_id, ?) WHERE id=?`,
        [JSON.stringify(result.orderData), gpoOrderNo, taskId]
      );
      const realName = result.orderData.identifier || result.orderData.accountName;
      if (realName && taskRow.payout_account_no) {
        await db.execute(
          `INSERT INTO gateway_receiver_accounts (account_no, account_name)
           VALUES (?, ?)
           ON DUPLICATE KEY UPDATE account_name=VALUES(account_name), updated_at=NOW()`,
          [taskRow.payout_account_no, realName]
        );
      }
    } catch (err) {
      console.error(`[protocolWorker] task#${taskId} receipt save error:`, err.message);
    }

    // Auto-capture: snapshot this account's GPO orders right after a payout so the new
    // order lands in 底层订单 immediately for 对账 (don't wait for the 30-min sync).
    // This is run offline using the raw order data from the response.
    await captureOrdersAfterPayout(taskRow, result);

    // Refresh the stored real balance asynchronously so it doesn't block task finalization.
    refreshRealBalanceAfterPayout(taskRow).catch(err => {
      console.warn(`[protocolWorker] background balance refresh failed: ${err.message}`);
    });
  }

  await taskTransition({
    taskId,
    to:        result.status,
    from:      'running',
    message:   result.message,
    actorType: 'system',
  }).catch(err => console.error(`[protocolWorker] task#${taskId} transition error:`, err.message));

  // Cooldown (接单间隔): after handling this payout, pause the account for a
  // random number of seconds in [min, max] before it can pick up the next order.
  await applyOrderCooldown(taskRow);

  // Deferred logout: if this account was switched to 云手机 mode while busy, log it
  // out now that this task is done (and no other task is still running for it).
  await maybeDeferredLogout(taskRow.protocol_account_id);

  _tasksProcessed++;
  return true;
}

function money(v) {
  return v == null ? '未知' : `₱${Number(v).toFixed(2)}`;
}

// 把底层原始错误压成一句人话(群通知 + 任务状态用),完整诊断仍进任务日志。
function classifyManualReason(reason) {
  const r = String(reason || '');
  if (/ECONNRESET|ETIMEDOUT|ECONNREFUSED|EHOSTUNREACH|ENOTFOUND|fetch failed|socket hang up|network|timeout|timed ?out/i.test(r))
    return '网络/代理异常 / Network or proxy error';
  if (/100005|not logged in|session|token|未登录|登录失效/i.test(r))
    return '会话失效需重登 / Session expired';
  if (/\[\d+\].*(FAILED|unavailable)|100018|upstream|currently unavailable|service is/i.test(r))
    return '上游通道不可用 / Upstream channel unavailable';
  if (/balance|insufficient|余额|not enough/i.test(r))
    return '余额不足 / Insufficient balance';
  if (/100008|transaction exception|交易异常/i.test(r))
    return 'GPO交易异常 / GPO transaction error';
  // 兜底:取原始错误首段(去掉技术前缀),截断
  return r.replace(/^Protocol error:\s*/i, '').replace(/\s*\(经代理[^)]*\)/g, '').slice(0, 100) || '未知原因 / Unknown';
}

function buildManualFailureMessage(taskRow, reason) {
  const parts = [
    `协议代付转人工：${reason || '未知原因'}`,
    `账号=${taskRow.gpo_login_mobile || '—'}${taskRow.gpo_code ? `(${taskRow.gpo_code})` : ''}`,
    `渠道=${taskRow.account_channel || '—'}`,
    `收款区域=${taskRow.receiver_region || '—'}`,
    `账号区域=${taskRow.gpo_region || '—'}`,
    `订单金额=${money(taskRow.amount)}`,
    `平台余额=${money(taskRow.platform_balance)}`,
    `真实余额=${money(taskRow.last_real_balance)}`,
    `最低余额=${money(taskRow.min_balance)}`,
    `登录状态=${taskRow.gpo_session_at ? '已登录' : '未登录'}`,
    `设备=${taskRow.gpo_device_id || '未绑定'}`,
    `代理=${taskRow.proxy_host ? `${taskRow.proxy_host}:${taskRow.proxy_port || ''}` : '未绑定'}${taskRow.proxy_online === 0 ? '(offline)' : taskRow.proxy_online === 1 ? '(online)' : '(未检测)'}`,
  ];
  return parts.join(' | ');
}

// After a successful payout, capture the account's recent GPO orders into
// gpo_account_orders so the just-made order is reconcilable right away. Best-effort:
// tries a fresh getOrders, and always falls back to storing the order we already have.
// Re-acquire a session for post-payout operations.
//
// 原来这里是**无条件**先 clearSession 再 ensureSession:每调用一次就强制换一次会话,
// 而且是在锁外换 —— 别人(比如一笔正在走 /start 的代收)正用着的会话被当场抽走,
// 它下一个请求就是 100005。日志里那条 `login src=unknown` 就是这里发的。
//
// 现在不主动毁:有效就复用,GPO 真的把它作废了(100005)由下面的重试循环凭证据处理。
// 确实需要"换一个新的"时,用 ensureSession 的 force —— 它在**持账号锁**的前提下换,
// 换会话这件事本身也就被串行化了。
async function getFreshSession(taskRow, { force = false } = {}) {
  const accountId = taskRow.protocol_account_id;
  const bindingId = taskRow.b_id;
  const mobileNo  = taskRow.gpo_login_mobile;
  if (!accountId || !mobileNo) return null;

  // Decrypt MPIN
  const [[acc]] = await db.execute(
    `SELECT mpin_enc, mpin_iv, mpin_tag FROM gpo_protocol_accounts WHERE id=? LIMIT 1`, [accountId]
  );
  if (!acc?.mpin_enc) return null;
  let mpin;
  try { mpin = vault.decrypt(acc.mpin_enc, acc.mpin_iv, acc.mpin_tag)?.mpin; } catch { return null; }
  if (!mpin) return null;

  const proxy = await resolveProxyForMobile(mobileNo).catch(() => null);
  const { token, opts } = await ensureSession(bindingId, mobileNo, mpin, proxy?.url || null, true,
    { source: `protocolWorker:postPayout:task#${taskRow.id}`, force });
  return { token, opts, proxy };
}

// GPO can invalidate a freshly issued session after a successful order. These
// auxiliary reads are safe to retry because they never create a payout.
async function withPostPayoutSession(taskRow, operation) {
  // 第一轮先复用;只有**拿到证据**(GPO 说 100005 / 换了代理必须重登)之后,
  // 下一轮才显式要一个新会话。force 由 ensureSession 在持锁前提下完成,
  // 这里不再自己在锁外 clearSession。
  let force = false;
  for (let attempt = 0; attempt < 3; attempt++) {
    try {
      const session = await getFreshSession(taskRow, { force });
      if (!session) throw new Error('cannot acquire session');
      return await operation(session);
    } catch (err) {
      if (attempt < 2 && isSessionRejected(err)) {
        console.warn(`[protocolWorker] account#${taskRow.protocol_account_id} post-payout session rejected; re-login retry`);
        force = true;
        continue;
      }
      if (attempt < 2 && isProxyNetworkError(err)) {
        const replacement = await failoverProxyForAccount(taskRow.protocol_account_id, { reason: 'network' }).catch(() => null);
        if (replacement) {
          console.warn(`[protocolWorker] account#${taskRow.protocol_account_id} post-payout network failure; switched proxy and retrying`);
          force = true;   // 换了出口 IP,旧会话八成也跟着废了
          continue;
        }
      }
      if (isSessionRejected(err)) await clearSession(taskRow.protocol_account_id).catch(() => {});
      throw err;
    }
  }
}

async function captureOrdersAfterPayout(taskRow, result) {
  const accountId = taskRow.protocol_account_id;
  if (!accountId || !result.orderData) return;
  try {
    // Directly upsert the order data we already got from the submit payout response.
    // This avoids making a slow GPO getOrders API network call.
    await upsertOrders(accountId, [result.orderData]);
  } catch (err) {
    console.warn(`[protocolWorker] direct order capture after payout failed for account#${accountId}: ${err.message}`);
  }
}

async function refreshRealBalanceAfterPayout(taskRow) {
  const accountId = taskRow.protocol_account_id;
  if (!accountId) return;
  try {
    const data = await withPostPayoutSession(taskRow,
      (session) => gpo.getBalance(session.token, session.opts)
    );
    const v = data?.creditsBalance ?? data?.credits ?? data?.balance ?? data?.availableBalance;
    const real = (v != null && !isNaN(Number(v))) ? Number(v) : null;
    if (real != null) {
      await db.execute(
        `UPDATE gpo_protocol_accounts SET last_real_balance=?, last_balance_at=NOW() WHERE id=?`,
        [real, accountId]
      );
      console.log(`[protocolWorker] balance refreshed after payout for account#${accountId}: ${real}`);
    } else {
      console.warn(`[protocolWorker] balance refresh after payout returned no numeric balance for account#${accountId}`);
    }
  } catch (err) {
    console.warn(`[protocolWorker] balance refresh after payout failed for account#${accountId}: ${err.message}`);
  }
}

// Honor a pending logout (set when a binding switched to cloud_phone with an
// in-flight task). Only logs out once the account has no more running tasks.
async function maybeDeferredLogout(accountId) {
  if (!accountId) return;
  try {
    const [[acc]] = await db.execute(
      `SELECT logout_pending FROM gpo_protocol_accounts WHERE id=?`, [accountId]
    );
    if (!acc || !acc.logout_pending) return;
    // 「这个账号闲着吗」必须**同时看代收和代付** —— 它们共用同一批协议账号。
    // 原来这里只数 gateway_payout_tasks,看不见在途的代收 attempt,于是一笔正在走
    // /start 的代收可能被一次延迟登出当场掐断会话。
    const [[{ running }]] = await db.execute(
      `SELECT COUNT(*) AS running
         FROM gateway_payout_tasks t
        WHERE t.protocol_account_id = ? AND t.status = 'running'`,
      [accountId]
    );
    const [[{ depositing }]] = await db.execute(
      `SELECT COUNT(*) AS depositing
         FROM gateway_deposit_attempts a
        WHERE a.gpo_account_id = ?
          AND a.status IN ('allocated','cashout_submitted','waiting_sms','processing')`,
      [accountId]
    );
    if (running > 0 || depositing > 0) {
      // still busy — wait for the next finish
      if (depositing > 0) console.log(`[protocolWorker] account#${accountId} deferred logout postponed: ${depositing} in-flight deposit attempt(s)`);
      return;
    }
    await clearSession(accountId);
    await releaseProxy(accountId).catch(() => {}); // going offline — return the uniform
    await db.execute(`UPDATE gpo_protocol_accounts SET logout_pending=0, updated_at=NOW() WHERE id=?`, [accountId]);
    console.log(`[protocolWorker] account#${accountId} deferred logout done (switched to 云手机)`);
  } catch (err) {
    console.error(`[protocolWorker] deferred logout failed for account#${accountId}:`, err.message);
  }
}

// Put the account on a random cooldown if an interval is configured.
async function applyOrderCooldown(taskRow) {
  const min = Number(taskRow.min_interval_sec) || 0;
  const max = Number(taskRow.max_interval_sec) || 0;
  const lo  = Math.min(min, max);
  const hi  = Math.max(min, max);
  if (hi <= 0) return; // no interval configured → no cooldown
  const delay = Math.floor(Math.random() * (hi - lo + 1)) + lo;
  if (delay <= 0) return;
  try {
    await withDeadlockRetry(`cooldown#${taskRow.protocol_account_id}`, () => db.execute(
      `UPDATE gpo_protocol_accounts SET next_available_at = DATE_ADD(NOW(), INTERVAL ? SECOND) WHERE id=?`,
      [delay, taskRow.protocol_account_id]
    ));
    console.log(`[protocolWorker] account#${taskRow.protocol_account_id} cooldown ${delay}s (next order paused)`);
  } catch (err) {
    console.error(`[protocolWorker] cooldown update failed:`, err.message);
  }
}

// ── Poll loop ─────────────────────────────────────────────────────────────────

async function tick() {
  if (!_running) return;
  _lastRunAt = new Date();
  try {
    await Promise.all(Array.from({ length: WORKER_CONCURRENCY }, () => processOne()));
    _lastError = null;
  } catch (e) {
    _lastError = e.message;
    console.error('[protocolWorker] tick error:', e.message);
  }
  if (_running) _timer = setTimeout(tick, POLL_MS);
}

// ── Public API ────────────────────────────────────────────────────────────────

async function start() {
  if (_running) return;
  const flags = require('../config/featureFlags');
  const enabled = await flags.isProtocolWorkerEnabled();
  if (!enabled) {
    console.log('[protocolWorker] disabled — enable via system settings or PROTOCOL_WORKER_ENABLED=true');
    return;
  }
  _running   = true;
  _startedAt = new Date();
  console.log(`[protocolWorker] started (poll interval: ${POLL_MS}ms, concurrency: ${WORKER_CONCURRENCY})`);
  tick();
}

function stop() {
  _running = false;
  if (_timer) { clearTimeout(_timer); _timer = null; }
}

function getStatus() {
  return {
    enabled:          _running,
    status:           _running ? 'running' : 'stopped',
    started_at:       _startedAt,
    last_run_at:      _lastRunAt,
    last_error:       _lastError,
    tasks_processed:  _tasksProcessed,
    interval_ms:      POLL_MS,
    concurrency:      WORKER_CONCURRENCY,
  };
}

// processOne 导出供"认领与排水撞上"的竞态测试驱动 —— 那个窗口只在这个函数里
module.exports = { start, stop, getStatus, processOne, planLockRetry, planUpstreamRetry };
