import * as vscode from "vscode";
import * as fs from "fs";
import * as path from "path";
import { ChatMessage, completeChat } from "../api";
import { getApiKey } from "../auth";
import { ensureConfigExists } from "./config";

const PLAN_SYSTEM_PROMPT = `You are the planning stage of a disciplined coding workflow (plan -> work -> review -> sync -> release).
Given a goal, produce exactly two fenced blocks and nothing else of substance:

\`\`\`spec
# Product contract in Markdown: problem, scope, out-of-scope, acceptance criteria.
\`\`\`

\`\`\`plans
- [ ] 1. Task title — one-line description. Acceptance: ...
- [ ] 2. Task title — one-line description. Acceptance: ...
\`\`\`

Keep each task small: one task should be one focused, reviewable change. Do not implement anything yet.`;

export async function runPlan(
  context: vscode.ExtensionContext,
  goal: string,
  stream: vscode.ChatResponseStream,
  token: vscode.CancellationToken
): Promise<void> {
  ensureConfigExists();

  const apiKey = await getApiKey(context);
  if (!apiKey) {
    stream.markdown("No Yolo-Auto API key set. Run **Yolo Auto: Set API Key** first.");
    return;
  }

  const messages: ChatMessage[] = [
    { role: "system", content: PLAN_SYSTEM_PROMPT },
    { role: "user", content: goal.trim() || "Plan the next reasonable increment for this project." },
  ];

  const controller = new AbortController();
  token.onCancellationRequested(() => controller.abort());

  stream.progress("Drafting spec.md and Plans.md…");
  const text = await completeChat(apiKey, messages, controller.signal);

  const spec = extractBlock(text, "spec");
  const plans = extractBlock(text, "plans");

  if (!spec || !plans) {
    stream.markdown("Model didn't return both a `spec` and `plans` block. Raw output:\n\n" + text);
    return;
  }

  stream.markdown(`### spec.md (draft)\n\n${spec}\n\n### Plans.md (draft)\n\n${plans}`);
  stream.markdown("\n\n---\nReview the draft above, then approve to save it into the workspace.");
  stream.button({
    command: "yoloAuto.harness.savePlan",
    title: "Save spec.md + Plans.md",
    arguments: [spec, plans],
  });
}

function extractBlock(text: string, label: string): string | undefined {
  const re = new RegExp("```" + label + "\\s*\\n([\\s\\S]*?)\\n```", "i");
  return re.exec(text)?.[1]?.trim();
}

export function saveSpecAndPlans(spec: string, plans: string): void {
  const root = vscode.workspace.workspaceFolders?.[0]?.uri.fsPath;
  if (!root) {
    vscode.window.showErrorMessage("No workspace folder open.");
    return;
  }
  fs.writeFileSync(path.join(root, "spec.md"), spec + "\n", "utf8");
  fs.writeFileSync(path.join(root, "Plans.md"), plans + "\n", "utf8");
  vscode.window.showInformationMessage("Saved spec.md and Plans.md.");
}
