'use strict';

// super_admin 固定绑定一个账号(与 elitepay 一致,默认 wayne):只有这个用户名能持有 super_admin,
// 不能转移、不能移除;其他人再高也只是被授权的角色(财务/运营/自定义)。
const SUPER_ADMIN_USERNAME = String(process.env.SUPER_ADMIN_USERNAME || 'wayne').trim().toLowerCase();

const MENU_PERMISSIONS = [
  ['menu.dashboard', '仪表盘', 'menu', null, 10],
  ['menu.ops', 'GPO运营', 'menu', null, 20],
  ['menu.ops.devices', '设备管理', 'menu', 'menu.ops', 21],
  ['menu.ops.ip_proxies', 'IP代理', 'menu', 'menu.ops', 22],
  ['menu.ops.protocol_accounts', '协议账号', 'menu', 'menu.ops', 23],
  ['menu.ops.tasks', 'GPO代付任务', 'menu', 'menu.ops', 24],
  ['menu.ops.receiver_accounts', '收款账号', 'menu', 'menu.ops', 25],
  // GPO 内充中心:资金来源(PayMongo/Coins)→ 本站 GCash 号 → 内充 GPO。子项编码沿用 menu.ops.*,已分配的角色权限不受影响。
  ['menu.gpo_topup', 'GPO内充中心', 'menu', null, 25],
  ['menu.ops.paymongo', 'PayMongo', 'menu', 'menu.gpo_topup', 251],
  ['menu.ops.coins', 'Coins', 'menu', 'menu.gpo_topup', 252],
  ['menu.ops.gcash_sms', 'GCash内充', 'menu', 'menu.gpo_topup', 253],
  ['menu.gateway', '渠道管理', 'menu', null, 30],
  ['menu.gateway.channels', '渠道', 'menu', 'menu.gateway', 31],
  ['menu.gateway.routing', '路由规则', 'menu', 'menu.gateway', 32],
  ['menu.gateway.test', '测试工具', 'menu', 'menu.gateway', 33],
  ['menu.merchant', '商户系统', 'menu', null, 40],
  ['menu.merchant.merchants', '商户管理', 'menu', 'menu.merchant', 41],
  ['menu.merchant.topups', '商户内充', 'menu', 'menu.merchant', 42],
  ['menu.merchant.topup_pool', '商户内充池', 'menu', 'menu.merchant', 45],
  ['menu.merchant.balance_logs', '账变记录', 'menu', 'menu.merchant', 43],
  ['menu.merchant.api_docs', 'API文档', 'menu', 'menu.merchant', 44],
  ['menu.orders', '订单管理', 'menu', null, 50],
  ['menu.orders.deposit', '代收订单', 'menu', 'menu.orders', 51],
  ['menu.orders.payout', '代付订单', 'menu', 'menu.orders', 52],
  ['menu.orders.manual', '手动订单', 'menu', 'menu.orders', 53],
  ['menu.orders.underlying', '底层订单', 'menu', 'menu.orders', 54],
  ['menu.orders.reconciliation', '每日对账', 'menu', 'menu.orders', 55],
  ['menu.partner', '合作伙伴', 'menu', null, 60],
  ['menu.partner.providers', '卡商管理', 'menu', 'menu.partner', 61],
  ['menu.partner.agents', '代理管理', 'menu', 'menu.partner', 62],
  ['menu.partner.settlements', '佣金结算', 'menu', 'menu.partner', 63],
  ['menu.system', '系统管理', 'menu', null, 70],
  ['menu.system.settings', '系统参数', 'menu', 'menu.system', 71],
  ['menu.system.regions', '地域分组概览', 'menu', 'menu.system', 72],
  ['menu.system.schedulers', '系统状态', 'menu', 'menu.system', 73],
  ['menu.system.telegram', 'Telegram Bot', 'menu', 'menu.system', 74],
  ['menu.system.sessions', '在线会话', 'menu', 'menu.system', 75],
  ['menu.system.permissions', '权限管理', 'menu', 'menu.system', 76],
  ['menu.logs', '日志', 'menu', null, 80],
  ['menu.logs.callbacks', '回调记录', 'menu', 'menu.logs', 81],
  ['menu.logs.tasks', '任务日志', 'menu', 'menu.logs', 82],
  ['menu.logs.api', 'API日志', 'menu', 'menu.logs', 83],
  ['menu.logs.login', '登录日志', 'menu', 'menu.logs', 84],
  ['menu.manual', '操作手册', 'menu', null, 90],
];

