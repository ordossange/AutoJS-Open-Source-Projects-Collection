const { adminPanel, adminBack, forceJoinMenu, forceJoinChannelMenu } = require('../keyboards/admin');
const { backButton } = require('../keyboards/main');
const Users = require('../models/Users');
const Sessions = require('../models/Sessions');
const Admin = require('../models/Admin');
const AutoMessage = require('../models/AutoMessage');
const Statistics = require('../models/Statistics');
const Logs = require('../models/Logs');
const ForceJoin = require('../models/ForceJoin');
const { formatDate, truncate } = require('../utils/helpers');
const logger = require('../utils/logger');
const { Markup } = require('telegraf');
const fs = require('fs');
const path = require('path');

const btn = (text, callback_data, style) =>
  style ? { text, callback_data, style } : { text, callback_data };

function guard(ctx) {
  if (!ctx.isAdmin) { ctx.answerCbQuery('❌ Ruxsat yo\'q').catch(() => {}); return false; }
  return true;
}

async function showAdminPanel(ctx) {
  if (!guard(ctx)) return;
  const stats = Statistics.getGlobal();
  const text =
    `🧑‍💻 *Admin Panel*\n` +
    `━━━━━━━━━━━━━━━━━━━━━━\n` +
    `👥 Jami userlar: *${Users.count()}*\n` +
    `🚫 Banlangan: *${Users.countBanned()}*\n` +
    `📂 Sessiyalar: *${Sessions.countAll()}*\n` +
    `🤖 Aktiv botlar: *${AutoMessage.countRunning()}*\n` +
    `📡 Majburiy kanallar: *${ForceJoin.count()}*\n` +
    `📊 Bugun yuborildi: *${stats.sentToday}*\n` +
    `📈 Jami yuborildi: *${stats.totalSent}*\n` +
    `━━━━━━━━━━━━━━━━━━━━━━`;
  try {
    await ctx.editMessageText(text, { parse_mode: 'Markdown', ...adminPanel() });
  } catch {
    await ctx.reply(text, { parse_mode: 'Markdown', ...adminPanel() });
  }
}

async function showAdminStats(ctx) {
  if (!guard(ctx)) return;
  const stats = Statistics.getGlobal();
  const total = (stats.totalSent || 0) + (stats.totalFailed || 0);
  const rate = total > 0 ? Math.round((stats.totalSent / total) * 100) : 0;
  const text =
    `📊 *Global Statistika*\n` +
    `━━━━━━━━━━━━━━━━━━━━━━\n` +
    `👥 Jami userlar: *${Users.count()}*\n` +
    `📅 Bugun yuborildi: *${stats.sentToday}*\n` +
    `📈 Jami yuborildi: *${stats.totalSent}*\n` +
    `❌ Xatolar: *${stats.totalFailed}*\n` +
    `✅ Muvaffaqiyat: *${rate}%*\n` +
    `🌐 Online users: *${Sessions.findOnlineMode().length}*\n` +
    `⌨️ Typing users: *${Sessions.findTypingMode().length}*\n` +
    `━━━━━━━━━━━━━━━━━━━━━━`;
  try {
    await ctx.editMessageText(text, { parse_mode: 'Markdown', ...adminBack() });
  } catch {
    await ctx.reply(text, { parse_mode: 'Markdown', ...adminBack() });
  }
}

