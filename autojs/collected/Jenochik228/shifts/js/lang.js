/* Мои смены: выбор языка и функция tr(), которая берёт текст по ключу. Подключается после всех файлов js/lang/. */
// [код, название на самом языке, название по-английски]
const LANGS=[['ru','Русский','Russian'],['uk','Українська','Ukrainian'],['sk','Slovenčina','Slovak'],['cs','Čeština','Czech'],
  ['hu','Magyar','Hungarian'],['pl','Polski','Polish'],['de','Deutsch','German'],['en','English','English']];
const LOC={ru:'ru-RU',uk:'uk-UA',sk:'sk-SK',cs:'cs-CZ',hu:'hu-HU',pl:'pl-PL',de:'de-DE',en:'en-GB'};
const LK='shiftcal.lang';
// первый запуск: язык телефона, а для незнакомого языка — английский
let LANG=(()=>{try{const s=localStorage.getItem(LK);if(I18N[s])return s}catch{}
  const n=(navigator.language||'en').slice(0,2);return I18N[n]?n:'en'})();
const L=()=>I18N[LANG];
const tr=(k,v)=>{let s=L()[k]??I18N.en[k]??I18N.ru[k]??k;if(v)for(const x in v)s=s.split('{'+x+'}').join(v[x]);return s};
