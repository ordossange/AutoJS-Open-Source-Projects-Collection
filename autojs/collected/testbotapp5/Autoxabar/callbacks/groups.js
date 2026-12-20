const { groupsMenu, backButton } = require('../keyboards/main');
const Groups = require('../models/Groups');
const Sessions = require('../models/Sessions');
const gramService = require('../services/gramService');
const Users = require('../models/Users');
const logger = require('../utils/logger');

const PER_PAGE = 8;

async function showGroupsMenu(ctx, page = 0) {
  const userId = ctx.from.id;
  const groups = Groups.findByUserId(userId);
  const selected = Groups.countSelected(userId);
  const totalPages = Math.ceil(groups.length / PER_PAGE) || 1;

  // Clamp page to valid range
  if (page < 0) page = 0;
  if (page >= totalPages) page = totalPages - 1;

  const text =
    `👥 *Guruhlar*\n` +
    `━━━━━━━━━━━━━━━━━━━━━━\n` +
    `📋 Jami: *${groups.length}* ta guruh\n` +
    `✅ Tanlangan: *${selected}* ta\n` +
    (groups.length > 0 ? `📄 Sahifa: ${page + 1}/${totalPages}\n` : '') +
    `━━━━━━━━━━━━━━━━━━━━━━\n` +
    (groups.length === 0
      ? `Guruhlar yo'q.\n\n🔄 "Yangilash" tugmasini bosib guruhlarni oling.\n⚠️ Avval akkauntni ulang.`
      : '');

  // MUHIM: callback_query orqali chaqirilganda Telegramga albatta javob
  // berish kerak, aks holda tugma cheksiz "yuklanmoqda" holatida qolib,
  // foydalanuvchiga hech narsa ko'rinmay qoladi (ayniqsa ko'p sahifali
  // guruhlar ro'yxatida sahifalar orasida o'tishda).
  if (ctx.callbackQuery) {
    try { await ctx.answerCbQuery(); } catch {}
  }

  try {
    await ctx.editMessageText(text, {
      parse_mode: 'Markdown',
      ...groupsMenu(groups, page, PER_PAGE),
    });
  } catch (err) {
    // "message is not modified" — Telegram matn+klaviatura o'zgarmagan deb
    // hisoblasa xato beradi (masalan sahifalar orasida kontent bir xil
    // ko'rinsa). Bu holatda hech narsa qilmasak ham yetarli, chunki
    // klaviatura allaqachon ekranda va to'g'ri sahifaga ishora qiladi.
    if (err?.description?.includes('message is not modified')) return;
    try {
      await ctx.reply(text, {
        parse_mode: 'Markdown',
        ...groupsMenu(groups, page, PER_PAGE),
      });
    } catch (err2) {
      logger.error('showGroupsMenu reply fallback error:', err2.message);
    }
  }
}

async function handleRefreshGroups(ctx) {
  const userId = ctx.from.id;
  await ctx.answerCbQuery('⏳ Yangilanmoqda...');

  const session = Sessions.findActive(userId);
  if (!session) {
    return ctx.reply('❌ Avval akkaunt ulang.\n"➕ Akkaunt ulash" tugmasini bosing.');
  }

  let client = await gramService.getClient(session.id);
  if (!client) {
    try {
      await gramService.connectSession(userId, session.id);
      client = await gramService.getClient(session.id);
    } catch (err) {
      return ctx.reply(`❌ Akkaunt ulanmadi: ${err.message}`);
    }
  }
  if (!client) {
    return ctx.reply('❌ Akkaunt ulangani yo\'q. Qayta ulab ko\'ring.');
  }

  const loadMsg = await ctx.reply('⏳ Telegram guruhlaringiz olinmoqda...');

  try {
    const rawGroups = await gramService.getUserGroups(client);

    if (rawGroups.length === 0) {
      try { await ctx.deleteMessage(loadMsg.message_id); } catch {}
      return ctx.reply(
        '⚠️ Hech qanday guruh topilmadi.\n\nSiz hech qanday guruh yoki supergruhdamasiz.'
      );
    }

    // ── FULL SYNC: add new + update + REMOVE left groups ──
    const before = Groups.findByUserId(userId).length;
    const synced = Groups.bulkSync(userId, rawGroups);
    const after = synced.length;
    const removed = before > rawGroups.length ? before - rawGroups.length : 0;

    try { await ctx.deleteMessage(loadMsg.message_id); } catch {}

    let resultText = `✅ Guruhlar yangilandi!\n\n📋 Jami: *${after}* ta`;
    if (removed > 0) resultText += `\n🗑 O'chirilgan: *${removed}* ta (siz tark etgan)`;

    await ctx.reply(resultText, { parse_mode: 'Markdown' });
    return showGroupsMenu(ctx, 0);
  } catch (err) {
    try { await ctx.deleteMessage(loadMsg.message_id); } catch {}
    logger.error('Refresh groups error:', err.message);
    await ctx.reply(`❌ Xato: ${err.message}`);
  }
}

