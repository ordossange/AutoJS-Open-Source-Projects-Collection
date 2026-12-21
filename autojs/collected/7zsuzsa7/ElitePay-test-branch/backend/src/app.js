const path = require('path');
const express = require('express');
const cors = require('cors');
require('dotenv').config();

const { jsonResponse, notFound, errorHandler } = require('./middleware/jsonResponse');
const siteGuard = require('./middleware/siteGuard');
const role = require('./config/role');
const jobsState = require('./jobsState');
const workerHeartbeat = require('./jobs/workerHeartbeat');

// health 现在要读一次库(worker 心跳)。这个接口是存活探针,不能因为库慢就跟着卡:
// 结果缓存 5 秒,单次读最多等 1 秒,读不到就报 unknown 并**保持** jobs_ok 不变 ——
// 只有"确实读到了、而且确实过期"才把 jobs_ok 翻成 false。
let _hbCache = { at: 0, value: null };
async function readWorkerHeartbeat() {
  if (Date.now() - _hbCache.at < 5000) return _hbCache.value;
  try {
    const value = await Promise.race([
      workerHeartbeat.read(),
      new Promise((_, reject) => setTimeout(() => reject(new Error('heartbeat read timeout')), 1000)),
    ]);
    _hbCache = { at: Date.now(), value };
    return value;
  } catch (e) {
    _hbCache = { at: Date.now(), value: { error: e.message } };
    return _hbCache.value;
  }
}
const permissionGate = require('./middleware/permissionGate');
const adminHostGuard = require('./middleware/adminHostGuard');
const taskRoutes    = require('./routes/tasks.routes');
const deviceRoutes  = require('./routes/devices.routes');
const screenshotRoutes = require('./routes/screenshots.routes');
const bitcloudRoutes = require('./routes/bitcloud.routes');
const cloudPhoneRoutes = require('./routes/cloudPhone.routes');
const cloudPhoneBindingsRoutes = require('./routes/cloudPhoneBindings.routes');
const adminApiDocsRoutes = require('./routes/admin/apiDocs.routes');
const adminReceiverAccounts = require('./routes/admin/receiverAccounts.routes');
const adminReports          = require('./routes/admin/reports.routes');
const adminReconciliation   = require('./routes/admin/reconciliation.routes');
const adminSystemManagement = require('./routes/admin/systemManagement.routes');
const adminBalanceLogs     = require('./routes/admin/balanceLogs.routes');
const adminCallbackLogs    = require('./routes/admin/callbackLogs.routes');
const adminTaskLogs        = require('./routes/admin/taskLogs.routes');
const adminApiLogs         = require('./routes/admin/apiLogs.routes');
const adminLoginLogs       = require('./routes/admin/loginLogs.routes');
const adminTaskOps         = require('./routes/admin/taskOperations.routes');
const adminTelegram        = require('./routes/admin/telegram.routes');
const adminPermissions     = require('./routes/admin/permissions.routes');
const adminAccountProviders = require('./routes/admin/accountProviders.routes');
const adminAgents          = require('./routes/admin/agents.routes');
const adminSettlements     = require('./routes/admin/settlements.routes');
const gatewayProviders     = require('./routes/admin/gatewayProviders.routes');
const gatewayCredentials   = require('./routes/admin/gatewayCredentials.routes');
const gatewayBindings      = require('./routes/admin/gatewayBindings.routes');
const gatewayRouting       = require('./routes/admin/gatewayRouting.routes');
const gatewayFees          = require('./routes/admin/gatewayFees.routes');
const gatewayMerchantFees  = require('./routes/admin/gatewayMerchantFees.routes');
const merchantSettlements  = require('./routes/admin/merchantSettlements.routes');
const gatewayBeidou        = require('./routes/admin/gatewayBeidou.routes');
const gatewayGalaxy        = require('./routes/admin/gatewayGalaxy.routes');
const gatewayStarpay       = require('./routes/admin/gatewayStarpay.routes');
const gatewayPgpay         = require('./routes/admin/gatewayPgpay.routes');
const gatewayTest          = require('./routes/admin/gatewayTest.routes');
const gatewayPayoutTasks   = require('./routes/admin/gatewayPayoutTasks.routes');
const protocolAccounts     = require('./routes/admin/protocolAccounts.routes');
const coinsAdmin           = require('./routes/admin/coins.routes');
const paymongoAdmin        = require('./routes/admin/paymongo.routes');
const coinsBizAdmin        = require('./routes/admin/coinsBiz.routes');
const gcashFundingAdmin    = require('./routes/admin/gcashFunding.routes');
const topupPoolAdmin       = require('./routes/admin/topupPool.routes');
const ipProxies            = require('./routes/admin/ipProxies.routes');
const gpoOrders            = require('./routes/admin/gpoOrders.routes');
const gpoDeposits          = require('./routes/admin/gpoDeposits.routes');
const depositAccounts      = require('./routes/admin/depositAccounts.routes');
const gcashSmsRoutes       = require('./routes/admin/gcashSms.routes');
const smsCompatRoutes      = require('./routes/smsCompat.routes');
const beidouCallbacks      = require('./routes/internal/beidouCallback.routes');
const galaxyCallbacks      = require('./routes/internal/galaxyCallback.routes');
const starpayCallbacks     = require('./routes/internal/starpayCallback.routes');
const pgpayCallbacks       = require('./routes/internal/pgpayCallback.routes');
const ezpayCallbacks       = require('./routes/internal/ezpayCallback.routes');
const paymongoCallbacks    = require('./routes/internal/paymongoCallback.routes');
const coinsBizCallbacks    = require('./routes/internal/coinsBizCallback.routes');
const telegramWebhook      = require('./routes/telegram/webhook.routes');
const publicApiDocsRoutes = require('./routes/public/apiDocs.routes');

