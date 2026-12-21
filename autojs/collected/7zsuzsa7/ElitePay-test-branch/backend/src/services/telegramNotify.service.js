'use strict';

const crypto = require('crypto');
const db = require('../config/db');
const bot = require('../utils/telegramBot');

function escapeHtml(value) {
  return String(value ?? '')
    .replace(/&/g, '&amp;')
    .replace(/</g, '&lt;')
    .replace(/>/g, '&gt;');
}

function zhEn(zh, en) {
  return `${zh} / ${en}`;
}

function money(value) {
  const n = Number(value || 0);
  return Number.isFinite(n) ? n.toLocaleString('en-US', { minimumFractionDigits: 2, maximumFractionDigits: 2 }) : '0.00';
}

function manilaDate(date = new Date()) {
  return new Date(date).toLocaleDateString('sv-SE', { timeZone: 'Asia/Manila' });
}

function manilaTime(date = new Date()) {
  return new Date(date).toLocaleString('sv-SE', { timeZone: 'Asia/Manila' }).replace('T', ' ') + ' PHT';
}

function dayRange(date) {
  const d = date || manilaDate();
  return { date: d, start: `${d} 00:00:00`, end: `${d} 23:59:59` };
}

async function setting(key, fallback = '') {
  const [[row]] = await db.query('SELECT setting_value FROM system_settings WHERE setting_key=? LIMIT 1', [key]);
  return row?.setting_value ?? process.env[key] ?? fallback;
}

async function logSend({ merchantId = null, chatId, eventType, text, success, error }) {
  try {
    await db.query(
      `INSERT INTO gateway_telegram_notification_logs
         (merchant_id, chat_id, event_type, message_text, success, error_message)
       VALUES (?, ?, ?, ?, ?, ?)`,
      [merchantId, String(chatId), eventType, text, success ? 1 : 0, error ? String(error).slice(0, 500) : null]
    );
  } catch (_) {}
}

async function sendLogged(chatId, text, { merchantId = null, eventType = 'manual', extra = {} } = {}) {
  try {
    const result = await bot.sendMessage(chatId, text, { disable_web_page_preview: true, ...extra });
    await logSend({ merchantId, chatId, eventType, text, success: !!result?.ok, error: result?.ok ? null : (result?.description || result?.raw || 'send failed') });
    return result;
  } catch (err) {
    await logSend({ merchantId, chatId, eventType, text, success: false, error: err.message });
    throw err;
  }
}

async function notifyAdmin(eventType, text) {
  const [rows] = await db.query(`SELECT chat_id FROM gateway_telegram_admin_chats WHERE status='active'`);
  for (const row of rows) {
    await sendLogged(row.chat_id, text, { eventType }).catch(() => {});
  }
}

async function notifyMerchant(merchantId, eventType, text) {
  if (!merchantId) return;
  const [rows] = await db.query(
    `SELECT chat_id FROM gateway_telegram_merchant_chats WHERE merchant_id=? AND status='active'`,
    [merchantId]
  );
  for (const row of rows) {
    await sendLogged(row.chat_id, text, { merchantId, eventType }).catch(() => {});
  }
}

async function bindAdminChat(chat) {
  await db.query(
    `INSERT INTO gateway_telegram_admin_chats (chat_id, chat_type, chat_title, status, bound_at, unbound_at)
     VALUES (?, ?, ?, 'active', NOW(), NULL)
     ON DUPLICATE KEY UPDATE chat_type=VALUES(chat_type), chat_title=VALUES(chat_title),
       status='active', unbound_at=NULL, updated_at=NOW()`,
    [String(chat.id), chat.type || null, chat.title || chat.username || null]
  );
}

async function generateAdminBindCode({ adminId = null, expiresMinutes = 15 } = {}) {
  const code = crypto.randomBytes(4).toString('hex').toUpperCase();
  const expiresAt = new Date(Date.now() + Number(expiresMinutes || 15) * 60 * 1000);
  await db.query(
    `INSERT INTO gateway_telegram_admin_bind_codes (code, expires_at, created_by) VALUES (?, ?, ?)`,
    [code, expiresAt, adminId]
  );
  return { code, expires_at: expiresAt, created_by: adminId };
}

