// Переводы приложения берутся из сайта (js/lang/*.js) — второй копии текстов нет.
// Скрипт выполняет файлы языков и складывает результат в src/i18n.json. Запуск: npm run i18n
import { readFileSync, writeFileSync, readdirSync } from 'node:fs';
import { fileURLToPath } from 'node:url';
import path from 'node:path';
import vm from 'node:vm';

const here = path.dirname(fileURLToPath(import.meta.url));
const langDir = path.resolve(here, '../../js/lang');
const ctx = vm.createContext({ I18N: {} });
for (const f of readdirSync(langDir).filter(f => f.endsWith('.js')).sort())
  vm.runInContext(readFileSync(path.join(langDir, f), 'utf8'), ctx, { filename: f });
const out = path.resolve(here, '../src/i18n.json');
writeFileSync(out, JSON.stringify(ctx.I18N));
console.log('i18n:', Object.keys(ctx.I18N).map(l => `${l} ${Object.keys(ctx.I18N[l]).length}`).join(', '));
