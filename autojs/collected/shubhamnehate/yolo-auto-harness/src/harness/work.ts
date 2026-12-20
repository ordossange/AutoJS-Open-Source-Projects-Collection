import * as vscode from "vscode";
import * as fs from "fs";
import * as path from "path";
import { ChatMessage, completeChat } from "../api";
import { getApiKey } from "../auth";
import { applyAction, parseActions } from "./actions";

const WORK_SYSTEM_PROMPT = `You are the "work" stage of a disciplined coding workflow.
You implement exactly ONE task, nothing more — do not touch unrelated files.
Respond with one or more fenced blocks, each labeled \`\`\`yolo-action containing a single JSON object:
  {"type": "write_file", "path": "relative/path.ts", "content": "full file contents"}
  {"type": "run_command", "command": "npm run test"}
  {"type": "done", "summary": "one-line summary of what changed"}
Always end with a "done" action. Paths are relative to the workspace root.`;

export async function runWork(
  context: vscode.ExtensionContext,
  taskArg: string,
  stream: vscode.ChatResponseStream,
  token: vscode.CancellationToken
): Promise<void> {
  const apiKey = await getApiKey(context);
  if (!apiKey) {
    stream.markdown("No Yolo-Auto API key set. Run **Yolo Auto: Set API Key** first.");
    return;
  }

  const root = vscode.workspace.workspaceFolders?.[0]?.uri.fsPath;
  if (!root) {
    stream.markdown("Open a workspace folder first.");
    return;
  }

  const plansPath = path.join(root, "Plans.md");
  if (!fs.existsSync(plansPath)) {
    stream.markdown("No `Plans.md` found. Run `/plan` first.");
    return;
  }

  const plansText = fs.readFileSync(plansPath, "utf8");
  const task = pickTask(plansText, taskArg.trim());
  if (!task) {
    stream.markdown("No matching open (unchecked) task found in `Plans.md`.");
    return;
  }

  stream.markdown(`Working on: **${task.line.trim()}**\n`);

  const messages: ChatMessage[] = [
    { role: "system", content: WORK_SYSTEM_PROMPT },
    {
      role: "user",
      content: `Plans.md:\n\n${plansText}\n\nImplement this task only:\n${task.line}`,
    },
  ];

  const controller = new AbortController();
  token.onCancellationRequested(() => controller.abort());

  stream.progress("Implementing…");
  const text = await completeChat(apiKey, messages, controller.signal);
  const actions = parseActions(text);

  if (actions.length === 0) {
    stream.markdown("No actions proposed. Raw output:\n\n" + text);
    return;
  }

  for (const action of actions) {
    if (token.isCancellationRequested) {
      break;
    }
    const outcome = await applyAction(action, stream);
    if (action.type === "done") {
      stream.markdown(`\n\n**Summary:** ${outcome.message}`);
    }
  }

  markTaskDone(plansPath, plansText, task);
  stream.markdown("\n\n---\nMarked the task complete in `Plans.md`. Run `/review` next.");
}

interface TaskMatch {
  line: string;
  index: number;
}

function pickTask(plansText: string, taskArg: string): TaskMatch | undefined {
  const lines = plansText.split("\n");
  for (let i = 0; i < lines.length; i++) {
    const line = lines[i];
    if (!/^\s*-\s*\[ \]/.test(line)) {
      continue;
    }
    if (!taskArg) {
      return { line, index: i };
    }
    const numMatch = /\[\s\]\s*(\d+)\./.exec(line);
    if ((numMatch && numMatch[1] === taskArg) || line.includes(taskArg)) {
      return { line, index: i };
    }
  }
  return undefined;
}

function markTaskDone(plansPath: string, plansText: string, task: TaskMatch): void {
  const lines = plansText.split("\n");
  lines[task.index] = lines[task.index].replace("- [ ]", "- [x]");
  fs.writeFileSync(plansPath, lines.join("\n"), "utf8");
}
