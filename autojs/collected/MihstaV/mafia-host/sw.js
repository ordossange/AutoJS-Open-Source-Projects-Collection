// Версию V и полный список файлов SHELL подставляет сборка (_build/build.js); здесь — для запуска исходника как есть
const V = 'mafia-src';
const SHELL = ['./', 'index.html', 'logic.js', 'app.js', 'cloud.js', 'features.js', 'auto.js', 'qrcode.js', 'manifest.webmanifest', 'icon-192.png', 'icon-512.png'];
self.addEventListener('install', e => { e.waitUntil((async () => { let cache; try { cache = await caches.open(V); } catch { return; } await cache.addAll(SHELL); })()); });
self.addEventListener('message', e => { if (e.data === 'ACTIVATE') self.skipWaiting(); });
self.addEventListener('activate', e => { e.waitUntil((async () => { try { const ks = await caches.keys(); await Promise.all(ks.filter(k => k.startsWith('mafia-') && k !== V).map(k => caches.delete(k))); } catch {} await self.clients.claim(); })()); });
self.addEventListener('fetch', e => {
  const req = e.request; if (req.method !== 'GET') return;
  const url = new URL(req.url);
  const scope = new URL('./', self.location.href);
  if (url.origin === location.origin && url.pathname === scope.pathname + 'viewer.webmanifest') {
    const space = url.searchParams.get('v');
    if (!space || !/^[a-zA-Z0-9_-]{1,120}$/.test(space)) { e.respondWith(new Response('Invalid viewer space', { status: 400 })); return; }
    const start = scope.pathname + '?v=' + encodeURIComponent(space);
    e.respondWith(new Response(JSON.stringify({ name: 'Мафия: игроки', short_name: 'Мафия', id: start, start_url: start, scope: scope.pathname, display: 'standalone', orientation: 'portrait', background_color: '#101a17', theme_color: '#101a17', lang: 'ru', icons: [{ src: scope.pathname + 'icon-192.png', sizes: '192x192', type: 'image/png', purpose: 'any' }, { src: scope.pathname + 'icon-512.png', sizes: '512x512', type: 'image/png', purpose: 'any maskable' }] }), { headers: { 'Content-Type': 'application/manifest+json', 'Cache-Control': 'no-store' } })); return;
  }
  if (url.origin === location.origin && url.pathname.startsWith(scope.pathname)) {
    // Одна активная версия оболочки: HTML и скрипты всегда из одного кэша.
    // Запросы с параметрами (не файлы оболочки) идут в сеть и не кэшируются.
    e.respondWith((async () => {
      try {
        const cache = await caches.open(V);
        const hit = req.mode === 'navigate'
          ? await cache.match(scope.href, { ignoreSearch: true }) || await cache.match('index.html', { ignoreSearch: true })
          : url.search ? null : await cache.match(req);
        // Cloudflare перенаправляет index.html на корень. Перенаправленный
        // ответ нельзя возвращать для navigation с redirect=manual.
        if (hit) return hit.redirected ? new Response(hit.body, { status: hit.status, statusText: hit.statusText, headers: hit.headers }) : hit;
      } catch {} // Ошибка хранилища не должна блокировать доступную сеть.
      try { const r = await fetch(req); if (r.ok && req.mode !== 'navigate' && r.type === 'basic' && !url.search) { const copy = r.clone(); caches.open(V).then(c => c.put(req, copy)).catch(() => {}); } return r; } catch {
        if (req.mode !== 'navigate') return Response.error();
        return new Response('<!doctype html><html lang="ru"><meta charset="utf-8"><meta name="viewport" content="width=device-width,initial-scale=1"><title>Мафия: нет подключения</title><body style="background:#101a17;color:#eee;font:16px system-ui;padding:24px"><h1>Не удалось загрузить приложение</h1><p>Проверьте подключение к интернету и повторите загрузку. Сохранённые партии не удалены.</p><button onclick="location.reload()" style="font:inherit;padding:12px">Повторить</button></body></html>', { status: 503, headers: { 'Content-Type': 'text/html; charset=utf-8', 'Cache-Control': 'no-store' } });
      }
    })());
  }
});
