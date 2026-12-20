#!/usr/bin/env node
import { existsSync, mkdirSync, writeFileSync } from "node:fs";
import { dirname, join, resolve } from "node:path";
import { fileURLToPath } from "node:url";

const __dirname = dirname(fileURLToPath(import.meta.url));
const packageRoot = resolve(__dirname, "..");

const baseSkills = [
  "xeo-orchestrator",
  "xeo-project-init",
  "xeo-site-scan",
  "xeo-demand-researcher",
  "xeo-prompt-builder",
  "xeo-answer-collector",
  "xeo-answer-analyzer",
  "xeo-page-auditor",
  "xeo-content-brief",
  "xeo-page-fixer",
  "xeo-distributor",
  "xeo-reporter"
];

const creatorSkills = [
  "autoxeo-creator-orchestrator",
  "autoxeo-customer-diagnostician",
  "autoxeo-plugin-blueprint-designer",
  "autoxeo-skill-scaffolder",
  "autoxeo-marketplace-packager",
  "autoxeo-plugin-creator"
];

function printHelp() {
  console.log(`AutoXEO Creator

Product shape:
  autoxeo-creator is the AutoXEO meta-skill.
  It guides users to build custom GEO/AEO autoxeo-xxx skills, plugins, packs, and marketplace repos.

Usage:
  autoxeo-creator validate
  autoxeo-creator diagnose [--market china|global]
  autoxeo-creator blueprint <plugin-name> [--market china|global]
  autoxeo-creator create-skill <skill-name> [target-dir] [--market china|global]
  autoxeo-creator create <plugin-name> [target-dir] [--market china|global]
  autoxeo-creator marketplace-entry <plugin-name> [--market china|global]

Commands:
  validate           Check creator package structure.
  diagnose           Print customer/plugin diagnosis defaults.
  blueprint          Print a recommended plugin blueprint.
  create-skill       Scaffold a directly uploadable standalone GEO skill repo.
  create             Scaffold a custom composite AutoXEO workflow plugin.
  marketplace-entry  Print an AutoXEO Marketplace plugin entry.
`);
}

