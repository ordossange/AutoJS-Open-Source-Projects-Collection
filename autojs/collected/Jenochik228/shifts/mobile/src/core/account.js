// Аккаунт: вход по почте и паролю, синхронизация данных с облаком (Firebase REST), профиль и PIN-код.
// Документ users/{uid} с полем data — тот же, что пишет сайт, поэтому данные общие с сайтом.
import * as Crypto from 'expo-crypto';
import { S, setS, snap, save, toast, bump, onSave, KEY } from './store';
import { tr, LOC, LANG } from './i18n';
import { CLOUD } from './config';
import { sec } from './secure';

const SESK = 'shiftcal.acc', SYNK = 'shiftcal.sync', PINK = 'shiftcal.pin';
export const cloudOn = () => !!CLOUD.apiKey && !!CLOUD.projectId;
// A.acct: кто вошёл {email,uid,rt,it,exp}; A.sync: ut — метка версии в облаке, dirty — есть неотправленные изменения
export const A = { acct: null, sync: { ut: null, dirty: false, at: 0 }, state: 'idle', err: '', locked: false, pin: null };
try { A.acct = JSON.parse(sec.get(SESK)) } catch {}
if (!A.acct || !A.acct.rt || !A.acct.uid || !cloudOn()) A.acct = null;
try { Object.assign(A.sync, JSON.parse(localStorage.getItem(SYNK) || '{}')) } catch {}
const saveAcct = () => { if (A.acct) sec.set(SESK, JSON.stringify({ email: A.acct.email, uid: A.acct.uid, rt: A.acct.rt })); else sec.del(SESK) };
const saveSync = () => { try { localStorage.setItem(SYNK, JSON.stringify(A.sync)) } catch {} };
A.state = A.sync.dirty ? 'wait' : A.sync.at ? 'ok' : 'idle';

/* ---------- запросы ---------- */
export const cloudFail = (code, status, st) => Object.assign(new Error(code), { code, status, st });
async function cloudApi(url, opt) {
  let r; try { r = await fetch(url, opt) } catch { throw cloudFail('NET') }
  let j = null; try { j = await r.json() } catch {}
  if (!r.ok) { const e = j && j.error || {}; throw cloudFail(e.message || e.status || 'HTTP' + r.status, r.status, e.status) }
  return j || {};
}
const authUrl = m => `https://identitytoolkit.googleapis.com/v1/accounts:${m}?key=${CLOUD.apiKey}`;
const cloudPost = (url, body) => cloudApi(url, { method: 'POST', headers: { 'Content-Type': 'application/json' }, body: JSON.stringify(body) });
async function acctAuth(mode, email, password) {
  const j = await cloudPost(authUrl(mode === 'up' ? 'signUp' : 'signInWithPassword'), { email, password, returnSecureToken: true });
  return { email: j.email || email, uid: j.localId, rt: j.refreshToken, it: j.idToken, exp: Date.now() + (+j.expiresIn || 3600) * 1000 };
}
// пропуск для запросов живёт час; за минуту до конца берём новый
export async function acctToken() {
  const a = A.acct;
  if (a.it && a.exp - Date.now() > 60000) return a.it;
  let j;
  try {
    j = await cloudApi(`https://securetoken.googleapis.com/v1/token?key=${CLOUD.apiKey}`, { method: 'POST',
      headers: { 'Content-Type': 'application/x-www-form-urlencoded' }, body: 'grant_type=refresh_token&refresh_token=' + encodeURIComponent(a.rt) });
  } catch (e) {
    if (/TOKEN_EXPIRED|USER_DISABLED|USER_NOT_FOUND|INVALID_REFRESH_TOKEN/.test(e.code)) { acctDrop(); toast(tr('accExpired'), false) }
    throw e;
  }
  if (!A.acct) throw cloudFail('OUT');
  A.acct.it = j.id_token; A.acct.rt = j.refresh_token || A.acct.rt; A.acct.exp = Date.now() + (+j.expires_in || 3600) * 1000; saveAcct();
  return A.acct.it;
}
const docUrl = () => `https://firestore.googleapis.com/v1/projects/${CLOUD.projectId}/databases/(default)/documents/users/${A.acct.uid}`;
async function cloudGet(tk) {
  try {
    const j = await cloudApi(docUrl(), { headers: { Authorization: 'Bearer ' + tk } });
    return { ut: j.updateTime, data: j.fields && j.fields.data && j.fields.data.stringValue || '' };
  } catch (e) { if (e.status === 404 && !/does not exist/i.test(e.code)) return null; throw e }
}
// запись проходит, только если облако не менялось с версии ut; иначе null — там уже чужие изменения
async function cloudPut(tk, data, ut) {
  const q = ut ? 'currentDocument.updateTime=' + encodeURIComponent(ut) : 'currentDocument.exists=false';
  try {
    const j = await cloudApi(docUrl() + '?' + q, { method: 'PATCH', headers: { Authorization: 'Bearer ' + tk, 'Content-Type': 'application/json' },
      body: JSON.stringify({ fields: { data: { stringValue: data }, at: { integerValue: String(Date.now()) } } }) });
    return j.updateTime || null;
  } catch (e) {
    if (ut ? (e.st === 'FAILED_PRECONDITION' || e.st === 'NOT_FOUND') : (e.st === 'ALREADY_EXISTS' || e.status === 409)) return null;
    throw e;
  }
}

