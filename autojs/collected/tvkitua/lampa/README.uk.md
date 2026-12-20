# Модульний завантажувач плагінів Lampa (GitHub Pages)

*English documentation: [README.md](README.md)*

Готовий модульний набір скриптів авто-завантаження для **Lampa**, який працює **24/7 через безкоштовний GitHub Pages** (незалежно від того, чи увімкнений ноутбук або Home Assistant), підходить для телевізорів **різного віку** й орієнтований на **безкоштовні плагіни без обов'язкової реєстрації з пріоритетом української озвучки**.

---

## 1. Який файл для чого призначений

| Файл | Кому підходить | Що робить |
|---|---|---|
| [`auto.js`](auto.js) | **Універсальний (рекомендовано)** | Розумний роутер на строгому ES5: визначає вік браузера ТВ (`User-Agent` + підтримка ES2019-ES2021) і сам завантажує **`lite.js`** на старі ТВ (наприклад, Samsung 2016) або **`full.js`** на нові ТВ / Android TV / ПК / телефони. |
| [`lite.js`](lite.js) | **Старі Smart TV** *(Samsung Tizen 2.4-4.x, старі LG webOS, NetCast)* | Одноразово вимикає важкі анімації й блюр, зменшує постери до `w200`, вмикає українську мову й завантажує модулі `online` та `ui-lite` (**5 легких ES5-плагінів**). |
| [`full.js`](full.js) | **Нові Smart TV (2020+), Android TV, Google TV, ПК, телефони** | Зберігає плавні анімації (`w300`, укр. мова) і підключає модулі `online`, `ui-lite`, `ui-full` та `tv` (**11 плагінів**). |
| [`torrents.js`](torrents.js) | **Додатковий модуль для TorrServer** *(ставиться другим рядком поверх базового профілю)* | Підключає `modules/torrents.js`: розблоковує вкладку торрентів, додає перемикач парсерів Jacred, перевірку аудіодоріжок/кодеків через `ffprobe` TorrServer і сортування роздач. |

Спільний код завантаження винесено у [`core/loader.js`](core/loader.js), а списки плагінів розділено за призначенням у папці `modules/` (`online.js`, `ui-lite.js`, `ui-full.js`, `tv.js`, `torrents.js`).

---

## 2. Склад плагінів і перевірка сумісності

Усі плагіни перевірені на доступність (`HTTP 200 OK`) і сумісність із браузером **Samsung UE43KU6000 (Tizen 2.4)**:

| Плагін / URL | Модуль | Синтаксис | Призначення |
|---|---|---|---|
| `https://uakino.ofreshofresh.workers.dev/uakino.js` *(UAKino)* | `online` | ES5 | Український онлайн-балансер (заміна закритого BanderaOnline). |
| `https://films.aartzz.pp.ua/l` *(UAFilms)* | `online` | ES5 | Український онлайн-балансер (заміна закритого BanderaOnline). |
| `https://nb557.github.io/plugins/online_mod.js` *(Online_Mod)* | `online` | ES5 | Резервні балансери: `HDRezka`, `Collaps`, `Alloha`, `Kodik`, `Filmix`, `Lumex`, `Vibix`. |
| `https://lampame.github.io/main/n.js` *(Nightingale)* | `ui-lite` | ES5 | Бейдж української озвучки на картках. |
| `https://nb557.github.io/plugins/rating.js` *(Rating)* | `ui-lite` | ES5 | Оцінки IMDb / TMDB на картках. |
| `https://mastermagic98.github.io/l_plugins/se.js` | `ui-lite` | ES5 | Статус серіалу та кількість епізодів. |
| `https://mastermagic98.github.io/l_plugins/cat_ua.js` | `ui-lite` | ES5 | Розділ «Фільмотека» з каталогом українського контенту. |
| `https://mastermagic98.github.io/l_plugins/logo_title.js` | `ui-lite` | ES5 | Графічні логотипи замість текстового заголовка. |
| `https://mastermagic98.github.io/l_plugins/hide_menu.js` | `ui-lite` | ES5 | Налаштування приховування зайвих пунктів лівого меню. |
| `https://mastermagic98.github.io/l_plugins/subtitles.js` | `ui-full` | **Тільки ES6+** | Субтитри OpenSubtitles v3 із пріоритетом укр. мови. Ізольовано у `ui-full`, щоб не ламати Tizen 2.4. |
| `https://lampame.github.io/main/timdb.js` *(IMDb Trailers)* | `ui-full` | ES5 | Стрічка трендових трейлерів із IMDb. |
| `https://lampame.github.io/main/cw.js` *(CommunityWatches)* | `ui-full` | ES5 | Добірки «Топ тижня» та «Сховані геми». |
| `https://lampame.github.io/main/ttv.js` *(TryzubTV)* | `tv` | ES5 | Українські ТБ-канали. |
| `https://nb557.github.io/plugins/etor.js` | `torrents` | ES5 | Розблоковує розділ торрентів у Lampa. |
| `https://lampame.github.io/main/pubtorr.js` *(PubTorr)* | `torrents` | ES5 | Перемикач робочих публічних парсерів Jacred. |
| `https://lampame.github.io/main/tstracks.js` *(TS Tracks Probe)* | `torrents` | ES5 | Перевірка аудіодоріжок і кодеків через `ffprobe` TorrServer до запуску відео. |
| `https://darknotevil.github.io/lampa-plugins-collection/torrents.js` | `torrents` | ES5 | Сортування роздач «якість + роздаючі» та швидкі фільтри. |

Опційні перевірені плагіни залишені закоментованими (`//`) у файлах `modules/ui-lite.js`, `modules/ui-full.js` та `modules/torrents.js`.

---

## 3. Як викласти на GitHub Pages

1. Створіть **Public** репозиторій (на безкоштовному тарифі GitHub Free **GitHub Pages працює лише для Public-репозиторіїв** — ніколи не додавайте у файли паролі, токени чи приватні IP).
2. Надішліть локальні коміти у гілку `main`.
3. Відкрийте **Settings -> Pages**:
   - **Source:** `Deploy from a branch`
   - **Branch:** `main`, папка `/ (root)` -> **Save**.
4. За 1-2 хвилини перевірте відкриття посилань у браузері:
   - `https://<логін-або-org>.github.io/<репо>/auto.js`
   - `https://<логін-або-org>.github.io/<репо>/torrents.js`
5. На телевізорі в **Lampa -> Налаштування -> Розширення -> Додати плагін** пропишіть `.../auto.js` (і за наявності TorrServer — другим пунктом `.../torrents.js`).

---

## 4. Як додавати або прибирати плагіни з браузера

1. Відкрийте потрібний файл у папці `modules/` на GitHub (наприклад, `modules/online.js` або `modules/ui-full.js`).
2. Натисніть **Edit this file**.
3. Відредагуйте масив `var plugins = [ ... ];`:
   - Між кожними двома активними рядками має стояти кома `,`, а після останнього активного рядка перед `];` кома не потрібна.
   - Для `modules/online.js`, `modules/ui-lite.js`, `modules/tv.js` та `modules/torrents.js` додавайте лише ES5-сумісні плагіни, щоб не зламати старі телевізори Samsung Tizen 2.4.
4. Натисніть **Commit changes**, зачекайте 1-2 хвилини й перезапустіть Lampa на телевізорі.

---

## 5. Пам'ятка кодеків для Samsung UE43KU6000 (2016, Tizen 2.4)

- **Обирайте:** `1080p` або `4K SDR` / `4K HDR10` у форматах `H.264 (AVC)` або `HEVC (H.265)`.
- **Аудіодоріжка:** `AC3`, `EAC3 (Dolby Digital Plus)`, `AAC`, `MP3`.
- **Уникайте:** `Dolby Vision (DV)` (рожево-зелена картинка), `AV1` (не відтворюється), `DTS` / `TrueHD` (відео без звуку).
