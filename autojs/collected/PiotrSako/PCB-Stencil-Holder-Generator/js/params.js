// Definicja parametrów trzymacza. Formularz w panelu jest generowany z tej listy.
// Wartości domyślne oszacowane z rysunku referencyjnego (podstawa 100 × 100 mm).
// Teksty są w dwóch językach: L(polski, angielski).
// showIf: klucz pola tak/nie albo funkcja (parametry) => czy pokazać pole.
// input: pole podawane przez użytkownika także w trybie automatycznym (reszta jest dobierana).

const L = (pl, en) => ({ pl, en });
const isRect = (p) => p.pcbShape === 'rect';

const WIDTH = L('Szerokość', 'Width');
const HEIGHT = L('Wysokość', 'Height');
const THICKNESS = L('Grubość', 'Thickness');
const RADIUS = L('Promień', 'Radius');

export const SECTIONS = [
  {
    title: L('Tryb', 'Mode'),
    fields: [
      { key: 'mode', label: L('Dobór parametrów', 'Parameters'), type: 'select', def: 'auto', input: true,
        options: [['auto', L('Automatyczny', 'Automatic')], ['manual', L('Ręczny', 'Manual')]],
        hint: L('Auto: podajesz tylko płytkę i szablon, resztę dobiera generator. Tryb ręczny startuje od dobranych wartości.',
          'Auto: enter only the PCB and stencil, the generator picks the rest. Manual mode starts from the picked values.') },
    ],
  },
  {
    title: L('Płytka PCB', 'PCB'),
    fields: [
      { key: 'pcbShape', label: L('Kształt', 'Shape'), type: 'select', def: 'rect', input: true,
        options: [['rect', L('Prostokątna', 'Rectangular')], ['round', L('Okrągła', 'Round')]] },
      { key: 'pcbW', label: WIDTH, unit: 'mm', def: 50, min: 1, step: 0.1, input: true, showIf: isRect },
      { key: 'pcbH', label: HEIGHT, unit: 'mm', def: 50, min: 1, step: 0.1, input: true, showIf: isRect },
      { key: 'pcbD', label: L('Średnica', 'Diameter'), unit: 'mm', def: 50, min: 1, step: 0.1, input: true,
        showIf: (p) => !isRect(p) },
      { key: 'pcbT', label: THICKNESS, unit: 'mm', def: 1.6, min: 0.2, step: 0.1, input: true },
      { key: 'clearance', label: L('Luz na stronę', 'Clearance per side'), unit: 'mm', def: 0.05, min: 0, step: 0.05,
        hint: L('Dodawany do wymiaru gniazda z każdej strony płytki.',
          'Added to the pocket size on each side of the PCB.') },
      { key: 'depthAdj', label: L('Korekta głębokości', 'Depth adjustment'), unit: 'mm', def: 0, step: 0.05,
        hint: L('Głębokość gniazda = grubość PCB + korekta. Wartość ujemna: płytka lekko wystaje ponad podstawę.',
          'Pocket depth = PCB thickness + adjustment. Negative value: the PCB sits slightly above the base.') },
      { key: 'cornerRelief', label: L('Podcięcia w narożnikach', 'Corner reliefs'), type: 'bool', def: true, showIf: isRect,
        hint: L('Okrągłe podcięcia w rogach gniazda – drukarka nie zrobi ostrego narożnika, a płytka ma ostre rogi.',
          'Round reliefs in the pocket corners – a printer cannot make a sharp inside corner, but the PCB has sharp corners.') },
      { key: 'cornerReliefR', label: L('Promień podcięć', 'Relief radius'), unit: 'mm', def: 1, min: 0.1, step: 0.1,
        showIf: (p) => isRect(p) && p.cornerRelief },
    ],
  },
  {
    title: L('Szablon (stencil)', 'Stencil'),
    fields: [
      { key: 'stencilW', label: WIDTH, unit: 'mm', def: 90, min: 5, step: 0.5, input: true,
        hint: L('Szablon mieści się między listwami – szerokość podstawy = szablon + luzy + listwy.',
          'The stencil fits between the rails – base width = stencil + clearances + rails.') },
      { key: 'stencilH', label: HEIGHT, unit: 'mm', def: 100, min: 5, step: 0.5, input: true,
        hint: L('Wysokość podstawy jest równa wysokości szablonu.', 'The base height equals the stencil height.') },
      { key: 'stencilGap', label: L('Luz przy listwach', 'Clearance at rails'), unit: 'mm', def: 0.2, min: 0, step: 0.05,
        showIf: 'rails', hint: L('Luz między szablonem a każdą z listew.', 'Gap between the stencil and each rail.') },
    ],
  },
  {
    title: L('Podstawa', 'Base plate'),
    fields: [
      { key: 'baseT', label: THICKNESS, unit: 'mm', def: 3, min: 0.5, step: 0.1 },
      { key: 'baseR', label: L('Zaokrąglenie narożników', 'Corner radius'), unit: 'mm', def: 0, min: 0, step: 0.5 },
      { key: 'pocketX', label: L('Przesunięcie gniazda X', 'Pocket offset X'), unit: 'mm', def: 0, step: 0.5 },
      { key: 'pocketY', label: L('Przesunięcie gniazda Y', 'Pocket offset Y'), unit: 'mm', def: 0, step: 0.5 },
    ],
  },
  {
    title: L('Otwór pod płytką', 'Opening under the PCB'),
    fields: [
      { key: 'throughHole', label: L('Otwór przelotowy', 'Through opening'), type: 'bool', def: true,
        hint: L('Płytka opiera się tylko na półce dookoła – miejsce na elementy od spodu.',
          'The PCB rests only on a ledge around its edge – room for components on the bottom side.') },
      { key: 'ledge', label: L('Szerokość półki', 'Ledge width'), unit: 'mm', def: 5, min: 0.5, step: 0.5, showIf: 'throughHole' },
    ],
  },
  {
    title: L('Wycięcia na palce', 'Finger cutouts'),
    fields: [
      { key: 'fingers', label: L('Wycięcia na palce', 'Finger cutouts'), type: 'bool', def: true,
        hint: L('Ułatwiają wyjęcie płytki z gniazda.', 'Make it easier to lift the PCB out of the pocket.') },
      { key: 'fingerR', label: RADIUS, unit: 'mm', def: 9, min: 1, step: 0.5, showIf: 'fingers' },
      { key: 'fingerAxis', label: L('Położenie', 'Position'), type: 'select', def: 'x', showIf: 'fingers',
        options: [['x', L('Lewo / prawo', 'Left / right')], ['y', L('Góra / dół', 'Top / bottom')]] },
    ],
  },
  {
    title: L('Wycięcie na krawędzi', 'Edge notch'),
    fields: [
      { key: 'notch', label: L('Wycięcie na krawędzi', 'Edge notch'), type: 'bool', def: true,
        hint: L('Półokrągłe wycięcie ułatwiające podważenie szablonu.', 'Semicircular notch for lifting the stencil.') },
      { key: 'notchR', label: RADIUS, unit: 'mm', def: 11, min: 1, step: 0.5, showIf: 'notch' },
      { key: 'notchEdge', label: L('Krawędź', 'Edge'), type: 'select', def: 'bottom', showIf: 'notch',
        options: [
          ['bottom', L('Dolna', 'Bottom')],
          ['top', L('Górna', 'Top')],
          ['left', L('Lewa', 'Left')],
          ['right', L('Prawa', 'Right')],
        ] },
    ],
  },
  {
    title: L('Listwy pozycjonujące szablon', 'Stencil alignment rails'),
    fields: [
      { key: 'rails', label: L('Listwy', 'Rails'), type: 'bool', def: true,
        hint: L('Wystające listwy przy górnych narożnikach – oparcie i pozycjonowanie szablonu.',
          'Raised rails at the top corners for resting and aligning the stencil.') },
      { key: 'railW', label: WIDTH, unit: 'mm', def: 5, min: 0.5, step: 0.5, showIf: 'rails' },
      { key: 'railL', label: L('Długość', 'Length'), unit: 'mm', def: 27, min: 1, step: 1, showIf: 'rails' },
      { key: 'railH', label: HEIGHT, unit: 'mm', def: 2.5, min: 0.1, step: 0.1, showIf: 'rails' },
    ],
  },
  {
    title: L('Jakość', 'Quality'),
    collapsed: true,
    fields: [
      { key: 'segments', label: L('Segmenty okręgu', 'Circle segments'), def: 96, min: 16, max: 256, step: 8 },
    ],
  },
];

export const FIELDS = SECTIONS.flatMap((s) => s.fields);

export function defaults() {
  return Object.fromEntries(FIELDS.map((f) => [f.key, f.def]));
}

// Uzupełnia brakujące / błędne wartości domyślnymi (np. przy wczytaniu starego pliku JSON).
export function sanitize(raw) {
  const out = defaults();
  if (!raw || typeof raw !== 'object') return out;
  for (const f of FIELDS) {
    const v = raw[f.key];
    if (f.type === 'bool') {
      if (typeof v === 'boolean') out[f.key] = v;
    } else if (f.type === 'select') {
      if (f.options.some(([val]) => val === v)) out[f.key] = v;
    } else if (typeof v === 'number' && Number.isFinite(v)) {
      out[f.key] = v;
    }
  }
  return out;
}