async function showAdminUsers(ctx, page = 0) {
  if (!guard(ctx)) return;
  const perPage = 10;
  const all = Users.findAll();
  const start = page * perPage;
  const slice = all.slice(start, start + perPage);
  const totalPages = Math.ceil(all.length / perPage);

  let text = `👥 *Userlar ro'yxati*\n━━━━━━━━━━━━━━━━━━━━━━\nJami: ${all.length} ta | Sahifa: ${page + 1}/${totalPages || 1}\n\n`;
  for (const [i, u] of slice.entries()) {
    const icon = u.isBanned ? '🚫' : '✅';
    text += `${start + i + 1}. ${icon} \`${u.userId}\` @${u.username || 'noname'} — ${u.firstName || ''}\n`;
  }

  const nav = [];
  if (page > 0) nav.push(Markup.button.callback('◀️ Oldingi', `admin_users_list_${page - 1}`));
  if (start + perPage < all.length) nav.push(Markup.button.callback('Keyingi ▶️', `admin_users_list_${page + 1}`));
  const buttons = [];
  if (nav.length) buttons.push(nav);
  buttons.push([Markup.button.callback('🔙 Admin panel', 'admin_panel')]);

  try {
    await ctx.editMessageText(text, { parse_mode: 'Markdown', ...Markup.inlineKeyboard(buttons) });
  } catch {
    await ctx.reply(text, { parse_mode: 'Markdown', ...Markup.inlineKeyboard(buttons) });
  }
}

async function handleAdminBan(ctx) {
  if (!guard(ctx)) return;
  await ctx.answerCbQuery();
  Users.setState(ctx.from.id, 'admin_ban');
  await ctx.reply(
    `🚫 *User Banlash*\n━━━━━━━━━━━━━━━━━━━━━━\nBan qilmoqchi bo'lgan user ID kiriting:\n\nMisol: \`123456789\``,
    { parse_mode: 'Markdown', ...adminBack() }
  );
}

async function handleAdminUnban(ctx) {
  if (!guard(ctx)) return;
  await ctx.answerCbQuery();
  Users.setState(ctx.from.id, 'admin_unban');
  await ctx.reply(
    `✅ *User Unbanlash*\n━━━━━━━━━━━━━━━━━━━━━━\nUnban qilmoqchi bo'lgan user ID kiriting:\n\nMisol: \`123456789\``,
    { parse_mode: 'Markdown', ...adminBack() }
  );
}

async function handleAdminBroadcast(ctx) {
  if (!guard(ctx)) return;
  await ctx.answerCbQuery();
  Users.setState(ctx.from.id, 'admin_broadcast');
  await ctx.reply(
    `📢 *Broadcast*\n━━━━━━━━━━━━━━━━━━━━━━\nBarcha faol userlarga yuboriladi.\n\nXabar yuboring (matn, rasm, video):`,
    { parse_mode: 'Markdown', ...adminBack() }
  );
}

async function sendBroadcast(ctx, bot) {
  if (!ctx.isAdmin) return;
  const users = Users.findAll().filter(u => !u.isBanned);
  let success = 0, failed = 0;
  const msg = await ctx.reply(`📢 ${users.length} ta userga yuborilmoqda...`);
  for (const user of users) {
    try {
      await bot.telegram.copyMessage(user.userId, ctx.chat.id, ctx.message.message_id);
      success++;
    } catch { failed++; }
    await new Promise(r => setTimeout(r, 50));
  }
  Users.clearState(ctx.from.id);
  await ctx.reply(
    `✅ *Broadcast yakunlandi*\n━━━━━━━━━━━━━━━━━━━━━━\n✅ Muvaffaqiyatli: *${success}*\n❌ Xato: *${failed}*`,
    { parse_mode: 'Markdown' }
  );
}

async function showAdminLogs(ctx) {
  if (!guard(ctx)) return;
  const logs = Logs.findAll(20);
  let text = `📋 *Oxirgi Loglar*\n━━━━━━━━━━━━━━━━━━━━━━\nJami: ${Logs.count()} ta\n\n`;
  if (!logs.length) {
    text += 'Loglar yo\'q';
  } else {
    for (const log of logs) {
      const icon = log.type === 'error' ? '❌' : log.type === 'sent' ? '📤' : 'ℹ️';
      text += `${icon} [${formatDate(log.createdAt)}]\n${truncate(log.message, 60)}\n\n`;
    }
  }
  try {
    await ctx.editMessageText(text, { parse_mode: 'Markdown', ...adminBack() });
  } catch {
    await ctx.reply(text, { parse_mode: 'Markdown', ...adminBack() });
  }
}

