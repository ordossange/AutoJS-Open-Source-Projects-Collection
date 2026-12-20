/* Облако: синхронизация клуба (правда — в облаке клуба, у каждого телефона полная копия)
   и витрина для зрителей, куда уходят только публичные выжимки. */
const FB_CONFIG = {
  apiKey: 'AIza_REDACTED',
  authDomain: 'mafia-ravil.firebaseapp.com',
  projectId: 'mafia-ravil',
  storageBucket: 'mafia-ravil.firebasestorage.app',
  messagingSenderId: '94479892271',
  appId: '1:94479892271:web:3f7f98a052d309c7232bda',
};
const FB_VER = '10.14.1';
const Cloud = { ready: null, withAuth: false, user: null, status: '', at: 0, err: '', last: {}, busy: false };

// История партии в облаке: прошлая версия сохраняется, если её делал другой телефон или с прошлого снимка прошло 10 минут;
// хранятся последние 30 снимков. Возвращает поля для новой записи партии
const HISTORY_EVERY = 10 * 60e3, HISTORY_KEEP = 30;
function historyPlan(path, current, doc, put, drop) {
  if (!path.startsWith(CLUB + '/games/') || !current || !current.d || current.deleted) return {};
  let ids = Array.isArray(current._hist) ? current._hist.slice() : [];
  const rev = (current._rev || 0) + 1, at = atMs(current._at) || Date.now();
  for (const [i, h] of (current.hist || []).entries()) { const id = 'legacy-' + rev + '-' + i; put(id, Object.assign({ owner: current.owner || doc.owner || null }, h)); ids.push(id); }
  let histAt = current._histAt || 0;
  if (current._dev !== doc._dev || Date.now() - histAt > HISTORY_EVERY) { const id = String(rev); put(id, { at, by: current._email || '', dev: current._dev || '', d: current.d, owner: current.owner || doc.owner || null }); ids.push(id); histAt = Date.now(); }
  while (ids.length > HISTORY_KEEP) drop(ids.shift());
  return { _hist: ids, _histAt: histAt };
}
function loadScript(src) {
  return new Promise((res, rej) => { const s = document.createElement('script'); s.src = src; s.onload = res; s.onerror = () => rej(new Error('load')); document.head.appendChild(s); });
}
// Подключение: у зрителя только чтение, у ведущего ещё и вход
function cloudInit(withAuth) {
  // подмена облака для проверок; подписка на вход — один раз, как и у настоящего подключения
  if (window.__fakeCloud) { Cloud.api = window.__fakeCloud; if (withAuth && !Cloud.withAuth && Cloud.api.onUser) { Cloud.withAuth = true; Cloud.api.onUser(u => { Cloud.user = u; onCloudUser(); }); } return Promise.resolve(); }
  if (Cloud.ready && (!withAuth || Cloud.withAuth)) return Cloud.ready;
  Cloud.withAuth = Cloud.withAuth || withAuth;
  Cloud.ready = (async () => {
    const base = `https://www.gstatic.com/firebasejs/${FB_VER}/`;
    if (!window.firebase) await loadScript(base + 'firebase-app-compat.js');
    if (!firebase.firestore) await loadScript(base + 'firebase-firestore-compat.js');
    if (withAuth && !firebase.auth) await loadScript(base + 'firebase-auth-compat.js');
    if (!firebase.apps.length) firebase.initializeApp(FB_CONFIG);
    const db = firebase.firestore();
    Cloud.api = {
      set: (path, data) => db.doc(path).set(data),
      del: path => db.doc(path).delete(),
      get: path => db.doc(path).get().then(s => (s.exists ? s.data() : null)),
      // null в патче — удалить поле
      update: (path, patch) => db.doc(path).update(Object.fromEntries(Object.entries(patch).map(([k, v]) => [k, v === null ? firebase.firestore.FieldValue.delete() : v]))),
      watch: (path, cb, onErr) => db.doc(path).onSnapshot(s => cb(s.exists ? s.data() : null, s.metadata.hasPendingWrites), onErr),
      watchCol: (path, cb, onErr) => db.collection(path).onSnapshot(s => cb(s.docChanges().map(c => ({ id: c.doc.id, data: c.type === 'removed' ? null : c.doc.data(), pending: c.doc.metadata.hasPendingWrites }))), onErr),
      listCol: path => db.collection(path).get().then(s => s.docs.map(d => ({id:d.id,data:d.data()}))),
      watchHistory: (path,cb,onErr) => db.collection(path).orderBy('at','desc').limit(30).onSnapshot(s=>cb(s.docChanges().map(c=>({id:c.doc.id,data:c.type==='removed'?null:c.doc.data()}))),onErr),
      now: () => firebase.firestore.FieldValue.serverTimestamp(),
      compareSet: (path, expected, doc) => db.runTransaction(async tx => {
        const ref = db.doc(path), snap = await tx.get(ref), current = snap.exists ? snap.data() : null;
        if ((current ? current._h : undefined) !== expected) { const e = new Error('conflict'); e.code = 'conflict'; e.remote = current; throw e; }
        const next = Object.assign({}, doc, historyPlan(path, current, doc, (id, data) => tx.set(ref.collection('history').doc(id), data), id => tx.delete(ref.collection('history').doc(id))), { _rev: (current && current._rev || 0) + 1 });
        tx.set(ref, next); return next;
      }),
    };
    if (withAuth) {
      const auth = firebase.auth();
      Object.assign(Cloud.api, { signIn: (e, p) => auth.signInWithEmailAndPassword(e, p), signOut: () => auth.signOut() });
      auth.onAuthStateChanged(u => { Cloud.user = u ? { email: u.email, uid: u.uid } : null; onCloudUser(); });
    }
  })();
  Cloud.ready.catch(() => { Cloud.ready = null; Cloud.status = 'offline'; Cloud.err = 'Нет связи с сервером'; });
  return Cloud.ready;
}

