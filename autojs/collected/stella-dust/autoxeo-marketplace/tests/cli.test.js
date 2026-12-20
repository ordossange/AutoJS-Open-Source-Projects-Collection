import { execFileSync } from "node:child_process";
import { existsSync, mkdtempSync, readdirSync, readFileSync, rmSync } from "node:fs";
import { tmpdir } from "node:os";
import { join, resolve } from "node:path";
import test from "node:test";
import assert from "node:assert/strict";

const root = resolve(import.meta.dirname, "..");
const cli = join(root, "src/cli.js");

function run(args, options = {}) {
  return execFileSync(process.execPath, [cli, ...args], {
    cwd: root,
    encoding: "utf8",
    stdio: ["ignore", "pipe", "pipe"],
    ...options
  });
}

function withTempDir(fn) {
  const dir = mkdtempSync(join(tmpdir(), "autoxeo-marketplace-"));
  try {
    return fn(dir);
  } finally {
    rmSync(dir, { recursive: true, force: true });
  }
}

test("registry excludes internal and deleted public plugins", () => {
  const registry = JSON.parse(readFileSync(join(root, "registry/plugins.json"), "utf8"));
  const ids = new Set(registry.plugins.map((plugin) => plugin.id));
  assert.equal(ids.has("autoxeo-ownedsite"), false);
  assert.equal(ids.has("autoxeo-crossborder"), false);
  assert.equal(ids.has("autoxeo-international-suite"), false);
  assert.equal(ids.has("autoxeo-hreflang-i18n"), false);
});

test("build creates a self-contained Claude Code plugin release", () => withTempDir((dir) => {
  run(["build", "autoxeo-audit-suite", "--agent", "claude-code", "--out", dir]);

  const releaseRoot = join(dir, "autoxeo-audit-suite");
  const manifestPath = join(releaseRoot, ".claude-plugin", "plugin.json");
  const lockPath = join(releaseRoot, ".autoxeo-marketplace.lock.json");
  const manifest = JSON.parse(readFileSync(manifestPath, "utf8"));

  assert.equal(manifest.name, "autoxeo-audit-suite");
  assert.equal(manifest.sharedSkillMode, undefined);
  assert.ok(manifest.skills.length > 1);
  assert.ok(manifest.skills.every((skillPath) => skillPath.startsWith("./skills/")));
  assert.ok(existsSync(join(releaseRoot, "skills", "autoxeo-audit", "SKILL.md")));
  assert.ok(existsSync(lockPath));

  run(["verify", releaseRoot]);
}));

test("install writes a standalone skill into the requested Codex target", () => withTempDir((dir) => {
  run(["install", "autoxeo-citability", "--agent", "codex", "--target", dir]);

  const installedRoot = join(dir, "autoxeo-citability");
  const lock = JSON.parse(readFileSync(join(installedRoot, ".autoxeo-marketplace.lock.json"), "utf8"));
  assert.ok(existsSync(join(installedRoot, "SKILL.md")));
  assert.equal(lock.assetId, "autoxeo-citability");
  assert.equal(lock.agent, "codex");
  run(["verify", installedRoot]);
}));

test("skills-sh build emits directly uploadable split skill repos", () => withTempDir((dir) => {
  run(["build", "all", "--agent", "skills-sh", "--out", dir]);

  const skillRepo = join(dir, "repos", "autoxeo-skill-citability");
  assert.ok(existsSync(join(skillRepo, "SKILL.md")));
  assert.ok(existsSync(join(skillRepo, "README.md")));
  assert.ok(existsSync(join(skillRepo, ".autoxeo-marketplace.lock.json")));
  run(["verify", skillRepo]);
}));

test("public export omits excluded and empty directories", () => withTempDir((dir) => {
  const output = join(dir, "public");
  execFileSync(process.execPath, [join(root, "scripts/export-public.js"), output], {
    cwd: root,
    encoding: "utf8",
    stdio: ["ignore", "pipe", "pipe"],
  });

  assert.equal(existsSync(join(output, "dist")), false);
  assert.equal(existsSync(join(output, "node_modules")), false);

  function assertNoEmptyDirectories(directory) {
    for (const entry of readdirSync(directory, { withFileTypes: true })) {
      if (!entry.isDirectory()) continue;
      const child = join(directory, entry.name);
      assert.ok(readdirSync(child).length > 0, `empty directory exported: ${child}`);
      assertNoEmptyDirectories(child);
    }
  }

  assertNoEmptyDirectories(output);
}));
