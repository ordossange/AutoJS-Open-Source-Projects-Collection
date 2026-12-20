// Проверка напоминаний и общего графика без сети: база D1, Firebase и сервисы доставки уведомлений подставные.
// Запуск: node tools/test-social.mjs (входит в npm test)
import worker from '../src/index.js';

/* ---------- подставная база D1: понимает ровно те запросы, что есть в src/social.js ---------- */
const db = { subs: new Map(), rem: [], shares: new Map() };
function run(sql, a) {
  if (sql.startsWith('INSERT INTO push_subs')) { db.subs.set(a[0], { uid: a[0], endpoint: a[1], p256dh: a[2], auth: a[3] }); return {}; }
  if (sql === 'DELETE FROM push_subs WHERE uid=?') { db.subs.delete(a[0]); return {}; }
  if (sql === 'DELETE FROM reminders WHERE uid=?') { db.rem = db.rem.filter(r => r.uid !== a[0]); return {}; }
  if (sql.startsWith('INSERT INTO reminders')) { db.rem.push({ uid: a[0], at: a[1], title: a[2], body: a[3] }); return {}; }
  if (sql.startsWith('SELECT r.uid')) return { results: db.rem.filter(r => r.at <= a[0] && db.subs.has(r.uid)).sort((x, y) => x.at - y.at).map(r => ({ ...r, ...db.subs.get(r.uid) })) };
  if (sql === 'DELETE FROM reminders WHERE uid=? AND at=?') { db.rem = db.rem.filter(r => !(r.uid === a[0] && r.at === a[1])); return {}; }
  if (sql.startsWith('DELETE FROM reminders WHERE at<=?')) { db.rem = db.rem.filter(r => !(r.at <= a[0] && !db.subs.has(r.uid))); return {}; }
  if (sql === 'SELECT code FROM shares WHERE uid=?') return db.shares.get(a[0]) || null;
  if (sql.startsWith('INSERT INTO shares')) { db.shares.set(a[0], { code: a[1], data: a[2], updated: a[3] }); return {}; }
  if (sql === 'DELETE FROM shares WHERE uid=?') { db.shares.delete(a[0]); return {}; }
  if (sql === 'SELECT data,updated FROM shares WHERE code=?') { for (const s of db.shares.values()) if (s.code === a[0]) return s; return null; }
  throw new Error('неизвестный запрос: ' + sql);
}
const stmt = (sql, args = []) => ({ bind: (...b) => stmt(sql, b), run: async () => run(sql, args), all: async () => run(sql, args), first: async () => run(sql, args), sql, args });
const DB = { prepare: sql => stmt(sql), batch: async list => list.map(s => run(s.sql, s.args)) };