/* ---------- ведущий ---------- */
var onCloudUser = function () {
  if (typeof VIEW !== 'undefined' && VIEW) return;
  if (Cloud.user) { D.cloud = Object.assign({ on: true }, D.cloud, { email: Cloud.user.email }); if (!D.cloud.space) D.cloud.space = uid() + uid(); save(); syncStart(); }
  else stopSync();
  render();
};
let pubT = null;
function schedulePublish(delay) {
  if (!Cloud.user || !D.cloud || D.cloud.on === false || !D.cloud.space || !Sync.ready) return;
  clearTimeout(pubT); pubT = setTimeout(publishNow, delay ?? 1500);
}
const cleanJSON = x => JSON.parse(JSON.stringify(x));
function evStamp(ev) { return [ev.title, ev.closedAt || '', ...eveningGames(ev).map(g => g.id + ':' + (g.updated || 0) + g.status)].join('|'); }
// Всё, что видят зрители: путь документа → данные
function* publicBuildSteps() {
  const sp = 'public/' + D.cloud.space, docs = {};
  const context = publicationContext();
  const scope=publicScope(),cur=scope.game,current=scope.ev&&scope.ev.id||D.curEvening;
  const live = cur && cur.status !== 'finished' ? cur.id : null;
  docs[sp] = { updated: Date.now(), current, live, closedAt: scope.ev && scope.ev.closedAt || null,
    ui: { theme: themeId(), custom: { shape: shapeEff(), font: fontEff() }, roleIcons: D.ui.roleIcons !== false },
    roleNames: Object.fromEntries(Object.keys(L.MODES).map(m => [m, gsMode(m).roleNames || {}])),
    evenings: Object.values(D.evenings).filter(e => e.games.length).sort((a, b) => b.created - a.created).map(e => ({ id: e.id, title: e.title, created: e.created, games: eveningGames(e).filter(g => g.status === 'finished').length })) };
  Cloud.stamps = Cloud.stamps || {};
  const pids = new Set();
  for (const ev of Object.values(D.evenings)) {
    // пустой текущий вечер тоже публикуется: после удаления партий зрители должны увидеть, что их нет
    if (!ev.games.length && ev.id !== current) continue;
    const stamp = evStamp(ev);
    if (Cloud.stamps[ev.id] === stamp && ev.id !== current) continue;
    const vm = eveningVM(ev, context); docs[`${sp}/ev/${ev.id}`] = vm;
    vm.board.forEach(b => pids.add(b.pid));
    for (const g of eveningGames(ev)) {
      if (g.status === 'finished') docs[`${sp}/games/${g.id}`] = gameVM(g, context.results.get(g));
      else if (g.id === live) docs[`${sp}/games/${g.id}`] = liveVM(g);
    }
    Cloud.pendingStamps = Object.assign(Cloud.pendingStamps || {}, { [ev.id]: stamp });
    yield;
  }
  if (live && !docs[`${sp}/games/${live}`]) docs[`${sp}/games/${live}`] = liveVM(cur);
  // статистика за всё время для вкладки «Рейтинг» у зрителей
  const life = lifeList('all');
  docs[`${sp}/stats/all`] = { players: life.map(x => Object.assign({}, x, { recentGames: Object.values(D.games).filter(g => g.status === 'finished' && g.players.some(p => p.pid === x.pid)).sort((a,b) => b.created - a.created).slice(0,5).map(g => ({id:g.id,num:g.num})) })) };
  life.forEach(x => pids.add(x.pid));
  for (const P of Object.values(D.players)) if (P.key) { docs[`${sp}/players/${P.id}`] = { nick: P.nick, favRole: P.favRole || null, nicks: (P.nicks || []).map(x => ({ nick: x.nick, until: x.until })) }; pids.add(P.id); }
  rememberPublication(context);
  return { docs: shardPublic(docs), pids: [...pids] };
}
function buildPublic() { const steps=publicBuildSteps();let item;do{item=steps.next();}while(!item.done);return item.value; }
async function buildPublicLater(active) { const steps=publicBuildSteps();let item;do{if(!active()){const e=new Error('changed');e.code='changed';throw e;}item=steps.next();if(!item.done)await new Promise(r=>setTimeout(r,0));}while(!item.done);return item.value; }
// Фото для карточек: заранее кадрированное под рамку, чтобы зрителю не отдавать оригинал
async function publicPhoto(pid) {
  const P = D.players[pid]; if (!P || (!P.photo && !P.photoSrc)) return null;
  const src = P.photoSrc || (P.photoRef && Cloud.api ? (await Cloud.api.get(`${CLUB}/photos/${pid}-${P.photoRef}`) || {}).src : null) || P.photo;
  if (!src) return null;
  const im = await loadImage(src);
  const r = cropRect(im, P.crop, 720, 900);
  const LIMIT = 700000;
  let card = null;
  for (const [w, q] of [[720, 0.8], [720, 0.65], [720, 0.5], [576, 0.55], [480, 0.5]]) {
    const h = Math.round(w * 1.25), c = document.createElement('canvas'); c.width = w; c.height = h;
    c.getContext('2d').drawImage(im, r.x, r.y, r.w, r.h, 0, 0, w, h);
    card = c.toDataURL('image/jpeg', q); if (card.length < LIMIT) break;
  }
  const thumb = P.photo && P.photo.length < 150000 ? P.photo : null;
  return { card: card && card.length < LIMIT ? card : null, thumb };
}
async function publishNow() {
  if (!Cloud.user || !Sync.ready) return;
  if (Sync.busy) { schedulePublish(2000); return; }
  if (Cloud.busy) { schedulePublish(2000); return; }
  if (!navigator.onLine) { Cloud.status = 'offline'; paintCloud(); return; }
  Cloud.busy = true;
  const generation = Sync.generation, active = () => generation === Sync.generation && !!Cloud.user;
  const space=D.cloud.space;
  try {
    await cloudInit(true);
    if (!active()) return;
    // сначала убрать удалённое ведущим
    const drop = (D.cloud.drop || []).slice();
    for (const rel of drop) {
      if (!active()) return;
      const path = `public/${space}/${rel}`;
      if (Cloud.api.del) await withTimeout(Cloud.api.del(path), 20000);
      delete Cloud.last[path];
      D.cloud.drop = (D.cloud.drop || []).filter(x => x !== rel); save();
    }
    const version=U.dver;
    const { docs, pids } = await buildPublicLater(()=>active()&&version===U.dver);
    for (const [path, data] of Object.entries(docs).sort(([a], [b]) => (a.split('/').length === 2 ? 1 : 0) - (b.split('/').length === 2 ? 1 : 0))) {
      if (!active()) return;
      const clean = cleanJSON(data); const h = hashStr(JSON.stringify(Object.assign({}, clean, { updated: 0 })));
      if (Cloud.last[path] === h) continue;
      ensureDocSize(clean, path);
      await withTimeout(Cloud.api.set(path, clean), 20000); Cloud.last[path] = h;
    }
    for (const pid of pids) {
      if (!active()) return;
      const P = D.players[pid]; if (!P) continue;
      const key = 'photo:' + pid, h = hashStr(photoVersion(P) + JSON.stringify(P.crop) + (P.photo || ''));
      if (Cloud.last[key] === h) continue;
      const ph = await withTimeout(publicPhoto(pid), 15000);
      if(!active())return;
      await withTimeout(Cloud.api.set(`public/${space}/photos/${pid}`, ph || { card: null, thumb: null }), 20000); Cloud.last[key] = h;
    }
    Object.assign(Cloud.stamps, Cloud.pendingStamps || {}); Cloud.pendingStamps = {};
    Cloud.status = 'ok'; Cloud.at = Date.now(); Cloud.err = '';
  } catch (e) {
    if(!active())return;
    if(e.code==='changed'){schedulePublish(1500);return;}
    Cloud.status = 'error'; Cloud.err = e.code === 'too-large' ? e.message : /permission/i.test(String(e && (e.code || e.message))) ? 'Нет прав на запись: проверьте правила и UID' : 'Не удалось опубликовать, повторю позже';
    schedulePublish(15000);
  } finally { Cloud.busy = false; paintCloud(); }
}
function viewerLink() { return D.cloud && D.cloud.space ? `${location.origin}${location.pathname.replace(/index\.html$/, '')}?v=${D.cloud.space}` : ''; }
function cloudStatusText() {
  if (Cloud.status === 'ok') return 'Опубликовано в ' + new Date(Cloud.at).toLocaleTimeString('ru-RU', { hour: '2-digit', minute: '2-digit' });
  if (Cloud.status === 'offline') return 'Нет сети. Опубликую, когда появится';
  if (Cloud.status === 'error') return Cloud.err;
  return 'Ожидает первой публикации';
}
function paintCloud() { const el = document.getElementById('cloudStatus'); if (el) el.textContent = cloudStatusText(); }
window.addEventListener('online', () => { if (Cloud.user) schedulePublish(500); else if (D && D.cloud && D.cloud.email && !VIEW) cloudInit(true); });
function cloudSection() {
  if (!Cloud.user) return `<div class="card">
    <div class="small muted" style="margin-bottom:10px">Зрители по ссылке увидят состав стола, кто выбыл после объявления, итоги партий, очки и карточки. Ночные ходы и роли в идущей партии не публикуются.</div>
    <label class="field"><span>Почта ведущего</span><input id="cEmail" type="email" autocomplete="username" value="${esc(U.cEmail || (D.cloud && D.cloud.email) || '')}"></label>
    <label class="field"><span>Пароль</span><input id="cPass" type="password" autocomplete="current-password"></label>
    ${Cloud.err ? `<div class="warn">${esc(Cloud.err)}</div>` : ''}
    <button class="btn gold block" data-a="cloudSignIn">Войти</button></div>`;
  return `<div class="card list">
    <div class="li"><span class="main">Вход: ${esc(Cloud.user.email)}<br><span class="small muted" id="cloudStatus">${esc(cloudStatusText())}</span></span></div>
    <div class="li"><span class="main">Клуб${Sync.role ? ` · ${Sync.role === 'admin' ? 'админ' : 'ведущий'}` : ''}<br><span class="small muted" id="syncStatus">${esc(syncText())}</span></span></div>
    <button class="li" data-a="cloudToggle"><span class="main">Публиковать для зрителей</span><span class="sw${D.cloud.on !== false ? ' on' : ''}"></span></button></div>
  ${membersSection()}
  <div class="btns"><button class="btn gold" data-a="cloudShare">Ссылка для зрителей</button><button class="btn" data-a="cloudNow">Опубликовать сейчас</button></div>
  ${viewerLink() ? '<div class="sp"></div><button class="btn block" data-a="cloudViewer">Посмотреть как игрок</button>' : ''}
  <div class="sp"></div><button class="btn ghost block" data-a="cloudSignOut">Выйти</button>
  <div class="quiet-tools"><button data-a="backupList">Автокопии</button><button data-a="trashList">Корзина</button><button data-a="corrections">Журнал исправлений</button><button data-a="statusPanel">Состояние</button></div>
  <div class="quiet-tools"><button data-a="resultsQR">QR результатов</button><button data-a="privacyPanel">Доступ игроков</button></div>`;
}
Object.assign(ACT, {
  cloudViewer() {
    const url = viewerLink();
    if (!url) { toast('Сначала подключите облако в настройках'); return; }
    window.open(url, '_blank', 'noopener');
  },
  async cloudSignIn() {
    const e = ($('#cEmail') || {}).value, p = ($('#cPass') || {}).value;
    U.cEmail = e;
    if (!e || !p) { toast('Введите почту и пароль'); return; }
    toast('Вхожу…');
    try { await cloudInit(true); await Cloud.api.signIn(e.trim(), p); Cloud.err = ''; toast('Вход выполнен'); }
    catch (err) { const c = String(err && (err.code || err.message)); Cloud.err = /invalid|wrong|not-found|credential/i.test(c) ? 'Неверная почта или пароль' : /unauthorized-domain/i.test(c) ? 'Адрес сайта не добавлен в Authorized domains' : /network|load/i.test(c) ? 'Нет связи с сервером' : 'Не удалось войти'; render(); }
  },
  cloudSignOut() { openSheet({ type: 'logout' }); },
  cloudToggle() { mut(() => { D.cloud.on = D.cloud.on === false; }); if (D.cloud.on !== false) schedulePublish(0); },
  cloudNow() { Cloud.last = {}; Cloud.stamps = {}; schedulePublish(0); toast('Публикую…'); },
  async cloudShare() {
    const url = viewerLink();
    try { if (navigator.share) { await navigator.share({ title: 'Мафия: результаты', url }); return; } } catch (e) { if (e.name === 'AbortError') return; }
    try { await navigator.clipboard.writeText(url); toast('Ссылка скопирована'); } catch (e) { openSheet({ type: 'text', title: 'Ссылка для зрителей', text: url }); }
  },
});

