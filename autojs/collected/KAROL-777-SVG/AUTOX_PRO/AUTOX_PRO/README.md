# AUTOX — Premium Automotive Atelier

AUTOX — avtomobil katalogi, model qidiruvi, konfiguratsiya tanlash va shaxsiy garaj uchun web-platforma. Dizayn o‘yin interfeysi emas: premium avtomobil jurnali / showroom uslubida.

## Talablar
- Node.js 20 yoki yangiroq
- Internet (Google Fonts va Wikimedia Commons rasmlarini yuklash uchun)

## Ishga tushirish
1. ZIP arxivni oching.
2. `AUTOX_PRO` papkasini VS Code'da oching.
3. Terminalda:
   ```bash
   npm start
   ```
4. Brauzerda `http://localhost:3000` manzilini oching.

Bu versiyada qo‘shimcha paket o‘rnatish shart emas — backend Node.js built-in modullari bilan ishlaydi.

## Ishlaydigan funksiyalar
- 40+ avtomobil katalogi, brend/model bo‘yicha qidiruv va filtrlar.
- BMW M1, M2, M3, M4, M5, M6, M8 kabi katalog yozuvlari.
- Wikimedia Commons orqali modelga mos rasm qidirish; rasm topilmasa fallback.
- Ro‘yxatdan o‘tish, email/parol bilan kirish, logout.
- Parolni `scrypt` bilan xeshlash; HttpOnly, SameSite cookie sessiyasi.
- Login talab qilinadigan shaxsiy garaj.
- Konfiguratsiya variantlarini serverda saqlash va o‘chirish.
- Responsive premium showroom dizayni.

## Muhim texnik chegara
Bu ZIP — ishlaydigan katalog va konfiguratsiya MVP. Hozircha rasmlar modelning haqiqiy 3D geometriyasi emas. Bo‘yoq, disk, tashqi paket va salon tanlovlari konfiguratsiya ma’lumoti sifatida saqlanadi; ular avtomobil suratida fizik ravishda almashtirilmaydi.

Haqiqiy 3D konfigurator uchun:
- Har bir avtomobilga mos, foydalanish huquqi mavjud GLB/GLTF model;
- Kuzov, bamper, disk, spoiler, faralar, salon va boshqa qismlarning alohida mesh/material nomlari;
- Har bir model uchun asset manifest va kamera/yoritish sozlamalari kerak.

`client/assets/models/` papkasi shu model fayllari uchun ajratilgan. Litsenziyasiz yoki noto‘g‘ri model fayllarini qo‘shmang.

## Saqlash va xavfsizlik
Ma'lumotlar `data/store.json` ichida lokal saqlanadi. Bu lokal prototip uchun qulay, ammo ko‘p foydalanuvchili production server uchun PostgreSQL, migratsiya, backup, HTTPS, CSRF himoyasi, email verification, password reset va kuzatiladigan session storage bilan almashtirish kerak.

`SESSION_SECRET` va `ADMIN_EMAIL` qiymatlarini production uchun `.env` orqali sozlang. Bu versiyada to‘lovlar, Google OAuth, email tasdiqlash va admin boshqaruv paneli yo‘q.

## Model qamrovi
Katalogdagi model nomlari tanlangan avtomobil oilalarini ko‘rsatadi; bu barcha ishlab chiqarilgan avlodlar, komplektatsiyalar va bozor variantlarining to‘liq rasmiy ro‘yxati emas. Ayrim quvvat/avlod ma'lumotlari bozor va model yiliga qarab farq qilishi mumkin.
