const app  = require('./app');
const pool = require('./config/db');
const role = require('./config/role');
const { runMigrations } = require('./services/migrationRunner.service');
const jobsState = require('./jobsState');

// 作业启动失败时是"拒绝启动"还是"带伤运行":默认拒绝。
// 为什么默认拒绝:一台以为自己在派单、其实没在派单的机器,比一台起不来的机器危险得多 ——
// 起不来会 pm2 重启循环、监控立刻发现;带伤运行是静默的,订单就那么留在队列里没人管。
// 这也是 #13 之前的行为(作业抛错 → 进程崩),#13 把它 catch 掉了,这里补回来。
// 逃生开关 JOBS_FAIL_FAST=0:半夜某个非关键作业(比如日报)起不来时,允许先带伤跑、
// 由 /api/health 的 jobs_failed 和告警把问题露出来,而不是整站陪葬。
const JOBS_FAIL_FAST = process.env.JOBS_FAIL_FAST !== '0';

const lifecycle = require('./lifecycle');

// 优雅停机:收到 SIGTERM 后 ①停止认领新任务 ②等在途任务跑完(上限 DRAIN_TIMEOUT_MS)③停止接新连接、等现有请求 ④退出。
// 为什么:pm2 restart 默认 1.6s 就 SIGKILL,正在向 GPO 提交的出款会被拦腰打断(2026-09-05 三次部署各打断 2~4 笔)。
// 配套:pm2 的 kill_timeout 必须大于这个上限 —— 由 #16 的 backend/ecosystem.config.js 提供(两应用版本为准,本 PR 不再自己建一份)。
const DRAIN_TIMEOUT_MS = Number(process.env.DRAIN_TIMEOUT_MS) > 0 ? Number(process.env.DRAIN_TIMEOUT_MS) : 90_000;
const HTTP_CLOSE_TIMEOUT_MS = 15_000;
let _httpServer = null;
let _shuttingDown = false;

async function shutdown(signal) {
  if (_shuttingDown) return;
  _shuttingDown = true;
  const t0 = Date.now();
  // 只有跑作业的角色才有在途出款要等:ROLE=api / standby 的进程没有认领过任何任务,
  // 不必等 drain 上限,直接进第 ③ 步关连接(否则每次部署白等,而且日志会误导人以为在等出款)。
  const hasInflightWork = role.runsJobs;
  console.log(`[shutdown] ${signal} received on ROLE=${role.ROLE}: ` +
    (hasInflightWork ? `stop claiming, draining ${lifecycle.inflightCount()} in-flight task(s) (timeout ${DRAIN_TIMEOUT_MS}ms)` : 'no background work on this role — closing HTTP only'));
  let r = { done: true, remaining: [], waitedMs: 0 };
  if (hasInflightWork) {
    // ① 不再认领:worker 停轮询,派单器停扫;lifecycle.drain() 会把 draining 置位,认领入口据此拒绝
    try { require('./workers/protocolWorker').stop(); } catch (_) {}
    try { require('./jobs/payoutDispatchQueue').stop(); } catch (_) {}
    // ② 等在途
    r = await lifecycle.drain(DRAIN_TIMEOUT_MS);
  }
  if (r.done && hasInflightWork) console.log(`[shutdown] drained all in-flight tasks in ${r.waitedMs}ms`);
  else if (r.done) { /* 这个角色本来就没有在途工作 */ }
  else {
    // 超时:点名放弃了哪些——这些单可能钱已出、状态还在 running,必须有人看见(releaseHeldPayoutTasks 30 分钟后会转 manual)
    console.error(`[shutdown] DRAIN TIMEOUT after ${r.waitedMs}ms — abandoning ${r.remaining.length} in-flight task(s): ${r.remaining.join(', ')}`);
    try {
      await require('./services/telegramNotify.service').notifyAdmin('shutdown_drain_timeout',
        `⚠️ 部署重启:${r.remaining.length} 笔在途出款未能在 ${Math.round(DRAIN_TIMEOUT_MS / 1000)}s 内跑完,已被放弃,请核对:\n` + r.remaining.join('\n'));
    } catch (_) {}
  }
  // ③ 停止接新连接,等现有请求(有上限)
  if (_httpServer) {
    await new Promise((resolve) => {
      const t = setTimeout(() => { console.warn('[shutdown] http close timeout, forcing'); resolve(); }, HTTP_CLOSE_TIMEOUT_MS);
      _httpServer.close(() => { clearTimeout(t); resolve(); });
    });
  }
  console.log(`[shutdown] exit after ${Date.now() - t0}ms`);
  process.exit(0);
}
// 数据库不可用不该把进程打死。
// Node 默认对未捕获的 promise rejection 是崩溃退出,这个默认通常是对的 —— 状态未知就别硬撑。
// 但"库暂时连不上"是**已知且会自愈**的状态:池自己会丢弃坏连接重建,而崩溃会把一次数据库抖动
// 放大成所有进程的重启风暴(2026-09-06 事故里最贵的一段就是应用连不回来)。
// 所以只对这一类放行,其余照旧崩 —— 不要把它扩大成"什么 rejection 都吞掉"。
process.on('unhandledRejection', (err) => {
  let dbDown = false;
  try { dbDown = require('./config/db').isDbUnavailable(err); } catch (_) {}
  if (dbDown) {
    console.error('[db] unhandled rejection from the pool (database unavailable, staying up):', err && (err.code || err.message));
    return;
  }
  throw err;   // 其它类型维持默认语义:让它崩,由 pm2 拉起
});

