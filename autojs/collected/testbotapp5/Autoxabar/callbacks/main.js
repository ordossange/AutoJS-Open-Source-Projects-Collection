const { mainMenu, controlPanel, intervalMenu, backButton, confirmMenu, blackoutMenu, rotationMenu, rotationAddMenu } = require('../keyboards/main');
const AutoMessage = require('../models/AutoMessage');
const Sessions = require('../models/Sessions');
const Statistics = require('../models/Statistics');
const Groups = require('../models/Groups');
const Users = require('../models/Users');
const gramService = require('../services/gramService');
const autoMessageService = require('../services/autoMessageService');
const onlineService = require('../services/onlineService');
const { formatDate, formatDuration, getRunningTime } = require('../utils/helpers');
const { Markup } = require('telegraf');
const logger = require('../utils/logger');

const btn = (text, callback_data, style) =>
  style ? { text, callback_data, style } : { text, callback_data };

async function showMain(ctx) {
  const userId = ctx.from.id;
  const name = ctx.from.first_name || 'Foydalanuvchi';
  const session = Sessions.findActive(userId);
  const autoMsg = AutoMessage.findByUserId(userId);

  const text =
    `⬡ *AUTO HABAR BOT*\n` +
    `━━━━━━━━━━━━━━━━━━━━━━\n` +
    `Salom, *${name}*! 👋\n\n` +
    `📱 Akkaunt: ${session?.isConnected ? `🟢 Ulangan (${session.phoneNumber})` : '🔴 Ulanmagan'}\n` +
    `🤖 Bot: ${autoMsg?.isRunning ? '🟢 Ishlayapti' : '⏹ To\'xtatilgan'}\n` +
    `👥 Guruhlar: ${Groups.countSelected(userId)} ta tanlangan\n\n` +
    `━━━━━━━━━━━━━━━━━━━━━━`;
  try {
    await ctx.editMessageText(text, { parse_mode: 'Markdown', ...mainMenu(ctx.isAdmin) });
  } catch {
    await ctx.reply(text, { parse_mode: 'Markdown', ...mainMenu(ctx.isAdmin) });
  }
}

async function showControlPanel(ctx) {
  const userId = ctx.from.id;
  const autoMsg = AutoMessage.upsert(userId);
  const session = Sessions.findActive(userId);
  const { formatDuration } = require('../utils/helpers');

  const typeMap = {
    text: '📝 Matn', photo: '🖼 Rasm', video: '🎥 Video',
    forward: '↩️ Forward', sticker: '🎭 Sticker', voice: '🎙 Voice',
    gif: '🎞 GIF', channel_post: '📢 Kanal Post',
  };

  const hasMsg = !!(autoMsg.messageText || autoMsg.messageMedia || autoMsg.forwardMessageId);
  const selectedCount = Groups.countSelected(userId);
  const rotCount = autoMsg.rotationMessages?.length || 0;

  const text =
    `🚀 *Boshqaruv Paneli*\n` +
    `━━━━━━━━━━━━━━━━━━━━━━\n` +
    `📱 Akkaunt: ${session?.isConnected ? '🟢 Ulangan' : '🔴 Ulanmagan'}\n` +
    `📊 Holat: ${autoMsg.isRunning ? '🟢 Ishlaydi' : '🔴 Tinch'}\n` +
    `📝 Xabar: ${rotCount > 0 ? `🔄 Rotatsiya (${rotCount} ta)` : (hasMsg ? typeMap[autoMsg.messageType] || '📝 Matn' : '❌ Sozlanmagan')}\n` +
    `👥 Guruhlar: ${selectedCount} ta\n` +
    `⏱ Interval: ${formatDuration(autoMsg.customInterval || autoMsg.interval || 60)}\n` +
    `⏰ Avto-o'chish: ${autoMsg.autoStopAt ? formatDate(autoMsg.autoStopAt) : 'Cheksiz'}\n` +
    `🌙 Taqiqlangan soatlar: ${autoMsg.blackoutEnabled ? `✅ ${autoMsg.blackoutStart}:00-${autoMsg.blackoutEnd}:00` : '❌'}\n` +
    `💬 Mention: ${autoMsg.mentionAll ? '✅' : '❌'}\n` +
    `🌐 24/7 Online: ${session?.onlineMode ? '✅' : '❌'}\n` +
    `⌨️ Typing: ${session?.typingMode ? '✅' : '❌'}\n` +
    `👻 Ghost Mode: ${session?.ghostMode ? '✅' : '❌'}\n` +
    (autoMsg.isRunning ? `⏳ Ishlayotgan: ${getRunningTime(autoMsg.startedAt)}\n` : '') +
    `━━━━━━━━━━━━━━━━━━━━━━`;

  try {
    await ctx.editMessageText(text, { parse_mode: 'Markdown', ...controlPanel(autoMsg, session) });
  } catch {
    await ctx.reply(text, { parse_mode: 'Markdown', ...controlPanel(autoMsg, session) });
  }
}

