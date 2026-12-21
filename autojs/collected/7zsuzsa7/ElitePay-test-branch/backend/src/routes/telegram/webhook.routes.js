const router = require('express').Router();
const db = require('../../config/db');
const bot = require('../../utils/telegramBot');
const tg = require('../../services/telegramNotify.service');

async function validateSecret(req, res, next) {
  const [[row]] = await db.query(
    `SELECT setting_value FROM system_settings WHERE setting_key='TELEGRAM_BOT_ENABLED' LIMIT 1`
  );
  if (!row || row.setting_value !== 'true') return res.status(403).json({ ok: false });

  const [[secretRow]] = await db.query(
    `SELECT setting_value FROM system_settings WHERE setting_key='TELEGRAM_WEBHOOK_SECRET' LIMIT 1`
  );
  const secret = secretRow?.setting_value || '';
  if (!secret || req.headers['x-telegram-bot-api-secret-token'] !== secret) {
    return res.status(403).json({ ok: false });
  }
  next();
}

function parseDate(args = []) {
  const joined = args.join(' ');
  if (/昨日|昨天|yesterday/i.test(joined)) {
    const d = new Date(Date.now() - 24 * 60 * 60 * 1000);
    return tg.manilaDate(d);
  }
  if (/今日|今天|today/i.test(joined)) return tg.manilaDate();
  const hit = args.find(a => /^\d{4}-\d{2}-\d{2}$/.test(a));
  return hit || null;
}

function normalizeText(text) {
  return String(text || '').trim().replace(/\s+/g, ' ');
}

function tokenize(text) {
  const parts = normalizeText(text).split(/\s+/).filter(Boolean);
  const rawCmd = parts.shift() || '';
  const cmd = rawCmd.replace(/@\S+$/, '').toLowerCase();
  return { cmd, args: parts, raw: normalizeText(text), lower: normalizeText(text).toLowerCase() };
}

function helpText(isAdmin = false, isBound = false) {
  const lines = [
    '<b>PayGPO Telegram Bot</b>',
    '',
    '商户群命令 / Merchant commands:',
    '<code>/bind 绑定码</code> — 绑定商户 / bind merchant',
    '<code>/unbind</code> — 解绑 / unbind',
    '<code>/balance</code> 余额 · <code>/report</code> 日报',
    '<code>/payin 订单号</code> 代收 · <code>/payout 订单号</code> 代付',
    '<i>（群里请用带 / 的命令；隐私模式下普通文字收不到）</i>',
  ];
  if (isAdmin) {
    lines.push('', '管理群命令 / Admin commands:',
      '<code>/status</code> 系统状态 · <code>/admin_report</code> 管理日报',
      '<code>/admin_unbind</code> 解绑管理群');
  } else if (!isBound) {
    lines.push('', '绑定管理群 / Admin bind:', '<code>/admin_bind 绑定码</code>');
  }
  return lines.join('\n');
}

async function handleStart(chatId, username, args, chat) {
  if (args[0]) return handleBind(chatId, username, args, chat);
  const bound = await tg.getMerchantBinding(chatId);
  return tg.sendLogged(chatId, helpText(await tg.isAdminChat(chatId), !!bound), { merchantId: bound?.merchant_id || null, eventType: 'command_help' });
}

async function handleBind(chatId, username, args, chat) {
  const code = (args[0] || '').trim().toUpperCase();
  if (!code) return tg.sendLogged(chatId, '用法 / Usage: 绑定 绑定码 或 bind CODE', { eventType: 'merchant_bind_usage' });
  try {
    const row = await tg.bindMerchantChat({ code, chat, username });
    return tg.sendLogged(chatId,
      `✅ 绑定成功 / Bound successfully\n${tg.escapeHtml(row.merchant_name)} (${tg.escapeHtml(row.merchant_code)})`,
      { merchantId: row.merchant_id, eventType: 'merchant_bind_success' }
    );
  } catch (err) {
    return tg.sendLogged(chatId, `绑定失败 / Bind failed: ${tg.escapeHtml(err.message)}`, { eventType: 'merchant_bind_failed' });
  }
}