async function bindAdminChatByCode({ code, chat }) {
  if (!['group', 'supergroup'].includes(chat.type)) {
    throw new Error('请在群里绑定管理群 / Please bind admin chat in a group');
  }
  const conn = await db.getConnection();
  try {
    await conn.beginTransaction();
    const [[row]] = await conn.query(
      `SELECT * FROM gateway_telegram_admin_bind_codes
        WHERE code=? AND used=0 AND expires_at>NOW()
        LIMIT 1 FOR UPDATE`,
      [code]
    );
    if (!row) throw new Error('绑定码无效或已过期 / Bind code is invalid or expired');

    await conn.query(
      `INSERT INTO gateway_telegram_admin_chats (chat_id, chat_type, chat_title, status, bound_at, unbound_at)
       VALUES (?, ?, ?, 'active', NOW(), NULL)
       ON DUPLICATE KEY UPDATE chat_type=VALUES(chat_type), chat_title=VALUES(chat_title),
         status='active', unbound_at=NULL, updated_at=NOW()`,
      [String(chat.id), chat.type || null, chat.title || chat.username || null]
    );
    await conn.query(
      `UPDATE gateway_telegram_admin_bind_codes
          SET used=1, used_chat_id=?, used_at=NOW()
        WHERE id=?`,
      [String(chat.id), row.id]
    );
    await conn.commit();
    return row;
  } catch (err) {
    try { await conn.rollback(); } catch (_) {}
    throw err;
  } finally {
    conn.release();
  }
}

async function unbindAdminChat(chatId) {
  await db.query(
    `UPDATE gateway_telegram_admin_chats SET status='inactive', unbound_at=NOW(), updated_at=NOW() WHERE chat_id=?`,
    [String(chatId)]
  );
}

async function isAdminChat(chatId) {
  const [[row]] = await db.query(
    `SELECT id FROM gateway_telegram_admin_chats WHERE chat_id=? AND status='active' LIMIT 1`,
    [String(chatId)]
  );
  return !!row;
}

async function generateBindCode({ merchantId, adminId = null, expiresMinutes = 15 }) {
  const code = crypto.randomBytes(4).toString('hex').toUpperCase();
  const expiresAt = new Date(Date.now() + Number(expiresMinutes || 15) * 60 * 1000);
  await db.query(
    `INSERT INTO gateway_telegram_bind_codes (merchant_id, code, expires_at) VALUES (?, ?, ?)`,
    [merchantId, code, expiresAt]
  );
  return { code, merchant_id: merchantId, expires_at: expiresAt, created_by: adminId };
}

async function bindMerchantChat({ code, chat, username }) {
  const conn = await db.getConnection();
  try {
    await conn.beginTransaction();
    const [[row]] = await conn.query(
      `SELECT bc.*, m.merchant_name, m.merchant_code
         FROM gateway_telegram_bind_codes bc
         JOIN gateway_merchants m ON m.id=bc.merchant_id
        WHERE bc.code=? AND bc.used=0 AND bc.expires_at>NOW()
        LIMIT 1 FOR UPDATE`,
      [code]
    );
    if (!row) throw new Error('绑定码无效或已过期');

    await conn.query(
      `INSERT INTO gateway_telegram_merchant_chats
         (merchant_id, chat_id, chat_type, chat_title, chat_username, status, bound_at, unbound_at, last_seen_at, bind_code_id)
       VALUES (?, ?, ?, ?, ?, 'active', NOW(), NULL, NOW(), ?)
       ON DUPLICATE KEY UPDATE merchant_id=VALUES(merchant_id), chat_type=VALUES(chat_type),
         chat_title=VALUES(chat_title), chat_username=VALUES(chat_username), status='active',
         unbound_at=NULL, last_seen_at=NOW(), bind_code_id=VALUES(bind_code_id), updated_at=NOW()`,
      [row.merchant_id, String(chat.id), chat.type || null, chat.title || chat.username || null, username || null, row.id]
    );
    await conn.query(
      `INSERT INTO gateway_telegram_bindings (chat_id, chat_username, merchant_id, status, bound_at)
       VALUES (?, ?, ?, 'active', NOW())
       ON DUPLICATE KEY UPDATE status='active', chat_username=VALUES(chat_username), merchant_id=VALUES(merchant_id), bound_at=NOW(), unbound_at=NULL`,
      [String(chat.id), username || null, row.merchant_id]
    ).catch(() => {});
    await conn.query(`UPDATE gateway_telegram_bind_codes SET used=1 WHERE id=?`, [row.id]);
    await conn.commit();
    return row;
  } catch (err) {
    try { await conn.rollback(); } catch (_) {}
    throw err;
  } finally {
    conn.release();
  }
}