process.on('SIGTERM', () => shutdown('SIGTERM'));
process.on('SIGINT', () => shutdown('SIGINT'));

// 测试钩子(仅测试用):DRAIN_TEST_HOLD="<ms>,<count>" 启动时登记 count 件持续 ms 的假在途工作,
// 用来在没有 GPO 的环境里验证 SIGTERM 会等在途、超时会点名放弃。生产不要设。
if (process.env.DRAIN_TEST_HOLD) {
  const [ms, count] = String(process.env.DRAIN_TEST_HOLD).split(',').map(Number);
  for (let i = 1; i <= (count || 1); i += 1) lifecycle.track(`DRAIN_TEST#${i}`, new Promise((r) => setTimeout(r, ms || 1000)));
  console.log(`[shutdown] DRAIN_TEST_HOLD: registered ${count || 1} fake in-flight task(s) for ${ms || 1000}ms`);
}

const port = Number(process.env.PORT || 3900);

// 后台作业清单(全部是定时器驱动,与 HTTP 无关)。集中成表:按 ROLE 决定启不启,并把"启了哪些 / 跳过哪些"
// 一次性打进启动日志——运维切流前要一眼看出这台机器在干什么。
// 顺序即启动顺序,保持与拆表前一致。
const JOBS = [
  // TronGrid USDT on-chain monitor(仍受自己的 USDT_MONITOR_ENABLED 开关约束)
  { name: 'trongridMonitor',       start: () => process.env.USDT_MONITOR_ENABLED === 'true' && require('./utils/trongridMonitor').start(),
    note: 'USDT_MONITOR_ENABLED=true 时才启' },
  { name: 'protocolWorker',        start: () => require('./workers/protocolWorker').start(),        note: '协议代付 worker' },
  { name: 'walletHistorySync',     start: () => require('./jobs/walletHistorySync').start(),        note: '内充记录同步' },
  { name: 'releaseHeldPayoutTasks',start: () => require('./jobs/releaseHeldPayoutTasks').start(),   note: '释放 hold / 卡死 running 恢复 / 幽灵单自愈' },
  { name: 'retryPayoutCallbacks',  start: () => require('./jobs/retryPayoutCallbacks').start(),     note: '商户回调重试' },
  { name: 'syncGpoAccountOrders',  start: () => require('./jobs/syncGpoAccountOrders').start(),     note: '底层 GPO 订单快照(对账)' },
  { name: 'manualTransferStatusSync', start: () => require('./jobs/manualTransferStatusSync').start(), note: '手动 Pa-Cash Out/In 状态同步' },
  { name: 'gcashReplyConfirmSweep',start: () => require('./jobs/gcashReplyConfirmSweep').start(),   note: 'CASHOUT 回复超时确认' },
  { name: 'depositStatusSync',     start: () => require('./jobs/depositStatusSync').start(),        note: 'GPO 代收状态同步' },
  { name: 'gpoUpstreamOutageSweep', start: () => require('./jobs/gpoUpstreamOutageSweep').start(),  note: 'GPO 上游整体故障恢复判定' },
  { name: 'proxyHealthCheck',      start: () => require('./jobs/proxyHealthCheck').start(),         note: '代理健康检查' },
  { name: 'proxyLeaseSweep',       start: () => require('./jobs/proxyLeaseSweep').start(),          note: '代理租约回收' },
  { name: 'proxyOnlineDedupeSweep',start: () => require('./jobs/proxyOnlineDedupeSweep').start(),   note: '在线账号出口 IP 去重' },
  { name: 'proxyDedupeSweep',      start: () => require('./jobs/proxyDedupeSweep').start(),         note: 'PROXY_DEDUPE_ENABLED=true 时才真跑' },
  { name: 'expirePaymentOrders',   start: () => require('./jobs/expirePaymentOrders').start(),      note: '代收订单过期' },
  { name: 'payoutDispatchQueue',   start: () => require('./jobs/payoutDispatchQueue').start(),      note: '排队代付派单' },
  { name: 'topupPoller',           start: () => require('./jobs/topupPoller').start(),              note: '内充自动上分轮巡' },
  { name: 'coinsBizCheckoutPoller', start: () => require('./jobs/coinsBizCheckoutPoller').start(),  note: 'Coins Checkout 内充状态同步(回调兜底)' },
  { name: 'paymongoTransferSync',  start: () => require('./jobs/paymongoTransferSync').start(),     note: 'PayMongo 出款状态兜底' },
  { name: 'sandboxAutoComplete',   start: () => require('./jobs/sandboxAutoComplete').start(),      note: '沙盒代付自动完成' },
  { name: 'telegramDailyReport',   start: () => require('./jobs/telegramDailyReport').start(),      note: 'Telegram 日报' },
  { name: 'dailyReconciliation',   start: () => require('./jobs/dailyReconciliation').start(),      note: '每日对账' },
  // 放最后:它要证明的是"作业进程活着",所以应该在别的作业都起完之后才开始写心跳
  { name: 'workerHeartbeat',       start: () => require('./jobs/workerHeartbeat').start(),          note: 'worker 心跳(api 的 health 据此判断作业进程死没死)' },
  // 登记进表而不是在别处裸 .start():留在表外就不受 ROLE 控制,ROLE=standby 的副机也会跑它 —— #13 的隔离会被绕过
  { name: 'permissionAuditCleanup', start: () => require('./jobs/permissionAuditCleanup').start(), note: '权限审计表清理(保留 30 天)' },
];

