#!/usr/bin/env node
import { spawnSync } from "node:child_process";
import {
  cpSync,
  existsSync,
  mkdirSync,
  mkdtempSync,
  readFileSync,
  readdirSync,
  realpathSync,
  rmSync,
  statSync,
  writeFileSync
} from "node:fs";
import { homedir, tmpdir } from "node:os";
import { basename, dirname, join, relative, resolve } from "node:path";
import { fileURLToPath } from "node:url";

const __dirname = dirname(fileURLToPath(import.meta.url));
const root = resolve(__dirname, "..");
const registryPath = join(root, "registry/plugins.json");
const marketplacePath = join(root, ".claude-plugin/marketplace.json");
const lockfileName = ".autoxeo-marketplace.lock.json";
const internalOnlyIds = new Set([
  "autoxeo-ownedsite",
  "autoxeo-crossborder",
  "autoxeo-international-suite",
  "autoxeo-hreflang-i18n"
]);

let cliVersion = "0.1.0";
try {
  const pkg = JSON.parse(readFileSync(join(root, "package.json"), "utf-8"));
  if (pkg.version) cliVersion = pkg.version;
} catch {}

const manifestByAgent = {
  "claude-code": ".claude-plugin/plugin.json",
  codex: ".codex-plugin/plugin.json",
  openclaw: ".openclaw-plugin/plugin.json",
  hermes: ".hermes-plugin/plugin.json",
  manual: ".autoxeo-plugin/plugin.json",
  auto: ".autoxeo-plugin/plugin.json",
  github: ".autoxeo-plugin/plugin.json",
  "skills-sh": ".autoxeo-plugin/plugin.json"
};

function readJson(path) {
  return JSON.parse(readFileSync(path, "utf8"));
}

function writeJson(path, value) {
  mkdirSync(dirname(path), { recursive: true });
  writeFileSync(path, `${JSON.stringify(value, null, 2)}\n`, "utf8");
}

function registry() {
  const data = readJson(registryPath);
  data.plugins = data.plugins.filter((asset) => !internalOnlyIds.has(asset.id));
  return data;
}

function marketplace() {
  const data = readJson(marketplacePath);
  data.plugins = data.plugins.filter((asset) => !internalOnlyIds.has(asset.name));
  return data;
}

function assets() {
  return registry().plugins;
}

function findAsset(id) {
  return assets().find((asset) => asset.id === id);
}

function isSkill(asset) {
  return asset?.type === "official-skill";
}

function isWorkflowPlugin(asset) {
  return asset?.type === "workflow-plugin";
}

function skillRepoName(id) {
  return `autoxeo-skill-${id.replace(/^autoxeo-/, "")}`;
}

function resolveInsideRoot(source) {
  const resolved = resolve(root, source);
  let realRoot = root;
  let realResolved = resolved;
  try { realRoot = realpathSync(root); } catch {}
  try { realResolved = realpathSync(resolved); } catch {}
  if (!resolved.startsWith(root) && !realResolved.startsWith(realRoot)) {
    throw new Error(`Source escapes marketplace root: ${source}`);
  }
  return resolved;
}

function parseArgs(args) {
  const options = { _: [] };
  for (let i = 0; i < args.length; i += 1) {
    const arg = args[i];
    if (!arg.startsWith("--")) {
      options._.push(arg);
      continue;
    }
    const key = arg.slice(2);
    const next = args[i + 1];
    if (next && !next.startsWith("--")) {
      options[key] = next;
      i += 1;
    } else {
      options[key] = true;
    }
  }
  return options;
}

function printHelp() {
  console.log(`AutoXEO Marketplace CLI

Usage:
  autoxeo-marketplace list [--json]
  autoxeo-marketplace inspect <asset-id> [--json]
  autoxeo-marketplace build <asset-id|all> --agent <agent> --out <dir>
  autoxeo-marketplace install <asset-id|tarball.tgz> --agent <agent> [--target <dir>] [--dry-run]
  autoxeo-marketplace bundle <asset-id|all> --agent <agent> --out <dir>
  autoxeo-marketplace verify <path>
  autoxeo-marketplace publish-plan --out <file>

Agents:
  auto, claude-code, codex, openclaw, hermes, skills-sh, github, manual
`);
}

