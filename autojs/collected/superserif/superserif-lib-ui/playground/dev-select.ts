import '../src/styles/index.css';
import { Panel } from '../src/index';

const app = document.getElementById('app')!;
app.innerHTML = `<aside class="pg-side"><div class="pg-brand">@superserif/ui<small>dev · select menus</small></div></aside>
  <main class="pg-main"><section class="pg-card"><header><h2>Select menus</h2><p>Every dropdown in the risky spots: a preview select at the top with a folder right after, a select as the last control of a folder, a curve as the last control of a folder, a collapsed folder, the preset bar pinned and in the body. Each menu must open over its neighbours, unclipped.</p></header>
  <div class="pg-pair"><div class="pg-slot" data-theme="light" id="l"></div><div class="pg-slot" data-theme="dark" id="d"></div></div></section></main>`;

const swatch = (ctx: CanvasRenderingContext2D, v: string, w: number, hh: number, _t: number, tok: (n: string) => string): void => {
  const n = v === 'checker' ? 8 : v === 'stripes' ? 6 : 1;
  ctx.fillStyle = tok('color-text-3');
  for (let i = 0; i < n; i++) for (let j = 0; j < (v === 'checker' ? 3 : 1); j++) if ((i + j) % 2 === 0) ctx.fillRect(i * w / n, j * hh / 3, w / n, v === 'checker' ? hh / 3 : hh);
};

// ?float=light|dark mounts one floating panel instead (fixed, body scrolls), the way sketches use it
const float = new URLSearchParams(location.search).get('float') as 'light' | 'dark' | null;
const panels: Panel[] = [];
for (const [slot, theme] of float ? [[null, float] as const] : [['l', 'light'], ['d', 'dark']] as const) {
  const s = { mode: 'checker', blend: 'normal', shape: 'square', wave: 'sine', ease: { type: 'bezier', points: [0.25, 0.1, 0.25, 1] }, cols: 8, rows: 8, gap: 2 };
  const p = new Panel({ title: 'select menus', meta: theme, ...(slot ? { container: document.getElementById(slot)! } : {}), theme, storageKey: `dev-select-${theme}` });
  p.addPresets();
  p.addSelect(s, 'mode', { options: { Checker: 'checker', Stripes: 'stripes', Solid: 'solid', Noise: 'noise' }, preview: swatch });
  const grid = p.addFolder('Grille');
  grid.add(s, 'cols', { min: 1, max: 32, step: 1 });
  grid.add(s, 'rows', { min: 1, max: 32, step: 1 });
  grid.addSelect(s, 'blend', { options: ['normal', 'multiply', 'screen', 'overlay', 'difference'] });
  const look = p.addFolder('Look');
  look.add(s, 'gap', { min: 0, max: 10, step: 1 });
  look.addSelect(s, 'shape', { label: 'shape of every cell in the grid', options: { Square: 'square', Circle: 'circle', Diamond: 'diamond', Cross: 'cross' }, preview: swatch });
  const motion = p.addFolder('Motion');
  motion.addCurve(s, 'ease');
  const closed = p.addFolder('Folded', { collapsed: true });
  closed.addSelect(s, 'wave', { options: ['sine', 'noise', 'ripple', 'saw'] });
  p.addPresets({ placement: 'body' });
  panels.push(p);
}
// dev only: expose for e2e scripts
(window as any).__panels = panels;
