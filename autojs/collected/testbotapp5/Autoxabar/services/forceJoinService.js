const ForceJoin = require('../models/ForceJoin');
const logger = require('../utils/logger');

/**
 * @param {import('telegraf').Telegram} telegram - ctx.telegram instance
 * @param {number} userId
 */
async function checkSubscriptions(telegram, userId) {
  const channels = ForceJoin.findAll();
  if (!channels.length) return { ok: true, missing: [] };

  const missing = [];
  for (const ch of channels) {
    try {
      const chatId = ch.username ? `@${ch.username}` : parseInt(ch.channelId);
      const member = await telegram.getChatMember(chatId, userId);
      const status = member?.status;
      if (!status || ['left', 'kicked', 'banned'].includes(status)) {
        missing.push(ch);
      }
    } catch (err) {
      logger.warn(`ForceJoin check error for ${ch.channelId}: ${err.message}`);
      missing.push(ch);
    }
  }
  return { ok: missing.length === 0, missing };
}

async function sendNotSubscribedMsg(ctx, missing) {
  const { Markup } = require('telegraf');
  const buttons = missing.map(ch => {
    const link = ForceJoin.getJoinLink(ch);
    return link ? [Markup.button.url(`➕ ${ch.title}`, link)] : [];
  }).filter(b => b.length > 0);

  buttons.push([{ text: '✅ Tekshirish', callback_data: 'check_subscription', style: 'success' }]);

  const text =
    `🔒 *Botdan foydalanish uchun kanalga obuna bo'ling!*\n` +
    `━━━━━━━━━━━━━━━━━━━━━━\n\n` +
    missing.map((ch, i) => `${i + 1}. 📢 ${ch.title}`).join('\n') +
    `\n\n` +
    `Obuna bo'lgach, *"✅ Tekshirish"* tugmasini bosing.`;

  await ctx.reply(text, {
    parse_mode: 'Markdown',
    ...Markup.inlineKeyboard(buttons),
  });
}

/**
 * @param {import('telegraf').Telegram} telegram
 * @param {string|number} identifier
 */
async function getChannelInfo(telegram, identifier) {
  try {
    const chat = await telegram.getChat(identifier);
    return {
      id: String(chat.id),
      title: chat.title || chat.username || String(chat.id),
      username: chat.username || null,
      inviteLink: chat.invite_link || null,
    };
  } catch (err) {
    throw new Error(`Kanal topilmadi: ${err.message}`);
  }
}

module.exports = { checkSubscriptions, sendNotSubscribedMsg, getChannelInfo };
