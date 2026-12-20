# yolo-auto-cli

A zero-dependency standalone terminal command for chatting with [Yolo-Auto](https://yolo-auto.com) (Qwen3.8-27B) — works in any shell, no VS Code required. This is what makes plain `yolo-auto` work as a bare command; the [VS Code extension](../README.md) is a separate, additional thing that lives inside VS Code only.

## Install

```powershell
cd cli
npm install -g .
```

That registers `yolo-auto` on your PATH (via npm's global bin shim). Verify with:

```powershell
yolo-auto --help
```

To publish it for others to `npm install -g yolo-auto-cli` instead of installing from a local folder, you'd need to claim that name on the public npm registry (`npm publish` from this folder, after `npm login`) — not done here.

## Use

```powershell
yolo-auto
```

First run prompts for your API key (from https://yolo-auto.com) and saves it to `~/.yolo-auto/config.json`. After that, `yolo-auto` drops straight into an interactive chat — that's the whole "kick start."

Everything else is controlled from inside the chat itself — type `/help` to see the full list:

| Command | Does |
|---|---|
| `/help` | List commands |
| `/key` | Show the active key, masked, and where it came from |
| `/set-key` | Rewrite the key without leaving the session (prompts; saved for next time) |
| `/clear-key` | Remove the saved key from disk |
| `/system [text]` | Show, or replace, the system prompt for the rest of the session |
| `/clear` | Clear conversation history, keep the system prompt |
| `/model` | Show the active model |
| `/exit` | Quit (Ctrl+C also works) |

`yolo-auto --set-key` still exists as a non-interactive flag for scripting (sets the key and exits immediately) — but day to day, `/set-key` inside the running session is the normal way to rewrite it.

`$env:YOLO_AUTO_API_KEY` (or `YOLO_AUTO_API_KEY` on POSIX shells) overrides the saved key for one session without touching the config file.

## While it's working

You'll see a spinner (`⠋ thinking...`) the moment you hit Enter, so it's never silent while waiting on the network. If your question needs local files — "study this pipeline", "what does api.ts do" — you'll see a dim `→ reading src/api.ts` or `→ listing .` line before the answer, so you can see what it's actually looking at. It can read files and list directories in and under your current folder; it never writes, deletes, or runs anything, and it always refuses secret-shaped paths (`.env`, `*.pem`, `*.key`, `id_rsa`, `.ssh/`, `.aws/`, `.npmrc`) even if asked.

That file-reading loop is a hand-rolled protocol (a single `TOOL_CALL: {...}` line the model emits, which this CLI intercepts before it ever reaches your terminal), not real OpenAI-style function calling — Yolo-Auto's function-calling support isn't verified, so this doesn't depend on it.

## Notes

- The key is stored in plaintext at `~/.yolo-auto/config.json` — there's no OS keychain integration here (unlike the VS Code extension, which uses SecretStorage). Reasonable for a personal dev machine; don't commit or share that file.
- This CLI does chat plus read-only local file access (above). It does **not** include the plan/work/review/sync/release guardrailed *workflow*, or any ability to write files or run commands — that currently only exists inside the VS Code extension (`@yolo /plan`, etc.), since it depends on VS Code APIs (confirmation dialogs, the Chat panel) that a bare terminal doesn't have an equivalent for yet.
- The same `~/.yolo-auto/config.json` is also read by [`../litellm-bridge/start-bridge.ps1`](../litellm-bridge/README.md) — set your key once with either tool and both pick it up.
