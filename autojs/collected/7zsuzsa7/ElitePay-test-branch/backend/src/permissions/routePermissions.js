'use strict';

/**
 * 整站后台接口 → 权限项 的声明式映射(由 middleware/permissionGate 在 /api/admin 入口统一执行)。
 *
 * 规则:
 *   · 读接口(GET)→ 所属菜单权限(menu.*):能看到菜单就能读
 *   · 写接口(POST/PUT/PATCH/DELETE)→ 动作权限(action.*):角色勾了才能做
 *   · 未列出的写接口 → 记录审计(unmapped),observe 模式放行、strict 模式拒绝
 *   · 登录/登出/自身会话等不需要权限的接口列在 PUBLIC
 *   · 动钱接口另在各自路由上有显式 requirePermission(始终严格),这里的映射与之一致,双保险
 *
 * 执行模式 PERMISSIONS_ENFORCE:
 *   observe(默认)= 只记录"按规则会被拒"的调用到 gateway_admin_permission_audit,不真拦;
 *   strict         = 写接口真拦(403);读接口仍只观测,除非 PERMISSIONS_ENFORCE_READS=strict
 *   off            = 不检查不记录
 * super_admin 直通一切。
 *
 * 路径是相对 /api/admin 的(不含 query),正则用 ^…$ 全匹配。
 */

const M = (method, pattern, code) => ({ method, re: new RegExp('^' + pattern + '/?$'), code });
const ID = '[^/]+';

// 不需要权限的接口(自身会话/登录流程)
const PUBLIC = [
  M('POST', '/auth/login', null), M('POST', '/auth/sso-login', null), M('GET', '/auth/config', null),
  M('POST', '/auth/logout', null), M('GET', '/auth/me', null), M('POST', '/auth/bind-push-token', null),
  M('GET', '/auth/sessions', null), M('POST', '/auth/sessions/revoke-all', null),
  M('GET', '/gateway/payout-tasks/stats', null),   // 布局层每页轮询的人工待处理数,所有人可读
];

// 读接口:前缀 → 菜单权限(先长后短匹配)
const READ_PREFIX = [
  ['/gateway/payout-tasks', 'menu.ops.tasks'],
  ['/gateway/channels', 'menu.gateway.channels'], ['/gateway/providers', 'menu.gateway.channels'],
  ['/gateway/credentials', 'menu.gateway.channels'], ['/gateway/bindings', 'menu.gateway.channels'],
  ['/gateway/fees', 'menu.gateway.channels'], ['/gateway/merchant-fees', 'menu.merchant.merchants'],
  ['/gateway/routing', 'menu.gateway.routing'], ['/gateway/test', 'menu.gateway.test'],
  ['/gateway/beidou', 'menu.gateway.channels'], ['/gateway/pgpay', 'menu.gateway.channels'],
  ['/gateway/starpay', 'menu.gateway.channels'], ['/gateway/galaxy', 'menu.gateway.channels'],
  ['/protocol-accounts', 'menu.ops.protocol_accounts'], ['/ip-proxies', 'menu.ops.ip_proxies'],
  ['/tasks', 'menu.ops.tasks'], ['/gpo-deposits', 'menu.ops.tasks'], ['/gpo-orders', 'menu.orders.underlying'],
  ['/receiver-accounts', 'menu.ops.receiver_accounts'], ['/deposit-accounts', 'menu.ops.receiver_accounts'],
  ['/gcash-sms', 'menu.ops.gcash_sms'], ['/gcash-funding', 'menu.ops.gcash_sms'],
  ['/coins', 'menu.ops.coins'], ['/coins-biz', 'menu.ops.coins'],
  ['/paymongo', 'menu.ops.paymongo'], ['/topup', 'menu.merchant.topup_pool'],
  ['/merchants', 'menu.merchant.merchants'], ['/merchant-topups', 'menu.merchant.topups'],
  ['/merchant-balance-logs', 'menu.merchant.balance_logs'], ['/balance-logs', 'menu.merchant.balance_logs'], ['/api-docs', 'menu.merchant.api_docs'],
  ['/payment-orders', 'menu.orders.deposit'], ['/reconciliation', 'menu.orders.reconciliation'],
  ['/account-providers', 'menu.partner.providers'], ['/agents', 'menu.partner.agents'],
  ['/settlements', 'menu.partner.settlements'], ['/merchant-settlements', 'menu.partner.settlements'],
  // /system 下三个读接口各归各的菜单,必须排在 '/system' 前缀之前(数组按前缀长度降序排,长的先命中):
  // 首页仪表盘 → menu.dashboard(否则只有仪表盘权限的人一切 strict 就白屏,审计表 2026-09-05 08:53 已记到 kefu/wynie)
  ['/system/dashboard', 'menu.dashboard'],
  ['/system/region-overview', 'menu.system.regions'], ['/system/scheduler-status', 'menu.system.schedulers'],
  ['/system', 'menu.system.settings'], ['/telegram', 'menu.system.telegram'], ['/permissions', 'menu.system.permissions'],
  ['/callback-logs', 'menu.logs.callbacks'], ['/task-logs', 'menu.logs.tasks'], ['/api-logs', 'menu.logs.api'],
  ['/login-logs', 'menu.logs.login'], ['/dashboard', 'menu.dashboard'], ['/reports', 'menu.orders.deposit'],
].sort((a, b) => b[0].length - a[0].length);