// 作业启动失败 → 告警(尽力而为)→ 按开关决定是否拒绝启动。
async function reportJobFailures(failed) {
  const detail = failed.map((f) => `${f.name}: ${f.error}`).join('\n');
  console.error(`[jobs] ALERT: ${failed.length} background job(s) failed to start on ROLE=${role.ROLE}:\n${detail}`);
  try {
    await require('./services/telegramNotify.service').notifyAdmin('jobs_start_failed',
      `🚨 ${role.ROLE} 进程有 ${failed.length} 个后台作业启动失败,这台机器没有在做它以为自己在做的事:\n${detail}`);
  } catch (e) {
    console.error('[jobs] alert delivery failed:', e.message);
  }
  if (JOBS_FAIL_FAST) {
    console.error('[jobs] refusing to start (set JOBS_FAIL_FAST=0 to run degraded instead)');
    process.exit(1);
  }
}

// 测试钩子(仅测试用):JOBS_TEST_INJECT_FAILURE=<name>[:<delayMs>] 往清单尾部插一个会失败的假作业。
//   不带 delay  → 启动即抛错(同步失败,进程立刻拒绝启动)
//   带 delay    → start() 返回一个 delayMs 后 reject 的 promise,模拟 protocolWorker 这类**异步**启动:
//                 进程会先正常起来、health 返回 200,一两秒后才退出 —— 部署时"只查一次健康"就会漏掉它。
// 生产不要设。
if (process.env.JOBS_TEST_INJECT_FAILURE) {
  const [name, delayRaw] = String(process.env.JOBS_TEST_INJECT_FAILURE).split(':');
  const delayMs = Number(delayRaw);
  JOBS.push({
    name,
    start: () => {
      if (Number.isFinite(delayMs) && delayMs > 0) {
        return new Promise((_, reject) => setTimeout(() => reject(new Error(`injected async failure for ${name}`)), delayMs));
      }
      throw new Error(`injected failure for ${name}`);
    },
    note: 'test-only injected job',
  });
}

