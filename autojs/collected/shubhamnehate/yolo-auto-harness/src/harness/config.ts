import * as vscode from "vscode";
import * as fs from "fs";
import * as path from "path";

export interface HarnessConfig {
  paths: {
    allowedModify: string[];
    protected: string[];
  };
  git: {
    protectedBranches: string[];
  };
  commands: {
    allow: string[];
  };
}

export const DEFAULT_CONFIG: HarnessConfig = {
  paths: {
    allowedModify: [
      "src/",
      "lib/",
      "app/",
      "components/",
      "test/",
      "tests/",
      "spec.md",
      "Plans.md",
      "CHANGELOG.md",
    ],
    protected: [
      ".github/",
      "infra/",
      "terraform/",
      "k8s/",
      ".env",
      "secrets/",
      ".yolo-harness/",
    ],
  },
  git: {
    protectedBranches: ["main", "master", "production"],
  },
  commands: {
    allow: [
      "git status",
      "git diff",
      "git log",
      "git branch",
      "git show",
      "npm test",
      "npm run test",
      "npm run lint",
      "npm run build",
      "pnpm test",
      "pnpm run test",
      "pnpm run lint",
      "pnpm run build",
      "yarn test",
      "yarn run test",
      "yarn run lint",
      "yarn run build",
      "rg",
    ],
  },
};

const CONFIG_DIR = ".yolo-harness";
const CONFIG_FILE = "config.json";

export function harnessDir(): string | undefined {
  const root = vscode.workspace.workspaceFolders?.[0]?.uri.fsPath;
  return root ? path.join(root, CONFIG_DIR) : undefined;
}

export function ensureConfigExists(): void {
  const dir = harnessDir();
  if (!dir) {
    return;
  }
  const file = path.join(dir, CONFIG_FILE);
  if (!fs.existsSync(file)) {
    fs.mkdirSync(dir, { recursive: true });
    fs.writeFileSync(file, JSON.stringify(DEFAULT_CONFIG, null, 2) + "\n", "utf8");
  }
}

export function loadConfig(): HarnessConfig {
  ensureConfigExists();
  const dir = harnessDir();
  if (!dir) {
    return DEFAULT_CONFIG;
  }
  const file = path.join(dir, CONFIG_FILE);
  try {
    const raw = fs.readFileSync(file, "utf8");
    const parsed = JSON.parse(raw);
    return {
      paths: { ...DEFAULT_CONFIG.paths, ...parsed.paths },
      git: { ...DEFAULT_CONFIG.git, ...parsed.git },
      commands: { ...DEFAULT_CONFIG.commands, ...parsed.commands },
    };
  } catch {
    return DEFAULT_CONFIG;
  }
}
