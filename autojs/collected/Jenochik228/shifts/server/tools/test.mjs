// Проверка сервера без сети: Firebase и нейросеть подставные, хранилище — в памяти. Запуск: npm test
import worker from '../src/index.js';

/* ---------- подставные Firebase и нейросеть ---------- */
const calls = [];
let aiMode = 'ok', aiMonths = ['2026-07', '2026-08', '2026-09'];
const realFetch = globalThis.fetch;
globalThis.fetch = async (input, init = {}) => {
  const url = typeof input === 'string' ? input : input.url;
  const bodyText = init.body ? String(init.body) : (typeof input !== 'string' && input.body ? await input.clone().text() : '');
  if (url.includes('accounts:lookup')) {
    const t = JSON.parse(bodyText).idToken;
    return t.startsWith('tok-') ? Response.json({ users: [{ localId: t.slice(4) }] }) : Response.json({ error: { message: 'INVALID_ID_TOKEN' } }, { status: 400 });
  }
  if (url.includes('/v1/messages')) {
    const b = JSON.parse(bodyText);
    const headers = new Headers(init.headers || (typeof input !== 'string' ? input.headers : undefined));
    calls.push({ model: b.model, images: b.messages[0].content.filter(c => c.type === 'image').length, effort: b.output_config && b.output_config.effort,
      fallbacks: b.fallbacks, beta: headers.get('anthropic-beta'), key: headers.get('x-api-key'), text: b.messages[0].content.at(-1).text, maxTokens: b.max_tokens });
    if (aiMode === 'down') return Response.json({ type: 'error', error: { type: 'api_error', message: 'boom' } }, { status: 500 });
    const stop = aiMode === 'refusal' ? 'refusal' : 'end_turn';
    const out = aiMode === 'refusal' ? [] : [{ type: 'text', text: 'Here you go:\n' + JSON.stringify({ app: 'shiftcal-payslip', v: 2, month: aiMonths.at(-1), gross: 1500, net: 1150, ...(b.messages[0].content.at(-1).text.includes('slipMonths') ? { slipMonths: aiMonths.slice(-b.messages[0].content.filter(c => c.type === 'image').length) } : {}) }) }];
    return Response.json({ id: 'msg_1', type: 'message', role: 'assistant', model: b.model, content: out, stop_reason: stop, stop_sequence: null, usage: { input_tokens: 9000, output_tokens: 1200 } });
  }
  return realFetch(input, init);
};
const store = new Map();
const env = {
  FIREBASE_API_KEY: 'fb', ANTHROPIC_API_KEY: 'sk-test', ADMIN_KEY: 'test-admin-key-0123', SETUP_LIMIT: '1', QUARTER_TUNES: '2', TRIAL_TUNES: '1', JOB_LIMIT: '1', SETUP_TRIES: '2', QUARTER_EXPLAIN: '2', TRIAL_EXPLAIN: '1',
  KV: { get: async (k, t) => { const v = store.get(k); return v === undefined ? null : t === 'json' ? JSON.parse(v) : v; }, put: async (k, v) => { store.set(k, v); } },
};

/* ---------- помощники ---------- */
let pass = 0, fail = 0;
const ok = (c, name) => { c ? pass++ : fail++; console.log((c ? '  ok   ' : '  FAIL ') + name); };
const img = { type: 'image/jpeg', data: 'QUJD' };
async function call(method, path, { token, body, admin, origin, len } = {}) {
  const headers = {};
  if (origin) headers.Origin = origin;
  if (len) headers['Content-Length'] = String(len);
  if (token) headers.Authorization = 'Bearer ' + token;
  if (admin) headers['X-Admin-Key'] = admin;
  if (body) headers['Content-Type'] = 'application/json';
  const r = await worker.fetch(new Request('https://ai.test' + path, { method, headers, body: body ? JSON.stringify(body) : undefined }), env);
  return { status: r.status, cors: r.headers.get('Access-Control-Allow-Origin'), j: r.status === 204 ? null : await r.json() };
}
const setup = (token, n = 3, newJob) => call('POST', '/analyze', { token, body: { kind: 'setup', newJob, images: Array(n).fill(img) } });
const tune = (token, n = 1) => call('POST', '/analyze', { token, body: { kind: 'tune', images: Array(n).fill(img) } });

