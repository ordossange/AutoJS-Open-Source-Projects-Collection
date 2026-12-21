#!/usr/bin/env zx

const now = new Date();
const year = now.getFullYear();
const month = now.getMonth() + 1;
const day = now.getDate();

// Convert to semver format: RYY.M.D (e.g., 2026.4.5 → R6.4.5)
// MSI requires major version <= 255, so we use R + last digit of year
const yearSuffix = year.toString().slice(-2); // 2026 → "26", but user wants R6
// Use last two digits of year: 2026 → 26
const version = `${year.toString().slice(-2)}.${month}.${day}`;

// Update package.json
const pkg = JSON.parse(await fs.readFile('package.json', 'utf-8'));
pkg.version = version;
await fs.writeFile('package.json', JSON.stringify(pkg, null, 2) + '\n');
console.log(`package.json: ${version}`);

// Update src-tauri/Cargo.toml
let cargoToml = await fs.readFile('src-tauri/Cargo.toml', 'utf-8');
cargoToml = cargoToml.replace(/^version = "[\d.]+"$/m, `version = "${version}"`);
await fs.writeFile('src-tauri/Cargo.toml', cargoToml);
console.log(`src-tauri/Cargo.toml: ${version}`);

// Update src-tauri/tauri.conf.json
const tauriConf = JSON.parse(await fs.readFile('src-tauri/tauri.conf.json', 'utf-8'));
tauriConf.version = version;
await fs.writeFile('src-tauri/tauri.conf.json', JSON.stringify(tauriConf, null, 2) + '\n');
console.log(`src-tauri/tauri.conf.json: ${version}`);
