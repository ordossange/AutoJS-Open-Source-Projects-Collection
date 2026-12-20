import * as vscode from "vscode";

const SECRET_KEY = "yoloAuto.apiKey";

export async function getApiKey(
  context: vscode.ExtensionContext
): Promise<string | undefined> {
  const existing = await context.secrets.get(SECRET_KEY);
  if (existing) {
    return existing;
  }
  return promptForApiKey(context);
}

export async function promptForApiKey(
  context: vscode.ExtensionContext
): Promise<string | undefined> {
  const key = await vscode.window.showInputBox({
    title: "Yolo Auto API Key",
    prompt: "Enter your Yolo-Auto API key (from https://yolo-auto.com)",
    password: true,
    ignoreFocusOut: true,
    placeHolder: "yolo_xxxxxxxx",
    validateInput: (value) =>
      value.trim().length === 0 ? "API key cannot be empty" : undefined,
  });
  if (key) {
    await context.secrets.store(SECRET_KEY, key.trim());
    vscode.window.showInformationMessage("Yolo Auto API key saved.");
  }
  return key;
}

export async function clearApiKey(
  context: vscode.ExtensionContext
): Promise<void> {
  await context.secrets.delete(SECRET_KEY);
  vscode.window.showInformationMessage("Yolo Auto API key cleared.");
}