console.log('вход');
let r = await call('GET', '/me');
ok(r.status === 401 && r.j.error === 'AUTH', 'без пропуска не пускает');
r = await call('GET', '/me', { token: 'bad' });
ok(r.status === 401, 'чужой пропуск не пускает');
r = await call('OPTIONS', '/analyze');
ok(r.status === 204 && !r.cors, 'запрос без сайта-источника (приложение): CORS не нужен');
r = await call('OPTIONS', '/analyze', { origin: 'https://shifts.jenochik-shifts.workers.dev' });
ok(r.status === 204 && r.cors === 'https://shifts.jenochik-shifts.workers.dev', 'свой сайт: браузерная проверка CORS проходит');
r = await call('OPTIONS', '/analyze', { origin: 'https://evil.example' });
ok(r.status === 204 && !r.cors, 'чужой сайт: браузер не получит доступ');
r = await call('POST', '/analyze', { token: 'tok-alice', body: { kind: 'tune', images: [] }, len: 99_000_000 });
ok(r.status === 413, 'слишком большой запрос не читается');
r = await call('POST', '/admin/grant', { admin: 'test-admin-key-0124', body: { uid: 'alice1', days: 1 } });
ok(r.status === 401, 'неверный пароль администратора не подходит');
r = await call('POST', '/admin/grant', { body: { uid: 'alice1', days: 1 } });
ok(r.status === 401, 'без пароля администратора не пускает');

console.log('без подписки');
r = await call('GET', '/me', { token: 'tok-alice' });
ok(r.status === 200 && !r.j.active && r.j.setupLeft === 0, 'статус: не активна');
r = await setup('tok-alice');
ok(r.status === 402 && r.j.error === 'SUB' && !calls.length, 'разбор отклонён, нейросеть не вызвана');

console.log('выдача подписки');
r = await call('POST', '/admin/grant', { admin: 'nope', body: { uid: 'alice1', days: 183 } });
ok(r.status === 401, 'без админ-ключа нельзя');
r = await call('POST', '/admin/grant', { admin: 'test-admin-key-0123', body: { uid: 'alice1', days: 183 } });
const half = r.j.until - Date.now();
ok(r.status === 200 && half > 182 * 864e5 && half < 184 * 864e5, 'подписка на полгода выдана');
r = await call('GET', '/me', { token: 'tok-alice1' });
ok(r.j.active && r.j.setupLeft === 1 && r.j.tuneLeft === 2 && r.j.jobLeft === 0 && !r.j.done, 'статус: одна настройка, смена работы пока закрыта');

console.log('настройка по 3 листам — один раз');
r = await tune('tok-alice1');
ok(r.status === 409 && r.j.error === 'SETUP_FIRST', 'поднастройка до первой настройки закрыта');
r = await setup('tok-alice1', 1, true);
ok(r.status === 409 && r.j.error === 'SETUP_FIRST', 'смена работы до первой настройки закрыта');
r = await setup('tok-alice1', 2);
ok(r.status === 400 && !calls.length, 'два листа вместо трёх не принимаются');
r = await setup('tok-alice1');
const c1 = calls.at(-1);
ok(r.status === 200 && r.j.text.includes('slipMonths') && r.j.done && r.j.setupLeft === 0 && r.j.jobLeft === 1, 'настройка засчитана, больше обычных настроек нет');
ok(c1.model === 'claude-opus-5-5' && c1.images === 3 && c1.effort === 'high', 'самая точная модель, 3 фото, высокая тщательность');
ok(c1.fallbacks === 'default' && c1.beta.includes('server-side-fallback-2026-07-01') && c1.key === 'sk-test', 'запасная модель включена, ключ с сервера');
ok(c1.text.includes('výplatná páska') && c1.text.includes('exactly 3 payslips'), 'промпт приложения + правила для трёх листов');
let before = calls.length;
r = await setup('tok-alice1');
ok(r.status === 429 && r.j.error === 'LIMIT' && calls.length === before, 'вторая обычная настройка закрыта');

