import * as vscode from "vscode";
import * as fs from "fs";
import * as path from "path";
import { ChatMessage, completeChat } from "../api";
import { getApiKey } from "../auth";

const RELEASE_SYSTEM_PROMPT = `You are the "release" stage of a disciplined coding workflow.
Given a list of completed task lines from Plans.md, draft a CHANGELOG.md entry in Keep-a-Changelog style, grouped under an "### Unreleased" heading with a bullet per change. Do not invent items that aren't in the list.`;

export async function runRelease(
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

  const plansPath = path.join(root, "Plans.md");
  if (!fs.existsSync(plansPath)) {
    stream.markdown("No `Plans.md` found. Run `/plan` first.");
    return;
  }

  const done = fs
    .readFileSync(plansPath, "utf8")
    .split("\n")
    .filter((l) => /^\s*-\s*\[x\]/i.test(l));

  if (done.length === 0) {
    stream.markdown("No completed tasks in `Plans.md` yet — nothing to release.");
    return;
  }

  const messages: ChatMessage[] = [
    { role: "system", content: RELEASE_SYSTEM_PROMPT },
    { role: "user", content: done.join("\n") },
  ];

  const controller = new AbortController();
  token.onCancellationRequested(() => controller.abort());

  stream.progress("Drafting a CHANGELOG entry…");
  const entry = await completeChat(apiKey, messages, controller.signal);

  stream.markdown("### Draft CHANGELOG entry\n\n" + entry);
  stream.markdown(
    "\n\n---\nThis only appends to `CHANGELOG.md`. It will **not** commit, tag, or push — that stays a manual, explicit step, same as protected-branch pushes."
  );
  stream.button({
    command: "yoloAuto.harness.saveChangelog",
    title: "Append to CHANGELOG.md",
    arguments: [entry],
  });
}

export function appendChangelog(entry: string): void {
  const root = vscode.workspace.workspaceFolders?.[0]?.uri.fsPath;
  if (!root) {
    vscode.window.showErrorMessage("No workspace folder open.");
    return;
  }
  const file = path.join(root, "CHANGELOG.md");
  const existing = fs.existsSync(file) ? fs.readFileSync(file, "utf8") : "# Changelog\n\n";
  fs.writeFileSync(file, existing.trimEnd() + "\n\n" + entry.trim() + "\n", "utf8");
  vscode.window.showInformationMessage("Appended entry to CHANGELOG.md.");
}
