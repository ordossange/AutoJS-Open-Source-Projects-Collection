import * as vscode from "vscode";
import { ChatMessage, streamChatCompletion } from "./api";
import { getApiKey } from "./auth";

const SYSTEM_PROMPT =
  "You are a helpful coding assistant running in a VS Code integrated terminal.";

const KEY_ENTER = "\r";
const KEY_CTRL_C = "\x03";
const KEY_BACKSPACE = "\x7f";

class YoloAutoPty implements vscode.Pseudoterminal {
  private writeEmitter = new vscode.EventEmitter<string>();
  onDidWrite = this.writeEmitter.event;

  private closeEmitter = new vscode.EventEmitter<number | void>();
  onDidClose = this.closeEmitter.event;

  private buffer = "";
  private busy = false;
  private controller: AbortController | undefined;
  private messages: ChatMessage[] = [
    { role: "system", content: SYSTEM_PROMPT },
  ];

  constructor(private context: vscode.ExtensionContext) {}

  open(): void {
    this.writeEmitter.fire("Yolo Auto — chat in the terminal.\r\n");
    this.writeEmitter.fire(
      'Type a message and press Enter. Ctrl+C cancels a reply in progress. Type "/exit" to quit.\r\n'
    );
    this.prompt();
  }

  close(): void {
    this.controller?.abort();
  }

  async handleInput(data: string): Promise<void> {
    if (this.busy) {
      if (data === KEY_CTRL_C) {
        this.controller?.abort();
      }
      return;
    }

    if (data === KEY_ENTER) {
      const line = this.buffer;
      this.buffer = "";
      this.writeEmitter.fire("\r\n");

      const trimmed = line.trim();
      if (trimmed.length === 0) {
        this.prompt();
        return;
      }
      if (trimmed === "/exit") {
        this.closeEmitter.fire(0);
        return;
      }

      await this.send(trimmed);
      this.prompt();
      return;
    }

    if (data === KEY_BACKSPACE) {
      if (this.buffer.length > 0) {
        this.buffer = this.buffer.slice(0, -1);
        this.writeEmitter.fire("\b \b");
      }
      return;
    }

    if (data === KEY_CTRL_C) {
      this.buffer = "";
      this.writeEmitter.fire("^C");
      this.prompt();
      return;
    }

    this.buffer += data;
    this.writeEmitter.fire(data);
  }

  private prompt(): void {
    this.writeEmitter.fire("\r\n> ");
  }

  private async send(line: string): Promise<void> {
    const apiKey = await getApiKey(this.context);
    if (!apiKey) {
      this.writeEmitter.fire(
        'No API key set. Run "Yolo Auto: Set API Key" from the Command Palette.\r\n'
      );
      return;
    }

    this.messages.push({ role: "user", content: line });
    this.busy = true;
    this.controller = new AbortController();

    let assistantText = "";
    try {
      await streamChatCompletion(
        apiKey,
        this.messages,
        (token) => {
          assistantText += token;
          this.writeEmitter.fire(token.replace(/\n/g, "\r\n"));
        },
        this.controller.signal
      );
      this.messages.push({ role: "assistant", content: assistantText });
    } catch (err) {
      if (this.controller.signal.aborted) {
        this.writeEmitter.fire("\r\n[cancelled]\r\n");
      } else {
        const message = err instanceof Error ? err.message : String(err);
        this.writeEmitter.fire(`\r\n[error] ${message}\r\n`);
      }
    } finally {
      this.busy = false;
      this.controller = undefined;
    }
  }
}

export function openTerminalChat(context: vscode.ExtensionContext): void {
  const pty = new YoloAutoPty(context);
  const terminal = vscode.window.createTerminal({
    name: "Yolo Auto Chat",
    pty,
  });
  terminal.show();
}