console.log('поднастройка по 1 листу');
r = await tune('tok-alice1', 2);
ok(r.status === 400, 'больше одного фото не принимается');
r = await tune('tok-alice1');
const c2 = calls.at(-1);
ok(r.status === 200 && r.j.tuneLeft === 1, 'ответ получен, счётчик уменьшился');
ok(c2.model === 'claude-haiku-4-5' && c2.images === 1 && c2.effort === undefined && c2.fallbacks === undefined, 'дешёвая модель, 1 фото, без лишних параметров');
r = await tune('tok-alice1');
before = calls.length;
r = await tune('tok-alice1');
ok(r.status === 429 && r.j.error === 'LIMIT' && calls.length === before, 'сверх лимита нейросеть не вызывается');

console.log('смена работы');
r = await setup('tok-alice1', 1, true);
const c3 = calls.at(-1);
ok(r.status === 200 && c3.model === 'claude-opus-5-5' && c3.images === 1 && c3.text.includes('exactly 1 payslip.'), 'новая настройка по одному листу на точной модели');
ok(r.j.jobLeft === 0 && r.j.tuneLeft === 2 && r.j.done, 'смена работы потрачена, поднастройки начались с нуля');
before = calls.length;
r = await setup('tok-alice1', 2, true);
ok(r.status === 429 && calls.length === before, 'вторая смена работы за период закрыта');

console.log('листы не за разные месяцы');
aiMonths = ['2026-08', '2026-08', '2026-09'];
await call('POST', '/admin/grant', { admin: 'test-admin-key-0123', body: { uid: 'bob123', days: 183 } });
r = await setup('tok-bob123');
ok(r.status === 422 && r.j.error === 'MONTHS' && r.j.months.length === 3, 'ошибка с перечнем месяцев');
ok(r.j.setupLeft === 1 && !r.j.done, 'настройка не потрачена: можно загрузить листы заново');
r = await setup('tok-bob123');
ok(r.status === 422 && r.j.setupLeft === 0, 'после двух ошибок подряд настройка закрывается (каждая стоит денег)');
before = calls.length;
r = await setup('tok-bob123');
ok(r.status === 429 && calls.length === before, 'дальше нейросеть не вызывается');
aiMonths = ['2026-07', '2026-08', '2026-09'];

console.log('сбои нейросети');
await call('POST', '/admin/grant', { admin: 'test-admin-key-0123', body: { uid: 'carol1', days: 183 } });
aiMode = 'down';
r = await setup('tok-carol1');
ok(r.status === 502 && r.j.error === 'AI', 'сбой нейросети — понятная ошибка');
r = await call('GET', '/me', { token: 'tok-carol1' });
ok(r.j.setupLeft === 1, 'попытка возвращена');
aiMode = 'refusal';
r = await setup('tok-carol1');
ok(r.status === 422 && r.j.error === 'REFUSED', 'отказ модели — понятная ошибка');
r = await call('GET', '/me', { token: 'tok-carol1' });
ok(r.j.setupLeft === 1, 'попытка возвращена');
aiMode = 'ok';

console.log('продление');
r = await call('POST', '/admin/grant', { admin: 'test-admin-key-0123', body: { uid: 'alice1', days: 183 } });
ok(r.j.until - Date.now() > 365 * 864e5, 'продление прибавляется к остатку');
r = await call('GET', '/me', { token: 'tok-alice1' });
ok(r.j.setupLeft === 0 && r.j.tuneLeft === 2 && r.j.jobLeft === 1 && r.j.done, 'новый период: поднастройки и смена работы снова доступны, обычная настройка уже сделана');