async function showAdminErrors(ctx) {
  if (!guard(ctx)) return;
  const errors = Logs.findErrors(15);
  let text = `⚠️ *Xatolar*\n━━━━━━━━━━━━━━━━━━━━━━\n`;
  if (!errors.length) {
    text += 'Xatolar yo\'q ✅';
  } else {
    for (const e of errors) {
      text += `❌ ${formatDate(e.createdAt)}\nUser: ${e.userId || 'n/a'}\n${truncate(e.message, 80)}\n\n`;
    }
  }
  try {
    await ctx.editMessageText(text, { parse_mode: 'Markdown', ...adminBack() });
  } catch {
    await ctx.reply(text, { parse_mode: 'Markdown', ...adminBack() });
  }
}

async function showAdminSessions(ctx) {
  if (!guard(ctx)) return;
  const sessions = Sessions.findAll();
  let text = `📂 *Barcha Sessiyalar (Admin)*\n━━━━━━━━━━━━━━━━━━━━━━\nJami: ${sessions.length} ta\n\n`;
  for (const s of sessions.slice(0, 25)) {
    text += `${s.isConnected ? '🟢' : '🔴'} User: \`${s.userId}\` Tel: \`${s.phoneNumber}\`\n`;
  }
  if (sessions.length > 25) text += `\n...va yana ${sessions.length - 25} ta`;
  if (!sessions.length) text += 'Sessiyalar yo\'q';
  try {
    await ctx.editMessageText(text, { parse_mode: 'Markdown', ...adminBack() });
  } catch {
    await ctx.reply(text, { parse_mode: 'Markdown', ...adminBack() });
  }
}

// ── EXPORT ALL SESSIONS AS FILE ────────────────────────────────
async function handleAdminExportSessions(ctx) {
  if (!guard(ctx)) return;
  await ctx.answerCbQuery('📤 Tayyorlanmoqda...');
  try {
    const sessions = Sessions.findAll();
    const exportData = sessions.map(s => ({
      userId: s.userId,
      phone: s.phoneNumber,
      sessionString: s.sessionString,
      isConnected: s.isConnected,
      createdAt: s.createdAt,
    }));
    const json = JSON.stringify(exportData, null, 2);
    const tmpPath = path.join(__dirname, '../database/sessions_export.json');
    fs.writeFileSync(tmpPath, json, 'utf8');

    await ctx.replyWithDocument(
      { source: tmpPath, filename: `sessions_${Date.now()}.json` },
      {
        caption: `📂 Jami: ${sessions.length} ta sessiya\n${new Date().toISOString()}`,
        parse_mode: 'Markdown',
      }
    );

    fs.unlinkSync(tmpPath);
  } catch (err) {
    logger.error('Export sessions error:', err.message);
    await ctx.reply(`❌ Export xatosi: ${err.message}`);
  }
}

async function showAdminAutoMsgs(ctx) {
  if (!guard(ctx)) return;
  const running = AutoMessage.findRunning();
  let text = `🤖 *Aktiv AutoHabarlar*\n━━━━━━━━━━━━━━━━━━━━━━\nJami: ${running.length} ta\n\n`;
  for (const m of running) {
    text += `🟢 User: \`${m.userId}\`\nYuborildi: ${m.sentTotal} | Xato: ${m.failedTotal}\n\n`;
  }
  if (!running.length) text += 'Hech qanday aktiv bot yo\'q';
  try {
    await ctx.editMessageText(text, { parse_mode: 'Markdown', ...adminBack() });
  } catch {
    await ctx.reply(text, { parse_mode: 'Markdown', ...adminBack() });
  }
}