/* ---------- синхронизация ---------- */
let busy = false, again = false, crev = 0, cT;
const setCloud = s => { A.state = s; bump() };
// вопрос «чьи данные оставить» задаёт интерфейс (окно с двумя кнопками); по умолчанию — нет
let askFn = async () => false;
export const setCloudAsk = f => { askFn = f };
// вызывается при каждом сохранении: изменения уходят в облако через пару секунд после последней правки
function cloudTouch() {
  if (!A.acct) return;
  crev++;
  if (!A.sync.dirty) { A.sync.dirty = true; saveSync() }
  if (A.state === 'ok' || A.state === 'idle') A.state = 'wait';
  clearTimeout(cT); cT = setTimeout(cloudSync, 2500);
}
onSave(cloudTouch);
const localEmpty = () => !Object.keys(S.days).length && !S.pay;
function cloudApply(rem) {
  let n; try { n = JSON.parse(rem.data) } catch { return false }
  if (!n || !Array.isArray(n.types) || !n.days || typeof n.days !== 'object') return false;
  snap(); setS(n);
  A.sync.ut = rem.ut; A.sync.dirty = false; saveSync();
  bump(); toast(tr('accPulled'), false);
  return true;
}
async function cloudPass(tk) {
  const rev = crev, data = JSON.stringify(S);
  const sent = ut => { A.sync.ut = ut; if (rev === crev) A.sync.dirty = false; saveSync(); return true };
  if (A.sync.dirty && A.sync.ut) { const ut = await cloudPut(tk, data, A.sync.ut); if (ut) return sent(ut) }
  const rem = await cloudGet(tk);
  if (!A.acct) return true;
  if (!rem) { const ut = await cloudPut(tk, data, null); return ut ? sent(ut) : false }
  if (rem.data === data) return sent(rem.ut);
  if (rem.ut === A.sync.ut && !A.sync.dirty) return true;
  let take;
  if (A.sync.ut && !A.sync.dirty) take = true;                 // менялось только облако
  else if (!A.sync.ut && localEmpty()) take = true;            // новое устройство без своих данных
  else take = await askFn(tr(A.sync.ut ? 'accConflictQ' : 'accFirstQ'));
  if (take) { if (!cloudApply(rem)) throw cloudFail('BAD_DATA'); return true }
  const ut = await cloudPut(tk, data, rem.ut);
  return ut ? sent(ut) : false;
}
export async function cloudSync() {
  if (!A.acct || A.locked) return;
  if (busy) { again = true; return }
  busy = true; clearTimeout(cT); setCloud('busy');
  try {
    const tk = await acctToken();
    let ok = false;
    for (let i = 0; i < 3 && !ok && A.acct; i++) ok = await cloudPass(tk);
    if (!A.acct) return;
    if (!ok) throw cloudFail('CONFLICT');
    A.sync.at = Date.now(); saveSync(); A.err = ''; setCloud(A.sync.dirty ? 'wait' : 'ok');
  } catch (e) {
    if (A.acct) { A.err = e.code || ''; setCloud(e.code === 'NET' ? 'off' : 'err') }
  } finally {
    busy = false;
    if (A.acct && (again || (A.sync.dirty && A.state === 'wait'))) { again = false; clearTimeout(cT); cT = setTimeout(cloudSync, 1500) }
  }
}
export function cloudStatus() {
  if (A.state === 'busy') return tr('accStBusy');
  if (A.state === 'off') return tr('accStOff');
  if (A.state === 'err') return tr(A.err === 'PERMISSION_DENIED' || /permission/i.test(A.err) ? 'accErrRules' : 'accStErr');
  if (A.state === 'wait') return tr('accStWait');
  return A.sync.at ? tr('accStOk', { t: new Date(A.sync.at).toLocaleString(LOC[LANG], { day: 'numeric', month: 'short', hour: '2-digit', minute: '2-digit' }) }) : '';
}