// 写接口 → 动作权限
const WRITE_RULES = [
  // 协议账号
  M('POST', '/protocol-accounts', 'action.protocol.edit'),
  M('PATCH', `/protocol-accounts/${ID}`, 'action.protocol.edit'),
  M('POST', '/protocol-accounts/batch-update', 'action.protocol.edit'),
  M('DELETE', `/protocol-accounts/${ID}`, 'action.protocol.delete'),
  M('POST', `/protocol-accounts/${ID}/login`, 'action.protocol.login'),
  M('POST', `/protocol-accounts/${ID}/verify-otp`, 'action.protocol.login'),
  M('POST', '/protocol-accounts/batch-login', 'action.protocol.login'),
  M('POST', `/protocol-accounts/${ID}/logout`, 'action.protocol.logout'),
  M('POST', `/protocol-accounts/${ID}/clear-session`, 'action.protocol.logout'),
  M('POST', '/protocol-accounts/batch-logout', 'action.protocol.logout'),
  M('POST', `/protocol-accounts/${ID}/rotate-proxy`, 'action.ip_proxy.rotate'),
  M('POST', '/protocol-accounts/batch-rotate-proxy', 'action.ip_proxy.rotate'),
  M('POST', `/protocol-accounts/${ID}/cashout`, 'action.protocol.cashout'),
  M('POST', `/protocol-accounts/${ID}/fund-in`, 'action.protocol.fundin'),
  M('POST', `/protocol-accounts/${ID}/fund-in/dragonpay`, 'action.protocol.fundin'),
  M('POST', `/protocol-accounts/${ID}/transfer`, 'action.protocol.transfer'),
  M('POST', `/protocol-accounts/${ID}/sync-from-gpo`, 'action.protocol.sync_orders'),
  M('POST', `/protocol-accounts/${ID}/orders`, 'action.protocol.sync_orders'),
  // 只读型 POST(查余额/钱包/资料/对账/校验/渠道列表/历史)→ 菜单权限
  M('POST', `/protocol-accounts/${ID}/balance`, 'menu.ops.protocol_accounts'),
  M('POST', `/protocol-accounts/${ID}/fetch-wallet`, 'menu.ops.protocol_accounts'),
  M('POST', `/protocol-accounts/${ID}/refresh-profile`, 'menu.ops.protocol_accounts'),
  M('POST', `/protocol-accounts/${ID}/reconcile-balance`, 'menu.ops.protocol_accounts'),
  M('POST', '/protocol-accounts/reconcile-balance/batch', 'menu.ops.protocol_accounts'),
  M('POST', `/protocol-accounts/${ID}/cashout-validate`, 'menu.ops.protocol_accounts'),
  M('POST', `/protocol-accounts/${ID}/fund-in/channels`, 'menu.ops.protocol_accounts'),
  M('POST', `/protocol-accounts/${ID}/fund-in/dragonpay-banks`, 'menu.ops.protocol_accounts'),
  M('POST', `/protocol-accounts/${ID}/fund-in/history`, 'menu.ops.protocol_accounts'),

  // IP 代理
  M('POST', '/ip-proxies', 'action.ip_proxy.edit'), M('POST', '/ip-proxies/bulk', 'action.ip_proxy.edit'),
  M('POST', '/ip-proxies/bulk-migrate', 'action.ip_proxy.edit'), M('PATCH', '/ip-proxies/bulk-edit', 'action.ip_proxy.edit'),
  M('POST', '/ip-proxies/ipdeep-generate', 'action.ip_proxy.edit'), M('POST', '/ip-proxies/b2proxy-generate', 'action.ip_proxy.edit'),
  M('PATCH', `/ip-proxies/${ID}`, 'action.ip_proxy.edit'),
  M('DELETE', `/ip-proxies/${ID}`, 'action.ip_proxy.delete'), M('POST', '/ip-proxies/bulk-delete', 'action.ip_proxy.delete'),
  M('POST', `/ip-proxies/${ID}/rotate`, 'action.ip_proxy.rotate'), M('POST', '/ip-proxies/batch-rotate', 'action.ip_proxy.rotate'),
  M('POST', '/ip-proxies/dedupe-rotate', 'action.ip_proxy.rotate'), M('POST', `/ip-proxies/${ID}/test`, 'action.ip_proxy.test'),

  // 代付任务 / 代付订单
  M('POST', `/tasks/${ID}/force-complete`, 'action.payout.force_success'), M('POST', `/tasks/${ID}/force-cancel`, 'action.payout.cancel'),
  M('POST', `/tasks/${ID}/reverse`, 'action.payout.reverse'), M('POST', `/tasks/${ID}/requeue`, 'action.payout.requeue'),
  M('POST', `/tasks/${ID}/execute-[a-z]+`, 'action.payout.execute'), M('POST', `/tasks/${ID}/retry-callback`, 'action.orders.payout.callback'),
  M('POST', `/gateway/payout-tasks/${ID}/resend-callback`, 'action.orders.payout.callback'),
  M('POST', `/gateway/payout-tasks/${ID}/sandbox-simulate`, 'action.gateway_test.run'),
  M('POST', `/payment-orders/${ID}/resend-callback`, 'action.orders.payout.callback'),
  M('POST', `/payment-orders/${ID}/reverse`, 'action.orders.payout.reverse'),
  M('POST', `/callback-logs/${ID}/retry`, 'action.orders.payout.callback'),
  // 代收
  M('POST', `/gpo-deposits/${ID}/manual-(success|fail)`, 'action.gpo_deposit.manual'),
  M('POST', `/gpo-deposits/${ID}/(re-notify|redispatch)`, 'action.gpo_deposit.ops'),
  M('POST', `/gpo-deposits/${ID}/sandbox-simulate`, 'action.gateway_test.run'),
  M('POST', `/gpo-orders/${ID}/(match|ai-match|ai-match/confirm)`, 'action.orders.underlying.match'),
  M('POST', '/reconciliation/run', 'action.reconciliation.run'), M('POST', `/reconciliation/diffs/${ID}/resolve`, 'action.reconciliation.run'),

  // 收款账号 / 存款账号
  M('POST', `/receiver-accounts/${ID}/(set-region|status)`, 'action.receiver.edit'),
  M('POST', '/receiver-accounts/batch-(set-region|status)', 'action.receiver.edit'),
  M('PUT', `/deposit-accounts/${ID}`, 'action.deposit_accounts.edit'), M('POST', `/deposit-accounts/${ID}/sync-from-receiver`, 'action.deposit_accounts.edit'),

  // GCash内充
  M('POST', '/gcash-sms/topup', 'action.gcash_sms.topup'),
  M('POST', `/gcash-sms/credits/review/${ID}/(confirm|dismiss)`, 'action.gcash_sms.credit_confirm'),
  M('POST', `/gcash-sms/messages/${ID}/reply`, 'action.gcash_sms.reply'),
  M('DELETE', `/gcash-sms/messages/${ID}`, 'action.gcash_sms.messages'), M('POST', '/gcash-sms/messages/batch-delete', 'action.gcash_sms.messages'),
  M('PUT', '/gcash-sms/settings', 'action.gcash_sms.settings'),
  M('POST', '/gcash-sms/remote/[a-z]+', 'action.gcash_sms.remote'),
  M('DELETE', `/gcash-sms/devices/${ID}`, 'action.gcash_sms.device'), M('PUT', `/gcash-sms/devices/${ID}/name`, 'action.gcash_sms.device'),
  M('POST', '/gcash-sms/(scan|switch)', 'action.gcash_sms.device'),
  M('POST', '/gcash-sms/numbers/(manual|batch-delete|batch-reset-limit|cleanup-placeholders)', 'action.gcash_sms.device'),
  M('PUT', `/gcash-sms/numbers/${ID}(/gpo-accounts)?`, 'action.gcash_sms.device'), M('DELETE', `/gcash-sms/numbers/${ID}`, 'action.gcash_sms.device'),
  M('POST', '/gcash-funding/requests', 'action.gcash_sms.fund'),

  // Coins / PayMongo / 内充池
  M('POST', '/coins/transfer', 'action.coins.transfer'),
  M('POST', `/coins/accounts/${ID}/(relogin|login|harvest)`, 'action.coins.session'), M('POST', '/coins/scan', 'action.coins.session'),
  M('POST', '/coins/(pool|auto-credit|poll)', 'action.topup_pool.manage'), M('POST', `/coins/pool/${ID}/(enabled|limits)`, 'action.topup_pool.manage'),
  M('POST', `/coins/topups/${ID}/assign`, 'action.topup_pool.manage'),
  M('POST', '/topup/(pool|auto-credit|poll)', 'action.topup_pool.manage'), M('POST', `/topup/pool/${ID}/${ID}/(enabled|limits)`, 'action.topup_pool.manage'),
  M('POST', '/topup/paymongo/sync-wallet', 'action.topup_pool.manage'), M('POST', `/topup/topups/${ID}/assign`, 'action.topup_pool.manage'),
  M('POST', `/topup/topups/${ID}/confirm`, 'action.topup.approve'),
  M('POST', '/paymongo/transfer', 'action.paymongo.transfer'),
  M('POST', '/paymongo/(settings|webhooks/register|reconcile)', 'action.paymongo.settings'),
  M('POST', '/paymongo/sync', 'menu.ops.paymongo'), M('POST', `/paymongo/transfers/${ID}/sync`, 'menu.ops.paymongo'),

  // 商户 / 内充 / 账变
  M('POST', '/merchants', 'action.merchant.edit'), M('PATCH', `/merchants/${ID}`, 'action.merchant.edit'),
  M('PATCH', `/merchants/${ID}/environment`, 'action.merchant.edit'), M('PATCH', `/merchants/${ID}/status`, 'action.merchant.toggle'),
  M('POST', `/merchants/${ID}/adjust-balance`, 'action.merchant.balance'),
  M('POST', `/merchants/${ID}/reset-api-secret`, 'action.merchant.reset_key'),
  M('POST', `/merchants/${ID}/users`, 'action.merchant.user_create'),
  M('POST', `/merchants/${ID}/users/${ID}/reset-password`, 'action.merchant.user_reset_password'),
  M('POST', `/merchants/${ID}/users/${ID}/reset-2fa`, 'action.merchant.user_reset_2fa'),
  M('POST', '/gateway/merchant-fees', 'action.merchant.fees'), M('PATCH', `/gateway/merchant-fees/${ID}`, 'action.merchant.fees'),
  M('DELETE', `/gateway/merchant-fees/${ID}`, 'action.merchant.fees'), M('POST', '/gateway/merchant-fees/calculate', 'menu.merchant.merchants'),
  M('POST', '/merchant-topups', 'action.topup.create'),
  M('POST', `/merchant-topups/${ID}/(confirm|reject|correct|assign-bank)`, 'action.topup.approve'),
  M('POST', '/api-docs', 'action.api_docs.edit'), M('PATCH', `/api-docs/${ID}`, 'action.api_docs.edit'), M('POST', `/api-docs/${ID}/publish`, 'action.api_docs.edit'),

  // 渠道
  M('POST', '/gateway/providers', 'action.channels.edit'), M('PATCH', `/gateway/providers/${ID}`, 'action.channels.edit'), M('DELETE', `/gateway/providers/${ID}`, 'action.channels.delete'),
  M('POST', '/gateway/(credentials|bindings|fees)', 'action.channels.config'), M('PATCH', `/gateway/(credentials|bindings|fees)/${ID}`, 'action.channels.config'),
  M('DELETE', `/gateway/(credentials|bindings|fees)/${ID}`, 'action.channels.config'),
  M('POST', '/gateway/routing', 'action.routing.edit'), M('PATCH', `/gateway/routing/${ID}`, 'action.routing.edit'), M('DELETE', `/gateway/routing/${ID}`, 'action.routing.delete'),
  M('POST', '/gateway/routing/dry-run', 'menu.gateway.routing'),
  M('POST', '/gateway/test/(deposit|gpo-deposit|payout|ping|route)', 'action.gateway_test.run'),
  M('POST', '/gateway/(beidou|pgpay|starpay)/query-(deposit|payout)', 'action.channels.query'), M('POST', '/gateway/galaxy/query-order', 'action.channels.query'),

  // 合作伙伴
  M('POST', '/account-providers', 'action.providers.edit'), M('PUT', `/account-providers/${ID}`, 'action.providers.edit'),
  M('POST', `/account-providers/${ID}/devices`, 'action.providers.edit'), M('DELETE', `/account-providers/${ID}/devices/${ID}`, 'action.providers.edit'),
  M('POST', '/agents', 'action.agents.edit'), M('PUT', `/agents/${ID}`, 'action.agents.edit'),
  M('POST', `/agents/${ID}/merchants`, 'action.agents.edit'), M('DELETE', `/agents/${ID}/merchants/${ID}`, 'action.agents.edit'),
  M('POST', '/settlements', 'action.settlements.create'), M('POST', `/settlements/${ID}/(pay|push-gpo)`, 'action.settlements.approve'),
  M('POST', '/merchant-settlements', 'action.settlements.create'), M('POST', `/merchant-settlements/${ID}/(pay|cancel)`, 'action.settlements.approve'),

  // 系统
  M('PUT', `/system/settings/${ID}`, 'action.system.settings.save'),
  M('POST', '/telegram/(set-webhook|delete-webhook|send-test|admin-bind-code|bind-code|send-admin-report|send-merchant-report)', 'action.telegram.save'),
  M('PATCH', `/telegram/admin-chats/${ID}`, 'action.telegram.save'), M('DELETE', `/telegram/bindings/${ID}`, 'action.telegram.save'),
  M('DELETE', `/auth/sessions/${ID}`, 'action.sessions.kick'),
  M('POST', '/permissions/roles', 'action.permissions.role_create'), M('PATCH', `/permissions/roles/${ID}`, 'action.permissions.role_edit'),
  M('PUT', `/permissions/roles/${ID}/permissions`, 'action.permissions.role_edit'), M('PUT', `/permissions/users/${ID}/roles`, 'action.permissions.assign_user'),
];