function defaultTarget(agent, asset) {
  if (agent === "codex") {
    return join(homedir(), isSkill(asset) ? ".codex/skills" : ".codex/plugins");
  }
  if (agent === "claude-code") {
    return join(homedir(), isSkill(asset) ? ".claude/skills" : ".claude/plugins");
  }
  if (agent === "openclaw") return join(homedir(), ".openclaw/plugins");
  if (agent === "hermes") return join(homedir(), ".hermes/plugins");
  return join(process.cwd(), ".autoxeo/plugins");
}

function copyTree(source, destination) {
  rmSync(destination, { recursive: true, force: true });
  cpSync(source, destination, {
    recursive: true,
    filter: (path) => {
      const name = basename(path);
      return !["node_modules", "dist", ".git", ".DS_Store"].includes(name);
    }
  });
}

function removeAgentManifests(destination) {
  for (const path of Object.values(manifestByAgent)) {
    rmSync(join(destination, dirname(path)), { recursive: true, force: true });
  }
}

function copySkill(asset, destination, agent = "manual", repoMode = false) {
  if (!isSkill(asset)) throw new Error(`${asset.id} is not a standalone skill`);
  const source = resolveInsideRoot(asset.source);
  if (!existsSync(join(source, "SKILL.md"))) {
    throw new Error(`Skill source missing SKILL.md: ${asset.source}`);
  }
  copyTree(source, destination);
  writeAgentMetadata(destination, agent, asset, [asset.id]);
  if (repoMode) {
    writeFileSync(
      join(destination, "INSTALL.md"),
      installSnippet(asset, agent),
      "utf8"
    );
  }
}

function dependencySource(pluginRoot, dependencyId) {
  const registryAsset = findAsset(dependencyId);
  if (registryAsset && isSkill(registryAsset)) {
    return { id: registryAsset.id, source: resolveInsideRoot(registryAsset.source) };
  }
  const local = join(pluginRoot, "skills", dependencyId);
  if (existsSync(join(local, "SKILL.md"))) {
    return { id: dependencyId, source: local };
  }
  throw new Error(`Cannot resolve dependency skill: ${dependencyId}`);
}

function readPluginManifest(pluginRoot) {
  for (const path of [".claude-plugin/plugin.json", ".codex-plugin/plugin.json"]) {
    const fullPath = join(pluginRoot, path);
    if (existsSync(fullPath)) return readJson(fullPath);
  }
  return null;
}

function normalizedPluginManifest(asset, dependencyIds, agent) {
  const source = resolveInsideRoot(asset.source);
  const original = readPluginManifest(source) ?? {};
  delete original.sharedSkillMode;
  return {
    ...original,
    name: asset.id,
    version: original.version ?? cliVersion,
    description: asset.summary,
    skills: dependencyIds.map((id) => `./skills/${id}`),
    agent,
    autoxeoMarketplace: {
      assetId: asset.id,
      type: asset.type,
      selfContained: true
    }
  };
}

function copyPlugin(asset, destination, agent = "manual", repoMode = false) {
  if (!isWorkflowPlugin(asset)) throw new Error(`${asset.id} is not a workflow plugin`);
  const source = resolveInsideRoot(asset.source);
  copyTree(source, destination);
  removeAgentManifests(destination);
  mkdirSync(join(destination, "skills"), { recursive: true });

  const dependencyIds = [];
  for (const dependency of asset.dependencies ?? []) {
    const resolved = dependencySource(source, dependency);
    dependencyIds.push(resolved.id);
    copyTree(resolved.source, join(destination, "skills", resolved.id));
  }

  const manifest = normalizedPluginManifest(asset, dependencyIds, agent);
  const manifestPath = manifestByAgent[agent] ?? manifestByAgent.manual;
  writeJson(join(destination, manifestPath), manifest);
  if (agent !== "manual" && agent !== "auto" && !existsSync(join(destination, ".autoxeo-plugin/plugin.json"))) {
    writeJson(join(destination, ".autoxeo-plugin/plugin.json"), {
      ...manifest,
      agent: "manual"
    });
  }
  if (repoMode) {
    writeFileSync(join(destination, "INSTALL.md"), installSnippet(asset, agent), "utf8");
  }
}

