/**
 * Launches Electron cleanly across local node_modules or cached local Electron installation,
 * unsetting ELECTRON_RUN_AS_NODE so Electron always starts as a GUI app.
 */
import fs from 'node:fs';
import os from 'node:os';
import path from 'node:path';
import { spawn } from 'node:child_process';
import { fileURLToPath } from 'node:url';

const __dirname = path.dirname(fileURLToPath(import.meta.url));
const ROOT = path.resolve(__dirname, '..');

function resolveElectronBinary() {
  const home = os.homedir();
  const candidates = [
    process.env.ELECTRON_BIN,
    path.join(ROOT, 'node_modules', '.bin', 'electron'),
    path.join(ROOT, 'node_modules', 'electron', 'dist', 'Electron.app', 'Contents', 'MacOS', 'Electron'),
    path.join(home, '开发项目', 'yys-launcher', 'node_modules', '.bin', 'electron'),
    path.join(home, '开发项目', 'yys-launcher', 'node_modules', 'electron', 'dist', 'Electron.app', 'Contents', 'MacOS', 'Electron'),
    '/Applications/Electron.app/Contents/MacOS/Electron',
  ].filter(Boolean);

  for (const bin of candidates) {
    if (fs.existsSync(bin)) return bin;
  }
  return null;
}

const electronBin = resolveElectronBinary();
const extraArgs = process.argv.slice(2);

if (!electronBin) {
  console.error('未检测到本地 Electron 运行时，已自动回退为浏览器服务模式（可运行 npm install 安装桌面壳）。');
  const child = spawn(process.execPath, [path.join(ROOT, 'server', 'main.mjs'), ...extraArgs], {
    stdio: 'inherit',
  });
  child.on('exit', (code) => process.exit(code ?? 0));
} else {
  const env = { ...process.env };
  delete env.ELECTRON_RUN_AS_NODE;
  const child = spawn(electronBin, [ROOT, ...extraArgs], {
    stdio: 'inherit',
    env,
  });
  child.on('exit', (code) => process.exit(code ?? 0));
}