const ACTION_PERMISSIONS = [
  // Dashboard
  ['action.dashboard.view', '查看仪表盘数据', 'action', 'menu.dashboard', 101],

  // 设备管理 (Devices)
  ['action.devices.edit', '新增/编辑设备', 'action', 'menu.ops.devices', 201],
  ['action.devices.delete', '删除设备', 'action', 'menu.ops.devices', 202],
  ['action.devices.sync', '同步设备状态', 'action', 'menu.ops.devices', 203],
  ['action.devices.reboot', '重启设备', 'action', 'menu.ops.devices', 204],

  // IP代理 (IP Proxies)
  ['action.ip_proxy.edit', '新增/编辑代理', 'action', 'menu.ops.ip_proxies', 211],
  ['action.ip_proxy.delete', '删除代理', 'action', 'menu.ops.ip_proxies', 212],
  ['action.ip_proxy.rotate', '手动切换出口IP', 'action', 'menu.ops.ip_proxies', 213],
  ['action.ip_proxy.test', '批量测试代理', 'action', 'menu.ops.ip_proxies', 214],
  ['action.ip_proxy.toggle_switch', '配置自动切换开关', 'action', 'menu.ops.ip_proxies', 215],

  // 协议账号 (Protocol Accounts)
  ['action.protocol.edit', '编辑协议配置', 'action', 'menu.ops.protocol_accounts', 221],
  ['action.protocol.login', '单账号/批量登录', 'action', 'menu.ops.protocol_accounts', 222],
  ['action.protocol.logout', '退出登录', 'action', 'menu.ops.protocol_accounts', 223],
  ['action.protocol.check', '批量检测状态', 'action', 'menu.ops.protocol_accounts', 224],
  ['action.protocol.cashout', '手动存款(Pa-Cash Out)', 'action', 'menu.ops.protocol_accounts', 225],
  ['action.protocol.fundin', '手动付款(Pa-Cash In)', 'action', 'menu.ops.protocol_accounts', 226],
  ['action.protocol.sync_orders', '同步底层订单', 'action', 'menu.ops.protocol_accounts', 227],
  ['action.protocol.transfer', '账户间转账(Transfer,真钱)', 'action', 'menu.ops.protocol_accounts', 228],

  // GPO代付任务 (GPO Payout Tasks)
  ['action.payout.force_success', '强制成功', 'action', 'menu.ops.tasks', 231],
  ['action.payout.cancel', '取消代付', 'action', 'menu.ops.tasks', 232],
  ['action.payout.requeue', '重新入队', 'action', 'menu.ops.tasks', 233],
  ['action.payout.export', '导出代付任务', 'action', 'menu.ops.tasks', 234],
  ['action.payout.view_logs', '查看运行日志', 'action', 'menu.ops.tasks', 235],
  ['action.payout.execute', '手动执行代付(协议/北斗/银河/PGPay,真钱)', 'action', 'menu.ops.tasks', 236],
  ['action.payout.reverse', '冲正代付', 'action', 'menu.ops.tasks', 237],
  ['action.gpo_deposit.manual', '代收订单人工置成功/失败', 'action', 'menu.ops.tasks', 238],

  // 收款账号 (Receiver Accounts)
  ['action.receiver.add', '新增收款号', 'action', 'menu.ops.receiver_accounts', 241],
  ['action.receiver.edit', '编辑/开关收款号', 'action', 'menu.ops.receiver_accounts', 242],

  // GCash 短信 (GCash SMS)
  ['action.gcash_sms.reply', '手动回复短信', 'action', 'menu.ops.gcash_sms', 251],
  ['action.gcash_sms.settings', '编辑解析/回复配置与开关', 'action', 'menu.ops.gcash_sms', 252],
  // 动钱的动作要单独授权(requirePermission 严格按角色授权表判断,只默认给 super_admin):菜单可见 ≠ 可出款
  ['action.gcash_sms.fund', '发起 GCash 补款(真钱出款)', 'action', 'menu.ops.gcash_sms', 253],
  ['action.gcash_sms.topup', '从 GCash 号充值到 GPO(Pa-Cash Out,真钱)', 'action', 'menu.ops.gcash_sms', 254],
  ['action.gcash_sms.credit_confirm', '人工确认待核对入账', 'action', 'menu.ops.gcash_sms', 255],

  ['action.coins.transfer', '发起 Coins 转账(真钱出款)', 'action', 'menu.ops.coins', 261],

  ['action.paymongo.transfer', '发起 PayMongo 出款(真钱)', 'action', 'menu.ops.paymongo', 271],
  ['action.paymongo.settings', 'PayMongo 配置 / 注册 Webhook / 对账补录', 'action', 'menu.ops.paymongo', 272],

  // 渠道管理 (Gateway Channels)
  ['action.channels.edit', '新增/编辑渠道', 'action', 'menu.gateway.channels', 301],
  ['action.channels.delete', '删除渠道', 'action', 'menu.gateway.channels', 302],
  ['action.channels.toggle', '启用/停用渠道', 'action', 'menu.gateway.channels', 303],

  // 路由规则 (Routing Rules)
  ['action.routing.edit', '新增/编辑路由', 'action', 'menu.gateway.routing', 311],
  ['action.routing.delete', '删除路由', 'action', 'menu.gateway.routing', 312],
  ['action.routing.toggle', '启用/禁用路由', 'action', 'menu.gateway.routing', 313],

  // 测试工具 (Gateway Test)
  ['action.gateway_test.run', '发起代收/代付测试', 'action', 'menu.gateway.test', 321],

  // 商户管理 (Merchants)
  ['action.merchant.edit', '新增/编辑商户', 'action', 'menu.merchant.merchants', 401],
  ['action.merchant.balance', '商户余额调整', 'action', 'menu.merchant.merchants', 402],
  ['action.merchant.reset_key', '重置商户 API 密钥', 'action', 'menu.merchant.merchants', 403],
  ['action.merchant.user_create', '新增商户登录账号', 'action', 'menu.merchant.merchants', 406],
  ['action.merchant.user_reset_password', '重置商户用户密码', 'action', 'menu.merchant.merchants', 407],
  ['action.merchant.user_reset_2fa', '重置商户用户 2FA', 'action', 'menu.merchant.merchants', 408],
  ['action.merchant.toggle', '启用/禁用商户', 'action', 'menu.merchant.merchants', 404],

  // 商户内充 (Topups)
  ['action.topup.create', '新增内充申请', 'action', 'menu.merchant.topups', 411],
  ['action.topup.approve', '审批充值(同意/拒绝)', 'action', 'menu.merchant.topups', 412],

  // 账变记录 (Balance Logs)
  ['action.balance_logs.export', '导出账变记录', 'action', 'menu.merchant.balance_logs', 421],

  // 代收订单 (Payin Orders)
  ['action.orders.deposit.export', '导出代收订单', 'action', 'menu.orders.deposit', 501],

  // 代付订单 (Payout Orders)
  ['action.orders.payout.export', '导出代付订单', 'action', 'menu.orders.payout', 511],
  ['action.orders.payout.callback', '手动重发回调', 'action', 'menu.orders.payout', 512],

  // 手动订单 (Manual Orders)
  ['action.orders.manual.export', '导出手动订单', 'action', 'menu.orders.manual', 521],
  ['action.orders.manual.view_receipt', '查看回执单', 'action', 'menu.orders.manual', 522],

  // 底层订单 (Underlying Orders)
  ['action.orders.underlying.export', '导出底层订单', 'action', 'menu.orders.underlying', 531],
  ['action.orders.underlying.match', '手动匹配订单', 'action', 'menu.orders.underlying', 532],
  ['action.orders.underlying.view_raw', '查看原始返回报文', 'action', 'menu.orders.underlying', 533],

  // 卡商管理 (Account Providers)
  ['action.providers.edit', '新增/编辑卡商', 'action', 'menu.partner.providers', 601],
  ['action.providers.delete', '删除卡商', 'action', 'menu.partner.providers', 602],

  // 代理管理 (Agents)
  ['action.agents.edit', '新增/编辑代理', 'action', 'menu.partner.agents', 611],

  // 佣金结算 (Settlements)
  ['action.settlements.create', '新增结算单', 'action', 'menu.partner.settlements', 621],
  ['action.settlements.approve', '审核结算单(打款/拒绝)', 'action', 'menu.partner.settlements', 622],

  // 系统参数 (System Settings)
  ['action.system.settings.save', '修改/保存系统参数', 'action', 'menu.system.settings', 701],

  // 地域分组 (System Regions)
  ['action.regions.edit', '创建/编辑分组', 'action', 'menu.system.regions', 711],
  ['action.regions.assign', '分配账号与代理出口', 'action', 'menu.system.regions', 712],

  // Telegram Bot
  ['action.telegram.save', '修改机器人设置/重置Token', 'action', 'menu.system.telegram', 721],

  // 在线会话 (Online Sessions)
  ['action.sessions.kick', '强制下线管理员', 'action', 'menu.system.sessions', 731],

  // 权限管理 (Permissions)
  ['action.permissions.role_create', '新增角色', 'action', 'menu.system.permissions', 741],
  ['action.permissions.role_edit', '保存角色信息/修改状态', 'action', 'menu.system.permissions', 742],
  ['action.permissions.assign_user', '为管理员分配角色', 'action', 'menu.system.permissions', 743],

  // 日志导出 (Callbacks, Tasks, API, Login Logs)
  ['action.logs.callbacks.export', '导出回调日志', 'action', 'menu.logs.callbacks', 801],
  ['action.logs.tasks.export', '导出任务日志', 'action', 'menu.logs.tasks', 811],
  ['action.logs.api.export', '导出API日志', 'action', 'menu.logs.api', 821],
  ['action.logs.login.export', '导出登录日志', 'action', 'menu.logs.login', 831],
];