function writeAgentMetadata(destination, agent, asset, skillIds) {
  const manifest = {
    name: asset.id,
    version: cliVersion,
    description: asset.summary,
    skills: skillIds.map((id) => `./${id === asset.id && isSkill(asset) ? "" : `skills/${id}`}`.replace(/\/$/, "")),
    agent,
    autoxeoMarketplace: {
      assetId: asset.id,
      type: asset.type,
      selfContained: true
    }
  };

  if (isSkill(asset)) {
    writeJson(join(destination, ".autoxeo-skill.json"), {
      id: asset.id,
      name: asset.id,
      summary: asset.summary,
      agent,
      skillsShReady: true,
      source: `https://github.com/stella-dust/autoxeo-marketplace/tree/main/skills/${asset.id}`
    });
    return;
  }

  const manifestPath = manifestByAgent[agent] ?? manifestByAgent.manual;
  writeJson(join(destination, manifestPath), manifest);
}

function lock(destination, asset, agent, files = []) {
  const dependencyIds = isWorkflowPlugin(asset) ? asset.dependencies ?? [] : [asset.id];
  writeJson(join(destination, lockfileName), {
    assetId: asset.id,
    assetType: asset.type,
    version: cliVersion,
    agent,
    installedAt: new Date().toISOString(),
    dependencies: dependencyIds,
    source: asset.source,
    files
  });
}

function listFiles(destination) {
  const files = [];
  function walk(dir) {
    for (const entry of readdirSync(dir)) {
      const path = join(dir, entry);
      const rel = relative(destination, path);
      const stat = statSync(path);
      if (stat.isDirectory()) walk(path);
      else files.push(rel);
    }
  }
  walk(destination);
  return files.sort();
}

function buildOne(asset, options = {}) {
  const agent = options.agent || "manual";
  const out = resolve(process.cwd(), options.out || "dist");
  const repoMode = Boolean(options.repoMode);
  let destination;

  if (agent === "skills-sh" && isSkill(asset)) {
    destination = join(out, "repos", skillRepoName(asset.id));
  } else if (repoMode) {
    destination = join(out, "repos", asset.id);
  } else {
    destination = join(out, asset.id);
  }

  if (isSkill(asset)) copySkill(asset, destination, agent, agent === "skills-sh" || repoMode);
  else if (isWorkflowPlugin(asset)) copyPlugin(asset, destination, agent, agent === "skills-sh" || repoMode);
  else throw new Error(`Unsupported asset type for ${asset.id}: ${asset.type}`);

  lock(destination, asset, agent, listFiles(destination));
  verifyPath(destination, { silent: true });
  return destination;
}

function buildCommand(target, options = {}) {
  if (!target) throw new Error("build requires <asset-id|all>");
  const selected = target === "all" ? assets() : [findAsset(target)].filter(Boolean);
  if (selected.length === 0) throw new Error(`Unknown asset: ${target}`);
  if (target === "all") {
    const out = resolve(process.cwd(), options.out || "dist");
    rmSync(out, { recursive: true, force: true });
  }
  const outputs = selected.map((asset) => buildOne(asset, options));
  console.log(outputs.join("\n"));
}

function installSnippet(asset, agent = "auto") {
  return `# Install ${asset.id}

\`\`\`sh
npm exec --yes --package=https://codeload.github.com/stella-dust/autoxeo-marketplace/tar.gz/refs/tags/v0.1.3 -- autoxeo install ${asset.id} --agent ${agent}
\`\`\`

Offline tarball:

\`\`\`sh
npm exec --yes --package=https://codeload.github.com/stella-dust/autoxeo-marketplace/tar.gz/refs/tags/v0.1.3 -- autoxeo bundle ${asset.id} --agent ${agent} --out dist/tarballs
npm exec --yes --package=https://codeload.github.com/stella-dust/autoxeo-marketplace/tar.gz/refs/tags/v0.1.3 -- autoxeo install dist/tarballs/${asset.id}-${cliVersion}.tgz --agent ${agent} --offline
\`\`\`
`;
}

function installTarball(tarball, options = {}) {
  const agent = options.agent || "manual";
  const target = resolve(process.cwd(), options.target || defaultTarget(agent, null));
  mkdirSync(target, { recursive: true });
  const result = spawnSync("tar", ["-xzf", resolve(process.cwd(), tarball), "-C", target], { encoding: "utf8" });
  if (result.status !== 0) {
    throw new Error(result.stderr || `Failed to extract ${tarball}`);
  }
  console.log(target);
}

