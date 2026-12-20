// The Government Digital Presence Framework table (docs/framework.mjs), shown on docs/pages/framework.html.
import assert from 'node:assert/strict';
import { readFileSync } from 'node:fs';
import { test } from 'node:test';
import { FRAMEWORK, PARTS, frameworkTables } from '../../docs/framework.mjs';

const esc = (s) => String(s).replace(/&/g, '&amp;').replace(/</g, '&lt;').replace(/>/g, '&gt;').replace(/"/g, '&quot;');

test('every row has a clause like B3.8, says what is required, what GGDS gives and what the institution does', () => {
  assert.ok(FRAMEWORK.length > 0);
  for (const r of FRAMEWORK) {
    assert.match(r.clause, /^[A-H]\d+(\.\d+)*$/, r.clause);
    for (const k of ['requires', 'ggds', 'institution']) assert.ok(r[k]?.trim(), `${r.clause}: ${k}`);
  }
});

test('no clause is listed twice, and every clause belongs to a Part', () => {
  const clauses = FRAMEWORK.map((r) => r.clause);
  assert.deepEqual(clauses.filter((c, i) => clauses.indexOf(c) !== i), []);
  assert.deepEqual(PARTS.map((p) => p.part), [...'ABCDEFGH']);
});

test('the tables have captions and header cells with scope, and the page has the placeholder', () => {
  const html = frameworkTables(esc);
  const tables = html.match(/<table/g).length;
  assert.equal(tables, new Set(FRAMEWORK.map((r) => r.clause[0])).size);
  assert.equal(html.match(/<caption/g).length, tables);
  assert.equal(html.match(/<th scope="row">/g).length, FRAMEWORK.length);
  assert.equal(html.match(/class="ggds-table-wrap" role="region" aria-labelledby="[^"]+" tabindex="0"/g).length, tables);
  assert.match(readFileSync(new URL('../../docs/pages/framework.html', import.meta.url), 'utf8'), /\{\{FRAMEWORK_TABLE\}\}/);
});
