import { test } from 'node:test';
import assert from 'node:assert/strict';
import { sparkline } from './sparkline.js';

test('empty → empty <svg> (no crash)', () => {
  const out = sparkline([]);
  assert.match(out, /<svg class="purechart-spark"/);
  assert.doesNotMatch(out, /<polyline/);
});

test('polyline has one point per value; last dot by default', () => {
  const out = sparkline([0, 5, 10]);
  assert.match(out, /<polyline class="purechart-spark-line"/);
  const pts = out.match(/points="([^"]+)"/);
  assert.ok(pts && pts[1].trim().split(/\s+/).length === 3);
  assert.match(out, /<circle class="purechart-spark-dot"/);
});

test('values scale: min→bottom, max→top (within pad)', () => {
  const out = sparkline([0, 10], { min: 0, max: 10 });
  // first point x=0 y=bottom(28); second x=100 y=top(2)
  assert.match(out, /points="0\.00,28\.00 100\.00,2\.00"/);
});

test('area option adds polygon; dot:false removes dot', () => {
  assert.match(sparkline([1, 2, 3], { area: true }), /purechart-spark-area/);
  assert.doesNotMatch(sparkline([1, 2, 3], { dot: false }), /purechart-spark-dot/);
});

test('uses preserveAspectRatio none + non-scaling stroke', () => {
  const out = sparkline([1, 2]);
  assert.match(out, /preserveAspectRatio="none"/);
  assert.match(out, /vector-effect="non-scaling-stroke"/);
});
