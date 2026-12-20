// Праздники шести стран. Страна по умолчанию зависит от языка (для русского и английского не выбрана), но её можно выбрать вручную.
import { fmt } from './store';
import { LANG, LOC } from './i18n';

const HK = 'shiftcal.hol', HCK = 'shiftcal.holc';
export const COUNTRY = { uk: 'UA', sk: 'SK', cs: 'CZ', pl: 'PL', hu: 'HU', de: 'DE' };
export const HCOUNTRIES = ['SK', 'UA', 'CZ', 'PL', 'HU', 'DE'];
export const H = {
  on: (() => { try { return localStorage.getItem(HK) === '1' } catch { return false } })(),
  c: (() => { try { return localStorage.getItem(HCK) || 'auto' } catch { return 'auto' } })(),   // auto | none | код страны
};
export const setHolOn = v => { H.on = v; try { localStorage.setItem(HK, v ? '1' : '0') } catch {} };
export const setHolCountry = c => { H.c = c; try { localStorage.setItem(HCK, c) } catch {} };
export const holCountry = () => H.c === 'auto' ? (COUNTRY[LANG] || null) : H.c === 'none' ? null : H.c;
// названия стран: Intl.DisplayNames есть не везде, поэтому свой список
const RN = {
  ru: { SK: 'Словакия', UA: 'Украина', CZ: 'Чехия', PL: 'Польша', HU: 'Венгрия', DE: 'Германия' },
  uk: { SK: 'Словаччина', UA: 'Україна', CZ: 'Чехія', PL: 'Польща', HU: 'Угорщина', DE: 'Німеччина' },
  sk: { SK: 'Slovensko', UA: 'Ukrajina', CZ: 'Česko', PL: 'Poľsko', HU: 'Maďarsko', DE: 'Nemecko' },
  cs: { SK: 'Slovensko', UA: 'Ukrajina', CZ: 'Česko', PL: 'Polsko', HU: 'Maďarsko', DE: 'Německo' },
  pl: { SK: 'Słowacja', UA: 'Ukraina', CZ: 'Czechy', PL: 'Polska', HU: 'Węgry', DE: 'Niemcy' },
  hu: { SK: 'Szlovákia', UA: 'Ukrajna', CZ: 'Csehország', PL: 'Lengyelország', HU: 'Magyarország', DE: 'Németország' },
  de: { SK: 'Slowakei', UA: 'Ukraine', CZ: 'Tschechien', PL: 'Polen', HU: 'Ungarn', DE: 'Deutschland' },
  en: { SK: 'Slovakia', UA: 'Ukraine', CZ: 'Czechia', PL: 'Poland', HU: 'Hungary', DE: 'Germany' },
};
export const CLANG = { SK: 'sk', UA: 'uk', CZ: 'cs', PL: 'pl', HU: 'hu', DE: 'de' };
export const regionName = c => { try { const n = new Intl.DisplayNames([LOC[LANG]], { type: 'region' }).of(c); if (n && n !== c) return n } catch {} return (RN[LANG] || RN.en)[c] || c };
export const regionNative = c => RN[CLANG[c]][c] || c;