async function handleAdminBind(chatId, args, chat) {
  const code = (args[0] || '').trim().toUpperCase();
  if (!code) return tg.sendLogged(chatId, '用法 / Usage: 绑定管理群 绑定码 或 admin bind CODE', { eventType: 'admin_bind_usage' });
  try {
    await tg.bindAdminChatByCode({ code, chat });
    return tg.sendLogged(chatId, '✅ 已绑定为管理通知群 / Bound as admin notification group', { eventType: 'admin_bind_success' });
  } catch (err) {
    return tg.sendLogged(chatId, `绑定失败 / Bind failed: ${tg.escapeHtml(err.message)}`, { eventType: 'admin_bind_failed' });
  }
}

async function handleAdminStatus(chatId) {
  if (!(await tg.isAdminChat(chatId))) return tg.sendLogged(chatId, '当前群不是管理群 / This chat is not an admin group', { eventType: 'admin_status_denied' });
  const text = await tg.buildAdminDailyReport(tg.manilaDate());
  return tg.sendLogged(chatId, text, { eventType: 'admin_status' });
}

async function handleReport(chatId, args) {
  const date = parseDate(args);
  if (await tg.isAdminChat(chatId)) {
    const text = await tg.buildAdminDailyReport(date);
    return tg.sendLogged(chatId, text, { eventType: 'admin_report' });
  }
  const binding = await tg.getMerchantBinding(chatId);
  if (!binding) return tg.sendLogged(chatId, '当前群未绑定商户。请发送：绑定 绑定码\nThis chat is not bound. Send: bind CODE', { eventType: 'report_unbound' });
  return tg.sendMerchantDailyReportToChat({ merchantId: binding.merchant_id, chatId, date });
}

async function handleRecentOrders(chatId, args) {
  const binding = await tg.getMerchantBinding(chatId);
  if (!binding) return tg.sendLogged(chatId, '当前群未绑定商户。请发送：绑定 绑定码\nThis chat is not bound. Send: bind CODE', { eventType: 'orders_unbound' });
  const n = Math.min(Math.max(Number(args[0]) || 5, 1), 10);
  const [rows] = await db.query(
    `SELECT order_no, merchant_order_no, amount, currency, status, created_at
       FROM gateway_payment_orders
      WHERE merchant_id=? ORDER BY id DESC LIMIT ?`,
    [binding.merchant_id, n]
  );
  if (!rows.length) return tg.sendLogged(chatId, '暂无订单 / No orders found', { merchantId: binding.merchant_id, eventType: 'recent_orders_empty' });
  const lines = rows.map(r =>
    `• <code>${tg.escapeHtml(r.order_no)}</code> ${tg.escapeHtml(r.currency)} ${tg.money(r.amount)} ${tg.escapeHtml(r.status)} ${tg.manilaTime(r.created_at)}`
  );
  return tg.sendLogged(chatId, [`📋 <b>Recent ${n} Payin Orders</b>`, ...lines].join('\n'), { merchantId: binding.merchant_id, eventType: 'recent_orders' });
}

