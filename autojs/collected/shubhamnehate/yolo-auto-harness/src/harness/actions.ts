import * as vscode from "vscode";
import * as fs from "fs";
import * as path from "path";
import { exec } from "child_process";
import { evaluate, Action, GuardrailResult } from "./guardrail";
import { loadConfig } from "./config";
import { recordAudit } from "./audit";

export interface ParsedAction {
  type: "write_file" | "run_command" | "done";
  path?: string;
  content?: string;
  command?: string;
  summary?: string;
}

const ACTION_BLOCK = /```yolo-action\s*\n([\s\S]*?)\n```/g;

export function parseActions(text: string): ParsedAction[] {
  const actions: ParsedAction[] = [];
  ACTION_BLOCK.lastIndex = 0;
  let match: RegExpExecArray | null;
  while ((match = ACTION_BLOCK.exec(text)) !== null) {
    try {
      const parsed = JSON.parse(match[1]);
      if (parsed && typeof parsed.type === "string") {
        actions.push(parsed as ParsedAction);
      }
    } catch {
      // ignore malformed action blocks rather than failing the whole run
    }
  }
  return actions;
}

export interface ApplyOutcome {
  applied: boolean;
  message: string;
}

export async function applyAction(
  action: ParsedAction,
  stream: vscode.ChatResponseStream
): Promise<ApplyOutcome> {
  const root = vscode.workspace.workspaceFolders?.[0]?.uri.fsPath;
  if (!root) {
    return { applied: false, message: "No workspace folder open." };
  }

  if (action.type === "done") {
    return { applied: true, message: action.summary ?? "Done." };
  }

  const config = loadConfig();
  const guardAction: Action =
    action.type === "write_file"
      ? { type: "write_file", path: action.path ?? "", content: action.content ?? "" }
      : { type: "run_command", command: action.command ?? "" };

  const result: GuardrailResult = evaluate(guardAction, config);
  recordAudit(guardAction, result);

  if (result.verdict === "deny") {
    stream.markdown(`\n\n🚫 **Denied** (\`${result.rule}\`): ${result.reason}\n`);
    return { applied: false, message: result.reason };
  }

  if (result.verdict === "ask") {
    const label = action.type === "write_file" ? `write **${action.path}**` : `run: \`${action.command}\``;
    const choice = await vscode.window.showWarningMessage(
      `Yolo Auto wants to ${label}\n\nRule ${result.rule}: ${result.reason}`,
      { modal: true },
      "Approve",
      "Reject"
    );
    if (choice !== "Approve") {
      stream.markdown(`\n\n⏭️ **Skipped** (you rejected): ${label}\n`);
      return { applied: false, message: "Rejected by user." };
    }
  }

  if (action.type === "write_file") {
    const target = path.resolve(root, action.path ?? "");
    fs.mkdirSync(path.dirname(target), { recursive: true });
    fs.writeFileSync(target, action.content ?? "", "utf8");
    stream.markdown(`\n\n✅ Wrote \`${action.path}\`\n`);
    return { applied: true, message: `Wrote ${action.path}` };
  }

  return runCommand(action.command ?? "", root, stream);
}

function runCommand(command: string, cwd: string, stream: vscode.ChatResponseStream): Promise<ApplyOutcome> {
  return new Promise((resolve) => {
    exec(command, { cwd, timeout: 60_000, maxBuffer: 2_000_000 }, (err, stdout, stderr) => {
      const output = (stdout || stderr || "").slice(0, 2000);
      if (err) {
        stream.markdown(`\n\n⚠️ Command failed: \`${command}\`\n\`\`\`\n${output}\n\`\`\`\n`);
        resolve({ applied: false, message: `Command failed: ${err.message}` });
        return;
      }
      stream.markdown(`\n\n✅ Ran \`${command}\`\n\`\`\`\n${output}\n\`\`\`\n`);
      resolve({ applied: true, message: "Command ran." });
    });
  });
}
