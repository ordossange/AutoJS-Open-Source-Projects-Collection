// Parametryczny model trzymacza zbudowany z operacji boolowskich manifold-3d.
// Układ współrzędnych: środek podstawy w (0, 0), Y w górę rysunku, Z = grubość (spód na Z = 0).

import Module from 'manifold-3d';

const MIN_FLOOR = 0.4; // minimalna grubość dna pod gniazdem [mm]
const STENCIL_MARGIN = 10; // zalecany zapas szablonu poza płytką z każdej strony [mm]

let wasm = null;

export async function initGeometry() {
  wasm = await Module();
  wasm.setup();
}

// Wymiary pochodne liczone z parametrów.
// Podstawa wynika z rozmiaru szablonu: szablon (+ luz) mieści się między listwami.
// Dla okrągłej płytki pw = ph = średnica gniazda (holeW = holeH = średnica otworu).
export function derive(p) {
  const round = p.pcbShape === 'round';
  const pw = (round ? p.pcbD : p.pcbW) + 2 * p.clearance;
  const ph = (round ? p.pcbD : p.pcbH) + 2 * p.clearance;
  const depth = p.pcbT + p.depthAdj;
  const holeW = pw - 2 * p.ledge;
  const holeH = ph - 2 * p.ledge;
  const railGap = p.stencilW + (p.rails ? 2 * p.stencilGap : 0); // odstęp między listwami
  return {
    round, pw, ph, depth, holeW, holeH, railGap,
    baseW: railGap + (p.rails ? 2 * p.railW : 0),
    baseH: p.stencilH,
    floor: p.baseT - depth,
    hasHole: p.throughHole && holeW > 1 && holeH > 1,
    height: p.baseT + (p.rails ? p.railH : 0),
  };
}

function notchCenter(p, W, H) {
  switch (p.notchEdge) {
    case 'top': return [0, H / 2];
    case 'left': return [-W / 2, 0];
    case 'right': return [W / 2, 0];
    default: return [0, -H / 2];
  }
}

// Odległość punktu od krawędzi gniazda (0, gdy punkt leży w gnieździe).
function pocketDistance(d, cx, cy, x, y) {
  if (d.round) return Math.max(Math.hypot(x - cx, y - cy) - d.pw / 2, 0);
  const dx = Math.max(Math.abs(x - cx) - d.pw / 2, 0);
  const dy = Math.max(Math.abs(y - cy) - d.ph / 2, 0);
  return Math.hypot(dx, dy);
}

// Czy gniazdo nachodzi na prostokąt [x0, x1] × [y0, y1]?
function pocketHitsRect(d, cx, cy, x0, y0, x1, y1) {
  if (d.round) {
    const dx = Math.max(x0 - cx, 0, cx - x1);
    const dy = Math.max(y0 - cy, 0, cy - y1);
    return Math.hypot(dx, dy) < d.pw / 2;
  }
  return cx - d.pw / 2 < x1 && cx + d.pw / 2 > x0 && cy - d.ph / 2 < y1 && cy + d.ph / 2 > y0;
}

// Komunikaty są parami [klucz tłumaczenia, zmienne] – tekst składa i18n.js.
export function validate(p) {
  const d = derive(p);
  const errors = [];
  const warnings = [];
  const W = d.baseW, H = d.baseH, cx = p.pocketX, cy = p.pocketY;

  if (d.depth <= 0) {
    errors.push(['err.depth']);
  } else if (d.floor < MIN_FLOOR) {
    errors.push(['err.floor', { floor: d.floor, min: d.depth + MIN_FLOOR }]);
  }

  const wallX = W / 2 - (Math.abs(cx) + d.pw / 2);
  const wallY = H / 2 - (Math.abs(cy) + d.ph / 2);
  const wall = Math.min(wallX, wallY);
  if (wall <= 0) errors.push(['err.fit']);
  else if (wall < 2) warnings.push(['warn.wall', { wall }]);

  // Szablon musi wystawać poza płytkę (taśma, rozbieg rakli).
  const minW = Math.ceil(d.pw - 2 * p.clearance + 2 * STENCIL_MARGIN);
  const minH = Math.ceil(d.ph - 2 * p.clearance + 2 * STENCIL_MARGIN);
  if (p.stencilW < minW || p.stencilH < minH) warnings.push(['warn.stencilSmall', { w: minW, h: minH }]);

  if (p.throughHole && !d.hasHole) warnings.push(['warn.ledge']);

  if (p.fingers && (p.fingerAxis === 'x' ? wallX : wallY) - p.fingerR <= 0) {
    warnings.push(['warn.fingers']);
  }

  if (p.notch) {
    const [nx, ny] = notchCenter(p, W, H);
    if (pocketDistance(d, cx, cy, nx, ny) < p.notchR) warnings.push(['warn.notch']);
  }

  if (p.rails) {
    const y0 = H / 2 - p.railL;
    if (pocketHitsRect(d, cx, cy, -W / 2, y0, -W / 2 + p.railW, H / 2)
      || pocketHitsRect(d, cx, cy, W / 2 - p.railW, y0, W / 2, H / 2)) {
      warnings.push(['warn.rails']);
    }
  }

  return { errors, warnings };
}