function commandFromNatural({ cmd, args, raw, lower }) {
  if (cmd === '/start') return { name: 'start', args };
  if (['/help', 'help', '帮助', '菜单'].includes(cmd)) return { name: 'help', args };
  if (['/balance', 'balance', '余额', '查余额'].includes(cmd) || /^(余额|查余额)(\s|$)/.test(raw)) return { name: 'balance', args };
  if (['/orders', 'orders', '最近订单'].includes(cmd)) return { name: 'orders', args };
  if (['/query', 'query'].includes(cmd)) return { name: 'query', args };
  if (['/payin', 'payin', '代收', '查代收'].includes(cmd) || /^(代收|查代收)\s+/.test(raw)) return { name: 'payin', args };
  if (['/payout', 'payout', '代付', '查代付'].includes(cmd) || /^(代付|查代付)\s+/.test(raw)) return { name: 'payout', args };
  // 管理群绑定:宽容 /admin_bind、/admin bind、admin_bind、admin bind、绑定管理群 (+ 可选 @bot、可选绑定码)
  {
    const m = raw.match(/^\/?admin[_ ]bind(?:@\S+)?\s*(.*)$/i) || raw.match(/^绑定管理群(?:@\S+)?\s*(.*)$/);
    if (m) return { name: 'admin_bind', args: [m[1].trim()] };
  }
  if (['/admin_unbind', 'admin_unbind'].includes(cmd) || /^(解绑管理群|admin unbind)/i.test(raw)) return { name: 'admin_unbind', args };
  if (['/admin_report', 'admin_report'].includes(cmd) || /^(管理日报|admin report)/i.test(raw)) return { name: 'admin_report', args };
  if (['/status', 'status', '状态', '系统状态', '异常'].includes(cmd) || lower === 'system status') return { name: 'admin_status', args };
  if (['/report', 'report', '日报', '今日日报', '昨日日报'].includes(cmd) || /^(今日|昨日)?日报(\s|$)/.test(raw)) return { name: 'report', args: cmd.includes('昨日') ? ['昨日', ...args] : args };
  // 商户绑定:宽容 /bind、bind、绑定 (+ 可选 @bot);无码则走用法提示
  {
    const m = raw.match(/^\/?bind(?:@\S+)?\s+(.+)$/i) || raw.match(/^绑定(?:@\S+)?\s+(.+)$/);
    if (m) return { name: 'bind', args: [m[1].trim()] };
    if (['/bind', 'bind', '绑定'].includes(cmd)) return { name: 'bind', args: [] };
  }
  if (['/unbind', 'unbind', '解绑'].includes(cmd)) return { name: 'unbind', args };
  // 未匹配任何命令 → 忽略,不回复(群里正常聊天不该被刷屏;要帮助请发 /help 或 帮助)
  return { name: 'ignore', args };
}

router.post('/', validateSecret, async (req, res) => {
  res.json({ ok: true });

  try {
    const update = req.body;
    const msg = update.message || update.edited_message;
    if (!msg || !msg.text) return;

    const chat = msg.chat;
    const chatId = chat.id;
    const username = msg.from?.username || msg.from?.first_name || '';
    await tg.touchMerchantChat(chat);

    const parsed = tokenize(msg.text);
    const action = commandFromNatural(parsed);

    if (action.name === 'ignore') return; // 非命令消息:不回复
    if (action.name === 'start') return handleStart(chatId, username, action.args, chat);
    if (action.name === 'help') return tg.sendLogged(chatId, helpText(await tg.isAdminChat(chatId), !!(await tg.getMerchantBinding(chatId))), { eventType: 'command_help' });
    if (action.name === 'bind') return handleBind(chatId, username, action.args, chat);
    if (action.name === 'admin_bind') return handleAdminBind(chatId, action.args, chat);
    if (action.name === 'admin_unbind') {
      await tg.unbindAdminChat(chatId);
      return tg.sendLogged(chatId, '已解绑管理群 / Admin group unbound', { eventType: 'admin_unbind' });
    }
    if (action.name === 'unbind') {
      const binding = await tg.getMerchantBinding(chatId);
      await tg.unbindMerchantChat(chatId);
      return tg.sendLogged(chatId, '已解绑当前群 / This chat has been unbound', { merchantId: binding?.merchant_id || null, eventType: 'merchant_unbind' });
    }
    if (action.name === 'balance') return tg.handleBalance(chatId, action.args);
    if (action.name === 'orders') return handleRecentOrders(chatId, action.args);
    if (action.name === 'query') return tg.handleOrder(chatId, 'payin', action.args);
    if (action.name === 'payin') return tg.handleOrder(chatId, 'payin', action.args);
    if (action.name === 'payout') return tg.handleOrder(chatId, 'payout', action.args);
    if (action.name === 'report') return handleReport(chatId, action.args);
    if (action.name === 'admin_report') {
      if (!(await tg.isAdminChat(chatId))) return tg.sendLogged(chatId, '当前群不是管理群 / This chat is not an admin group', { eventType: 'admin_report_denied' });
      const text = await tg.buildAdminDailyReport(parseDate(action.args));
      return tg.sendLogged(chatId, text, { eventType: 'admin_report' });
    }
    if (action.name === 'admin_status') return handleAdminStatus(chatId);
  } catch (e) {
    console.error('[TG webhook error]', e.message);
    const chatId = req.body?.message?.chat?.id || req.body?.edited_message?.chat?.id;
    if (chatId) bot.sendMessage(chatId, `命令处理失败 / Command failed: ${tg.escapeHtml(e.message)}`).catch(() => {});
  }
});

module.exports = router;