/* ---------- зритель ---------- */
// Гостевые входы по ссылке: зритель (?v=), правка своей карточки (?e=), игрок партии без ведущего (?r=)
const VIEW = new URLSearchParams(location.search).get('v');
const ROOM = (() => { const r = new URLSearchParams(location.search).get('r'); return r && /^[a-zA-Z0-9_-]{8,80}$/.test(r) ? r : null; })();
const V = { space: VIEW, index: null, ev: {}, games: {}, photos: {}, subs: {}, tab: 'live', evSel: null, gameOpen: null, err: '' };
function vWatch(path, cb) {
  V.receivers = V.receivers || {}; V.receivers[path] = cb;
  if (V.snapshots && Object.prototype.hasOwnProperty.call(V.snapshots, path) && !V.subs[path]) cb(expandPublic(path, V.snapshots[path]));
  if (!Cloud.api || !navigator.onLine) return;
  if (V.subs[path]) return;
  V.subs[path] = Cloud.api.watch(path, d => { V.errors=V.errors||{};delete V.errors[path];V.err=Object.values(V.errors)[0]||'';cacheViewerDoc(path, d); cb(expandPublic(path, d)); renderViewer(); }, () => { V.errors=V.errors||{};V.errors[path]='Не удалось загрузить данные';V.err=V.errors[path];renderViewer(); });
}
function vPhoto(pid) { if (!V.photos[pid]) { V.photos[pid] = {}; vWatch(`public/${V.space}/photos/${pid}`, d => { V.photos[pid] = d || {}; if (U.gal) galRefreshViewer(); }); } const p = V.photos[pid] || {}; return { thumb: p.thumb, src: p.card, crop: null }; }
function vEvening() { const id = V.evSel || (V.index && V.index.current); if (id) vWatch(`public/${V.space}/ev/${id}`, d => { V.ev[id] = d; }); return id ? V.ev[id] : null; }
function vStatsList() { vWatch(`public/${V.space}/stats/all`, d => { V.stats = d; }); return V.stats ? V.stats.players : null; }
function vGame(id) { if (id) vWatch(`public/${V.space}/games/${id}`, d => { V.games[id] = d; }); return id ? V.games[id] : null; }
async function startViewer() {
  document.title = 'Мафия: результаты';
  await restoreViewerCache();
  renderViewer();
  if (!navigator.onLine) { V.err = 'Нет сети: показана сохранённая копия'; renderViewer(); return; }
  try { await cloudInit(false); vWatch(`public/${V.space}`, d => { V.index = d; if (!d) V.err = 'По этой ссылке пока ничего не опубликовано. Проверьте ссылку или загляните позже.'; else V.err = ''; if (d && d.ui) Object.assign(D.ui, d.ui); }); }
  catch (e) { V.err = 'Нет связи с сервером. Проверьте интернет и обновите страницу.'; renderViewer(); }
}
function vRow(r, showRole, gameId) {
  const tag = showRole && gameId ? 'button' : 'div';
  return `<div class="prow${r.alive ? '' : ' dead'}${nickHlById(r.skin)}"><${tag} class="prow-m"${tag === 'button' ? ` data-a="vGamePlayerCard" data-g="${gameId}" data-p="${r.pid}"` : ''}><span class="seatn">${r.seat}</span><span class="pinfo"><span class="pnick"><span class="k">${esc(r.nick)}</span></span>
    ${!showRole && r.alive && (r.nomBy != null || r.drunk) ? `<span class="pmeta">${r.nomBy != null ? `<span class="st-nom">выставлен игроком ${r.nomBy}</span>` : ''}${r.drunk ? '<span class="st-warn">напоен</span>' : ''}</span>` : ''}
    ${showRole ? `<span class="pmeta"><span class="${'team-' + r.team}">${roleH(r.role)}</span><span class="sepd"></span>${esc(r.fate)}${r.fouls != null ? `<span class="sepd"></span>фолов ${r.fouls}` : ''}</span>${r.awards && r.awards.length ? `<span class="aws">${awardChips(r.awards, r.pid)}</span>` : ''}` : r.alive ? '' : '<span class="pmeta">выбыл</span>'}</span>
    ${showRole && r.pts != null ? `<span class="pts">${pts(r.pts)}</span>` : ''}${!showRole && (r.fouls || r.foulsCleared) ? `<span class="pts small">${fdash(r.fouls, r.foulsCleared)}</span>` : ''}</${tag}></div>`;
}
function vGameView(g) {
  if (!g) return '<div class="empty"><b>Загружаю…</b></div>';
  V.mode = g.mode || 'village';
  if (g.kind === 'live') {
    const alive = g.players.filter(p => p.alive).length;
    return `<div class="step center"><div class="kind">Партия ${g.num}</div><div class="st">${esc(g.phase)}</div><div class="hint">За столом ${g.players.length}, в игре ${alive}</div>${g.speaker ? `<div class="st">${esc(g.speaker.kind)}: ${g.speaker.seat}. ${esc(g.speaker.nick)}</div>` : ''}${g.vote ? `<div class="hint">Голосование${g.vote.counts.map(x => `<br>${x.seat}. ${esc(x.nick)} — ${x.n}`).join('')}</div>` : ''}</div>
      <div class="plist">${g.players.map(p => vRow(p, false)).join('')}</div>`;
  }
  return `<div class="step center"><div class="kind">Партия ${g.num}</div><div class="st ${winCls(g.winner) || ''}">${WIN_TEXT[g.winner || 'none']}</div>${g.emergency ? '<div class="hint">Аварийная партия</div>' : ''}</div>
    <div class="hint">Нажмите на игрока, чтобы открыть его карточку за партию</div>
    <div class="plist">${g.rows.map(r => vRow(r, true, g.id)).join('')}</div>
    <div class="sp"></div><button class="btn block" data-a="vGameImg" data-v="${g.id}">Скачать карточку партии</button>
    ${g.log && g.log.length ? `<div class="sp"></div><button class="btn block" data-a="vLogTxt" data-v="${g.id}">Скачать журнал</button>
    <details class="vlog"><summary>Журнал партии</summary>${g.rules ? `<div class="card"><b>Правила партии</b><div class="small" style="margin-top:6px">${g.rules.map(esc).join('<br>')}</div></div>` : ''}${g.log.map(x => `<div class="card"><b>${esc(x.t)}</b><div class="small" style="margin-top:6px">${x.lines.map(publicLogHTML).join('<br>')}</div></div>`).join('')}</details>` : ''}`;
}
function renderViewer() {
  if (!VIEW) return;
  applyTheme();
  let body = '', title = 'Мафия', sub = '';
  const ix = V.index;
  if (V.err && !ix) body = `<div class="empty"><b>Ошибка</b>${esc(V.err)}</div>`;
  else if (!ix) body = `<div class="empty"><b>Загружаю…</b>Результаты появятся через пару секунд.</div>`;
  else if (V.gameOpen) { const g = vGame(V.gameOpen); title = g ? 'Партия ' + g.num : 'Партия'; body = `<button class="btn ghost block" data-a="vBack">Назад</button><div class="sp"></div>` + vGameView(g); }
  else if (V.tab === 'live') {
    title = 'Сейчас';
    const g = ix.live ? vGame(ix.live) : null;
    body = ix.live ? vGameView(g) : `<div class="empty"><b>Сейчас партия не идёт</b>Итоги сыгранных партий — на вкладке «Вечер».</div>`;
  } else if (V.tab === 'eve') {
    const e = vEvening(); title = e ? e.title : 'Вечер'; sub = e ? fmtDate(e.created) : '';
    body = !e ? '<div class="empty"><b>Загружаю…</b></div>' : `
      ${e.closedAt ? '<div class="banner">Вечер завершён</div>' : ''}
      ${V.evSel && V.evSel !== ix.current ? `<div class="banner edit"><span class="grow">Архивный вечер</span><button class="btn sm" data-a="vEv" data-v="">К текущему</button></div>` : ''}
      ${evTiles(e.total, e.playersCount, e.wins, e.withThird)}
      ${e.total ? `<div class="sp"></div><button class="btn gold block" data-a="vGal">Карточки и листы итогов</button><div class="sp"></div><button class="btn block" data-a="vEveningLogTxt" ${V.logDownloading ? 'disabled' : ''}>${V.logDownloading ? 'Готовлю журнал…' : 'Скачать журнал вечера'}</button>` : ''}
      <h2>Очки вечера</h2>
      ${e.board.length ? `<div class="card list">${e.board.map(x => `<button class="li${nickHlById(x.skin)}" data-a="vGal" data-p="${x.pid}"><span class="place">${x.place}</span>${vAvatar(x)}<span class="main"><b>${esc(x.nick)}</b><br><span class="small muted">игр ${x.games}, побед ${x.wins}</span>${x.titles.length ? `<span class="aws">${awardChips(x.titles, x.pid)}</span>` : ''}</span><span class="pts">${pts(x.pts)}</span></button>`).join('')}</div>` : '<div class="card muted small">Очки появятся после первой завершённой партии.</div>'}
      <h2>Партии</h2>
      <div class="card list">${e.games.map(g => `<button class="li" data-a="vGame" data-v="${g.id}"><span class="main"><b>Партия ${g.num}</b><br><span class="small ${winCls(g.winner) || 'muted'}">${g.status === 'finished' ? WIN_TEXT[g.winner || 'none'] + (g.emergency ? ', аварийная' : '') : 'идёт'}</span></span></button>`).join('') || '<div class="small muted" style="padding:10px 0">Партий пока нет.</div>'}</div>`;
  } else if (V.tab === 'rate') {
    const list = vStatsList(), awardsView = V.rateView === 'awards' && !V.prof;
    title = V.prof ? 'Профиль' : awardsView ? 'Награды' : 'Рейтинг'; sub = V.prof ? '' : 'За всё время';
    const seg = `<div class="seg" style="margin-bottom:12px">${[['rating', 'Рейтинг'], ['awards', 'Награды']].map(([k, t]) => `<button class="${(V.rateView || 'rating') === k ? 'on' : ''}" data-a="vRateView" data-v="${k}">${t}</button>`).join('')}</div>`;
    body = !list ? '<div class="empty"><b>Загружаю…</b></div>' : V.prof ? profileHTML(list.find(x => x.pid === V.prof), false) : seg + (awardsView ? awardsCatalogHTML(list) : ratingHTML(list, 'vLifeProf'));
  } else {
    title = 'Архив';
    body = `<div class="card list">${(ix.evenings || []).map(e => `<button class="li" data-a="vEv" data-v="${e.id}"><span class="main"><b>${esc(e.title)}</b><br><span class="small muted">${fmtDate(e.created)}, партий ${e.games}</span></span></button>`).join('') || '<div class="small muted" style="padding:10px 0">Пока пусто.</div>'}</div>`;
  }
  $('#app').innerHTML = `<header class="top"><div class="ttl">${esc(title)}${sub ? `<small>${esc(sub)}</small>` : ''}</div></header>
    <main>${U.updateReady ? '<div class="banner"><span class="grow">Готова новая версия</span><button class="btn sm" data-a="appUpdate">Обновить</button></div>' : ''}${body}<div class="sig flick" data-flick="MIHSTA">by Mihsta</div></main>
    <nav class="tabs four">${[['live', 'Сейчас', I.game], ['eve', 'Вечер', I.eve], ['rate', 'Рейтинг', I.ppl], ['arch', 'Архив', I.log]].map(([k, t, ic]) => `<button class="${V.tab === k && !V.gameOpen ? 'on' : ''}" data-a="vTab" data-v="${k}">${ic}<span>${t}</span></button>`).join('')}</nav>`;
  renderSheet();
  decorateViewer();
}
function vAvatar(x, big) { const p = vPhoto(x.pid); return `<span class="avatar${big ? ' big' : ''}">${p.thumb ? `<img src="${esc(p.thumb)}" alt="">` : esc(x.nick.slice(0, 1).toUpperCase())}</span>`; }
function galItemsViewer(e) {
  const items = [{ kind: 'eve', title: 'Итоги вечера', draw: () => drawEveningVM(e) }, { kind: 'board', title: 'Таблица очков', draw: () => drawBoardVM(e, vPhoto) }];
  e.games.filter(g => g.status === 'finished').forEach(g => { vGame(g.id); items.push({ kind: 'game', id: g.id, title: `Партия ${g.num}`, draw: () => V.games[g.id] && V.games[g.id].kind === 'game' ? drawGameVM(V.games[g.id]) : drawEveningVM(e) }); });
  e.board.forEach(b => items.push({ kind: 'card', id: b.pid, title: b.nick, draw: () => cardCanvasVM(e.cards[b.pid], vPhoto(b.pid)) }));
  return items;
}
function galRefreshViewer() { const G = U.gal; if (!G || !G.viewer) return; G.ver++; G.cache = {}; if (G.grid) G.items.forEach((_, i) => galLoad(i)); else galMeta(); }
Object.assign(ACT, {
  vGamePlayerCard(d) { const vm = V.games[d.g]; if (vm) openGamePlayerGallery(vm, d.p, vPhoto, true); },
  vTab(d) { V.tab = d.v; V.gameOpen = null; V.prof = null; renderViewer(); scrollTop(); },
  vLifeProf(d) { V.prof = d.p; renderViewer(); scrollTop(); },
  async vEveningLogTxt() {
    const ev=vEvening(); if (!ev || V.logDownloading) return;
    const list=ev.games.filter(g=>g.status==='finished'), games=[];
    if (!list.length) return toast('Нет завершённых партий');
    V.logDownloading=true;renderViewer();
    try {
      for(let i=0;i<list.length;i+=4) games.push(...await Promise.all(list.slice(i,i+4).map(async g=>{
        const key='public/'+V.space+'/games/'+g.id;
        let doc=V.snapshots && V.snapshots[key];
        if(navigator.onLine && Cloud.api) { doc=await withTimeout(Cloud.api.get(key),15000);cacheViewerDoc(key,doc); }
        if(doc && doc._chunked) for(const id of doc.parts) {
          const part=key+'/parts/'+id;
          if(navigator.onLine && Cloud.api) cacheViewerDoc(part,await withTimeout(Cloud.api.get(part),15000));
        }
        const vm=expandPublic(key,doc);
        if (!vm || vm.kind!=='game' || vm.status!=='finished' || vm.ev!==ev.id || !Array.isArray(vm.log) || !Array.isArray(vm.rows)) throw new Error('incomplete');
        return vm;
      })));
      saveEveningLog(ev,games);
    } catch { toast(navigator.onLine ? 'Не удалось загрузить все партии. Повторите скачивание' : 'Журнал сохранён не полностью. Подключитесь к сети и повторите скачивание'); }
    finally { V.logDownloading=false;renderViewer(); }
  },
  vLogTxt(d) { const vm = V.games[d.v]; if (vm) saveLog(vm); },
  vGameImg(d) { const vm = V.games[d.v]; if (vm) shareFiles([{ fn: () => drawGameVM(vm), name: `партия-${vm.num}.png` }]); },
  vRateView(d) { V.rateView = d.v; V.prof = null; renderViewer(); },
  vLifeBack() { V.prof = null; renderViewer(); },
  vLifeCards(d) { openLifeGallery(V.stats.players, d.p, vPhoto, true); },
  vEv(d) { V.evSel = d.v || null; V.tab = 'eve'; renderViewer(); scrollTop(); },
  vGame(d) { V.personalOpen = false; V.gameOpen = d.v; renderViewer(); scrollTop(); },
  vBack() { V.gameOpen = null; renderViewer(); },
  vGal(d) {
    const e = vEvening(); if (!e) return; const items = galItemsViewer(e);
    const i = d.p ? Math.max(0, items.findIndex(x => x.kind === 'card' && x.id === d.p)) : 0;
    U.gal = { ev: e.id, items, i, cache: {}, ver: 1, grid: !d.p, viewer: true }; renderGallery();
  },
});

