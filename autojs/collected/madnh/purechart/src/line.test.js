import { test } from 'node:test';
import assert from 'node:assert/strict';
import { lineChart } from './line.js';

const SERIES = [
  { key: 'ok', label: 'ok', className: 'purechart-series--ok' },
  { key: 'error', label: 'error', className: 'purechart-series--error' },
];

test('empty → empty-state', () => {
  assert.match(lineChart([], SERIES, { emptyText: 'Nope.' }), /Nope\./);
  assert.match(lineChart(null, SERIES), /class="purechart-empty"/);
});

test('one polyline per series with className', () => {
  const out = lineChart([{ t: 0, ok: 1, error: 2 }, { t: 3600, ok: 3, error: 0 }], SERIES, { axis: false });
  assert.equal((out.match(/<polyline/g) || []).length, 2);
  assert.match(out, /class="purechart-line purechart-series--ok"/);
  assert.match(out, /class="purechart-line purechart-series--error"/);
});

test('points scale into padded band: max → y=PLOT_TOP(3), zero → y=40', () => {
  // max across series = 4 → value 4 → y=3 (headroom); value 0 → y=40.
  const out = lineChart([{ t: 0, ok: 4 }, { t: 3600, ok: 0 }], SERIES, { axis: false });
  assert.match(out, /points="0\.00,3\.00 100\.00,40\.00"/);
});

test('hover bands carry data-col + data-tip, plus vertical crosshair', () => {
  const out = lineChart([{ t: 0, ok: 1 }, { t: 3600, ok: 2 }], SERIES, { axis: true });
  assert.equal((out.match(/class="purechart-xband"/g) || []).length, 2);
  assert.match(out, /class="purechart-xband" data-col="0" data-tip="[^"]*1 ok/);
  assert.match(out, /class="purechart-vguide"/);
  assert.match(out, /class="purechart-xband-hit"/);
  assert.match(out, /data-axis-x="1"/); // time axis revealed with the same index
});

test('each band has a horizontal guide per series (value level)', () => {
  const out = lineChart([{ t: 0, ok: 4, error: 0 }], SERIES, { axis: false });
  // 1 bucket × 2 series → 2 horizontal guide lines
  assert.equal((out.match(/class="purechart-hguide/g) || []).length, 2);
  assert.match(out, /class="purechart-hguide purechart-series--ok" x1="0" y1="3.00"/);   // ok=4=max → y=3 (headroom)
  assert.match(out, /class="purechart-hguide purechart-series--error" x1="0" y1="40.00"/); // error=0 → y=40
});

test('area option adds filled polygons', () => {
  const out = lineChart([{ t: 0, ok: 1 }, { t: 3600, ok: 2 }], SERIES, { axis: false, area: true });
  assert.match(out, /class="purechart-area purechart-series--ok"/);
});

test('single bucket centers the point', () => {
  const out = lineChart([{ t: 0, ok: 1 }], SERIES, { axis: false });
  assert.match(out, /points="50\.00,/);
});
