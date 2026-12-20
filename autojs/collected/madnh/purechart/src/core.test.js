import { test } from 'node:test';
import assert from 'node:assert/strict';
import {
  esc, normalize, clamp01, niceMax, tickLabel, timeAxis, categoryAxisX, svgFrame, gridLines,
} from './core.js';

test('esc escapes HTML-significant chars', () => {
  assert.equal(esc(`<a href="x">&'`), '&lt;a href=&quot;x&quot;&gt;&amp;&#39;');
  assert.equal(esc(null), '');
  assert.equal(esc(0), '0');
});

test('clamp01 bounds to [0,1]', () => {
  assert.equal(clamp01(-1), 0);
  assert.equal(clamp01(2), 1);
  assert.equal(clamp01(0.5), 0.5);
});

test('normalize maps value into [0,1] and guards zero range', () => {
  assert.equal(normalize(5, 0, 10), 0.5);
  assert.equal(normalize(0, 0, 10), 0);
  assert.equal(normalize(10, 0, 10), 1);
  assert.equal(normalize(99, 0, 10), 1); // clamped
  assert.equal(normalize(5, 7, 7), 0);   // max<=min → 0, no NaN
});

test('niceMax never below 1', () => {
  assert.equal(niceMax([0, 0, 0]), 1);
  assert.equal(niceMax([3, 7, 2]), 7);
});

test('tickLabel: hourly vs daily formatting', () => {
  const epoch = Math.floor(new Date(2026, 5, 4, 9, 5).getTime() / 1000); // local 6/4 09:05
  assert.equal(tickLabel(epoch, 3600), '6/4 09:05'); // < 1 day
  assert.equal(tickLabel(epoch, 86400), '6/4');      // >= 1 day
});

test('timeAxis emits one tick per bucket, ~5 major, rest minor, with data-axis-x', () => {
  const buckets = Array.from({ length: 24 }, (_, i) => ({ t: 1000 + i * 3600 }));
  const html = timeAxis(buckets, 3600);
  assert.equal((html.match(/purechart-tick/g) || []).length, 24);          // 1 tick/bucket
  assert.equal((html.match(/is-major/g) || []).length, 5);             // ~5 major
  assert.ok((html.match(/is-minor/g) || []).length === 19);            // the rest are minor
  assert.match(html, /data-axis-x="0"/);
  assert.match(html, /data-axis-x="23"/);
  // single bucket → centered, major
  assert.match(timeAxis([{ t: 1000 }], 3600), /left:50\.0%/);
  assert.equal(timeAxis([], 3600), '');
});

test('categoryAxisX major/minor by every, with data-axis-x index', () => {
  const labels = Array.from({ length: 24 }, (_, h) => String(h));
  const html = categoryAxisX(labels, { every: 6 });
  assert.equal((html.match(/purechart-tick/g) || []).length, 24);
  // every 6 → indices 0,6,12,18 major = 4
  assert.equal((html.match(/is-major/g) || []).length, 4);
  assert.match(html, /data-axis-x="6"[^>]*>6</);
});

test('svgFrame uses role+aria-label (no <title>, which would be a slow native tooltip)', () => {
  const out = svgFrame('<rect/>', { w: 100, h: 40, height: 120, label: 'My <chart>' });
  assert.match(out, /role="img"/);
  assert.match(out, /aria-label="My &lt;chart&gt;"/); // label escaped
  assert.match(out, /viewBox="0 0 100 40"/);
  assert.doesNotMatch(out, /<title>/);
});

test('gridLines: 3 lines (bottom/mid/top) with non-scaling stroke', () => {
  const g = gridLines(100, 40);          // top=0 → ys = 0,20,40
  assert.equal((g.match(/<line/g) || []).length, 3);
  assert.match(g, /vector-effect="non-scaling-stroke"/);
  assert.match(g, /y1="20.00"/);         // (0+40)/2
  // with top padding → the top grid line drops down to PLOT_TOP
  assert.match(gridLines(100, 40, 3), /y1="3.00"/);
});