function installCommand(target, options = {}) {
  if (!target) throw new Error("install requires <asset-id|tarball.tgz>");
  if (target.endsWith(".tgz") || existsSync(resolve(process.cwd(), target))) {
    installTarball(target, options);
    return;
  }

  const asset = findAsset(target);
  if (!asset) throw new Error(`Unknown asset: ${target}`);
  const agent = options.agent || "auto";
  const targetRoot = resolve(process.cwd(), options.target || defaultTarget(agent, asset));
  const destination = join(targetRoot, asset.id);

  if (options["dry-run"]) {
    console.log(JSON.stringify({ assetId: asset.id, agent, target: destination }, null, 2));
    return;
  }

  if (isSkill(asset)) copySkill(asset, destination, agent);
  else copyPlugin(asset, destination, agent);
  lock(destination, asset, agent, listFiles(destination));
  verifyPath(destination, { silent: true });
  console.log(destination);
}

function bundleCommand(target, options = {}) {
  if (!target) throw new Error("bundle requires <asset-id|all>");
  const out = resolve(process.cwd(), options.out || "dist/tarballs");
  const temp = mkdtempSync(join(tmpdir(), "autoxeo-bundle-"));
  if (target === "all") rmSync(out, { recursive: true, force: true });
  mkdirSync(out, { recursive: true });
  try {
    const selected = target === "all" ? assets() : [findAsset(target)].filter(Boolean);
    if (selected.length === 0) throw new Error(`Unknown asset: ${target}`);
    const tarballs = [];
    for (const asset of selected) {
      const built = buildOne(asset, { ...options, out: temp });
      const tarball = join(out, `${asset.id}-${cliVersion}.tgz`);
      const result = spawnSync("tar", ["-czf", tarball, "-C", dirname(built), basename(built)], { encoding: "utf8" });
      if (result.status !== 0) throw new Error(result.stderr || `Failed to create ${tarball}`);
      tarballs.push(tarball);
    }
    console.log(tarballs.join("\n"));
  } finally {
    rmSync(temp, { recursive: true, force: true });
  }
}

function verifyPath(targetPath, options = {}) {
  const fullPath = resolve(process.cwd(), targetPath);
  if (!existsSync(fullPath)) throw new Error(`Path does not exist: ${targetPath}`);

  const skillPath = join(fullPath, "SKILL.md");
  const lockPath = join(fullPath, lockfileName);
  const manifests = Object.values(manifestByAgent).map((path) => join(fullPath, path));
  const manifestPath = manifests.find((path) => existsSync(path));

  if (existsSync(skillPath)) {
    if (!existsSync(lockPath)) throw new Error(`Missing ${lockfileName}: ${targetPath}`);
    if (!options.silent) console.log(`Verified skill package: ${fullPath}`);
    return;
  }

  if (!manifestPath) throw new Error(`Missing plugin manifest: ${targetPath}`);
  const manifest = readJson(manifestPath);
  if (!Array.isArray(manifest.skills) || manifest.skills.length === 0) {
    throw new Error(`Manifest has no skills: ${manifestPath}`);
  }
  if (manifest.sharedSkillMode) {
    throw new Error(`Release manifest must be self-contained without sharedSkillMode: ${manifestPath}`);
  }
  for (const skillRef of manifest.skills) {
    if (skillRef.includes("..")) throw new Error(`Release skill path cannot contain ..: ${skillRef}`);
    const resolved = resolve(fullPath, skillRef);
    if (!resolved.startsWith(fullPath) || !existsSync(join(resolved, "SKILL.md"))) {
      throw new Error(`Manifest skill is missing SKILL.md: ${skillRef}`);
    }
  }
  if (!existsSync(lockPath)) throw new Error(`Missing ${lockfileName}: ${targetPath}`);
  if (!options.silent) console.log(`Verified plugin package: ${fullPath}`);
}

function listCommand(options = {}) {
  const data = assets().map((asset) => ({
    id: asset.id,
    type: asset.type,
    status: asset.status,
    summary: asset.summary,
    agents: asset.agentCompatibility ?? [],
    distributionTargets: asset.distributionTargets ?? []
  }));
  if (options.json) console.log(JSON.stringify(data, null, 2));
  else {
    for (const asset of data) {
      console.log(`${asset.id}\t${asset.type}\t${asset.status}\t${asset.summary}`);
    }
  }
}