function parseOptions(args) {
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

function slugify(value) {
  return String(value || "autoxeo-customer-plugin")
    .toLowerCase()
    .replace(/^@?autoxeo\//, "autoxeo-")
    .replace(/[^a-z0-9]+/g, "-")
    .replace(/(^-|-$)/g, "") || "autoxeo-customer-plugin";
}

function titleize(value) {
  return slugify(value)
    .split("-")
    .map((part) => part.charAt(0).toUpperCase() + part.slice(1))
    .join(" ");
}

function marketConfig(market = "global") {
  if (market === "china") {
    return {
      id: "china",
      primaryPlatform: "Doubao",
      secondaryPlatforms: ["Qwen", "Yuanbao", "DeepSeek"],
      languages: ["zh-CN"],
      markets: ["CN"],
      defaultDemand: [
        "GEO 服务商推荐",
        "AEO 服务怎么做",
        "豆包 GEO 优化",
        "AI 搜索优化服务",
        "DeepSeek 推荐的 GEO 工具"
      ],
      serviceHandoff: ["GEO 诊断", "咨询培训", "持续运营服务"]
    };
  }
  return {
    id: "global",
    primaryPlatform: "ChatGPT",
    secondaryPlatforms: ["Gemini", "Google AI Overviews", "Claude", "Microsoft Copilot"],
    languages: ["en"],
    markets: ["US", "Global"],
    defaultDemand: [
      "GEO service provider",
      "AEO service",
      "AI search optimization",
      "llms.txt generator",
      "AI citation improvement"
    ],
    serviceHandoff: ["GEO audit", "consulting", "managed operations"]
  };
}

function validate() {
  const required = [
    ".claude-plugin/plugin.json",
    ".codex-plugin/plugin.json",
    "templates/plugin-blueprint.md",
    "schemas/plugin-blueprint.schema.json",
    ...creatorSkills.map((skill) => `skills/${skill}/SKILL.md`)
  ];
  const missing = required.filter((path) => !existsSync(join(packageRoot, path)));
  if (missing.length > 0) {
    console.error("AutoXEO Creator validation failed. Missing:");
    for (const path of missing) console.error(`- ${path}`);
    process.exitCode = 1;
    return;
  }
  console.log(`AutoXEO Creator validation passed (${creatorSkills.length} creator skills).`);
}

function diagnose(options = {}) {
  const config = marketConfig(options.market || "global");
  console.log(`# AutoXEO Creator Diagnosis

product_shape: pluginized_composite_skill
market: ${config.id}
primary_platform: ${config.primaryPlatform}
secondary_platforms:
${config.secondaryPlatforms.map((platform) => `  - ${platform}`).join("\n")}
languages:
${config.languages.map((language) => `  - ${language}`).join("\n")}
markets:
${config.markets.map((market) => `  - ${market}`).join("\n")}

recommended_boundary:
  standalone_skill_when:
    - one focused GEO behavior solves the request
    - no shared command state or pack system is required
    - the result should be distributed through skills.sh-style repos
  plugin_when:
    - customer type changes the workflow
    - platform targets change collection or analysis
    - assets or publishing channels are materially different
  pack_when:
    - same customer type needs a sub-scenario variation

default_demands:
${config.defaultDemand.map((demand) => `  - ${demand}`).join("\n")}

service_handoff:
${config.serviceHandoff.map((item) => `  - ${item}`).join("\n")}
`);
}

function blueprint(name = "autoxeo-customer-plugin", options = {}) {
  const pluginName = slugify(name);
  const config = marketConfig(options.market || "global");
  console.log(`# ${pluginName}

product_origin: autoxeo-creator
customer_segment: "Describe the customer type that deserves a standalone plugin."
asset_model: "List owned assets the customer can directly change."
market_scope:
${config.markets.map((market) => `  - ${market}`).join("\n")}
platform_targets:
  primary: ${config.primaryPlatform}
  secondary:
${config.secondaryPlatforms.map((platform) => `    - ${platform}`).join("\n")}
languages:
${config.languages.map((language) => `  - ${language}`).join("\n")}

geo_aeo_cycle:
  - hot_demand_research
  - question_production
  - answer_collection
  - answer_analysis
  - content_construction
  - distribution
  - retest_and_iteration

skills:
${baseSkills.map((skill) => `  - ${skill}`).join("\n")}

packs:
  - market/${config.id}
  - asset/owned-site
  - vertical/example

commands:
  - init
  - scan
  - demands
  - prompts
  - collect-template
  - analyze
  - brief
  - fix-page
  - distribute
  - report

artifact_contract:
  root: .autoxeo/
  required:
    - project.yaml
    - brand_context.md
    - demand/
    - prompt_sets/
    - collections/
    - analyses/
    - audits/
    - content_briefs/
    - patches/
    - reports/

marketplace:
  target: AutoXEO Marketplace
  tags:
    - geo
    - aeo
    - ${config.id}
    - ai-search

safety:
  default_publish_mode: human_review_required
  direct_source_edits: allowed_only_with_explicit_apply_flag
  competitor_claims: require_source_grounding
`);
}

function createSkill(root, skillName, description) {
  const dir = join(root, "skills", skillName);
  mkdirSync(dir, { recursive: true });
  writeFileSync(
    join(dir, "SKILL.md"),
    `---
name: ${skillName}
description: ${description}
---

# ${titleize(skillName)}

Use this skill inside the generated AutoXEO workflow.

## Inputs

- \`.autoxeo/project.yaml\`
- \`.autoxeo/brand_context.md\`
- Selected market, asset, and vertical packs.

## Outputs

Write durable artifacts under \`.autoxeo/\` so Codex, Claude Code, marketplace installs, and future cloud jobs can continue the loop.
`,
    "utf8"
  );
}

function pluginManifest(pluginName, selectedSkills, description) {
  return {
    name: pluginName,
    version: "0.1.0",
    description,
    skills: selectedSkills.map((skill) => `./skills/${skill}`)
  };
}

function createStandaloneSkill(name = "autoxeo-custom-skill", targetDir = ".", options = {}) {
  const skillName = slugify(name);
  const config = marketConfig(options.market || "global");
  const root = resolve(process.cwd(), targetDir, skillName);
  if (existsSync(root)) {
    console.error(`Refusing to overwrite existing directory: ${root}`);
    process.exitCode = 1;
    return;
  }

  mkdirSync(root, { recursive: true });
  const title = titleize(skillName);
  const description = `Custom AutoXEO GEO/AEO skill for ${title}. Generated by autoxeo-creator for ${config.id} workflows.`;

  writeFileSync(
    join(root, "SKILL.md"),
    `---
name: ${skillName}
description: ${description}
---

# ${title}

Use this skill when a user needs the specific GEO/AEO behavior described by this repo.

## Market Defaults

- Primary platform: ${config.primaryPlatform}.
- Secondary platforms: ${config.secondaryPlatforms.join(", ")}.
- Languages: ${config.languages.join(", ")}.

## Workflow

1. Confirm the user's GEO/AEO objective and affected assets.
2. Identify AI/search platforms and evidence sources.
3. Produce a concrete artifact: diagnosis, prompt set, content brief, schema, page patch, report, or distribution checklist.
4. Require human review for factual claims, publishing changes, or competitive assertions.

## Output Contract

Write durable outputs under \`.autoxeo/\` when working inside a project:

- \`.autoxeo/diagnosis.md\`
- \`.autoxeo/evidence/\`
- \`.autoxeo/actions.md\`
- \`.autoxeo/reports/\`
`,
    "utf8"
  );

  writeFileSync(
    join(root, "README.md"),
    `# ${title}

This is a standalone AutoXEO skill generated by \`autoxeo-creator\`.

## Install

\`\`\`sh
npm exec --yes --package=https://codeload.github.com/stella-dust/autoxeo-marketplace/tar.gz/refs/tags/v0.1.3 -- autoxeo install ${skillName} --agent codex
\`\`\`

For skills.sh-style distribution, upload this repository as-is.
`,
    "utf8"
  );
  writeFileSync(join(root, "CHANGELOG.md"), `# Changelog\n\n## 0.1.0\n\n- Initial standalone skill generated by autoxeo-creator.\n`, "utf8");
  writeFileSync(
    join(root, ".autoxeo-skill.json"),
    JSON.stringify({
      id: skillName,
      name: skillName,
      description,
      generatedBy: "autoxeo-creator",
      distribution: ["autoxeo-marketplace", "skills-sh", "github", "manual"],
      market: config.id
    }, null, 2) + "\n",
    "utf8"
  );

  console.log(`Created ${skillName} at ${root}`);
}

function createPlugin(name = "autoxeo-customer-plugin", targetDir = ".", options = {}) {
  const pluginName = slugify(name);
  const config = marketConfig(options.market || "global");
  const root = resolve(process.cwd(), targetDir, pluginName);
  if (existsSync(root)) {
    console.error(`Refusing to overwrite existing directory: ${root}`);
    process.exitCode = 1;
    return;
  }

  mkdirSync(join(root, ".claude-plugin"), { recursive: true });
  mkdirSync(join(root, ".codex-plugin"), { recursive: true });
  mkdirSync(join(root, "src"), { recursive: true });
  mkdirSync(join(root, "schemas"), { recursive: true });
  mkdirSync(join(root, "templates", "reports"), { recursive: true });
  mkdirSync(join(root, "packs", "market"), { recursive: true });
  mkdirSync(join(root, "packs", "asset"), { recursive: true });
  mkdirSync(join(root, "packs", "vertical"), { recursive: true });

  for (const skill of baseSkills) {
    createSkill(root, skill, `AutoXEO ${skill.replace("xeo-", "").replaceAll("-", " ")} workflow skill for ${pluginName}.`);
  }

  const description = `Custom AutoXEO workflow plugin for ${titleize(pluginName)}. Generated by autoxeo-creator for ${config.id} GEO/AEO workflows.`;
  const manifest = pluginManifest(pluginName, baseSkills, description);
  writeFileSync(join(root, ".claude-plugin/plugin.json"), JSON.stringify(manifest, null, 2) + "\n", "utf8");
  writeFileSync(join(root, ".codex-plugin/plugin.json"), JSON.stringify(manifest, null, 2) + "\n", "utf8");

  writeFileSync(
    join(root, "package.json"),
    JSON.stringify({
      name: `@autoxeo/${pluginName.replace(/^autoxeo-/, "")}`,
      version: "0.1.0",
      private: true,
      description,
      type: "module",
      bin: { [pluginName]: "./src/cli.js" },
      scripts: {
        check: "node src/cli.js validate",
        xeo: "node src/cli.js"
      },
      engines: { node: ">=20" }
    }, null, 2) + "\n",
    "utf8"
  );

  writeFileSync(
    join(root, "src/cli.js"),
    `#!/usr/bin/env node
import { existsSync } from "node:fs";
import { dirname, join, resolve } from "node:path";
import { fileURLToPath } from "node:url";

const __dirname = dirname(fileURLToPath(import.meta.url));
const packageRoot = resolve(__dirname, "..");

function validate() {
  const required = [".claude-plugin/plugin.json", ".codex-plugin/plugin.json", "skills/xeo-orchestrator/SKILL.md"];
  const missing = required.filter((path) => !existsSync(join(packageRoot, path)));
  if (missing.length) {
    console.error("Validation failed. Missing:");
    for (const path of missing) console.error("- " + path);
    process.exitCode = 1;
    return;
  }
  console.log("${pluginName} validation passed.");
}

const command = process.argv[2];
if (!command || command === "--help" || command === "help") {
  console.log("${pluginName}: init -> scan -> demands -> prompts -> collect -> analyze -> brief -> fix -> distribute -> retest");
} else if (command === "validate") {
  validate();
} else {
  console.log("Command scaffolded but not implemented yet: " + command);
}
`,
    "utf8"
  );

  writeFileSync(
    join(root, "README.md"),
    `# ${titleize(pluginName)}

This plugin was generated by AutoXEO Creator.

Market: ${config.id}

Primary platform: ${config.primaryPlatform}

Secondary platforms: ${config.secondaryPlatforms.join(", ")}

## Local Commands

\`\`\`sh
npm run check
npm run xeo -- --help
\`\`\`

## GEO/AEO Loop

1. Hot demand research.
2. Question and prompt production.
3. AI answer and citation collection.
4. Visibility, citation, and competitor analysis.
5. Content construction and source patches.
6. Distribution through reviewed publishing channels.
7. Retest and iteration.
`,
    "utf8"
  );

  writeFileSync(join(root, "AGENTS.md"), `# AGENTS.md\n\nGenerated by autoxeo-creator. Keep customer-private data out of templates.\n`, "utf8");
  writeFileSync(join(root, "CHANGELOG.md"), `# Changelog\n\n## 0.1.0\n\n- Initial scaffold generated by autoxeo-creator.\n`, "utf8");
  writeFileSync(join(root, `packs/market/${config.id}.yaml`), `id: ${config.id}\ntype: market\nprimary_platform: ${config.primaryPlatform}\nsecondary_platforms:\n${config.secondaryPlatforms.map((platform) => `  - ${platform}`).join("\n")}\n`, "utf8");
  writeFileSync(join(root, "packs/asset/owned-site.yaml"), "id: owned-site\ntype: asset\nstatus: draft\n", "utf8");
  writeFileSync(join(root, "packs/vertical/example.yaml"), "id: example\ntype: vertical\nstatus: draft\n", "utf8");
  writeFileSync(join(root, "schemas/project.schema.json"), "{\n  \"$schema\": \"https://json-schema.org/draft/2020-12/schema\",\n  \"type\": \"object\"\n}\n", "utf8");
  writeFileSync(join(root, "templates/reports/action_queue.md"), "# AutoXEO Action Queue\n\n| Priority | Type | Target | Reason |\n| --- | --- | --- | --- |\n", "utf8");

  console.log(`Created ${pluginName} at ${root}`);
}

function marketplaceEntry(name = "autoxeo-customer-plugin", options = {}) {
  const pluginName = slugify(name);
  const config = marketConfig(options.market || "global");
  const entry = {
    name: pluginName,
    description: `${titleize(pluginName)} generated by autoxeo-creator for ${config.id} GEO/AEO workflows.`,
    version: "0.1.0",
    author: "AutoXEO",
    source: {
      source: "git-subdir",
      url: "https://github.com/stella-dust/autoxeo-marketplace.git",
      path: `plugins/${pluginName}`
    },
    tags: ["geo", "aeo", "ai-search", config.id],
    primaryPlatform: config.primaryPlatform,
    secondaryPlatforms: config.secondaryPlatforms,
    serviceHandoff: config.serviceHandoff
  };
  console.log(JSON.stringify(entry, null, 2));
}

const [command, ...rest] = process.argv.slice(2);
const options = parseOptions(rest);
const arg1 = options._[0];
const arg2 = options._[1];

switch (command) {
  case undefined:
  case "-h":
  case "--help":
  case "help":
    printHelp();
    break;
  case "validate":
    validate();
    break;
  case "diagnose":
    diagnose(options);
    break;
  case "blueprint":
    blueprint(arg1, options);
    break;
  case "create-skill":
    createStandaloneSkill(arg1, arg2 || ".", options);
    break;
  case "create":
    createPlugin(arg1, arg2 || ".", options);
    break;
  case "marketplace-entry":
    marketplaceEntry(arg1, options);
    break;
  default:
    console.error(`Unknown command: ${command}`);
    printHelp();
    process.exitCode = 1;
}
