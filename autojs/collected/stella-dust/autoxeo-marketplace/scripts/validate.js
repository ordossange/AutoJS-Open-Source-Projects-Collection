import { existsSync, readFileSync } from "node:fs";
import { createHash } from "node:crypto";
import { dirname, join, resolve } from "node:path";
import { fileURLToPath } from "node:url";

const __dirname = dirname(fileURLToPath(import.meta.url));
const root = resolve(__dirname, "..");

const required = [
  ".claude-plugin/marketplace.json",
  "registry/plugins.json",
  "registry/release.json",
  "README.md",
  "AGENTS.md",
  "CHANGELOG.md"
];

const missing = required.filter((path) => !existsSync(join(root, path)));
if (missing.length) {
  console.error("AutoXEO Marketplace validation failed. Missing:");
  for (const path of missing) console.error(`- ${path}`);
  process.exit(1);
}

const marketplace = JSON.parse(readFileSync(join(root, ".claude-plugin/marketplace.json"), "utf8"));
const registry = JSON.parse(readFileSync(join(root, "registry/plugins.json"), "utf8"));
const packageJson = JSON.parse(readFileSync(join(root, "package.json"), "utf8"));
const release = JSON.parse(readFileSync(join(root, "registry/release.json"), "utf8"));

const sha256 = (path) =>
  createHash("sha256").update(readFileSync(join(root, path))).digest("hex");

if (release.schemaVersion !== 1 || release.tag !== `v${packageJson.version}`) {
  throw new Error("Release lock schema or tag does not match package version");
}
for (const artifact of Object.values(release.artifacts ?? {})) {
  if (!artifact.path || !artifact.url || !artifact.sha256) {
    throw new Error("Each release artifact needs path, tagged URL and sha256");
  }
  if (!artifact.url.includes(`/${release.tag}/`)) {
    throw new Error(`Release artifact must consume immutable tag ${release.tag}`);
  }
  if (sha256(artifact.path) !== artifact.sha256) {
    throw new Error(`Release artifact digest is stale: ${artifact.path}`);
  }
}

if (!Array.isArray(marketplace.plugins) || marketplace.plugins.length === 0) {
  throw new Error("marketplace.plugins must be a non-empty array");
}

if (!Array.isArray(registry.plugins) || registry.plugins.length === 0) {
  throw new Error("registry.plugins must be a non-empty array");
}

if (marketplace.version !== packageJson.version) {
  throw new Error(`Marketplace manifest version must match package version ${packageJson.version}`);
}

if (marketplace.plugins.length !== registry.plugins.length) {
  throw new Error("Marketplace manifest and Registry must contain the same number of public assets");
}

const registryById = new Map(registry.plugins.map((plugin) => [plugin.id, plugin]));

for (const plugin of marketplace.plugins) {
  if (!plugin.name || !plugin.source) {
    throw new Error("Each marketplace plugin needs name and source");
  }
  if (typeof plugin.source === "string") {
    if (!plugin.source.startsWith("./")) {
      throw new Error(`Relative plugin source must start with ./ and stay inside marketplace root: ${plugin.source}`);
    }
    const sourcePath = resolve(root, plugin.source);
    if (!sourcePath.startsWith(root)) {
      throw new Error(`Relative plugin source must stay inside marketplace root: ${plugin.source}`);
    }
    if (!existsSync(sourcePath)) {
      throw new Error(`Plugin source does not exist: ${plugin.source}`);
    }
    const manifestPath = join(sourcePath, ".claude-plugin/plugin.json");
    if (!existsSync(manifestPath)) {
      throw new Error(`Local marketplace plugin must include .claude-plugin/plugin.json: ${plugin.source}`);
    }
    const manifest = JSON.parse(readFileSync(manifestPath, "utf8"));
    if (manifest.name !== plugin.name) {
      throw new Error(`Plugin manifest name mismatch for ${plugin.name}: ${manifest.name}`);
    }
    if (!Array.isArray(manifest.skills) || manifest.skills.length === 0) {
      throw new Error(`Plugin manifest must expose at least one skill: ${plugin.name}`);
    }
    for (const skillPath of manifest.skills) {
      const resolvedSkill = resolve(sourcePath, skillPath);
      if (!resolvedSkill.startsWith(root)) {
        throw new Error(`Skill path must stay inside marketplace root for ${plugin.name}: ${skillPath}`);
      }
      if (!resolvedSkill.startsWith(sourcePath) && manifest.sharedSkillMode !== "workspace-root") {
        throw new Error(`Shared skill path outside plugin root for ${plugin.name} must declare sharedSkillMode: "workspace-root": ${skillPath}`);
      }
      if (!existsSync(join(resolvedSkill, "SKILL.md"))) {
        throw new Error(`Skill path missing SKILL.md for ${plugin.name}: ${skillPath}`);
      }
    }
  } else if (plugin.source.source === "git-subdir") {
    if (!plugin.source.url || !plugin.source.path) {
      throw new Error(`git-subdir source for ${plugin.name} needs url and path`);
    }
  } else if (plugin.source.source === "github") {
    if (!plugin.source.repo) {
      throw new Error(`github source for ${plugin.name} needs repo`);
    }
  } else if (plugin.source.source === "url") {
    if (!plugin.source.url) {
      throw new Error(`url source for ${plugin.name} needs url`);
    }
  } else if (plugin.source.source === "npm") {
    if (!plugin.source.package) {
      throw new Error(`npm source for ${plugin.name} needs package`);
    }
  } else {
    throw new Error(`Unsupported source type for ${plugin.name}: ${plugin.source.source}`);
  }

  const registryPlugin = registryById.get(plugin.name);
  if (!registryPlugin) throw new Error(`Marketplace asset is missing from Registry: ${plugin.name}`);
  if (plugin.source !== registryPlugin.source) {
    throw new Error(`Marketplace source differs from Registry for ${plugin.name}`);
  }
  if (plugin.description !== registryPlugin.summary) {
    throw new Error(`Marketplace description differs from Registry for ${plugin.name}`);
  }
  const kind = registryPlugin.source.startsWith("./plugins/") ? "plugins" : "skills";
  const expectedHomepage = `https://autoxeo.com/marketplace/${kind}/${plugin.name}/`;
  if (plugin.homepage !== expectedHomepage) {
    throw new Error(`Marketplace homepage must use the canonical public detail page for ${plugin.name}`);
  }
  if (plugin.repository !== "https://github.com/stella-dust/autoxeo-marketplace") {
    throw new Error(`Marketplace repository is stale for ${plugin.name}`);
  }
}

const marketplaceNames = new Set(marketplace.plugins.map((plugin) => plugin.name));
for (const plugin of registry.plugins) {
  if (!marketplaceNames.has(plugin.id)) {
    throw new Error(`Registry plugin is missing from marketplace.json: ${plugin.id}`);
  }
}

console.log(`AutoXEO Marketplace validation passed (${marketplace.plugins.length} plugins).`);
