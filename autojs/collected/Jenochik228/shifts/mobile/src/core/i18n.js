// Языки и функция tr(): тексты берутся из src/i18n.json, который собирается из переводов сайта (npm run i18n).
import { getLocales } from 'expo-localization';
import I18N from '../i18n.json';

export { I18N };
// [код, название на самом языке, название по-английски]
export const LANGS = [['ru', 'Русский', 'Russian'], ['uk', 'Українська', 'Ukrainian'], ['sk', 'Slovenčina', 'Slovak'], ['cs', 'Čeština', 'Czech'],
  ['hu', 'Magyar', 'Hungarian'], ['pl', 'Polski', 'Polish'], ['de', 'Deutsch', 'German'], ['en', 'English', 'English']];
export const LOC = { ru: 'ru-RU', uk: 'uk-UA', sk: 'sk-SK', cs: 'cs-CZ', hu: 'hu-HU', pl: 'pl-PL', de: 'de-DE', en: 'en-GB' };
export const LK = 'shiftcal.lang';

// первый запуск: язык телефона, а для незнакомого языка — английский
function phoneLang() {
  try { for (const l of getLocales()) { const c = (l.languageCode || '').slice(0, 2); if (I18N[c]) return c } } catch {}
  return 'en';
}
export let LANG = (() => { try { const s = localStorage.getItem(LK); if (I18N[s]) return s } catch {} return phoneLang() })();
export const L = () => I18N[LANG];
export const tr = (k, v) => {
  let s = L()[k] ?? I18N.en[k] ?? I18N.ru[k] ?? k;
  if (v) for (const x in v) s = s.split('{' + x + '}').join(v[x]);
  return s;
};
export function setLangValue(l) { LANG = l; try { localStorage.setItem(LK, l) } catch {} }
export const loc = () => LOC[LANG];
