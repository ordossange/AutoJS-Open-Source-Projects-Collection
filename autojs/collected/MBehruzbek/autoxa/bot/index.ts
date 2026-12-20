import { Bot } from 'grammy';
import { io } from 'socket.io-client';
import axios from 'axios';
import * as dotenv from 'dotenv';

dotenv.config();

const BOT_TOKEN = process.env.BOT_TOKEN;
const BACKEND_URL = process.env.BACKEND_URL || 'http://localhost:3001';
const WEBAPP_URL = process.env.WEBAPP_URL || 'https://google.com';

if (!BOT_TOKEN) {
  console.error('BOT_TOKEN is missing in .env');
  process.exit(1);
}

const bot = new Bot(BOT_TOKEN);
const socket = io(BACKEND_URL, {
  query: { apiKey: process.env.INTERNAL_API_KEY }
});

// --- WebSocket Event Listeners ---
socket.on('connect', () => {
  console.log('Bot connected to backend WebSocket');
});

socket.on('client_notification', async (data: { telegramId: string, eventType: string, payload: any }) => {
  const { telegramId, eventType, payload } = data;
  
  try {
    if (eventType === 'JOIN') {
      await bot.api.sendMessage(
        telegramId,
        `✅ Siz navbatga yozildingiz!\n\nSizning navbat raqamingiz: <b>${payload.queueNumber}</b>\nSizdan oldin ${payload.waitingCount} ta mashina bor.\nTaxminiy kutish vaqti: ~${payload.waitingCount * 30} daqiqa.`,
        { parse_mode: 'HTML' }
      );
    } else if (eventType === 'AHEAD') {
      if (payload.remaining === 3) {
        await bot.api.sendMessage(telegramId, '⚠️ Diqqat! Sizdan oldin endi faqat 3 ta mashina qoldi.');
      } else if (payload.remaining === 1) {
        await bot.api.sendMessage(telegramId, '⚠️ Sizdan oldin faqat 1 ta mashina qoldi. Tayyor turing!');
      } else if (payload.remaining === 0) {
        await bot.api.sendMessage(telegramId, '🎉 Navbatingiz keldi! Xohlagan vaqtda kelib, mashinangizni qoldirib ketishingiz mumkin.');
      }
    } else if (eventType === 'RATE_REQUEST') {
      await bot.api.sendMessage(
        telegramId,
        `Xizmatimizdan foydalanganingiz uchun rahmat! Iltimos, **${payload.serviceName}** xizmatini baholang:`,
        {
          reply_markup: {
            inline_keyboard: [
              [
                { text: '1 ⭐', callback_data: `rate_${payload.entryId}_1` },
                { text: '2 ⭐', callback_data: `rate_${payload.entryId}_2` },
                { text: '3 ⭐', callback_data: `rate_${payload.entryId}_3` },
                { text: '4 ⭐', callback_data: `rate_${payload.entryId}_4` },
                { text: '5 ⭐', callback_data: `rate_${payload.entryId}_5` }
              ]
            ]
          }
        }
      );
    }
  } catch (err) {
    console.error('Error sending message:', err);
  }
});

// --- Telegram Commands ---
bot.on('callback_query:data', async (ctx) => {
  const data = ctx.callbackQuery.data;
  if (data.startsWith('rate_')) {
    const parts = data.split('_');
    const entryId = parts[1];
    const rating = parts[2];
    try {
      // Find client id using API (for simplicity, passing via API if we just use telegramId and api handles it)
      // Actually we need clientId, but rateQueueEntry takes clientId. Let's make API accept telegramId instead, or find client in API.
      // Wait, API rateQueueEntry accepts data.clientId. Let's pass telegramId to it and let backend find it.
      await axios.post(`${BACKEND_URL}/api/queue/${entryId}/rate`, { 
        telegramId: String(ctx.from.id), 
        rating: parseInt(rating) 
      }, { headers: { 'x-internal-api-key': process.env.INTERNAL_API_KEY } });
      
      await ctx.editMessageText(`Rahmat! Siz xizmatni ${rating} yulduz bilan baholadingiz.`);
      await ctx.answerCallbackQuery();
    } catch (e) {
      console.error(e);
      await ctx.answerCallbackQuery({ text: 'Xatolik yuz berdi.', show_alert: true });
    }
  }
});

bot.command('start', async (ctx) => {
  await ctx.reply(
    "Assalomu alaykum! Autoxa avto servis xizmatiga xush kelibsiz.\n\nNavbatga yozilish va holatingizni ko'rish uchun quyidagi tugmani bosing.",
    {
      reply_markup: {
        inline_keyboard: [
          [{ text: 'Ilovani ochish', web_app: { url: process.env.WEBAPP_URL || 'https://abcd.ngrok-free.app' } }]
        ]
      }
    }
  );
});

bot.catch((err) => {
  const ctx = err.ctx;
  console.error(`Error while handling update ${ctx.update.update_id}:`);
  const e = err.error;
  console.error(e);
});

bot.command('holat', async (ctx) => {
  const telegramId = String(ctx.from?.id);
  
  try {
    const res = await axios.get(`${BACKEND_URL}/api/client/${telegramId}`);
    const client = res.data;
    
    if (client && client.queues && client.queues.length > 0) {
      const activeQueue = client.queues.find((q: any) => q.status === 'WAITING');
      if (activeQueue) {
        await ctx.reply(`Sizning hozirgi navbatingiz: <b>${activeQueue.queueNumber}</b>\nHolat: KUTMOQDA`, { parse_mode: 'HTML' });
      } else {
        await ctx.reply("Sizda faol navbat yo'q.");
      }
    } else {
      await ctx.reply("Sizda faol navbat yo'q.");
    }
  } catch (err) {
    console.error(err);
    await ctx.reply("Xatolik yuz berdi yoki backend bilan bog'lanishda muammo bor.");
  }
});

bot.start({
  onStart: (botInfo) => {
    console.log(`Bot is running as @${botInfo.username}`);
  }
});
