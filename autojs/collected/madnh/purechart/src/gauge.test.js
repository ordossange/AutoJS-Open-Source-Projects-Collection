import { test } from 'node:test';
import assert from 'node:assert/strict';
import { gaugeChart } from './gauge.js';

test('null/NaN → empty-state', () => {
  assert.match(gaugeChart(null, { emptyText: 'No data.' }), /No data\./);
  assert.match(gaugeChart(NaN), /class="purechart-empty"/);
});

test('renders track + progress arcs and center text', () => {
  const out = gaugeChart(50, { max: 100, unit: '%' });
  assert.match(out, /purechart-gauge-track/);
  assert.match(out, /purechart-gauge-fill/);
  assert.match(out, /purechart-gauge-center[^>]*>50 %</);
});

test('value 0 → no progress arc', () => {
  const out = gaugeChart(0, { max: 100 });
  assert.doesNotMatch(out, /purechart-gauge-fill/);
});

test('thresholds pick color by value (<= upTo)', () => {
  const th = [{ upTo: 95, color: 'var(--danger)' }, { upTo: 100, color: 'var(--accent)' }];
  assert.match(gaugeChart(58, { thresholds: th }), /stroke="var\(--danger\)"/);
  assert.match(gaugeChart(99, { thresholds: th }), /stroke="var\(--accent\)"/);
});

test('custom center text overrides default', () => {
  assert.match(gaugeChart(58, { center: '58 / 100' }), /purechart-gauge-center[^>]*>58 \/ 100</);
});

test('keeps round via preserveAspectRatio meet', () => {
  assert.match(gaugeChart(10), /preserveAspectRatio="xMidYMid meet"/);
});