async function unbindMerchantChat(chatId) {
  await db.query(
    `UPDATE gateway_telegram_merchant_chats SET status='unbound', unbound_at=NOW(), updated_at=NOW() WHERE chat_id=?`,
    [String(chatId)]
  );
  await db.query(
    `UPDATE gateway_telegram_bindings SET status='unbound', unbound_at=NOW() WHERE chat_id=? AND status='active'`,
    [String(chatId)]
  ).catch(() => {});
}

async function getMerchantBinding(chatId) {
  const [[row]] = await db.query(
    `SELECT c.*, m.merchant_name, m.merchant_code, m.currency
       FROM gateway_telegram_merchant_chats c
       JOIN gateway_merchants m ON m.id=c.merchant_id
      WHERE c.chat_id=? AND c.status='active'
      LIMIT 1`,
    [String(chatId)]
  );
  return row || null;
}

async function touchMerchantChat(chat) {
  await db.query(
    `UPDATE gateway_telegram_merchant_chats
        SET last_seen_at=NOW(), chat_title=COALESCE(?, chat_title), updated_at=NOW()
      WHERE chat_id=?`,
    [chat.title || chat.username || null, String(chat.id)]
  ).catch(() => {});
}

async function handleBalance(chatId, args = []) {
  const binding = await getMerchantBinding(chatId);
  if (!binding) return sendLogged(chatId, '当前群未绑定商户。请发送：绑定 绑定码\nThis chat is not bound. Send: bind CODE', { eventType: 'command_balance_unbound' });
  const currency = (args[0] || binding.currency || 'PHP').toUpperCase();
  const [[bal]] = await db.query(
    `SELECT available_balance, frozen_balance, currency
       FROM gateway_merchant_balances
      WHERE merchant_id=? AND currency=? LIMIT 1`,
    [binding.merchant_id, currency]
  );
  const available = Number(bal?.available_balance || 0);
  const frozen = Number(bal?.frozen_balance || 0);
  return sendLogged(chatId, [
    `💰 <b>${escapeHtml(binding.merchant_name)}</b>`,
    `${zhEn('商户号', 'Merchant')}: <code>${escapeHtml(binding.merchant_code)}</code>`,
    `${zhEn('币种', 'Currency')}: ${escapeHtml(currency)}`,
    `${zhEn('可用余额', 'Available')}: <b>${money(available)}</b>`,
    `${zhEn('冻结金额', 'Frozen')}: ${money(frozen)}`,
    `${zhEn('合计余额', 'Total')}: ${money(available + frozen)}`,
    `${zhEn('时间', 'Time')}: ${manilaTime()}`,
  ].join('\n'), { merchantId: binding.merchant_id, eventType: 'command_balance' });
}

