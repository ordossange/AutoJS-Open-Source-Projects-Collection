# Autoxa - Avto Servislar Uchun Navbat va CRM Tizimi

Loyihaning umumiy g'oyasi: Avto servis markazlari uchun navbat boshqaruvi va mijozlar bilan aloqa (CRM) tizimi. Mijozlar Telegram Bot + Telegram Mini App orqali real vaqtda navbat holatini ko'radi, kutish vaqtini kuzatadi va o'z navbati kelganda xabar oladi.

## Texnologiyalar
* **Backend:** NestJS, Prisma ORM, Socket.IO
* **Bot:** grammY (Telegram bot framework)
* **Mini App (Frontend):** React, Vite, TailwindCSS, Telegram WebApp SDK
* **Ma'lumotlar bazasi:** SQLite (Hozircha, V2 da Postgres/Redis rejalashtirilgan)

## Papkalar Tuzilishi
* `/backend` - NestJS API serveri, WebSocket Gateway va Ma'lumotlar bazasi mantig'i.
* `/bot` - Telegram bot mantig'i. Mijozlarga push-xabar yuborish uchun xizmat qiladi.
* `/miniapp` - Telegram ichida ochiladigan React ilova. Mijoz va Admin uchun interfeyslar.

## O'rnatish Qadamlari

### 1. Backend ni ishga tushirish
```bash
cd backend
npm install
# Baza va Prisma client generatsiyasi uchun:
npx prisma db push
# Serverni ishga tushirish (port: 3001)
npm run start:dev
```
**Muhit o'zgaruvchilari (`backend/.env`):**
* `BOT_TOKEN`: Telegram bot tokeni (Bot ↔ WebApp xavfsizlik tekshiruvi uchun kerak)
* `INTERNAL_API_KEY`: Bot va Admin so'rovlarini himoyalash uchun yashirin kalit

### 2. Bot ni ishga tushirish
```bash
cd bot
npm install
npm run start
```
**Muhit o'zgaruvchilari (`bot/.env`):**
* `BOT_TOKEN`: Telegram bot tokeni
* `BACKEND_URL`: `http://localhost:3001` (WebSocket ulanishi uchun)
* `WEBAPP_URL`: Mini App yashaydigan domen (ngrok yoki boshqa HTTPS manzil)
* `INTERNAL_API_KEY`: Backend'ga ulanish uchun yashirin kalit

### 3. Mini App ni ishga tushirish
```bash
cd miniapp
npm install
npm run dev
```
**Muhit o'zgaruvchilari (`miniapp/.env`):**
* `VITE_BACKEND_URL`: `http://localhost:3001` (yoki jamoat API manzili)

### Telegram BotFather Sozlamalari (Mini App)
1. Telegramda `@BotFather` ni oching.
2. `/setmenubutton` buyrug'ini bering va botingizni tanlang.
3. `URL` ga React Mini App'ning jamoat domenni kiriting (mahalliy test uchun ngrok ishlating, masalan `https://abcd.ngrok-free.app`).
4. `Title` ga "Ilovani ochish" deb yozing.
5. Endi foydalanuvchi botga kirganda "Ilovani ochish" (Menu) tugmasi paydo bo'ladi.

## Hozirgi Cheklovlar (V1 -> V2)
- Hozirgi DB sifatida **SQLite** ishlatilmoqda. 
- Xabarlashuv uchun (Redis Pub/Sub o'rniga) NotificationLog va to'g'ridan to'g'ri WebSocket emit qilingan.
- To'liq V2 arxitekturasida bular Docker orqali **PostgreSQL** va **Redis** ga almashtiriladi.
