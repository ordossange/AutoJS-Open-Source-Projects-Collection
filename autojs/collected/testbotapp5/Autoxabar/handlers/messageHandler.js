const Users = require('../models/Users');
const Sessions = require('../models/Sessions');
const AutoMessage = require('../models/AutoMessage');
const gramService = require('../services/gramService');
const { handleSaveMessage } = require('../callbacks/message');
const { showControlPanel } = require('../callbacks/main');
const { showSearchResults } = require('../callbacks/groups');
const { sendBroadcast, inspectUser } = require('../callbacks/admin');
const { backButton } = require('../keyboards/main');
const { adminBack } = require('../keyboards/admin');
const { parsePhoneNumber } = require('../utils/helpers');
const logger = require('../utils/logger');

const pendingLogins = new Map();

async function handleTextMessage(ctx, bot) {
  const userId = ctx.from.id;
  const user = Users.findById(userId);
  const state = user?.state;
  const text = ctx.message?.text;
  if (!state || !text) return;

  // ── PROFILE LOGIN ────────────────────────────────────────────
  if (state === 'await_phone') {
    const phone = parsePhoneNumber(text);
    if (!phone.startsWith('+') || phone.replace(/\D/g, '').length < 10) {
      return ctx.reply(
        `❌ *Noto'g'ri format!*\n\nMisol: \`+998901234567\``,
        { parse_mode: 'Markdown' }
      );
    }
    const loadingMsg = await ctx.reply('⏳ Kod yuborilmoqda...');
    try {
      const { client, phoneCodeHash } = await gramService.loginWithPhone(phone);
      pendingLogins.set(String(userId), { client, phoneCodeHash, phone });
      Users.setState(userId, 'await_code', { phone });
      try { await ctx.deleteMessage(loadingMsg.message_id); } catch {}
      await ctx.reply(
        `✅ *Telegram kodi yuborildi!*\n` +
        `━━━━━━━━━━━━━━━━━━━━━━\n` +
        `📲 Telegram'ga 5 xonali kod yuborildi.\n\n` +
        `⚠️ Nuqtalar bilan ko'rsatilishi mumkin:\n` +
        `\`12.345\` yoki \`123.45\` → \`12345\`\n\n` +
        `Kodni yuboring:`,
        { parse_mode: 'Markdown' }
      );
    } catch (err) {
      try { await ctx.deleteMessage(loadingMsg.message_id); } catch {}
      Users.clearState(userId);
      await ctx.reply(`❌ Xato: ${err.message}`);
    }
    return;
  }

  if (state === 'await_code') {
    const pending = pendingLogins.get(String(userId));
    if (!pending) {
      Users.clearState(userId);
      return ctx.reply('❌ Login sessiyasi topilmadi. /start bosing.');
    }
    const rawCode = text.trim().replace(/\./g, '').replace(/\s/g, '');
    if (!/^\d{5}$/.test(rawCode)) {
      return ctx.reply(`❌ 5 xonali kod kiriting. Misol: \`12345\``, { parse_mode: 'Markdown' });
    }
    const loadingMsg = await ctx.reply('⏳ Tekshirilmoqda...');
    try {
      const sessionString = await gramService.confirmCode(
        pending.client, pending.phone, pending.phoneCodeHash, rawCode
      );
      const session = Sessions.create(userId, pending.phone, sessionString);
      await gramService.connectSession(userId, session.id);
      pendingLogins.delete(String(userId));
      Users.clearState(userId);
      try { await ctx.deleteMessage(loadingMsg.message_id); } catch {}
      await ctx.reply(
        `✅ *Akkaunt muvaffaqiyatli ulandi!*\n📱 ${pending.phone}`,
        { parse_mode: 'Markdown', ...backButton('main_menu') }
      );
    } catch (err) {
      try { await ctx.deleteMessage(loadingMsg.message_id); } catch {}
      if (err.message?.includes('SESSION_PASSWORD_NEEDED') || err.message?.includes('2FA')) {
        pending.lastCode = rawCode;
        pendingLogins.set(String(userId), pending);
        Users.setState(userId, 'await_2fa');
        return ctx.reply(
          `🔐 *2FA Parol kerak*\n━━━━━━━━━━━━━━━━━━━━━━\nIkki bosqichli autentifikatsiya parolingizni kiriting:`,
          { parse_mode: 'Markdown' }
        );
      }
      await ctx.reply(`❌ Kod xato: ${err.message}`);
    }
    return;
  }

  if (state === 'await_2fa') {
    const pending = pendingLogins.get(String(userId));
    if (!pending) { Users.clearState(userId); return; }
    const loadingMsg = await ctx.reply('⏳ Parol tekshirilmoqda...');
    try {
      const sessionString = await gramService.confirmCode(
        pending.client, pending.phone, pending.phoneCodeHash, pending.lastCode, text.trim()
      );
      const session = Sessions.create(userId, pending.phone, sessionString);
      await gramService.connectSession(userId, session.id);
      pendingLogins.delete(String(userId));
      Users.clearState(userId);
      try { await ctx.deleteMessage(loadingMsg.message_id); } catch {}
      await ctx.reply(`✅ *Akkaunt ulandi!* 📱 ${pending.phone}`, { parse_mode: 'Markdown', ...backButton('main_menu') });
    } catch (err) {
      try { await ctx.deleteMessage(loadingMsg.message_id); } catch {}
      Users.clearState(userId);
      pendingLogins.delete(String(userId));
      await ctx.reply(`❌ 2FA parol xato: ${err.message}`);
    }
    return;
  }

  // ── CONTROL SETTINGS ────────────────────────────────────────
  if (state === 'await_autostop') {
    const hours = parseInt(text);
    if (isNaN(hours) || hours < 0) return ctx.reply('❌ Raqam kiriting (0 = cheksiz)');
    if (hours === 0) {
      AutoMessage.update(userId, { autoStop: null, autoStopAt: null });
    } else {
      AutoMessage.update(userId, {
        autoStop: hours,
        autoStopAt: new Date(Date.now() + hours * 3600000).toISOString(),
      });
    }
    Users.clearState(userId);
    await ctx.reply(hours === 0 ? '✅ Cheksiz qilib o\'rnatildi.' : `✅ ${hours} soatdan keyin to'xtatiladi.`);
    return showControlPanel(ctx);
  }

  if (state === 'await_custom_interval') {
    const seconds = parseInt(text);
    if (isNaN(seconds) || seconds < 10) return ctx.reply('❌ Minimum 10 soniya kiriting.');
    AutoMessage.update(userId, { customInterval: seconds });
    Users.clearState(userId);
    const { formatDuration } = require('../utils/helpers');
    await ctx.reply(`✅ Interval: ${formatDuration(seconds)} qilib o'rnatildi.`);
    return showControlPanel(ctx);
  }

  // ── BLACKOUT HOURS ────────────────────────────────────────────
  if (state === 'await_blackout_start') {
    const h = parseInt(text);
    if (isNaN(h) || h < 0 || h > 23) return ctx.reply('❌ 0-23 oralig\'ida son kiriting');
    AutoMessage.update(userId, { blackoutStart: h });
    Users.clearState(userId);
    await ctx.reply(`✅ Taqiqlangan soat boshi: ${h}:00`);
    return;
  }

  if (state === 'await_blackout_end') {
    const h = parseInt(text);
    if (isNaN(h) || h < 0 || h > 23) return ctx.reply('❌ 0-23 oralig\'ida son kiriting');
    AutoMessage.update(userId, { blackoutEnd: h });
    Users.clearState(userId);
    await ctx.reply(`✅ Taqiqlangan soat oxiri: ${h}:00`);
    return;
  }

  // ── GROUPS ────────────────────────────────────────────────────
  if (state === 'search_group') {
    Users.clearState(userId);
    return showSearchResults(ctx, text);
  }

  // ── MESSAGE TYPES ─────────────────────────────────────────────
  if (state?.startsWith('await_message_')) {
    const type = state.replace('await_message_', '');

    // FIX: Forward/channel_post turlarida forward field bor xabarni
    // handleMediaMessage orqali bot.on('message') handler ko'rib chiqadi.
    // Bu yerda faqat forward ma'lumotisiz oddiy matn kelsa xato ko'rsatamiz.
    if (type === 'forward' || type === 'channel_post') {
      const msg = ctx.message;
      const hasForward = msg?.forward_origin || msg?.forward_from_chat ||
                         msg?.forward_from || msg?.forward_sender_name;
      if (hasForward) {
        // Forward ma'lumoti bor — handleMediaMessage orqali ishlaydi
        return;
      }
      // Forward ma'lumotisiz oddiy matn keldi
      return ctx.reply(
        `❌ Iltimos, xabarni *forward* qilib yuboring.\n\n` +
        `Telegram da xabar ustiga bosib "Forward" tugmasini toping.`,
        { parse_mode: 'Markdown' }
      );
    }

    // Oddiy matn xabari — entities ham saqlaymiz (premium emoji uchun)
    const entities = ctx.message?.entities || [];
    await handleSaveMessage(ctx, type, {
      text,
      fileId: null,
      caption: null,
      fromId: null,
      messageId: null,
      entities,
    });
    return;
  }

  // ── ADMIN STATES ──────────────────────────────────────────────
  if (state === 'admin_ban' && ctx.isAdmin) {
    const targetId = text.trim();
    Users.ban(targetId);
    Users.clearState(userId);
    return ctx.reply(`🚫 User \`${targetId}\` banlandi.`, { parse_mode: 'Markdown' });
  }

  if (state === 'admin_unban' && ctx.isAdmin) {
    const targetId = text.trim();
    Users.unban(targetId);
    Users.clearState(userId);
    return ctx.reply(`✅ User \`${targetId}\` unbanlandi.`, { parse_mode: 'Markdown' });
  }

  if (state === 'admin_broadcast' && ctx.isAdmin) {
    Users.clearState(userId);
    return sendBroadcast(ctx, bot);
  }

  if (state === 'admin_inspect' && ctx.isAdmin) {
    Users.clearState(userId);
    return inspectUser(ctx, text.trim());
  }

  // ── ADMIN IMPORT SESSION ───────────────────────────────────────
  if (state === 'admin_import_uid' && ctx.isAdmin) {
    const targetUid = text.trim();
    const sessions = Sessions.findByUserId(targetUid);
    const targetUser = Users.findById(targetUid);

    let reply =
      `📥 *Session Import*\n` +
      `━━━━━━━━━━━━━━━━━━━━━━\n` +
      `👤 User: ${targetUser?.firstName || 'Topilmadi'} (\`${targetUid}\`)\n\n`;

    if (sessions.length > 0) {
      reply += `📂 Mavjud sessiyalar:\n`;
      sessions.forEach((s, i) => {
        reply += `${i + 1}. ${s.isConnected ? '🟢' : '🔴'} ${s.phoneNumber}\n`;
      });
      reply += `\n➕ Yangi sessiya qo'shish uchun:\n`;
    } else {
      reply += `❌ Sessiya topilmadi.\n\n➕ Yangi sessiya qo'shish:\n`;
    }

    reply += `\nSession string yuboring.\nFormat: \`telefon|session_string\`\nMisol:\n\`+998901234567|1BVtsOH8BwB...\``;

    Users.setState(userId, `admin_import_session_${targetUid}`);
    return ctx.reply(reply, { parse_mode: 'Markdown', ...adminBack() });
  }

  if (state?.startsWith('admin_import_session_') && ctx.isAdmin) {
    const targetUid = state.replace('admin_import_session_', '');
    const parts = text.trim().split('|');
    if (parts.length !== 2) {
      return ctx.reply('❌ Format xato.\n\nTo\'g\'ri format:\n`+998901234567|session_string`', { parse_mode: 'Markdown' });
    }
    const [phone, sessionStr] = parts.map(p => p.trim());

    try {
      const client = await gramService.createClient(sessionStr);
      await client.connect();
      const isAuth = await client.isUserAuthorized();
      if (!isAuth) {
        await client.disconnect();
        Users.clearState(userId);
        return ctx.reply('❌ Session string yaroqsiz (avtorizatsiya muvaffaqiyatsiz).');
      }
      const me = await client.getMe();
      const realPhone = me.phone ? `+${me.phone}` : phone;

      Sessions.create(targetUid, realPhone, sessionStr);
      gramService.activeClients.set(
        Sessions.findByUserId(targetUid).slice(-1)[0]?.id,
        client
      );
      Users.clearState(userId);
      await ctx.reply(
        `✅ *Sessiya import qilindi!*\n` +
        `━━━━━━━━━━━━━━━━━━━━━━\n` +
        `User: \`${targetUid}\`\n` +
        `Telefon: \`${realPhone}\`\n` +
        `Ismi: ${me.firstName || '-'}`,
        { parse_mode: 'Markdown' }
      );
    } catch (err) {
      Users.clearState(userId);
      logger.error('Import session error:', err.message);
      await ctx.reply(`❌ Xato: ${err.message}`);
    }
    return;
  }

  if (state === 'admin_add_admin' && ctx.isAdmin) {
    const targetId = text.trim();
    const Admin = require('../models/Admin');
    Admin.add(targetId, 'Admin');
    Users.clearState(userId);
    return ctx.reply(`✅ Admin qo'shildi: \`${targetId}\``, { parse_mode: 'Markdown' });
  }

  if (state === 'admin_remove_admin' && ctx.isAdmin) {
    const targetId = text.trim();
    const Admin = require('../models/Admin');
    const removed = Admin.remove(targetId);
    Users.clearState(userId);
    return ctx.reply(
      removed ? `✅ Admin o'chirildi: \`${targetId}\`` : `❌ Super admin o'chirib bo'lmaydi.`,
      { parse_mode: 'Markdown' }
    );
  }

  if (state === 'admin_forcejoin_add' && ctx.isAdmin) {
    Users.clearState(userId);
    const { getChannelInfo } = require('../services/forceJoinService');
    const ForceJoin = require('../models/ForceJoin');
    try {
      await ctx.reply('⏳ Kanal tekshirilmoqda...');
      const identifier = /^-?[0-9]+$/.test(text.trim()) ? parseInt(text.trim()) : text.trim();
      const info = await getChannelInfo(ctx.telegram, identifier);
      const existing = ForceJoin.findByChannelId(info.id);
      if (existing) {
        return ctx.reply('⚠️ Bu kanal allaqachon ro\'yxatda!');
      }
      ForceJoin.add(info.id, info.title, info.username, info.inviteLink);
      return ctx.reply(
        `✅ Majburiy kanal qo'shildi!\n📢 ${info.title}\n🆔 \`${info.id}\``,
        { parse_mode: 'Markdown' }
      );
    } catch (err) {
      return ctx.reply(`❌ Xato: ${err.message}\n\n💡 Bot kanalga admin bo'lishi kerak!`);
    }
  }

  // ── ROTATION FORWARD (matn forward qilinmasa xato ko'rsatish) ──
  if (state === 'rotation_add_forward') {
    const msg = ctx.message;
    const hasForward = msg?.forward_origin || msg?.forward_from_chat ||
                       msg?.forward_from || msg?.forward_sender_name;
    if (hasForward) return; // handleMediaMessage orqali ishlaydi
    return ctx.reply(
      `❌ Iltimos, xabarni *forward* qilib yuboring.\n\n` +
      `Telegram da xabar ustiga bosib "Forward" tugmasini toping.`,
      { parse_mode: 'Markdown' }
    );
  }

  // ── ROTATION TEXT ─────────────────────────────────────────────
  if (state === 'rotation_add_text') {
    AutoMessage.addRotationMessage(userId, { type: 'text', text: text, media: null });
    Users.clearState(userId);
    const am = AutoMessage.findByUserId(userId);
    return ctx.reply(
      `✅ Rotatsiya xabari qo'shildi! Jami: ${am?.rotationMessages?.length || 0} ta`,
      { ...backButton('rotation_menu') }
    );
  }
}

