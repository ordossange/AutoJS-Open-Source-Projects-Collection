const { mainMenu } = require('../keyboards/main');
const AutoMessage = require('../models/AutoMessage');
const Statistics = require('../models/Statistics');
const Users = require('../models/Users');
const { checkSubscriptions, sendNotSubscribedMsg } = require('../services/forceJoinService');

const startCommand = async (ctx) => {
  const userId = ctx.from.id;

  // Register user
  Users.upsert({
    userId,
    firstName: ctx.from.first_name,
    lastName: ctx.from.last_name,
    username: ctx.from.username,
  });

  AutoMessage.upsert(userId);
  Statistics.upsert(userId);

  // ── FORCE JOIN CHECK ─────────────────────────────────────────
  try {
    const { ok, missing } = await checkSubscriptions(ctx.telegram, userId);
    if (!ok) {
      return sendNotSubscribedMsg(ctx, missing);
    }
  } catch (err) {
    await ctx.reply("⚠️ Obuna tekshiruvida vaqtincha xato yuz berdi. Keyinroq qayta urinib ko'ring.");
    return;
  }

  const name = ctx.from.first_name || 'Foydalanuvchi';

  const text =
    `⬡ *AUTO HABAR BOT*\n` +
    `━━━━━━━━━━━━━━━━━━━━━━\n` +
    `Salom, *${name}*! 👋\n\n` +
    `Bu bot yordamida Telegram guruhlaringizga\n` +
    `avtomatik xabar yuborishingiz mumkin.\n\n` +
    `📌 Boshlash uchun:\n` +
    `  1️⃣ Telegram akkauntingizni ulang\n` +
    `  2️⃣ Guruhlarni tanlang\n` +
    `  3️⃣ Xabar va intervalni sozlang\n` +
    `  4️⃣ Ishga tushiring\n` +
    `━━━━━━━━━━━━━━━━━━━━━━`;

  await ctx.reply(text, {
    parse_mode: 'Markdown',
    ...mainMenu(ctx.isAdmin),
  });
};

const helpCommand = async (ctx) => {
  const text =
    `📖 *Yordam*\n` +
    `━━━━━━━━━━━━━━━━━━━━━━\n\n` +
    `*Asosiy buyruqlar:*\n` +
    `/start — Botni ishga tushirish\n` +
    `/help — Yordam ko'rsatish\n` +
    `/control — Boshqaruv paneli\n` +
    `/stats — Statistika\n` +
    `/stop — AutoHabari to'xtatish\n\n` +
    `*Noyob imkoniyatlar:*\n` +
    `🔄 Xabar rotatsiyasi — Bir nechta xabar navbat bilan\n` +
    `🌙 Taqiqlangan soatlar — Tinch soatlarda yubormaydi\n` +
    `🌐 24/7 Online rejim — Har doim onlayn ko'rinish\n` +
    `⌨️ Yozmoqda rejimi — Guruhda yozmoqda ko'rinadi\n` +
    `━━━━━━━━━━━━━━━━━━━━━━`;

  await ctx.reply(text, { parse_mode: 'Markdown' });
};

const adminCommand = async (ctx) => {
  if (!ctx.isAdmin) return ctx.reply('❌ Ruxsat yo\'q.');
  const { adminPanel } = require('../keyboards/admin');
  const Sessions = require('../models/Sessions');
  const Statistics_m = require('../models/Statistics');
  const ForceJoin = require('../models/ForceJoin');
  const stats = Statistics_m.getGlobal();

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

  await ctx.reply(text, { parse_mode: 'Markdown', ...adminPanel() });
};

module.exports = { startCommand, helpCommand, adminCommand };
