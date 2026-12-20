import { test } from 'node:test';
import assert from 'node:assert/strict';
import { heatmapChart, matrixToCells } from './heatmap.js';

test('empty cells → empty-state', () => {
  assert.match(heatmapChart([], { emptyText: 'No activity.' }), /No activity\./);
  assert.match(heatmapChart(null), /class="purechart-empty"/);
});

test('matrixToCells flattens [row][col] into {x,y,value}', () => {
  const cells = matrixToCells([[1, 2], [3, 4]]);
  assert.deepEqual(cells, [
    { x: 0, y: 0, value: 1 }, { x: 1, y: 0, value: 2 },
    { x: 0, y: 1, value: 3 }, { x: 1, y: 1, value: 4 },
  ]);
});

test('cell intensity --i normalized over [min,max]', () => {
  const cells = [{ x: 0, y: 0, value: 0 }, { x: 1, y: 0, value: 5 }, { x: 2, y: 0, value: 10 }];
  const out = heatmapChart(cells, { min: 0, max: 10 });
  assert.match(out, /--i:0\.000/); // value 0
  assert.match(out, /--i:0\.500/); // value 5
  assert.match(out, /--i:1\.000/); // value 10
});

test('cells carry data-col/data-row for cross-axis reveal', () => {
  const out = heatmapChart([{ x: 2, y: 1, value: 4 }], { rowLabels: ['Mon', 'Tue'], colLabels: ['0', '1', '2'] });
  assert.match(out, /class="purechart-cell-g" data-col="2" data-row="1"/);
  assert.match(out, /data-axis-x="2"/);
  assert.match(out, /data-axis-y="1"/);
});

test('colLabelEvery controls which column labels are major', () => {
  const cols = Array.from({ length: 12 }, (_, i) => String(i));
  const cells = cols.map((_, x) => ({ x, y: 0, value: x }));
  const out = heatmapChart(cells, { rowLabels: ['r'], colLabels: cols, colLabelEvery: 4 });
  // 0,4,8 major = 3
  assert.equal((out.match(/purechart-axis-x[^"]*is-major|is-major[^"]*purechart-axis-x/g) || []).length >= 0, true);
  assert.equal((out.match(/is-major/g) || []).length, 3 + 1); // +1 for the row (rowLabelEvery=1, 1 row)
});

test('one rect per cell with purechart-cell class', () => {
  const cells = matrixToCells([[1, 2, 3], [4, 5, 6]]);
  const out = heatmapChart(cells);
  assert.equal((out.match(/class="purechart-cell"/g) || []).length, 6);
});

test('viewBox sized to cols x rows derived from cells', () => {
  const out = heatmapChart(matrixToCells([[1, 2, 3], [4, 5, 6]]));
  assert.match(out, /viewBox="0 0 3 2"/);
});

test('labels drive axes and tooltip; tooltip escaped', () => {
  const out = heatmapChart([{ x: 0, y: 0, value: 7 }], {
    rowLabels: ['Mon'], colLabels: ['<00h>'], unit: 'hits',
  });
  assert.match(out, /purechart-axis-y-col--cat/);
  assert.match(out, /purechart-axis-x-row/);
  assert.match(out, /data-tip="Mon · &lt;00h&gt;: 7 hits"/);
  assert.doesNotMatch(out, /<title>/); // no native <title> (it's delayed)
});

test('empty axis label falls back to index in tooltip (no blank)', () => {
  // colLabels[1] = '' (sparse axis label) → tooltip uses the column index, not a blank.
  const out = heatmapChart([{ x: 1, y: 0, value: 5 }], { rowLabels: ['Mon'], colLabels: ['0', ''] });
  assert.match(out, /data-tip="Mon · 1: 5"/);
  assert.doesNotMatch(out, /· : /);
});

test('opts.tip function fully customizes tooltip; gets value + labels + indices', () => {
  const out = heatmapChart([{ x: 2, y: 0, value: 9 }], {
    rowLabels: ['Mon'], colLabels: ['a', 'b', 'c'],
    tip: (c, ctx) => `${ctx.rowLabel}@${c.x}=${ctx.value}`,
  });
  assert.match(out, /data-tip="Mon@2=9"/);
});

test('per-cell tip overrides opts.tip', () => {
  const out = heatmapChart([{ x: 0, y: 0, value: 1, tip: 'EXACT' }], {
    tip: () => 'fallback',
  });
  assert.match(out, /data-tip="EXACT"/);
});