/* ---------- личный ключ редактора карточки ---------- */
// Ссылка ?e=пространство~игрок~ключ даёт право менять только свою карточку: фото, кадр, ник, любимую роль.
// Правка уходит во «входящие», которые читает только ведущий; телефон ведущего применяет её сразу.
const EDIT = (() => { const e = new URLSearchParams(location.search).get('e'); if (!e) return null; const [space, pid, key] = e.split('~'); return space && pid && key ? { space, pid, key } : null; })();
// На гостевом входе нет своей базы: ничего не сохраняется и не синхронизируется
const GUEST = !!(VIEW || EDIT || ROOM);
const newKey = () => Array.from(crypto.getRandomValues(new Uint8Array(24)), b => b.toString(16).padStart(2, '0')).join('');
function editLink(pid) { const P = D.players[pid]; return P && P.key && D.cloud && D.cloud.space ? `${location.origin}${location.pathname.replace(/index\.html$/, '')}?e=${D.cloud.space}~${pid}~${P.key}` : ''; }
function keySection(pid) {
  const P = D.players[pid]; if (!P) return '';
  if (!Cloud.user) return `<div class="card small muted" style="margin-top:12px">Ключ редактора даёт игроку ссылку, по которой он сам меняет фото, ник и любимую роль. Для этого войдите в «Настройки → Зрители по ссылке».</div>`;
  if (!P.key) return `<div class="sp"></div><button class="btn block" data-a="keyCreate" data-p="${pid}">Создать ключ редактора</button>
    <div class="small muted" style="margin:6px 2px 0">Игрок получит ссылку и сможет сам менять фото, ник и любимую роль. Очки и награды он изменить не может.</div>`;
  return `<div class="card" style="margin-top:12px"><b>Ключ редактора</b><div class="small muted" style="margin:4px 0 10px">Правки игрока применяются сразу, когда ваш телефон в сети.</div>
    <div class="btns"><button class="btn gold" data-a="keyShare" data-p="${pid}">Отправить ссылку</button><button class="btn" data-a="keyQR" data-p="${pid}">QR-код</button></div><div class="sp"></div>
    <div class="btns"><button class="btn ghost" data-a="keyRotate" data-p="${pid}">Сменить ключ</button><button class="btn ghost" data-a="keyOff" data-p="${pid}">Отключить</button></div></div>`;
}
async function keyWrite(pid, key) { await cloudInit(true); await Cloud.api.set(`keys/${D.cloud.space}_${pid}`, { key, space: D.cloud.space, pid }); }
Object.assign(ACT, {
  async keyCreate(d) {
    const key = newKey();
    try { await keyWrite(d.p, key); } catch (e) { toast('Не удалось создать ключ: нет связи или прав'); return; }
    D.players[d.p].key = key; if (U.sheet && U.sheet.type === 'editPlayer') U.sheet._keyed = true;
    save(); watchInbox(); schedulePublish(0); renderSheet(); toast('Ключ создан');
  },
  async keyRotate(d) {
    const key = newKey();
    try { await keyWrite(d.p, key); } catch (e) { toast('Не удалось сменить ключ'); return; }
    D.players[d.p].key = key; save(); renderSheet(); toast('Старая ссылка больше не работает');
  },
  async keyOff(d) {
    try { await Cloud.api.del(`keys/${D.cloud.space}_${d.p}`); } catch (e) { toast('Не удалось отключить ключ'); return; }
    delete D.players[d.p].key; save(); renderSheet(); toast('Ключ отключён');
  },
  async keyShare(d) {
    const url = editLink(d.p), nick = D.players[d.p].nick;
    try { if (navigator.share) { await navigator.share({ title: `Карточка ${nick}`, text: `${nick}, по этой ссылке можно самому поменять фото, ник и любимую роль на своей карточке:`, url }); return; } } catch (e) { if (e.name === 'AbortError') return; }
    try { await navigator.clipboard.writeText(url); toast('Ссылка скопирована'); } catch (e) { openSheet({ type: 'text', title: 'Ссылка редактора', text: url }); }
  },
  keyQR(d) {
    const q = qrcode(0, 'M'); q.addData(editLink(d.p)); q.make();
    openSheet({ type: 'info', title: `Ключ: ${D.players[d.p].nick}`, text: 'Пусть игрок наведёт камеру телефона на код. Ссылка откроет редактор его карточки.',
      html: `<div class="qr">${q.createSvgTag({ cellSize: 6, margin: 3, scalable: true })}</div>` });
  },
});
// Входящие правки игроков: ведущий применяет их сразу
Cloud.inbox = {};
function watchInbox() {
  if (!Cloud.user || !Sync.ready || !D.cloud || !D.cloud.space || !Cloud.api) return;
  const generation=Sync.generation,space=D.cloud.space;
  for (const P of Object.values(D.players)) {
    if (!P.key || Cloud.inbox[P.id]) continue;
    Cloud.inbox[P.id] = Cloud.api.watch(`inbox/${space}_${P.id}`, d => {if(generation===Sync.generation&&Cloud.user&&D.cloud.space===space)applyInbox(P.id,d);}, () => {});
  }
}
function applyInbox(pid, d) {
  const P = D.players[pid]; if (!P || !P.key || !d || d.key !== P.key || !Number.isFinite(d.at) || d.at > Date.now() + 300000 || d.at <= (P.inboxAt || 0)) return;
  const nickNew = typeof d.nick === 'string' ? d.nick.trim().slice(0, 40) : '';
  mut(() => {
    if (nickNew && nickNew !== P.nick) { if (nickTaken(nickNew, pid)) setTimeout(() => toast(`${P.nick} хотел сменить ник на «${nickNew}», но он занят`), 1800); else renamePlayer(pid, nickNew, 'player'); }
    if (d.favRole === null || d.favRole === '' || L.ROLES[d.favRole]) P.favRole = d.favRole || null;
    if (d.photo && validPhoto(d.photo.src) && (!d.photo.thumb || validPhoto(d.photo.thumb))) { P.photoSrc = d.photo.src; P.crop = validCrop(d.photo.crop) ? d.photo.crop : null; P.photo = d.photo.thumb || P.photo; }
    P.inboxAt = d.at;
  });
  toast(`${P.nick} обновил свою карточку`);
}
const _onCloudUser = onCloudUser;
const validPhoto = src => typeof src === 'string' && src.length <= 950000 && /^data:image\/(?:jpeg|png|webp);base64,[a-zA-Z0-9+/=]+$/.test(src);
const validCrop = c => c && ['cx', 'cy', 'z'].every(k => Number.isFinite(c[k])) && c.z > 0 && c.z <= 20 && c.cx >= 0 && c.cx <= 1 && c.cy >= 0 && c.cy <= 1;
onCloudUser = function () { _onCloudUser(); if (Cloud.user) setTimeout(watchInbox, 500); };

