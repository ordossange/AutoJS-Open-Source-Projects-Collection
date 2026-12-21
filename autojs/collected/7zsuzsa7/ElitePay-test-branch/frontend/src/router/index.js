import { createRouter, createWebHistory } from 'vue-router';
import checkoutRoutes from './checkout.routes.js';

const host = window.location.hostname;
const portalEnv = import.meta.env.VITE_PORTAL || '';
const isDocs = portalEnv === 'docs' || host.startsWith('docs.');
const isAdmin = portalEnv === 'admin' || host.startsWith('admin.');
const isMerchant = portalEnv === 'merchant' || host.startsWith('merchant.');
// 收银台专用门户:中性域名(pay./checkout. 前缀、显式收银台域名,或 VITE_PORTAL=checkout)。
// 只提供 /p/:token,其他路径中性 404 —— 不暴露后台登录/平台信息。
const CHECKOUT_HOSTS = ['paygpo.com', 'www.paygpo.com'];
const isCheckout = portalEnv === 'checkout'
  || host.startsWith('pay.') || host.startsWith('checkout.')
  || CHECKOUT_HOSTS.includes(host);

const adminMobileRoutes = [
  { path: '/m/login', component: () => import('../views/m/MobileLogin.vue'), meta: { public: true, mobile: true } },
  { path: '/m', redirect: '/m/home', meta: { mobile: true } },
  { path: '/m/home', component: () => import('../views/m/MobileHome.vue'), meta: { mobile: true, title: 'Mobile Home' } },
  { path: '/m/dashboard', redirect: '/m/home' },
  { path: '/m/merchants', component: () => import('../views/m/MobileMerchants.vue'), meta: { mobile: true, title: 'Merchants' } },
  { path: '/m/topups', component: () => import('../views/m/MobileTopups.vue'), meta: { mobile: true, title: 'Merchant Topups' } },
  { path: '/m/orders', component: () => import('../views/m/MobileOrders.vue'), meta: { mobile: true, title: 'Payment Orders' } },
  { path: '/m/settlements', component: () => import('../views/m/MobileSettlements.vue'), meta: { mobile: true, title: 'Settlements' } },
  { path: '/m/tasks', component: () => import('../views/m/MobilePayoutTasks.vue'), meta: { mobile: true, title: 'Payout Tasks' } },
  { path: '/m/devices', component: () => import('../views/m/MobileDevices.vue'), meta: { mobile: true, title: 'Devices' } },
  { path: '/m/protocol-accounts', component: () => import('../views/m/MobileProtocolAccounts.vue'), meta: { mobile: true, title: 'Protocol Accounts' } },
  { path: '/m/receiver-accounts', component: () => import('../views/m/MobileReceiverAccounts.vue'), meta: { mobile: true, title: 'Receiver Accounts' } },
  { path: '/m/gcash-sms', component: () => import('../views/m/MobileGcashSms.vue'), meta: { mobile: true, title: 'GCash SMS' } },
  { path: '/m/ip-proxies', component: () => import('../views/m/MobileIpProxies.vue'), meta: { mobile: true, title: 'IP Proxies' } },
  { path: '/m/providers', component: () => import('../views/m/MobileProviders.vue'), meta: { mobile: true, title: 'Providers' } },
  { path: '/m/agents', component: () => import('../views/m/MobileAgents.vue'), meta: { mobile: true, title: 'Agents' } },
  { path: '/m/gateway/channels', component: () => import('../views/m/MobileGatewayChannels.vue'), meta: { mobile: true, title: 'Gateway Channels' } },
  { path: '/m/gateway/providers', redirect: '/m/gateway/channels' },
  { path: '/m/gateway/credentials', redirect: '/m/gateway/channels' },
  { path: '/m/gateway/bindings', redirect: '/m/gateway/channels' },
  { path: '/m/gateway/routing', component: () => import('../views/m/MobileGatewayRouting.vue'), meta: { mobile: true, title: 'Gateway Routing' } },
  { path: '/m/gateway/fees', redirect: '/m/gateway/channels' },
  { path: '/m/gateway/orders', component: () => import('../views/m/MobileGatewayOrders.vue'), meta: { mobile: true, title: 'Gateway Orders' } },
  { path: '/m/logs/balance', component: () => import('../views/m/MobileLogsBalance.vue'), meta: { mobile: true, title: 'Balance Logs' } },
  { path: '/m/logs/callbacks', component: () => import('../views/m/MobileLogsCallbacks.vue'), meta: { mobile: true, title: 'Callback Logs' } },
  { path: '/m/logs/tasks', component: () => import('../views/m/MobileLogsTasks.vue'), meta: { mobile: true, title: 'Task Logs' } },
  { path: '/m/logs/api', component: () => import('../views/m/MobileLogsApi.vue'), meta: { mobile: true, title: 'API Logs' } },
  { path: '/m/logs/login', component: () => import('../views/m/MobileLogsLogin.vue'), meta: { mobile: true, title: 'Login Logs' } },
  { path: '/m/system/settings', component: () => import('../views/m/MobileSystemSettings.vue'), meta: { mobile: true, title: 'System Settings' } },
  { path: '/m/system/regions', component: () => import('../views/m/MobileSystemRegions.vue'), meta: { mobile: true, title: 'Region Overview' } },
  { path: '/m/system/schedulers', component: () => import('../views/m/MobileSystemSchedulers.vue'), meta: { mobile: true, title: 'Schedulers' } },
  { path: '/m/system/sessions', component: () => import('../views/m/MobileSystemSessions.vue'), meta: { mobile: true, title: 'Sessions' } },
  { path: '/m/gateway/test', component: () => import('../views/m/MobileGatewayTest.vue'), meta: { mobile: true, title: 'Gateway Test' } },
  { path: '/m/api-docs', component: () => import('../views/m/MobileApiDocs.vue'), meta: { mobile: true, title: 'API Docs' } },
  { path: '/m/gateway/manual-transfers', component: () => import('../views/m/MobileManualTransfers.vue'), meta: { mobile: true, title: 'Manual Transfers' } },
  { path: '/m/gateway/gpo-orders', component: () => import('../views/m/MobileGpoOrders.vue'), meta: { mobile: true, title: 'GPO Orders' } },
  { path: '/m/system/telegram', component: () => import('../views/m/MobileTelegramBot.vue'), meta: { mobile: true, title: 'Telegram Bot' } },
  { path: '/m/manual', component: () => import('../views/m/MobileManual.vue'), meta: { mobile: true, title: 'Admin Manual' } },
];