const { NEW_ACTIONS: ROUTE_MAP_ACTIONS } = require('../permissions/routePermissions');
const PERMISSIONS = [...MENU_PERMISSIONS, ...ACTION_PERMISSIONS, ...ROUTE_MAP_ACTIONS].map(([code, name, type, parent_code, sort_order]) => ({
  code,
  name,
  type,
  parent_code,
  sort_order,
}));

// 当前持有 super_admin 角色的用户列表 [{id, username}]
async function superAdminHolders(db) {
  const [rows] = await db.query(
    `SELECT u.id, u.username FROM gateway_admin_user_roles ur
       JOIN gateway_admin_roles r ON r.id = ur.role_id AND r.code='super_admin'
       JOIN gateway_admin_users u ON u.id = ur.admin_user_id
      ORDER BY u.id`
  );
  return rows;
}

// 「动钱」档:真钱与高危操作,权限管理页单独一列勾选,不随「编辑」一起勾上
const MONEY_CODES = new Set([
  'action.paymongo.transfer', 'action.gcash_sms.fund', 'action.gcash_sms.topup', 'action.gcash_sms.credit_confirm', 'action.coins.transfer',
  'action.protocol.cashout', 'action.protocol.fundin', 'action.protocol.transfer',
  'action.payout.force_success', 'action.payout.execute', 'action.payout.reverse', 'action.orders.payout.reverse', 'action.gpo_deposit.manual',
  'action.merchant.balance', 'action.settlements.approve', 'action.topup.approve', 'action.topup_pool.manage', 'action.gateway_test.run',
]);
function permissionTier(code) { return MONEY_CODES.has(code) ? 'money' : 'edit'; }