async function handleStartAuto(ctx) {
  const userId = ctx.from.id;
  await ctx.answerCbQuery('⏳ Tekshirilmoqda...');

  const autoMsg = AutoMessage.findByUserId(userId);
  const session = Sessions.findActive(userId);
  const selectedCount = Groups.countSelected(userId);

  if (!session) {
    return ctx.reply('❌ Avval akkaunt ulang.\n"➕ Akkaunt ulash" tugmasini bosing.');
  }
  if (!session.isConnected) {
    await ctx.reply('⏳ Akkaunt ulanmoqda...');
    try {
      await gramService.connectSession(userId, session.id);
    } catch (err) {
      return ctx.reply(`❌ Akkaunt ulanmadi: ${err.message}`);
    }
  }

  const hasMsg = !!(autoMsg?.messageText || autoMsg?.messageMedia || autoMsg?.forwardMessageId);
  const hasRotation = (autoMsg?.rotationMessages?.length || 0) > 0;

  if (!hasMsg && !hasRotation) {
    return ctx.reply('❌ Avval xabar sozlang yoki rotatsiya xabarlari qo\'shing.');
  }
  if (selectedCount === 0) {
    return ctx.reply('❌ Avval guruhlarni tanlang.\n"👥 Guruhlar" tugmasini bosing.');
  }

  const started = await autoMessageService.startAutoMessage(userId);
  if (started) {
    await ctx.reply('✅ AutoHabar muvaffaqiyatli ishga tushdi! 🚀');
  } else {
    await ctx.reply('❌ Ishga tushirishda xato. Akkaunt ulangan va guruhlar tanlangan bo\'lishi kerak.');
  }
  return showControlPanel(ctx);
}

async function handleStopAuto(ctx) {
  const userId = ctx.from.id;
  await autoMessageService.stopAutoMessage(userId);
  await ctx.answerCbQuery('⏹ To\'xtatildi');
  await ctx.reply('⏹ AutoHabar to\'xtatildi.');
  return showControlPanel(ctx);
}

async function handleStats(ctx) {
  const userId = ctx.from.id;
  const stat = Statistics.upsert(userId);
  const autoMsg = AutoMessage.findByUserId(userId);

  const today = new Date().toDateString();
  const sentToday = stat.lastReset === today ? (stat.sentToday || 0) : 0;
  const total = (stat.sentTotal || 0) + (stat.failedTotal || 0);
  const rate = total > 0 ? Math.round((stat.sentTotal / total) * 100) : 0;

  const text =
    `📊 *Statistika*\n` +
    `━━━━━━━━━━━━━━━━━━━━━━\n` +
    `📅 Bugun yuborildi: *${sentToday}*\n` +
    `📈 Jami yuborildi: *${stat.sentTotal || 0}*\n` +
    `❌ Muvaffaqiyatsiz: *${stat.failedTotal || 0}*\n` +
    `✅ Muvaffaqiyat: *${rate}%*\n` +
    `👥 Tanlangan guruhlar: *${Groups.countSelected(userId)}*\n` +
    `⏳ Ishlayotgan vaqt: *${getRunningTime(autoMsg?.startedAt)}*\n` +
    `━━━━━━━━━━━━━━━━━━━━━━`;

  try {
    await ctx.editMessageText(text, { parse_mode: 'Markdown', ...backButton('control_panel') });
  } catch {
    await ctx.reply(text, { parse_mode: 'Markdown', ...backButton('control_panel') });
  }
}