// PayGPO Gateway — merchant system
const adminAuthRoutes    = require('./routes/admin/auth.routes');
const adminMerchants     = require('./routes/admin/merchants.routes');
const adminTopups        = require('./routes/admin/topups.routes');
const adminOrders        = require('./routes/admin/orders.routes');
const merchantAuthRoutes = require('./routes/merchant/auth.routes');
const merchantTopups     = require('./routes/merchant/topups.routes');
const merchantOrders     = require('./routes/merchant/orders.routes');
const merchantDepositOrders = require('./routes/merchant/depositOrders.routes');
const merchantUsers      = require('./routes/merchant/users.routes');
const merchantPayoutTasks = require('./routes/merchant/payoutTasks.routes');
const merchantBalanceLogs = require('./routes/merchant/balanceLogs.routes');
const merchantReconSettings = require('./routes/merchant/reconSettings.routes');
const paymentApiRoutes         = require('./routes/gateway/payment.routes');
const payoutApiRoutes          = require('./routes/gateway/payout.routes');
const depositApiRoutes         = require('./routes/gateway/deposit.routes');
const topupApiRoutes           = require('./routes/gateway/topup.routes');
const balanceApiRoutes         = require('./routes/gateway/balance.routes');
const reconcileApiRoutes       = require('./routes/gateway/reconcile.routes');
const checkoutRoutes           = require('./routes/public/checkout.routes');
const internalTopupCallbacks   = require('./routes/internal/topupCallbacks.routes');

const app = express();

app.use(cors({ origin: process.env.CORS_ORIGIN || true }));
// rawBody: PayMongo 等回调需要原始 body 做 HMAC 签名校验
app.use(express.json({ limit: '2mb', verify: (req, res, buf) => { req.rawBody = buf; } }));
app.use(express.urlencoded({ extended: true }));
app.use(jsonResponse);

const uploadDir = process.env.UPLOAD_DIR || 'uploads';
app.use('/uploads', express.static(path.join(__dirname, '..', uploadDir)));

// ── liveness:进程还活着吗 ────────────────────────────────────────────────────
// **不碰数据库**。它是给进程守护(pm2)用的:库挂了不该重启进程 —— 重启解决不了库的问题,
// 只会制造重启风暴。2026-09-06 那天三个进程被人工重启才恢复,但那是连接池不自愈的锅,
// 不是"进程该被杀掉"的信号。
app.get('/api/health', (req, res) => {
  const now = new Date();
  res.ok({
    service: 'gpo-payout-gateway',
    // 切流前用它确认打到的是哪台:primary 跑作业,standby/api 只跑 HTTP
    role: role.ROLE,
    jobs_enabled: role.runsJobs,
    // 不只是"按角色该不该跑",而是"实际起来了哪些、按配置跳过了哪些、哪些没起来"。
    // 切流前的前置检查看 jobs_ok:false 就该停手。
    jobs: jobsState.get(),
    // 注意:这里的 jobs_ok 只反映**本进程**的作业有没有起来。跨进程/跨机的判断(worker 心跳)
    // 在 /api/health/ready 里 —— liveness 不碰库,拿不到心跳。
    jobs_ok: jobsState.ok(),
    server_time_manila: now.toLocaleString('en-CA', { timeZone: 'Asia/Manila', hour12: false }),
    server_epoch_ms: now.getTime(),          // 跟手表/手机对一下,差多少就是服务器时钟偏差
    server_iso_utc: now.toISOString(),
  });
});