function startJobs() {
  const started = [];
  const skipped = [];
  const failed  = [];
  for (const job of JOBS) {
    try {
      // start() 返回 false = "按配置跳过"(例如 USDT_MONITOR_ENABLED 没开)。
      // 以前这类也被算进 started,日志会说 trongridMonitor 起来了而其实没有 ——
      // 而这行日志是切流前判断"这台机器在干什么"的唯一依据,它不能说谎。
      const r = job.start();
      if (r === false) { skipped.push(job.name); continue; }
      // start() 是异步的(protocolWorker 要查特性开关),失败会晚一步才发生:
      // 不接住的话就是一个静默的 unhandled rejection。
      if (r && typeof r.then === 'function') {
        r.catch((e) => {
          jobsState.addFailure(job.name);
          reportJobFailures([{ name: job.name, error: `(async) ${e.message}` }]);
        });
      }
      started.push(job.name);
    } catch (e) {
      failed.push({ name: job.name, error: e.message });
      console.error(`[jobs] ${job.name} failed to start:`, e.message);
    }
  }
  jobsState.set({ started, skipped, failed: failed.map((f) => f.name) });
  console.log(`[role] ROLE=${role.ROLE}: started ${started.length} background job(s): ${started.join(', ')}`);
  if (skipped.length) console.log(`[role] ROLE=${role.ROLE}: skipped by config ${skipped.length} job(s): ${skipped.join(', ')}`);
  if (failed.length) reportJobFailures(failed);
}

function logSkippedJobs() {
  jobsState.set({ started: [], skipped: JOBS.map((j) => j.name), failed: [] });
  console.log(`[role] ROLE=${role.ROLE}: HTTP only — skipped migrations, permission seeding and ${JOBS.length} background job(s): ${JOBS.map((j) => j.name).join(', ')}`);
}

async function start() {
  console.log(`[role] ROLE=${role.ROLE}${role.isDefault ? ' (default; set ROLE=standby on secondary app servers)' : ''} → http=${role.runsHttp} jobs=${role.runsJobs} migrations=${role.runsMigrations}`);

  if (role.runsMigrations) {
    await runMigrations(pool);
    // 权限种子(菜单/动作权限码、super_admin 全量授权与固定绑定)在启动时就同步,
    // 不再等有人打开「权限管理」页才生效——否则新加的动作权限码部署后一直不存在。
    try { await require('./services/adminPermissions.service').ensureSeeded(pool); console.log('[permissions] seeded'); }
    catch (e) { console.error('[permissions] seed failed:', e.message); }
  }

  const afterListen = () => {
    if (role.runsJobs) startJobs();
    else logSkippedJobs();
  };

  if (role.runsHttp) {
    // 挂住 server 句柄:优雅停机第 ③ 步要用它停止接受新连接(ROLE=worker 不监听,_httpServer 保持 null,
    // shutdown() 里的 if (_httpServer) 判断照旧成立)
    _httpServer = app.listen(port, () => {
      console.log(`GPO Payout Gateway API listening on http://localhost:${port}`);
      afterListen();
    });
  } else {
    console.log(`[role] ROLE=${role.ROLE}: not listening for HTTP`);
    afterListen();
  }
}

start().catch(err => {
  console.error('[startup] failed, refusing to start:', err.message);
  process.exit(1);
});