// 本文件新引入的动作权限项(name 用于权限管理页展示;seed 时并入 ACTION_PERMISSIONS)
const NEW_ACTIONS = [
  ['action.protocol.delete', '删除协议账号', 'action', 'menu.ops.protocol_accounts', 229],
  ['action.gpo_deposit.ops', '代收订单重派/重发通知', 'action', 'menu.ops.tasks', 239],
  ['action.orders.payout.reverse', '代付订单冲正', 'action', 'menu.orders.payout', 513],
  ['action.reconciliation.run', '执行对账/处理差异', 'action', 'menu.orders.reconciliation', 541],
  ['action.deposit_accounts.edit', '编辑存款账号', 'action', 'menu.ops.receiver_accounts', 243],
  ['action.gcash_sms.messages', '删除短信记录', 'action', 'menu.ops.gcash_sms', 256],
  ['action.gcash_sms.remote', '远程操控手机(截图/点击/滑动/按键)', 'action', 'menu.ops.gcash_sms', 257],
  ['action.gcash_sms.device', '设备与卡管理(登记/编辑/删除/切卡/扫描/改名)', 'action', 'menu.ops.gcash_sms', 258],
  ['action.coins.session', 'Coins 账号会话(重登/下发凭据/拉取/扫描)', 'action', 'menu.ops.coins', 262],
  ['action.topup_pool.manage', '内充池账号/限额/自动上分/轮巡管理', 'action', 'menu.merchant.topup_pool', 431],
  ['action.merchant.fees', '商户费率增删改', 'action', 'menu.merchant.merchants', 405],
  ['action.api_docs.edit', '编辑/发布 API 文档', 'action', 'menu.merchant.api_docs', 441],
  ['action.channels.config', '渠道凭据/绑定/费率配置', 'action', 'menu.gateway.channels', 304],
  ['action.channels.query', '查询渠道侧订单', 'action', 'menu.gateway.channels', 305],
];

function findRule(method, path) {
  const p = String(path || '').split('?')[0].replace(/\/+$/, '') || '/';
  for (const r of PUBLIC) if (r.method === method && r.re.test(p)) return { code: null, kind: 'public' };
  if (method === 'GET') {
    const hit = READ_PREFIX.find(([pre]) => p === pre || p.startsWith(pre + '/'));
    return hit ? { code: hit[1], kind: 'read' } : { code: null, kind: 'unmapped_read' };
  }
  for (const r of WRITE_RULES) if (r.method === method && r.re.test(p)) return { code: r.code, kind: r.code.startsWith('menu.') ? 'read' : 'write' };
  return { code: null, kind: 'unmapped_write' };
}

module.exports = { findRule, WRITE_RULES, READ_PREFIX, PUBLIC, NEW_ACTIONS };