/* ---------- профиль: имя и аватар (лежит в S.profile, синхронизируется вместе со сменами) ---------- */
export const AV_ICONS = ['smile', 'star', 'heart', 'sun', 'moon', 'sparkles', 'brief', 'cap', 'home', 'car', 'gift', 'camera', 'book', 'target', 'flag', 'bell'];
export const profName = () => S.profile && typeof S.profile.name === 'string' ? S.profile.name : '';
export function profAv() {
  const a = Object.assign({ k: 'l', c: '', i: 'smile', p: '' }, S.profile && S.profile.av);
  if (!/^#[0-9a-f]{6}$/i.test(a.c)) a.c = '';
  if (!/^data:image\/(jpeg|png|webp);base64,[A-Za-z0-9+/=]+$/.test(a.p)) a.p = '';
  if (!['l', 'i', 'p'].includes(a.k)) a.k = 'l';
  return a;
}
export const avLetter = () => ((profName() || (A.acct && A.acct.email) || '?')[0] || '?').toUpperCase();
export function profSet(patch) { S.profile = Object.assign({}, S.profile, patch); save() }
export function profAvSet(patch) { profSet({ av: Object.assign({}, S.profile && S.profile.av, patch) }) }

/* ---------- вход и выход ---------- */
export function acctErrText(e) {
  const c = e && e.code || '';
  if (c === 'NET') return tr('accENet');
  if (/EMAIL_EXISTS/.test(c)) return tr('accEExists');
  if (/INVALID_LOGIN_CREDENTIALS|INVALID_PASSWORD|EMAIL_NOT_FOUND/.test(c)) return tr('accEBad');
  if (/WEAK_PASSWORD/.test(c)) return tr('accEWeak');
  if (/INVALID_EMAIL|MISSING_EMAIL/.test(c)) return tr('accEMail');
  if (/TOO_MANY_ATTEMPTS/.test(c)) return tr('accEMany');
  if (/OPERATION_NOT_ALLOWED|CONFIGURATION_NOT_FOUND|ADMIN_ONLY_OPERATION/.test(c)) return tr('accEOff');
  return tr('accEAny', { m: c || '?' });
}
const loginHooks = [];
export const onLogin = f => loginHooks.push(f);
// ошибка — исключение с готовым текстом в .text
export async function acctSubmit(mode, email, pass) {
  if (!email) throw Object.assign(new Error(), { text: tr('accNeedEmail') });
  if (pass.length < 6) throw Object.assign(new Error(), { text: tr('accEWeak') });
  try { A.acct = await acctAuth(mode, email, pass) } catch (e) { throw Object.assign(e, { text: acctErrText(e) }) }
  saveAcct();
  A.sync = { ut: null, dirty: false, at: 0 }; saveSync(); A.state = 'idle';
  toast(tr('accWelcome', { e: A.acct.email }), false);
  loginHooks.forEach(f => { try { f() } catch {} });
  bump(); cloudSync();
}
export async function acctForgot(email) {
  if (!email) throw Object.assign(new Error(), { text: tr('accNeedEmail') });
  try { await cloudPost(authUrl('sendOobCode'), { requestType: 'PASSWORD_RESET', email }); toast(tr('accResetSent', { e: email }), false, 7000) }
  catch (e) { throw Object.assign(e, { text: acctErrText(e) }) }
}
// Удаление аккаунта. Пароль нужен заново: так удалить аккаунт не сможет тот, кому просто попал в руки разблокированный телефон.
// Порядок: данные в облаке → данные на сервере (подписка, напоминания, общий график) → сам аккаунт. Смены на устройстве остаются.
const deleteHooks = [];
export const onAccountDelete = f => deleteHooks.push(f);   // f(token) — стереть данные на своём сервере, пока пропуск ещё действует
export async function acctDelete(pass) {
  if (!A.acct) return;
  try {
    const a = await acctAuth('in', A.acct.email, pass);
    if (a.uid !== A.acct.uid) throw cloudFail('INVALID_LOGIN_CREDENTIALS');
    A.acct = a; saveAcct(); clearTimeout(cT);
    try { await cloudApi(docUrl(), { method: 'DELETE', headers: { Authorization: 'Bearer ' + a.it } }) } catch (e) { if (e.status !== 404) throw e }
    for (const f of deleteHooks) await f();
    await cloudPost(authUrl('delete'), { idToken: a.it });
  } catch (e) { throw Object.assign(e, { text: acctErrText(e) }) }
  acctDrop(); toast(tr('accDelDone'), false, 7000);
}
// выход: данные на устройстве остаются, PIN снимается вместе с аккаунтом
export function acctDrop() {
  A.acct = null; saveAcct(); clearTimeout(cT);
  A.sync = { ut: null, dirty: false, at: 0 }; saveSync(); A.state = 'idle'; A.err = '';
  pinClear(); bump();
}

/* ---------- PIN-код: хранится не сам код, а его отпечаток ---------- */
try { A.pin = JSON.parse(sec.get(PINK)) } catch {}
if (!A.pin || !A.pin.s || !A.pin.h || !A.acct) A.pin = null;
A.locked = !!A.pin;
export function pinClear() { A.pin = null; A.locked = false; sec.del(PINK) }
export const pinHash = (code, salt) => Crypto.digestStringAsync(Crypto.CryptoDigestAlgorithm.SHA256, salt + ':' + code);
export async function pinSave(code) {
  const s = Array.from(Crypto.getRandomBytes(8), x => x.toString(16).padStart(2, '0')).join('');
  A.pin = { s, h: await pinHash(code, s) }; sec.set(PINK, JSON.stringify(A.pin));
}
export async function pinCheck(code) { return !!A.pin && await pinHash(code, A.pin.s) === A.pin.h }
export function pinUnlock() { A.locked = false; bump(); cloudSync() }
// забыли PIN: снимается паролем от аккаунта
export async function pinForgot(pass) {
  try {
    const a = await acctAuth('in', A.acct.email, pass);
    if (a.uid !== A.acct.uid) throw cloudFail('INVALID_LOGIN_CREDENTIALS');
    A.acct = a; saveAcct(); pinClear(); pinUnlock(); toast(tr('pinRemoved'), false);
  } catch (e) { throw Object.assign(e, { text: acctErrText(e) }) }
}
export { KEY };
