'use strict';
/* Сохранность, состояние, личный экран, офлайн-данные и публикация. */
const copyJSON = x => JSON.parse(JSON.stringify(x));
const jsonBytes = x => new TextEncoder().encode(JSON.stringify(x)).length;
const photoHashes = new WeakMap();
function photoVersion(p) { if (!p.photoSrc) return p.photo ? p.photoRef || '' : ''; const hit = photoHashes.get(p); if (hit && hit.src === p.photoSrc) return hit.hash; const hash = syncHash(p.photoSrc).replace('.', '-'); photoHashes.set(p, {src:p.photoSrc, hash}); return hash; }
function publicationContext() {
  const settings=syncHash(D.modes),old=U.publicResults,results=new Map(),games=Object.values(D.games);
  if(old&&old.settings===settings)for(const g of games){const hit=old.rows.get(g);if(hit&&hit.updated===g.updated)results.set(g,hit.R);}
  return {games,results,settings};
}
function rememberPublication(ctx) {U.publicResults={settings:ctx.settings,rows:new Map([...ctx.results].map(([g,R])=>[g,{updated:g.updated,R}]))};}
function publicScope() {
  const ev=Object.values(D.evenings).filter(e=>e.games.length||e.explicit).sort((a,b)=>b.created-a.created)[0]||evening();
  const current=ev&&eveningGames(ev).sort((a,b)=>b.num-a.num||b.created-a.created)[0]||null;
  return {ev,game:current};
}
// Список партий вечера собирается из самих партий. Если два стола одновременно завели партию с одним номером,
// номер меняет та партия, что создана позже, — и только на телефоне, который её ведёт
function repairEveningLinks() {
  const by = {}; for (const g of Object.values(D.games)) (by[g.evening] = by[g.evening] || []).push(g);
  const order = (a, b) => (a.created || 0) - (b.created || 0) || (a.id < b.id ? -1 : 1);
  for (const ev of Object.values(D.evenings)) {
    const list = (by[ev.id] || []).slice().sort(order), seen = new Set();
    const taken = new Set([...list.map(g => g.num), ...Object.values(D.trash || {}).map(t => t.game).filter(g => g && g.evening === ev.id).map(g => g.num)]);
    for (const g of list) {
      if (seen.has(g.num) && g.driver === D.device && g.status !== 'finished') { const n = Math.max(0, ...taken) + 1; g.num = n; taken.add(n); g.updated = Date.now(); U.dver = (U.dver || 0) + 1; }
      seen.add(g.num);
    }
    const ids = list.sort((a, b) => a.num - b.num || order(a, b)).map(g => g.id);
    if (JSON.stringify(ev.games) !== JSON.stringify(ids)) { ev.games = ids; U.dver = (U.dver || 0) + 1; }
  }
}
function ensureDocSize(doc, label) {
  if (jsonBytes(doc) > 850000) { const e = new Error('Слишком большая запись: ' + label + '. Сохраните копию; запись не отправлена.'); e.code = 'too-large'; throw e; }
}
function safeObjectKeys(value) {
  if(!value || typeof value!=='object')return;
  for(const [k,v] of Object.entries(value)){if(['__proto__','prototype','constructor'].includes(k))throw new Error('Небезопасная структура');safeObjectKeys(v);}
}
function decodeRecord(key, doc) {
  const obj=JSON.parse(doc.d);safeObjectKeys(obj);
  if(!obj || typeof obj!=='object' || Array.isArray(obj))throw new Error('format');
  const id=key.slice(2), type=key[0];
  if(['__proto__','prototype','constructor'].includes(id))throw new Error('id');
  if(['p','e','g'].includes(type)&&obj.id!==id)throw new Error('id');
  if(type==='p'&&(typeof obj.nick!=='string'||obj.nick.length>200||(obj.photo&&!validPhoto(obj.photo))||(obj.photoSrc&&!validPhoto(obj.photoSrc))))throw new Error('player');
  if(type==='e'){if(obj.games!==undefined&&!Array.isArray(obj.games))throw new Error('evening');if(typeof obj.title!=='string')throw new Error('evening');obj.games=[];}
  if(type==='g'&&(!['setup','running','finished'].includes(obj.status)||!Array.isArray(obj.players)||!Array.isArray(obj.phases)||obj.players.some(p=>!p||typeof p.pid!=='string'||!L.ROLES[p.role]||!Number.isInteger(p.seat)||p.seat<1)||obj.phases.some(p=>!p||!['day','night'].includes(p.type)||!Number.isInteger(p.n))))throw new Error('game');
  if(type==='t'){if(!obj.game||!obj.evening)throw new Error('trash');decodeRecord('g:'+id,{d:JSON.stringify(obj.game)});decodeRecord('e:'+obj.game.evening,{d:JSON.stringify(obj.evening)});}
  return obj;
}
function publicLogHTML(line) {
  const t=document.createElement('template');t.innerHTML=String(line);
  for(const el of t.content.querySelectorAll('*')){if(!['B','STRONG','BR','SPAN','SMALL'].includes(el.tagName)){el.replaceWith(document.createTextNode(el.textContent||''));continue;}for(const a of [...el.attributes])if(a.name!=='class')el.removeAttribute(a.name);}
  return t.innerHTML;
}
function remapPlayer(value, from, to) {
  if (typeof value === 'string') return value === from ? to : value;
  if (Array.isArray(value)) return value.map(v => remapPlayer(v, from, to));
  if (!value || typeof value !== 'object') return value;
  return Object.fromEntries(Object.entries(value).map(([k, v]) => [k === from ? to : k, remapPlayer(v, from, to)]));
}
function shardPublic(docs) {
  const out = {};
  for (const [key, doc] of Object.entries(docs)) {
    if (jsonBytes(doc) <= 300000) { out[key] = doc; continue; }
    const text = JSON.stringify(doc), version = syncHash(doc), parts = [];
    for (let i = 0; i < text.length;) { let end = Math.min(i + 60000, text.length); if (end < text.length && /[\uD800-\uDBFF]/.test(text[end - 1])) end--; const id = version + '-' + parts.length; parts.push(id); out[key + '/parts/' + id] = { d: text.slice(i, end) }; i = end; }
    out[key] = { _chunked: true, parts, updated: doc.updated || Date.now() };
  }
  return out;
}
function expandPublic(key, doc) {
  if (!doc || !doc._chunked) return doc;
  const paths = doc.parts.map(id => key + '/parts/' + id);
  const ready = () => paths.every(p => V.snapshots && V.snapshots[p] && typeof V.snapshots[p].d === 'string');
  V.expanding = V.expanding || new Set();
  for (const p of paths) if (!(V.snapshots && V.snapshots[p]) && !V.expanding.has(p)) { V.expanding.add(p); vWatch(p, () => {
    if (ready() && V.receivers[key]) { try { V.receivers[key](JSON.parse(paths.map(k => V.snapshots[k].d).join(''))); renderViewer(); } catch { V.err = 'Не удалось прочитать сохранённые данные'; } }
  }); }
  if (!ready()) return null;
  try { return JSON.parse(paths.map(p => V.snapshots[p].d).join('')); } catch { return null; }
}

