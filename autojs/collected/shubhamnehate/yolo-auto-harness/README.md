# Yolo Auto Toolkit

![Yolo Auto Toolkit](preview-screenshot.png)

Three ways to use the [Yolo-Auto](https://yolo-auto.com) API (an OpenAI-compatible endpoint in front of a model called Qwen3.8-27B) as a coding assistant:

| Component | What it is | Where |
|---|---|---|
| **VS Code extension** | A `@yolo` chat participant, an in-editor terminal chat, and a guardrailed plan → work → review → sync → release workflow | repo root (`src/`) |
| **CLI** | A zero-dependency `yolo-auto` command that works in any terminal, no VS Code required | [`cli/`](cli/README.md) |
| **LiteLLM bridge** | Routes the actual Claude Code CLI through Yolo-Auto instead of Anthropic, via a local protocol-translation proxy | [`litellm-bridge/`](litellm-bridge/README.md) |

None of these require Python, and none depend on each other — pick whichever fits how you work. The CLI and the VS Code extension share one API key store (`~/.yolo-auto/config.json`), so setting it up once with either covers both.

> **Yolo-Auto is a third-party service, unrelated to Anthropic, Microsoft, or VS Code.** It's a small, unverified provider — no track record beyond its own docs page. Nothing in this repo can vouch for how it handles what you send it, its uptime, or its pricing claims. Treat your API key and your code accordingly.

### Why this repo is named "harness" on GitHub

A [harness](https://code.visualstudio.com/docs/agents/concepts/agent-harnesses) is the orchestration layer around a model — session state, tool invocation, and guardrails deciding what's allowed to run. Not every piece here earns that label equally:

- **The VS Code extension's plan/work/review/sync/release workflow** is the flagship feature the name points at — it manages session state (`Plans.md`), invokes actions, and gates every one through a two-tier guardrail before it runs. This is the part that's actually harness-shaped.
- **The CLI** carries a much thinner version of the same shape: a tool-invocation loop (`TOOL_CALL:` → execute → feed the result back) plus a hard boundary (read-only, always refuses secret-shaped paths). No ask-tier, no write capability, no audit log — a minimal harness, not a full one.
- **The LiteLLM bridge isn't a harness at all**, and doesn't claim to be. It orchestrates nothing — it's a protocol translator. What it does is let you point the *real* Claude Code harness (the actual `claude` binary, unmodified) at a different backend. The harness in that flow is Claude Code itself, not anything in this repo.

## Architecture

All three components are independent HTTPS clients of the same endpoint — none of them talk to each other.

```
  VS Code extension  ──┐
  (@yolo chat panel,   │
   terminal chat,      │
   /plan /work/review) │
                        │
  yolo-auto CLI  ───────┼──►  https://yolo-auto.com/v1  (OpenAI-compatible, Qwen3.8-27B)
  (any terminal)        │
                        │
  Claude Code  ──► LiteLLM proxy (127.0.0.1:4000) ──┘
  (via ANTHROPIC_BASE_URL,   translates Anthropic Messages API
   unmodified `claude` CLI)   calls into OpenAI chat/completions calls
```

## Quick start

**VS Code extension:**
```powershell
npm install && npm run compile
npx vsce package
code --install-extension yolo-auto-0.1.0.vsix
```
Then: Command Palette → **Yolo Auto: Set API Key** → open the Chat panel and type `@yolo hello`.

**CLI:**
```powershell
cd cli
npm install -g .
yolo-auto
```
First run asks for your key once; after that just `yolo-auto` drops you straight into chat, same feel as `claude`.

**LiteLLM bridge (use Claude Code itself, backed by Yolo-Auto):**
```powershell
cd litellm-bridge
.\start-bridge.ps1      # terminal 1 — asks for your key the first time only
.\launch-claude.ps1     # terminal 2 — launches claude --model qwen3.8-27b
```

Full details for each are in their own READMEs, linked above.

---

## VS Code extension

Pure TypeScript, no runtime dependencies — talks directly to Yolo-Auto's `/v1/chat/completions` endpoint over HTTPS.

### Three ways to use it

- **`@yolo` in the Chat panel** — open VS Code's Chat view (Ctrl+Alt+I) and type `@yolo <message>`.
- **Terminal chat** — run **Yolo Auto: Open Chat in Terminal** from the Command Palette for a REPL-style chat inside an integrated terminal (implemented as a hand-rolled `Pseudoterminal`).
- **The plan/work/review/sync/release loop** — `@yolo /plan`, `/work`, `/review`, `/sync`, `/release`.

> **Scope note:** this uses the Chat Participant API, the extension surface VS Code currently exposes to third parties. VS Code's newer "agent harness" system — the thing that lets Claude Code / Codex appear as their own entries in the Agents window — has no public third-party registration API yet ([microsoft/vscode#325827](https://github.com/microsoft/vscode/issues/325827)). This gets you the chat + terminal + workflow experience, just not a harness-picker slot.

### Install

**From a `.vsix` file (no publishing needed):**
```powershell
npm install
npm run compile
npx vsce package        # produces yolo-auto-<version>.vsix
code --install-extension yolo-auto-0.1.0.vsix
```

**Publish to the Marketplace instead** (so anyone can install by name): create a publisher at https://marketplace.visualstudio.com/manage, set a real `publisher` id in `package.json` (currently a placeholder), then `npx vsce login <publisher>` and `npx vsce publish`.

### Setup

1. Get an API key from https://yolo-auto.com.
2. Command Palette → **Yolo Auto: Set API Key**. Stored in VS Code's encrypted [SecretStorage](https://code.visualstudio.com/api/references/vscode-api#SecretStorage) — never written to a file.
3. **Yolo Auto: Clear API Key** to remove it.

### The plan / work / review / sync / release loop

A scoped port of the workflow used by [Chachamaru127/claude-code-harness](https://github.com/Chachamaru127/claude-code-harness) — `spec.md` + `Plans.md` as the contract, implementation gated by guardrails, review done with fresh eyes — reimplemented natively here and driven by Yolo-Auto instead of Claude. It borrows the *shape* of that workflow and its two-layer safety model, not its code (which is Go, distributed as a Claude Code plugin — a different platform entirely).

| Command | What it does |
|---|---|
| `@yolo /plan <goal>` | Drafts `spec.md` (problem/scope/acceptance criteria) and `Plans.md` (a numbered task checklist). Shown for review — nothing is written until you click **Save spec.md + Plans.md**. |
| `@yolo /work [task]` | Implements exactly one open task from `Plans.md`. The model proposes file writes and shell commands; each one is checked by the guardrail before it runs. Marks the task done when finished. |
| `@yolo /review` | Reviews the current `git diff` in a **fresh** request with no memory of `/work`'s reasoning. Read-only. |
| `@yolo /sync` | Compares `Plans.md` against actual repo state (`git status`) and flags drift. Read-only. |
| `@yolo /release` | Drafts a `CHANGELOG.md` entry from completed tasks. Only appends on your confirmation — never commits, tags, or pushes. |

**The safety layer**, two tiers:

- **Runtime floor** (`src/harness/guardrail.ts`) — hard-denied, not configurable: secret-shaped paths (`.env`, `*.pem`, `*.key`, `id_rsa`, `.ssh/`, `.aws/`, `.npmrc`), paths escaping the workspace, writes to the harness's own config/audit files, recursive/forced deletes, and publish/deploy commands.
- **Guardrails** (configurable via `.yolo-harness/config.json`) — ask-before-running: writes outside the allowed-modify list, protected paths (`.github/`, `infra/`, `terraform/`, `k8s/`), history-rewriting git, protected-branch pushes, package installs, and anything off the default safe-command allowlist.

Every decision is logged to `.yolo-harness/audit.jsonl` (rule id, category, verdict, a hash of the target — gitignored, it's a local run log). `spec.md`, `Plans.md`, and `.yolo-harness/config.json` are meant to be committed.

**What this does not attempt:** an honest, much smaller subset of the original project (which has a Go-native guardrail core, 15 named rules, multi-agent plan validation, session resume/fork, and more). No sandboxing beyond the guardrail checks — an approved action still runs with your full local permissions. No parity claim with the original's R01–R15 rule set — this has 5 floor categories and ~6 guardrail rules. `/work` runs one task per invocation; there's no `/work all`.

### Project layout

```
src/
  extension.ts        activate(): registers commands + chat participant
  api.ts               streaming + non-streaming client for the Yolo-Auto API
  auth.ts              API key prompt/storage via SecretStorage
  chatParticipant.ts   @yolo handler; routes /plan /work /review /sync /release
  terminalChat.ts      Pseudoterminal-based REPL chat
  harness/
    config.ts     .yolo-harness/config.json load/defaults
    guardrail.ts  runtime floor + configurable ask/allow rules
    audit.ts      append-only decision log
    actions.ts    parses the model's proposed actions, applies them through the guardrail
    plan.ts       /plan
    work.ts       /work
    review.ts     /review
    sync.ts       /sync
    release.ts    /release
```

---

## CLI

See [`cli/README.md`](cli/README.md) for full details. Summary: `npm install -g .` inside `cli/` registers a `yolo-auto` command on your PATH. Run it bare to chat — first run asks for your key once and remembers it. Once inside, everything is controlled with in-session commands (type `/help`): `/set-key`, `/clear-key`, `/system`, `/clear`, `/model`, `/exit`.

## LiteLLM bridge

See [`litellm-bridge/README.md`](litellm-bridge/README.md) for full details. Summary: [LiteLLM](https://github.com/BerriAI/litellm) translates between Claude Code's Anthropic Messages API and Yolo-Auto's OpenAI-compatible endpoint, so the *actual* `claude` CLI can be pointed at Yolo-Auto via `ANTHROPIC_BASE_URL`. `start-bridge.ps1` asks for your key once (shared with the CLI's config file) and runs the proxy; `launch-claude.ps1` launches `claude --model qwen3.8-27b` against it. With this active you get Claude Code's actual interface, but every response comes from Qwen3.8-27B via Yolo-Auto, not from Anthropic — a different model, through an unverified relay, and behavior will diverge from real Claude.

---

## Security notes that apply across all three

- **No secrets are ever committed.** API keys live in `~/.yolo-auto/config.json` (plaintext, personal-machine-appropriate) or VS Code's SecretStorage (encrypted) — never in a file tracked by this repo. `.gitignore` blocks `.env`, `*.key`, and the local audit log.
- **No secrets are asked for in a chat/agent session.** Every setup flow in this repo has you type your key directly into your own terminal or an OS-native input box — never into conversation with an AI assistant, since that could persist in a log you don't control.
- **The LiteLLM bridge binds to `127.0.0.1` only** — not reachable from your network.
- **The VS Code harness's guardrail is defense against mistakes, not a security sandbox.** An approved action runs with your full local user permissions. Don't rely on it against genuinely adversarial input.

## Repository layout

```
.
├── README.md                    you are here
├── package.json                  VS Code extension manifest
├── tsconfig.json
├── .vscodeignore                  excludes cli/, litellm-bridge/, src/ from the packaged .vsix
├── src/                            extension source (see "Project layout" above)
├── out/                            compiled JS (gitignored, generated by npm run compile)
├── cli/
│   ├── README.md
│   ├── package.json
│   └── yolo-auto.js               the whole CLI, single file, zero dependencies
└── litellm-bridge/
    ├── README.md
    ├── litellm-yolo-auto.yaml     LiteLLM proxy config (no secrets — reads env vars)
    ├── start-bridge.ps1            asks for/saves keys, starts the proxy
    └── launch-claude.ps1            points claude at the proxy and launches it
```

## Development

```powershell
npm install
npm run watch          # recompile the extension on save
```

Press **F5** in VS Code to launch an Extension Development Host with the extension loaded.

## License

MIT — see [LICENSE](LICENSE).