function permissionName(code) {
  const p = PERMISSIONS.find((x) => x.code === code);
  return p ? p.name : code;
}

function permissionCodes() {
  return PERMISSIONS.map(p => p.code);
}

// 进程内只同步一次(启动时 server.js 已调用);权限页三个接口并发再调时直接复用同一个 promise,
// 避免三份 DELETE+INSERT 同时跑撞死锁(Deadlock found when trying to get lock)。
let _seedPromise = null;
async function ensureSeeded(db) {
  if (_seedPromise) return _seedPromise;
  _seedPromise = seedOnce(db).catch((e) => { _seedPromise = null; throw e; });
  return _seedPromise;
}

async function seedOnce(db) {
  // 1. Insert new/updated permissions
  for (const p of PERMISSIONS) {
    await db.query(
      `INSERT INTO gateway_admin_permissions (code, name, type, parent_code, sort_order)
       VALUES (?, ?, ?, ?, ?)
       ON DUPLICATE KEY UPDATE name=VALUES(name), type=VALUES(type), parent_code=VALUES(parent_code), sort_order=VALUES(sort_order)`,
      [p.code, p.name, p.type, p.parent_code, p.sort_order]
    );
  }

  // 2. Clean up obsolete permission codes
  const currentCodes = PERMISSIONS.map(p => p.code);
  if (currentCodes.length) {
    await db.query(
      `DELETE FROM gateway_admin_permissions WHERE code NOT IN (${currentCodes.map(() => '?').join(',')})`,
      currentCodes
    );
    await db.query(
      `DELETE FROM gateway_admin_role_permissions WHERE permission_code NOT IN (${currentCodes.map(() => '?').join(',')})`,
      currentCodes
    );
  }

  // 3. Sync super_admin permissions
  const [[superRole]] = await db.query(`SELECT id FROM gateway_admin_roles WHERE code='super_admin' LIMIT 1`);
  if (superRole) {
    await db.query(
      `INSERT IGNORE INTO gateway_admin_role_permissions (role_id, permission_code)
       SELECT ?, code FROM gateway_admin_permissions`,
      [superRole.id]
    );
    // 3b. super_admin 只绑定 SUPER_ADMIN_USERNAME:该用户存在则确保持有,并从其他所有用户身上摘掉(老逻辑曾给每个 admin 都挂过)。
    //     该用户还不存在(比如还没通过 SSO 登录过)时不动现有持有者,只告警,避免出现没人能管权限的空档。
    const [[bound]] = await db.query('SELECT id, username FROM gateway_admin_users WHERE LOWER(username)=? LIMIT 1', [SUPER_ADMIN_USERNAME]);
    if (bound) {
      await db.query('INSERT IGNORE INTO gateway_admin_user_roles (admin_user_id, role_id) VALUES (?, ?)', [bound.id, superRole.id]);
      const [stripped] = await db.query(
        `SELECT u.username FROM gateway_admin_user_roles ur JOIN gateway_admin_users u ON u.id = ur.admin_user_id
          WHERE ur.role_id=? AND ur.admin_user_id<>?`, [superRole.id, bound.id]);
      if (stripped.length) {
        await db.query('DELETE FROM gateway_admin_user_roles WHERE role_id=? AND admin_user_id<>?', [superRole.id, bound.id]);
        console.warn(`[permissions] super_admin 只绑定 ${bound.username},已从 ${stripped.map(x => x.username).join(', ')} 身上移除;请在权限管理给他们分配其他角色`);
      }
    } else {
      const holders = await superAdminHolders(db);
      console.warn(`[permissions] 绑定的超级管理员账号 "${SUPER_ADMIN_USERNAME}" 尚不存在(未登录过?),暂不改动现有 super_admin 持有者:${holders.map(h => h.username).join(', ') || '(无)'}`);
    }
  }

  // 4. Sync viewer permissions
  const [[viewerRole]] = await db.query(`SELECT id FROM gateway_admin_roles WHERE code='viewer' LIMIT 1`);
  if (viewerRole) {
    const viewerCodes = [
      'menu.dashboard',
      'menu.ops',
      'menu.ops.tasks',
      'menu.orders',
      'menu.orders.deposit',
      'menu.orders.payout',
      'menu.logs',
      'menu.logs.callbacks',
      'menu.logs.tasks',
      'menu.logs.api',
      'menu.logs.login',
    ];
    for (const code of viewerCodes) {
      await db.query(
        `INSERT IGNORE INTO gateway_admin_role_permissions (role_id, permission_code)
         VALUES (?, ?)`,
        [viewerRole.id, code]
      );
    }
  }
}