// ── MY ACCOUNT (users see their connected account, no session terminology) ──
async function handleMyAccount(ctx) {
  const userId = ctx.from.id;
  await ctx.answerCbQuery();
  const sessions = Sessions.findByUserId(userId);
  const active = sessions.find(s => s.isActive);

  let text = `📱 *Mening Akkauntim*\n━━━━━━━━━━━━━━━━━━━━━━\n`;

  if (!active) {
    text += `Hali akkaunt ulanmagan.\n\n➕ Akkaunt ulash uchun quydagi tugmani bosing.`;
  } else {
    text +=
      `📞 Telefon: \`${active.phoneNumber}\`\n` +
      `🔗 Holat: ${active.isConnected ? '🟢 Ulangan' : '🔴 Ulanmagan'}\n` +
      `🌐 Online mode: ${active.onlineMode ? '✅ Yoniq' : '❌ O\'chiq'}\n` +
      `⌨️ Typing mode: ${active.typingMode ? '✅ Yoniq' : '❌ O\'chiq'}\n` +
      `━━━━━━━━━━━━━━━━━━━━━━`;
  }

  const buttons = [];
  if (active) {
    buttons.push([
      btn(
        active.isConnected ? '🔓 Uzish' : '🔌 Ulash',
        active.isConnected ? `disconnect_session_${active.id}` : `connect_session_${active.id}`,
        active.isConnected ? 'danger' : 'success'
      ),
      btn('🗑 O\'chirish', `delete_session_${active.id}`, 'danger'),
    ]);
  }
  buttons.push([btn('➕ Yangi akkaunt ulash', 'add_profile', 'success')]);
  buttons.push([btn('🔙 Orqaga', 'main_menu')]);

  try {
    await ctx.editMessageText(text, { parse_mode: 'Markdown', ...Markup.inlineKeyboard(buttons) });
  } catch {
    await ctx.reply(text, { parse_mode: 'Markdown', ...Markup.inlineKeyboard(buttons) });
  }
}

async function handleAddProfile(ctx) {
  const userId = ctx.from.id;
  const config = require('../config');
  const count = Sessions.countByUser(userId);
  if (count >= (config.maxSessions || 5)) {
    return ctx.answerCbQuery(`❌ Maksimal ${config.maxSessions || 5} ta akkaunt`);
  }
  await ctx.answerCbQuery();
  Users.setState(userId, 'await_phone');
  await ctx.reply(
    `📱 *Akkaunt ulash*\n` +
    `━━━━━━━━━━━━━━━━━━━━━━\n` +
    `Telegram raqamingizni kiriting:\n\n` +
    `Misol: \`+998901234567\``,
    { parse_mode: 'Markdown', ...backButton('main_menu') }
  );
}

async function handleToggleOnline(ctx) {
  const userId = ctx.from.id;
  const session = Sessions.findActive(userId);
  if (!session) return ctx.answerCbQuery('❌ Akkaunt topilmadi. Avval akkaunt ulang.');

  if (session.onlineMode) {
    await onlineService.stopOnlineMode(session.id);
    await ctx.answerCbQuery('🔴 24/7 Online o\'chirildi');
  } else {
    await ctx.answerCbQuery('🟢 24/7 Online yoqilmoqda...');
    try {
      await onlineService.startOnlineMode(session.id);
    } catch (err) {
      return ctx.reply(`❌ Online mode: ${err.message}`);
    }
  }
  return showControlPanel(ctx);
}

async function handleToggleTyping(ctx) {
  const userId = ctx.from.id;
  const session = Sessions.findActive(userId);
  if (!session) return ctx.answerCbQuery('❌ Akkaunt topilmadi. Avval akkaunt ulang.');

  if (session.typingMode) {
    onlineService.stopTypingMode(session.id);
    await ctx.answerCbQuery('⌨️ Typing mode o\'chirildi');
  } else {
    await ctx.answerCbQuery('⌨️ Typing mode yoqilmoqda...');
    try {
      await onlineService.startTypingMode(session.id);
    } catch (err) {
      return ctx.reply(`❌ Typing mode: ${err.message}`);
    }
  }
  return showControlPanel(ctx);
}