// ── Docs routes ───────────────────────────────────────────────────────────────
const docsRoutes = [
  { path: '/:slug?', component: () => import('../views/public/DocsView.vue'), meta: { public: true, title: 'API Docs' } },
  { path: '/:pathMatch(.*)*', redirect: '/' },
];

// ── Admin routes ──────────────────────────────────────────────────────────────
const adminRoutes = [
  ...adminMobileRoutes,
  { path: '/login',     component: () => import('../views/admin/LoginView.vue'),    meta: { public: true } },
  { path: '/sso-login', component: () => import('../views/admin/SsoLoginView.vue'), meta: { public: true } },
  {
    path: '/',
    component: () => import('../views/admin/AdminLayout.vue'),
    children: [
      { path: '', redirect: '/dashboard' },
      { path: 'dashboard',      component: () => import('../views/admin/AdminDashboardView.vue'), meta: { title: 'Dashboard' } },
      { path: 'merchants',      component: () => import('../views/admin/MerchantsView.vue'),  meta: { titleKey: 'nav.merchants', title: 'Merchants' } },
      { path: 'topups',         component: () => import('../views/admin/TopupsView.vue'),     meta: { titleKey: 'nav.topups', title: 'Merchant Topups' } },
      { path: 'topup-pool',     component: () => import('../views/admin/TopupPoolView.vue'),  meta: { titleKey: 'nav.topupPool', title: 'Topup Pool' } },
      { path: 'merchant-balance-logs', component: () => import('../views/admin/BalanceLogsView.vue'), meta: { titleKey: 'nav.merchantBalanceLogs', title: 'Merchant Balance Logs' } },
      { path: 'payment-orders', component: () => import('../views/admin/OrdersView.vue'),     meta: { titleKey: 'nav.paymentOrders', title: 'Payment Orders' } },
      { path: 'api-docs',       component: () => import('../views/admin/ApiDocsView.vue'),    meta: { titleKey: 'nav.apiDocs', title: 'API Docs' } },
      { path: 'ops/devices',      component: () => import('../views/CloudDevicesView.vue'),    meta: { titleKey: 'nav.devices', title: 'Devices' } },
      { path: 'ops/cloud-phones', redirect: '/ops/devices' },
      { path: 'ops/bindings',     redirect: '/ops/devices' },
      { path: 'ops/device',       redirect: '/ops/devices' },
      { path: 'ops/tasks',             component: () => import('../views/PayoutTasksView.vue'),             meta: { titleKey: 'nav.gpoPayoutTasks', title: 'Payout Tasks' } },
      { path: 'ops/task/:id',          component: () => import('../views/TaskDetailView.vue'),              meta: { titleKey: 'nav.taskDetail', title: 'Task Detail' }, props: route => ({ taskId: Number(route.params.id) }) },
      { path: 'ops/receiver-accounts', component: () => import('../views/admin/ReceiverAccountsView.vue'), meta: { titleKey: 'nav.receiverAccounts', title: 'Receiver Accounts' } },
      { path: 'ops/gcash-sms',         component: () => import('../views/admin/GcashSmsView.vue'),        meta: { titleKey: 'nav.gcashSms', title: 'GCash SMS' } },
      { path: 'reports',               component: () => import('../views/admin/ReportsView.vue'),         meta: { titleKey: 'nav.reports', title: 'Reports' } },
      { path: 'reconciliation',        component: () => import('../views/admin/ReconciliationView.vue'),  meta: { titleKey: 'nav.reconciliation', title: 'Daily Reconciliation' } },
      { path: 'ops/protocol-accounts', component: () => import('../views/admin/ProtocolAccountsView.vue'), meta: { titleKey: 'nav.protocolAccounts' } },
      { path: 'ops/coins',             component: () => import('../views/admin/CoinsView.vue'),           meta: { titleKey: 'nav.coins', title: 'Coins Personal' } },
      { path: 'ops/coins-biz',         component: () => import('../views/admin/CoinsBizView.vue'),        meta: { titleKey: 'nav.coinsBiz', title: 'Coins Business' } },
      { path: 'ops/paymongo',          component: () => import('../views/admin/PayMongoView.vue'),        meta: { titleKey: 'nav.paymongo', title: 'PayMongo' } },
      { path: 'ops/ip-proxies',        component: () => import('../views/admin/IpProxiesView.vue'),        meta: { titleKey: 'nav.ipProxies' } },
      { path: 'providers',           component: () => import('../views/admin/AccountProvidersView.vue'),   meta: { titleKey: 'nav.accountProviders', title: 'Account Providers' } },
      { path: 'agents',              component: () => import('../views/admin/AgentsView.vue'),               meta: { titleKey: 'nav.agents', title: 'Agents' } },
      { path: 'settlements',         component: () => import('../views/admin/SettlementsView.vue'),          meta: { titleKey: 'nav.settlements', title: 'Settlements' } },
      { path: 'system/settings',    component: () => import('../views/admin/SystemSettingsView.vue'),      meta: { titleKey: 'nav.systemSettings', title: 'System Settings' } },
      { path: 'system/regions',     component: () => import('../views/admin/SystemRegionOverviewView.vue'), meta: { titleKey: 'nav.regionOverview', title: 'Region Overview' } },
      { path: 'system/schedulers',  component: () => import('../views/admin/SchedulerStatusView.vue'),     meta: { titleKey: 'nav.schedulerStatus', title: 'Scheduler Status' } },
      { path: 'system/telegram',    component: () => import('../views/admin/TelegramBotView.vue'),         meta: { titleKey: 'nav.telegramBot', title: 'Telegram Bot' } },
      { path: 'system/sessions',    component: () => import('../views/admin/AdminSessionsView.vue'),       meta: { titleKey: 'nav.onlineSessions', title: '在线会话' } },
      { path: 'system/permissions', component: () => import('../views/admin/PermissionsView.vue'),         meta: { titleKey: 'nav.permissions', title: '权限管理' } },
      // Four-party gateway
      { path: 'gateway/channels',     component: () => import('../views/admin/gateway/ChannelsView.vue'),           meta: { titleKey: 'nav.channels', title: 'Channels' } },
      // Legacy: providers / credentials / bindings merged into the unified Channels view
      { path: 'gateway/providers',    redirect: '/gateway/channels' },
      { path: 'gateway/credentials',  redirect: '/gateway/channels' },
      { path: 'gateway/bindings',     redirect: '/gateway/channels' },
      { path: 'gateway/routing',      component: () => import('../views/admin/gateway/RoutingRulesView.vue'),       meta: { titleKey: 'nav.gatewayRouting', title: 'Routing Rules' } },
      // Channel cost fees are now managed per-channel inside the Channels view.
      { path: 'gateway/fees',          redirect: '/gateway/channels' },
      // Merchant fees are set in Merchant Management (商户管理) — this page was removed from the gateway group.
      { path: 'gateway/merchant-fees', redirect: '/merchants' },
      { path: 'gateway/manual-transfers', component: () => import('../views/admin/gateway/ManualTransfersView.vue'), meta: { titleKey: 'nav.manualOrders', title: '手动转账订单' } },
      { path: 'gateway/gpo-orders',       component: () => import('../views/admin/gateway/GpoOrdersView.vue'),       meta: { titleKey: 'nav.underlyingOrders' } },
      { path: 'gateway/gpo-deposits',     component: () => import('../views/admin/gateway/GpoDepositsView.vue'),     meta: { titleKey: 'nav.gpoDeposits', title: 'GPO 代收订单' } },
      { path: 'gateway/gpo-deposits/:id', component: () => import('../views/admin/gateway/GpoDepositDetailView.vue'), meta: { titleKey: 'nav.gpoDeposits', title: 'GPO 代收详情' }, props: route => ({ id: Number(route.params.id) }) },
      { path: 'gateway/deposit-accounts', component: () => import('../views/admin/gateway/DepositAccountsView.vue'), meta: { titleKey: 'nav.depositAccounts', title: '存款账号' } },
      { path: 'gateway/test',          component: () => import('../views/admin/gateway/GatewayTestView.vue'),       meta: { titleKey: 'nav.gatewayTest', title: 'Gateway Test Tool' } },
      { path: 'gateway/orders',        component: () => import('../views/admin/gateway/GatewayOrdersView.vue'),     meta: { titleKey: 'nav.orderMgmt', title: '订单管理' } },
      // legacy redirects
      { path: 'gateway/payout-tasks',  redirect: '/gateway/orders' },
      { path: 'logs/balance',    redirect: '/merchant-balance-logs' },
      { path: 'logs/callbacks',  component: () => import('../views/admin/CallbackLogsView.vue'),  meta: { title: 'Callback Logs', titleKey: 'callbackLogs.title' } },
      { path: 'logs/tasks',      component: () => import('../views/admin/TaskLogsView.vue'),      meta: { title: 'Task Logs', titleKey: 'taskLogs.title' } },
      { path: 'logs/api',        component: () => import('../views/admin/ApiLogsView.vue'),       meta: { title: 'API Logs', titleKey: 'apiLogs.title' } },
      { path: 'logs/login',      component: () => import('../views/admin/LoginLogsView.vue'),     meta: { title: 'Login Logs', titleKey: 'loginLogs.title' } },
      { path: 'manual',          component: () => import('../views/admin/AdminManualView.vue'),      meta: { titleKey: 'nav.adminManual' } },
    ],
  },
  { path: '/:pathMatch(.*)', redirect: '/merchants' },
];

