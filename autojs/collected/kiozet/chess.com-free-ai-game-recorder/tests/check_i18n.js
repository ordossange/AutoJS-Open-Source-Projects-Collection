const fs = require('fs'), path = require('path');
const root = path.join(__dirname, '..', 'extension');
const load = (l) => JSON.parse(fs.readFileSync(`${root}/_locales/${l}/messages.json`, 'utf8'));
const en = load('en'), ru = load('ru');
let fail = false;
const ke = new Set(Object.keys(en)), kr = new Set(Object.keys(ru));
for (const k of ke) if (!kr.has(k)) { console.log('missing in ru:', k); fail = true; }
for (const k of kr) if (!ke.has(k)) { console.log('missing in en:', k); fail = true; }
for (const l of [en, ru]) for (const [k, v] of Object.entries(l)) if (!v.message) { console.log('empty message', k); fail = true; }
// placeholder parity
for (const k of ke) if (kr.has(k)) {
  const ph = (m) => (m.match(/\$\d/g) || []).sort().join(',');
  if (ph(en[k].message) !== ph(ru[k].message)) { console.log('placeholder mismatch:', k); fail = true; }
}
const files = [];
(function walk(d) {
  for (const f of fs.readdirSync(d, { withFileTypes: true })) {
    if (f.name === 'node_modules' || f.name === '_locales' || f.name === 'icons') continue;
    const p = path.join(d, f.name);
    if (f.isDirectory()) walk(p); else if (/\.(js|html)$/.test(f.name)) files.push(p);
  }
})(root);
const used = new Set();
for (const f of files) {
  const src = fs.readFileSync(f, 'utf8');
  for (const m of src.matchAll(/\b(?:t|tr)\(\s*'([A-Za-z0-9_]+)'/g)) used.add(m[1]);
  for (const m of src.matchAll(/data-i18n(?:-placeholder|-title)?="([A-Za-z0-9_]+)"/g)) used.add(m[1]);
  // keys via lookup maps in games.js
  if (f.endsWith('replay.js') || f.endsWith('train.js')) for (const m of src.matchAll(/'((?:cls|phase|rpSrc|trPc)[A-Za-z0-9_]+)'/g)) used.add(m[1]);
  if (/'theme_'/.test(src)) for (const th of require('../extension/lib/analysis.js').THEMES) used.add('theme_' + th);
  if (f.endsWith('games.js')) for (const m of src.matchAll(/'((?:reason|tc|outcome|batchSt)[A-Za-z0-9_]+)'/g)) used.add(m[1]);
}
for (const m of fs.readFileSync(`${root}/manifest.json`, 'utf8').matchAll(/__MSG_(\w+)__/g)) used.add(m[1]);
for (const k of used) for (const [n, l] of [['en', en], ['ru', ru]]) if (!l[k]) { console.log(`key "${k}" used but missing in ${n}`); fail = true; }
const unused = [...ke].filter((k) => !used.has(k));
console.log('keys:', ke.size, 'used:', used.size, 'unused:', unused.length ? unused.join(', ') : 'none');
console.log(fail ? 'I18N CHECK FAILED' : 'i18n check OK');
process.exit(fail ? 1 : 0);
