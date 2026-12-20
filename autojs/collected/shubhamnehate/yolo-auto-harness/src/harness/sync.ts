import * as vscode from "vscode";
import * as fs from "fs";
import * as path from "path";
import { execFile } from "child_process";
import { promisify } from "util";

const execFileAsync = promisify(execFile);

export async function runSync(stream: vscode.ChatResponseStream): Promise<void> {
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

  const lines = fs.readFileSync(plansPath, "utf8").split("\n");
  const done = lines.filter((l) => /^\s*-\s*\[x\]/i.test(l));
  const open = lines.filter((l) => /^\s*-\s*\[ \]/.test(l));

  let changedFiles: string[] = [];
  try {
    const { stdout } = await execFileAsync("git", ["status", "--porcelain"], { cwd: root });
    changedFiles = stdout
      .split("\n")
      .map((l) => l.trim())
      .filter(Boolean);
  } catch {
    // not a git repo, or git unavailable — report what we can
  }

  let report = `### Plans.md status\n\n- Done: ${done.length}\n- Open: ${open.length}\n\n`;

  if (done.length && changedFiles.length === 0) {
    report +=
      "⚠️ **Drift:** Plans.md has completed tasks but `git status` shows no working-tree changes — either they were already committed, or they were marked done without a matching diff.\n\n";
  }

  if (open.length) {
    report += "### Open tasks\n\n" + open.join("\n") + "\n\n";
  }

  report += changedFiles.length
    ? "### Working tree changes\n\n```\n" + changedFiles.join("\n") + "\n```\n"
    : "Working tree is clean.\n";

  stream.markdown(report);
}