// ── Merchant routes ───────────────────────────────────────────────────────────
const merchantRoutes = [
  { path: '/login',     component: () => import('../views/merchant/LoginView.vue'),      meta: { public: true } },
  { path: '/setup-2fa', component: () => import('../views/merchant/TwoFASetupView.vue'), meta: { public: true } },
  {
    path: '/',
    component: () => import('../views/merchant/MerchantLayout.vue'),
    children: [
      { path: '', redirect: '/dashboard' },
      { path: 'dashboard',      component: () => import('../views/merchant/DashboardView.vue'),    meta: { title: 'Dashboard' } },
      { path: 'topups',         component: () => import('../views/merchant/TopupsView.vue'),       meta: { title: 'Topups' } },
      { path: 'balance-logs',   component: () => import('../views/merchant/BalanceLogsView.vue'),  meta: { titleKey: 'nav.merchantBalanceLogs', title: 'Balance Logs' } },
      { path: 'payment-orders', component: () => import('../views/merchant/OrdersView.vue'),       meta: { title: 'Payment Orders' } },
      { path: 'users',          component: () => import('../views/merchant/UsersView.vue'),        meta: { title: 'Personnel' } },
      { path: 'payout-tasks',   component: () => import('../views/merchant/PayoutTasksView.vue'),  meta: { title: 'Payout Tasks' } },
      { path: 'deposit-orders', component: () => import('../views/merchant/DepositOrdersView.vue'), meta: { title: 'Deposit Orders', titleKey: 'nav.depositOrders' } },
      { path: 'api-settings',   component: () => import('../views/merchant/ApiSettingsView.vue'),  meta: { title: 'API Settings' } },
    ],
  },
  { path: '/:pathMatch(.*)', redirect: '/dashboard' },
];

