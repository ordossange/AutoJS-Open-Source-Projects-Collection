// Tłumaczenia interfejsu (PL / EN). Teksty pól formularza są w params.js jako { pl, en }.

const STORAGE_KEY = 'pcb-holder-lang';
const LOCALES = { pl: 'pl-PL', en: 'en-US' };

const STRINGS = {
  pl: {
    'app.title': 'Trzymacz PCB i szablonu',
    'app.name': 'Trzymacz PCB',
    'app.tagline': 'do nakładania pasty',
    'btn.load': 'Wczytaj',
    'btn.save': 'Zapisz',
    'btn.reset': 'Domyślne',
    'btn.stl': 'Pobierz STL',
    'view.iso': 'Izometria',
    'view.top': 'Z góry',
    'view.bottom': 'Z dołu',
    'view.showPcb': 'Pokaż płytkę',
    'loading': 'Ładowanie silnika geometrii…',
    'loadFailed': 'Nie udało się załadować bibliotek 3D. Sprawdź połączenie z internetem i odśwież stronę.',
    'info.size': 'Podstawa',
    'info.railGap': 'Między listwami',
    'info.pocket': 'Gniazdo',
    'info.hole': 'Otwór',
    'info.volume': 'Objętość',
    'info.mass': '≈ {g} g PLA',
    'info.triangles': 'Trójkąty',
    'file.prefix': 'trzymacz',
    'err.depth': 'Głębokość gniazda (grubość PCB + korekta) musi być większa od zera.',
    'err.floor': 'Dno gniazda ma tylko {floor} mm – zwiększ grubość podstawy do min. {min} mm.',
    'err.fit': 'Gniazdo na płytkę nie mieści się w podstawie – powiększ szablon.',
    'err.geometry': 'Błąd geometrii: {status}',
    'err.badJson': 'Nie udało się odczytać pliku z parametrami (oczekiwany JSON).',
    'warn.wall': 'Cienka ścianka przy gnieździe: {wall} mm.',
    'warn.ledge': 'Półka jest za szeroka względem płytki – otwór przelotowy pominięto.',
    'warn.fingers': 'Wycięcia na palce sięgają krawędzi podstawy.',
    'warn.notch': 'Wycięcie na krawędzi nachodzi na gniazdo płytki.',
    'warn.rails': 'Listwy nachodzą na gniazdo płytki.',
    'warn.parts': 'Model składa się z {n} oddzielnych części.',
    'warn.stencilSmall': 'Szablon jest mały względem płytki – zalecane min. {w} × {h} mm.',
  },
  en: {
    'app.title': 'PCB Stencil Holder',
    'app.name': 'PCB holder',
    'app.tagline': 'for solder paste stencils',
    'btn.load': 'Load',
    'btn.save': 'Save',
    'btn.reset': 'Defaults',
    'btn.stl': 'Download STL',
    'view.iso': 'Isometric',
    'view.top': 'Top',
    'view.bottom': 'Bottom',
    'view.showPcb': 'Show PCB',
    'loading': 'Loading geometry engine…',
    'loadFailed': 'Could not load the 3D libraries. Check your internet connection and reload the page.',
    'info.size': 'Base',
    'info.railGap': 'Between rails',
    'info.pocket': 'Pocket',
    'info.hole': 'Opening',
    'info.volume': 'Volume',
    'info.mass': '≈ {g} g PLA',
    'info.triangles': 'Triangles',
    'file.prefix': 'pcb_holder',
    'err.depth': 'Pocket depth (PCB thickness + adjustment) must be greater than zero.',
    'err.floor': 'The pocket floor is only {floor} mm thick – increase the base thickness to at least {min} mm.',
    'err.fit': 'The PCB pocket does not fit in the base – make the stencil larger.',
    'err.geometry': 'Geometry error: {status}',
    'err.badJson': 'Could not read the parameter file (JSON expected).',
    'warn.wall': 'Thin wall next to the pocket: {wall} mm.',
    'warn.ledge': 'The ledge is too wide for this PCB – the through opening was skipped.',
    'warn.fingers': 'The finger cutouts reach the edge of the base.',
    'warn.notch': 'The edge notch overlaps the PCB pocket.',
    'warn.rails': 'The rails overlap the PCB pocket.',
    'warn.parts': 'The model consists of {n} separate parts.',
    'warn.stencilSmall': 'The stencil is small for this PCB – at least {w} × {h} mm is recommended.',
  },
};

export const LANGS = Object.keys(STRINGS);

let lang = detect();

function detect() {
  try {
    const saved = localStorage.getItem(STORAGE_KEY);
    if (LANGS.includes(saved)) return saved;
  } catch { /* brak localStorage */ }
  return navigator.language?.toLowerCase().startsWith('pl') ? 'pl' : 'en';
}

export function getLang() {
  return lang;
}

export function setLang(next) {
  lang = next;
  try {
    localStorage.setItem(STORAGE_KEY, next);
  } catch { /* brak localStorage */ }
}

// Liczba w formacie bieżącego języka, maks. 2 miejsca po przecinku.
export function num(v) {
  return (+v.toFixed(2)).toLocaleString(LOCALES[lang]);
}

export function t(key, vars = {}) {
  const text = STRINGS[lang][key] ?? STRINGS.pl[key] ?? key;
  return text.replace(/\{(\w+)\}/g, (_, k) => (typeof vars[k] === 'number' ? num(vars[k]) : String(vars[k] ?? '')));
}

// Tekst z obiektu { pl, en } (etykiety pól w params.js).
export function tr(text) {
  return typeof text === 'string' ? text : text[lang] ?? text.pl;
}
