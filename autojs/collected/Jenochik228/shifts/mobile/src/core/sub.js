// Подписка (PRO) и запросы к своему серверу (разбор листов, напоминания, общий график).
// Срок подписки запоминается на устройстве, чтобы платные блоки были видны сразу и без интернета; сверяется с сервером при запуске.
import { Platform } from 'react-native';
import * as ImageManipulator from 'expo-image-manipulator';
import { S, bump, fmt } from './store';
import { tr, LOC, LANG } from './i18n';
import { CLOUD } from './config';
import { A, acctToken, cloudFail, cloudOn, onLogin, onAccountDelete } from './account';

export const aiaOn = () => cloudOn() && !!CLOUD.aiUrl;
export const apiUrl = p => CLOUD.aiUrl.replace(/\/+$/, '') + p;
export async function aiaCall(path, body) {
  const tk = await acctToken();
  let r;
  try { r = await fetch(apiUrl(path), { method: body ? 'POST' : 'GET', headers: Object.assign({ Authorization: 'Bearer ' + tk }, body ? { 'Content-Type': 'application/json' } : {}), body: body ? JSON.stringify(body) : undefined }) }
  catch { throw cloudFail('NET') }
  let j = null; try { j = await r.json() } catch {}
  if (!r.ok) throw Object.assign(cloudFail(j && j.error || 'HTTP' + r.status, r.status), { info: j || {} });
  return j || {};
}

/* ---------- подписка ---------- */
const SUBK = 'shiftcal.sub';
export const SUB = { cache: null, me: null, meFor: '', meBusy: false, err: '' };
try { SUB.cache = JSON.parse(localStorage.getItem(SUBK)) } catch {}
export const premiumOn = () => !!(A.acct && SUB.cache && SUB.cache.uid === A.acct.uid && SUB.cache.until > Date.now());
// Бесплатно: календарь и смены, категории, оформление, язык, праздники, напоминания, поиск, копия данных. По подписке — PAID и всё, что зависит от зарплаты.
export const PAID = new Set(['pay', 'stats', 'auto', 'friends', 'goal']);
export function paidOn() { return !aiaOn() || premiumOn() }
export const SUB_FEATURES = ['subF1', 'subF2', 'subF3', 'subF4', 'subF5'];
export const subUntilText = () => new Date(SUB.cache.until).toLocaleDateString(LOC[LANG], { day: 'numeric', month: 'long', year: 'numeric' });
export const money = n => { try { return new Intl.NumberFormat(LOC[LANG], { style: 'currency', currency: 'EUR' }).format(n) } catch { return String(n).replace('.', ',') + ' €' } };
export const PRICE = { get trial() { return money(1.99) }, get quarter() { return money(4.99) } };
export const trialLeft = () => !(A.acct && SUB.cache && SUB.cache.uid === A.acct.uid && SUB.cache.trialUsed);
// в приложениях из Google Play и App Store цен и кнопки оплаты нет: там цифровое можно продавать только через оплату магазина (её пока нет)
export const storeApp = () => Platform.OS !== 'web';
export const subPriceText = () => storeApp() ? '' : trialLeft() ? tr('subPrice') : PRICE.quarter + ' ' + tr('subPerQ');
export const eur = n => { let s; try { s = Math.round(n).toLocaleString(LOC[LANG]) } catch { s = String(Math.round(n)) } return '≈ ' + s + ' €' };
export function aiaTake(j) {
  if (!j || !('active' in j) || !A.acct) return;
  SUB.me = { active: j.active, until: j.until, plan: j.plan, setupLeft: j.setupLeft, tuneLeft: j.tuneLeft, jobLeft: j.jobLeft || 0, explainLeft: j.explainLeft || 0, done: j.done }; SUB.meFor = A.acct.uid;
  SUB.cache = { uid: A.acct.uid, until: j.active ? j.until : 0, plan: j.plan || null, trialUsed: !!j.trialUsed }; try { localStorage.setItem(SUBK, JSON.stringify(SUB.cache)) } catch {}
  bump();
}
export async function aiaLoadMe() {
  if (SUB.meBusy || !A.acct) return;
  SUB.meBusy = true;
  try { aiaTake(await aiaCall('/me')); SUB.err = '' }
  catch (e) { SUB.me = { fail: true }; SUB.meFor = A.acct ? A.acct.uid : ''; SUB.err = aiaErrText(e) }
  finally { SUB.meBusy = false; bump() }
}
onLogin(() => { if (aiaOn()) aiaLoadMe() });
// удаление аккаунта: сервер стирает подписку, счётчики, напоминания и общий график; на устройстве забываем подписку
onAccountDelete(async () => { if (aiaOn()) await aiaCall('/account/delete', {}); SUB.cache = null; SUB.me = null; try { localStorage.removeItem(SUBK) } catch {} });
export function aiaErrText(e) {
  const c = e && e.code || '';
  if (c === 'NET') return tr('aiAutoENet');
  if (c === 'SMALL') return tr('aiAutoSmall');
  if (c === 'PHOTO') return tr('pfBadPhoto');
  if (c === 'SUB') return tr('aiAutoOff');
  if (c === 'LIMIT') return tr('aiAutoELimit');
  if (c === 'MONTHS') return tr('aiAutoMonths', { m: (e.info && e.info.months || []).join(', ') || '?' });
  if (c === 'REFUSED') return tr('aiAutoRefused');
  if (c === 'BUSY') return tr('accEMany');
  return tr('aiAutoEAny', { m: c || '?' });
}