// ── GHOST MODE ────────────────────────────────────────────────
async function handleGhostMenu(ctx) {
  const userId = ctx.from.id;
  await ctx.answerCbQuery();
  const session = Sessions.findActive(userId);
  const text =
    `👻 *Ghost Mode*\n` +
    `━━━━━━━━━━━━━━━━━━━━━━\n` +
    `Yoqilganda quyidagilar butunlay berkitiladi:\n\n` +
    `• 🕐 Oxirgi ko'rilgan (last seen) vaqti\n` +
    `• 🟢 Onlayn turganligingiz\n` +
    `• ✔✔ Xabar o'qilganlik belgisi (ko'k tick)\n\n` +
    `Holat: ${session?.ghostMode ? '✅ Yoniq' : '❌ O\'chiq'}\n` +
    `━━━━━━━━━━━━━━━━━━━━━━`;
  try {
    await ctx.editMessageText(text, {
      parse_mode: 'Markdown',
      reply_markup: {
        inline_keyboard: [
          [{
            text: session?.ghostMode ? '❌ O\'chirish' : '✅ Yoqish',
            callback_data: 'toggle_ghost',
            style: session?.ghostMode ? 'danger' : 'success',
          }],
          [{ text: '🔙 Orqaga', callback_data: 'control_panel' }],
        ],
      },
    });
  } catch {
    await ctx.reply(text, {
      parse_mode: 'Markdown',
      reply_markup: {
        inline_keyboard: [
          [{
            text: session?.ghostMode ? '❌ O\'chirish' : '✅ Yoqish',
            callback_data: 'toggle_ghost',
            style: session?.ghostMode ? 'danger' : 'success',
          }],
          [{ text: '🔙 Orqaga', callback_data: 'control_panel' }],
        ],
      },
    });
  }
}

async function handleToggleGhost(ctx) {
  const userId = ctx.from.id;
  const session = Sessions.findActive(userId);
  if (!session) return ctx.answerCbQuery('❌ Akkaunt topilmadi. Avval akkaunt ulang.');

  if (session.ghostMode) {
    await onlineService.stopGhostMode(session.id);
    await ctx.answerCbQuery('👻 Ghost mode o\'chirildi');
  } else {
    await ctx.answerCbQuery('👻 Ghost mode yoqilmoqda...');
    try {
      await onlineService.startGhostMode(session.id);
    } catch (err) {
      return ctx.reply(`❌ Ghost mode: ${err.message}`);
    }
  }
  return handleGhostMenu(ctx);
}

async function handleToggleMention(ctx) {
  const userId = ctx.from.id;
  const autoMsg = AutoMessage.findByUserId(userId);
  const newVal = !autoMsg?.mentionAll;
  AutoMessage.update(userId, { mentionAll: newVal });
  await ctx.answerCbQuery(`💬 Mention: ${newVal ? 'Yoqildi ✅' : 'O\'chirildi ❌'}`);
  return showControlPanel(ctx);
}

async function handleToggleRandomDelay(ctx) {
  const userId = ctx.from.id;
  const autoMsg = AutoMessage.findByUserId(userId);
  const newVal = !autoMsg?.randomDelay;
  AutoMessage.update(userId, { randomDelay: newVal });
  await ctx.answerCbQuery(`🎲 Random delay: ${newVal ? 'Yoqildi ✅' : 'O\'chirildi ❌'}`);
  return showControlPanel(ctx);
}

async function handleAutoStop(ctx) {
  const userId = ctx.from.id;
  await ctx.answerCbQuery();
  Users.setState(userId, 'await_autostop');
  await ctx.reply(
    `⏰ *Avto-o'chish*\n` +
    `━━━━━━━━━━━━━━━━━━━━━━\n` +
    `Necha soatdan keyin to'xtatsin?\n\n` +
    `Misol: \`3\` (3 soat)\n` +
    `\`0\` = Cheksiz`,
    { parse_mode: 'Markdown', ...backButton('control_panel') }
  );
}

async function handleIntervalMenu(ctx) {
  await ctx.answerCbQuery();
  const text = `⏱ *Interval tanlang*\n━━━━━━━━━━━━━━━━━━━━━━\nHar qancha vaqtda xabar yuborilsin?`;
  try {
    await ctx.editMessageText(text, { parse_mode: 'Markdown', ...intervalMenu() });
  } catch {
    await ctx.reply(text, { parse_mode: 'Markdown', ...intervalMenu() });
  }
}

async function handleSetInterval(ctx, seconds) {
  const userId = ctx.from.id;
  AutoMessage.update(userId, { interval: seconds, customInterval: null });
  await ctx.answerCbQuery(`✅ Interval: ${formatDuration(seconds)}`);
  return showControlPanel(ctx);
}

async function handleCustomInterval(ctx) {
  const userId = ctx.from.id;
  await ctx.answerCbQuery();
  Users.setState(userId, 'await_custom_interval');
  await ctx.reply(
    `⏱ *Custom Interval*\n` +
    `━━━━━━━━━━━━━━━━━━━━━━\n` +
    `Soniyalarda kiriting (minimum 10):\n\n` +
    `\`120\` = 2 daqiqa\n\`3600\` = 1 soat`,
    { parse_mode: 'Markdown', ...backButton('control_panel') }
  );
}

