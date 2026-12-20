import { test } from 'node:test';
import assert from 'node:assert/strict';
import { barChart } from './bar.js';
import { deliveryBarChart } from './presets.js';

const SERIES = [
  { key: 'ok', label: 'ok', className: 'purechart-series--ok' },
  { key: 'error', label: 'error', className: 'purechart-series--error' },
];

test('empty buckets → empty-state text', () => {
  assert.match(barChart([], SERIES, { emptyText: 'Nothing here.' }), /Nothing here\./);
  assert.match(barChart(null, SERIES), /class="purechart-empty"/);
});

test('stacked: segment heights scale to plot area HD=37 (headroom PLOT_TOP=3)', () => {
  // tallest column total = 10 → segment value 10 fills the full HD=37.
  const buckets = [{ t: 0, ok: 10, error: 0 }, { t: 3600, ok: 5, error: 5 }];
  const out = barChart(buckets, SERIES, { axis: false });
  assert.match(out, /height="37\.00"/);   // 10/10 * 37
  assert.match(out, /height="18\.50"/);   // 5/10 * 37
});

test('stacked: series order = bottom-up (first series at bottom)', () => {
  const out = barChart([{ t: 0, ok: 5, error: 5 }], SERIES, { axis: false });
  // HD=37: each segment is 18.5 tall; ok (first) at the bottom → y=40-18.5=21.5; error stacked on top → y=3.
  assert.match(out, /purechart-series--ok"[^>]* x="0.00" y="21.50"/);
  assert.match(out, /purechart-series--error"[^>]* x="0.00" y="3.00"/);
});

test('series className applied; color override inline; zero segment skipped', () => {
  const out = barChart([{ t: 0, ok: 4, error: 0 }],
    [{ key: 'ok', className: 'purechart-series--ok', color: '#fff' }, { key: 'error' }],
    { axis: false });
  assert.match(out, /class="purechart-series purechart-series--ok"/);
  assert.match(out, /style="fill:#fff"/);
  // error=0 → no rect for error (only 1 rect total)
  assert.equal((out.match(/<rect/g) || []).length, 1);
});

test('tooltip (data-tip) lists per-series values + total for stacked', () => {
  const out = barChart([{ t: 0, ok: 3, error: 1 }], SERIES, { axis: false });
  assert.match(out, /data-tip="[^"]*3 ok, 1 error · total 4"/);
  assert.doesNotMatch(out, /<title>/); // no native <title> (it's delayed)
});

test('grouped tooltip omits total (stacking sum not meaningful)', () => {
  const out = barChart([{ t: 0, ok: 3, error: 1 }], SERIES, { axis: false, grouped: true });
  assert.doesNotMatch(out, /total/);
});

test('grouped places segments side by side', () => {
  const out = barChart([{ t: 0, ok: 10, error: 10 }], SERIES, { axis: false, grouped: true });
  // 2 series, bw = full width (1 column) = 100 → each sub = 50, second cell at x=50
  assert.match(out, /x="50.00"/);
});

test('axis renders only when enabled and bucket has .t', () => {
  const withAxis = barChart([{ t: 0, ok: 1 }, { t: 3600, ok: 1 }], SERIES, { axis: true });
  assert.match(withAxis, /purechart-axis-x-row/);
  const noAxis = barChart([{ t: 0, ok: 1 }], SERIES, { axis: false });
  assert.doesNotMatch(noAxis, /purechart-axis-x-row/);
});

test('column carries data-col for cross-axis link', () => {
  const out = barChart([{ t: 0, ok: 1 }, { t: 3600, ok: 2 }], SERIES, { axis: true });
  assert.match(out, /class="purechart-col" data-col="0"/);
  assert.match(out, /class="purechart-col" data-col="1"/);
  // the time axis has ticks carrying data-axis-x with the same index
  assert.match(out, /data-axis-x="0"/);
});

test('column carries data-guide (value level) and guide overlay is present', () => {
  // max=10. guide-top within the padded area: total 10 → (40-37)/40=7.5%; total 5 → (40-18.5)/40=53.75%.
  const out = barChart([{ t: 0, ok: 5, error: 5 }, { t: 3600, ok: 5, error: 0 }], SERIES, { axis: false });
  assert.match(out, /data-guide-top="7.50" data-guide-value="10"/);
  assert.match(out, /data-guide-top="53.75" data-guide-value="5"/);
  // guide bar: value comes BEFORE the line (number has no leading dash)
  assert.match(out, /<div class="purechart-guide"><span class="purechart-guide-value"><\/span><span class="purechart-guide-line">/);
});

test('guide overlay can be disabled with guide:false', () => {
  const out = barChart([{ t: 0, ok: 1 }], SERIES, { axis: false, guide: false });
  assert.doesNotMatch(out, /purechart-guide/);
});

test('segments carry data-series; emphasis on by default, off with emphasis:false', () => {
  const on = barChart([{ t: 0, ok: 3, error: 1 }], SERIES, { axis: false });
  assert.match(on, /class="purechart-series purechart-series--ok" data-series="ok"/);
  assert.match(on, /data-series="error"/);
  assert.doesNotMatch(on, /purechart--emphasis-off/);
  const off = barChart([{ t: 0, ok: 3, error: 1 }], SERIES, { axis: false, emphasis: false });
  assert.match(off, /class="purechart purechart--bar purechart--emphasis-off"/);
});

test('valueLabel=true shows column totals above bars', () => {
  const out = barChart([{ t: 0, ok: 3, error: 1 }], SERIES, { axis: false, valueLabel: true });
  assert.match(out, /purechart-value-labels/);
  assert.match(out, /purechart-value-label[^>]*>4</); // total 3+1
});

test('valueLabel function lets caller supply custom content', () => {
  const out = barChart([{ t: 0, ok: 3, error: 1 }], SERIES, {
    axis: false, valueLabel: (b, ctx) => `${b.ok}/${b.error} (${ctx.total})`,
  });
  assert.match(out, /purechart-value-label[^>]*>3\/1 \(4\)</);
});

test('no valueLabels layer when option omitted', () => {
  const out = barChart([{ t: 0, ok: 1 }], SERIES, { axis: false });
  assert.doesNotMatch(out, /purechart-value-labels/);
});

test('deliveryBarChart preset keeps (series, stepSecs) signature', () => {
  const out = deliveryBarChart([{ t: 0, ok: 2, error: 1 }], 3600);
  assert.match(out, /purechart-series--ok/);
  assert.match(out, /purechart-series--error/);
  assert.match(out, /aria-label="Deliveries over time"/);
  assert.match(deliveryBarChart([]), /No deliveries in this window\./);
});
