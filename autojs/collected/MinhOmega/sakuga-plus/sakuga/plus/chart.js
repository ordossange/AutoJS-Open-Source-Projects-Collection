// Sakuga Chart: a tiny SVG chart (type="bar", "line" or "donut") drawn like the rest of the set: flat light tone over a shadow tone,
// ink outline, pink only for the accent. Plain at rest. The first time it comes on screen it grows in: bars spring up one after
// another and overshoot, the line draws itself and its points pop, the donut sweeps round; wedges mark the top value when it lands.
// Set el.data = [{ label, value }, ...] (or a data='[...]' attribute). A visually hidden table carries the numbers for screen readers.
// Dashboard mode: el.series = [{ name, values, tone? }] + el.labels (+ el.thresholds = [{ value, label }]) draws a multi-series
// bar (grouped, or `stacked`) or line chart with a y axis, a legend, dashed threshold rules and a hover readout; `time` reads
// labels as unix seconds; `live` makes later updates redraw in place instead of growing in again.
(() => { const fx = window.SakugaFX; if (!fx) return console.warn('load /sakuga/sakuga.js first');
const { Spring, esc, clamp, ticks, kira, later, TAU } = fx;
const DISP = '"Avenir Next", "Nunito", -apple-system, "Segoe UI", system-ui, sans-serif';
const W = 320, H = 190, X0 = 14, X1 = 306, Y0 = 22, Y1 = 158;
const TONES = ['var(--sk-pri)', 'var(--sk-soft)', 'var(--sk-card)', 'var(--sk-acc)', 'var(--sk-track)'];
const MT = ['var(--sk-pri)', 'var(--sk-acc)', 'var(--sk-ink)', 'var(--sk-soft)', 'var(--sk-dim)', 'var(--sk-track)'];
const MH = 232, MA = 50, MT0 = 12, MB = 198;
const nice = (v) => { const p = 10 ** Math.floor(Math.log10(v)); return [1, 2, 2.5, 5, 10].map((k) => k * p).find((k) => k >= v * 0.999) || v; };
const pad = (n) => String(n).padStart(2, '0');
const fmt = (v) => (Math.abs(v) >= 1000 ? (v / 1000).toFixed(v % 1000 ? 1 : 0) + 'k' : String(+v.toFixed(2)));

class SakugaChart extends fx.Base {
  static observedAttributes = ['data', 'type', 'stacked', 'time', 'unit'];
  static css = `
    :host { display: block; width: var(--sk-chart-width, 100%); max-width: 100%; }
    .wrap { display: flex; flex-wrap: wrap; align-items: center; justify-content: center; gap: 12px 18px; }
    svg { display: block; width: 100%; height: auto; overflow: visible; font: italic 800 13px ${DISP}; }
    :host([type=donut]) svg { width: 190px; flex: none; }
    .o { stroke: var(--sk-ink); stroke-width: 2.4; stroke-linejoin: round; } .sh { fill: var(--sk-soft); } .li { fill: var(--sk-card); }
    .base { stroke: var(--sk-ink); stroke-width: 2.4; stroke-linecap: round; } .grid { stroke: var(--sk-line, #e6e4f5); stroke-width: 1.5; stroke-dasharray: 4 5; }
    .ln { fill: none; stroke: var(--sk-ink); stroke-width: 3; stroke-linejoin: round; stroke-linecap: round; }
    .area { fill: url(#dots); } .dot circle { fill: var(--sk-soft); } .vl { fill: var(--sk-ink); text-anchor: middle; } .xl { fill: var(--sk-dim); text-anchor: middle; font-weight: 700; font-style: normal; }
    .top .sh { fill: var(--sk-acc); }
    ul { margin: 0; padding: 0; list-style: none; font-size: 13.5px; } li { display: flex; align-items: center; gap: 8px; margin: 4px 0; }
    .m { position: relative; width: 100%; } .m svg { font: 600 12px/1 -apple-system, "Segoe UI", system-ui, sans-serif; }
    .m .yl { fill: var(--sk-dim); text-anchor: end; } .m .xl { font-style: normal; font-weight: 600; }
    .m .b { stroke: var(--sk-ink); stroke-width: 1.2; } .m .thin .b { stroke: none; }
    .m .sl { fill: none; stroke-width: 2.6; stroke-linejoin: round; stroke-linecap: round; } .m .sd { stroke: var(--sk-ink); stroke-width: 1.6; }
    .m .th { stroke: var(--sk-acc); stroke-width: 1.8; stroke-dasharray: 7 5; } .m .tl { fill: var(--sk-acc); text-anchor: end; font-weight: 800; }
    .m .cur { stroke: var(--sk-ink); stroke-width: 1.2; stroke-dasharray: 2 3; } .m .hit { fill: transparent; }
    .lg { display: flex; flex-wrap: wrap; gap: 4px 12px; margin: 0 0 4px; font-size: 12.5px; } .lg li { margin: 0; gap: 6px; } .lg i { width: 11px; height: 11px; border-width: 1.8px; }
    .lg b { padding-left: 2px; margin-left: 0; }
    .tip { position: absolute; top: 0; pointer-events: none; transform: translateX(-50%); background: var(--sk-card); color: var(--sk-ink); border: 1.8px solid var(--sk-ink);
      border-radius: 9px; box-shadow: 3px 4px 0 var(--sk-soft); padding: 5px 8px; font-size: 12px; line-height: 1.35; white-space: nowrap; z-index: 2; }
    .tip b { font-variant-numeric: tabular-nums; } .tip i { display: inline-block; width: 8px; height: 8px; border-radius: 2px; margin-right: 5px; border: 1.4px solid var(--sk-ink); }
    li i { width: 14px; height: 14px; border: 2.2px solid var(--sk-ink); border-radius: 4px; } li b { margin-left: auto; padding-left: 12px; font-variant-numeric: tabular-nums; }`;
  get data() { return this.d || []; }
  set data(d) { this.d = (Array.isArray(d) ? d : []).map((p) => ({ label: String(p.label ?? ''), value: +p.value || 0 })); if (this.ready) this.draw(); }
  get series() { return this.sr || []; }
  set series(v) { this.sr = (Array.isArray(v) ? v : []).map((x, i) => ({ name: String(x.name ?? ''), tone: x.tone || MT[i % MT.length], values: (x.values || []).map((y) => (y == null || y === '' || !Number.isFinite(+y) ? null : +y)) })); this.upd(); }
  get labels() { return this.lb || []; }
  set labels(v) { this.lb = Array.isArray(v) ? v : []; this.upd(); }
  get thresholds() { return this.th || []; }
  set thresholds(v) { this.th = Array.isArray(v) ? v : []; this.upd(); }
  // batch: several property sets in one task draw once
  upd() { if (this.ready && !this.q) { this.q = true; queueMicrotask(() => { this.q = false; this.draw(); }); } }
  get type() { return /^(line|donut)$/.test(this.getAttribute('type')) ? this.getAttribute('type') : 'bar'; }
  attributeChangedCallback(n, _, v) { if (n === 'data') { try { this.data = JSON.parse(v || '[]'); } catch { this.data = []; } } else if (this.ready) this.draw(); }
  render() { return `<div class="wrap" part="chart"></div>`; }
  setup() {
    for (const k of ['data', 'series', 'labels', 'thresholds']) if (Object.hasOwn(this, k)) { const v = this[k]; delete this[k]; this[k] = v; }
    this.d ||= []; this.seen = false; this.draw();
    new IntersectionObserver((es) => { if (!this.seen && es.some((e) => e.isIntersecting)) { this.seen = true; this.grow(); } }, { threshold: 0.4 }).observe(this);
  }
  draw() {
    this.multi = !!this.sr?.length && this.type !== 'donut';
    if (this.multi) return this.drawMulti();
    const d = this.d, t = this.type, max = Math.max(1e-9, ...d.map((p) => p.value)), top = d.findIndex((p) => p.value === max);
    const label = esc(this.getAttribute('label') || 'Chart'), table = `<table class="sr"><caption>${label}</caption><tr><th>Label</th><th>Value</th></tr>${d.map((p) => `<tr><td>${esc(p.label)}</td><td>${p.value}</td></tr>`).join('')}</table>`;
    let svg = '';
    if (t === 'donut') {
      svg = `<svg viewBox="-60 -60 120 120" aria-hidden="true">${d.map((_, i) => `<path class="seg o" style="fill:${TONES[i % TONES.length]}"/>`).join('')}<circle r="26" fill="var(--sk-card)" class="o"/><text class="vl" y="5" style="font-size:15px">${fmt(d.reduce((a, p) => a + p.value, 0))}</text></svg>`
        + `<ul aria-hidden="true">${d.map((p, i) => `<li><i style="background:${TONES[i % TONES.length]}"></i>${esc(p.label)}<b>${fmt(p.value)}</b></li>`).join('')}</ul>`;
    } else {
      const n = Math.max(1, d.length), step = (X1 - X0) / n, x = (i) => X0 + step * (i + 0.5);
      const grid = `<line class="grid" x1="${X0}" x2="${X1}" y1="${Y0}" y2="${Y0}"/><line class="grid" x1="${X0}" x2="${X1}" y1="${(Y0 + Y1) / 2}" y2="${(Y0 + Y1) / 2}"/>`;
      const xl = d.map((p, i) => `<text class="xl" x="${x(i)}" y="${Y1 + 20}">${esc(p.label.slice(0, 8))}</text>`).join('');
      if (t === 'bar') { const bw = Math.min(46, step * 0.62);
        svg = d.map((p, i) => `<g class="bar${i === top ? ' top' : ''}" data-x="${x(i) - bw / 2}" data-w="${bw}" data-h="${(p.value / max) * (Y1 - Y0)}"><rect class="sh o" rx="4"/><rect class="li" rx="2"/><text class="vl">${fmt(p.value)}</text></g>`).join('');
      } else {
        svg = `<defs><pattern id="dots" width="7" height="7" patternUnits="userSpaceOnUse"><circle cx="3.5" cy="3.5" r="1.5" fill="var(--sk-soft)"/></pattern><clipPath id="cl"><rect class="clip" x="0" y="0" width="0" height="${H}"/></clipPath></defs>`
          + `<g clip-path="url(#cl)"><path class="area"/><path class="ln"/></g>` + d.map((p, i) => `<g class="dot${i === top ? ' top' : ''}" data-x="${x(i)}" data-y="${Y1 - (p.value / max) * (Y1 - Y0)}"><circle class="o" r="5.5"/><circle class="li" r="3.6" cx="-1" cy="-1.4"/><text class="vl" y="-12">${fmt(p.value)}</text></g>`).join('');
        this.pts = d.map((p, i) => [x(i), Y1 - (p.value / max) * (Y1 - Y0)]);
      }
      svg = `<svg viewBox="0 0 ${W} ${H}" aria-hidden="true">${grid}${svg}<line class="base" x1="${X0}" x2="${X1}" y1="${Y1}" y2="${Y1}"/>${xl}</svg>`;
    }
    this.$('.wrap').innerHTML = svg + table;
    this.items = [...this.$$('.bar, .dot, .seg')].map((el) => ({ el, s: new Spring(this.seen || fx.calm ? 1 : 0, 190, 12) })); this.sweep = new Spring(this.seen || fx.calm ? 1 : 0, 60, 13);
    this.paint(true); if (this.seen) this.grow();
  }
  xlab(v, span, full) {
    if (!this.hasAttribute('time')) return String(v ?? '').slice(0, full ? 40 : 10);
    const d = new Date(+v * 1000), hm = `${pad(d.getHours())}:${pad(d.getMinutes())}`, dm = `${pad(d.getDate())}/${pad(d.getMonth() + 1)}`;
    return full ? `${dm} ${hm}` : span <= 172800 ? hm : dm;
  }
  drawMulti() {
    // viewBox width follows the element's width, so axis text stays ~12px on a narrow card as on a wide one
    const MW = Math.round(clamp(this.clientWidth || 640, 300, 1000)), MR = MW - 10;
    if (!this.ro) { let w = MW; this.ro = new ResizeObserver(() => { const nw = this.clientWidth; if (this.multi && nw && Math.abs(nw - w) > 24) { w = nw; this.draw(); } }); this.ro.observe(this); }
    const S = this.sr, L = this.lb || [], n = Math.max(L.length, ...S.map((s) => s.values.length)), bar = this.type === 'bar';
    const stacked = bar && this.hasAttribute('stacked'), unit = this.getAttribute('unit') || '', th = this.th || [];
    const val = (s, i) => s.values[i] ?? null, tot = (i) => stacked ? S.reduce((a, s) => a + (val(s, i) || 0), 0) : Math.max(0, ...S.map((s) => val(s, i) || 0));
    const max = nice(Math.max(1e-9, ...Array.from({ length: n }, (_, i) => tot(i)), ...th.map((t) => +t.value || 0)));
    const y = (v) => MB - (v / max) * (MB - MT0), step = (MR - MA) / Math.max(1, n), x = (i) => MA + step * (i + 0.5);
    const yf = (v) => (unit === 'ms' && Math.abs(v) >= 1000 ? `${+(v / 1000).toFixed(2)}s` : fmt(v) + unit), span = this.hasAttribute('time') && n > 1 ? +L[n - 1] - +L[0] : 0;
    let g = '';
    for (let k = 0; k <= 4; k++) { const v = (max * k) / 4, yy = y(v).toFixed(1); g += `${k ? `<line class="grid" x1="${MA}" x2="${MR}" y1="${yy}" y2="${yy}"/>` : ''}<text class="yl" x="${MA - 6}" y="${+yy + 4}">${esc(yf(v))}</text>`; }
    const every = Math.max(1, Math.ceil(n / 7));
    for (let i = 0; i < n; i += every) g += `<text class="xl" x="${x(i).toFixed(1)}" y="${MB + 18}">${esc(this.xlab(L[i], span))}</text>`;
    let p = '';
    if (bar) {
      const bw = Math.max(1, step * (n > 60 ? 0.86 : 0.7)), sub = stacked ? bw : bw / S.length;
      for (let i = 0; i < n; i++) { let base = 0;
        S.forEach((s, j) => { const v = val(s, i) || 0; if (!v) return;
          const y1 = y(stacked ? base + v : v), y0 = stacked ? y(base) : MB, xx = x(i) - bw / 2 + (stacked ? 0 : j * sub);
          p += `<rect class="b" x="${xx.toFixed(1)}" y="${y1.toFixed(1)}" width="${Math.max(0.6, sub - (sub > 4 ? 1 : 0)).toFixed(1)}" height="${Math.max(0, y0 - y1).toFixed(1)}" rx="${sub > 8 ? 2 : 0}" style="fill:${s.tone}"/>`; base += v; });
      }
      if (sub < 5) p = `<g class="thin">${p}</g>`;
    } else S.forEach((s) => {
      let d = '', pen = false;
      for (let i = 0; i < n; i++) { const v = val(s, i); if (v == null) { pen = false; continue; } d += `${pen ? 'L' : 'M'}${x(i).toFixed(1)} ${y(v).toFixed(1)}`; pen = true; }
      p += `<path class="sl" d="${d}" style="stroke:${s.tone}"/>`;
      if (n <= 36) for (let i = 0; i < n; i++) { const v = val(s, i); if (v != null) p += `<circle class="sd" r="3.2" cx="${x(i).toFixed(1)}" cy="${y(v).toFixed(1)}" style="fill:${s.tone}"/>`; }
    });
    const rules = th.map((t) => { const yy = y(+t.value || 0).toFixed(1); return `<line class="th" x1="${MA}" x2="${MR}" y1="${yy}" y2="${yy}"/><text class="tl" x="${MR}" y="${+yy - 5}">${esc(t.label ?? yf(+t.value))}</text>`; }).join('');
    const last = (s) => { for (let i = s.values.length - 1; i >= 0; i--) if (s.values[i] != null) return s.values[i]; return null; };
    const lg = `<ul class="lg" aria-hidden="true">${S.map((s) => `<li><i style="background:${s.tone}"></i>${esc(s.name)}${!stacked && last(s) != null ? ` <b>${esc(yf(last(s)))}</b>` : ''}</li>`).join('')}</ul>`;
    const label = esc(this.getAttribute('label') || 'Chart');
    const table = `<table class="sr"><caption>${label}</caption><tr><th>Label</th>${S.map((s) => `<th>${esc(s.name)}</th>`).join('')}</tr>${Array.from({ length: n }, (_, i) => `<tr><td>${esc(this.xlab(L[i], span))}</td>${S.map((s) => `<td>${val(s, i) ?? ''}</td>`).join('')}</tr>`).join('')}</table>`;
    this.$('.wrap').innerHTML = `<div class="m">${lg}<svg viewBox="0 0 ${MW} ${MH}" aria-hidden="true">${g}<g class="plot">${p}</g>${rules}<line class="base" x1="${MA}" x2="${MR}" y1="${MB}" y2="${MB}"/><line class="cur" y1="${MT0}" y2="${MB}" visibility="hidden"/><rect class="hit" x="${MA}" y="0" width="${MR - MA}" height="${MB}"/></svg><div class="tip" hidden></div></div>${table}`;
    const svg = this.$('svg'), cur = this.$('.cur'), tip = this.$('.tip');
    const hover = (e) => {
      const b = svg.getBoundingClientRect(), i = Math.floor((((e.clientX - b.left) / b.width) * MW - MA) / step);
      if (i < 0 || i >= n) return leave();
      cur.setAttribute('x1', x(i)); cur.setAttribute('x2', x(i)); cur.setAttribute('visibility', 'visible');
      tip.hidden = false; tip.style.left = `${clamp((x(i) / MW) * 100, 12, 88)}%`;
      tip.innerHTML = `<div>${esc(this.xlab(L[i], span, true))}</div>${S.map((s) => `<div><i style="background:${s.tone}"></i>${esc(s.name)} <b>${val(s, i) == null ? '–' : esc(yf(val(s, i)))}</b></div>`).join('')}`;
    }, leave = () => { cur.setAttribute('visibility', 'hidden'); tip.hidden = true; };
    svg.addEventListener('pointermove', hover); svg.addEventListener('pointerleave', leave);
    this.items = [];
    const live = this.seen && this.hasAttribute('live');
    this.sweep = new Spring(this.seen && !live ? 0 : 1, 60, 13);
    if (!this.seen && !fx.calm) this.sweep.x = 0;
    this.paint(true); if (this.seen && !live) this.grow();
  }
  // play the grow-in again
  grow() {
    if (fx.calm) return; const top = this.$('.top'); this.items.forEach((it, i) => { it.s.x = 0; it.s.v = 0; later(i * 70, () => { it.s.to = 1; }); }); this.sweep.x = 0; this.sweep.to = 1;
    if (top) later(this.items.length * 70 + 260, () => { const b = top.getBoundingClientRect(); ticks(b.left + scrollX + b.width / 2, b.top + scrollY - 2, { dir: -Math.PI / 2, n: 3, r: 10, len: 12, fan: 0.5, life: 0.5 }); kira(b.right + scrollX + 4, b.top + scrollY - 8, { r: 9 }); });
    this.active = true; this.until = fx.now + this.items.length * 0.07 + 0.1;
  }
  paint(force) {
    const t = this.type; let moving = false;
    const sw = this.sweep.x; if (Math.abs(sw - this.sweep.to) > 0.0005 || Math.abs(this.sweep.v) > 0.001) moving = true;
    for (const it of this.items) if (Math.abs(it.s.x - it.s.to) > 0.0005 || Math.abs(it.s.v) > 0.001) moving = true;
    if (!moving && !force) return false;
    if (this.multi) { const k = Math.max(0, sw).toFixed(3); this.$('.plot')?.setAttribute('transform', `translate(0 ${MB}) scale(1 ${k}) translate(0 ${-MB})`); return moving; }
    if (t === 'bar') for (const { el, s } of this.items) {
      const k = Math.max(0, s.x), bx = +el.dataset.x, bw = +el.dataset.w, h = +el.dataset.h * k, sq = 1 + (1 - k) * 0.25, w = bw * clamp(sq, 0.85, 1.2), x = bx + (bw - w) / 2, [r1, r2, tx] = el.children;
      r1.setAttribute('x', x); r1.setAttribute('width', w); r1.setAttribute('y', Y1 - h); r1.setAttribute('height', Math.max(0, h));
      r2.setAttribute('x', x + 2); r2.setAttribute('width', Math.max(0, w - 8)); r2.setAttribute('y', Y1 - h + 2); r2.setAttribute('height', Math.max(0, h - 8));
      tx.setAttribute('x', bx + bw / 2); tx.setAttribute('y', Y1 - h - 7); tx.style.opacity = k > 0.6 ? 1 : 0;
    } else if (t === 'line') {
      const p = this.pts, path = p.map(([x, y], i) => `${i ? 'L' : 'M'}${x} ${y}`).join('');
      this.$('.ln').setAttribute('d', path); if (p.length) this.$('.area').setAttribute('d', `${path}L${p[p.length - 1][0]} ${Y1}L${p[0][0]} ${Y1}Z`);
      this.$('.clip').setAttribute('width', (X0 + (X1 - X0) * clamp(sw)).toFixed(1));
      for (const { el, s } of this.items) el.setAttribute('transform', `translate(${el.dataset.x} ${el.dataset.y}) scale(${Math.max(0, s.x).toFixed(3)})`);
    } else {
      const tot = this.d.reduce((a, p) => a + p.value, 0) || 1; let a0 = -Math.PI / 2;
      this.items.forEach(({ el }, i) => {
        const a = (this.d[i].value / tot) * TAU * clamp(sw), a1 = a0 + a, big = a > Math.PI ? 1 : 0, R = 52, r = 26, P = (an, rr) => `${(Math.cos(an) * rr).toFixed(2)} ${(Math.sin(an) * rr).toFixed(2)}`;
        el.setAttribute('d', a < 0.001 ? '' : a > TAU - 0.001 ? `M${P(0, R)}A${R} ${R} 0 1 1 ${P(Math.PI, R)}A${R} ${R} 0 1 1 ${P(0, R)}Z` : `M${P(a0, R)}A${R} ${R} 0 ${big} 1 ${P(a1, R)}L${P(a1, r)}A${r} ${r} 0 ${big} 0 ${P(a0, r)}Z`); a0 = a1;
      });
    }
    return true;
  }
  frame(dt) { if (!this.active || !this.items) return; this.sweep.step(dt); for (const it of this.items) it.s.step(dt); if (!this.paint() && fx.now > this.until) this.active = false; }
}
fx.define('sakuga-chart', SakugaChart);
})();
