#!/usr/bin/env node
import { readFileSync, writeFileSync } from "node:fs";
import { join, resolve } from "node:path";

const root = resolve(import.meta.dirname, "..");
const manifestPath = join(root, ".claude-plugin/marketplace.json");
const registry = JSON.parse(readFileSync(join(root, "registry/plugins.json"), "utf8"));
const manifest = JSON.parse(readFileSync(manifestPath, "utf8"));
const packageJson = JSON.parse(readFileSync(join(root, "package.json"), "utf8"));
const registryById = new Map(registry.plugins.map((asset) => [asset.id, asset]));

manifest.version = packageJson.version;
manifest.plugins = manifest.plugins.map((plugin) => {
  const asset = registryById.get(plugin.name);
  if (!asset) throw new Error(`Manifest asset is missing from Registry: ${plugin.name}`);
  const kind = asset.source.startsWith("./plugins/") ? "plugins" : "skills";
  return {
    ...plugin,
    description: asset.summary,
    source: asset.source,
    homepage: `https://autoxeo.com/marketplace/${kind}/${asset.id}/`,
    repository: "https://github.com/stella-dust/autoxeo-marketplace",
  };
});

writeFileSync(manifestPath, `${JSON.stringify(manifest, null, 2)}\n`);
console.log(`Synchronized ${manifest.plugins.length} Marketplace manifest entries from Registry.`);
