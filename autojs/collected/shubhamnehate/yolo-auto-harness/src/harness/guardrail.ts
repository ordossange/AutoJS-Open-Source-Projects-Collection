import * as path from "path";
import * as vscode from "vscode";
import { HarnessConfig } from "./config";

export type Verdict = "allow" | "ask" | "deny";

export interface GuardrailResult {
  verdict: Verdict;
  rule: string;
  category: string;
  reason: string;
}

export type Action =
  | { type: "write_file"; path: string; content: string }
  | { type: "run_command"; command: string };

// --- Runtime floor: five hard-denied categories. These do NOT read config —
// nothing in .yolo-harness/config.json can widen them. That mirrors the
// "not overridable by any config, env var, or permission mode" claim in the
// project this borrows from; see README's "What this does not attempt" section
// for the honest scope of that claim here.

const SECRET_PATTERNS = [
  /(^|[\\/])\.env(\..*)?$/i,
  /(^|[\\/])secrets[\\/]/i,
  /\.pem$/i,
  /\.key$/i,
  /id_rsa/i,
  /id_ed25519/i,
  /(^|[\\/])\.aws[\\/]/i,
  /(^|[\\/])\.ssh[\\/]/i,
  /(^|[\\/])\.npmrc$/i,
];

const DESTRUCTIVE_COMMAND_PATTERNS = [
  /\brm\s+-[a-z]*r[a-z]*f\b/i,
  /\brm\s+-[a-z]*f[a-z]*r\b/i,
  /\bdel\s+\/s\b/i,
  /\brd\s+\/s\b/i,
  /\bformat\s+[a-z]:/i,
];

const DEPLOY_COMMAND_PATTERNS = [
  /\bnpm\s+publish\b/i,
  /\byarn\s+publish\b/i,
  /\bpnpm\s+publish\b/i,
  /--prod\b/i,
  /\bterraform\s+apply\b/i,
  /\bkubectl\s+apply\b/i,
  /\bdocker\s+push\b/i,
];

function workspaceRoot(): string | undefined {
  return vscode.workspace.workspaceFolders?.[0]?.uri.fsPath;
}

function isOutsideWorkspace(targetPath: string): boolean {
  const root = workspaceRoot();
  if (!root) {
    return true;
  }
  const resolvedRoot = path.resolve(root);
  const resolved = path.resolve(root, targetPath);
  return resolved !== resolvedRoot && !resolved.startsWith(resolvedRoot + path.sep);
}

function matchesAny(patterns: RegExp[], value: string): boolean {
  return patterns.some((p) => p.test(value));
}

function isSelfProtected(targetPath: string): boolean {
  const normalized = targetPath.replace(/\\/g, "/");
  return normalized === ".yolo-harness" || normalized.startsWith(".yolo-harness/");
}

function checkRuntimeFloor(action: Action): GuardrailResult | undefined {
  if (action.type === "write_file") {
    if (matchesAny(SECRET_PATTERNS, action.path)) {
      return {
        verdict: "deny",
        rule: "floor-secrets",
        category: "secrets",
        reason: `Refusing to write a secret-shaped path: ${action.path}`,
      };
    }
    if (isSelfProtected(action.path)) {
      return {
        verdict: "deny",
        rule: "floor-self-protect",
        category: "self-protection",
        reason: "Refusing to modify the harness's own config/audit files.",
      };
    }
    if (isOutsideWorkspace(action.path)) {
      return {
        verdict: "deny",
        rule: "floor-outside-worktree",
        category: "destruction",
        reason: `Path escapes the workspace folder: ${action.path}`,
      };
    }
  }

  if (action.type === "run_command") {
    if (matchesAny(SECRET_PATTERNS, action.command)) {
      return {
        verdict: "deny",
        rule: "floor-secrets",
        category: "secrets",
        reason: "Command appears to target a secret file.",
      };
    }
    if (matchesAny(DESTRUCTIVE_COMMAND_PATTERNS, action.command)) {
      return {
        verdict: "deny",
        rule: "floor-destructive-delete",
        category: "destruction",
        reason: "Recursive or forced delete commands are always denied — do these yourself if needed.",
      };
    }
    if (matchesAny(DEPLOY_COMMAND_PATTERNS, action.command)) {
      return {
        verdict: "deny",
        rule: "floor-production-deploy",
        category: "deploy",
        reason: "Publish/deploy commands are always denied — run these yourself.",
      };
    }
  }

  return undefined;
}

// --- Guardrails: configurable ask/allow rules layered on top of the floor.

function isSimpleCommand(command: string): boolean {
  return !/[;&|`$<>\n]/.test(command);
}

function matchesAllowList(list: string[], command: string): boolean {
  const normalized = command.trim();
  if (!isSimpleCommand(normalized)) {
    return false;
  }
  return list.some((prefix) => normalized === prefix || normalized.startsWith(prefix + " "));
}

function checkGuardrails(action: Action, config: HarnessConfig): GuardrailResult {
  if (action.type === "write_file") {
    const normalized = action.path.replace(/\\/g, "/");
    const isProtected = config.paths.protected.some((p) => normalized.startsWith(p));
    if (isProtected) {
      return {
        verdict: "ask",
        rule: "G01-protected-path",
        category: "paths",
        reason: `${action.path} is on the protected-paths list.`,
      };
    }
    const isAllowed = config.paths.allowedModify.some((p) => normalized.startsWith(p));
    if (isAllowed) {
      return {
        verdict: "allow",
        rule: "G01-allowed-path",
        category: "paths",
        reason: "Path is in the allowed-modify list.",
      };
    }
    return {
      verdict: "ask",
      rule: "G01-unlisted-path",
      category: "paths",
      reason: `${action.path} isn't in the allowed-modify list.`,
    };
  }

  const cmd = action.command.trim();

  if (
    /\bgit\s+push\b.*(-f\b|--force)/i.test(cmd) ||
    /\bgit\s+reset\s+--hard\b/i.test(cmd) ||
    /\bgit\s+rebase\b/i.test(cmd) ||
    /\bgit\s+clean\s+-f/i.test(cmd)
  ) {
    return {
      verdict: "ask",
      rule: "G02-history-rewrite",
      category: "git",
      reason: "History-rewriting git command.",
    };
  }

  if (
    /\bgit\s+push\b/i.test(cmd) &&
    !/-f\b|--force/i.test(cmd) &&
    config.git.protectedBranches.some((b) => cmd.includes(b))
  ) {
    return {
      verdict: "ask",
      rule: "G03-protected-branch-push",
      category: "git",
      reason: "Push targets a protected branch.",
    };
  }

  if (/\b(npm|pnpm|yarn|bun)\s+install\b/i.test(cmd) || /\bnpx\b/i.test(cmd) || /\bpip\s+install\b/i.test(cmd)) {
    return {
      verdict: "ask",
      rule: "G04-package-install",
      category: "dependencies",
      reason: "Installs or executes third-party packages.",
    };
  }

  if (matchesAllowList(config.commands.allow, cmd)) {
    return {
      verdict: "allow",
      rule: "G05-default-allowlist",
      category: "commands",
      reason: "Matches the default safe-command allowlist.",
    };
  }

  return {
    verdict: "ask",
    rule: "G05-unlisted-command",
    category: "commands",
    reason: `"${cmd}" isn't on the safe-command allowlist.`,
  };
}

export function evaluate(action: Action, config: HarnessConfig): GuardrailResult {
  const floor = checkRuntimeFloor(action);
  if (floor) {
    return floor;
  }
  return checkGuardrails(action, config);
}
