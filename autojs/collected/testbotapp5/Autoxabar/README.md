# 🤖 AutoHabar Bot

> Professional Telegram Auto Message Bot — Uzbek tilida, to'liq bepul, production-ready.

---

## ⚡ Tezkor Boshlash

```bash
# 1. Bot papkasiga o'ting
cd bot

# 2. .env faylini yarating
cp .env.example .env
# Keyin .env faylini to'ldiring

# 3. Paketlarni o'rnating
npm install

# 4. Botni ishga tushiring
npm start
```

---

## 📋 Talablar

- Node.js 20+
- npm yoki yarn
- Telegram Bot Token ([@BotFather](https://t.me/BotFather))
- Telegram API ID va API Hash ([my.telegram.org](https://my.telegram.org))

---

## ⚙️ .env Sozlash

```env
BOT_TOKEN=your_bot_token_here
API_ID=your_api_id_here
API_HASH=your_api_hash_here
ADMINS=your_telegram_id_here
PORT=3000
```

**Bot Token olish:**
1. [@BotFather](https://t.me/BotFather) ga yozing
2. `/newbot` buyrug'ini yuboring
3. Bot nomini va username kiriting
4. Token oling

**API ID / Hash olish:**
1. [my.telegram.org](https://my.telegram.org) ga kiring
2. "API development tools" ga o'ting
3. App yarating va API ID/Hash oling

**Admin ID olish:**
1. [@userinfobot](https://t.me/userinfobot) ga `/start` yuboring
2. ID raqamingizni oling

---

## 🚀 Ishga Tushirish

### Development
```bash
npm run dev
```

### Production (Node.js)
```bash
npm start
```

### PM2 bilan
```bash
# PM2 o'rnatish
npm install -g pm2

# Botni PM2 bilan ishga tushirish
npm run pm2:start

# Status ko'rish
npm run pm2:status

# Loglarni ko'rish
npm run pm2:logs

# To'xtatish
npm run pm2:stop

# Qayta ishga tushirish
npm run pm2:restart
```

---

## 🚂 Railway Deploy

### Usul 1: GitHub orqali
1. Kodni GitHub ga push qiling
2. [railway.app](https://railway.app) ga kiring
3. "New Project" → "Deploy from GitHub repo"
4. Bot papkasini tanlang
5. Environment variables qo'shing (`.env` faylidagi barcha qiymatlar)
6. Deploy!

### Usul 2: Railway CLI
```bash
# Railway CLI o'rnatish
npm install -g @railway/cli

# Login
railway login

# Yangi project yaratish
railway init

# Deploy
railway up

# Env variables
railway variables set BOT_TOKEN=your_token
railway variables set API_ID=your_api_id
railway variables set API_HASH=your_api_hash
railway variables set ADMINS=your_admin_id
```

### Railway uchun `railway.json`
```json
{
  "$schema": "https://railway.app/railway.schema.json",
  "build": {
    "builder": "NIXPACKS"
  },
  "deploy": {
    "startCommand": "node index.js",
    "healthcheckPath": "/health",
    "restartPolicyType": "ON_FAILURE"
  }
}
```

---

## 📁 Fayl Tuzilmasi

```
bot/
├── index.js              # Kirish nuqtasi
├── app.js                # Asosiy ilova va bot setup
├── package.json
├── .env.example
├── ecosystem.config.js   # PM2 config
├── README.md
│
├── config/
│   └── index.js          # Konfiguratsiya
│
├── database/
│   ├── db.js             # LowDB ulanish
│   └── db.json           # Ma'lumotlar bazasi (auto-yaratiladi)
│
├── models/
│   ├── Users.js          # Foydalanuvchilar
│   ├── Sessions.js       # Telegram sessiyalar
│   ├── AutoMessage.js    # Avtoxabar sozlamalari
│   ├── Groups.js         # Guruhlar
│   ├── Statistics.js     # Statistika
│   ├── Admin.js          # Adminlar
│   └── Logs.js           # Loglar
│
├── handlers/
│   └── messageHandler.js # Matn va media handler
│
├── commands/
│   └── start.js          # /start, /help, /admin
│
├── callbacks/
│   ├── main.js           # Asosiy callback'lar
│   ├── groups.js         # Guruhlar callback'lari
│   ├── message.js        # Xabar callback'lari
│   └── admin.js          # Admin callback'lari
│
├── services/
│   ├── gramService.js    # GramJS userbot service
│   ├── autoMessageService.js # Avtoxabar engine
│   └── onlineService.js  # Online/typing mode
│
├── keyboards/
│   ├── main.js           # Asosiy klaviaturalar
│   └── admin.js          # Admin klaviaturalar
│
├── middlewares/
│   ├── auth.js           # Autentifikatsiya
│   └── rateLimit.js      # So'rovlar cheklash
│
├── cron/
│   └── autoMessage.js    # Cron joblar
│
├── utils/
│   ├── logger.js         # Winston logger
│   └── helpers.js        # Yordamchi funksiyalar
│
├── logs/                 # Log fayllar (auto-yaratiladi)
└── sessions/             # Session zaxiralar
```

---

## 🎯 Asosiy Funksiyalar

### 👤 Profillar
- Telefon raqam orqali Telegram akkaunt ulash
- 2FA qo'llab-quvvatlash
- Multi-profil (bir nechta akkaunt)
- Sessiya eksport/import
- Profil holati: ulangan/ulanmagan

### 📂 Guruhlar
- Barcha guruhlarni avtomatik olish
- Alohida yoki barchasini tanlash
- Qidiruv
- Qora/oq ro'yxat

### 📝 Xabar Turlari
- 📝 Oddiy matn
- 🖼 Rasm + matn
- 🎥 Video + matn
- ↩️ Forward xabar
- 🎭 Sticker
- 🎙 Voice
- 🎞 GIF
- 📢 Kanal post copy
- 📦 Media guruh

### ⏱ Interval
- 1, 5, 10, 15, 30 daqiqa
- 1 soat
- Custom (istalgan soniya)

### 🌐 24/7 Online Mode
- Akkaunt doim online ko'rinadi
- Har minut online status yangilanadi

### ⌨️ Typing Mode
- Guruhlarda "yozmoqda..." ko'rsatadi
- Hech qanday xabar yubormasdan

### 📊 Statistika
- Bugungi yuborilgan xabarlar
- Jami yuborilganlar
- Muvaffaqiyat foizi
- Xatolar soni

### 🧑‍💻 Admin Panel
- Userlar ro'yxati va boshqaruv
- Ban/unban
- Broadcast (barcha userlarga)
- Sessiyalar ko'rish
- Loglar va xatolar
- Database statistika
- Aktiv avtoxabarlar monitoring
- Online/typing mode users
- User inspect
- Sessiya import/export
- Admin qo'shish/o'chirish

---

## 🛡 Xavfsizlik

- Rate limiting (minutiga 30 so'rov)
- Ban tizimi
- Session string shifrlash imkoniyati
- Admin huquqlar tizimi
- Global error handler
- Floodwait himoyasi

---

## 📝 Litsenziya

MIT License — Bepul foydalaning!

---

## 🤝 Muallif

**AutoHabar Bot** — Professional Telegram automation tool