async function handleMediaMessage(ctx) {
  const userId = ctx.from.id;
  const user = Users.findById(userId);
  const state = user?.state;

  if (state === 'admin_broadcast' && ctx.isAdmin) {
    const app = require('../app');
    Users.clearState(userId);
    return sendBroadcast(ctx, app.bot);
  }

  const msg = ctx.message;

  // ── FORWARD / CHANNEL_POST ────────────────────────────────────
  // MUHIM: Bu blok eng avval ishlashi kerak (early-return O'CHIRILDI)
  if (
    state?.startsWith('await_message_forward') ||
    state?.startsWith('await_message_channel_post')
  ) {
    const type = state.replace('await_message_', '');
    let fromId = null;
    let messageId = null;

    // Telegram Bot API v6+ forward_origin
    if (msg?.forward_origin) {
      const fo = msg.forward_origin;
      if (fo.type === 'channel' && fo.chat?.id && fo.message_id) {
        fromId = String(fo.chat.id);
        messageId = fo.message_id;
      } else if (fo.type === 'user' && fo.sender_user?.id) {
        fromId = String(fo.sender_user.id);
        messageId = msg.message_id;
      } else if (fo.type === 'hidden_user') {
        // Hidden user forward — use message as-is with caption/text
        fromId = null;
        messageId = null;
      }
    }

    // Legacy forward fields
    if (!fromId) {
      if (msg?.forward_from_chat?.id && msg?.forward_from_message_id) {
        fromId = String(msg.forward_from_chat.id);
        messageId = msg.forward_from_message_id;
      } else if (msg?.forward_from_chat?.id) {
        fromId = String(msg.forward_from_chat.id);
        messageId = msg.message_id;
      } else if (msg?.forward_from?.id) {
        fromId = String(msg.forward_from.id);
        messageId = msg.message_id;
      }
    }

    // Forward ma'lumotisiz kelgan xabar (masalan, privacy himoyalangan user)
    if (!fromId && !messageId) {
      // Text/media sifatida saqlashga harakat qilamiz
      let fileId = null;
      let msgType = type === 'channel_post' ? 'text' : type;
      if (msg?.photo) { fileId = msg.photo[msg.photo.length - 1].file_id; msgType = 'photo'; }
      else if (msg?.video) { fileId = msg.video.file_id; msgType = 'video'; }
      else if (msg?.document) { fileId = msg.document.file_id; msgType = 'photo'; }

      const caption = msg?.caption || msg?.text || null;
      const entities = msg?.entities || msg?.caption_entities || [];

      if (fileId || caption) {
        return handleSaveMessage(ctx, msgType, {
          text: caption, fileId, caption, fromId: null, messageId: null, entities,
        });
      } else {
        return ctx.reply('❌ Xabarni to\'g\'ridan to\'g\'ri forward qiling.');
      }
    }

    return handleSaveMessage(ctx, type, {
      text: null, fileId: null, caption: null,
      fromId, messageId: String(messageId),
      entities: [],
    });
  }

  // ── ROTATION FORWARD ────────────────────────────────────────────
  if (state === 'rotation_add_forward') {
    let fromId = null;
    let messageId = null;

    if (msg?.forward_origin) {
      const fo = msg.forward_origin;
      if (fo.type === 'channel' && fo.chat?.id && fo.message_id) {
        fromId = String(fo.chat.id);
        messageId = fo.message_id;
      } else if (fo.type === 'user' && fo.sender_user?.id) {
        fromId = String(fo.sender_user.id);
        messageId = msg.message_id;
      }
    }
    if (!fromId) {
      if (msg?.forward_from_chat?.id && msg?.forward_from_message_id) {
        fromId = String(msg.forward_from_chat.id);
        messageId = msg.forward_from_message_id;
      } else if (msg?.forward_from_chat?.id) {
        fromId = String(msg.forward_from_chat.id);
        messageId = msg.message_id;
      } else if (msg?.forward_from?.id) {
        fromId = String(msg.forward_from.id);
        messageId = msg.message_id;
      }
    }

    if (!fromId || !messageId) {
      // Maxfiylik himoyalangan forward — matn/media sifatida saqlashga urinamiz
      let fileId = null;
      let msgType = 'text';
      if (msg?.photo) { fileId = msg.photo[msg.photo.length - 1].file_id; msgType = 'photo'; }
      else if (msg?.video) { fileId = msg.video.file_id; msgType = 'video'; }
      else if (msg?.animation) { fileId = msg.animation.file_id; msgType = 'gif'; }

      const caption = msg?.caption || msg?.text || null;
      if (!fileId && !caption) {
        return ctx.reply('❌ Xabarni to\'g\'ridan to\'g\'ri forward qiling.');
      }
      AutoMessage.addRotationMessage(userId, {
        type: fileId ? msgType : 'text', text: caption, media: fileId,
      });
    } else {
      AutoMessage.addRotationMessage(userId, {
        type: 'forward', text: null, media: null, fromId, messageId: String(messageId),
      });
    }

    Users.clearState(userId);
    const am = AutoMessage.findByUserId(userId);
    return ctx.reply(
      `✅ Rotatsiya xabari qo'shildi! Jami: ${am?.rotationMessages?.length || 0} ta`,
      { ...backButton('rotation_menu') }
    );
  }

  // ── ROTATION MEDIA ────────────────────────────────────────────
  if (state === 'rotation_add_media') {
    let fileId = null, msgType = 'text';
    if (msg?.photo) { fileId = msg.photo[msg.photo.length - 1].file_id; msgType = 'photo'; }
    else if (msg?.video) { fileId = msg.video.file_id; msgType = 'video'; }
    else if (msg?.animation) { fileId = msg.animation.file_id; msgType = 'gif'; }
    else if (msg?.sticker) { fileId = msg.sticker.file_id; msgType = 'sticker'; }

    if (!fileId) {
      return ctx.reply('❌ Rasm, video yoki GIF yuboring');
    }
    AutoMessage.addRotationMessage(userId, {
      type: msgType, text: msg?.caption || null, media: fileId,
    });
    Users.clearState(userId);
    const am = AutoMessage.findByUserId(userId);
    return ctx.reply(
      `✅ Rotatsiya xabari qo'shildi! Jami: ${am?.rotationMessages?.length || 0} ta`,
      { ...backButton('rotation_menu') }
    );
  }

  // ── REGULAR MEDIA ─────────────────────────────────────────────
  if (!state?.startsWith('await_message_')) return;

  const type = state.replace('await_message_', '');
  let fileId = null;
  const caption = msg?.caption || null;
  const entities = msg?.entities || msg?.caption_entities || [];

  if (msg?.photo) fileId = msg.photo[msg.photo.length - 1].file_id;
  else if (msg?.video) fileId = msg.video.file_id;
  else if (msg?.sticker) fileId = msg.sticker.file_id;
  else if (msg?.voice) fileId = msg.voice.file_id;
  else if (msg?.animation) fileId = msg.animation.file_id;
  else if (msg?.document) fileId = msg.document.file_id;
  else if (msg?.video_note) fileId = msg.video_note.file_id;

  let fromId = null, messageId = null;
  if (msg?.forward_from_chat?.id && msg?.forward_from_message_id) {
    fromId = String(msg.forward_from_chat.id);
    messageId = msg.forward_from_message_id;
  }

  await handleSaveMessage(ctx, type, { text: caption, fileId, caption, fromId, messageId, entities });
}

module.exports = { handleTextMessage, handleMediaMessage, pendingLogins };
