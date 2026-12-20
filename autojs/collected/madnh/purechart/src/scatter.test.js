import { test } from 'node:test';
import assert from 'node:assert/strict';
import { scatterChart } from './scatter.js';

test('empty → empty-state', () => {
  assert.match(scatterChart([], { emptyText: 'Nope.' }), /Nope\./);
  assert.match(scatterChart(null), /class="purechart-empty"/);
});

test('one point div per data point with data-tip', () => {
  const out = scatterChart([{ x: 0, y: 0 }, { x: 10, y: 10 }], { xMin: 0, xMax: 10, yMin: 0, yMax: 10 });
  assert.equal((out.match(/class="purechart-point"/g) || []).length, 2);
  assert.match(out, /data-tip="\(0, 0\)"/);
});

test('position maps x→left%, y→top% (inverted) within inset PAD=6', () => {
  const out = scatterChart([{ x: 0, y: 0 }, { x: 10, y: 10 }], { xMin: 0, xMax: 10, yMin: 0, yMax: 10 });
  assert.match(out, /left:6\.00%;top:94\.00%/);    // (0,0) → bottom-left (inset applied)
  assert.match(out, /left:94\.00%;top:6\.00%/);    // (10,10) → top-right (inset applied)
});

test('points carry data-cx/data-cy + chart has crosshair layer for guides', () => {
  const out = scatterChart([{ x: 10, y: 10 }], { xMin: 0, xMax: 10, yMin: 0, yMax: 10 });
  assert.match(out, /data-cx="94\.00%" data-cy="6\.00%"/);
  assert.match(out, /<div class="purechart-crosshair"[^>]*><div class="purechart-crosshair-v">/);
  assert.match(out, /class="purechart-crosshair-h"/);
});

test('point color inline; custom tip; numeric axes present', () => {
  const out = scatterChart([{ x: 5, y: 5, color: '#abc', tip: 'P' }], { xMin: 0, xMax: 10, yMin: 0, yMax: 10 });
  assert.match(out, /background:#abc;/);
  assert.match(out, /data-tip="P"/);
  assert.match(out, /purechart-axis-y-col/);
  assert.match(out, /purechart-axis-x-row/);
});

test('axis captions rendered when labels provided', () => {
  const out = scatterChart([{ x: 1, y: 1 }], { xLabel: 'kb', yLabel: 'ms' });
  assert.match(out, /purechart-axis-caption/);
  assert.match(out, /↔ kb/);
  assert.match(out, /↕ ms/);
});
