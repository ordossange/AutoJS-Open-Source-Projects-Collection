#!/usr/bin/env zx

const targetDir = 'src-tauri/target';
const releaseDir = 'releases';

// Get version from package.json
const pkg = JSON.parse(await fs.readFile('package.json', 'utf-8'));
const version = pkg.version;

// Clean and create releases directory
if (await fs.pathExists(releaseDir)) {
  await fs.remove(releaseDir);
}
await fs.mkdir(releaseDir, { recursive: true });

// Helper function to generate friendly filename
function getFriendlyName(filename, arch) {
  const baseName = '七七多点找色助手';
  const ver = version; // 26.4.4

  // macOS DMG
  if (filename.endsWith('.dmg')) {
    const archName = arch.includes('aarch64') || arch.includes('arm64') ? 'm1' : 'intel';
    return `${baseName}_${ver}_macos_${archName}.dmg`;
  }

  // macOS .app
  if (filename.endsWith('.app')) {
    const archName = arch.includes('aarch64') || arch.includes('arm64') ? 'm1' : 'intel';
    return `${baseName}_${ver}_macos_${archName}.app`;
  }

  // macOS zip
  if (filename.endsWith('.zip')) {
    const archName = arch.includes('aarch64') || arch.includes('arm64') ? 'm1' : 'intel';
    return `${baseName}_${ver}_macos_${archName}.zip`;
  }

  // Windows exe
  if (filename.endsWith('.exe')) {
    if (filename.includes('setup') || filename.includes('nsis')) {
      return `${baseName}_${ver}_windows_x64_setup.exe`;
    }
    return `${baseName}_${ver}_windows_x64.exe`;
  }

  // Linux AppImage
  if (filename.endsWith('.AppImage')) {
    return `${baseName}_${ver}_linux_x64.AppImage`;
  }

  return filename;
}

// Extract version number from filename for sorting
function extractVersion(filename) {
  const match = filename.match(/_(\d+\.\d+\.\d+)_/);
  if (match) {
    const parts = match[1].split('.').map(Number);
    return parts[0] * 1000000 + parts[1] * 1000 + parts[2];
  }
  return 0;
}

// Files to skip
const skipFiles = ['.DS_Store', 'bundle_dmg.sh', 'create-dmg', 'icon.icns'];
const skipPatterns = [/^rw\./, /\.log$/, /\.tmp$/];

function shouldSkip(filename) {
  if (skipFiles.includes(filename)) return true;
  for (const pattern of skipPatterns) {
    if (pattern.test(filename)) return true;
  }
  return false;
}

// Find and copy all bundles from target directories
const entries = await fs.readdir(targetDir, { withFileTypes: true });
const copiedFiles = new Map();

// Collect all files
for (const entry of entries) {
  if (!entry.isDirectory()) continue;

  const bundlePath = path.join(targetDir, entry.name, 'release', 'bundle');
  if (!await fs.pathExists(bundlePath)) continue;

  const bundleTypes = await fs.readdir(bundlePath, { withFileTypes: true });

  for (const bundleType of bundleTypes) {
    const bundleTypePath = path.join(bundlePath, bundleType.name);

    if (bundleType.isDirectory()) {
      const contents = await fs.readdir(bundleTypePath, { withFileTypes: true });

      for (const item of contents) {
        if (shouldSkip(item.name)) continue;

        const friendlyName = getFriendlyName(item.name, entry.name);
        const srcPath = path.join(bundleTypePath, item.name);
        const ver = extractVersion(item.name);

        // Keep the newest version
        if (!copiedFiles.has(friendlyName) || ver > copiedFiles.get(friendlyName).version) {
          copiedFiles.set(friendlyName, { srcPath, version: ver });
        }
      }
    } else {
      if (shouldSkip(bundleType.name)) continue;

      const friendlyName = getFriendlyName(bundleType.name, entry.name);
      const srcPath = bundleTypePath;
      const ver = extractVersion(bundleType.name);

      if (!copiedFiles.has(friendlyName) || ver > copiedFiles.get(friendlyName).version) {
        copiedFiles.set(friendlyName, { srcPath, version: ver });
      }
    }
  }
}

// Copy files
for (const [friendlyName, info] of copiedFiles.entries()) {
  const destPath = path.join(releaseDir, friendlyName);
  await fs.cp(info.srcPath, destPath, { recursive: true });
  console.log(`Copied: ${path.basename(info.srcPath)} -> ${friendlyName}`);
}

// Clean up old release folder
const oldReleaseDir = 'release';
if (await fs.pathExists(oldReleaseDir)) {
  console.log('\nCleaning up old release directory...');
  const oldEntries = await fs.readdir(oldReleaseDir, { withFileTypes: true });
  for (const item of oldEntries) {
    const itemPath = path.join(oldReleaseDir, item.name);
    if (item.isFile()) {
      await fs.remove(itemPath);
      console.log(`Removed old: ${item.name}`);
    }
  }
}

console.log(`\n=== All bundles copied to ./${releaseDir}/ ===`);
console.log('\nGenerated files:');
const finalEntries = await fs.readdir(releaseDir);
for (const f of finalEntries.sort()) {
  console.log(`  - ${f}`);
}