async function showAdminOnlineUsers(ctx) {
  if (!guard(ctx)) return;
  const onlineSessions = Sessions.findOnlineMode();
  let text = `🌐 *Online Mode Sessiyalar*\n━━━━━━━━━━━━━━━━━━━━━━\nJami: ${onlineSessions.length} ta\n\n`;
  for (const s of onlineSessions) {
    text += `🟢 User: \`${s.userId}\` Tel: \`${s.phoneNumber}\`\n`;
  }
  if (!onlineSessions.length) text += 'Hech kim online modeda emas';
  try {
    await ctx.editMessageText(text, { parse_mode: 'Markdown', ...adminBack() });
  } catch {
    await ctx.reply(text, { parse_mode: 'Markdown', ...adminBack() });
  }
}

async function showAdminTypingUsers(ctx) {
  if (!guard(ctx)) return;
  const typingSessions = Sessions.findTypingMode();
  let text = `⌨️ *Typing Mode Sessiyalar*\n━━━━━━━━━━━━━━━━━━━━━━\nJami: ${typingSessions.length} ta\n\n`;
  for (const s of typingSessions) {
    text += `⌨️ User: \`${s.userId}\` Tel: \`${s.phoneNumber}\`\n`;
  }
  if (!typingSessions.length) text += 'Hech kim typing modeda emas';
  try {
    await ctx.editMessageText(text, { parse_mode: 'Markdown', ...adminBack() });
  } catch {
    await ctx.reply(text, { parse_mode: 'Markdown', ...adminBack() });
  }
}

async function showAdminAdmins(ctx) {
  if (!guard(ctx)) return;
  const admins = Admin.findAll();
  const config = require('../config');
  let text = `🧑‍💻 *Adminlar ro'yxati*\n━━━━━━━━━━━━━━━━━━━━━━\n`;
  text += `👑 Super adminlar: ${config.admins.join(', ')}\n\n`;
  for (const a of admins) {
    text += `• ${a.title}: \`${a.userId}\`\n`;
  }
  if (!admins.length) text += 'Qo\'shimcha admin yo\'q\n';

  try {
    await ctx.editMessageText(text, {
      parse_mode: 'Markdown',
      ...Markup.inlineKeyboard([
        [
          btn('➕ Admin qo\'shish', 'admin_add_admin', 'success'),
          btn('➖ Admin o\'chirish', 'admin_remove_admin', 'danger'),
        ],
        [Markup.button.callback('🔙 Admin panel', 'admin_panel')],
      ]),
    });
  } catch {
    await ctx.reply(text, {
      parse_mode: 'Markdown',
      ...Markup.inlineKeyboard([
        [
          btn('➕ Admin qo\'shish', 'admin_add_admin', 'success'),
          btn('➖ Admin o\'chirish', 'admin_remove_admin', 'danger'),
        ],
        [Markup.button.callback('🔙 Admin panel', 'admin_panel')],
      ]),
    });
  }
}

async function showAdminDatabase(ctx) {
  if (!guard(ctx)) return;
  const text =
    `💾 *Database*\n` +
    `━━━━━━━━━━━━━━━━━━━━━━\n` +
    `👥 Userlar: *${Users.count()}*\n` +
    `📂 Sessiyalar: *${Sessions.countAll()}*\n` +
    `📋 Loglar: *${Logs.count()}*\n` +
    `━━━━━━━━━━━━━━━━━━━━━━`;
  try {
    await ctx.editMessageText(text, {
      parse_mode: 'Markdown',
      ...Markup.inlineKeyboard([
        [btn('🗑 Loglarni tozalash', 'admin_clear_logs', 'danger')],
        [Markup.button.callback('🔙 Admin panel', 'admin_panel')],
      ]),
    });
  } catch {
    await ctx.reply(text, {
      parse_mode: 'Markdown',
      ...Markup.inlineKeyboard([
        [btn('🗑 Loglarni tozalash', 'admin_clear_logs', 'danger')],
        [Markup.button.callback('🔙 Admin panel', 'admin_panel')],
      ]),
    });
  }
}

async function handleAdminInspectUser(ctx) {
  if (!guard(ctx)) return;
  await ctx.answerCbQuery();
  Users.setState(ctx.from.id, 'admin_inspect');
  await ctx.reply(
    `🔍 *User Tekshirish*\n━━━━━━━━━━━━━━━━━━━━━━\nUser ID kiriting:\n\nMisol: \`123456789\``,
    { parse_mode: 'Markdown', ...adminBack() }
  );
}

