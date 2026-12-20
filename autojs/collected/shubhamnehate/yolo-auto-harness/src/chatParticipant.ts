import * as vscode from "vscode";
import { ChatMessage, streamChatCompletion } from "./api";
import { getApiKey } from "./auth";
import { runPlan } from "./harness/plan";
import { runWork } from "./harness/work";
import { runReview } from "./harness/review";
import { runSync } from "./harness/sync";
import { runRelease } from "./harness/release";

const SYSTEM_PROMPT =
  "You are a helpful coding assistant running inside VS Code as the Yolo Auto chat participant.";

export function registerChatParticipant(
  context: vscode.ExtensionContext
): void {
  const participant = vscode.chat.createChatParticipant(
    "yolo-auto.chat",
    async (
      request: vscode.ChatRequest,
      chatContext: vscode.ChatContext,
      stream: vscode.ChatResponseStream,
      token: vscode.CancellationToken
    ) => {
      switch (request.command) {
        case "plan":
          return runPlan(context, request.prompt, stream, token);
        case "work":
          return runWork(context, request.prompt, stream, token);
        case "review":
          return runReview(context, stream, token);
        case "sync":
          return runSync(stream);
        case "release":
          return runRelease(context, stream, token);
        default:
          break;
      }

      const apiKey = await getApiKey(context);
      if (!apiKey) {
        stream.markdown(
          "No Yolo-Auto API key set. Run **Yolo Auto: Set API Key** from the Command Palette first."
        );
        return;
      }

      const messages: ChatMessage[] = [
        { role: "system", content: SYSTEM_PROMPT },
      ];

      for (const turn of chatContext.history) {
        if (turn instanceof vscode.ChatRequestTurn) {
          messages.push({ role: "user", content: turn.prompt });
        } else if (turn instanceof vscode.ChatResponseTurn) {
          let text = "";
          for (const part of turn.response) {
            if (part instanceof vscode.ChatResponseMarkdownPart) {
              text += part.value.value;
            }
          }
          if (text) {
            messages.push({ role: "assistant", content: text });
          }
        }
      }

      messages.push({ role: "user", content: request.prompt });

      const controller = new AbortController();
      token.onCancellationRequested(() => controller.abort());

      try {
        await streamChatCompletion(
          apiKey,
          messages,
          (chunk) => stream.markdown(chunk),
          controller.signal
        );
      } catch (err) {
        if (!controller.signal.aborted) {
          const message = err instanceof Error ? err.message : String(err);
          stream.markdown(`\n\n⚠️ Error: ${message}`);
        }
      }
    }
  );

  participant.iconPath = new vscode.ThemeIcon("rocket");
  context.subscriptions.push(participant);
}
