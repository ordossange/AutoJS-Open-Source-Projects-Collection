/**
 * Builds both:
 *  1) dist/k50-mirror-single.js (zero-dependency single-file AutoJs6 script)
 *  2) dist/k50-mirror-autojs6.zip (full multi-file AutoJs6 project archive)
 */
import fs from 'node:fs';
import path from 'node:path';
import { execFileSync } from 'node:child_process';
import { fileURLToPath } from 'node:url';

const __dirname = path.dirname(fileURLToPath(import.meta.url));
const ROOT = path.resolve(__dirname, '..');
const SRC_DIR = path.join(ROOT, 'android-autojs6');
const DIST_DIR = path.join(ROOT, 'dist');

export function buildBundles() {
  fs.mkdirSync(DIST_DIR, { recursive: true });

  const libFiles = [
    'lib/protocol.js',
    'lib/capabilities.js',
    'lib/streamer.js',
    'lib/touch_input.js',
    'lib/file_receiver.js',
  ];

  const mainRaw = fs.readFileSync(path.join(SRC_DIR, 'main.js'), 'utf8');
  const mainBody = mainRaw.replace(/^\s*["']ui["'];\s*\n?/, '');

  const parts = [
    '"ui";',
    '// K50 Mirror Single-File AutoJs6 Bundle (auto-generated)',
    'var __k50_global = typeof global !== "undefined" ? global : this;',
  ];

  for (const rel of libFiles) {
    const code = fs.readFileSync(path.join(SRC_DIR, rel), 'utf8');
    parts.push(`\n// === BEGIN ${rel} ===`);
    parts.push(`(function(module, exports){\n${code}\n}).call(__k50_global, undefined, undefined);`);
    parts.push(`// === END ${rel} ===`);
  }

  parts.push(
    'var K50Protocol = __k50_global.K50Protocol;',
    'var K50Capabilities = __k50_global.K50Capabilities;',
    'var K50Streamer = __k50_global.K50Streamer;',
    'var K50TouchInput = __k50_global.K50TouchInput;',
    'var K50FileReceiver = __k50_global.K50FileReceiver;'
  );

  parts.push('\n// === BEGIN main.js ===');
  parts.push(mainBody);

  const singlePath = path.join(DIST_DIR, 'k50-mirror-single.js');
  fs.writeFileSync(singlePath, parts.join('\n'), 'utf8');

  const zipPath = path.join(DIST_DIR, 'k50-mirror-autojs6.zip');
  if (fs.existsSync(zipPath)) fs.unlinkSync(zipPath);

  // Use python3 stdlib zipfile to avoid external zip CLI assumptions
  execFileSync(
    'python3',
    [
      '-c',
      `
import os, zipfile, sys
src_dir, zip_path = sys.argv[1], sys.argv[2]
with zipfile.ZipFile(zip_path, 'w', zipfile.ZIP_DEFLATED) as zf:
    for root, _, files in os.walk(src_dir):
        for fn in sorted(files):
            full = os.path.join(root, fn)
            rel = os.path.relpath(full, src_dir)
            zf.write(full, os.path.join('k50-mirror', rel))
`,
      SRC_DIR,
      zipPath,
    ],
    { stdio: 'pipe' }
  );

  return { singlePath, zipPath };
}

if (process.argv[1] === fileURLToPath(import.meta.url)) {
  const res = buildBundles();
  console.log('Built AutoJs6 bundles:', res);
}
