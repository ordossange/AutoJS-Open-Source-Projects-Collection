// Поиск кольцевых импортов в src/ и App.js (Metro предупреждает о них при запуске). Запуск: node tools/cycles.mjs
import { readFileSync, readdirSync, statSync, existsSync } from 'node:fs';
import path from 'node:path';

const root = path.resolve('.'), files = [];
const walk = d => { for (const f of readdirSync(d)) { const p = path.join(d, f); if (statSync(p).isDirectory()) walk(p); else if (p.endsWith('.js')) files.push(p) } };
walk(path.join(root, 'src')); files.push(path.join(root, 'App.js'));
const deps = {};
for (const f of files) {
  deps[f] = [...readFileSync(f, 'utf8').matchAll(/from '(\.[^']+)'/g)].map(m => {
    const p = path.resolve(path.dirname(f), m[1]);
    return existsSync(p + '.js') ? p + '.js' : existsSync(path.join(p, 'index.js')) ? path.join(p, 'index.js') : p;
  }).filter(p => deps[p] !== undefined || files.includes(p));
}
const found = new Set(), state = {};
const dfs = (f, stack) => {
  state[f] = 1; stack.push(f);
  for (const d of deps[f] || []) {
    if (state[d] === 1) { const c = stack.slice(stack.indexOf(d)).concat(d).map(x => path.relative(root, x)).join(' -> '); found.add(c) }
    else if (!state[d]) dfs(d, stack);
  }
  stack.pop(); state[f] = 2;
};
for (const f of files) if (!state[f]) dfs(f, []);
console.log(found.size ? [...found].join('\n') : 'колец нет');