function inspectCommand(id, options = {}) {
  const asset = findAsset(id);
  if (!asset) throw new Error(`Unknown asset: ${id}`);
  if (options.json) console.log(JSON.stringify(asset, null, 2));
  else {
    console.log(`# ${asset.id}\n`);
    console.log(`type: ${asset.type}`);
    console.log(`status: ${asset.status}`);
    console.log(`source: ${asset.source}`);
    if (asset.dependencies?.length) console.log(`dependencies: ${asset.dependencies.join(", ")}`);
    console.log(`\n${asset.summary}`);
  }
}

function publishPlanCommand(options = {}) {
  const out = resolve(process.cwd(), options.out || "INSTALLATION_DEPLOYMENT.md");
  writeFileSync(out, publishPlanMarkdown(), "utf8");
  console.log(out);
}

function publishPlanMarkdown() {
  return `# AutoXEO Marketplace Installation and Deployment

This file is generated by \`@autoxeo/marketplace publish-plan\`.

## Publish Commands

\`\`\`sh
npm run check
npm run build:dist
npm publish --access public
\`\`\`

## Build Release Repositories

\`\`\`sh
npm exec --yes --package=https://codeload.github.com/stella-dust/autoxeo-marketplace/tar.gz/refs/tags/v0.1.3 -- autoxeo build all --agent claude-code --out dist/claude-code
npm exec --yes --package=https://codeload.github.com/stella-dust/autoxeo-marketplace/tar.gz/refs/tags/v0.1.3 -- autoxeo build all --agent codex --out dist/codex
npm exec --yes --package=https://codeload.github.com/stella-dust/autoxeo-marketplace/tar.gz/refs/tags/v0.1.3 -- autoxeo build all --agent skills-sh --out dist/skills-sh
npm exec --yes --package=https://codeload.github.com/stella-dust/autoxeo-marketplace/tar.gz/refs/tags/v0.1.3 -- autoxeo bundle all --agent claude-code --out dist/tarballs
\`\`\`

## Install Examples

\`\`\`sh
npm exec --yes --package=https://codeload.github.com/stella-dust/autoxeo-marketplace/tar.gz/refs/tags/v0.1.3 -- autoxeo install autoxeo-audit-suite --agent claude-code
npm exec --yes --package=https://codeload.github.com/stella-dust/autoxeo-marketplace/tar.gz/refs/tags/v0.1.3 -- autoxeo install autoxeo-audit-suite --agent codex
npm exec --yes --package=https://codeload.github.com/stella-dust/autoxeo-marketplace/tar.gz/refs/tags/v0.1.3 -- autoxeo install autoxeo-audit-suite --agent openclaw
npm exec --yes --package=https://codeload.github.com/stella-dust/autoxeo-marketplace/tar.gz/refs/tags/v0.1.3 -- autoxeo install autoxeo-audit-suite --agent hermes
npm exec --yes --package=https://codeload.github.com/stella-dust/autoxeo-marketplace/tar.gz/refs/tags/v0.1.3 -- autoxeo install autoxeo-citability --agent skills-sh
\`\`\`
`;
}

function main() {
  const [command, ...rest] = process.argv.slice(2);
  const options = parseArgs(rest);
  const arg1 = options._[0];

  switch (command) {
    case undefined:
    case "-h":
    case "--help":
    case "help":
      printHelp();
      break;
    case "list":
      listCommand(options);
      break;
    case "inspect":
      inspectCommand(arg1, options);
      break;
    case "build":
      buildCommand(arg1, options);
      break;
    case "install":
      installCommand(arg1, options);
      break;
    case "bundle":
      bundleCommand(arg1, options);
      break;
    case "verify":
      verifyPath(arg1);
      break;
    case "publish-plan":
      publishPlanCommand(options);
      break;
    case "marketplace":
      console.log(JSON.stringify(marketplace(), null, 2));
      break;
    default:
      throw new Error(`Unknown command: ${command}`);
  }
}

try {
  main();
} catch (error) {
  console.error(error.message);
  process.exitCode = 1;
}
