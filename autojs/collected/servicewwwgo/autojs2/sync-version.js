import { readFileSync, writeFileSync, existsSync } from 'node:fs';
import { resolve, dirname } from 'node:path';
import { fileURLToPath } from 'node:url';

const __dirname = dirname(fileURLToPath(import.meta.url));
const packageJson = JSON.parse(readFileSync(resolve(__dirname, 'package.json'), 'utf-8'));
const version = packageJson.version;

const envPath = resolve(__dirname, '.env');
let envContent = existsSync(envPath) ? readFileSync(envPath, 'utf-8') : '';

if (envContent.match(/^VITE_APP_VERSION=.*/m)) {
    envContent = envContent.replace(/^VITE_APP_VERSION=.*/m, `VITE_APP_VERSION=${version}`);
} else {
    envContent += `\nVITE_APP_VERSION=${version}`;
}

writeFileSync(envPath, envContent.trim() + '\n', 'utf-8');
console.log(`[sync-version] Synced version ${version} to .env`);
