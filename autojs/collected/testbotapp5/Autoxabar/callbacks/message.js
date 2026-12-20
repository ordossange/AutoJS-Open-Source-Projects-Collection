const { messageTypeMenu, backButton } = require('../keyboards/main');
const AutoMessage = require('../models/AutoMessage');
const Users = require('../models/Users');

async function showMessageMenu(ctx) {
  const userId = ctx.from.id;
  const autoMsg = AutoMessage.upsert(userId);

  const typeMap = {
    text: '📝 Matn', photo: '🖼 Rasm+Matn', video: '🎥 Video+Matn',
    forward: '↩️ Forward', sticker: '🎭 Sticker', voice: '🎙 Voice',
    gif: '🎞 GIF', channel_post: '📢 Kanal post', media_group: '📦 Media guruh',
  };

  const hasContent = !!(autoMsg.messageText || autoMsg.messageMedia || autoMsg.forwardMessageId);
  const preview = autoMsg.messageText
    ? autoMsg.messageText.substring(0, 60) + (autoMsg.messageText.length > 60 ? '...' : '')
    : '';

  const text =
    `📝 *Xabar Sozlash*\n` +
    `━━━━━━━━━━━━━━━━━━━━━━\n` +
    `Tur: ${typeMap[autoMsg.messageType] || '📝 Matn'}\n` +
    `Holat: ${hasContent ? '✅ Sozlangan' : '❌ Sozlanmagan'}\n` +
    (preview ? `Matn: ${preview}\n` : '') +
    (autoMsg.messageMedia ? `Media: ✅ Mavjud\n` : '') +
    `━━━━━━━━━━━━━━━━━━━━━━\n` +
    `Xabar turini tanlang:`;

  try {
    await ctx.editMessageText(text, { parse_mode: 'Markdown', ...messageTypeMenu() });
  } catch {
    await ctx.reply(text, { parse_mode: 'Markdown', ...messageTypeMenu() });
  }
}

async function handleSetMsgType(ctx, type) {
  const userId = ctx.from.id;
  await ctx.answerCbQuery();
  AutoMessage.update(userId, { messageType: type });

  const instructions = {
    text:
      `📝 *Matn xabar*\n` +
      `━━━━━━━━━━━━━━━━━━━━━━\n` +
      `Xabar matnini yuboring.\n` +
      `HTML format qo'llab-quvvatlanadi.\n` +
      `✨ Premium emoji ham qo'llab-quvvatlanadi!\n` +
      `━━━━━━━━━━━━━━━━━━━━━━`,
    photo:
      `🖼 *Rasm + Matn*\n` +
      `━━━━━━━━━━━━━━━━━━━━━━\n` +
      `Rasmni caption (tavsif) bilan yuboring.\n` +
      `Caption = yuborilganda yoziladigan matn.\n` +
      `━━━━━━━━━━━━━━━━━━━━━━`,
    video:
      `🎥 *Video + Matn*\n` +
      `━━━━━━━━━━━━━━━━━━━━━━\n` +
      `Videoni caption bilan yuboring.\n` +
      `━━━━━━━━━━━━━━━━━━━━━━`,
    forward:
      `↩️ *Forward Xabar*\n` +
      `━━━━━━━━━━━━━━━━━━━━━━\n` +
      `Istalgan xabarni shu botga *forward* qilib yuboring.\n` +
      `(Kanal, guruh yoki shaxsiy xabardan)\n` +
      `━━━━━━━━━━━━━━━━━━━━━━`,
    sticker:
      `🎭 *Stiker*\n` +
      `━━━━━━━━━━━━━━━━━━━━━━\n` +
      `Stikerni yuboring.\n` +
      `━━━━━━━━━━━━━━━━━━━━━━`,
    voice:
      `🎙 *Voice Xabar*\n` +
      `━━━━━━━━━━━━━━━━━━━━━━\n` +
      `Ovozli xabar yuboring.\n` +
      `━━━━━━━━━━━━━━━━━━━━━━`,
    gif:
      `🎞 *GIF*\n` +
      `━━━━━━━━━━━━━━━━━━━━━━\n` +
      `GIF yuboring.\n` +
      `━━━━━━━━━━━━━━━━━━━━━━`,
    channel_post:
      `📢 *Kanal Post*\n` +
      `━━━━━━━━━━━━━━━━━━━━━━\n` +
      `Kanal postini *forward* qilib yuboring.\n` +
      `Bot uni guruhga forward qiladi.\n` +
      `━━━━━━━━━━━━━━━━━━━━━━`,
    media_group:
      `📦 *Media Guruh*\n` +
      `━━━━━━━━━━━━━━━━━━━━━━\n` +
      `Albom (bir nechta rasm/video) yuboring.\n` +
      `━━━━━━━━━━━━━━━━━━━━━━`,
  };

  Users.setState(userId, `await_message_${type}`);
  await ctx.reply(instructions[type] || '📝 Xabar yuboring:', {
    parse_mode: 'Markdown',
    ...backButton('message_menu'),
  });
}

async function handleSaveMessage(ctx, type, msgData) {
  const userId = ctx.from.id;
  const updates = { messageType: type };

  if (type === 'text') {
    if (!msgData.text || msgData.text.trim() === '') {
      return ctx.reply('❌ Matn bo\'sh bo\'lishi mumkin emas. Qaytadan yuboring.');
    }
    updates.messageText = msgData.text.trim();
    updates.messageMedia = null;
    updates.forwardFromId = null;
    updates.forwardMessageId = null;
    // Premium emoji uchun entities saqlaymiz
    updates.messageEntities = msgData.entities && msgData.entities.length > 0
      ? JSON.stringify(msgData.entities)
      : null;
  } else if (['photo', 'video', 'sticker', 'voice', 'gif', 'media_group'].includes(type)) {
    if (!msgData.fileId) {
      return ctx.reply('❌ Media topilmadi. Qaytadan yuboring.');
    }
    updates.messageMedia = msgData.fileId;
    updates.messageText = msgData.caption || null;
    updates.forwardFromId = null;
    updates.forwardMessageId = null;
    updates.messageEntities = null;
  } else if (['forward', 'channel_post'].includes(type)) {
    if (!msgData.fromId || !msgData.messageId) {
      return ctx.reply(
        `❌ Forward xabar topilmadi.\n\n` +
        `Xabarni *forward* qilib yuboring:\n` +
        `Telegram da xabar ustiga bosib "Forward" tugmasini toping.`,
        { parse_mode: 'Markdown' }
      );
    }
    updates.forwardFromId = msgData.fromId;
    updates.forwardMessageId = msgData.messageId;
    updates.messageText = null;
    updates.messageMedia = null;
    updates.messageEntities = null;
  }

  AutoMessage.update(userId, updates);
  Users.clearState(userId);

  const typeMap = {
    text: '📝 Matn', photo: '🖼 Rasm', video: '🎥 Video',
    forward: '↩️ Forward', sticker: '🎭 Sticker', voice: '🎙 Voice',
    gif: '🎞 GIF', channel_post: '📢 Kanal Post', media_group: '📦 Media Guruh',
  };

  await ctx.reply(
    `✅ *Xabar saqlandi!*\n` +
    `━━━━━━━━━━━━━━━━━━━━━━\n` +
    `Tur: ${typeMap[type] || type}\n` +
    `Endi "🚀 Boshqaruv" dan ishga tushiring.`,
    { parse_mode: 'Markdown', ...backButton('control_panel') }
  );
}

module.exports = { showMessageMenu, handleSetMsgType, handleSaveMessage };
