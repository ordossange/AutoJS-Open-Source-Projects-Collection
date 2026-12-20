import * as fs from "fs";
import * as path from "path";
import * as crypto from "crypto";
import { harnessDir } from "./config";
import { Action, GuardrailResult } from "./guardrail";

function shortHash(value: string): string {
  return crypto.createHash("sha256").update(value).digest("hex").slice(0, 16);
}

// Sensitive categories get a hash + length only — the actual path/command
// text never lands in the log for these.
const SENSITIVE_CATEGORIES = new Set(["secrets", "deploy"]);

export function recordAudit(action: Action, result: GuardrailResult): void {
  const dir = harnessDir();
  if (!dir) {
    return;
  }
  try {
    const target = action.type === "write_file" ? action.path : action.command;
    const sensitive = SENSITIVE_CATEGORIES.has(result.category);
    const entry = {
      ts: new Date().toISOString(),
      rule: result.rule,
      category: result.category,
      verdict: result.verdict,
      actionType: action.type,
      target: sensitive ? undefined : target,
      targetHash: shortHash(target),
      targetLength: target.length,
    };
    fs.mkdirSync(dir, { recursive: true });
    fs.appendFileSync(path.join(dir, "audit.jsonl"), JSON.stringify(entry) + "\n", "utf8");
  } catch {
    // Audit logging is best-effort and must never block the action it's logging.
  }
}
