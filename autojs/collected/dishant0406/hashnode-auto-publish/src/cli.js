import "dotenv/config";
import { createInterface } from "node:readline/promises";
import { stdin, stdout, stderr } from "node:process";
import { loadConfig } from "./config.js";
import { HashnodeApi } from "./hashnode-api.js";
import { publishFromConfig } from "./publish.js";

const HELP = `Usage:
  hashnode-auto <config.json>
  hashnode-auto publish <config.json>
  hashnode-auto --json <config.json>
  hashnode-auto --dry-run <config.json>

Options:
  --json     Print machine-readable JSON
  --dry-run  Validate files and show the payload without publishing
  --help     Show this help
`;

export async function runCli(argv = process.argv.slice(2), env = process.env) {
  try {
    const options = parseArgs(argv);
    if (options.help) {
      stdout.write(HELP);
      return;
    }

    const configArg = options.configPath ?? await promptForConfig();
    const { configPath, config } = loadConfig(configArg);
    const token = requireEnvAliases(env, ["HASHNODE_TOKEN", "HASHNODE_PAT"], options.dryRun);
    const api = new HashnodeApi({ token, endpoint: env.HASHNODE_API_ENDPOINT });
    const publication = await resolvePublication(api, env, options.dryRun);
    const publicationId = publication.id;
    const result = await publishFromConfig({ api, config, publicationId, dryRun: options.dryRun });

    writeSuccess({ json: options.json, configPath, result });
  } catch (error) {
    writeFailure(error, argv.includes("--json"));
    process.exitCode = 1;
  }
}

function parseArgs(argv) {
  const args = [...argv];
  const flags = { json: false, dryRun: false, help: false, configPath: null };

  for (const arg of args) {
    if (arg === "--") continue;
    if (arg === "publish") continue;
    if (arg === "--json") {
      flags.json = true;
      continue;
    }
    if (arg === "--dry-run") {
      flags.dryRun = true;
      continue;
    }
    if (arg === "--help") {
      flags.help = true;
      continue;
    }
    if (arg.startsWith("--")) {
      throw new Error(`Unknown flag: ${arg}`);
    }
    if (flags.configPath) {
      throw new Error("Only one config path is supported.");
    }
    flags.configPath = arg;
  }
  return flags;
}

async function promptForConfig() {
  const rl = createInterface({ input: stdin, output: stderr });
  try {
    const answer = (await rl.question("Config path: ")).trim();
    if (!answer) throw new Error("A config path is required.");
    return answer;
  } finally {
    rl.close();
  }
}

function requireEnv(env, key, optional) {
  if (optional) return env[key] ?? "";
  if (!env[key]) throw new Error(`Missing environment variable: ${key}`);
  return env[key];
}

function requireEnvAliases(env, keys, optional) {
  for (const key of keys) {
    if (env[key]) return env[key];
  }
  if (optional) return "";
  throw new Error(`Missing environment variable: one of ${keys.join(", ")}`);
}

async function resolvePublication(api, env, dryRun) {
  if (env.HASHNODE_PUBLICATION_ID) {
    return { id: env.HASHNODE_PUBLICATION_ID };
  }

  const host = env.HASHNODE_PUBLICATION_HOST ?? env.HASHNODE_HOST_POINT;
  if (dryRun) {
    return { id: env.HASHNODE_PUBLICATION_ID ?? "", host };
  }
  if (!host) {
    throw new Error(
      "Missing publication target: set HASHNODE_PUBLICATION_ID or one of HASHNODE_PUBLICATION_HOST, HASHNODE_HOST_POINT"
    );
  }

  const publication = await api.getPublicationByHost(host);
  if (!publication?.id) {
    throw new Error(`Publication not found for host: ${host}`);
  }
  return publication;
}

function writeSuccess({ json, configPath, result }) {
  if (json) {
    stdout.write(`${JSON.stringify({ ok: true, configPath, ...result }, null, 2)}\n`);
    return;
  }

  stdout.write(`Action: ${result.action}\n`);
  stdout.write(`Config: ${configPath}\n`);
  if (result.post) {
    stdout.write(`Title: ${result.post.title}\n`);
    stdout.write(`Slug: ${result.post.slug}\n`);
    stdout.write(`URL: ${result.post.url}\n`);
  }
  stdout.write(`Cover image: ${result.coverImageUrl}\n`);
  if (result.socialTips.length) {
    stdout.write("Social tips:\n");
    result.socialTips.forEach((tip, index) => stdout.write(`${index + 1}. ${tip}\n`));
  }
}

function writeFailure(error, json) {
  const message = error instanceof Error ? error.message : String(error);
  if (json) {
    stderr.write(`${JSON.stringify({ ok: false, error: message }, null, 2)}\n`);
    return;
  }
  stderr.write(`Error: ${message}\n`);
}