/* ---------- режим редактора карточки у игрока ---------- */
const ED = { prof: null, photo: null, card: null, nick: '', favRole: '', newPhoto: null, status: '', err: '', loaded: false, prevT: null };
async function startEditor() {
  document.title = 'Моя карточка';
  renderEditor();
  try {
    await cloudInit(false);
    const sp = `public/${EDIT.space}`;
    Cloud.api.watch(`${sp}/players/${EDIT.pid}`, d => { const first = !ED.prof; ED.prof = d; ED.loaded = true; if (d && first) { ED.nick = d.nick; ED.favRole = d.favRole || ''; } renderEditor(); }, () => { ED.err = 'Не удалось загрузить карточку'; renderEditor(); });
    Cloud.api.watch(`${sp}/photos/${EDIT.pid}`, d => { ED.photo = d; editorPreview(); });
    const evSeen = {};
    Cloud.api.watch(sp, ix => { if (ix && ix.ui) Object.assign(D.ui, ix.ui); if (ix && ix.current && !evSeen[ix.current]) { evSeen[ix.current] = 1; Cloud.api.watch(`${sp}/ev/${ix.current}`, e => { ED.card = e && e.cards ? e.cards[EDIT.pid] || null : null; renderEditor(); }); } });
  } catch (e) { ED.err = 'Нет связи с сервером. Проверьте интернет и обновите страницу.'; renderEditor(); }
}
function editorPhotoNow() { return ED.newPhoto ? { src: ED.newPhoto.src, crop: ED.newPhoto.crop } : ED.photo && ED.photo.card ? { src: ED.photo.card, crop: null } : {}; }
function editorPreview() {
  clearTimeout(ED.prevT);
  ED.prevT = setTimeout(async () => {
    const im = $('#edPrev'); if (!im || !ED.card) return;
    const c = await cardCanvasVM(Object.assign({}, ED.card, { nick: ED.nick || ED.card.nick, favRole: ED.favRole || null }), editorPhotoNow());
    im.src = c.toDataURL('image/jpeg', 0.85);
  }, 250);
}
function renderEditor() {
  applyTheme();
  let body;
  if (ED.err && !ED.prof) body = `<div class="empty"><b>Ошибка</b>${esc(ED.err)}</div>`;
  else if (!ED.loaded) body = `<div class="empty"><b>Загружаю…</b></div>`;
  else if (!ED.prof) body = `<div class="empty"><b>Ссылка не работает</b>Попросите ведущего прислать новую ссылку на вашу карточку.</div>`;
  else {
    const thumb = ED.newPhoto ? ED.newPhoto.thumb : ED.photo && ED.photo.thumb;
    const old = (ED.prof.nicks || []).slice().reverse().map(x => esc(x.nick)).join(', ');
    body = `${ED.card ? `<div class="cardprev flick" data-flick="MXTA"><img id="edPrev" alt="Моя карточка"></div>` : `<div class="center"><span class="avatar big">${thumb ? `<img src="${esc(thumb)}" alt="">` : esc((ED.nick || '?').slice(0, 1).toUpperCase())}</span></div>`}
      <div class="sp"></div>
      <div class="btns"><button class="btn" data-a="edPhoto">${thumb || (ED.photo && ED.photo.card) ? 'Другое фото' : 'Добавить фото'}</button><button class="btn" data-a="edCrop" ${ED.newPhoto ? '' : 'disabled'}>Кадрировать</button></div>
      <div class="sp"></div>
      <label class="field"><span>Ник</span><input id="edNick" value="${esc(ED.nick)}" data-i="edNick" autocomplete="off" maxlength="40"></label>
      ${old ? `<div class="small muted" style="margin:-6px 2px 12px">Прежние ники: ${old}</div>` : ''}
      <label class="field"><span>Любимая роль</span><select data-c="edFav"><option value="">Не выбрана</option>${L.ROLE_ORDER.map(r => `<option value="${r}" ${ED.favRole === r ? 'selected' : ''}>${roleName(r)}</option>`).join('')}</select></label>
      ${ED.err ? `<div class="warn">${esc(ED.err)}</div>` : ''}
      <button class="btn gold block" data-a="edSave">Сохранить</button>
      ${ED.status ? `<div class="small muted center" style="margin-top:10px">${esc(ED.status)}</div>` : ''}
      <div class="small muted" style="margin-top:14px">Очки, награды и статистика считаются по партиям, их меняет только ведущий.</div>`;
  }
  $('#app').innerHTML = `<header class="top"><div class="ttl">Моя карточка${ED.prof ? `<small>${esc(ED.prof.nick)}</small>` : ''}</div></header><main>${body}<button class="btn ghost block" data-a="myResults">Мои результаты и награды</button><div class="sig flick" data-flick="MIHSTA">by Mihsta</div></main>`;
  renderSheet(); editorPreview();
}
async function editorPhoto(f) {
  try {
    const src = await fileToSrc(f, 1280);
    openCrop(src, null, (crop, thumb) => { ED.newPhoto = { src, crop, thumb }; ED.status = ''; renderEditor(); });
  } catch (e) { toast('Не удалось открыть фото'); }
}
Object.assign(ACT, {
  edPhoto() { $('#photoIn').click(); },
  edCrop() { const p = ED.newPhoto; openCrop(p.src, p.crop, (crop, thumb) => { Object.assign(ED.newPhoto, { crop, thumb }); renderEditor(); }); },
  async edSave() {
    const nickNew = (ED.nick || '').trim();
    if (!nickNew) { toast('Введите ник'); return; }
    const data = { key: EDIT.key, nick: nickNew, favRole: ED.favRole || null, at: Date.now() };
    if (ED.newPhoto) data.photo = { src: ED.newPhoto.src, crop: ED.newPhoto.crop, thumb: ED.newPhoto.thumb };
    if (JSON.stringify(data).length > 950000) { ED.err = 'Фото слишком большое, выберите другое'; renderEditor(); return; }
    ED.status = 'Сохраняю…'; ED.err = ''; renderEditor();
    try { await Cloud.api.set(`inbox/${EDIT.space}_${EDIT.pid}`, data); ED.status = 'Сохранено. Карточка обновится у всех, как только у ведущего откроется приложение.'; }
    catch (e) { ED.status = ''; ED.err = /permission/i.test(String(e && (e.code || e.message))) ? 'Ключ недействителен. Попросите ведущего прислать новую ссылку.' : 'Не удалось сохранить. Проверьте интернет.'; }
    renderEditor();
  },
});
document.addEventListener('input', e => { if (e.target.dataset.i === 'edNick') { ED.nick = e.target.value; editorPreview(); } });
document.addEventListener('change', e => { if (e.target.dataset.c === 'edFav') { ED.favRole = e.target.value; editorPreview(); } });

