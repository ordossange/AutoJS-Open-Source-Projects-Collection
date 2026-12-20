import { test } from 'node:test';
import assert from 'node:assert/strict';
import { hbarChart } from './hbar.js';

test('empty → empty-state', () => {
  assert.match(hbarChart([], { emptyText: 'Nope.' }), /Nope\./);
  assert.match(hbarChart(null), /class="purechart-empty"/);
});

test('one row per item; fill width scales to max', () => {
  const out = hbarChart([{ label: 'a', value: 10 }, { label: 'b', value: 5 }], { max: 10 });
  assert.equal((out.match(/purechart-hbar-row/g) || []).length, 2);
  assert.match(out, /purechart-hbar-fill[^>]*width:100\.00%/); // 10/10
  assert.match(out, /purechart-hbar-fill[^>]*width:50\.00%/);  // 5/10
});

test('value text + unit; tooltip + label escaped', () => {
  const out = hbarChart([{ label: '<x>', value: 7 }], { unit: 'err' });
  assert.match(out, /purechart-hbar-value">7 err</);
  assert.match(out, /data-tip="&lt;x&gt;: 7 err"/);
});

test('valueFmt overrides number formatting', () => {
  const out = hbarChart([{ label: 'a', value: 1500 }], { valueFmt: () => '1.5k' });
  assert.match(out, /purechart-hbar-value">1\.5k</);
});

test('palette color inline unless className/color given', () => {
  const out = hbarChart([{ label: 'a', value: 1 }, { label: 'b', value: 1, color: '#abc' }], { max: 1 });
  assert.match(out, /background:var\(--purechart-cat-1\)/);
  assert.match(out, /background:#abc/);
});