async function handleConnectSession(ctx, sessionId) {
  await ctx.answerCbQuery('⏳ Ulanmoqda...');
  try {
    await gramService.connectSession(ctx.from.id, sessionId);
    await ctx.reply('✅ Akkaunt muvaffaqiyatli ulandi!');
  } catch (err) {
    await ctx.reply(`❌ Ulanmadi: ${err.message}`);
  }
  return handleMyAccount(ctx);
}

async function handleDisconnectSession(ctx, sessionId) {
  await gramService.disconnectSession(sessionId);
  await ctx.answerCbQuery('🔌 Uzildi');
  return handleMyAccount(ctx);
}

async function handleDeleteSession(ctx, sessionId) {
  await ctx.answerCbQuery();
  try {
    await ctx.editMessageText(
      `⚠️ *Diqqat!*\n\nAkkauntni o'chirishni tasdiqlaysizmi?\nO'chirilgan akkaunt qaytarilmaydi.`,
      { parse_mode: 'Markdown', ...confirmMenu(`confirm_del_session_${sessionId}`, 'my_account') }
    );
  } catch {
    await ctx.reply(
      `⚠️ Akkauntni o'chirishni tasdiqlaysizmi?`,
      { parse_mode: 'Markdown', ...confirmMenu(`confirm_del_session_${sessionId}`, 'my_account') }
    );
  }
}

async function handleConfirmDeleteSession(ctx, sessionId) {
  await gramService.disconnectSession(sessionId);
  Sessions.delete(sessionId);
  await ctx.answerCbQuery('🗑 O\'chirildi');
  await ctx.reply('✅ Akkaunt o\'chirildi.');
  return handleMyAccount(ctx);
}

// ── BLACKOUT HOURS ────────────────────────────────────────────
async function handleBlackoutMenu(ctx) {
  const userId = ctx.from.id;
  await ctx.answerCbQuery();
  const autoMsg = AutoMessage.upsert(userId);
  const text =
    `🌙 *Taqiqlangan Soatlar*\n` +
    `━━━━━━━━━━━━━━━━━━━━━━\n` +
    `Bot belgilangan soatlarda xabar yubormaydi.\n\n` +
    `Joriy holat: ${autoMsg.blackoutEnabled ? `✅ Yoniq\n🕐 ${autoMsg.blackoutStart}:00 - ${autoMsg.blackoutEnd}:00` : '❌ O\'chiq'}\n` +
    `━━━━━━━━━━━━━━━━━━━━━━`;
  try {
    await ctx.editMessageText(text, { parse_mode: 'Markdown', ...blackoutMenu(autoMsg) });
  } catch {
    await ctx.reply(text, { parse_mode: 'Markdown', ...blackoutMenu(autoMsg) });
  }
}

async function handleToggleBlackout(ctx) {
  const userId = ctx.from.id;
  const autoMsg = AutoMessage.findByUserId(userId);
  const newVal = !autoMsg?.blackoutEnabled;
  AutoMessage.update(userId, { blackoutEnabled: newVal });
  await ctx.answerCbQuery(`🌙 Taqiqlangan soatlar: ${newVal ? 'Yoqildi ✅' : 'O\'chirildi ❌'}`);
  return handleBlackoutMenu(ctx);
}

async function handleSetBlackoutStart(ctx) {
  const userId = ctx.from.id;
  await ctx.answerCbQuery();
  Users.setState(userId, 'await_blackout_start');
  await ctx.reply('🕐 Boshlanish soatini kiriting (0-23):\nMisol: `23` (23:00)', { parse_mode: 'Markdown' });
}

async function handleSetBlackoutEnd(ctx) {
  const userId = ctx.from.id;
  await ctx.answerCbQuery();
  Users.setState(userId, 'await_blackout_end');
  await ctx.reply('🕑 Tugash soatini kiriting (0-23):\nMisol: `8` (08:00)', { parse_mode: 'Markdown' });
}