// Buduje bryłę i zwraca siatkę trójkątów (pozycje + indeksy) oraz statystyki.
export function buildHolder(p) {
  const { CrossSection } = wasm;
  const d = derive(p);
  const W = d.baseW, H = d.baseH, cx = p.pocketX, cy = p.pocketY;
  const seg = Math.max(8, Math.round(p.segments));

  // Wszystkie obiekty WASM trzeba ręcznie zwolnić – zbieramy je tutaj.
  const tmp = [];
  const own = (o) => { tmp.push(o); return o; };
  const rect = (w, h, x = 0, y = 0) => own(own(CrossSection.square([w, h], true)).translate([x, y]));
  const circle = (r, x, y) => own(own(CrossSection.circle(r, seg)).translate([x, y]));
  const union = (parts) => own(CrossSection.union(parts));

  try {
    const baseR = Math.min(p.baseR, Math.min(W, H) / 2 - 0.01);
    const outline = baseR > 0
      ? own(rect(W - 2 * baseR, H - 2 * baseR).offset(baseR, 'Round', 2, seg))
      : rect(W, H);

    // Wycięcia przez całą grubość podstawy.
    const through = [];
    if (p.notch) through.push(circle(p.notchR, ...notchCenter(p, W, H)));
    if (d.hasHole) through.push(d.round ? circle(d.holeW / 2, cx, cy) : rect(d.holeW, d.holeH, cx, cy));
    if (p.fingers) {
      const r = p.fingerR;
      if (p.fingerAxis === 'x') {
        through.push(circle(r, cx - d.pw / 2, cy), circle(r, cx + d.pw / 2, cy));
        if (d.hasHole) through.push(rect(d.pw, 2 * r, cx, cy)); // przecięcie półki do otworu
      } else {
        through.push(circle(r, cx, cy - d.ph / 2), circle(r, cx, cy + d.ph / 2));
        if (d.hasHole) through.push(rect(2 * r, d.ph, cx, cy));
      }
    }
    const body2D = through.length ? own(outline.subtract(union(through))) : outline;

    // Gniazdo na płytkę – od góry na głębokość PCB.
    let pocket2D;
    if (d.round) {
      // Wielokąt opisany na okręgu – gniazdo nigdzie nie jest węższe niż nominalna średnica.
      pocket2D = circle(d.pw / 2 / Math.cos(Math.PI / seg), cx, cy);
    } else {
      const pocketParts = [rect(d.pw, d.ph, cx, cy)];
      if (p.cornerRelief) {
        for (const sx of [-1, 1]) {
          for (const sy of [-1, 1]) {
            pocketParts.push(circle(p.cornerReliefR, cx + sx * d.pw / 2, cy + sy * d.ph / 2));
          }
        }
      }
      pocket2D = union(pocketParts);
    }
    const pocket3D = own(own(pocket2D.extrude(d.depth + 1)).translate([0, 0, d.floor]));

    let solid = own(body2D.extrude(p.baseT));
    solid = own(solid.subtract(pocket3D));

    // Listwy przy górnych narożnikach, przycięte do kształtu podstawy.
    if (p.rails) {
      const L = Math.min(p.railL, H);
      const railRects = union([
        rect(p.railW, L, -W / 2 + p.railW / 2, H / 2 - L / 2),
        rect(p.railW, L, W / 2 - p.railW / 2, H / 2 - L / 2),
      ]);
      const rails2D = own(own(railRects.intersect(body2D)).subtract(pocket2D));
      if (!rails2D.isEmpty()) {
        const rails3D = own(own(rails2D.extrude(p.railH)).translate([0, 0, p.baseT]));
        solid = own(solid.add(rails3D));
      }
    }

    const status = solid.status();
    if (status !== 'NoError') throw new Error(status);

    const mesh = solid.getMesh();
    const np = mesh.numProp;
    const vp = mesh.vertProperties;
    const nv = vp.length / np;
    const positions = new Float32Array(nv * 3);
    for (let i = 0; i < nv; i++) {
      positions[i * 3] = vp[i * np];
      positions[i * 3 + 1] = vp[i * np + 1];
      positions[i * 3 + 2] = vp[i * np + 2];
    }

    const parts = solid.decompose();
    const partCount = parts.length;
    for (const m of parts) m.delete();

    return {
      positions,
      indices: new Uint32Array(mesh.triVerts),
      volume: solid.volume(),
      triangles: solid.numTri(),
      parts: partCount,
      derived: d,
    };
  } finally {
    for (const o of tmp) o.delete();
  }
}