console.log('пробный месяц');
r = await call('POST', '/admin/grant', { admin: 'test-admin-key-0123', body: { uid: 'dave12', plan: 'trial' } });
ok(r.status === 200 && r.j.plan === 'trial' && Math.abs(r.j.until - Date.now() - 30 * 864e5) < 864e5, 'пробный месяц выдан на 30 дней');
r = await call('GET', '/me', { token: 'tok-dave12' });
ok(r.j.plan === 'trial' && r.j.trialUsed && r.j.setupLeft === 1 && r.j.tuneLeft === 1, 'в пробном: настройка и одна поднастройка');
await setup('tok-dave12');
r = await call('GET', '/me', { token: 'tok-dave12' });
ok(r.j.done && r.j.jobLeft === 0, 'смены работы в пробном месяце нет');
r = await call('POST', '/admin/grant', { admin: 'test-admin-key-0123', body: { uid: 'dave12', plan: 'trial' } });
ok(r.status === 409 && r.j.error === 'TRIAL_USED', 'второй пробный месяц не выдаётся');
r = await call('POST', '/admin/grant', { admin: 'test-admin-key-0123', body: { uid: 'alice1', plan: 'trial' } });
ok(r.status === 409, 'пробный не выдаётся тому, у кого уже была подписка');
r = await call('POST', '/admin/grant', { admin: 'test-admin-key-0123', body: { uid: 'dave12', plan: 'quarter' } });
ok(r.status === 200 && r.j.plan === 'quarter' && r.j.until - Date.now() > 120 * 864e5, 'три месяца прибавляются к пробному');
r = await call('GET', '/me', { token: 'tok-dave12' });
ok(r.j.plan === 'quarter' && r.j.tuneLeft === 2 && r.j.jobLeft === 1 && r.j.done, 'после пробного: лимиты трёх месяцев, настройка помнится');
r = await call('GET', '/me', { token: 'tok-erin123' });
ok(!r.j.trialUsed && !r.j.active, 'новичку пробный месяц ещё положен');
r = await call('POST', '/admin/grant', { admin: 'test-admin-key-0123', body: { uid: 'erin123', plan: 'year' } });
ok(r.status === 400, 'неизвестный тариф не принимается');
console.log('точная дата и отключение');
r = await call('POST', '/admin/set', { admin: 'nope', body: { uid: 'dave12', until: '2027-01-31' } });
ok(r.status === 401, 'без админ-ключа нельзя');
r = await call('POST', '/admin/set', { admin: 'test-admin-key-0123', body: { uid: 'dave12', until: '2027-01-31' } });
ok(r.status === 200 && r.j.untilText.startsWith('2027-01-31T23:59') && r.j.plan === 'quarter', 'дата окончания поставлена, тариф прежний');
r = await call('GET', '/me', { token: 'tok-dave12' });
ok(r.j.active && new Date(r.j.until).toISOString().startsWith('2027-01-31'), 'приложение видит новую дату');
r = await call('POST', '/admin/set', { admin: 'test-admin-key-0123', body: { uid: 'dave12', until: '31.01.2027' } });
ok(r.status === 400, 'дата не в формате ГГГГ-ММ-ДД не принимается');
r = await call('POST', '/admin/set', { admin: 'test-admin-key-0123', body: { uid: 'dave12', until: 0 } });
ok(r.status === 200 && r.j.until === 0, 'подписка отключена');
r = await call('GET', '/me', { token: 'tok-dave12' });
ok(!r.j.active && r.j.trialUsed, 'не активна, пробный повторно не положен');
r = await call('POST', '/admin/grant', { admin: 'test-admin-key-0123', body: { uid: 'dave12', plan: 'trial' } });
ok(r.status === 409, 'после отключения пробный месяц не выдаётся');
console.log('почему не совпало');
await call('POST', '/admin/grant', { admin: 'test-admin-key-0123', body: { uid: 'frank1', plan: 'quarter' } });
const calc = { month: '2026-09', actualNet: 1050, net: 1078.91, gross: 1385 };
const explain = (n = 1, body = {}) => call('POST', '/analyze', { token: 'tok-frank1', body: { kind: 'explain', images: Array(n).fill(img), calc, lang: 'ru', ...body } });
r = await call('GET', '/me', { token: 'tok-frank1' });
ok(r.j.explainLeft === 2, 'за 3 месяца даётся свой лимит вопросов');
r = await explain(1, { calc: undefined });
ok(r.status === 400, 'без расчёта приложения вопрос не принимается');
r = await explain(2);
ok(r.status === 400, 'больше одного фото не принимается');
r = await explain();
const c4 = calls.at(-1);
ok(r.status === 200 && r.j.explainLeft === 1 && r.j.tuneLeft === 2, 'ответ получен, тратится вопрос, а не поднастройка');
ok(c4.model === 'claude-haiku-4-5' && c4.images === 1 && c4.maxTokens === 1500, 'дешёвая модель, 1 фото, короткий ответ');
ok(c4.text.includes('Russian') && c4.text.includes('"actualNet":1050') && !c4.text.includes('slipMonths'), 'язык ответа и расчёт приложения в запросе');
await explain();
const n0 = calls.length;
r = await explain();
ok(r.status === 429 && calls.length === n0, 'сверх лимита нейросеть не вызывается');
console.log(`\nитог: ${pass} прошло, ${fail} не прошло`);
process.exit(fail ? 1 : 0);