// ── readiness:能不能接流量 ──────────────────────────────────────────────────
// 给 nginx 探测、部署观察期、外部巡检用。**真的碰一次库**,库不通时 HTTP 状态码必须变(503),
// 否则任何基于状态码的探测都看不见 —— 2026-09-06 那天 /api/health 一直 200,而 payout/create
// 已经挂了 15 秒:pm2、告警、部署观察期全绿而系统已死。
//
// 连续 READY_FAIL_THRESHOLD 次探测失败才判定不就绪:一次抖动就把节点摘掉比不摘更糟。
// 这个计数是进程内的,只在探测路径上变化,不影响业务请求。
const READY_FAIL_THRESHOLD = Number(process.env.READY_FAIL_THRESHOLD) > 0 ? Number(process.env.READY_FAIL_THRESHOLD) : 2;
const READY_DB_TIMEOUT_MS = Number(process.env.READY_DB_TIMEOUT_MS) > 0 ? Number(process.env.READY_DB_TIMEOUT_MS) : 2000;
let _readyConsecutiveFailures = 0;

app.get('/api/health/ready', async (req, res) => {
  const db = require('./config/db');
  const dbCheck = await db.ping(READY_DB_TIMEOUT_MS);
  if (dbCheck.ok) _readyConsecutiveFailures = 0;
  else _readyConsecutiveFailures += 1;

  const hb = await readWorkerHeartbeat();
  // 拆分之后 api 进程自己的 jobsState 永远是"没有作业、一切正常",worker 死了它看不见。
  // 所以还要看:有没有哪台的 worker 心跳是新鲜的。
  //   一条心跳都没有 → unknown,不翻(全新部署 / 这张表刚建出来时不该让部署失败)
  //   有心跳但全过期 → worker 死了 → false
  const workersOk = !hb || hb.error || !hb.workers || hb.workers.length === 0 ? null : hb.fresh_hosts.length > 0;
  const jobsOk = jobsState.ok() && workersOk !== false;
  const dbDown = !dbCheck.ok && _readyConsecutiveFailures >= READY_FAIL_THRESHOLD;
  // 状态码只看"这台能不能服务",也就是库通不通。
  // worker 死了是**集群级**问题:让它把每一台 API 节点都从轮转里摘掉,等于 worker 一挂对外容量归零,
  // 比不摘更糟。所以 jobs_ok 照常出现在 body 里(部署观察期就是断言它),但不参与状态码。
  const ready = !dbDown;

  const body = {
    service: 'gpo-payout-gateway',
    ready,
    role: role.ROLE,
    jobs_enabled: role.runsJobs,
    jobs: jobsState.get(),
    jobs_ok: jobsOk,
    db: { ok: dbCheck.ok, latency_ms: dbCheck.latency_ms, consecutive_failures: _readyConsecutiveFailures, ...(dbCheck.error ? { error: dbCheck.error } : {}) },
    // 谁在跑作业、心跳多旧;两台同时新鲜 = 脑裂(两个 worker 同时派单)
    workers: hb && !hb.error ? { fresh: hb.fresh_hosts, stale: hb.stale_hosts, split_brain: hb.split_brain, stale_after_s: hb.stale_after_s, detail: hb.workers } : { error: hb && hb.error ? hb.error : 'unknown' },
  };
  if (ready) return res.ok(body);
  return res.status(503).json({ ok: false, code: 'db_unavailable', message: 'database unavailable', data: body });
});

app.use('/api/tasks',   taskRoutes);
app.use('/api/devices', deviceRoutes);
app.use('/api/sms',     smsCompatRoutes);
app.use('/api/screenshots', screenshotRoutes);
app.use('/api/bitcloud', bitcloudRoutes);
app.use('/api/cloud-phone', cloudPhoneRoutes);
app.use('/api/cloud-phone-bindings', cloudPhoneBindingsRoutes);
app.use('/api/public/api-docs', publicApiDocsRoutes);
// Public deposit checkout (收银台) — no auth, session_token in the URL path
app.use('/api/public/pay', checkoutRoutes);

// Admin portal APIs
// 顺序有意义:先 Host 闸门,再权限闸门。
// adminHostGuard 在前 —— 来自未授权 Host 的请求直接 404,不会先走到鉴权/权限层,
// 否则一个坏 token 会拿到 401,而 401 本身就等于告诉对方"这个域名下确实有后台 API"。
app.use('/api/admin', adminHostGuard);
// 整站权限闸门(observe/strict,见 permissions/routePermissions.js)
app.use('/api/admin', permissionGate);
// api-docs 原本挂在两道闸门之前(第 114 行),等于绕开 Host 闸门和权限闸门 —— 移到这里。
app.use('/api/admin/api-docs', adminApiDocsRoutes);
app.use('/api/admin/auth',              adminAuthRoutes);
app.use('/api/admin/merchants',         adminMerchants);
app.use('/api/admin/merchant-topups',   adminTopups);
app.use('/api/admin/payment-orders',    adminOrders);
app.use('/api/admin/receiver-accounts', adminReceiverAccounts);
app.use('/api/admin/reports',           adminReports);
app.use('/api/admin/reconciliation',    adminReconciliation);
app.use('/api/admin/system',            adminSystemManagement);
app.use('/api/admin/balance-logs',      adminBalanceLogs);
app.use('/api/admin/callback-logs',     adminCallbackLogs);
app.use('/api/admin/task-logs',         adminTaskLogs);
app.use('/api/admin/api-logs',          adminApiLogs);
app.use('/api/admin/login-logs',        adminLoginLogs);
app.use('/api/admin/tasks',             adminTaskOps);
app.use('/api/admin/telegram',          adminTelegram);
app.use('/api/admin/permissions',       adminPermissions);
app.use('/api/admin/account-providers', adminAccountProviders);
app.use('/api/admin/agents',            adminAgents);
app.use('/api/admin/settlements',       adminSettlements);