const ViewerStore = {
  db: null,
  async open() {
    if (this.db) return;
    this.db = await new Promise((resolve, reject) => { const r = indexedDB.open('mafia-viewer', 1); r.onupgradeneeded = () => r.result.createObjectStore('snapshots'); r.onsuccess = () => resolve(r.result); r.onerror = () => reject(r.error); });
  },
  async get(key) { await this.open(); return new Promise((resolve, reject) => { const r = this.db.transaction('snapshots').objectStore('snapshots').get(key); r.onsuccess = () => resolve(r.result); r.onerror = () => reject(r.error); }); },
  async put(key, data) { await this.open(); return new Promise((resolve, reject) => { const t = this.db.transaction('snapshots', 'readwrite'); t.objectStore('snapshots').put(data, key); t.oncomplete = resolve; t.onerror = () => reject(t.error); }); },
};
let viewerCacheTimer = null;
async function restoreViewerCache() {
  V.snapshots = {};
  try {
    const saved = await ViewerStore.get(VIEW);
    if (saved) { V.snapshots = saved.docs || {}; V.savedAt = saved.at; V.mine = saved.mine || ''; V.offlineReady = !!saved.full; V.index = expandPublic('public/' + VIEW, V.snapshots['public/' + VIEW]); }
  } catch { V.cacheError = 'Офлайн-копия недоступна'; }
  V.mine = new URLSearchParams(location.search).get('p') || V.mine || '';
  V.editor = await ViewerStore.get('editor:' + VIEW).catch(()=>null);
  if (new URLSearchParams(location.search).has('p')) V.personalOpen = true;
}
function cacheViewerDoc(key, doc) {
  V.snapshots = V.snapshots || {}; V.snapshots[key] = doc; V.savedAt = Date.now();
  clearTimeout(viewerCacheTimer); viewerCacheTimer = setTimeout(() => ViewerStore.put(VIEW, { at: V.savedAt, docs: V.snapshots, mine: V.mine || '', full: !!V.offlineReady }).catch(() => { V.cacheError = 'Не удалось обновить офлайн-копию'; }), 1500);
}
async function warmViewerCache() {
  if(!navigator.onLine){V.cacheError='Для полной копии подключитесь к сети';return;}
  if (!V.index || !Cloud.api || V.warming) return;
  V.warming = true;
  try {
    const wanted = ['public/' + VIEW + '/stats/all'];
    for (const ev of V.index.evenings || []) wanted.push('public/' + VIEW + '/ev/' + ev.id);
    if (V.index.current && !(V.index.evenings || []).some(e => e.id === V.index.current)) wanted.push('public/' + VIEW + '/ev/' + V.index.current);
    const first = new Set(wanted);
    // Первая страница уже показана. Дальше четыре параллельных чтения без блокировки интерфейса.
    const load = async key => {
      const doc = await withTimeout(Cloud.api.get(key), 15000); cacheViewerDoc(key, doc);
      if (doc && doc._chunked) for (const id of doc.parts) { const part = key + '/parts/' + id; cacheViewerDoc(part, await withTimeout(Cloud.api.get(part), 15000)); }
      return expandPublic(key, doc);
    };
    for (let i = 0; i < wanted.length; i += 4) await Promise.all(wanted.slice(i, i + 4).map(load));
    const list = expandPublic('public/' + VIEW + '/stats/all', V.snapshots['public/' + VIEW + '/stats/all']);
    for (const p of list && list.players || []) wanted.push('public/' + VIEW + '/photos/' + p.pid);
    for (const ev of V.index.evenings || []) { const e = expandPublic('public/' + VIEW + '/ev/' + ev.id, V.snapshots['public/' + VIEW + '/ev/' + ev.id]); for (const g of e && e.games || []) wanted.push('public/' + VIEW + '/games/' + g.id); }
    const more = wanted.filter(k => !first.has(k));
    for (let i = 0; i < more.length; i += 4) await Promise.all(more.slice(i, i + 4).map(load));
    V.offlineReady = true; V.cacheError = ''; await ViewerStore.put(VIEW, { at: V.savedAt, docs: V.snapshots, mine: V.mine || '', full: true });
  } catch { V.cacheError = 'Офлайн-копия ещё не полная: повторите при стабильной сети'; }
  finally { V.warming = false; }
}
function decorateViewer() {
  if (!VIEW) return;
  const main = $('main'); if (!main) return;
  const age = V.index && V.index.updated ? Math.max(0, Math.floor((Date.now() - V.index.updated) / 60000)) : null;
  const status = !navigator.onLine ? 'офлайн-копия' : V.err ? 'нет обновлений' : age == null ? 'нет публикации' : age ? 'обновлено ' + age + ' мин назад' : 'обновлено сейчас';
  main.insertAdjacentHTML('beforeend', `<div class="quiet-tools"><button data-a="viewerState">${esc(status)}${V.cacheError ? ' · копия неполная' : ''}</button><button data-a="mineScreen">Мой экран</button><button data-a="screenMode">${new URLSearchParams(location.search).has('screen') ? 'Обычный экран' : 'Большой экран'}</button></div>`);
  if (V.personalOpen) {
    const list = vStatsList();
    main.innerHTML = !list ? '<div class="empty">Загружаю профиль…</div>' : V.mine && list.some(p => p.pid === V.mine) ? personalHTML(list.find(p => p.pid === V.mine)) : `<h2>Кто вы?</h2><div class="card list">${list.map(p => `<button class="li" data-a="chooseMine" data-p="${p.pid}">${vAvatar(p)}<span class="main">${esc(p.nick)}</span></button>`).join('')}</div><button class="btn" data-a="mineClose">Назад</button>`;
  }
  const screen = new URLSearchParams(location.search).has('screen'); document.body.classList.toggle('big-screen', screen);
  if (screen && !$('#screenExit')) main.insertAdjacentHTML('beforeend', '<button id="screenExit" class="btn ghost" data-a="screenMode">Обычный экран</button>');
}
function personalHTML(p) {
  const mine = p.recentGames || [];
  return `<button class="btn ghost" data-a="mineClose">Назад</button>${profileHTML(p, false)}${V.editor && V.editor.pid===p.pid ? '<button class="btn block" data-a="mineEdit">Изменить фото и профиль</button>' : ''}<h2>Мои последние партии</h2>${mine.map(g => `<button class="btn block" data-a="vGame" data-v="${g.id}">Партия ${g.num}</button>`).join('') || '<p class="muted">История загружается при подключении</p>'}<button class="btn ghost block" data-a="mineChange">Выбрать другого игрока</button><p class="small muted">Выбор профиля сохраняется на этом устройстве и не даёт прав ведущего. Для редактирования карточки используйте персональную ссылку ведущего.</p>`;
}
function vEveningById(id) { vWatch(`public/${VIEW}/ev/${id}`, d => { V.ev[id] = d; }); return V.ev[id]; }

