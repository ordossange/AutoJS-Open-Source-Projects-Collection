// Tryb automatyczny: z kształtu i rozmiaru płytki oraz rozmiaru szablonu dobiera
// wszystkie pozostałe parametry. Wartości rosną z rozmiarem wolniej niż liniowo
// (interpolacja w skali logarytmicznej między punktami kontrolnymi), a potem są
// przycinane do miejsca, które faktycznie jest w podstawie.

const MIN_MATERIAL = 3; // min. materiał między wycięciem a gniazdem / krawędzią [mm]
const MIN_FINGER = 1.5; // mniejsze wycięcie na palce nie ma sensu (szczypce)
const MIN_NOTCH = 3;

// Punkty kontrolne [rozmiar, wartość] w mm.
const CURVES = {
  floor: [[20, 1.2], [50, 1.4], [100, 1.8], [200, 2.4]],                   // dno gniazda, wg dłuższego boku
  relief: [[10, 0.5], [30, 0.8], [60, 1], [150, 1.5]],                     // wg krótszego boku
  ledge: [[8, 1], [20, 2], [50, 5], [100, 6.5], [200, 8]],                 // wg krótszego boku
  finger: [[10, 1.5], [20, 3], [30, 5], [50, 9], [80, 10], [150, 11]],     // wg średniej boków płytki
  notch: [[40, 4], [70, 7], [100, 11], [160, 12]],                         // wg krótszego boku szablonu
  railW: [[40, 3], [100, 5], [200, 6]],
  railL: [[40, 12], [100, 27], [200, 40]],
  railH: [[40, 1.5], [100, 2.5], [200, 3]],
};

function curve(points, x) {
  if (x <= points[0][0]) return points[0][1];
  for (let i = 1; i < points.length; i++) {
    const [x1, y1] = points[i];
    if (x <= x1) {
      const [x0, y0] = points[i - 1];
      return y0 + (y1 - y0) * Math.log(x / x0) / Math.log(x1 / x0);
    }
  }
  return points[points.length - 1][1];
}

const roundTo = (v, step) => +(Math.round(v / step) * step).toFixed(2);

// „Ładne” wartości: krok 0,1 / 0,25 / 0,5 mm zależnie od wielkości.
const stepFor = (v) => (v < 2 ? 0.1 : v < 5 ? 0.25 : 0.5);
const nice = (v) => roundTo(v, stepFor(v));
const niceDown = (v) => +(Math.floor(v / stepFor(v) + 1e-6) * stepFor(v)).toFixed(2);

// Wartość z krzywej, ale nie większa niż dostępne miejsce.
const fit = (v, limit) => Math.min(nice(v), niceDown(limit));

export function autoParams(p) {
  const round = p.pcbShape === 'round';
  const pcbW = round ? p.pcbD : p.pcbW;
  const pcbH = round ? p.pcbD : p.pcbH;
  const long = Math.max(pcbW, pcbH);
  const short = Math.min(pcbW, pcbH);
  const size = Math.sqrt(pcbW * pcbH); // charakterystyczny rozmiar płytki
  const stencil = Math.min(p.stencilW, p.stencilH);

  const q = { ...p };
  q.clearance = 0.05; // stały luz płytki na stronę, niezależny od rozmiaru
  q.depthAdj = 0;
  q.cornerRelief = !round;
  q.cornerReliefR = roundTo(curve(CURVES.relief, short), 0.1);
  q.baseT = roundTo(p.pcbT + curve(CURVES.floor, long), 0.1);
  q.baseR = 0;
  q.pocketX = 0;
  q.pocketY = 0;
  q.segments = 96;

  q.rails = true;
  q.stencilGap = 0.2;
  q.railW = roundTo(curve(CURVES.railW, stencil), 0.5);
  q.railL = Math.round(curve(CURVES.railL, stencil));
  q.railH = roundTo(curve(CURVES.railH, stencil), 0.5);

  // Miejsce w podstawie dookoła gniazda.
  const pw = pcbW + 2 * q.clearance;
  const ph = pcbH + 2 * q.clearance;
  const marginX = (p.stencilW + 2 * (q.stencilGap + q.railW) - pw) / 2;
  const marginY = (p.stencilH - ph) / 2;

  // Półka wg krótszego boku; otwór zostaje min. 40 % tego boku.
  q.throughHole = short >= 8;
  q.ledge = Math.max(0.5, fit(curve(CURVES.ledge, short), 0.3 * short));

  // Wycięcia na palce: najpierw lewo / prawo, a gdy tam brak miejsca – góra / dół.
  // Szerokość wycięcia max. 60 % boku płytki, za nim min. MIN_MATERIAL podstawy.
  const want = curve(CURVES.finger, size);
  const rX = fit(want, Math.min(0.3 * ph, marginX - MIN_MATERIAL));
  const rY = fit(want, Math.min(0.3 * pw, marginY - MIN_MATERIAL));
  q.fingerAxis = rX >= MIN_FINGER || rX >= rY ? 'x' : 'y';
  const rF = q.fingerAxis === 'x' ? rX : rY;
  q.fingers = rF >= MIN_FINGER;
  q.fingerR = Math.max(rF, MIN_FINGER);

  // Wycięcie na dolnej krawędzi (podważenie szablonu) – nie może dojść do gniazda
  // ani do dolnego wycięcia na palce.
  const below = marginY - (q.fingers && q.fingerAxis === 'y' ? q.fingerR + 2 : MIN_MATERIAL);
  const rN = fit(curve(CURVES.notch, stencil), below);
  q.notch = rN >= MIN_NOTCH;
  q.notchR = Math.max(rN, MIN_NOTCH);
  q.notchEdge = 'bottom';

  return q;
}