/* ---------- синхронизация клуба ----------
   Правда живёт в облаке клуба, на каждом телефоне — полная копия, приложение работает и без сети.
   Данные разбиты на записи: каждый игрок, вечер, партия и правила клуба — отдельный документ,
   поэтому правки разных партий не мешают друг другу. Если одну партию меняли на двух телефонах,
   остаётся последняя правка, а предыдущая сохраняется в истории партии — её можно вернуть.
   Права проверяет сам Firebase: партии меняет их ведущий или админ, остальное — любой участник клуба. */
const CLUB = 'clubs/main', ADMIN_UID = 'IHmWxBxYKgWMwC5WP836kTccmJk1';
const KINDS = { p: 'players', e: 'evenings', g: 'games', t: 'trash' };
const Sync = { state: 'off', role: null, club: null, remote: {}, loaded: {}, ready: false, pushT: null, busy: false, requests: [], err: '', conflicts: {}, denied: {}, unsubs: [], generation: 0 };
const syncHash = o => { const s = JSON.stringify(o); let h = 2166136261; for (let i = 0; i < s.length; i++) { h ^= s.charCodeAt(i); h = Math.imul(h, 16777619); } return (h >>> 0).toString(36) + '.' + s.length.toString(36); };
const atMs = v => (v && v.toMillis ? v.toMillis() : +v || 0);
const syncPath = key => (key === 's:modes' ? `${CLUB}/meta/settings` : `${CLUB}/${KINDS[key[0]]}/${key.slice(2)}`);
// Запись так, как она уходит в облако. Вычисляемые поля не синхронизируются:
// список партий вечера собирается на каждом телефоне из самих партий (иначе два стола спорят об одной записи).
// Исходник фото уходит отдельным документом, в записи игрока — только его отпечаток
function syncForm(key, obj) {
  if (!obj) return obj;
  if (key[0] === 'e') { const o = Object.assign({}, obj, { games: [] }); delete o.maxNum; return o; }
  if (key[0] !== 'p') return obj;
  if (!obj.photo && !obj.photoSrc) { const o = Object.assign({},obj); delete o.photoRef; return o; }
  if (!obj.photoSrc) return obj;
  const o = Object.assign({}, obj, { photoRef: photoVersion(obj) }); delete o.photoSrc; return o;
}
// Как записи считались до перестройки — для бережного переноса отметок синхронизации
function syncFormV1(key, obj) { return key[0] === 'e' ? obj : syncForm(key, obj); }
// Книга синхронизации: h — отпечаток последней согласованной версии (по нему видно, есть ли свои правки),
// s — отпечаток, под которым эта версия лежит в облаке (по нему облако сверяет запись), b — сама версия для слияния правок
function syncBook() {
  const b = D.sync = D.sync || { h: {} };
  if (b.v !== 2) {
    const recs = {};
    for (const [id, p] of Object.entries(D.players)) recs['p:' + id] = p;
    for (const [id, e] of Object.entries(D.evenings)) recs['e:' + id] = e;
    for (const [id, g] of Object.entries(D.games)) recs['g:' + id] = g;
    for (const [id, t] of Object.entries(D.trash || {})) recs['t:' + id] = t;
    recs['s:modes'] = D.modes;
    b.s = {}; b.b = {};
    for (const [key, h] of Object.entries(b.h || {})) {
      b.s[key] = h; const obj = recs[key];
      if (obj !== undefined && syncHash(syncFormV1(key, obj)) === h) b.h[key] = syncHash(syncForm(key, obj));
    }
    b.v = 2;
  }
  b.h = b.h || {}; b.s = b.s || {}; b.b = b.b || {};
  return b;
}
const syncBase = key => ['p', 'e', 's'].includes(key[0]);
function setBase(key, obj) { const b = syncBook(); if (!syncBase(key)) return; if (obj === undefined || obj === null) delete b.b[key]; else b.b[key] = JSON.stringify(syncForm(key, obj)); }
function syncRecords() {
  const out = {};
  for (const [id, p] of Object.entries(D.players)) out['p:' + id] = syncForm('p:' + id, p);
  for (const [id, e] of Object.entries(D.evenings)) out['e:' + id] = syncForm('e:' + id, e);
  for (const [id, g] of Object.entries(D.games)) out['g:' + id] = g;
  for (const [id, t] of Object.entries(D.trash || {})) out['t:' + id] = t;
  out['s:modes'] = D.modes;
  return out;
}
function setLocal(key, obj) {
  U.dver=(U.dver||0)+1;
  if (key === 's:modes') { if (obj) D.modes = obj; return; }
  const box = { p: D.players, e: D.evenings, g: D.games, t: D.trash = D.trash || {} }[key[0]], id = key.slice(2);
  if (obj && key[0] === 'e') obj = Object.assign({}, obj, { games: (box[id] && box[id].games) || [] });
  if (obj) { if (key[0] === 'p' && box[id] && box[id].photoSrc && !obj.photoSrc && photoVersion(box[id]) === obj.photoRef) obj.photoSrc = box[id].photoSrc; box[id] = obj; } else delete box[id];
  if (key[0] === 'g' && !obj && D.curGame === id) D.curGame = null;
  if (key[0] === 'e' && !obj && D.curEvening === id) D.curEvening = null;
}
const myUid = () => Cloud.user && Cloud.user.uid;
// Можно ли менять партию на этом телефоне: свою — да, чужую — только админу
function canEditGame(g) {
  if (!g) return true;
  if (Sync.role && Sync.role !== 'admin' && g.owner && g.owner !== myUid()) return false;
  return !drivenElsewhere(g);
}
// Идущую партию (и её подготовку) ведёт один телефон; остальные, даже под тем же входом, только смотрят
const drivenElsewhere = g => !!g && g.status !== 'finished' && !!g.driver && g.driver !== D.device;
function stopSync() {
  Sync.generation = (Sync.generation || 0) + 1;
  clearTimeout(Sync.pushT); clearTimeout(pubT); clearTimeout(syncRT);
  for (const off of [...(Sync.unsubs || []), Sync.clubUnsub, Sync.reqUnsub, ...Object.values(Cloud.inbox || {})]) if (typeof off === 'function') { try { off(); } catch {} }
  Object.assign(Sync, { state: 'off', role: null, ready: false, club: null, loaded: {}, remote: {}, unsubs: [], clubUnsub: null, reqUnsub: null, requests: [], conflicts: {}, denied: {}, inflight: {}, busy: false });
  Cloud.inbox = {}; Cloud.last = {}; Cloud.stamps = {}; Cloud.pendingStamps = {}; Cloud.photoLast = {};
}
function ownerEmail(uid) { const m = Sync.club && Sync.club.members && Sync.club.members[uid]; return m ? m.email : 'другой ведущий'; }

