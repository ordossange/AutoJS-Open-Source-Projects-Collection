#!/usr/bin/env node
import { cpSync, existsSync, mkdirSync, readdirSync, rmSync, statSync } from "node:fs";
import { basename, join, resolve } from "node:path";

const root = resolve(import.meta.dirname, "..");
const destination = process.argv[2] ? resolve(process.argv[2]) : null;
const excludedNames = new Set([
  ".DS_Store",
  ".env",
  ".git",
  "dist",
  "node_modules",
  "autoxeo-international-suite",
  "autoxeo-hreflang-i18n",
]);

if (!destination || destination === root || root.startsWith(`${destination}/`)) {
  console.error("Usage: node scripts/export-public.js <empty-output-directory>");
  process.exit(64);
}

if (existsSync(destination)) {
  if (readdirSync(destination).length > 0) {
    console.error(`Output directory must be empty: ${destination}`);
    process.exit(73);
  }
  rmSync(destination, { recursive: true, force: true });
}
mkdirSync(destination, { recursive: true });

function copyDirectory(source, target) {
  let copied = false;
  for (const entry of readdirSync(source)) {
    if (excludedNames.has(entry) || entry.endsWith(".tgz")) continue;
    const sourcePath = join(source, entry);
    const targetPath = join(target, entry);
    if (statSync(sourcePath).isDirectory()) {
      copied = copyDirectory(sourcePath, targetPath) || copied;
    } else {
      mkdirSync(target, { recursive: true });
      cpSync(sourcePath, targetPath);
      copied = true;
    }
  }
  return copied;
}

copyDirectory(root, destination);
console.log(`Exported public Marketplace to ${basename(destination)}`);