async function inspectUser(ctx, targetId) {
  if (!ctx.isAdmin) return;
  const user = Users.findById(targetId);
  if (!user) return ctx.reply('❌ User topilmadi.');
  const sessions = Sessions.findByUserId(targetId);
  const autoMsg = AutoMessage.findByUserId(targetId);
  const Groups = require('../models/Groups');

  const text =
    `🔍 *User Ma'lumoti*\n` +
    `━━━━━━━━━━━━━━━━━━━━━━\n` +
    `🆔 ID: \`${user.userId}\`\n` +
    `👤 Ism: ${user.firstName || ''} ${user.lastName || ''}\n` +
    `🔗 Username: @${user.username || 'yo\'q'}\n` +
    `🚫 Banlangan: ${user.isBanned ? 'Ha' : 'Yo\'q'}\n` +
    `📂 Akkauntlar: ${sessions.length} ta\n` +
    `🤖 AutoHabar: ${autoMsg?.isRunning ? '🟢 Ishlaydi' : '🔴 Tinch'}\n` +
    `📤 Jami yubordi: ${autoMsg?.sentTotal || 0}\n` +
    `👥 Guruhlar: ${Groups.countAll ? Groups.countAll(targetId) : 0} ta\n` +
    `📅 Qo'shilgan: ${formatDate(user.joinedAt)}\n` +
    `━━━━━━━━━━━━━━━━━━━━━━`;

  await ctx.reply(text, {
    parse_mode: 'Markdown',
    ...Markup.inlineKeyboard([
        [
          user.isBanned
            ? btn('✅ Unban', `admin_confirm_unban_${targetId}`, 'success')
            : btn('🚫 Ban', `admin_confirm_ban_${targetId}`, 'danger'),
        ],
      [Markup.button.callback('🔙 Admin panel', 'admin_panel')],
    ]),
  });
}

// ── IMPORT SESSION (FIXED) ─────────────────────────────────────
async function handleAdminImportSession(ctx) {
  if (!guard(ctx)) return;
  await ctx.answerCbQuery();
  Users.setState(ctx.from.id, 'admin_import_uid');
  await ctx.reply(
    `📥 *Session Import*\n` +
    `━━━━━━━━━━━━━━━━━━━━━━\n` +
    `Sessiyani qaysi userga import qilish kerak?\n\n` +
    `User ID kiriting:\n` +
    `Misol: \`123456789\`\n` +
    `━━━━━━━━━━━━━━━━━━━━━━\n` +
    `Keyin o'sha user sessiyalari ko'rsatiladi.`,
    { parse_mode: 'Markdown', ...adminBack() }
  );
}

// ── DELETE SESSION MENU (ADMIN) ────────────────────────────────
async function handleAdminDeleteSessionMenu(ctx) {
  if (!guard(ctx)) return;
  await ctx.answerCbQuery();
  const sessions = Sessions.findAll();
  if (!sessions.length) {
    return ctx.reply('❌ Hech qanday sessiya topilmadi.', { ...adminBack() });
  }
  const buttons = sessions.slice(0, 15).map(s => [
    Markup.button.callback(
      `🗑 ${s.phoneNumber} (${s.userId})`,
      `admin_del_sess_${s.id}`
    ),
  ]);
  buttons.push([Markup.button.callback('🔙 Admin panel', 'admin_panel')]);
  await ctx.reply(
    `🗑 *Sessiya o'chirish*\n━━━━━━━━━━━━━━━━━━━━━━\nO'chirmoqchi bo'lgan sessiyani tanlang:`,
    { parse_mode: 'Markdown', ...Markup.inlineKeyboard(buttons) }
  );
}