// toggle_group_GROUPID_pg_PAGE  (pg_ separator to avoid ambiguity with negative IDs)
async function handleToggleGroup(ctx, groupId, page = 0, fromSearch = false) {
  const userId = ctx.from.id;
  const group = Groups.findByUserAndId(userId, groupId);
  if (!group) return ctx.answerCbQuery('❌ Guruh topilmadi. Yangilang.');

  if (group.isSelected) {
    Groups.deselect(userId, groupId);
    await ctx.answerCbQuery(`❌ Bekor: ${group.title.substring(0, 20)}`);
  } else {
    Groups.select(userId, groupId);
    await ctx.answerCbQuery(`✅ Tanlandi: ${group.title.substring(0, 20)}`);
  }

  if (fromSearch) {
    const user = Users.findById(userId);
    const lastQuery = user?.tempData?.lastSearchQuery;
    if (lastQuery) return showSearchResults(ctx, lastQuery);
  }

  // Stay on the same page after toggling
  return showGroupsMenu(ctx, page);
}

async function handleSelectAll(ctx) {
  const userId = ctx.from.id;
  Groups.selectAll(userId);
  const count = Groups.countSelected(userId);
  await ctx.answerCbQuery(`✅ ${count} ta guruh tanlandi`);
  return showGroupsMenu(ctx, 0);
}

async function handleDeselectAll(ctx) {
  const userId = ctx.from.id;
  Groups.deselectAll(userId);
  await ctx.answerCbQuery('❌ Hammasi bekor qilindi');
  return showGroupsMenu(ctx, 0);
}

async function handleSearchGroup(ctx) {
  const userId = ctx.from.id;
  await ctx.answerCbQuery();
  Users.setState(userId, 'search_group');
  await ctx.reply(
    `🔍 *Guruh qidirish*\n` +
    `━━━━━━━━━━━━━━━━━━━━━━\n` +
    `Guruh nomini kiriting:`,
    { parse_mode: 'Markdown', ...backButton('groups_menu') }
  );
}

async function showSearchResults(ctx, query) {
  const userId = ctx.from.id;
  const results = Groups.search(userId, query);

  // Keyingi tanlash/bekor qilishlardan so'ng qidiruv natijalarini qayta
  // ko'rsata olish uchun oxirgi so'rovni saqlab qo'yamiz.
  Users.setState(userId, null, { lastSearchQuery: query });

  if (!results.length) {
    return ctx.reply(
      `🔍 "${query}" uchun natija topilmadi.`,
      { parse_mode: 'Markdown', ...backButton('groups_menu') }
    );
  }

  const text =
    `🔍 *Qidiruv natijalari*\n` +
    `━━━━━━━━━━━━━━━━━━━━━━\n` +
    `"${query}" — ${results.length} ta topildi.\n` +
    `Tanlash/bekor qilish uchun bosing:`;

  const buttons = results.slice(0, 20).map(g => [
    {
      text: `${g.isSelected ? '✅' : '⬜'} ${g.title.substring(0, 30)}`,
      callback_data: `tg_${g.groupId}_psearch`,
    },
  ]);
  buttons.push([{ text: '🔙 Orqaga', callback_data: 'groups_menu' }]);

  try {
    await ctx.editMessageText(text, { parse_mode: 'Markdown', reply_markup: { inline_keyboard: buttons } });
  } catch (err) {
    if (err?.description?.includes('message is not modified')) return;
    await ctx.reply(text, { parse_mode: 'Markdown', reply_markup: { inline_keyboard: buttons } });
  }
}

module.exports = {
  showGroupsMenu, handleRefreshGroups, handleToggleGroup,
  handleSelectAll, handleDeselectAll, handleSearchGroup, showSearchResults,
};
