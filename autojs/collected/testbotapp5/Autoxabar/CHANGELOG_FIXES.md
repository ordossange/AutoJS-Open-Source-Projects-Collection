# 🔧 Tuzatishlar jurnali

Ushbu faylda ushbu sessiyada topilgan va tuzatilgan barcha xatolar hamda
qo'shilgan yangi funksiyalar ro'yxati keltirilgan.

## 1. Rotatsiya xabari mantig'i (asosiy so'rov)

**Muammo:** `getNextRotation()` har chaqirilganda faqat 1 ta rotatsiya
xabarini qaytarib, indeksni oshirar edi. Natijada xabarlar guruhlar
o'rtasida "tarqalib" ketardi (1-guruh → 1-xabar, 2-guruh → 2-xabar, ...).

**Tuzatildi:** `services/autoMessageService.js` da guruh loopining ichiga
yana bir ichki loop qo'shildi — endi har bir guruhga rotatsiyadagi
**barcha** xabarlar ketma-ket yuboriladi, so'ng navbatdagi guruhga
o'tiladi. `models/AutoMessage.js` dagi eski `getNextRotation()` va
`rotationIndex` round-robin logikasi olib tashlandi (endi kerak emas).

**Yangi funksiya — Forward rotatsiyaga qo'shildi:**
- `keyboards/main.js`: `rotationAddMenu()` — Matn / Media / Forward tugmalari
- `callbacks/main.js`: `handleRotationAddForward()`
- `handlers/messageHandler.js`: `rotation_add_forward` holati — forward
  xabarni ushlab, `fromId`/`messageId` bilan saqlaydi (yopiq kanal bo'lsa
  matn/media sifatida zaxira saqlash mexanizmi ham bor)
- `app.js`: `rotation_add_forward_mode` callback route

## 2. Guruhlar bo'limi — sahifalash ishlamasligi

**Muammo 1:** `groups_page_N` bosilganda `ctx.answerCbQuery()` hech qachon
chaqirilmagan. Natijada Telegram mijozida tugma cheksiz "yuklanmoqda"
holatida qolib, foydalanuvchiga hech narsa ko'rinmasdi ("jim bo'lib
qolish").

**Muammo 2:** `editMessageText` "message is not modified" xatosi noto'g'ri
ishlangan — `ctx.reply` bilan yangi xabar yuborilardi, lekin eski
xabardagi (endi ishlamaydigan sahifaga ishora qiluvchi) klaviatura
ekranda qolib ketardi.

**Tuzatildi:** `callbacks/groups.js` dagi `showGroupsMenu()` endi har doim
`answerCbQuery()` chaqiradi va "not modified" xatosini to'g'ri, xavfsiz
tarzda e'tiborsiz qoldiradi.

## 3. Guruh qidiruvida tanlash imkoniyati yo'q edi

**Muammo:** Qidiruv natijalari faqat oddiy matn ro'yxati sifatida
chiqardi — tanlash/bekor qilish imkonisiz.

**Tuzatildi:** `callbacks/groups.js` — har bir qidiruv natijasi endi
tanlash/bekor qilish tugmasi bilan chiqadi (`tg_{groupId}_psearch`).
Tanlangach foydalanuvchi qayta o'sha qidiruv natijalariga qaytadi (oxirgi
so'rov `Users` holatida saqlanadi).

## 4. Typing Mode — guruhlarda ishlashi kerak emas edi

**Muammo:** Eski `startTypingMode()` guruhlarga ham davriy soxta
"yozmoqda..." signalini yuborardi — bu spam va Telegramning xizmat
ko'rsatish shartlariga zid.

**Tuzatildi:** `services/onlineService.js` va `services/gramService.js`
to'liq qayta yozildi:
- Endi **faqat shaxsiy (1:1) chatlarda** ishlaydi
- GramJS `NewMessage` hodisasi orqali **real vaqtda** ishlaydi — kimdir
  yozganda darhol "yozmoqda..." ko'rsatiladi (interval/polling emas)
- Guruh/kanal xabarlariga hech qanday typing signali yuborilmaydi

## 5. Ghost Mode (yangi bo'lim)

Yangi qo'shildi — foydalanuvchi ilgari mavjud bo'lmagan quyidagi
funksiyalarni so'radi:
- 🕐 Oxirgi ko'rilgan / online holatini butunlay yashirish
  (`account.SetPrivacy` orqali)
- ✔✔ Xabar o'qilganlik belgisini chiqarmaslik (kiruvchi xabarlar
  avtomatik "o'qilgan" deb belgilanmaydi)

Fayllar: `services/gramService.js` (`enableGhostMode`/`disableGhostMode`),
`services/onlineService.js` (`startGhostMode`/`stopGhostMode`),
`callbacks/main.js` (`handleGhostMenu`/`handleToggleGhost`), boshqaruv
panelida yangi tugma.

## 6. Tugmalarga rang qo'shildi (Bot API 9.4+)

Telegram Bot API 9.4 yangilanishida `InlineKeyboardButton`ga `style`
maydoni qo'shilgan (`"primary"`, `"success"`, `"danger"`). Loyihadagi
deyarli barcha tugmalarga mantiqiy ranglar qo'llanildi:
- 🟢 `success` — ijobiy/faollashtiruvchi harakatlar (ulash, tanlash,
  yoqish, tasdiqlash)
- 🔴 `danger` — destruktiv/to'xtatuvchi harakatlar (o'chirish, bekor
  qilish, ban, to'xtatish)
- 🔵 `primary` — asosiy/muhim harakatlar (Boshqaruv, Admin panel,
  sahifalash tugmalari)

`keyboards/main.js` va `keyboards/admin.js` to'liq qayta yozildi;
`callbacks/main.js`, `callbacks/admin.js`, `services/forceJoinService.js`
dagi qolgan xom tugmalarga ham rang qo'shildi. Neytral navigatsiya
tugmalari ("🔙 Orqaga", "◀️ Oldingi") ataylab rangsiz qoldirildi.

## 7. Kichik xatolar

- `handlers/messageHandler.js`: `adminBack` noto'g'ri modulda
  (`keyboards/main`) import qilinayotgan edi — u aslida
  `keyboards/admin`da. Import yo'li tuzatildi.
- `models/Sessions.js`: yangi `ghostMode: false` maydoni qo'shildi.

---

⚠️ **Eslatma:** `database/db.json` fayli maxfiylik uchun bo'shatildi
(oldingi haqiqiy foydalanuvchi/sessiya ma'lumotlari olib tashlandi).
Bot birinchi marta ishga tushirilganda bo'sh holatdan boshlaydi.
