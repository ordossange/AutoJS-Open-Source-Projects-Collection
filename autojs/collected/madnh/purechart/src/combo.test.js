import { test } from 'node:test';
import assert from 'node:assert/strict';
import { comboChart } from './combo.js';

const BARS = [
  { key: 'ok', label: 'ok', className: 'purechart-series--ok' },
  { key: 'error', label: 'error', className: 'purechart-series--error' },
];
const LINES = [{ key: 'rate', label: 'rate', color: 'var(--amber)' }];

test('empty / no series → empty-state', () => {
  assert.match(comboChart([], { bars: BARS }), /class="purechart-empty"/);
  assert.match(comboChart([{ t: 0 }], {}), /class="purechart-empty"/);
});

test('renders both bars (rects) and lines (polyline) in one chart', () => {
  const data = [{ t: 0, ok: 3, error: 1, rate: 75 }, { t: 3600, ok: 4, error: 0, rate: 100 }];
  const out = comboChart(data, { bars: BARS, lines: LINES, axis: false });
  assert.ok((out.match(/<rect class="purechart-series/g) || []).length >= 2);
  assert.equal((out.match(/<polyline/g) || []).length, 1);
  assert.match(out, /class="purechart purechart--combo"/);
});

test('tooltip lists bar AND line series together', () => {
  const out = comboChart([{ t: 0, ok: 3, error: 1, rate: 75 }], { bars: BARS, lines: LINES, axis: false });
  assert.match(out, /data-tip="[^"]*3 ok, 1 error, 75 rate"/);
});

test('dualAxis adds a right-side value axis on line scale', () => {
  const data = [{ t: 0, ok: 3, error: 1, rate: 75 }];
  const dual = comboChart(data, { bars: BARS, lines: LINES, dualAxis: true, rightMax: 100, axis: false });
  assert.match(dual, /purechart-axis-y--right/);
  // right axis shows line max (100)
  assert.match(dual, /purechart-axis-y--right[^>]*>100</);
  const single = comboChart(data, { bars: BARS, lines: LINES, axis: false });
  assert.doesNotMatch(single, /purechart-axis-y--right/);
});

test('line shares bar scale when not dualAxis', () => {
  // barMax from totals = 4; line value 4 → y=PLOT_TOP(3) within the padded area, sharing the left scale
  const out = comboChart([{ t: 0, ok: 4, error: 0, rate: 4 }], { bars: BARS, lines: LINES, axis: false });
  assert.match(out, /<polyline[^>]*points="[^"]*,3\.00"/);
});

test('hover band has crosshair + per-line horizontal guide + data-col', () => {
  const out = comboChart([{ t: 0, ok: 1, rate: 50 }, { t: 3600, ok: 2, rate: 80 }],
    { bars: BARS, lines: LINES, dualAxis: true, rightMax: 100, axis: true });
  assert.match(out, /class="purechart-vguide"/);
  assert.match(out, /class="purechart-hguide"/);
  assert.match(out, /class="purechart-xband" data-col="0"/);
  assert.match(out, /data-axis-x="1"/);
});