async function syncStart() {
  if ((typeof GUEST !== 'undefined' && GUEST) || !Cloud.user || !['off', 'offline'].includes(Sync.state)) return;
  stopSync(); const generation = Sync.generation, active = () => generation === Sync.generation && !!Cloud.user;
  Sync.state = 'connecting'; Sync.err = ''; paintSync();
  try {
    await cloudInit(true);
    const me = myUid();
    let club = await Cloud.api.get(CLUB);
    if (!active()) return;
    // клуб создаёт телефон админа, на котором уже есть партии: его пространство для зрителей становится общим, ссылки не ломаются
    if (!club && me === ADMIN_UID && !Object.keys(D.games).length) { Sync.state = 'error'; Sync.err = 'Клуб ещё не создан: сначала откройте эту версию на телефоне, где хранятся партии'; paintSync(); render(); return; }
    if (!club && me === ADMIN_UID) { club = { members: { [me]: { role: 'admin', email: Cloud.user.email } }, space: D.cloud.space || uid() + uid(), created: Date.now() }; await Cloud.api.set(CLUB, club); }
    Sync.club = club;
    if (!Sync.clubUnsub) Sync.clubUnsub = Cloud.api.watch(CLUB, c => {
      if (!active()) return;
      Sync.club = c; const m = c && c.members && c.members[me], role = m ? m.role : null;
      if (c && c.space && D.cloud && D.cloud.space !== c.space) { D.cloud.space = c.space; save(); }
      if (role !== Sync.role) { const was = Sync.role; Sync.role = role; if (!role && was) { stopSync(); Sync.state = 'waiting'; render(); return; } if (role && !was && Sync.state === 'waiting') { Sync.state = 'off'; syncStart(); } }
      if (role === 'admin' && !Sync.reqUnsub) Sync.reqUnsub = Cloud.api.watchCol(`${CLUB}/requests`, ch => { ch.forEach(x => { Sync.requests = Sync.requests.filter(r => r.uid !== x.id); if (x.data) Sync.requests.push(Object.assign({ uid: x.id }, x.data)); }); render(); }, () => {});
      render();
    }, () => {});
    const m = club && club.members && club.members[me];
    if (!m) { await Cloud.api.set(`${CLUB}/requests/${me}`, { email: Cloud.user.email, at: Date.now() }); Sync.state = 'waiting'; paintSync(); render(); return; }
    Sync.role = m.role; Sync.state = 'loading'; paintSync();
    const done = k => { if (Sync.loaded[k]) return; Sync.loaded[k] = true; if (['p', 'e', 'g', 't', 's'].every(x => Sync.loaded[x])) syncReady(); };
    for (const k of ['p', 'e', 'g', 't']) Sync.unsubs.push(Cloud.api.watchCol(`${CLUB}/${KINDS[k]}`, ch => { if (!active()) return; ch.forEach(x => syncApply(k + ':' + x.id, x.data, x.pending)); done(k); syncChanged(); }, e => { if (active()) syncFail(e); }));
    Sync.unsubs.push(Cloud.api.watch(`${CLUB}/meta/settings`, (d, pending) => { if (!active()) return; syncApply('s:modes', d, pending); done('s'); syncChanged(); }, e => { if (active()) syncFail(e); }));
  } catch (e) { if (active()) syncFail(e); }
}
function syncFail(e) {
  Sync.state = navigator.onLine ? 'error' : 'offline';
  Sync.err = /permission/i.test(String(e && (e.code || e.message))) ? 'Нет доступа к клубу. Проверьте правила Firestore' : navigator.onLine ? 'Не удалось связаться с облаком' : '';
  paintSync(); render();
}
// Пришла запись из облака
// Какое имя у этого телефона в подписи «ведёт …»
function deviceName() { const ua = navigator.userAgent || ''; return /iPhone/.test(ua) ? 'iPhone' : /iPad/.test(ua) ? 'iPad' : /Android/.test(ua) ? 'Android' : 'компьютер'; }
const gameLabel = (g) => { if (!g) return 'Партия'; const ev = D.evenings[g.evening]; return `Партия ${g.num}${ev ? ' · ' + ev.title : ''}`; };
function keyLabel(key, obj) {
  const o = obj || {};
  if (key[0] === 'g') return gameLabel(D.games[key.slice(2)] || o);
  if (key[0] === 'p') return 'Игрок ' + ((D.players[key.slice(2)] || o).nick || '');
  if (key[0] === 'e') return (D.evenings[key.slice(2)] || o).title || 'Вечер';
  if (key[0] === 't') return 'Корзина: ' + gameLabel(o.game);
  return 'Настройки режимов';
}
// Слияние трёх версий по полям: что поменял этот телефон — остаётся его, остальное берётся из облака
const plainObj = x => x && typeof x === 'object' && !Array.isArray(x);
function merge3(base, local, remote) {
  if (plainObj(base) && plainObj(local) && plainObj(remote)) {
    const out = {};
    for (const k of new Set([...Object.keys(local), ...Object.keys(remote), ...Object.keys(base)])) { const v = merge3(base[k], local[k], remote[k]); if (v !== undefined) out[k] = v; }
    return out;
  }
  return JSON.stringify(local) !== JSON.stringify(base) ? local : remote;
}
// Принять облачную версию записи
function takeRemote(key, incoming, rn, rs) {
  const book = syncBook();
  setLocal(key, incoming); book.h[key] = rn; book.s[key] = rs; setBase(key, incoming);
  if (key[0] === 'g') U.undo = U.undo.filter(u => u.gid !== key.slice(2));
  Sync.changed = true;
}
// Своя версия партии, которую пришлось уступить, не пропадает: она ложится в «Прошлые версии»
function keepAsVersion(key, local) {
  if (!local || key[0] !== 'g' || !Cloud.api) return;
  const doc = { at: Date.now(), by: ((Cloud.user && Cloud.user.email) || '') + ' · ' + deviceName(), dev: D.device, d: JSON.stringify(local), owner: local.owner || null, kept: true };
  Promise.resolve().then(() => Cloud.api.set(`${syncPath(key)}/history/kept-${D.device}-${Date.now()}`, doc)).catch(() => backupNow('Не отправленная версия: ' + gameLabel(local)));
}
// Обе стороны изменили одну запись с последней сверки
function resolveBoth(key, local, incoming, doc, rn, rs) {
  const book = syncBook(), id = key.slice(2);
  if (key[0] === 'g') {
    if (U.takeover === id && incoming) {            // перехват ведения: поверх свежей облачной версии
      takeRemote(key, incoming, rn, rs); const g = D.games[id]; g.driver = D.device; g.driverName = deviceName(); U.takeover = null; return 'push';
    }
    const live = o => o && o.status !== 'finished';
    if (!incoming) { keepAsVersion(key, local); takeRemote(key, null, rn, rs); toast(gameLabel(local) + ' удалена на другом телефоне. Ваша версия сохранена в автокопии'); return; }
    if (live(incoming) && incoming.driver && incoming.driver !== D.device) {
      keepAsVersion(key, local); takeRemote(key, incoming, rn, rs);
      toast(`${gameLabel(incoming)} ведёт другой телефон. Ваши последние правки сохранены в «Прошлых версиях»`); return;
    }
    if (local && live(local) && local.driver === D.device) { book.s[key] = rs; return 'push'; }   // ведёт этот телефон: его версия главная, облачная уйдёт в историю
    Sync.conflicts[key] = { local: cleanJSON(local || null), remote: doc, rn, rs, at: Date.now() }; return;
  }
  if (!incoming || local === undefined) { takeRemote(key, incoming, rn, rs); return; }
  if (key[0] === 't') { takeRemote(key, incoming, rn, rs); return; }
  const base = book.b[key] ? JSON.parse(book.b[key]) : null;
  const mine = syncForm(key, local), theirs = syncForm(key, incoming);
  const merged = base ? merge3(base, mine, theirs) : mine;
  setLocal(key, Object.assign({}, merged, key[0] === 'p' && local.photoSrc && merged.photoRef === mine.photoRef ? { photoSrc: local.photoSrc } : null));
  book.h[key] = rn; book.s[key] = rs; setBase(key, incoming); Sync.changed = true;
  return syncHash(syncForm(key, syncRecords()[key])) !== rn ? 'push' : undefined;
}
function syncApply(key, doc, pending) {
  if (pending) return;                       // эхо своей же записи до подтверждения
  let incoming = null;
  if (doc && !doc.deleted) { try { incoming = decodeRecord(key, doc); } catch { Sync.conflicts[key] = { local: cleanJSON(syncRecords()[key] || null), remote: doc, invalid: true }; toast('Повреждена облачная запись: ' + keyLabel(key) + '. Данные этого телефона сохранены'); return; } }
  const book = syncBook();
  Sync.remote[key] = doc;
  const rs = !doc ? undefined : doc.deleted ? 'deleted' : doc._h;
  const rn = !doc ? undefined : doc.deleted ? 'deleted' : syncHash(syncForm(key, incoming));
  const localObj = syncRecords()[key];
  const lh = localObj === undefined ? undefined : syncHash(localObj);
  if (doc && doc._dev === D.device && Sync.inflight && Sync.inflight[key] === rs) { book.h[key] = rn; book.s[key] = rs; setBase(key, incoming); return; }
  if (lh === rn || (rn === 'deleted' && localObj === undefined) || (!doc && localObj === undefined)) { book.h[key] = rn; book.s[key] = rs; setBase(key, incoming); return; }
  delete Sync.conflicts[key];
  const neverSynced = book.h[key] === undefined && localObj !== undefined;
  const dirty = lh !== book.h[key];
  if (!dirty || (neverSynced && !(book.imported && book.imported[key]))) { takeRemote(key, incoming, rn, rs); return; }
  if (resolveBoth(key, D.games[key.slice(2)] && key[0] === 'g' ? D.games[key.slice(2)] : localObj, incoming, doc, rn, rs) === 'push') schedulePush(300);
}
let syncRT = null;
function syncChanged() { if (!Sync.changed) return; Sync.changed = false; clearTimeout(syncRT); syncRT = setTimeout(() => { if(Sync.ready)repairEveningLinks();save(); render(); }, 120); }
// Все подписки получили первые данные: склеить одинаковых игроков, отправить своё
function syncReady() {
  const book = syncBook();
  const placeholder=D.evenings[D.curEvening];
  if(placeholder&&!placeholder.games.length&&!placeholder.explicit&&book.h['e:'+placeholder.id]===undefined){const shared=Object.values(D.evenings).filter(e=>e.id!==placeholder.id&&(e.games.length||e.explicit)&&book.h['e:'+e.id]!==undefined).sort((a,b)=>b.created-a.created)[0];if(shared){delete D.evenings[placeholder.id];D.curEvening=shared.id;D.curGame=shared.games.slice(-1)[0]||null;}}
  const byNick = {};
  for (const [id, p] of Object.entries(D.players)) if (book.h['p:' + id] !== undefined) byNick[normNick(p.nick)] = id;
  for (const [id, p] of Object.entries(D.players)) {
    if (book.h['p:' + id] !== undefined) continue;
    const other = byNick[normNick(p.nick)]; if (!other || other === id) continue;
    // игрок с таким же ником уже есть в клубе: переносим ссылки на него
    for (const [gid, g] of Object.entries(D.games)) if (book.h['g:' + gid] === undefined) D.games[gid] = remapPlayer(g, id, other);
    delete D.players[id];
  }
  repairEveningLinks();Sync.ready = true; Sync.state = 'ok'; paintSync();
  watchInbox();
  save(); render(); schedulePush(0);
}
function schedulePush(delay) { if (!Sync.ready) return; clearTimeout(Sync.pushT); Sync.pushT = setTimeout(syncPush, delay ?? 1200); }
function withTimeout(p, ms) { return new Promise((resolve, reject) => { const timer = setTimeout(() => reject(new Error('timeout')), ms); Promise.resolve(p).then(v => { clearTimeout(timer); resolve(v); }, e => { clearTimeout(timer); reject(e); }); }); }
async function syncPush() {
  if (!Sync.ready || !Cloud.user) return;
  if (Sync.busy) { schedulePush(1500); return; }
  if (!navigator.onLine) { Sync.state = 'offline'; paintSync(); return; }
  Sync.busy = true;
  const book = syncBook(), me = Cloud.user;
  const generation = Sync.generation;
  // у партий и вечеров есть ведущий-владелец; старым записям им становится тот, кто первым их отправил
  for (const g of Object.values(D.games)) if (!g.owner) g.owner = me.uid;
  for (const e of Object.values(D.evenings)) if (!e.owner) e.owner = me.uid;
  const recs = syncRecords();
  const keys = new Set([...Object.keys(recs), ...Object.keys(book.h)]);
  let again = false;
  try {
    for (const key of keys) {
      if (generation !== Sync.generation || myUid() !== me.uid) return;
      if (Sync.conflicts[key]) continue;
      const obj = recs[key], h = obj === undefined ? 'deleted' : syncHash(obj);
      if (h === book.h[key] || (obj === undefined && book.h[key] === undefined)) continue;
      if (Sync.denied[key] === h) continue;                       // облако уже отказало именно этой версии
      // идущую партию отправляет только ведущий её телефон
      if (key[0] === 'g' && obj && obj.status !== 'finished' && obj.driver && obj.driver !== D.device) continue;
      const prev = Sync.remote[key];
      const doc = { _h: h, _by: me.uid, _email: me.email, _dev: D.device, _at: Cloud.api.now() };
      if (obj === undefined) doc.deleted = true; else doc.d = JSON.stringify(obj);
      if (['g', 'e', 't'].includes(key[0])) doc.owner = (obj && (obj.owner || obj.game && obj.game.owner)) || (prev && prev.owner) || me.uid;
      try {
        ensureDocSize(doc, keyLabel(key, obj));
        if (key[0] === 'p' && obj && obj.photoRef && D.players[key.slice(2)].photoSrc) {
          const photoPath = `${CLUB}/photos/${key.slice(2)}-${obj.photoRef}`;
          Cloud.photoLast = Cloud.photoLast || {};
          if (!Cloud.photoLast[photoPath]) { const previousPhoto = await withTimeout(Cloud.api.get(photoPath),15000); if (!previousPhoto) { const photo = {src:D.players[key.slice(2)].photoSrc,createdAt:Date.now()}; ensureDocSize(photo, photoPath); await withTimeout(Cloud.api.set(photoPath, photo),20000); } Cloud.photoLast[photoPath]=true; }
        }
        Sync.inflight = Sync.inflight || {}; Sync.inflight[key] = h;
        const written = await withTimeout(Cloud.api.compareSet(syncPath(key), book.s[key], doc), 20000);
        if (generation !== Sync.generation) return;
        book.h[key] = h; book.s[key] = h; Sync.remote[key] = Object.assign({}, written, { _at: Date.now() }); setBase(key, obj); delete Sync.denied[key];
      } catch (e) {
        if (generation !== Sync.generation || myUid() !== me.uid) return;
        if (e.code === 'conflict') {
          // облачную запись успели изменить: решаем так же, как при получении чужой правки
          const remote = e.remote || null; let incoming = null;
          if (remote && !remote.deleted) { try { incoming = decodeRecord(key, remote); } catch { Sync.conflicts[key] = { local: cleanJSON(obj || null), remote, invalid: true }; continue; } }
          const rs = !remote ? undefined : remote.deleted ? 'deleted' : remote._h, rn = !remote ? undefined : remote.deleted ? 'deleted' : syncHash(syncForm(key, incoming));
          Sync.remote[key] = remote;
          if (rn === h) { book.h[key] = h; book.s[key] = rs; continue; }
          if (resolveBoth(key, obj, incoming, remote, rn, rs) === 'push') again = true;
          continue;
        }
        if (/permission/i.test(String(e && (e.code || e.message)))) { Sync.denied[key] = h; continue; }   // данные телефона не трогаем
        if (e.code === 'too-large') { Sync.denied[key] = h; Sync.err = e.message; continue; }
        throw e;
      } finally { if (generation === Sync.generation && Sync.inflight) delete Sync.inflight[key]; }
    }
    Sync.state = 'ok'; Sync.at = Date.now();
    schedulePublish(0);
  } catch (e) { if (generation === Sync.generation) { Sync.state = navigator.onLine ? 'error' : 'offline'; Sync.err = navigator.onLine ? 'Не удалось сохранить в облако, повторю' : ''; schedulePush(10000); } }
  if (generation !== Sync.generation) return;
  Sync.busy = false; if (Sync.changed) syncChanged(); flush(); paintSync(); render();
  if (again) schedulePush(500);
}
// Что требует внимания ведущего: расхождения версий и записи, которые облако не принимает
function syncIssues() {
  const out = [];
  for (const [key, c] of Object.entries(Sync.conflicts || {})) out.push({ key, kind: c.invalid ? 'invalid' : 'conflict', label: keyLabel(key, c.local || {}) });
  for (const key of Object.keys(Sync.denied || {})) out.push({ key, kind: 'denied', label: keyLabel(key) });
  return out;
}
function syncText() {
  return { off: 'Синхронизация выключена', connecting: 'Подключаюсь к клубу…', loading: 'Загружаю данные клуба…', waiting: 'Ждёт доступа: админ должен принять вас в настройках',
    offline: 'Нет сети: правки сохранятся в облако, когда она появится', error: Sync.err || 'Ошибка синхронизации',
    ok: 'Синхронизировано' + (Sync.at ? ' в ' + new Date(Sync.at).toLocaleTimeString('ru-RU', { hour: '2-digit', minute: '2-digit' }) : '') }[Sync.state] || '';
}
function paintSync() { const el = document.getElementById('syncStatus'); if (el) el.textContent = syncText(); }
window.addEventListener('online', () => { if (Cloud.user && !Sync.ready) { Sync.state = 'off'; syncStart(); } else schedulePush(500); });
setInterval(() => { if (Cloud.user && !Sync.ready && ['error', 'offline'].includes(Sync.state) && navigator.onLine) { Sync.state = 'off'; syncStart(); } }, 30000);
// Участники клуба: админ принимает ведущих и меняет роли
function membersSection() {
  if (Sync.role !== 'admin' || !Sync.club) return '';
  const mem = Object.entries(Sync.club.members || {});
  const ROLE = { admin: 'админ', host: 'ведущий' };
  return `<h2>Участники клуба</h2><div class="card list">${mem.map(([u, m]) => `<div class="li"><span class="main">${esc(m.email)}<br><span class="small muted">${ROLE[m.role] || m.role}${u === myUid() ? ' · это вы' : ''}</span></span>
    ${u !== myUid() ? `<button class="btn sm ghost" data-a="memberRole" data-p="${u}" data-v="${m.role === 'admin' ? 'host' : 'admin'}">${m.role === 'admin' ? 'Сделать ведущим' : 'Сделать админом'}</button><button class="btn sm ghost" data-a="memberRole" data-p="${u}" data-v="">Убрать</button>` : ''}</div>`).join('')}</div>
  ${Sync.requests.length ? `<h2>Просят доступ</h2><div class="card list">${Sync.requests.map(r => `<div class="li"><span class="main">${esc(r.email)}</span><button class="btn sm gold" data-a="memberRole" data-p="${r.uid}" data-v="host" data-e="${esc(r.email)}">Принять ведущим</button></div>`).join('')}</div>` : ''}
  <div class="small muted" style="margin:6px 4px 10px">Ведущий видит всё, а меняет свои партии. Админ меняет любые партии и управляет участниками. Аккаунт ведущему создаётся в консоли Firebase, раздел Authentication; после первого входа он появится здесь в списке «Просят доступ».</div>`;
}
Object.assign(ACT, {
  async memberRole(d) {
    const email = d.e || ((Sync.club.members || {})[d.p] || {}).email || '';
    try {
      await Cloud.api.update(CLUB, { ['members.' + d.p]: d.v ? { role: d.v, email } : null });
      if (d.e) await Cloud.api.del(`${CLUB}/requests/${d.p}`);
      toast(d.v ? `${email}: ${d.v === 'admin' ? 'админ' : 'ведущий'}` : `${email} больше не в клубе`);
    } catch (e) { toast('Не получилось: ' + (e && e.message || 'ошибка')); }
  },
  // передать ведение партии другому участнику клуба: он становится её владельцем
  handoverSheet() { openSheet({ type: 'handover' }); },
  handoverTo(d) {
    const g = game(); if (!g || !canEditGame(g)) return;
    U.sheet = null; g.owner = d.p; save(); render();
    toast(`Партию ${g.num} ведёт ${ownerEmail(d.p)}`);
  },
  // прошлые версии партии — из облачной истории
  versionsSheet() {
    const g = game(); if (!g) return;
    U.versions = []; openSheet({ type: 'versionsList', gid: g.id });
    if (Cloud.api && Sync.ready) {
      const off = (Cloud.api.watchHistory || Cloud.api.watchCol)(`${CLUB}/games/${g.id}/history`, changes => {
        if (!U.sheet || U.sheet.type !== 'versionsList') return;
        for (const c of changes) { U.versions = U.versions.filter(x => x.id !== c.id); if (c.data) U.versions.push({ id: c.id, ...c.data }); }
        U.versions.sort((a, b) => atMs(b.at) - atMs(a.at)); renderSheet();
      }, () => toast('История облака недоступна'));
      Sync.unsubs.push(off);
    }
  },

});
Object.assign(SHEETS, {
  handover() {
    const g = game(), mem = Object.entries((Sync.club || {}).members || {}).filter(([u]) => u !== (g && g.owner));
    return ['Передать ведение', `<div class="small muted" style="margin-bottom:10px">Партия перейдёт к выбранному участнику: он продолжит её со своего телефона, а у вас она станет только для просмотра.</div>
      <div class="card list">${mem.map(([u, m]) => `<button class="li" data-a="handoverTo" data-p="${u}"><span class="main"><b>${esc(m.email)}</b><br><span class="small muted">${m.role === 'admin' ? 'админ' : 'ведущий'}</span></span></button>`).join('')}</div>`];
  },

});
