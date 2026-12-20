import * as vscode from "vscode";
import { execFile } from "child_process";
import { promisify } from "util";
import { ChatMessage, completeChat } from "../api";
import { getApiKey } from "../auth";

const execFileAsync = promisify(execFile);

const REVIEW_SYSTEM_PROMPT = `You are the "review" stage of a disciplined coding workflow, reviewing a diff produced by a separate implementation pass.
You have no memory of why the change was made — judge only what is in front of you.
List findings grouped as Blocking / Major / Minor, each a one-line claim plus a one-line reason. If there are none in a group, say "none". Do not propose or apply any changes.`;

export async function runReview(
  context: vscode.ExtensionContext,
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

  let diff: string;
  try {
    const { stdout } = await execFileAsync("git", ["diff"], { cwd: root, maxBuffer: 5_000_000 });
    diff = stdout;
  } catch {
    stream.markdown("Couldn't read `git diff` — is this a git repository?");
    return;
  }

  if (!diff.trim()) {
    stream.markdown(
      "No unstaged changes to review (`git diff` is empty). Check staged changes with `git diff --cached` if that's what you meant."
    );
    return;
  }

  const messages: ChatMessage[] = [
    { role: "system", content: REVIEW_SYSTEM_PROMPT },
    { role: "user", content: "```diff\n" + diff.slice(0, 20_000) + "\n```" },
  ];

  const controller = new AbortController();
  token.onCancellationRequested(() => controller.abort());

  stream.progress("Reviewing the diff independently…");
  const text = await completeChat(apiKey, messages, controller.signal);
  stream.markdown(text);
}