/* ---------- подставные Firebase и сервисы доставки ---------- */
const pushes = [];
globalThis.fetch = async (input, init = {}) => {
  const url = typeof input === 'string' ? input : input.url;
  if (url.includes('accounts:lookup')) {
    const t = JSON.parse(init.body).idToken;
    return t.startsWith('tok-') ? Response.json({ users: [{ localId: t.slice(4) }] }) : Response.json({ error: {} }, { status: 400 });
  }
  if (url.startsWith('https://fcm.googleapis.com/fcm/')) { pushes.push({ url, auth: init.headers.Authorization, len: init.body.length }); return new Response(null, { status: url.includes('gone') ? 410 : 201 }); }
  throw new Error('неожиданный запрос: ' + url);
};
const kv = new Map();
const kp = await crypto.subtle.generateKey({ name: 'ECDSA', namedCurve: 'P-256' }, true, ['sign', 'verify']);
const b64u = b => btoa(String.fromCharCode(...new Uint8Array(b))).replace(/\+/g, '-').replace(/\//g, '_').replace(/=+$/, '');
const env = {
  DB, FIREBASE_API_KEY: 'fb', ADMIN_KEY: 'test-admin-key-0123',
  VAPID_PUBLIC: b64u(await crypto.subtle.exportKey('raw', kp.publicKey)), VAPID_PRIVATE: (await crypto.subtle.exportKey('jwk', kp.privateKey)).d,
  KV: { get: async (k, t) => { const v = kv.get(k); return v === undefined ? null : t === 'json' ? JSON.parse(v) : v; }, put: async (k, v) => { kv.set(k, v); }, delete: async k => { kv.delete(k); } },
};
// ключи браузера-подписчика
const ua = await crypto.subtle.generateKey({ name: 'ECDH', namedCurve: 'P-256' }, true, ['deriveBits']);
const p256dh = b64u(await crypto.subtle.exportKey('raw', ua.publicKey)), auth = b64u(crypto.getRandomValues(new Uint8Array(16)));

let pass = 0, fail = 0;
const ok = (c, n) => { c ? pass++ : fail++; console.log((c ? '  ok   ' : '  FAIL ') + n); };
async function call(method, path, token, body) {
  const headers = {}; if (token) headers.Authorization = 'Bearer ' + token; if (body) headers['Content-Type'] = 'application/json';
  const r = await worker.fetch(new Request('https://ai.test' + path, { method, headers, body: body ? JSON.stringify(body) : undefined }), env);
  return { status: r.status, j: await r.json() };
}
const grant = uid => call('POST', '/admin/grant', null, undefined).then(() => worker.fetch(new Request('https://ai.test/admin/grant', { method: 'POST', headers: { 'X-Admin-Key': 'test-admin-key-0123', 'Content-Type': 'application/json' }, body: JSON.stringify({ uid, plan: 'quarter' }) }), env));
const sub = (tok, endpoint = 'https://fcm.googleapis.com/fcm/send/abc') => call('POST', '/push/sub', tok, { endpoint, keys: { p256dh, auth } });

console.log('напоминания');
let r = await call('GET', '/push/key');
ok(r.j.key === env.VAPID_PUBLIC, 'открытый ключ для подписки выдаётся');
r = await sub('tok-ann111');
ok(r.status === 402, 'без подписки PRO уведомления не включаются');
await grant('ann111');
r = await call('POST', '/push/sub', 'tok-ann111', { endpoint: 'http://evil', keys: { p256dh, auth } });
ok(r.status === 400, 'адрес доставки не по https не принимается');
for (const ep of ['https://evil.example/collect/abcdef', 'https://169.254.169.254/latest/meta-data', 'https://fcm.googleapis.com.evil.example/x/abcdef', 'https://user:pass@fcm.googleapis.com/fcm/send/abc', 'https://fcm.googleapis.com:8443/fcm/send/abc']) {
  r = await call('POST', '/push/sub', 'tok-ann111', { endpoint: ep, keys: { p256dh, auth } });
  ok(r.status === 400 && !db.subs.has('ann111'), 'чужой адрес доставки не принимается: ' + ep.slice(8, 40));
}
r = await sub('tok-ann111');
ok(r.status === 200 && db.subs.has('ann111'), 'подписка на уведомления сохранена');
const now = Date.now();
r = await call('POST', '/push/schedule', 'tok-ann111', { items: [
  { at: now + 3600e3, title: 'Смена завтра', body: 'Завтра: Ночь 19:00–07:00' },
  { at: now + 2 * 864e5, title: 'Смена завтра', body: 'Завтра: День' },
  { at: now - 1000, title: 'прошлое', body: '' },
  { at: now + 90 * 864e5, title: 'слишком далеко', body: '' },
] });
ok(r.status === 200 && r.j.count === 2 && db.rem.length === 2, 'в расписание попали только будущие и не дальше 40 дней');
r = await call('POST', '/push/schedule', 'tok-ann111', { items: [{ at: now + 7200e3, title: 'Смена завтра', body: 'Завтра: День' }] });
ok(db.rem.length === 1 && db.rem[0].at === now + 7200e3, 'новое расписание заменяет прежнее');
// время напоминания пришло
db.rem[0].at = Date.now() - 1000;
await worker.scheduled({}, env, {});
ok(pushes.length === 1 && pushes[0].auth.startsWith('vapid t=') && pushes[0].len > 100, 'напоминание отправлено, с подписью и зашифрованным текстом');
ok(db.rem.length === 0, 'отправленное удалено из расписания');
// просроченное больше чем на 6 часов не шлётся
await call('POST', '/push/schedule', 'tok-ann111', { items: [{ at: now + 3600e3, title: 'x', body: '' }] });
db.rem[0].at = Date.now() - 7 * 3600e3;
await worker.scheduled({}, env, {});
ok(pushes.length === 1 && db.rem.length === 0, 'давно просроченное не отправляется, но убирается');
// подписка закончилась
await call('POST', '/push/schedule', 'tok-ann111', { items: [{ at: now + 3600e3, title: 'x', body: '' }] });
db.rem[0].at = Date.now() - 1000;
kv.set('sub:ann111', JSON.stringify({ until: Date.now() - 1, plan: 'quarter', trialUsed: true }));
await worker.scheduled({}, env, {});
ok(pushes.length === 1, 'после окончания подписки напоминания не приходят');
// браузер отписался (сервис отвечает 410)
await grant('bob222');
await sub('tok-bob222', 'https://fcm.googleapis.com/fcm/send/gone');
await call('POST', '/push/schedule', 'tok-bob222', { items: [{ at: now + 3600e3, title: 'x', body: '' }] });
db.rem.find(x => x.uid === 'bob222').at = Date.now() - 1000;
await worker.scheduled({}, env, {});
ok(!db.subs.has('bob222'), 'исчезнувшая подписка браузера удаляется');
r = await call('POST', '/push/off', 'tok-ann111');
ok(r.status === 200 && !db.subs.has('ann111'), 'выключение убирает подписку и расписание');

console.log('общий график');
const data = { v: 1, n: 'Аня', b: '2026-10-01', t: [['День', 'Д', '#e08a00', '07:00', '19:00', 1]], d: [[0, 0], [1, 0]] };
r = await call('POST', '/share', 'tok-cat333', { data });
ok(r.status === 402, 'опубликовать график без подписки нельзя');
await grant('cat333');
r = await call('POST', '/share', 'tok-cat333', { data: { v: 2 } });
ok(r.status === 400, 'чужой формат не принимается');
r = await call('POST', '/share', 'tok-cat333', { data });
const code = r.j.code;
ok(r.status === 200 && /^[a-z0-9]{10}$/.test(code), 'график опубликован, выдан код');
r = await call('GET', '/share/' + code);
ok(r.status === 200 && r.j.data.n === 'Аня' && r.j.data.d.length === 2, 'по коду график читается без входа');
r = await call('POST', '/share', 'tok-cat333', { data: { ...data, d: [[0, 0], [1, 0], [5, 0]] } });
ok(r.j.code === code, 'при обновлении код не меняется');
r = await call('GET', '/share/' + code);
ok(r.j.data.d.length === 3, 'друзья видят обновлённый график');
r = await call('GET', '/share/nope');
ok(r.status === 404, 'несуществующий код — 404');
r = await call('POST', '/share', 'tok-cat333', { data: { ...data, d: Array.from({ length: 4000 }, (_, i) => [i, 0]) } });
ok(r.status === 400, 'слишком большой график не принимается');
r = await call('POST', '/share/off', 'tok-cat333');
r = await call('GET', '/share/' + code);
ok(r.status === 404, 'после выключения график по коду недоступен');

console.log('удаление аккаунта');
await grant('del999');
await sub('tok-del999');
await call('POST', '/push/schedule', 'tok-del999', { items: [{ at: Date.now() + 3600e3, title: 'x', body: 'y' }] });
await call('POST', '/share', 'tok-del999', { data });
ok(db.subs.has('del999') && db.shares.has('del999') && kv.has('sub:del999'), 'до удаления данные есть');
r = await call('POST', '/account/delete', null);
ok(r.status === 401, 'удаление без входа не работает');
r = await call('POST', '/account/delete', 'tok-del999');
ok(r.status === 200 && !db.subs.has('del999') && !db.shares.has('del999') && !db.rem.some(x => x.uid === 'del999') && !kv.has('sub:del999') && !kv.has('use:del999'), 'удаление стирает подписку, счётчики, напоминания и общий график');
ok(kv.has('sub:ann111') && kv.has('sub:cat333'), 'чужие данные при этом не тронуты');

console.log(`\nитог: ${pass} прошло, ${fail} не прошло`);
process.exit(fail ? 1 : 0);