// Fallback: default to admin for localhost with no portal env.
// 收银台 /p/:token 是面向客户的公开页,与门户无关且必须先于各门户的 catch-all 匹配,
// 因此无条件前置到最终路由表(独立域名/任意门户下都可访问)。
// 收银台专用门户:只有 /p/:token + 中性 404,其余门户仍前置 checkout 路由。
const checkoutOnlyRoutes = [
  ...checkoutRoutes,
  { path: '/:pathMatch(.*)*', component: () => import('../views/checkout/CheckoutNotFound.vue'), meta: { public: true } },
];
const routes = isCheckout
  ? checkoutOnlyRoutes
  : [
      ...checkoutRoutes,
      ...(isDocs ? docsRoutes : (isMerchant ? merchantRoutes : adminRoutes)),
    ];

const adminPathPermissions = [
  [/^\/dashboard$/, 'menu.dashboard'],
  [/^\/ops\/devices/, 'menu.ops.devices'],
  [/^\/ops\/ip-proxies/, 'menu.ops.ip_proxies'],
  [/^\/ops\/protocol-accounts/, 'menu.ops.protocol_accounts'],
  [/^\/ops\/tasks/, 'menu.ops.tasks'],
  [/^\/ops\/task\//, 'menu.ops.tasks'],
  [/^\/ops\/receiver-accounts/, 'menu.ops.receiver_accounts'],
  [/^\/gateway\/channels/, 'menu.gateway.channels'],
  [/^\/gateway\/routing/, 'menu.gateway.routing'],
  [/^\/gateway\/test/, 'menu.gateway.test'],
  [/^\/merchants/, 'menu.merchant.merchants'],
  [/^\/topup-pool/, 'menu.merchant.topup_pool'],
  [/^\/topups/, 'menu.merchant.topups'],
  [/^\/merchant-balance-logs/, 'menu.merchant.balance_logs'],
  [/^\/api-docs/, 'menu.merchant.api_docs'],
  [/^\/gateway\/manual-transfers/, 'menu.orders.manual'],
  [/^\/gateway\/gpo-orders/, 'menu.orders.underlying'],
  [/^\/gateway\/gpo-deposits/, 'menu.ops.tasks'],
  [/^\/gateway\/deposit-accounts/, 'menu.ops.receiver_accounts'],
  [/^\/gateway\/orders/, 'menu.orders'],
  [/^\/reconciliation/, 'menu.orders.reconciliation'],
  [/^\/providers/, 'menu.partner.providers'],
  [/^\/agents/, 'menu.partner.agents'],
  [/^\/settlements/, 'menu.partner.settlements'],
  [/^\/system\/settings/, 'menu.system.settings'],
  [/^\/system\/regions/, 'menu.system.regions'],
  [/^\/system\/schedulers/, 'menu.system.schedulers'],
  [/^\/system\/telegram/, 'menu.system.telegram'],
  [/^\/system\/sessions/, 'menu.system.sessions'],
  [/^\/system\/permissions/, 'menu.system.permissions'],
  [/^\/logs\/callbacks/, 'menu.logs.callbacks'],
  [/^\/logs\/tasks/, 'menu.logs.tasks'],
  [/^\/logs\/api/, 'menu.logs.api'],
  [/^\/logs\/login/, 'menu.logs.login'],
  [/^\/manual/, 'menu.manual'],
];

const router = createRouter({
  history: createWebHistory(),
  routes,
});

// ── Auth guards ───────────────────────────────────────────────────────────────
router.beforeEach((to) => {
  if (to.meta?.public) return true;

  if (isCheckout) return true;   // 收银台门户全公开,绝不跳后台登录
  if (isDocs) return true;
  if (isMerchant) {
    const token = localStorage.getItem('gw_merchant_token');
    if (!token) return '/login';
  } else {
    const token = localStorage.getItem('gw_admin_token');
    if (!token) return to.meta?.mobile ? '/m/login' : '/login';
    if (!to.meta?.mobile) {
      let user = null;
      try { user = JSON.parse(localStorage.getItem('gw_admin_user') || 'null'); } catch {}
      const permissions = user?.permissions || [];
      if (user?.role !== 'admin' && user?.permissions !== undefined) {
        const match = adminPathPermissions.find(([pattern]) => pattern.test(to.path));
        if (match && to.path !== '/dashboard' && !permissions.includes(match[1])) {
          return '/dashboard';
        }
      }
    }
  }
  return true;
});

export { isAdmin, isMerchant };
export default router;