async function handleOrder(chatId, type, args = []) {
  const binding = await getMerchantBinding(chatId);
  if (!binding) return sendLogged(chatId, '当前群未绑定商户。请发送：绑定 绑定码\nThis chat is not bound. Send: bind CODE', { eventType: 'command_order_unbound' });
  const orderNo = (args[0] || '').trim();
  if (!orderNo) return sendLogged(chatId, `用法 / Usage: ${type === 'payin' ? '代收' : '代付'} 订单号`, { merchantId: binding.merchant_id, eventType: 'command_order_usage' });

  if (type === 'payin') {
    const [[o]] = await db.query(
      `SELECT order_no, merchant_order_no, amount, fee_amount, net_amount, currency, status, payer_name, payer_mobile, created_at, completed_at
         FROM gateway_payment_orders
        WHERE merchant_id=? AND (order_no=? OR merchant_order_no=?) LIMIT 1`,
      [binding.merchant_id, orderNo, orderNo]
    );
    if (!o) return sendLogged(chatId, `未找到代收订单 / Payin order not found: <code>${escapeHtml(orderNo)}</code>`, { merchantId: binding.merchant_id, eventType: 'command_payin_not_found' });
    return sendLogged(chatId, [
      `📥 <b>${zhEn('代收订单', 'Payin Order')}</b>`,
      `${zhEn('平台订单', 'Order')}: <code>${escapeHtml(o.order_no)}</code>`,
      `${zhEn('商户订单', 'Merchant Order')}: <code>${escapeHtml(o.merchant_order_no || '-')}</code>`,
      `${zhEn('状态', 'Status')}: <b>${escapeHtml(o.status)}</b>`,
      `${zhEn('金额', 'Amount')}: ${escapeHtml(o.currency)} ${money(o.amount)}`,
      `${zhEn('手续费', 'Fee')}: ${money(o.fee_amount)}`,
      `${zhEn('净入账', 'Net')}: ${money(o.net_amount)}`,
      `${zhEn('付款人', 'Payer')}: ${escapeHtml(o.payer_name || o.payer_mobile || '-')}`,
      `${zhEn('创建', 'Created')}: ${manilaTime(o.created_at)}`,
      o.completed_at ? `${zhEn('完成', 'Completed')}: ${manilaTime(o.completed_at)}` : '',
    ].filter(Boolean).join('\n'), { merchantId: binding.merchant_id, eventType: 'command_payin' });
  }

  const [[t]] = await db.query(
    `SELECT task_no, merchant_order_no, amount, fee, currency, status, payout_account_no, payout_account_name, created_at, finished_at, result_message
       FROM gateway_payout_tasks
      WHERE merchant_id=? AND (task_no=? OR merchant_order_no=?) LIMIT 1`,
    [binding.merchant_id, orderNo, orderNo]
  );
  if (!t) return sendLogged(chatId, `未找到代付订单 / Payout order not found: <code>${escapeHtml(orderNo)}</code>`, { merchantId: binding.merchant_id, eventType: 'command_payout_not_found' });
  return sendLogged(chatId, [
    `📤 <b>${zhEn('代付订单', 'Payout Order')}</b>`,
    `${zhEn('平台订单', 'Task')}: <code>${escapeHtml(t.task_no)}</code>`,
    `${zhEn('商户订单', 'Merchant Order')}: <code>${escapeHtml(t.merchant_order_no || '-')}</code>`,
    `${zhEn('状态', 'Status')}: <b>${escapeHtml(t.status)}</b>`,
    `${zhEn('金额', 'Amount')}: ${escapeHtml(t.currency || 'PHP')} ${money(t.amount)}`,
    `${zhEn('手续费', 'Fee')}: ${money(t.fee)}`,
    `${zhEn('收款账号', 'Receiver')}: <code>${escapeHtml(t.payout_account_no || '-')}</code> ${escapeHtml(t.payout_account_name || '')}`,
    t.result_message ? `${zhEn('备注', 'Message')}: ${escapeHtml(t.result_message)}` : '',
    `${zhEn('创建', 'Created')}: ${manilaTime(t.created_at)}`,
    t.finished_at ? `${zhEn('完成', 'Finished')}: ${manilaTime(t.finished_at)}` : '',
  ].filter(Boolean).join('\n'), { merchantId: binding.merchant_id, eventType: 'command_payout' });
}