let backupChain = Promise.resolve();
// Снимок делается сразу (до действия), запись идёт в фоне. Исходники фото в копию не входят:
// ходы партий их не меняют, а оригиналы лежат в облаке клуба
function backupSnapshot() {
  const snap = copyJSON(Object.assign({}, D, { players: {}, sync: undefined }));
  for (const [id, p] of Object.entries(D.players)) { const q = Object.assign({}, p); delete q.photoSrc; snap.players[id] = q; }
  return snap;
}
function backupNow(reason) {
  if (!DB.db) return Promise.resolve();
  const snapshot = backupSnapshot(), at = Date.now();
  backupChain = backupChain.catch(() => {}).then(async () => {
    if (!DB.db) throw new Error('Хранилище копий недоступно');
    const all = await DB.get('backups') || [];
    all.unshift({ id: uid(), at, reason, data: snapshot });
    while (all.length > 8 || (all.length > 1 && jsonBytes(all) > 30000000)) all.pop();
    await DB.set('backups', all); U.backupAt = at; U.backupErr = null;
  }).catch(e => { U.backupErr = (e && e.message) || 'ошибка'; toast('Автокопия не сохранилась. Действие выполнено; при возможности скачайте копию в настройках'); });
  return backupChain;
}
// Автокопия перед важным действием никогда не запрещает само действие
async function requireBackup(reason) { backupNow(reason); return true; }
function validateBackup(data) {
  const checkKeys = x => { if (!x || typeof x !== 'object') return; for (const [key, value] of Object.entries(x)) { if (['__proto__','prototype','constructor'].includes(key)) throw new Error('Небезопасная структура копии'); checkKeys(value); } };
  checkKeys(data);
  const map = x => x && typeof x === 'object' && !Array.isArray(x);
  if (!map(data) || !map(data.players) || !map(data.games) || !map(data.evenings) || ![1, 2, 3].includes(data.v || 1) || jsonBytes(data) > 50000000) throw new Error('Неверный формат или версия копии');
  for (const [id, p] of Object.entries(data.players)) if (p.id !== id || typeof p.nick !== 'string' || p.nick.length > 200 || (p.photo && !validPhoto(p.photo)) || (p.photoSrc && !validPhoto(p.photoSrc))) throw new Error('Некорректный игрок: ' + id);
  const assigned = new Set();
  for (const [id, e] of Object.entries(data.evenings)) {
    if (e.id !== id || !Array.isArray(e.games) || new Set(e.games).size !== e.games.length) throw new Error('Некорректный вечер');
    for (const gid of e.games) { if (!Object.hasOwn(data.games,gid) || data.games[gid].evening !== id || assigned.has(gid)) throw new Error('Нарушены ссылки на партии'); assigned.add(gid); }
  }
  for (const [id, g] of Object.entries(data.games)) {
    if (g.id !== id || !assigned.has(id) || !['setup', 'running', 'finished'].includes(g.status) || !Array.isArray(g.players) || !Array.isArray(g.phases)) throw new Error('Некорректная партия: ' + id);
    const ids = new Set(), seats = new Set();
    for (const p of g.players) { if (!Object.hasOwn(data.players,p.pid) || ids.has(p.pid) || seats.has(p.seat) || !Number.isInteger(p.seat) || p.seat < 1 || !L.ROLES[p.role]) throw new Error('Некорректный состав: ' + id); ids.add(p.pid); seats.add(p.seat); }
    if(g.status==='running'&&!g.phases.length)throw new Error('В начатой партии нет ходов');
    if(g.mode&&!L.MODES[g.mode])throw new Error('Неизвестный режим');
    if(g.bonus&&(!map(g.bonus)||Object.values(g.bonus).some(n=>typeof n!=='number'||!Number.isFinite(n))))throw new Error('Некорректные дополнительные очки');
    for (const ph of g.phases) if (!['day', 'night'].includes(ph.type) || !Number.isInteger(ph.n) || ph.n < 0 || (ph.events && !Array.isArray(ph.events))) throw new Error('Некорректный ход партии');
    for(const ph of g.phases)if((ph.events||[]).some(e=>!e||!['foul','kill'].includes(e.k)||!ids.has(e.p)) || (ph.actions&&!map(ph.actions)) || (ph.speeches&&!map(ph.speeches)) || (ph.vote&&!map(ph.vote)))throw new Error('Некорректные действия в партии');
    if (g.status === 'finished' && (!g.result || !['civ', 'maf', 'third', 'none', null, ...L.WIN_PAIRS].includes(g.result.winner))) throw new Error('Некорректный итог');
  }
  return { players: Object.keys(data.players).length, games: Object.keys(data.games).length, evenings: Object.keys(data.evenings).length };
}
function prepareImport(data) {
  let counts; try { counts = validateBackup(data); } catch (e) { toast(e.message); return; }
  U.importCandidate = copyJSON(data);
  openSheet({ type: 'importPreview', counts });
}
// Журнал исправлений: правки завершённой партии и прошлых фаз идущей. Обычный ход игры сюда не пишется
const CORRECTION_LABELS = { bonus: 'Дополнительные очки', result: 'Итог', players: 'Состав и роли', phases: 'Ход партии и фолы', status: 'Статус партии', suppressEnd: 'Подсказки завершения',
  noFouls: 'Игра с фолами', manualAwards: 'Награды от ведущего', mode: 'Режим', owner: 'Ведущий партии', num: 'Номер партии', excluded: 'Исключённые игроки' };
