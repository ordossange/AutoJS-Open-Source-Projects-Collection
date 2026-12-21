const BASE = (import.meta.env.DEV && import.meta.env.VITE_API_BASE_URL)
  ? import.meta.env.VITE_API_BASE_URL.replace(/\/$/, '')
  : '/api';

const FILE_BASE = BASE.replace(/\/api$/, '');

export function resolveFileUrl(path) {
  if (!path) return '';
  if (path.startsWith('http')) return path;
  return FILE_BASE + path;
}

function token() { return localStorage.getItem('gw_admin_token') || ''; }

async function req(path, options = {}) {
  const url = BASE + path;
  const res = await fetch(url, {
    headers: { 'Content-Type': 'application/json', Authorization: 'Bearer ' + token(), ...(options.headers || {}) },
    ...options
  });
  let data;
  try {
    data = await res.json();
  } catch {
    const text = await res.text().catch(() => '');
    console.error('[API] Non-JSON response', options.method || 'GET', url, res.status, text.slice(0, 300));
    throw new Error(`[${options.method || 'GET'} ${path}] HTTP ${res.status}: server returned non-JSON response`);
  }
  if (!res.ok || data.ok === false) throw new Error(data.message || `HTTP ${res.status}`);
  return data.data;
}

export const adminApi = {
  login:    (body) => req('/admin/auth/login',     { method: 'POST', body: JSON.stringify(body) }),
  authConfig: ()   => req('/admin/auth/config'),
  ssoLogin: (token) => req('/admin/auth/sso-login', { method: 'POST', body: JSON.stringify({ token }) }),
  me:       ()     => req('/admin/auth/me'),
  logout:   ()     => req('/admin/auth/logout', { method: 'POST', body: '{}' }),
  bindPushToken: (body) => req('/admin/auth/bind-push-token', { method: 'POST', body: JSON.stringify(body) }),
  getSessions:    ()    => req('/admin/auth/sessions'),
  revokeSession:  (id)  => req(`/admin/auth/sessions/${id}`, { method: 'DELETE' }),
  revokeAllSessions: () => req('/admin/auth/sessions/revoke-all', { method: 'POST', body: '{}' }),

  permissionTree: () => req('/admin/permissions/tree'),
  permissionRoles: () => req('/admin/permissions/roles'),
  createPermissionRole: (b) => req('/admin/permissions/roles', { method: 'POST', body: JSON.stringify(b) }),
  updatePermissionRole: (id, b) => req(`/admin/permissions/roles/${id}`, { method: 'PATCH', body: JSON.stringify(b) }),
  updateRolePermissions: (id, permissions) => req(`/admin/permissions/roles/${id}/permissions`, { method: 'PUT', body: JSON.stringify({ permissions }) }),
  permissionUsers: () => req('/admin/permissions/users'),
  permissionAudit: (days = 7) => req('/admin/permissions/audit?days=' + days),
  updateUserRoles: (id, role_ids) => req(`/admin/permissions/users/${id}/roles`, { method: 'PUT', body: JSON.stringify({ role_ids }) }),

  merchants:       (q) => req('/admin/merchants?' + new URLSearchParams(q)),
  merchantSetEnvironment: (id, environment) => req(`/admin/merchants/${id}/environment`, { method: 'PATCH', body: JSON.stringify({ environment }) }),
  createMerchant:  (b) => req('/admin/merchants', { method: 'POST', body: JSON.stringify(b) }),
  getMerchant:     (id) => req(`/admin/merchants/${id}`),
  adjustMerchantBalance: (id, b) => req(`/admin/merchants/${id}/adjust-balance`, { method: 'POST', body: JSON.stringify(b) }),
  updateMerchant:  (id, b) => req(`/admin/merchants/${id}`, { method: 'PATCH', body: JSON.stringify(b) }),
  setStatus:       (id, status) => req(`/admin/merchants/${id}/status`, { method: 'PATCH', body: JSON.stringify({ status }) }),
  resetApiSecret:  (id) => req(`/admin/merchants/${id}/reset-api-secret`, { method: 'POST', body: '{}' }),
  createUser:      (id, b) => req(`/admin/merchants/${id}/users`, { method: 'POST', body: JSON.stringify(b) }),
  resetPwd:        (id, uid, pw) => req(`/admin/merchants/${id}/users/${uid}/reset-password`, { method: 'POST', body: JSON.stringify({ new_password: pw }) }),
  reset2fa:        (id, uid) => req(`/admin/merchants/${id}/users/${uid}/reset-2fa`, { method: 'POST', body: '{}' }),

  topups:       (q) => req('/admin/merchant-topups?' + new URLSearchParams(q)),
  getTopup:     (id) => req(`/admin/merchant-topups/${id}`),
  createTopup:  (b)  => req('/admin/merchant-topups',             { method: 'POST', body: JSON.stringify(b) }),
  assignBank:   (id, b) => req(`/admin/merchant-topups/${id}/assign-bank`, { method: 'POST', body: JSON.stringify(b) }),
  confirmTopup: (id, b) => req(`/admin/merchant-topups/${id}/confirm`, { method: 'POST', body: JSON.stringify(b || {}) }),
  rejectTopup:  (id, b) => req(`/admin/merchant-topups/${id}/reject`,  { method: 'POST', body: JSON.stringify(b || {}) }),
  correctTopup: (id, b) => req(`/admin/merchant-topups/${id}/correct`, { method: 'POST', body: JSON.stringify(b || {}) }),

  // Coins(独立 coins-web 服务,多账号池,网关转调)
  coinsAccounts: () => req('/admin/coins/accounts'),
  coinsBalance:  (id) => req(`/admin/coins/accounts/${id}/balance`),
  coinsReceived: (id, q) => req(`/admin/coins/accounts/${id}/received?` + new URLSearchParams(q || {})),
  coinsTransactions: (id, q) => req(`/admin/coins/accounts/${id}/transactions?` + new URLSearchParams(q || {})),
  coinsRelogin:  (id) => req(`/admin/coins/accounts/${id}/relogin`, { method: 'POST' }),
  coinsSetLogin: (id, b) => req(`/admin/coins/accounts/${id}/login`, { method: 'POST', body: JSON.stringify(b || {}) }),
  coinsHarvest:  (id) => req(`/admin/coins/accounts/${id}/harvest`, { method: 'POST', body: '{}' }),
  coinsScan:     () => req('/admin/coins/scan', { method: 'POST', body: '{}' }),
  // Coins 转账(代付/提现)——后台人工确认出款
  coinsChannels:      (q = '') => req('/admin/coins/transfer/channels' + (q ? `?q=${encodeURIComponent(q)}` : '')),
  coinsOnsiteAccounts:(q = '') => req('/admin/coins/onsite-accounts' + (q ? `?q=${encodeURIComponent(q)}` : '')),
  coinsAvail:         (id) => req(`/admin/coins/accounts/${id}/avail-for-withdraw`),
  coinsRequiredAuth:  (id, q) => req(`/admin/coins/accounts/${id}/required-auth-type?` + new URLSearchParams(q || {})),
  coinsTransfer:      (b) => req('/admin/coins/transfer', { method: 'POST', body: JSON.stringify(b || {}) }),
  coinsTransferOrder: (id, orderId) => req(`/admin/coins/accounts/${id}/transfer-order/${orderId}`),
  // Coins 内充自动上分:收款账号池 + 轮巡
  coinsPool:        () => req('/admin/coins/pool'),
  coinsPoolUpsert:  (b) => req('/admin/coins/pool', { method: 'POST', body: JSON.stringify(b || {}) }),
  coinsPoolEnabled: (id, enabled) => req(`/admin/coins/pool/${id}/enabled`, { method: 'POST', body: JSON.stringify({ enabled }) }),
  coinsPollNow:     () => req('/admin/coins/poll', { method: 'POST', body: '{}' }),
  coinsAutoCredit:  (enabled) => req('/admin/coins/auto-credit', { method: 'POST', body: JSON.stringify({ enabled }) }),
  coinsPollerStatus:() => req('/admin/coins/poller/status'),
  // PayMongo 出款(Wallet → GCash/银行),后台人工确认出款
  paymongoOverview:       () => req('/admin/paymongo/overview'),
  paymongoInstitutions:   (q) => req('/admin/paymongo/institutions?' + new URLSearchParams(q || {})),
  paymongoOnsiteAccounts: (q = '') => req('/admin/paymongo/onsite-accounts' + (q ? `?q=${encodeURIComponent(q)}` : '')),
  paymongoTransfer:       (b) => req('/admin/paymongo/transfer', { method: 'POST', body: JSON.stringify(b || {}) }),
  paymongoTransfers:      (q) => req('/admin/paymongo/transfers?' + new URLSearchParams(q || {})),
  paymongoTransferSync:   (id) => req(`/admin/paymongo/transfers/${id}/sync`, { method: 'POST', body: '{}' }),
  paymongoSyncNow:        () => req('/admin/paymongo/sync', { method: 'POST', body: '{}' }),
  paymongoSyncStatus:     () => req('/admin/paymongo/sync/status'),
  paymongoSettings:       (b) => req('/admin/paymongo/settings', { method: 'POST', body: JSON.stringify(b || {}) }),
  paymongoWebhooks:       () => req('/admin/paymongo/webhooks'),
  paymongoRegisterWebhook:(b) => req('/admin/paymongo/webhooks/register', { method: 'POST', body: JSON.stringify(b || {}) }),
  paymongoFundingQr:      (q) => req('/admin/paymongo/funding-qr?' + new URLSearchParams(q || {})),
  // Coins Business(官方 API,只读)
  coinsBizOverview: () => req('/admin/coins-biz/overview'),
  coinsBizBalance:  (asset) => req('/admin/coins-biz/balance?asset=' + encodeURIComponent(asset || 'PHP')),
  coinsBizRuntime:  () => req('/admin/coins-biz/runtime'),
  paymongoReconcile:      (b) => req('/admin/paymongo/reconcile', { method: 'POST', body: JSON.stringify(b || {}) }),

  // 商户内充池(通道无关:Coins/银行/USDT)
  topupChannels:    () => req('/admin/topup/channels'),
  topupPool:        (channel) => req('/admin/topup/pool?channel=' + encodeURIComponent(channel || 'COINS')),
  topupPoolUpsert:  (b) => req('/admin/topup/pool', { method: 'POST', body: JSON.stringify(b || {}) }),
  topupPoolEnabled: (channel, ref, enabled) => req(`/admin/topup/pool/${encodeURIComponent(channel)}/${encodeURIComponent(ref)}/enabled`, { method: 'POST', body: JSON.stringify({ enabled }) }),
  topupPoolLimits:  (channel, ref, b) => req(`/admin/topup/pool/${encodeURIComponent(channel)}/${encodeURIComponent(ref)}/limits`, { method: 'POST', body: JSON.stringify(b || {}) }),
  topupAutoCredit:  (channel, enabled) => req('/admin/topup/auto-credit', { method: 'POST', body: JSON.stringify({ channel, enabled }) }),
  topupAssign:      (topupId) => req(`/admin/topup/topups/${topupId}/assign`, { method: 'POST', body: '{}' }),
  topupConfirm:     (topupId, b) => req(`/admin/topup/topups/${topupId}/confirm`, { method: 'POST', body: JSON.stringify(b || {}) }),
  topupPollNow:     () => req('/admin/topup/poll', { method: 'POST', body: '{}' }),
  topupPaymongoSyncWallet: () => req('/admin/topup/paymongo/sync-wallet', { method: 'POST', body: '{}' }),
  topupPollerStatus:() => req('/admin/topup/poller/status'),

  orderStats: (q = {}) => req('/admin/payment-orders/stats?' + new URLSearchParams(q)),
  orders:    (q)  => req('/admin/payment-orders?' + new URLSearchParams(q)),
  getOrder:  (id) => req(`/admin/payment-orders/${id}`),
  resendDepositCallback: (id) => req(`/admin/payment-orders/${id}/resend-callback`, { method: 'POST', body: '{}' }),

  apiDocs:        (q = {}) => req('/admin/api-docs?' + new URLSearchParams(q)),
  getApiDoc:      (id) => req(`/admin/api-docs/${id}`),
  createApiDoc:   (b) => req('/admin/api-docs', { method: 'POST', body: JSON.stringify(b) }),
  updateApiDoc:   (id, b) => req(`/admin/api-docs/${id}`, { method: 'PATCH', body: JSON.stringify(b) }),
  publishApiDoc:  (id) => req(`/admin/api-docs/${id}/publish`, { method: 'POST', body: '{}' }),

  reportSummary:         (q = {}) => req('/admin/reports/summary?' + new URLSearchParams(q)),

  // Daily reconciliation (每日对账)
  reconBatches:          (q = {}) => req('/admin/reconciliation/batches?' + new URLSearchParams(q)),
  reconDiffs:            (id) => req(`/admin/reconciliation/batches/${id}/diffs`),
  reconRun:              (b) => req('/admin/reconciliation/run', { method: 'POST', body: JSON.stringify(b) }),
  reconResolve:          (id, b) => req(`/admin/reconciliation/diffs/${id}/resolve`, { method: 'POST', body: JSON.stringify(b || {}) }),

  receiverAccounts:      (q = {}) => req('/admin/receiver-accounts?' + new URLSearchParams(q)),
  lookupReceiver:        (account_no) => req('/admin/receiver-accounts/lookup?' + new URLSearchParams({ account_no })),
  getReceiverAccount:    (id) => req(`/admin/receiver-accounts/${id}`),
  setReceiverRegion:     (id, region) => req(`/admin/receiver-accounts/${id}/set-region`, { method: 'POST', body: JSON.stringify({ region }) }),
  setReceiverStatus:     (id, status) => req(`/admin/receiver-accounts/${id}/status`, { method: 'POST', body: JSON.stringify({ status }) }),
  batchSetReceiverRegion: (ids, region) => req('/admin/receiver-accounts/batch-set-region', { method: 'POST', body: JSON.stringify({ ids, region }) }),
  batchSetReceiverStatus: (ids, status) => req('/admin/receiver-accounts/batch-status', { method: 'POST', body: JSON.stringify({ ids, status }) }),

  getDashboard:           () => req('/admin/system/dashboard'),
  getSystemSettings:      (q = {}) => req('/admin/system/settings?' + new URLSearchParams(q)),
  updateSystemSetting:    (key, payload) => req(`/admin/system/settings/${encodeURIComponent(key)}`, { method: 'PUT', body: JSON.stringify(payload) }),
  getSystemRegionOverview: () => req('/admin/system/region-overview'),
  getSchedulerStatus:     () => req('/admin/system/scheduler-status'),

  // Balance logs
  getBalanceLogs:    (q = {}) => req('/admin/balance-logs?' + new URLSearchParams(q)),

  // Callback logs
  getCallbackLogs:   (q = {}) => req('/admin/callback-logs?' + new URLSearchParams(q)),
  retryCallback:     (id) => req(`/admin/callback-logs/${id}/retry`, { method: 'POST', body: '{}' }),

  // Task logs
  getTaskLogs:       (q = {}) => req('/admin/task-logs?' + new URLSearchParams(q)),

  // API logs
  getApiLogs:        (q = {}) => req('/admin/api-logs?' + new URLSearchParams(q)),
  getApiLog:         (id) => req(`/admin/api-logs/${id}`),

  // Login logs
  getLoginLogs:      (q = {}) => req('/admin/login-logs?' + new URLSearchParams(q)),

  // Task force operations (admin)
  forceCompleteTask:    (id, body = {}) => req(`/admin/tasks/${id}/force-complete`,     { method: 'POST', body: JSON.stringify(body) }),
  forceCancelTask:      (id, body = {}) => req(`/admin/tasks/${id}/force-cancel`,       { method: 'POST', body: JSON.stringify(body) }),
  requeueTask:          (id, body = {}) => req(`/admin/tasks/${id}/requeue`,            { method: 'POST', body: JSON.stringify(body) }),
  executeProtocolTask:  (id)            => req(`/admin/tasks/${id}/execute-protocol`,   { method: 'POST', body: '{}' }),
  executeBeidouTask:    (id, b)         => req(`/admin/tasks/${id}/execute-beidou`,     { method: 'POST', body: JSON.stringify(b) }),
  executeGalaxyTask:    (id, b)         => req(`/admin/tasks/${id}/execute-galaxy`,     { method: 'POST', body: JSON.stringify(b) }),
  executePgpayTask:     (id, b)         => req(`/admin/tasks/${id}/execute-pgpay`,      { method: 'POST', body: JSON.stringify(b) }),
  retryPayoutCallback:  (id)            => req(`/admin/tasks/${id}/retry-callback`,     { method: 'POST', body: '{}' }),
  tasks:                (q = {})        => req('/tasks?' + new URLSearchParams(q)),
  getTask:              (id)            => req(`/tasks/${id}`),

  // Account Providers (卡商)
  getProviders:           (q = {}) => req('/admin/account-providers?' + new URLSearchParams(q)),
  getProvider:            (id) => req(`/admin/account-providers/${id}`),
  createProvider:         (b) => req('/admin/account-providers', { method: 'POST', body: JSON.stringify(b) }),
  updateProvider:         (id, b) => req(`/admin/account-providers/${id}`, { method: 'PUT', body: JSON.stringify(b) }),
  getProviderCommissions: (id, q = {}) => req(`/admin/account-providers/${id}/commissions?` + new URLSearchParams(q)),
  getProviderDevices:     (id) => req(`/admin/account-providers/${id}/devices`),
  addProviderDevice:      (id, b) => req(`/admin/account-providers/${id}/devices`, { method: 'POST', body: JSON.stringify(b) }),
  removeProviderDevice:   (id, deviceId) => req(`/admin/account-providers/${id}/devices/${deviceId}`, { method: 'DELETE' }),

  // Agents (代理)
  getAgents:              (q = {}) => req('/admin/agents?' + new URLSearchParams(q)),
  getAgent:               (id) => req(`/admin/agents/${id}`),
  createAgent:            (b) => req('/admin/agents', { method: 'POST', body: JSON.stringify(b) }),
  updateAgent:            (id, b) => req(`/admin/agents/${id}`, { method: 'PUT', body: JSON.stringify(b) }),
  getAgentMerchants:      (id) => req(`/admin/agents/${id}/merchants`),
  addAgentMerchant:       (id, b) => req(`/admin/agents/${id}/merchants`, { method: 'POST', body: JSON.stringify(b) }),
  removeAgentMerchant:    (id, mid) => req(`/admin/agents/${id}/merchants/${mid}`, { method: 'DELETE' }),
  getAgentCommissions:    (id, q = {}) => req(`/admin/agents/${id}/commissions?` + new URLSearchParams(q)),

  // Settlements (结算)
  getSettlements:         (q = {}) => req('/admin/settlements?' + new URLSearchParams(q)),
  previewSettlement:      (q = {}) => req('/admin/settlements/preview?' + new URLSearchParams(q)),
  createSettlement:       (b) => req('/admin/settlements', { method: 'POST', body: JSON.stringify(b) }),
  paySettlement:          (id, b = {}) => req(`/admin/settlements/${id}/pay`, { method: 'POST', body: JSON.stringify(b) }),
  pushSettlementToGpo:    (id) => req(`/admin/settlements/${id}/push-gpo`, { method: 'POST', body: '{}' }),

  // Four-party gateway — Phase 1
  getGatewayProviders:      (q = {}) => req('/admin/gateway/providers?' + new URLSearchParams(q)),
  getGatewayProvider:       (id) => req(`/admin/gateway/providers/${id}`),
  createGatewayProvider:    (b) => req('/admin/gateway/providers', { method: 'POST', body: JSON.stringify(b) }),
  updateGatewayProvider:    (id, b) => req(`/admin/gateway/providers/${id}`, { method: 'PATCH', body: JSON.stringify(b) }),
  deleteGatewayProvider:    (id) => req(`/admin/gateway/providers/${id}`, { method: 'DELETE' }),

  getGatewayCredentials:    (q = {}) => req('/admin/gateway/credentials?' + new URLSearchParams(q)),
  createGatewayCredential:  (b) => req('/admin/gateway/credentials', { method: 'POST', body: JSON.stringify(b) }),
  updateGatewayCredential:  (id, b) => req(`/admin/gateway/credentials/${id}`, { method: 'PATCH', body: JSON.stringify(b) }),
  deleteGatewayCredential:  (id) => req(`/admin/gateway/credentials/${id}`, { method: 'DELETE' }),

  getGatewayBindings:       (q = {}) => req('/admin/gateway/bindings?' + new URLSearchParams(q)),
  createGatewayBinding:     (b) => req('/admin/gateway/bindings', { method: 'POST', body: JSON.stringify(b) }),
  updateGatewayBinding:     (id, b) => req(`/admin/gateway/bindings/${id}`, { method: 'PATCH', body: JSON.stringify(b) }),
  deleteGatewayBinding:     (id) => req(`/admin/gateway/bindings/${id}`, { method: 'DELETE' }),

  getRoutingRules:          (q = {}) => req('/admin/gateway/routing?' + new URLSearchParams(q)),
  createRoutingRule:        (b) => req('/admin/gateway/routing', { method: 'POST', body: JSON.stringify(b) }),
  updateRoutingRule:        (id, b) => req(`/admin/gateway/routing/${id}`, { method: 'PATCH', body: JSON.stringify(b) }),
  deleteRoutingRule:        (id) => req(`/admin/gateway/routing/${id}`, { method: 'DELETE' }),
  routingDryRun:            (b) => req('/admin/gateway/routing/dry-run', { method: 'POST', body: JSON.stringify(b) }),

  getFeeRules:              (q = {}) => req('/admin/gateway/fees?' + new URLSearchParams(q)),
  createFeeRule:            (b) => req('/admin/gateway/fees', { method: 'POST', body: JSON.stringify(b) }),
  updateFeeRule:            (id, b) => req(`/admin/gateway/fees/${id}`, { method: 'PATCH', body: JSON.stringify(b) }),
  deleteFeeRule:            (id) => req(`/admin/gateway/fees/${id}`, { method: 'DELETE' }),

  getMerchantFeeRules:      (q = {}) => req('/admin/gateway/merchant-fees?' + new URLSearchParams(q)),
  createMerchantFeeRule:    (b) => req('/admin/gateway/merchant-fees', { method: 'POST', body: JSON.stringify(b) }),
  updateMerchantFeeRule:    (id, b) => req(`/admin/gateway/merchant-fees/${id}`, { method: 'PATCH', body: JSON.stringify(b) }),
  deleteMerchantFeeRule:    (id) => req(`/admin/gateway/merchant-fees/${id}`, { method: 'DELETE' }),
  calculateMerchantFee:     (b) => req('/admin/gateway/merchant-fees/calculate', { method: 'POST', body: JSON.stringify(b) }),

  // Merchant settlements (下发)
  getMerchantSettlements:   (q = {}) => req('/admin/merchant-settlements?' + new URLSearchParams(q)),
  createMerchantSettlement: (b) => req('/admin/merchant-settlements', { method: 'POST', body: JSON.stringify(b) }),
  payMerchantSettlement:    (id) => req(`/admin/merchant-settlements/${id}/pay`, { method: 'POST', body: '{}' }),
  cancelMerchantSettlement: (id) => req(`/admin/merchant-settlements/${id}/cancel`, { method: 'POST', body: '{}' }),

  // Beidou (北斗支付) admin operations
  getBeidouBalance:         (credential_id) => req(`/admin/gateway/beidou/balance?credential_id=${credential_id}`),
  queryBeidouPayout:        (b) => req('/admin/gateway/beidou/query-payout',  { method: 'POST', body: JSON.stringify(b) }),
  queryBeidouDeposit:       (b) => req('/admin/gateway/beidou/query-deposit', { method: 'POST', body: JSON.stringify(b) }),

  // Galaxy (銀河系統) admin operations
  getGalaxyBalance:         (credential_id) => req(`/admin/gateway/galaxy/balance?credential_id=${credential_id}`),
  queryGalaxyOrder:         (b) => req('/admin/gateway/galaxy/query-order', { method: 'POST', body: JSON.stringify(b) }),

  // PGPay admin operations
  getPgpayBalance:          (credential_id, currency = '') => req(`/admin/gateway/pgpay/balance?` + new URLSearchParams({ credential_id, ...(currency ? { currency } : {}) })),
  queryPgpayPayout:         (b) => req('/admin/gateway/pgpay/query-payout',  { method: 'POST', body: JSON.stringify(b) }),
  queryPgpayDeposit:        (b) => req('/admin/gateway/pgpay/query-deposit', { method: 'POST', body: JSON.stringify(b) }),

  // Gateway test tool
  gatewayTestRoute:         (b) => req('/admin/gateway/test/route',   { method: 'POST', body: JSON.stringify(b) }),
  gatewayTestPing:          (b) => req('/admin/gateway/test/ping',    { method: 'POST', body: JSON.stringify(b) }),
  gatewayTestDeposit:       (b) => req('/admin/gateway/test/deposit', { method: 'POST', body: JSON.stringify(b) }),
  gatewayTestPayout:        (b) => req('/admin/gateway/test/payout',  { method: 'POST', body: JSON.stringify(b) }),
  gatewayTestGpoDeposit:    (b) => req('/admin/gateway/test/gpo-deposit', { method: 'POST', body: JSON.stringify(b) }),

  // Gateway Payout Tasks
  getGatewayPayoutTasks:    (q = {}) => req('/admin/gateway/payout-tasks?' + new URLSearchParams(q)),
  payoutTaskSandboxSimulate: (id, result) => req(`/admin/gateway/payout-tasks/${id}/sandbox-simulate`, { method: 'POST', body: JSON.stringify({ result }) }),
  gpoDepositSandboxSimulate: (id, result) => req(`/admin/gpo-deposits/${id}/sandbox-simulate`, { method: 'POST', body: JSON.stringify({ result }) }),
  getGatewayPayoutTask:     (id)     => req(`/admin/gateway/payout-tasks/${id}`),
  getGatewayPayoutStats:    (q = {}) => req('/admin/gateway/payout-tasks/stats?' + new URLSearchParams(q)),

  // GPO Protocol Accounts
  getProtocolAccounts:       (q = {}) => req('/admin/protocol-accounts?' + new URLSearchParams(q)),
  createProtocolAccount:     (b) => req('/admin/protocol-accounts', { method: 'POST', body: JSON.stringify(b) }),
  updateProtocolAccount:     (id, b) => req(`/admin/protocol-accounts/${id}`, { method: 'PATCH', body: JSON.stringify(b) }),
  deleteProtocolAccount:     (id) => req(`/admin/protocol-accounts/${id}`, { method: 'DELETE' }),
  clearProtocolSession:      (id) => req(`/admin/protocol-accounts/${id}/clear-session`, { method: 'POST', body: '{}' }),
  loginProtocolAccount:      (id) => req(`/admin/protocol-accounts/${id}/login`,         { method: 'POST', body: '{}' }),
  syncProtocolFromGpo:       (id) => req(`/admin/protocol-accounts/${id}/sync-from-gpo`, { method: 'POST', body: '{}' }),
  fetchGpoAppId:             (id) => req(`/cloud-phone-bindings/${id}/fetch-gpo-app-id`,  { method: 'POST', body: '{}' }),
  getProtocolBalance:        (id) => req(`/admin/protocol-accounts/${id}/balance`,        { method: 'POST', body: '{}' }),
  logoutProtocolAccount:     (id) => req(`/admin/protocol-accounts/${id}/logout`,         { method: 'POST', body: '{}' }),
  getProtocolOrders:         (id) => req(`/admin/protocol-accounts/${id}/orders`,         { method: 'POST', body: '{}' }),
  getProtocolProfile:        (id) => req(`/admin/protocol-accounts/${id}/profile`),
  getProtocolExitIps:        (id) => req(`/admin/protocol-accounts/${id}/exit-ips`),
  refreshProtocolProfile:    (id) => req(`/admin/protocol-accounts/${id}/refresh-profile`, { method: 'POST', body: '{}' }),
  getStoredOrders:           (id, q = {}) => req(`/admin/protocol-accounts/${id}/stored-orders?` + new URLSearchParams(q)),
  gpoOrders:                 (q = {}) => req('/admin/gpo-orders?' + new URLSearchParams(q)),
  gpoOrderAccounts:          () => req('/admin/gpo-orders/accounts'),
  syncAccountOrdersNow:      (id) => req(`/admin/protocol-accounts/${id}/orders`, { method: 'POST', body: '{}' }),
  reversePayoutTask:         (id, b = {}) => req(`/admin/tasks/${id}/reverse`, { method: 'POST', body: JSON.stringify(b) }),
  reverseDepositOrder:       (id, b = {}) => req(`/admin/payment-orders/${id}/reverse`, { method: 'POST', body: JSON.stringify(b) }),
  matchGpoOrder:             (id, b) => req(`/admin/gpo-orders/${id}/match`, { method: 'POST', body: JSON.stringify(b) }),
  aiMatchGpoOrder:           (id) => req(`/admin/gpo-orders/${id}/ai-match`, { method: 'POST', body: '{}' }),
  aiMatchGpoOrderConfirm:    (id, b) => req(`/admin/gpo-orders/${id}/ai-match/confirm`, { method: 'POST', body: JSON.stringify(b) }),
  verifyProtocolOtp:         (id, code) => req(`/admin/protocol-accounts/${id}/verify-otp`, { method: 'POST', body: JSON.stringify({ code }) }),
  reconcileProtocolBalance:  (id) => req(`/admin/protocol-accounts/${id}/reconcile-balance`, { method: 'POST', body: '{}' }),
  batchReconcileProtocolBalance: (ids) => req('/admin/protocol-accounts/reconcile-balance/batch', { method: 'POST', body: JSON.stringify({ ids }) }),
  getProtocolStats:          (id) => req(`/admin/protocol-accounts/${id}/stats`),
  transferProtocolAccount:   (id, b) => req(`/admin/protocol-accounts/${id}/transfer`, { method: 'POST', body: JSON.stringify(b) }),
  transferProtocol:          (id, b) => req(`/admin/protocol-accounts/${id}/transfer`, { method: 'POST', body: JSON.stringify(b) }),
  cashOutProtocol:           (id, b) => req(`/admin/protocol-accounts/${id}/cashout`, { method: 'POST', body: JSON.stringify(b) }),
  cashOutValidateProtocol:   (id, b) => req(`/admin/protocol-accounts/${id}/cashout-validate`, { method: 'POST', body: JSON.stringify(b) }),
  fetchWalletHistory:        (id) => req(`/admin/protocol-accounts/${id}/fetch-wallet`, { method: 'POST', body: '{}' }),
  manualTransfers:           (q = {}) => req('/admin/protocol-accounts/manual-transfers?' + new URLSearchParams(q)),
  manualTransferStatus:      (id) => req(`/admin/protocol-accounts/manual-transfers/${id}/status`),
  fundInChannels:            (id) => req(`/admin/protocol-accounts/${id}/fund-in/channels`, { method: 'POST', body: '{}' }),
  fundInGenerate:            (id, b) => req(`/admin/protocol-accounts/${id}/fund-in`, { method: 'POST', body: JSON.stringify(b) }),
  fundInHistory:             (id) => req(`/admin/protocol-accounts/${id}/fund-in/history`, { method: 'POST', body: '{}' }),
  fundInDragonpayBanks:      (id, b) => req(`/admin/protocol-accounts/${id}/fund-in/dragonpay-banks`, { method: 'POST', body: JSON.stringify(b || {}) }),
  fundInDragonpay:           (id, b) => req(`/admin/protocol-accounts/${id}/fund-in/dragonpay`, { method: 'POST', body: JSON.stringify(b) }),
  batchUpdateProtocolAccounts: (ids, fields) => req('/admin/protocol-accounts/batch-update', { method: 'POST', body: JSON.stringify({ ids, ...fields }) }),
  batchLoginProtocolAccounts:  (ids) => req('/admin/protocol-accounts/batch-login',  { method: 'POST', body: JSON.stringify({ ids }) }),
  batchLogoutProtocolAccounts: (ids) => req('/admin/protocol-accounts/batch-logout', { method: 'POST', body: JSON.stringify({ ids }) }),
  rotateProtocolProxy:         (id) => req(`/admin/protocol-accounts/${id}/rotate-proxy`, { method: 'POST', body: '{}' }),
  batchRotateProtocolProxy:    (ids) => req('/admin/protocol-accounts/batch-rotate-proxy', { method: 'POST', body: JSON.stringify({ ids }) }),

  // GPO 代收 (deposit) orders
  gpoDeposits:               (q = {}) => req('/admin/gpo-deposits?' + new URLSearchParams(q)),
  gpoDepositDetail:          (id) => req(`/admin/gpo-deposits/${id}`),
  gpoDepositManualSuccess:   (id) => req(`/admin/gpo-deposits/${id}/manual-success`, { method: 'POST', body: '{}' }),
  gpoDepositManualFail:      (id, b) => req(`/admin/gpo-deposits/${id}/manual-fail`, { method: 'POST', body: JSON.stringify(b) }),
  gpoDepositReNotify:        (id) => req(`/admin/gpo-deposits/${id}/re-notify`, { method: 'POST', body: '{}' }),
  gpoDepositStats:           () => req('/admin/gpo-deposits/stats'),
  gpoDepositRedispatch:      (id, b = {}) => req(`/admin/gpo-deposits/${id}/redispatch`, { method: 'POST', body: JSON.stringify(b) }),

  // 存款账号 (deposit accounts)
  depositAccounts:           (q = {}) => req('/admin/deposit-accounts?' + new URLSearchParams(q)),
  depositAccountDetail:      (id) => req(`/admin/deposit-accounts/${id}`),
  updateDepositAccount:      (id, b) => req(`/admin/deposit-accounts/${id}`, { method: 'PUT', body: JSON.stringify(b) }),
  syncDepositAccountFromReceiver: (id) => req(`/admin/deposit-accounts/${id}/sync-from-receiver`, { method: 'POST', body: '{}' }),

  // IP Proxies
  getIpProxies:            (q = {}) => req('/admin/ip-proxies?' + new URLSearchParams(q)),
  createIpProxy:           (b) => req('/admin/ip-proxies', { method: 'POST', body: JSON.stringify(b) }),
  updateIpProxy:           (id, b) => req(`/admin/ip-proxies/${id}`, { method: 'PATCH', body: JSON.stringify(b) }),
  deleteIpProxy:           (id) => req(`/admin/ip-proxies/${id}`, { method: 'DELETE' }),
  testIpProxy:             (id) => req(`/admin/ip-proxies/${id}/test`, { method: 'POST', body: '{}' }),
  bulkImportIpProxies:     (b)  => req('/admin/ip-proxies/bulk', { method: 'POST', body: JSON.stringify(b) }),
  bulkDeleteIpProxies:     (ids) => req('/admin/ip-proxies/bulk-delete', { method: 'POST', body: JSON.stringify({ ids }) }),
  bulkEditIpProxies:       (ids, b) => req('/admin/ip-proxies/bulk-edit', { method: 'PATCH', body: JSON.stringify({ ids, ...b }) }),
  bulkMigrateIpProxies:    (ids, b) => req('/admin/ip-proxies/bulk-migrate', { method: 'POST', body: JSON.stringify({ ids, ...b }) }),
  ipdeepGenerate:          (b) => req('/admin/ip-proxies/ipdeep-generate', { method: 'POST', body: JSON.stringify(b) }),
  b2proxyGenerate:         (b) => req('/admin/ip-proxies/b2proxy-generate', { method: 'POST', body: JSON.stringify(b) }),
  rotateIpProxy:           (id) => req(`/admin/ip-proxies/${id}/rotate`, { method: 'POST', body: '{}' }),
  batchRotateIpProxy:      (ids) => req('/admin/ip-proxies/batch-rotate', { method: 'POST', body: JSON.stringify({ ids }) }),
  dedupeRotateIpProxies:   (b = {}) => req('/admin/ip-proxies/dedupe-rotate', { method: 'POST', body: JSON.stringify(b) }),

  // Cloud phones / bindings
  getCloudPhoneDevices:        (q = {}) => req('/cloud-phone/devices?' + new URLSearchParams(q)),
  getCloudPhoneGroups:         () => req('/cloud-phone/groups'),
  getCloudPhoneBindings:       (q = {}) => req('/cloud-phone-bindings?' + new URLSearchParams(q)),
  updateCloudPhoneBinding:     (id, b) => req(`/cloud-phone-bindings/${id}`, { method: 'POST', body: JSON.stringify(b) }),
  updateCloudPhoneStatus:      (id, status) => req(`/cloud-phone-bindings/${id}/status`, { method: 'POST', body: JSON.stringify({ status }) }),
  syncCloudPhoneFromProvider:  (b = {}) => req('/cloud-phone-bindings/sync-from-provider', { method: 'POST', body: JSON.stringify(b) }),
  syncCloudPhoneDeviceParams:  (id) => req(`/cloud-phone-bindings/${id}/sync-device-params`, { method: 'POST', body: '{}' }),
  fetchCloudPhoneAndroidId:    (id) => req(`/cloud-phone-bindings/${id}/fetch-android-id`, { method: 'POST', body: '{}' }),
  fetchCloudPhoneRawData:      (id) => req(`/cloud-phone-bindings/${id}/raw-geelark-data`, { method: 'POST', body: '{}' }),
  generateCloudPhoneProtocol:  (id) => req(`/cloud-phone-bindings/${id}/generate-protocol-account`, { method: 'POST', body: '{}' }),
  switchCloudPhoneDispatchMode:(id, mode) => req(`/cloud-phone-bindings/${id}/dispatch-mode`, { method: 'POST', body: JSON.stringify({ mode }) }),
  clearCloudPhoneGpoSession:   (id) => req(`/cloud-phone-bindings/${id}/gpo-session/clear`, { method: 'POST', body: '{}' }),
  deleteCloudPhoneBinding:     (id) => req(`/cloud-phone-bindings/${id}/delete`, { method: 'POST', body: '{}' }),
  controlGeelarkDevice:        (id, action) => req(`/cloud-phone/devices/${id}/${action}`, { method: 'POST', body: '{}' }),
  manageGeelarkAdb:            (id, action) => req(`/cloud-phone/devices/${id}/adb/${action}`, { method: 'POST', body: '{}' }),
  manageGeelarkApp:            (id, action, b = {}) => req(`/cloud-phone/devices/${id}/apps/${action}`, { method: 'POST', body: JSON.stringify(b) }),

  // Telegram Bot
  getTelegramStatus:    () => req('/admin/telegram/status'),
  getTelegramBindings:  (q = {}) => req('/admin/telegram/bindings?' + new URLSearchParams(q)),
  deleteTelegramBinding:(id) => req(`/admin/telegram/bindings/${id}`, { method: 'DELETE' }),
  setTelegramWebhook:   (body) => req('/admin/telegram/set-webhook', { method: 'POST', body: JSON.stringify(body) }),
  deleteTelegramWebhook:() => req('/admin/telegram/delete-webhook', { method: 'POST', body: '{}' }),
  sendTelegramTest:     (body) => req('/admin/telegram/send-test', { method: 'POST', body: JSON.stringify(body) }),
  generateBindCode:     (merchant_id) => req('/admin/telegram/bind-code', { method: 'POST', body: JSON.stringify({ merchant_id }) }),
  generateTelegramAdminBindCode:() => req('/admin/telegram/admin-bind-code', { method: 'POST', body: '{}' }),
  getTelegramAdminChats:(q = {}) => req('/admin/telegram/admin-chats?' + new URLSearchParams(q)),
  updateTelegramAdminChat:(id, b) => req(`/admin/telegram/admin-chats/${id}`, { method: 'PATCH', body: JSON.stringify(b) }),
  getTelegramLogs:      (q = {}) => req('/admin/telegram/logs?' + new URLSearchParams(q)),
  sendTelegramAdminReport:(b = {}) => req('/admin/telegram/send-admin-report', { method: 'POST', body: JSON.stringify(b) }),
  sendTelegramMerchantReport:(b = {}) => req('/admin/telegram/send-merchant-report', { method: 'POST', body: JSON.stringify(b) }),

  // GCash 短信自动回复
  gcashSmsNumbers:      () => req('/admin/gcash-sms/numbers'),
  // GCash 号补款(渠道打款到该号;当前 PayMongo,Coins Business API 预留)
  gcashFundingChannels: () => req('/admin/gcash-funding/channels'),
  gcashFundingLatest:   () => req('/admin/gcash-funding/latest'),
  gcashFundingList:     (q) => req('/admin/gcash-funding/requests?' + new URLSearchParams(q || {})),
  gcashFundingGet:      (id) => req('/admin/gcash-funding/requests/' + id),
  gcashFundingCreate:   (b) => req('/admin/gcash-funding/requests', { method: 'POST', body: JSON.stringify(b || {}) }),
  gcashSmsStats:        () => req('/admin/gcash-sms/stats'),
  gcashSmsMessages:     (q = {}) => req('/admin/gcash-sms/messages?' + new URLSearchParams(q)),
  gcashSmsReply:        (id) => req(`/admin/gcash-sms/messages/${id}/reply`, { method: 'POST', body: '{}' }),
  gcashSmsOutbox:       () => req('/admin/gcash-sms/outbox'),
  gcashSmsSettings:     () => req('/admin/gcash-sms/settings'),
  gcashSmsSaveSettings: (b) => req('/admin/gcash-sms/settings', { method: 'PUT', body: JSON.stringify(b) }),
  gcashSmsGpoAccounts:  () => req('/admin/gcash-sms/gpo-accounts'),
  gcashSmsSaveNumber:   (sim, b) => req(`/admin/gcash-sms/numbers/${encodeURIComponent(sim)}`, { method: 'PUT', body: JSON.stringify(b) }),
  gcashSmsAddManualNumber: (b) => req('/admin/gcash-sms/numbers/manual', { method: 'POST', body: JSON.stringify(b) }),
  gcashSmsSwitch:       (b) => req('/admin/gcash-sms/switch', { method: 'POST', body: JSON.stringify(b) }),
  gcashSmsScan:         (b) => req('/admin/gcash-sms/scan', { method: 'POST', body: JSON.stringify(b) }),
  gcashSmsSwitches:     (limit) => req('/admin/gcash-sms/switches' + (Number(limit) > 0 ? `?limit=${Number(limit)}` : '')),
  gcashSmsDeleteNumber: (iccid) => req(`/admin/gcash-sms/numbers/${encodeURIComponent(iccid)}`, { method: 'DELETE' }),
  gcashSmsBatchDeleteNumbers: (iccids) => req('/admin/gcash-sms/numbers/batch-delete', { method: 'POST', body: JSON.stringify({ iccids }) }),
  gcashSmsBatchResetLimit:   (iccids) => req('/admin/gcash-sms/numbers/batch-reset-limit', { method: 'POST', body: JSON.stringify({ iccids }) }),
  gcashSmsDeleteMessage: (id) => req(`/admin/gcash-sms/messages/${id}`, { method: 'DELETE' }),
  gcashSmsBatchDeleteMessages: (ids) => req('/admin/gcash-sms/messages/batch-delete', { method: 'POST', body: JSON.stringify({ ids }) }),
  gcashSmsCredits:      () => req('/admin/gcash-sms/credits'),
  gcashSmsSetGpoAccounts: (iccid, gpo_account_ids) => req(`/admin/gcash-sms/numbers/${encodeURIComponent(iccid)}/gpo-accounts`, { method: 'PUT', body: JSON.stringify({ gpo_account_ids }) }),
  gcashSmsTopup:        (b) => req('/admin/gcash-sms/topup', { method: 'POST', body: JSON.stringify(b) }),
  gcashSmsTopups:       () => req('/admin/gcash-sms/topups'),
  // 复用现有协议 Pa-Cash-Out：GPO 账号 id 发起 cashout，收款号=GCash 卡号
  protocolCashout:      (gpoAccountId, body) => req(`/admin/protocol-accounts/${gpoAccountId}/cashout`, { method: 'POST', body: JSON.stringify(body) }),
  // 远程看屏/点控
  gcashSmsRemoteShot:   (device_code) => req('/admin/gcash-sms/remote/screenshot', { method: 'POST', body: JSON.stringify({ device_code }) }),
  gcashSmsRemoteTap:    (device_code, x, y) => req('/admin/gcash-sms/remote/tap', { method: 'POST', body: JSON.stringify({ device_code, x, y }) }),
  gcashSmsRemoteSwipe:  (b) => req('/admin/gcash-sms/remote/swipe', { method: 'POST', body: JSON.stringify(b) }),
  gcashSmsRemoteKey:    (device_code, key) => req('/admin/gcash-sms/remote/key', { method: 'POST', body: JSON.stringify({ device_code, key }) }),
  gcashSmsRemoteLatest: (device_code) => req('/admin/gcash-sms/remote/latest?device_code=' + encodeURIComponent(device_code)),
  gcashSmsRemoteMirror: (device_code) => req('/admin/gcash-sms/remote/mirror?device_code=' + encodeURIComponent(device_code)),
  gcashSmsSetDeviceName: (device_code, custom_name) => req(`/admin/gcash-sms/devices/${encodeURIComponent(device_code)}/name`, { method: 'PUT', body: JSON.stringify({ custom_name }) }),
  gcashSmsDeleteDevice: (device_code) => req(`/admin/gcash-sms/devices/${encodeURIComponent(device_code)}`, { method: 'DELETE' }),
  gcashSmsCleanupPlaceholders: () => req('/admin/gcash-sms/numbers/cleanup-placeholders', { method: 'POST' }),
};