// Four-party gateway — Phase 1: config/management only
app.use('/api/admin/gateway/providers',    gatewayProviders);
app.use('/api/admin/gateway/credentials',  gatewayCredentials);
app.use('/api/admin/gateway/bindings',     gatewayBindings);
app.use('/api/admin/gateway/routing',      gatewayRouting);
app.use('/api/admin/gateway/fees',          gatewayFees);
app.use('/api/admin/gateway/merchant-fees', gatewayMerchantFees);
app.use('/api/admin/merchant-settlements', merchantSettlements);
app.use('/api/admin/gateway/beidou',       gatewayBeidou);
app.use('/api/admin/gateway/galaxy',       gatewayGalaxy);
app.use('/api/admin/gateway/starpay',      gatewayStarpay);
app.use('/api/admin/gateway/pgpay',        gatewayPgpay);
app.use('/api/admin/gateway/test',         gatewayTest);
app.use('/api/admin/gateway/payout-tasks', gatewayPayoutTasks);
app.use('/api/admin/protocol-accounts',   protocolAccounts);
app.use('/api/admin/coins',               coinsAdmin);
app.use('/api/admin/paymongo',            paymongoAdmin);
app.use('/api/admin/coins-biz',            coinsBizAdmin);
app.use('/api/admin/gcash-funding',       gcashFundingAdmin);
app.use('/api/admin/topup',               topupPoolAdmin);
app.use('/api/admin/ip-proxies',          ipProxies);
app.use('/api/admin/gpo-orders',          gpoOrders);
app.use('/api/admin/gpo-deposits',        gpoDeposits);
app.use('/api/admin/deposit-accounts',    depositAccounts);
app.use('/api/admin/gcash-sms',           gcashSmsRoutes);

// Provider callbacks (public, no admin auth — each route verifies its own signature)
app.use('/api/internal/beidou',            beidouCallbacks);
app.use('/api/internal/galaxy',            galaxyCallbacks);
app.use('/api/internal/starpay',           starpayCallbacks);
app.use('/api/internal/pgpay',             pgpayCallbacks);
app.use('/api/internal/ezpay',             ezpayCallbacks);
app.use('/api/internal/paymongo',          paymongoCallbacks);
app.use('/api/internal/coins-biz',          coinsBizCallbacks);

// Merchant portal APIs (blocked when site is closed)
app.use('/api/merchant/auth',           merchantAuthRoutes);
app.use('/api/merchant',                siteGuard);
app.use('/api/merchant/topups',         merchantTopups);
app.use('/api/merchant/payment-orders', merchantOrders);
app.use('/api/merchant/deposit-orders', merchantDepositOrders);
app.use('/api/merchant/users',          merchantUsers);
app.use('/api/merchant/payout-tasks',  merchantPayoutTasks);
app.use('/api/merchant/balance-logs',  merchantBalanceLogs);
app.use('/api/merchant/recon-settings', merchantReconSettings);

// Public HMAC-signed APIs (blocked when site is closed)
app.use('/api/v1',                      siteGuard);
app.use('/api/v1/payment',              paymentApiRoutes);
app.use('/api/v1/topup',                topupApiRoutes);
// Public HMAC-signed payout API (merchants create/query payout tasks)
app.use('/api/v1/payout',              payoutApiRoutes);
// Public HMAC-signed deposit API (merchants create/query deposit checkout orders)
app.use('/api/v1/deposit',             depositApiRoutes);
// Public HMAC-signed balance query API
app.use('/api/v1/balance',             balanceApiRoutes);
// Public HMAC-signed daily reconciliation statement API (merchants pull T-1 statement)
app.use('/api/v1/reconcile',           reconcileApiRoutes);

// Internal callbacks from GPO Management (protected by X-Internal-Secret)
app.use('/api/internal/topup',          internalTopupCallbacks);

// Telegram bot webhook (validated by X-Telegram-Bot-Api-Secret-Token)
app.use('/api/telegram/webhook',        telegramWebhook);

app.use(notFound);
app.use(errorHandler);

module.exports = app;