function recordCorrection(g, before, after) {
  if (JSON.stringify(before) === JSON.stringify(after)) return;
  if (!(before.status === 'finished' || U.viewIdx != null || U.pendingCorrection)) return;
  const entries = g.corrections = before.corrections || [];
  const fields = [...new Set(Object.keys(after).filter(k => CORRECTION_LABELS[k] && JSON.stringify(before[k]) !== JSON.stringify(after[k])).map(k => CORRECTION_LABELS[k]))];
  if (!fields.length && !U.pendingCorrection) return;
  const labels = {};
  entries.push({ at: Date.now(), by: Cloud.user && Cloud.user.email || 'Этот телефон', fields:fields.map(k=>labels[k]||k), detail:before.status==='finished' ? changeSummary(before,after) : [], action: U.pendingCorrection || 'Изменение партии' });
  U.pendingCorrection = null;
  if (entries.length > 200) entries.splice(0, entries.length - 200);
}
function changeSummary(g, candidate) {
  const before = L.gameResults(g, gs(g)), after = L.gameResults(candidate, gs(candidate)), lines = [];
  if (JSON.stringify(g.result) !== JSON.stringify(candidate.result)) lines.push('Итог: ' + WIN_TEXT[g.result && g.result.winner || 'none'] + ' → ' + WIN_TEXT[candidate.result && candidate.result.winner || 'none']);
  for (const row of before.rows) { const r = after.rows.find(x => x.pid === row.pid); if (!r) { lines.push(nick(g, row.pid) + (isExcluded(candidate, row.pid) ? ': исключён из партии' : ': убран из состава')); continue; } if (r.pts !== row.pts || r.fouls !== row.fouls || r.role !== row.role) lines.push(nick(g, row.pid) + ': очки ' + pts(row.pts) + ' → ' + pts(r.pts) + ', фолы ' + row.fouls + ' → ' + r.fouls + ', роль ' + roleName(row.role) + ' → ' + roleName(r.role)); }
  for (const r of after.rows) if (!before.rows.some(x => x.pid === r.pid)) lines.push(nick(candidate, r.pid) + (isExcluded(g, r.pid) ? ': возвращён в партию' : ': добавлен в состав') + ', роль ' + roleName(r.role) + ', очки ' + pts(r.pts));
  const aw = R => R.awards.map(a => a.pid + ':' + a.key).sort();
  if (JSON.stringify(aw(before)) !== JSON.stringify(aw(after))) lines.push('Состав наград этой партии изменится');
  const ev = D.evenings[g.evening];
  if (ev) { const gsBefore = eveningGames(ev), gsAfter = gsBefore.map(x => x.id === g.id ? candidate : x); const b = L.eveningStats(gsBefore, gs), a = L.eveningStats(gsAfter, gs); if (JSON.stringify(b.players.map(x => [x.pid, x.pts, x.titles])) !== JSON.stringify(a.players.map(x => [x.pid, x.pts, x.titles]))) lines.push('Рейтинг и титулы вечера пересчитаются'); }
  return lines.length ? lines : ['Изменится ход партии; её итоги будут пересчитаны'];
}
// Исправление завершённой партии подтверждается один раз: дальше правки этой партии идут без вопросов,
// пока ведущий с ней работает (20 минут с последней правки). Прошлые фазы идущей партии правятся без подтверждения
const REVIEW_TTL = 20 * 60e3;
function needsReview(g, candidate) {
  if (g.status !== 'finished') return false;
  const s = U.reviewSession; return !(s && s.gid === g.id && Date.now() - s.at < REVIEW_TTL);
}
function askReview(g, candidate, commit) {
  U.reviewCommit = () => { U.reviewSession = { gid: g.id, at: Date.now() }; commit(); };
  queueMicrotask(() => openSheet({ type: 'reviewChange', lines: changeSummary(g, candidate) }));
}
function startWarnings(g) {
  const issues = [], ids = new Set(), seats = new Set();
  if (!g.players.length) issues.push('Нет игроков');
  for (const p of g.players) { if(!D.players[p.pid])issues.push('Игрок отсутствует в справочнике'); if (ids.has(p.pid) || seats.has(p.seat) || !Number.isInteger(p.seat) || p.seat < 1) issues.push('Повтор игрока или некорректное место'); if (!L.ROLES[p.role]) issues.push('Неизвестная роль'); ids.add(p.pid); seats.add(p.seat); }
  const maf = g.players.filter(p => L.teamOf(p.role) === 'maf').length;
  if (!maf && !g.players.some(p => L.teamOf(p.role) === 'third')) issues.push('Сейчас назначены только мирные роли. Можно начать без раздачи и назначить роли позднее.');
  if (g.players.filter(p=>L.teamOf(p.role)==='third').length>1) issues.push('Третьей стороны может быть только один игрок');
  if (maf >= g.players.length / 2) issues.push('Мафия составляет не меньше половины стола');
  for (const group of L.exclusiveGroups(gs(g))) if (g.players.filter(p => group.includes(p.role)).length > 1) issues.push('Несовместимые роли: ' + group.map(roleName).join(', '));
  return [...new Set(issues)];
}

function featureInit() {
  D.trash = D.trash || {}; U.backupAt = 0;
  DB.get('backups').then(rows => { U.backupAt = rows && rows[0] && rows[0].at || 0; }).catch(() => {});
  // Корзина не удаляется автоматически: старые записи остаются восстанавливаемыми.
}
// Что требует внимания, видно сразу на любом экране, а не только в «Состоянии»
function attentionBanner() {
  if (GUEST) return '';
  const issues = typeof syncIssues === 'function' ? syncIssues() : [];
  let out = '';
  if (issues.length) out += `<div class="banner danger"><span class="grow">${issues.length === 1 ? esc(issues[0].label) + ': ' + (issues[0].kind === 'denied' ? 'облако не принимает правки' : 'версии на телефонах разошлись') : 'Синхронизация: нужно решение по ' + issues.length + ' записям'}</span><button class="btn sm" data-a="conflicts">Разобрать</button></div>`;
  if (U.updateReady && (U.tab !== 'game' || !game())) out += `<div class="banner"><span class="grow">Готова новая версия приложения</span><button class="btn sm" data-a="appUpdate">Обновить</button></div>`;
  return out;
}
function statusHTML() {
  return `<div class="quiet-tools"><button data-a="statusPanel">Состояние${U.saveErr || Sync.state === 'error' || (typeof syncIssues === 'function' && syncIssues().length) ? ' · !' : U.updateReady ? ' · есть обновление' : ''}</button></div>`;
}

