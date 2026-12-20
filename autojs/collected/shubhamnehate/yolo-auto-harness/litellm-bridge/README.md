# Claude Code → LiteLLM → Yolo-Auto bridge

This is the one component in this repo that actually harnesses Claude Code — its full CLI, tools, and workflow, running unmodified, just powered by Yolo-Auto instead of Anthropic. (The VS Code extension and CLI elsewhere in this repo don't involve Claude Code at all — they're separate, independent Yolo-Auto chat tools.)

Claude Code speaks the Anthropic Messages API. Yolo-Auto speaks the OpenAI Chat Completions format. [LiteLLM](https://github.com/BerriAI/litellm) sits in between and translates, so `claude` can be pointed at Yolo-Auto's `qwen3.8-27b` model without either side knowing about the other.

```
claude  --(Anthropic Messages API)-->  LiteLLM proxy (127.0.0.1:4000)  --(OpenAI chat/completions)-->  yolo-auto.com
```

`litellm-yolo-auto.yaml` has no secrets in it — both keys are read from environment variables at runtime (`os.environ/...`), so the file is safe to commit.

## 1. Start the bridge (Terminal 1)

```powershell
cd litellm-bridge
.\start-bridge.ps1
```

**First run only:** it prompts for your Yolo-Auto API key (masked input) and saves it to `~/.yolo-auto/config.json` — the same file the [`yolo-auto` CLI](../cli/README.md) uses, so if you already ran `yolo-auto --set-key`, this step is skipped entirely. It also generates a local proxy key automatically (no prompt needed — it's not a secret you provide, just a random loopback-only credential) and saves that too.

**Every run after that:** no prompts — it reads both saved values and starts straight up. Leave it running in this terminal; it's the live proxy process. It binds to `127.0.0.1` only, not reachable from your network.

To use a different key or rotate the local proxy key, edit or delete `~/.yolo-auto/config.json` and it'll ask again next run. `$env:YOLO_AUTO_API_KEY` / `$env:LITELLM_MASTER_KEY`, if already set in your shell, always take priority over the saved file.

## 2. Launch Claude Code against it (Terminal 2)

```powershell
cd litellm-bridge
.\launch-claude.ps1
```

Reads the local proxy key `start-bridge.ps1` saved, sets `ANTHROPIC_BASE_URL` / `ANTHROPIC_AUTH_TOKEN` / `CLAUDE_CODE_DISABLE_ADAPTIVE_THINKING` for this process only, and launches `claude --model qwen3.8-27b`. Any extra arguments you pass are forwarded to `claude`, e.g. `.\launch-claude.ps1 --help`.

This only affects `claude` processes started by this script. A normal `claude` typed directly in any other terminal still talks to Anthropic as usual.

## What this actually does to Claude Code

`ANTHROPIC_BASE_URL` is a real, Anthropic-documented environment variable for routing Claude Code through a custom endpoint (used normally for enterprise LLM gateways). Here it's pointed at your own local LiteLLM process instead — Claude Code has no idea the model on the other end isn't Claude. Practically: **you get Claude Code's CLI/UI, but every response comes from Qwen3.8-27B via Yolo-Auto**, not from Anthropic. Tool-calling quality, context handling, and behavior will differ from real Claude — Qwen3.8-27B is a different model family and Yolo-Auto is an unverified third-party relay in front of it.

### Two things verified against Claude Code's own gateway-protocol docs

- **`CLAUDE_CODE_ENABLE_GATEWAY_MODEL_DISCOVERY` (dropped from `launch-claude.ps1`)**: this only controls whether models a gateway advertises get added to the interactive `/model` picker UI — it has no effect on `claude --model <name>`, which Claude Code accepts as an arbitrary string regardless. It was in the original pasted setup instructions but doesn't do anything for how this bridge is actually used, so it's gone.
- **`CLAUDE_CODE_DISABLE_ADAPTIVE_THINKING=1` (added)**: Claude Code sends `thinking: {"type": "adaptive"}` to any model name it doesn't recognize, treating it as a current-generation Claude model. [Claude Code's own protocol docs](https://code.claude.com/docs/en/llm-gateway-protocol) say the failure mode when the upstream doesn't understand that field is a hard `400` naming `thinking` — a real risk here, since neither LiteLLM's translation layer nor Qwen is guaranteed to handle it. This variable is the documented way to stop it being sent.
- If you still hit a `400` naming `context_management`, `output_config`, or a tool-schema field (`strict`, `defer_loading`), those are other Anthropic-specific capabilities Claude Code sends unconditionally to any custom base URL. `$env:CLAUDE_CODE_DISABLE_EXPERIMENTAL_BETAS = "1"` turns off the pre-release ones; `launch-claude.ps1` prints a reminder about this if the launch fails.

## Stopping it

Ctrl+C the LiteLLM terminal. Close the terminal with the `ANTHROPIC_*` env vars, or `Remove-Item Env:\ANTHROPIC_BASE_URL` etc., to go back to talking to Anthropic directly in that shell.
