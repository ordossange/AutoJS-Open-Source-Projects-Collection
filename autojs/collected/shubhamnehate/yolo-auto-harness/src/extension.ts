import * as vscode from "vscode";
import { registerChatParticipant } from "./chatParticipant";
import { openTerminalChat } from "./terminalChat";
import { clearApiKey, promptForApiKey } from "./auth";
import { saveSpecAndPlans } from "./harness/plan";
import { appendChangelog } from "./harness/release";

export function activate(context: vscode.ExtensionContext): void {
  registerChatParticipant(context);

  context.subscriptions.push(
    vscode.commands.registerCommand("yoloAuto.setApiKey", () =>
      promptForApiKey(context)
    ),
    vscode.commands.registerCommand("yoloAuto.clearApiKey", () =>
      clearApiKey(context)
    ),
    vscode.commands.registerCommand("yoloAuto.openTerminalChat", () =>
      openTerminalChat(context)
    ),
    vscode.commands.registerCommand(
      "yoloAuto.harness.savePlan",
      (spec: string, plans: string) => saveSpecAndPlans(spec, plans)
    ),
    vscode.commands.registerCommand(
      "yoloAuto.harness.saveChangelog",
      (entry: string) => appendChangelog(entry)
    )
  );
}

export function deactivate(): void {}
