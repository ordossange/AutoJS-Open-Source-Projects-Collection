/**
 * Builds clean release artifacts under release/:
 *  - release/k50-mirror-mac-v{version}.zip (portable source + dist + start.command)
 *  - release/k50-mirror-single.js
 *  - release/k50-mirror-autojs6.zip
 */
import fs from 'node:fs';
import path from 'node:path';
import { execFileSync } from 'node:child_process';
import { fileURLToPath } from 'node:url';
import { buildBundles } from './build-autojs6-bundle.mjs';

const __dirname = path.dirname(fileURLToPath(import.meta.url));
const ROOT = path.resolve(__dirname, '..');
const RELEASE_DIR = path.join(ROOT, 'release');

export function buildRelease() {
  const pkg = JSON.parse(fs.readFileSync(path.join(ROOT, 'package.json'), 'utf8'));
  const version = pkg.version || '1.0.0';
  const { singlePath, zipPath } = buildBundles();

  fs.mkdirSync(RELEASE_DIR, { recursive: true });
  const macZipName = `k50-mirror-mac-v${version}.zip`;
  const macZipPath = path.join(RELEASE_DIR, macZipName);
  if (fs.existsSync(macZipPath)) fs.unlinkSync(macZipPath);

  const releaseSingle = path.join(RELEASE_DIR, 'k50-mirror-single.js');
  const releaseAutoJsZip = path.join(RELEASE_DIR, 'k50-mirror-autojs6.zip');
  fs.copyFileSync(singlePath, releaseSingle);
  fs.copyFileSync(zipPath, releaseAutoJsZip);

  execFileSync(
    'python3',
    [
      '-c',
      `
import os, zipfile, sys
root, out_zip, folder_name = sys.argv[1], sys.argv[2], sys.argv[3]
skip_dirs = {'.git', 'node_modules', 'release', '.graphflow'}
skip_files = {'.DS_Store'}
with zipfile.ZipFile(out_zip, 'w', zipfile.ZIP_DEFLATED) as zf:
    for cur, dirs, files in os.walk(root):
        dirs[:] = sorted(d for d in dirs if d not in skip_dirs)
        for fn in sorted(files):
            if fn in skip_files or fn.endswith('.log'):
                continue
            full = os.path.join(cur, fn)
            rel = os.path.relpath(full, root)
            zi = zipfile.ZipInfo(os.path.join(folder_name, rel))
            st = os.stat(full)
            zi.external_attr = (st.st_mode & 0xFFFF) << 16
            with open(full, 'rb') as f:
                zf.writestr(zi, f.read(), zipfile.ZIP_DEFLATED)
`,
      ROOT,
      macZipPath,
      `k50-mirror-mac-v${version}`,
    ],
    { stdio: 'pipe' }
  );

  return { macZipPath, releaseSingle, releaseAutoJsZip };
}

if (process.argv[1] === fileURLToPath(import.meta.url)) {
  console.log('Built release artifacts:', buildRelease());
}