const HDATA = {
  SK: { west: true, fixed: { '01-01': 'Deň vzniku Slovenskej republiky', '01-06': 'Zjavenie Pána (Traja králi)', '05-01': 'Sviatok práce', '05-08': 'Deň víťazstva nad fašizmom',
    '07-05': 'Sviatok svätého Cyrila a Metoda', '08-29': 'Výročie Slovenského národného povstania', '09-01': 'Deň Ústavy Slovenskej republiky',
    '09-15': 'Sedembolestná Panna Mária', '11-01': 'Sviatok všetkých svätých', '11-17': 'Deň boja za slobodu a demokraciu',
    '12-24': 'Štedrý deň', '12-25': 'Prvý sviatok vianočný', '12-26': 'Druhý sviatok vianočný' },
    easter: { '-2': 'Veľký piatok', '1': 'Veľkonočný pondelok' } },
  UA: { west: false, fixed: { '01-01': 'Новий рік', '03-08': 'Міжнародний жіночий день', '05-01': 'День праці', '05-08': 'День пам’яті та перемоги над нацизмом',
    '06-28': 'День Конституції України', '07-15': 'День Української Державності', '08-24': 'День Незалежності України',
    '10-01': 'День захисників і захисниць України', '12-25': 'Різдво Христове' },
    easter: { '0': 'Великдень', '49': 'Трійця' } },
  CZ: { west: true, fixed: { '01-01': 'Nový rok', '05-01': 'Svátek práce', '05-08': 'Den vítězství', '07-05': 'Den slovanských věrozvěstů Cyrila a Metoděje',
    '07-06': 'Den upálení mistra Jana Husa', '09-28': 'Den české státnosti', '10-28': 'Den vzniku samostatného československého státu',
    '11-17': 'Den boje za svobodu a demokracii', '12-24': 'Štědrý den', '12-25': '1. svátek vánoční', '12-26': '2. svátek vánoční' },
    easter: { '-2': 'Velký pátek', '1': 'Velikonoční pondělí' } },
  PL: { west: true, fixed: { '01-01': 'Nowy Rok', '01-06': 'Święto Trzech Króli', '05-01': 'Święto Pracy', '05-03': 'Święto Konstytucji 3 Maja',
    '08-15': 'Wniebowzięcie Najświętszej Maryi Panny', '11-01': 'Wszystkich Świętych', '11-11': 'Narodowe Święto Niepodległości',
    '12-24': 'Wigilia Bożego Narodzenia', '12-25': 'Boże Narodzenie', '12-26': 'Drugi dzień Bożego Narodzenia' },
    easter: { '0': 'Wielkanoc', '1': 'Poniedziałek Wielkanocny', '49': 'Zielone Świątki', '60': 'Boże Ciało' } },
  HU: { west: true, fixed: { '01-01': 'Újév', '03-15': 'Nemzeti ünnep (1848–49-es forradalom)', '05-01': 'A munka ünnepe', '08-20': 'Az államalapítás ünnepe',
    '10-23': 'Nemzeti ünnep (1956-os forradalom)', '11-01': 'Mindenszentek', '12-24': 'Szenteste', '12-25': 'Karácsony', '12-26': 'Karácsony másnapja' },
    easter: { '-2': 'Nagypéntek', '0': 'Húsvétvasárnap', '1': 'Húsvéthétfő', '49': 'Pünkösdvasárnap', '50': 'Pünkösdhétfő' } },
  DE: { west: true, fixed: { '01-01': 'Neujahr', '05-01': 'Tag der Arbeit', '10-03': 'Tag der Deutschen Einheit', '12-25': '1. Weihnachtstag', '12-26': '2. Weihnachtstag' },
    easter: { '-2': 'Karfreitag', '1': 'Ostermontag', '39': 'Christi Himmelfahrt', '50': 'Pfingstmontag' } },
};
// Пасха: западная (григорианская) и православная (юлианская + 13 дней)
const easterW = y => { const a = y % 19, b = Math.floor(y / 100), c = y % 100, d = Math.floor(b / 4), e = b % 4, f = Math.floor((b + 8) / 25), g = Math.floor((b - f + 1) / 3),
  h = (19 * a + b - d - g + 15) % 30, i = Math.floor(c / 4), k = c % 4, l = (32 + 2 * e + 2 * i - h - k) % 7, m = Math.floor((a + 11 * h + 22 * l) / 451);
  return new Date(y, Math.floor((h + l - 7 * m + 114) / 31) - 1, ((h + l - 7 * m + 114) % 31) + 1) };
const easterO = y => { const a = y % 4, b = y % 7, c = y % 19, d = (19 * c + 15) % 30, e = (2 * a + 4 * b - d + 34) % 7;
  return new Date(y, Math.floor((d + e + 114) / 31) - 1, ((d + e + 114) % 31) + 1 + 13) };
const hcache = {};
export function holidaysFor(c, y) {   // для расчётов: страна задана явно
  const ck = `${c}${y}`; if (hcache[ck]) return hcache[ck];
  const D = HDATA[c], out = {};
  for (const [md, name] of Object.entries(D.fixed)) out[`${y}-${md}`] = name;
  const e = D.west ? easterW(y) : easterO(y);
  for (const [off, name] of Object.entries(D.easter)) out[fmt(new Date(e.getFullYear(), e.getMonth(), e.getDate() + +off))] = name;
  return hcache[ck] = out;
}
export const holidayMap = y => { const c = holCountry(); return c && H.on && HDATA[c] ? holidaysFor(c, y) : {} };   // для показа: зависит от страны и переключателя
export const holidayOf = k => holidayMap(+k.slice(0, 4))[k];