async function buildMerchantDailyReport(merchantId, date = null) {
  const { date: day, start, end } = dayRange(date);
  const [[m]] = await db.query(`SELECT id, merchant_name, merchant_code, currency FROM gateway_merchants WHERE id=? LIMIT 1`, [merchantId]);
  if (!m) throw new Error('Merchant not found');
  const [[bal]] = await db.query(
    `SELECT available_balance, frozen_balance FROM gateway_merchant_balances WHERE merchant_id=? AND currency=? LIMIT 1`,
    [merchantId, m.currency || 'PHP']
  );
  const [[payin]] = await db.query(
    `SELECT COUNT(*) total, SUM(status='success') success_count,
            COALESCE(SUM(CASE WHEN status='success' THEN amount ELSE 0 END),0) success_amount
       FROM gateway_payment_orders WHERE merchant_id=? AND created_at BETWEEN ? AND ?`,
    [merchantId, start, end]
  );
  const [[payout]] = await db.query(
    `SELECT COUNT(*) total, SUM(status='success') success_count, SUM(status='failed') failed_count,
            COALESCE(SUM(CASE WHEN status='success' THEN amount ELSE 0 END),0) success_amount
       FROM gateway_payout_tasks WHERE merchant_id=? AND created_at BETWEEN ? AND ?`,
    [merchantId, start, end]
  );
  const [[topup]] = await db.query(
    `SELECT COALESCE(SUM(credit_amount),0) amount, COUNT(*) count
       FROM gateway_merchant_topups WHERE merchant_id=? AND status='success' AND confirmed_at BETWEEN ? AND ?`,
    [merchantId, start, end]
  ).catch(() => [[{ amount: 0, count: 0 }]]);
  const [[rev]] = await db.query(
    `SELECT COALESCE(SUM(l.amount),0) amount, COUNT(*) count
       FROM gateway_merchant_balance_logs l
      WHERE l.merchant_id=? AND l.change_type='payout_reversal' AND l.created_at BETWEEN ? AND ?`,
    [merchantId, start, end]
  );
  return [
    `📊 <b>${zhEn('商户日报', 'Merchant Daily Report')}</b>`,
    `${zhEn('日期', 'Date')}: ${day}`,
    `${zhEn('商户', 'Merchant')}: <b>${escapeHtml(m.merchant_name)}</b> (${escapeHtml(m.merchant_code)})`,
    `${zhEn('可用余额', 'Available')}: <b>${money(bal?.available_balance)} ${escapeHtml(m.currency || 'PHP')}</b>`,
    `${zhEn('冻结金额', 'Frozen')}: ${money(bal?.frozen_balance)} ${escapeHtml(m.currency || 'PHP')}`,
    '————————————',
    `${zhEn('代收', 'Payin')}: ${payin.success_count || 0}/${payin.total || 0} · ${money(payin.success_amount)}`,
    `${zhEn('代付', 'Payout')}: ${payout.success_count || 0}/${payout.total || 0} · ${money(payout.success_amount)}`,
    `${zhEn('代付失败', 'Payout Failed')}: ${payout.failed_count || 0}`,
    `${zhEn('内充', 'Topup')}: ${topup.count || 0} · ${money(topup.amount)}`,
    `${zhEn('回冲', 'Reversal')}: ${rev.count || 0} · ${money(rev.amount)}`,
  ].join('\n');
}