async function getUserPermissions(db, adminUserId, legacyRole = '') {
  if (!adminUserId) return [];
  if (legacyRole === 'admin') return permissionCodes();

  const [rows] = await db.query(
    `SELECT DISTINCT rp.permission_code
       FROM gateway_admin_user_roles ur
       JOIN gateway_admin_roles r ON r.id = ur.role_id AND r.status='active'
       JOIN gateway_admin_role_permissions rp ON rp.role_id = r.id
      WHERE ur.admin_user_id=?`,
    [adminUserId]
  );
  return rows.map(r => r.permission_code);
}

// 首次登录(尚无任何角色)时挂默认角色:
//   · 用户名 = SUPER_ADMIN_USERNAME(默认 wayne)→ super_admin(全系统唯一、固定绑定)
//   · 其他人一律 viewer,由超管在「权限管理」再分配角色(财务/运营等)
// 已有角色的用户不再动:否则超管把某个 admin 换成受限角色后,下次登录又被挂回来,
// 动钱接口上的 requirePermission 就永远拦不住任何 admin。
async function assignDefaultRole(db, adminUserId, legacyRole = 'operator') {
  const [[has]] = await db.query('SELECT COUNT(*) n FROM gateway_admin_user_roles WHERE admin_user_id=?', [adminUserId]);
  if (has && Number(has.n) > 0) return;
  const [[me]] = await db.query('SELECT username FROM gateway_admin_users WHERE id=? LIMIT 1', [adminUserId]);
  const roleCode = me && String(me.username || '').toLowerCase() === SUPER_ADMIN_USERNAME ? 'super_admin' : 'viewer';
  const [[role]] = await db.query('SELECT id FROM gateway_admin_roles WHERE code=? LIMIT 1', [roleCode]);
  if (!role) return;
  await db.query(
    'INSERT IGNORE INTO gateway_admin_user_roles (admin_user_id, role_id) VALUES (?, ?)',
    [adminUserId, role.id]
  );
}

module.exports = {
  PERMISSIONS,
  ensureSeeded,
  getUserPermissions,
  assignDefaultRole,
  superAdminHolders,
  permissionName,
  permissionTier,
  MONEY_CODES,
  SUPER_ADMIN_USERNAME,
};