// ── MESSAGE ROTATION ─────────────────────────────────────────
async function handleRotationMenu(ctx) {
  const userId = ctx.from.id;
  await ctx.answerCbQuery();
  const autoMsg = AutoMessage.upsert(userId);
  const rotations = autoMsg.rotationMessages || [];

  const text =
    `🔄 *Xabar Rotatsiyasi*\n` +
    `━━━━━━━━━━━━━━━━━━━━━━\n` +
    `Bir nechta xabar qo'shing — bot ularni navbat bilan yuboradi.\n\n` +
    `Xabarlar soni: *${rotations.length}* ta\n` +
    `Holat: ${rotations.length > 0 ? '✅ Faol' : '❌ Xabar yo\'q'}\n` +
    (rotations.length > 0
      ? `\n*Xabarlar:*\n` + rotations.slice(0, 5).map((r, i) => {
          const preview = r.type === 'forward'
            ? '(forward)'
            : (r.text ? r.text.substring(0, 30) + '...' : '(media)');
          return `${i + 1}. [${r.type}] ${preview}`;
        }).join('\n')
      : '') +
    `\n━━━━━━━━━━━━━━━━━━━━━━`;

  try {
    await ctx.editMessageText(text, { parse_mode: 'Markdown', ...rotationMenu(rotations) });
  } catch {
    await ctx.reply(text, { parse_mode: 'Markdown', ...rotationMenu(rotations) });
  }
}

async function handleRotationAdd(ctx) {
  const userId = ctx.from.id;
  await ctx.answerCbQuery();
  await ctx.reply(
    `➕ *Rotatsiya xabari qo'shish*\n` +
    `━━━━━━━━━━━━━━━━━━━━━━\n` +
    `Xabar turini tanlang:\n` +
    `📝 Matn — oddiy yozing\n` +
    `🖼 Media — rasm/video yuboring\n` +
    `↩️ Forward — istalgan xabarni forward qiling`,
    { parse_mode: 'Markdown', ...rotationAddMenu() }
  );
}

async function handleRotationAddText(ctx) {
  const userId = ctx.from.id;
  await ctx.answerCbQuery();
  Users.setState(userId, 'rotation_add_text');
  await ctx.reply('📝 Matn xabarni yuboring:', { ...backButton('rotation_menu') });
}

async function handleRotationAddMedia(ctx) {
  const userId = ctx.from.id;
  await ctx.answerCbQuery();
  Users.setState(userId, 'rotation_add_media');
  await ctx.reply('🖼 Rasm, video yoki GIF yuboring:', { ...backButton('rotation_menu') });
}

async function handleRotationAddForward(ctx) {
  const userId = ctx.from.id;
  await ctx.answerCbQuery();
  Users.setState(userId, 'rotation_add_forward');
  await ctx.reply(
    `↩️ *Forward xabar qo'shish*\n` +
    `━━━━━━━━━━━━━━━━━━━━━━\n` +
    `Istalgan xabarni shu botga *forward* qilib yuboring.\n` +
    `(Kanal, guruh yoki shaxsiy xabardan)`,
    { parse_mode: 'Markdown', ...backButton('rotation_menu') }
  );
}

async function handleRotationClear(ctx) {
  const userId = ctx.from.id;
  await ctx.answerCbQuery();
  AutoMessage.clearRotation(userId);
  await ctx.reply('✅ Barcha rotatsiya xabarlari o\'chirildi.');
  return handleRotationMenu(ctx);
}

// ── PROFILE MENU (legacy, redirects to my_account) ────────────
async function handleProfileMenu(ctx) {
  return handleMyAccount(ctx);
}

// ── EXPORT SESSION (REMOVED FROM USER UI - admin only) ────────
async function handleExportSession(ctx, sessionId) {
  if (!ctx.isAdmin) return ctx.answerCbQuery('❌ Ruxsat yo\'q');
  const session = Sessions.findById(sessionId);
  if (!session) return ctx.answerCbQuery('❌ Topilmadi');
  await ctx.answerCbQuery();
  await ctx.reply(
    `📤 *Sessiya*\n` +
    `━━━━━━━━━━━━━━━━━━━━━━\n` +
    `Telefon: \`${session.phoneNumber}\`\n` +
    `Session:\n\`${session.sessionString}\``,
    { parse_mode: 'Markdown' }
  );
}

module.exports = {
  showMain, showControlPanel, handleStartAuto, handleStopAuto, handleStats,
  handleProfileMenu, handleMyAccount, handleAddProfile,
  handleToggleOnline, handleToggleTyping, handleToggleMention, handleToggleRandomDelay,
  handleGhostMenu, handleToggleGhost,
  handleAutoStop, handleIntervalMenu, handleSetInterval, handleCustomInterval,
  handleConnectSession, handleDisconnectSession, handleDeleteSession, handleConfirmDeleteSession,
  handleExportSession,
  handleBlackoutMenu, handleToggleBlackout, handleSetBlackoutStart, handleSetBlackoutEnd,
  handleRotationMenu, handleRotationAdd, handleRotationAddText, handleRotationAddMedia, handleRotationAddForward, handleRotationClear,
};