async function buildAdminDailyReport(date = null) {
  const { date: day, start, end } = dayRange(date);
  const [[payin]] = await db.query(
    `SELECT COUNT(*) total, SUM(status='success') success_count,
            COALESCE(SUM(CASE WHEN status='success' THEN amount ELSE 0 END),0) success_amount
       FROM gateway_payment_orders WHERE created_at BETWEEN ? AND ?`,
    [start, end]
  );
  const [[payout]] = await db.query(
    `SELECT COUNT(*) total, SUM(status='success') success_count, SUM(status='manual') manual_count,
            COALESCE(SUM(CASE WHEN status='success' THEN amount ELSE 0 END),0) success_amount
       FROM gateway_payout_tasks WHERE created_at BETWEEN ? AND ?`,
    [start, end]
  );
  const [[topup]] = await db.query(
    `SELECT COALESCE(SUM(credit_amount),0) amount, COUNT(*) count
       FROM gateway_merchant_topups WHERE status='success' AND confirmed_at BETWEEN ? AND ?`,
    [start, end]
  ).catch(() => [[{ amount: 0, count: 0 }]]);
  const [[balances]] = await db.query(
    `SELECT COALESCE(SUM(available_balance),0) available, COALESCE(SUM(frozen_balance),0) frozen FROM gateway_merchant_balances`
  );
  const [[protocol]] = await db.query(
    `SELECT COUNT(*) total FROM gpo_protocol_accounts WHERE status='active'`
  ).catch(() => [[{ total: 0 }]]);
  const [[protocolFunds]] = await db.query(
    `SELECT
        COUNT(*) active_count,
        SUM(payout_enabled=1) payout_enabled_count,
        COALESCE(SUM(COALESCE(last_real_balance,0)),0) real_balance,
        COALESCE(SUM(GREATEST(0, COALESCE(last_real_balance,0) - COALESCE(min_balance,0))),0) available_balance
       FROM gpo_protocol_accounts
      WHERE status='active'`
  ).catch(() => [[{ active_count: 0, payout_enabled_count: 0, real_balance: 0, available_balance: 0 }]]);
  const activeCount = protocolFunds.active_count || protocol.total || 0;
  return [
    `📊 <b>${zhEn('平台日报', 'Daily Report')}</b> · ${day}`,
    '————————————',
    `${zhEn('代收', 'Payin')}: ${payin.success_count || 0}/${payin.total || 0} · ${money(payin.success_amount)}`,
    `${zhEn('代付', 'Payout')}: ${payout.success_count || 0}/${payout.total || 0} · ${money(payout.success_amount)}`,
    `${zhEn('内充', 'Topup')}: ${topup.count || 0} · ${money(topup.amount)}`,
    '————————————',
    `${zhEn('商户可用余额', 'Merchant Available')}: ${money(balances.available)}`,
    `${zhEn('账号总余额', 'Account Total')}: ${money(protocolFunds.real_balance)}`,
    `${zhEn('账号可用余额', 'Account Available')}: <b>${money(protocolFunds.available_balance)}</b>`,
    `${zhEn('协议账号', 'Accounts')}: ${activeCount} · ${zhEn('可出款', 'payout')} ${protocolFunds.payout_enabled_count || 0}`,
  ].join('\n');
}

async function sendAdminDailyReport(date = null) {
  const text = await buildAdminDailyReport(date);
  await notifyAdmin('admin_daily_report', text);
  return text;
}

async function sendMerchantDailyReportToChat({ merchantId, chatId, date = null }) {
  const text = await buildMerchantDailyReport(merchantId, date);
  await sendLogged(chatId, text, { merchantId, eventType: 'merchant_daily_report' });
  return text;
}

async function sendMerchantDailyReports(date = null) {
  const [rows] = await db.query(
    `SELECT DISTINCT merchant_id FROM gateway_telegram_merchant_chats WHERE status='active'`
  );
  for (const row of rows) {
    const text = await buildMerchantDailyReport(row.merchant_id, date).catch((err) => `日报生成失败 / Report failed: ${escapeHtml(err.message)}`);
    await notifyMerchant(row.merchant_id, 'merchant_daily_report', text);
  }
  return { merchants: rows.length };
}

module.exports = {
  escapeHtml,
  money,
  manilaDate,
  manilaTime,
  setting,
  sendLogged,
  notifyAdmin,
  notifyMerchant,
  bindAdminChat,
  generateAdminBindCode,
  bindAdminChatByCode,
  unbindAdminChat,
  isAdminChat,
  generateBindCode,
  bindMerchantChat,
  unbindMerchantChat,
  getMerchantBinding,
  touchMerchantChat,
  handleBalance,
  handleOrder,
  buildAdminDailyReport,
  buildMerchantDailyReport,
  sendAdminDailyReport,
  sendMerchantDailyReportToChat,
  sendMerchantDailyReports,
};