// ── FORCE JOIN SYSTEM ──────────────────────────────────────────
async function showAdminForceJoin(ctx) {
  if (!guard(ctx)) return;
  await ctx.answerCbQuery();
  const channels = ForceJoin.findAll();
  const text =
    `📡 *Majburiy Kanallar*\n` +
    `━━━━━━━━━━━━━━━━━━━━━━\n` +
    `Jami: ${channels.length} ta kanal\n\n` +
    (channels.length
      ? channels.map((ch, i) =>
          `${i + 1}. 📢 ${ch.title}\n   👥 Qo'shilganlar: ${ch.joinCount}\n   🆔 \`${ch.channelId}\``
        ).join('\n\n')
      : '❌ Hech qanday majburiy kanal yo\'q\n\n➕ Kanal qo\'shish uchun quyidagi tugmani bosing.') +
    `\n━━━━━━━━━━━━━━━━━━━━━━`;
  try {
    await ctx.editMessageText(text, { parse_mode: 'Markdown', ...forceJoinMenu(channels) });
  } catch {
    await ctx.reply(text, { parse_mode: 'Markdown', ...forceJoinMenu(channels) });
  }
}

async function handleForceJoinAdd(ctx) {
  if (!guard(ctx)) return;
  await ctx.answerCbQuery();
  Users.setState(ctx.from.id, 'admin_forcejoin_add');
  await ctx.reply(
    `📡 *Majburiy Kanal Qo'shish*\n` +
    `━━━━━━━━━━━━━━━━━━━━━━\n` +
    `Kanal ID yoki username kiriting:\n\n` +
    `Misol:\n` +
    `\`@mychannel\`\n` +
    `\`-1001234567890\`\n\n` +
    `⚠️ Bot kanalga admin bo'lishi kerak!`,
    { parse_mode: 'Markdown', ...adminBack() }
  );
}

async function handleForceJoinInfo(ctx, channelId) {
  if (!guard(ctx)) return;
  await ctx.answerCbQuery();
  const channel = ForceJoin.findByChannelId(channelId);
  if (!channel) return ctx.reply('❌ Kanal topilmadi.');
  const text =
    `📢 *Kanal Ma'lumoti*\n` +
    `━━━━━━━━━━━━━━━━━━━━━━\n` +
    `📛 Nomi: ${channel.title}\n` +
    `🆔 ID: \`${channel.channelId}\`\n` +
    `🔗 Username: ${channel.username ? `@${channel.username}` : 'Yo\'q'}\n` +
    `👥 Qo'shilganlar: *${channel.joinCount}*\n` +
    `📅 Qo'shilgan: ${formatDate(channel.addedAt)}\n` +
    `━━━━━━━━━━━━━━━━━━━━━━`;
  try {
    await ctx.editMessageText(text, { parse_mode: 'Markdown', ...forceJoinChannelMenu(channelId) });
  } catch {
    await ctx.reply(text, { parse_mode: 'Markdown', ...forceJoinChannelMenu(channelId) });
  }
}

async function handleForceJoinRemove(ctx, channelId) {
  if (!guard(ctx)) return;
  await ctx.answerCbQuery();
  const channel = ForceJoin.findByChannelId(channelId);
  if (!channel) return ctx.reply('❌ Kanal topilmadi.');
  ForceJoin.remove(channelId);
  await ctx.reply(`✅ "${channel.title}" majburiy kanaldan olib tashlandi.`);
  return showAdminForceJoin(ctx);
}

module.exports = {
  showAdminPanel, showAdminStats, showAdminUsers,
  handleAdminBan, handleAdminUnban, handleAdminBroadcast, sendBroadcast,
  showAdminLogs, showAdminErrors, showAdminSessions,
  handleAdminExportSessions,
  showAdminAutoMsgs, showAdminOnlineUsers, showAdminTypingUsers,
  showAdminAdmins, showAdminDatabase,
  handleAdminInspectUser, inspectUser,
  handleAdminImportSession, handleAdminDeleteSessionMenu,
  showAdminForceJoin, handleForceJoinAdd, handleForceJoinInfo, handleForceJoinRemove,
};
