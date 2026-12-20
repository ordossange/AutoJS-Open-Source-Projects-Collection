// Кэширует приложение, чтобы оно работало без интернета.
// Сначала всегда пробуем сеть (свежая версия), а кэш — запасной вариант, когда интернета нет.
const CACHE = 'shifts-v110';
const FONTS = 'shifts-fonts';   // шрифты (Google Fonts) живут отдельно и не стираются при обновлении версии
const ASSETS = [
  './',
  './index.html',
  './manifest.webmanifest',
  './icon-192.png',
  './icon-512.png',
  './apple-touch-icon.png',
  './css/base.css',
  './css/components.css',
  './css/screens.css',
  './js/i18n.js',
  './js/lang/ru.js',
  './js/lang/uk.js',
  './js/lang/sk.js',
  './js/lang/en.js',
  './js/lang/cs.js',
  './js/lang/pl.js',
  './js/lang/de.js',
  './js/lang/hu.js',
  './js/lang.js',
  './js/core.js',
  './js/calendar.js',
  './js/command.js',
  './js/day.js',
  './js/summary.js',
  './js/stats.js',
  './js/brigade.js',
  './js/settings.js',
  './js/pay.js',
  './js/cloud-config.js',
  './js/account.js',
  './js/ai-auto.js',
  './js/social.js',
  './js/start.js'
];

self.addEventListener('install', e => {
  e.waitUntil(caches.open(CACHE).then(c => c.addAll(ASSETS.map(a => new Request(a, { cache: 'reload' })))));
  self.skipWaiting();
});

self.addEventListener('activate', e => {
  e.waitUntil(
    caches.keys()
      .then(keys => Promise.all(keys.filter(k => k !== CACHE && k !== FONTS).map(k => caches.delete(k))))
      .then(() => self.clients.claim())
  );
});

// напоминание с сервера (Web Push): показываем его, даже когда приложение закрыто
self.addEventListener('push', e => {
  let d = {};
  try { d = e.data ? e.data.json() : {}; } catch {}
  e.waitUntil(self.registration.showNotification(d.title || 'Мои смены', { body: d.body || '', icon: './icon-192.png', badge: './icon-192.png', tag: d.tag || 'shift' }));
});

// нажатие на системное уведомление открывает приложение
self.addEventListener('notificationclick', e => {
  e.notification.close();
  e.waitUntil(clients.matchAll({ type: 'window' }).then(list => list.length ? list[0].focus() : clients.openWindow('./')));
});

self.addEventListener('fetch', e => {
  if (e.request.method !== 'GET') return;
  const url = new URL(e.request.url);
  // шрифты: отдаём из кэша сразу и обновляем в фоне, чтобы вид на телефоне не менялся без интернета
  if (url.hostname === 'fonts.googleapis.com' || url.hostname === 'fonts.gstatic.com') {
    e.respondWith(caches.open(FONTS).then(async c => {
      const hit = await c.match(e.request);
      const net = fetch(e.request).then(r => { if (r.ok || r.type === 'opaque') c.put(e.request, r.clone()); return r; }).catch(() => hit);
      return hit || net;
    }));
    return;
  }
  if (url.origin !== location.origin) return;   // запросы к облаку (аккаунт, синхронизация) не кэшируем
  e.respondWith(
    // cache:'no-cache' — не доверять HTTP-кэшу браузера, всегда сверяться с сервером
    fetch(e.request, { cache: 'no-cache' }).then(r => {
      if (r.ok) { const copy = r.clone(); caches.open(CACHE).then(c => c.put(e.request, copy)); }
      return r;
    }).catch(() => caches.match(e.request, { ignoreSearch: true }))
  );
});