Object.assign(ACT, {
  async myResults() { if (!EDIT) return; await ViewerStore.put('editor:'+EDIT.space,{pid:EDIT.pid,url:location.href}); const url=new URL(location.href);url.search='';url.searchParams.set('v',EDIT.space);url.searchParams.set('p',EDIT.pid);location.assign(url.href); },
  mineEdit() { if (V.editor && V.editor.pid===V.mine) location.assign(V.editor.url); },
  endSuggestions() { mutG(g => { g.suppressEnd = !g.suppressEnd; }); closeSheet(); },
  async cleanPhotos() {
    if (!Cloud.user || Sync.role !== 'admin' || !Cloud.api.listCol || !await requireBackup('Перед очисткой старых фото')) return;
    try {
      const keep=new Set(), include=players=>{for(const [id,p] of Object.entries(players))keep.add(id+'-'+photoVersion(p));}; include(D.players);
      for(const b of await DB.get('backups')||[])include(b.data.players);
      const players=await withTimeout(Cloud.api.listCol(`${CLUB}/players`),20000);
      for(const p of players)if(p.data.d&&!p.data.deleted){const row=JSON.parse(p.data.d);keep.add(p.id+'-'+(row.photoRef||''));}
      const photos=await withTimeout(Cloud.api.listCol(`${CLUB}/photos`),20000);
      const stale=photos.filter(p=>p.data.createdAt&&p.data.createdAt<Date.now()-30*864e5&&!keep.has(p.id));
      confirmSheet('Очистка старых фото', `Удалить неиспользуемые фотографии старше 30 дней: ${stale.length}? Текущие фото и фото из автокопий сохранятся.`, 'Очистить',async()=>{try{for(const p of stale)await Cloud.api.del(`${CLUB}/photos/${p.id}`);toast('Старые фото очищены');}catch{toast('Очистка не завершена');}});
    } catch {toast('Не удалось проверить старые фото');}
  },
  async appUpdate() { if (!GUEST) { await flush(); if (U.saveErr || !await requireBackup('Перед обновлением приложения')) return; } const reg = await navigator.serviceWorker.getRegistration(); if (reg && reg.waiting) reg.waiting.postMessage('ACTIVATE'); },
  statusPanel() { openSheet({ type: 'statusPanel' }); },
  async retryCloud() { if (!Sync.ready && Cloud.user) { Sync.state = 'off'; await syncStart(); } else { schedulePush(0); schedulePublish(0); } renderSheet(); },
  async backupList() { U.backups = await DB.get('backups') || []; openSheet({ type: 'backups' }); },
  async backupCreate() { await backupNow('Ручная копия'); ACT.backupList(); },
  backupExport(d) { const b = U.backups.find(x => x.id === d.v); if (b) downloadBlob(new Blob([JSON.stringify(b.data)], { type: 'application/json' }), 'mafia-backup-' + b.at + '.json'); },
  backupRestore(d) { const b = U.backups.find(x => x.id === d.v); if (!b) return; const data = copyJSON(b.data); for (const [id, p] of Object.entries(data.players || {})) if (!p.photoSrc && D.players[id] && D.players[id].photoSrc && D.players[id].photoRef === p.photoRef) p.photoSrc = D.players[id].photoSrc; prepareImport(data); },
  async importCommit() { if (!U.importCandidate || !await requireBackup('Перед импортом')) return; const device = D.device, cloud = D.cloud, book = copyJSON(D.sync || {h:{}}); D = migrate(U.importCandidate); D.device = device; if (cloud) D.cloud = cloud; D.sync = book; book.imported=Object.fromEntries(Object.keys(syncRecords()).map(key=>[key,true])); U.importCandidate = null; U.undo = []; U.lifeCache = null; ensureEvening(); closeSheet(); save(); if (Cloud.user) { Sync.state = 'off'; syncStart(); } render(); },
  reviewCommit() { const commit = U.reviewCommit; if (!commit) return; backupNow('Перед исправлением завершённой партии'); U.reviewCommit = null; U.sheet = null; commit(); },
  async newEveningCommit() { if (!await requireBackup('После вечера / перед новым вечером')) return; D.curEvening = null; ensureEvening(); evening().explicit = true; U.evView = null; U.tab = 'game'; closeSheet(); save(); render(); },
  startChecked(d) { const g = game(); if (!g || !g.players.length || g.players.filter(p=>L.teamOf(p.role)==='third').length>1 || startWarnings(g).some(x => /Повтор|Неизвестная|отсутствует/.test(x))) { toast('Исправьте состав игроков'); return; } if (d.v === 'deferred') g.suppressEnd = true; closeSheet(); ACT.startGameNow(); },
  async trashCommit(d) { let g = D.games[d.v]; if (!g || !canEditGame(g) || !await requireBackup('Перед удалением партии')) return; g=D.games[d.v];if(!g||!canEditGame(g))return; D.trash = D.trash || {}; D.trash[g.id] = { game: copyJSON(g), at: Date.now(), by: Cloud.user && Cloud.user.email || 'Этот телефон', evening: copyJSON(D.evenings[g.evening]) }; delete D.games[g.id]; const ev = D.evenings[g.evening]; if (ev) ev.games = ev.games.filter(id => id !== g.id); D.curGame = null; U.undo = U.undo.filter(x => x.gid !== g.id); if (D.cloud) (D.cloud.drop = D.cloud.drop || []).push('games/' + g.id); closeSheet(); save(); render(); },
  trashList() { openSheet({ type: 'trash' }); },
  async trashRestore(d) { let t = (D.trash || {})[d.v]; if (!t || !canEditGame(t.game) || D.games[d.v] || !await requireBackup('Перед восстановлением партии')) return; t=(D.trash||{})[d.v];if(!t||D.games[d.v]||!canEditGame(t.game))return; const g = copyJSON(t.game); g.updated = Date.now(); g.restoredAt = Date.now(); D.games[g.id] = g; const ev = D.evenings[g.evening] = D.evenings[g.evening] || { ...t.evening, games: [] }; if (!ev.games.includes(g.id)) ev.games.push(g.id); ev.games.sort((a, b) => (D.games[a]?.num||0) - (D.games[b]?.num||0)); delete D.trash[d.v]; if (D.cloud) { D.cloud.drop = (D.cloud.drop || []).filter(x => x !== 'games/' + g.id); Cloud.stamps = {}; Cloud.last = {}; } save(); renderSheet(); toast('Партия восстановлена'); },
  trashForget(d) { const t = (D.trash || {})[d.v]; if (t && canEditGame(t.game)) confirmSheet('Удалить из корзины?', 'Автокопии останутся. Партия исчезнет из общей корзины клуба.', 'Удалить', () => { delete D.trash[d.v]; }); },
  corrections() { openSheet({ type: 'corrections' }); },
  conflicts() { openSheet({ type: 'conflicts' }); },
  conflictChoose(d) {
    const key = d.v, c = Sync.conflicts[key], book = syncBook();
    if (Sync.denied[key] !== undefined && !c) {   // облако не принимает запись
      if (d.k === 'retry') { delete Sync.denied[key]; schedulePush(0); renderSheet(); return; }
      const remote = Sync.remote[key]; let incoming = null;
      if (remote && !remote.deleted) { try { incoming = decodeRecord(key, remote); } catch { return toast('Облачная запись повреждена'); } }
      backupNow('Перед заменой облачной версией: ' + keyLabel(key));
      takeRemote(key, incoming, remote ? (remote.deleted ? 'deleted' : syncHash(syncForm(key, incoming))) : undefined, remote ? (remote.deleted ? 'deleted' : remote._h) : undefined);
      delete Sync.denied[key]; repairEveningLinks(); save(); render(); renderSheet(); return;
    }
    if (!c) return;
    backupNow('Перед выбором версии: ' + keyLabel(key, c.local || {}));
    if (d.k === 'remote') {
      if (c.invalid) return toast('Облачная запись повреждена; оставьте версию этого телефона');
      const incoming = c.remote && !c.remote.deleted ? decodeRecord(key, c.remote) : null;
      keepAsVersion(key, c.local);
      takeRemote(key, incoming, c.rn, c.rs);
    } else { setLocal(key, c.local); book.s[key] = c.remote ? (c.remote.deleted ? 'deleted' : c.remote._h) : undefined; }
    delete Sync.conflicts[key]; repairEveningLinks(); save(); schedulePush(0); render(); renderSheet();
  },
  takeDriverSheet() { openSheet({ type: 'takeDriver' }); },
  // перехват ведения: телефон ведущего сел или сломался — партию продолжает этот телефон
  takeDriver() {
    const g = game(); if (!g) return;
    if (!Sync.ready || !navigator.onLine) return toast('Перехват ведения возможен только при подключении к сети');
    if (Sync.role && Sync.role !== 'admin' && g.owner && g.owner !== myUid()) return toast('Это партия другого ведущего');
    U.takeover = g.id; g.driver = D.device; g.driverName = deviceName(); g.updated = Date.now();
    closeSheet(); save(); render(); schedulePush(0); toast('Партию теперь ведёт этот телефон');
  },
  resultsQR() { const url = viewerLink(); if (!url) return toast('Сначала подключите облако'); const q = qrcode(0, 'M'); q.addData(url); q.make(); openSheet({ type: 'info', title: 'Результаты для игроков', text: 'Откройте камерой телефона', html: `<div class="qr">${q.createSvgTag({ cellSize: 6, margin: 3, scalable: true })}</div><p class="small">${esc(url)}</p><button class="btn block" data-a="cloudShare">Отправить ссылку</button>` }); },
  async logoutKeep(d) { if (!await requireBackup('Перед выходом')) return; try { await Cloud.api.signOut(); } catch { toast('Выход не выполнен: проверьте сеть'); return; } stopSync(); Cloud.user = null; if (d.v === 'wipe') { const device = D.device; D = migrate(freshData()); D.device = device; ensureEvening(); } else if (D.cloud) delete D.cloud.email; closeSheet(); save(); render(); },
  mineScreen() { V.personalOpen = true; renderViewer(); }, mineClose() { V.personalOpen = false; renderViewer(); }, mineChange() { V.mine = ''; renderViewer(); },
  chooseMine(d) { V.mine = d.p; cacheViewerDoc('public/' + VIEW, V.snapshots['public/' + VIEW]); renderViewer(); },
  screenMode() { const url = new URL(location.href); if (VIEW) { if (url.searchParams.has('screen')) url.searchParams.delete('screen'); else url.searchParams.set('screen', '1'); history.replaceState(null, '', url.href); renderViewer(); } else { if (!viewerLink()) return toast('Подключите облако'); const u = new URL(viewerLink()); u.searchParams.set('screen', '1'); window.open(u.href, '_blank', 'noopener'); } },
  viewerState() { openSheet({ type: 'viewerState' }); },
  async viewerRetry() { if (V.retrying) return; V.retrying = true; for (const off of Object.values(V.subs)) if (typeof off === 'function') off(); V.subs = {}; V.expanding = new Set(); V.errors = {}; V.err = ''; try { await startViewer(); } finally { V.retrying = false; } },
  async viewerOffline() { await warmViewerCache(); toast(V.offlineReady ? 'Результаты, карточки и фото сохранены для офлайн-просмотра' : V.cacheError || 'Копия ещё загружается'); renderSheet(); },
  privacyPanel() { openSheet({ type: 'privacy' }); },
  async privacyToggle() { try { await Cloud.api.update(CLUB, { publicEnabled: !(Sync.club && Sync.club.publicEnabled !== false) }); toast('Доступ обновлён'); renderSheet(); } catch { toast('Изменять доступ может администратор'); } },
  rotateViewerLink() { confirmSheet('Сменить ссылку игроков?', 'Старая ссылка и ярлыки перестанут получать новые данные. Сохранённые на чужих устройствах копии нельзя отозвать.', 'Сменить', async () => { try { const space = newKey(); await Cloud.api.update(CLUB, { space }); D.cloud.space = space; Cloud.last = {}; Cloud.stamps = {}; save(); schedulePublish(0); } catch { toast('Не удалось сменить ссылку'); } }); },
  restoreVersion(d) { const h = U.versions[+d.v], g = game(); if (!h || !g || !canEditGame(g)) return; let candidate;try{candidate=decodeRecord('g:'+g.id,{d:h.d});}catch{return toast('Прошлая версия повреждена');}const expected=JSON.stringify(g);candidate.owner = g.owner; const commit = () => {if(D.games[g.id]!==g||JSON.stringify(g)!==expected)return toast('Партия уже изменилась; откройте версию заново'); const before = copyJSON(g); U.pendingCorrection = 'Возврат прошлой версии'; Object.keys(g).forEach(k => delete g[k]); Object.assign(g, candidate); g.updated = Date.now(); recordCorrection(g, before, candidate); save(); render(); }; U.reviewCommit = commit; openSheet({ type: 'reviewChange', lines: changeSummary(g, candidate) }); },
});
const listRows = (rows, renderRow) => '<div class="card list">' + rows.map(renderRow).join('') + '</div>';
Object.assign(SHEETS, {
  statusPanel() { return ['Состояние', `<div class="small">Телефон: ${esc(saveText() || 'Ожидает записи')}<br>Клуб: ${esc(syncText())}<br>Игроки: ${esc(cloudStatusText())}<br>Автокопия: ${U.backupAt ? esc(new Date(U.backupAt).toLocaleString('ru-RU')) : 'пока нет'}<br>Сборка: ${esc(BUILD)}</div>${U.updateReady ? '<button class="btn block" data-a="appUpdate">Установить обновление</button>' : ''}<div class="sp"></div><div class="btns"><button class="btn" data-a="retryCloud">Повторить</button><button class="btn" data-a="exportData">Скачать копию</button></div>${syncIssues().length ? '<button class="btn gold block" data-a="conflicts">Разобрать синхронизацию</button>' : ''}<div class="quiet-tools"><button data-a="backupList">Автокопии</button><button data-a="trashList">Корзина</button><button data-a="resultsQR">QR</button><button data-a="screenMode">Большой экран</button>${Sync.role === 'admin' ? '<button data-a="cleanPhotos">Очистить старые фото</button>' : ''}</div>`]; },
  backups() { return ['Автокопии', '<p class="small muted">До 8 последних копий на этом телефоне: перед важными изменениями и по итогам партий. Оригиналы фото в копии не входят — они хранятся в облаке клуба.</p><button class="btn block" data-a="backupCreate">Создать сейчас</button>' + listRows(U.backups || [], b => `<div class="li"><span class="main">${esc(b.reason)}<br><span class="small">${esc(new Date(b.at).toLocaleString('ru-RU'))}</span></span><button class="btn sm" data-a="backupExport" data-v="${b.id}">Файл</button><button class="btn sm" data-a="backupRestore" data-v="${b.id}">Вернуть</button></div>`)]; },
  importPreview(s) { return ['Проверка копии', `<p>Игроков ${s.counts.players}, партий ${s.counts.games}, вечеров ${s.counts.evenings}.</p><p class="small muted">Текущие данные заменятся. Перед этим будет создана автокопия. Если вы подключены к клубу, облачные данные будут заново сверены; чужие партии не перезаписываются автоматически.</p><button class="btn gold block" data-a="importCommit">Создать копию и импортировать</button>`]; },
  reviewChange(s) { return ['Исправить завершённую партию?', `<div class="small">${s.lines.map(esc).join('<br>')}</div><p class="small muted">Перед сохранением создаётся автокопия, исправления попадут в журнал. Следующие правки этой партии сохранятся без вопросов.</p><div class="btns"><button class="btn" data-a="closeSheet">Отмена</button><button class="btn gold" data-a="reviewCommit">Сохранить</button></div>`]; },
  startCheck(s) { return ['Проверка состава', `<div>${s.issues.map(esc).join('<br><br>')}</div><p class="small muted">Приложение не завершает игру автоматически. Вы можете назначить роли позже и отключить предложения завершения.</p><button class="btn gold block" data-a="startChecked" data-v="deferred">Начать, роли назначу позже</button><div class="sp"></div><button class="btn block" data-a="startChecked">Начать с этим составом</button>`]; },
  newEveningSafe() { return ['Новый вечер?', '<p>Текущий вечер уйдёт в архив. Перед этим сохранится автокопия.</p><button class="btn gold block" data-a="newEveningCommit">Сохранить копию и начать</button>']; },
  trashConfirm(s) { return ['Перенести партию в корзину?', '<p>Итоги перестанут учитываться. Партию можно будет восстановить из корзины; перед удалением сохранится автокопия.</p><button class="btn red block" data-a="trashCommit" data-v="' + s.gid + '">В корзину</button>']; },
  trash() { return ['Корзина партий', listRows(Object.values(D.trash || {}).sort((a, b) => b.at - a.at), t => `<div class="li"><span class="main">Партия ${t.game.num} · ${esc(t.evening.title)}<br><span class="small muted">${esc(new Date(t.at).toLocaleString('ru-RU'))}</span></span><button class="btn sm" data-a="trashRestore" data-v="${t.game.id}">Вернуть</button><button class="btn sm ghost" data-a="trashForget" data-v="${t.game.id}">Удалить</button></div>`) || '<p>Корзина пуста</p>']; },
  corrections() { const rows = Object.values(D.games).flatMap(g => (g.corrections || []).map(c => ({ ...c, num: g.num, gid: g.id }))).sort((a, b) => b.at - a.at).slice(0, 300); return ['Журнал исправлений', listRows(rows, c => `<div class="li"><span class="main">Партия ${c.num}: ${esc(c.action)}<br><span class="small muted">${esc(c.by)} · ${esc(new Date(c.at).toLocaleString('ru-RU'))}<br>${esc(c.fields.join(', '))}${c.detail && c.detail.length ? '<br>'+c.detail.map(esc).join('<br>') : ''}</span></span></div>`)]; },
  conflicts() {
    const when = v => (v ? new Date(atMs(v)).toLocaleString('ru-RU', { day: 'numeric', month: 'long', hour: '2-digit', minute: '2-digit' }) : '');
    const brief = (key, o) => { if (!o) return 'удалено'; if (key[0] !== 'g') return ''; const R = o.status === 'finished' ? WIN_TEXT[(o.result && o.result.winner) || 'none'] : o.status === 'setup' ? 'подготовка' : 'идёт'; return `${R}, фаз ${(o.phases || []).length}`; };
    const rows = syncIssues();
    if (!rows.length) return ['Синхронизация', '<p>Всё сходится: решать ничего не нужно.</p>'];
    return ['Синхронизация', `<p class="small muted">Каждый случай касается одной записи; остальное синхронизируется как обычно, витрина для игроков обновляется. Перед выбором сохраняется автокопия, отложенная версия попадает в «Прошлые версии».</p>` + listRows(rows, it => {
      if (it.kind === 'denied') return `<div class="li"><span class="main"><b>${esc(it.label)}</b><br><span class="small muted">Облако не принимает правки этого телефона: нет прав или запись слишком большая. Данные здесь сохранены.</span></span></div><div class="btns"><button class="btn" data-a="conflictChoose" data-v="${it.key}" data-k="remote">Взять облачную</button><button class="btn gold" data-a="conflictChoose" data-v="${it.key}" data-k="retry">Повторить</button></div>`;
      const c = Sync.conflicts[it.key], r = c.remote || {}; let remoteObj = null; try { remoteObj = r.d ? JSON.parse(r.d) : null; } catch {}
      return `<div class="li"><span class="main"><b>${esc(it.label)}</b><br><span class="small muted">${c.invalid ? 'Облачная запись повреждена.' : `В облаке: ${esc(brief(it.key, remoteObj))} — ${esc(r._email || 'другой телефон')}${r._at ? ', ' + esc(when(r._at)) : ''}`}<br>На этом телефоне: ${esc(brief(it.key, c.local))}</span></span></div><div class="btns">${c.invalid ? '' : `<button class="btn" data-a="conflictChoose" data-v="${it.key}" data-k="remote">Взять облачную</button>`}<button class="btn gold" data-a="conflictChoose" data-v="${it.key}" data-k="local">Оставить эту</button></div>`;
    })];
  },
  takeDriver() { const g = game(), r = g && Sync.remote['g:' + g.id]; return ['Вести партию с этого телефона?', `<p>Сейчас её ведёт ${esc((g && g.driverName) || 'другой телефон')}${r && r._email ? ' (' + esc(r._email) + ')' : ''}. После перехвата тот телефон перейдёт в просмотр; если он успел сделать ходы без сети, они не пропадут, а сохранятся в «Прошлых версиях».</p><p class="small muted">Пользуйтесь, если телефон ведущего сел, сломался или ведение передают другому человеку.</p><button class="btn gold block" data-a="takeDriver">Вести здесь</button>`]; },
  logout() { return ['Выйти из аккаунта?', '<p>Сохранится автокопия. Можно оставить рабочую базу для офлайн-работы или очистить её на общем устройстве.</p><button class="btn block" data-a="logoutKeep" data-v="keep">Выйти, оставить данные</button><div class="sp"></div><button class="btn red block" data-a="logoutKeep" data-v="wipe">Выйти и очистить рабочую базу</button><p class="small muted">Автокопии остаются на этом устройстве.</p>']; },
  viewerState() { return ['Данные игроков', `<p class="small">${esc(navigator.onLine ? V.err || 'Есть подключение' : 'Нет сети')}<br>Последняя копия: ${V.savedAt ? esc(new Date(V.savedAt).toLocaleString('ru-RU')) : 'пока нет'}<br>${esc(V.cacheError || (V.offlineReady ? 'Копия полная' : 'Нажмите «Сохранить офлайн» для всех партий и фотографий'))}</p>${U.updateReady ? '<button class="btn block" data-a="appUpdate">Установить обновление</button>' : ''}<div class="btns"><button class="btn" data-a="viewerRetry">Обновить</button><button class="btn" data-a="viewerOffline">Сохранить офлайн</button></div>`]; },
  privacy() { const open = !Sync.club || Sync.club.publicEnabled !== false; return ['Доступ игроков', `<p>${open ? 'Результаты доступны без входа по ссылке клуба.' : 'Публичный доступ закрыт.'}</p><p class="small muted">Сохранённые у игроков офлайн-копии остаются на их устройствах. Для редактирования доступа нужны права администратора и новые правила Firestore.</p>${Sync.role === 'admin' ? `<button class="btn block" data-a="privacyToggle">${open ? 'Закрыть публичный доступ' : 'Открыть публичный доступ'}</button><div class="sp"></div><button class="btn ghost block" data-a="rotateViewerLink">Сменить ссылку</button>` : '<p>Доступом управляет администратор.</p>'}`]; },
  versionsList() { return ['Прошлые версии', listRows((U.versions || []).slice(0, 30), (h, i) => `<button class="li" data-a="restoreVersion" data-v="${i}"><span class="main">${esc(new Date(atMs(h.at)).toLocaleString('ru-RU'))}<br><span class="small muted">${esc(h.by || '')}</span></span></button>`)]; },
});
window.addEventListener('online', () => { if (VIEW) ACT.viewerRetry(); });
window.addEventListener('offline', () => { if (VIEW) renderViewer(); });
setInterval(() => { if (VIEW && V.index && !U.sheet && !U.gal) { const el = $('.quiet-tools'); if (el) renderViewer(); } }, 60000);

if ('serviceWorker' in navigator) {
  let hadController = !!navigator.serviceWorker.controller;
  navigator.serviceWorker.addEventListener('controllerchange', async () => {
    if (hadController) { if (!GUEST) await flush(); location.reload(); }
    hadController = true;
  });
  navigator.serviceWorker.ready.then(reg => {
    const notice = () => { if (reg.waiting) { U.updateReady = true; if (!GUEST) render(); } };
    notice(); reg.addEventListener('updatefound', () => { const worker = reg.installing; if (worker) worker.addEventListener('statechange', () => setTimeout(notice,0)); });
  });
}
window.addEventListener('pagehide', () => { if (VIEW && V.snapshots) { clearTimeout(viewerCacheTimer); ViewerStore.put(VIEW, {at:V.savedAt,docs:V.snapshots,mine:V.mine||'',full:!!V.offlineReady}).catch(()=>{}); } });
