import { test } from 'node:test';
import assert from 'node:assert/strict';
import { pieChart } from './pie.js';

const SLICES = [
  { label: 'A', value: 30 },
  { label: 'B', value: 10 },
];

test('empty / zero total → empty-state', () => {
  assert.match(pieChart([], { emptyText: 'None.' }), /None\./);
  assert.match(pieChart([{ label: 'x', value: 0 }]), /class="purechart-empty"/);
});

test('one path per slice, tooltip has value + percent', () => {
  const out = pieChart(SLICES);
  assert.equal((out.match(/class="purechart-slice"/g) || []).length, 2);
  assert.match(out, /data-tip="A: 30 \(75%\)"/);
  assert.match(out, /data-tip="B: 10 \(25%\)"/);
});

test('palette colors assigned by index, overridable by slice.color', () => {
  const out = pieChart([{ label: 'A', value: 1 }, { label: 'B', value: 1, color: '#abc' }]);
  assert.match(out, /fill:var\(--purechart-cat-1\)/);
  assert.match(out, /fill:#abc/);
});

test('single slice (100%) renders a full circle, not a degenerate arc', () => {
  const out = pieChart([{ label: 'only', value: 5 }]);
  assert.match(out, /<circle [^>]*r="49"/);
  assert.doesNotMatch(out, /<path/);
});

test('donut adds inner hole; center text when provided', () => {
  const out = pieChart(SLICES, { donut: 0.6, center: 'Σ 40' });
  // donut ring → path has 2 arcs (outer arc R=49, inner arc r2=29.4)
  assert.match(out, /A49 49 .* A29\.4 29\.4/);
  assert.match(out, /class="purechart-pie-center">Σ 40</);
});

test('legend lists labels with value · percent; can be disabled', () => {
  const out = pieChart(SLICES, { unit: 'req' });
  assert.match(out, /purechart-legend--col/);
  assert.match(out, /A <span class="purechart-legend-muted">30 req · 75%/);
  assert.doesNotMatch(pieChart(SLICES, { legend: false }), /purechart-legend/);
});

test('preserveAspectRatio keeps circle round (meet, not stretched)', () => {
  assert.match(pieChart(SLICES), /preserveAspectRatio="xMidYMid meet"/);
});