/* ---------- фото листа: сжатие до нужного размера ---------- */
// длинная сторона: больше max — сжимаем; меньше — увеличиваем (не более чем вдвое); меньше min — не принимаем
const AIA_SIZE = { setup: { max: 2000, min: 500 }, tune: { max: 1568, min: 500 } };
// asset — результат expo-image-picker ({uri,width,height}); ответ — {type,data(base64),thumb(uri)}
export async function aiaPrep(asset, kind) {
  const w = asset.width, h = asset.height, lim = AIA_SIZE[kind];
  if (!w || !h) throw cloudFail('PHOTO');
  if (Math.max(w, h) < lim.min) throw cloudFail('SMALL');
  const k = Math.min(2, lim.max / Math.max(w, h));
  try {
    const ctx = ImageManipulator.ImageManipulator.manipulate(asset.uri);
    ctx.resize(w >= h ? { width: Math.round(w * k) } : { height: Math.round(h * k) });
    const img = await ctx.renderAsync();
    const res = await img.saveAsync({ base64: true, compress: .9, format: ImageManipulator.SaveFormat.JPEG });
    return { type: 'image/jpeg', data: res.base64, thumb: res.uri };
  } catch { throw cloudFail('PHOTO') }
}

/* ---------- «Почему не совпало?»: что приложение насчитало за месяц ---------- */
export function chkCalc(ym, C, actual) {
  const P = S.pay, r = n => Math.round((+n || 0) * 100) / 100;
  return { month: ym, actualNet: actual, payType: P.payType, rate: P.rate, base: P.base, hours: r(C.hours), shifts: C.shifts,
    nightHours: r(C.night), saturdayHours: r(C.sat), sundayHours: r(C.sun), holidayHours: r(C.hol), premiums: C.prem,
    overtimeHours: r(C.ot), overtimePay: C.otPay, vacationDays: C.vacDays, vacationPay: C.vacPay, paragrafHours: r(C.pgH), paragrafPay: C.pgPay,
    sickDays: C.pnDays, sickPay: C.pnPay, bonuses: C.bonuses.map(b => ({ name: b.n, amount: b.a })), oneOffBonus: C.extra, gross: C.gross,
    contributions: C.contribs.map(([n, p, a]) => ({ name: n, rate: p, amount: a })), tax: C.tax, net: C.net };
}
export { fmt };
