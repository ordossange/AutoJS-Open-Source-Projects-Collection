#!/usr/bin/env node
"use strict";

const https = require("https");
const readline = require("readline");
const fs = require("fs");
const os = require("os");
const path = require("path");

const API_URL = "https://yolo-auto.com/v1/chat/completions";
const MODEL = "qwen3.8-27b";
const CONFIG_DIR = path.join(os.homedir(), ".yolo-auto");
const CONFIG_FILE = path.join(CONFIG_DIR, "config.json");
const DEFAULT_SYSTEM_PROMPT = "You are a helpful coding assistant running in a terminal.";

// --- Read-only local tools -------------------------------------------------
// Yolo-Auto is a plain chat-completions endpoint with no verified function-
// calling support, so tool use here is a hand-rolled protocol (see
// TOOL_PREFIX below), not real OpenAI-style tools. Deliberately read-only —
// there's no confirmation UI in a plain REPL, so this never writes, deletes,
// or executes anything, only looks at files. It still won't read anything
// secret-shaped, since that content would otherwise get sent to an
// unverified third-party API without you ever seeing it happen.

const SECRET_PATH_PATTERNS = [
  /(^|[\\/])\.env(\..*)?$/i,
  /(^|[\\/])secrets[\\/]/i,
  /\.pem$/i,
  /\.key$/i,
  /id_rsa/i,
  /id_ed25519/i,
  /(^|[\\/])\.aws[\\/]/i,
  /(^|[\\/])\.ssh[\\/]/i,
  /(^|[\\/])\.npmrc$/i,
  /credentials/i,
];

function isSecretPath(p) {
  return SECRET_PATH_PATTERNS.some((re) => re.test(p));
}

const MAX_FILE_BYTES = 100_000;
const MAX_DIR_ENTRIES = 300;

function toolListDir(rawPath) {
  const target = path.resolve(process.cwd(), rawPath || ".");
  if (isSecretPath(target)) {
    return { ok: false, error: "Refusing to list a secret-shaped path." };
  }
  try {
    const entries = fs.readdirSync(target, { withFileTypes: true });
    const names = entries
      .slice(0, MAX_DIR_ENTRIES)
      .map((e) => (e.isDirectory() ? `${e.name}/` : e.name))
      .sort();
    const suffix = entries.length > MAX_DIR_ENTRIES ? `\n… and ${entries.length - MAX_DIR_ENTRIES} more` : "";
    return { ok: true, content: names.join("\n") + suffix };
  } catch (err) {
    return { ok: false, error: err.message };
  }
}

function toolReadFile(rawPath) {
  if (!rawPath) {
    return { ok: false, error: "No path given." };
  }
  const target = path.resolve(process.cwd(), rawPath);
  if (isSecretPath(target)) {
    return { ok: false, error: "Refusing to read a secret-shaped path." };
  }
  try {
    const stat = fs.statSync(target);
    if (stat.isDirectory()) {
      return { ok: false, error: "That's a directory — use list_dir instead." };
    }
    if (stat.size > MAX_FILE_BYTES) {
      const content = fs.readFileSync(target, "utf8").slice(0, MAX_FILE_BYTES);
      return { ok: true, content: content + `\n… truncated, file is ${stat.size} bytes` };
    }
    return { ok: true, content: fs.readFileSync(target, "utf8") };
  } catch (err) {
    return { ok: false, error: err.message };
  }
}

const TOOL_PREFIX = "TOOL_CALL:";

const TOOLS_SYSTEM_MESSAGE = {
  role: "system",
  content: `You can look at the user's local project to answer questions about real code, using two read-only tools:
- read_file: read one file's contents
- list_dir: list one directory's contents

To use a tool, your ENTIRE response must be exactly one line, nothing before or after it:
${TOOL_PREFIX} {"tool": "read_file", "path": "relative/or/absolute/path"}
${TOOL_PREFIX} {"tool": "list_dir", "path": "relative/or/absolute/path"}

Use "." for the current directory. After a tool result comes back, either request another tool call the same single-line way, or give your final answer as normal prose — do not use ${TOOL_PREFIX} once you're done, just answer directly. Only reach for a tool when the user's question genuinely requires seeing local files; for general questions just answer normally.`,
};

function isThisAToolCallPrefix(bufferSoFar) {
  const trimmed = bufferSoFar.trimStart();
  if (trimmed.length < TOOL_PREFIX.length) {
    return TOOL_PREFIX.startsWith(trimmed) ? "maybe" : "no";
  }
  return trimmed.startsWith(TOOL_PREFIX) ? "yes" : "no";
}

function parseToolCall(text) {
  const trimmed = text.trim();
  if (!trimmed.startsWith(TOOL_PREFIX)) {
    return null;
  }
  try {
    const json = JSON.parse(trimmed.slice(TOOL_PREFIX.length).trim());
    if (json && typeof json.tool === "string") {
      return json;
    }
  } catch {
    // fall through
  }
  return null;
}

function runTool(call) {
  if (call.tool === "read_file") {
    return toolReadFile(call.path);
  }
  if (call.tool === "list_dir") {
    return toolListDir(call.path);
  }
  return { ok: false, error: `Unknown tool: ${call.tool}` };
}

// --- A visible "something is happening" indicator --------------------------
// Addresses the core complaint this was built for: silence while waiting
// reads as broken, not as thinking. ANSI codes degrade harmlessly on
// terminals that don't support them (a few stray escape-looking characters,
// not a crash), which is an acceptable trade for every modern terminal
// (Windows Terminal, VS Code's integrated terminal, most others) getting a
// real spinner.

const DIM = "\x1b[2m";
const RESET = "\x1b[0m";
const SPINNER_FRAMES = ["⠋", "⠙", "⠹", "⠸", "⠼", "⠴", "⠦", "⠧", "⠇", "⠏"];

function startThinking(label) {
  let i = 0;
  const timer = setInterval(() => {
    process.stdout.write(`\r${DIM}${SPINNER_FRAMES[i]} ${label}${RESET}`);
    i = (i + 1) % SPINNER_FRAMES.length;
  }, 80);
  let stopped = false;
  return function stop() {
    if (stopped) {
      return;
    }
    stopped = true;
    clearInterval(timer);
    process.stdout.write("\r\x1b[2K");
  };
}

function loadConfig() {
  try {
    return JSON.parse(fs.readFileSync(CONFIG_FILE, "utf8"));
  } catch {
    return {};
  }
}

function saveConfig(config) {
  fs.mkdirSync(CONFIG_DIR, { recursive: true });
  fs.writeFileSync(CONFIG_FILE, JSON.stringify(config, null, 2) + "\n", "utf8");
}

// A single sequential source of lines. Every line — whether it's a chat
// message, a /command, or the answer to a prompt like /set-key's — is read
// through this one function, one at a time, in true arrival order.
//
// This matters because readline fires "line" for every buffered line the
// moment it arrives, without waiting for whatever's consuming them to catch
// up (relevant for piped input, and for a terminal paste that delivers
// several lines in one burst). A design that reacts to each "line" event
// individually — deciding right then whether it's a command, a chat
// message, or an answer to some earlier prompt — can't tell those apart
// reliably, since a prompt issued by a task that hasn't run yet won't have
// registered what it's waiting for before the next line arrives. Funneling
// everything through one reader that only ever wants "the next line, right
// now" removes the race entirely: nothing is consumed until whatever's
// running actually asks for it.
function makeLineSource(rl) {
  const buffered = [];
  let waiter = null;
  let closed = false;

  rl.on("line", (line) => {
    if (waiter) {
      const resolve = waiter;
      waiter = null;
      resolve(line);
    } else {
      buffered.push(line);
    }
  });

  rl.on("close", () => {
    closed = true;
    if (waiter) {
      const resolve = waiter;
      waiter = null;
      resolve(null);
    }
  });

  // Resolves with the next line, or null if the interface has closed
  // (EOF, Ctrl+D, Ctrl+C) with nothing left buffered.
  return function nextLine() {
    if (buffered.length > 0) {
      return Promise.resolve(buffered.shift());
    }
    if (closed) {
      return Promise.resolve(null);
    }
    return new Promise((resolve) => {
      waiter = resolve;
    });
  };
}

function safePrompt(rl) {
  if (!rl.closed) {
    rl.prompt();
  }
}

function maskKey(key) {
  if (!key) {
    return "(none set)";
  }
  if (key.length <= 8) {
    return "*".repeat(key.length);
  }
  return key.slice(0, 4) + "*".repeat(key.length - 8) + key.slice(-4);
}

function streamChatCompletion(apiKey, messages, onToken) {
  return new Promise((resolve, reject) => {
    const body = JSON.stringify({ model: MODEL, messages, stream: true });

    const req = https.request(
      API_URL,
      {
        method: "POST",
        headers: {
          "Content-Type": "application/json",
          Authorization: `Bearer ${apiKey}`,
          "Content-Length": Buffer.byteLength(body),
        },
      },
      (res) => {
        if (res.statusCode && res.statusCode >= 400) {
          let errBody = "";
          res.setEncoding("utf8");
          res.on("data", (chunk) => (errBody += chunk));
          res.on("end", () =>
            reject(new Error(`Yolo-Auto API error ${res.statusCode}: ${errBody}`))
          );
          return;
        }

        res.setEncoding("utf8");
        let buffer = "";
        res.on("data", (chunk) => {
          buffer += chunk;
          const lines = buffer.split("\n");
          buffer = lines.pop() ?? "";
          for (const line of lines) {
            const trimmed = line.trim();
            if (!trimmed.startsWith("data:")) {
              continue;
            }
            const data = trimmed.slice("data:".length).trim();
            if (data === "[DONE]") {
              continue;
            }
            try {
              const json = JSON.parse(data);
              const delta = json.choices && json.choices[0] && json.choices[0].delta && json.choices[0].delta.content;
              if (delta) {
                onToken(delta);
              }
            } catch {
              // ignore malformed SSE chunk
            }
          }
        });
        res.on("end", () => resolve());
        res.on("error", reject);
      }
    );

    req.on("error", reject);
    req.write(body);
    req.end();
  });
}

// --- In-session slash commands -------------------------------------------
// Everything you can do to this tool is reachable from inside the chat
// session itself via /commands — no need to quit and re-run with flags.

const COMMANDS = [
  { name: "/help", args: "", description: "Show this list of commands" },
  { name: "/key", args: "", description: "Show the active API key, masked, and where it came from" },
  { name: "/set-key", args: "", description: "Set or replace your API key (prompts; saved for future sessions)" },
  { name: "/clear-key", args: "", description: "Remove the saved API key from disk" },
  { name: "/system", args: "[text]", description: "Show, or replace, the system prompt for the rest of this session" },
  { name: "/clear", args: "", description: "Clear conversation history and start fresh (keeps the system prompt)" },
  { name: "/model", args: "", description: "Show the active model" },
  { name: "/exit", args: "", description: "Quit (Ctrl+C also works)" },
];

function printCommandHelp() {
  console.log("\nCommands:");
  for (const c of COMMANDS) {
    const label = c.args ? `${c.name} ${c.args}` : c.name;
    console.log(`  ${label.padEnd(16)} ${c.description}`);
  }
  console.log("");
}

// session is the single mutable object every command reads/writes:
//   { apiKey, apiKeySource, messages }
// Returns true if the session should end.
async function handleSlashCommand(line, session, nextLine) {
  const spaceIndex = line.indexOf(" ");
  const cmd = (spaceIndex === -1 ? line : line.slice(0, spaceIndex)).toLowerCase();
  const rest = spaceIndex === -1 ? "" : line.slice(spaceIndex + 1).trim();

  switch (cmd) {
    case "/help":
      printCommandHelp();
      return false;

    case "/key":
      console.log(`\nActive key: ${maskKey(session.apiKey)}  (source: ${session.apiKeySource})\n`);
      return false;

    case "/set-key": {
      process.stdout.write("Enter your Yolo-Auto API key: ");
      const key = ((await nextLine()) ?? "").trim();
      if (!key) {
        console.log("\nNo key entered — unchanged.\n");
        return false;
      }
      saveConfig({ ...loadConfig(), apiKey: key });
      session.apiKey = key;
      session.apiKeySource = `saved just now to ${CONFIG_FILE}`;
      console.log(`\nSaved and now active: ${maskKey(key)}\n`);
      return false;
    }

    case "/clear-key": {
      const config = loadConfig();
      delete config.apiKey;
      saveConfig(config);
      console.log(`Removed the saved key from ${CONFIG_FILE}.`);
      if (!process.env.YOLO_AUTO_API_KEY) {
        session.apiKey = undefined;
        session.apiKeySource = "none";
        console.log("No key active for this session anymore — you'll be asked next time you send a message.\n");
      } else {
        console.log("$YOLO_AUTO_API_KEY is still set for this session, so that's still in use.\n");
      }
      return false;
    }

    case "/system":
      if (rest) {
        session.messages[0] = { role: "system", content: rest };
        console.log("System prompt updated for the rest of this session.\n");
      } else {
        console.log(`\nCurrent system prompt:\n  "${session.messages[0].content}"\n`);
      }
      return false;

    case "/clear":
      // index 0 is the user-configurable persona, index 1 is the fixed
      // tool-use instructions — both survive a clear, only the conversation
      // that follows them gets dropped.
      session.messages = session.messages.slice(0, 2);
      console.log("Conversation history cleared.\n");
      return false;

    case "/model":
      console.log(`\nModel: ${MODEL}\n`);
      return false;

    case "/exit":
      return true;

    default:
      console.log(`Unknown command: ${cmd}. Type /help to see what's available.\n`);
      return false;
  }
}

async function ensureApiKey(session, nextLine) {
  if (process.env.YOLO_AUTO_API_KEY) {
    session.apiKeySource = "$YOLO_AUTO_API_KEY";
    return process.env.YOLO_AUTO_API_KEY;
  }
  const config = loadConfig();
  if (config.apiKey) {
    session.apiKeySource = `saved config (${CONFIG_FILE})`;
    return config.apiKey;
  }
  console.log("No API key found. Get one at https://yolo-auto.com\n");
  process.stdout.write("Enter your Yolo-Auto API key: ");
  const key = ((await nextLine()) ?? "").trim();
  if (key) {
    saveConfig({ ...config, apiKey: key });
    session.apiKeySource = `saved just now to ${CONFIG_FILE}`;
    console.log(`\nSaved to ${CONFIG_FILE}\n`);
  }
  return key;
}

function printHelp() {
  console.log(`yolo-auto — chat with Yolo-Auto (Qwen3.8-27B) from any terminal.

Usage:
  yolo-auto              Start an interactive chat
  yolo-auto --help       Show this help

Once inside the chat, everything else is controlled with in-session commands
— type /help there for the full list (rewriting your key, clearing history,
changing the system prompt, and more).

The key is read from $YOLO_AUTO_API_KEY if set, otherwise from:
  ${CONFIG_FILE}
`);
}

// Streams one model response, deciding early (from just the first handful of
// characters) whether it's a tool call — in which case nothing is printed,
// the caller shows a "→ doing X" line instead — or normal prose, which
// streams live to the terminal as it always did.
function runModelResponse(apiKey, messages) {
  return new Promise((resolve, reject) => {
    let buffer = "";
    let full = "";
    let decision = null; // null | "yes" | "no"
    const stopSpinner = startThinking("thinking...");

    streamChatCompletion(apiKey, messages, (token) => {
      full += token;
      if (decision === null) {
        buffer += token;
        const verdict = isThisAToolCallPrefix(buffer);
        if (verdict === "yes") {
          decision = "yes";
        } else if (verdict === "no") {
          decision = "no";
          stopSpinner();
          process.stdout.write(buffer);
        }
        return;
      }
      if (decision === "no") {
        process.stdout.write(token);
      }
    })
      .then(() => {
        if (decision === null) {
          decision = "no";
          stopSpinner();
          process.stdout.write(buffer);
        } else if (decision === "yes") {
          stopSpinner();
        }
        resolve({ decision, full });
      })
      .catch((err) => {
        stopSpinner();
        reject(err);
      });
  });
}

const MAX_TOOL_TURNS = 6;

// Runs one user turn to completion: the model may chain several tool calls
// (each shown as a "→ ..." status line, per the /help table) before settling
// on a final prose answer, which streams live like a normal reply.
async function runAgenticTurn(session) {
  for (let turn = 0; turn < MAX_TOOL_TURNS; turn++) {
    let result;
    try {
      result = await runModelResponse(session.apiKey, session.messages);
    } catch (err) {
      console.error(`\n[error] ${err.message}\n`);
      return;
    }

    session.messages.push({ role: "assistant", content: result.full });

    if (result.decision === "no") {
      process.stdout.write("\n\n");
      return;
    }

    const call = parseToolCall(result.full);
    if (!call) {
      process.stdout.write(result.full + "\n\n");
      return;
    }

    const label = call.tool === "read_file" ? `reading ${call.path}` : `listing ${call.path || "."}`;
    process.stdout.write(`${DIM}→ ${label}${RESET}\n`);
    const toolResult = runTool(call);
    session.messages.push({
      role: "user",
      content: toolResult.ok
        ? `[Tool result for ${call.tool} "${call.path}"]:\n${toolResult.content}`
        : `[Tool error for ${call.tool} "${call.path}"]: ${toolResult.error}`,
    });
  }

  console.log(`${DIM}(stopped after ${MAX_TOOL_TURNS} tool calls — asking for a final answer)${RESET}`);
  session.messages.push({
    role: "user",
    content: "Please give your final answer now in plain text, without using any more tools.",
  });
  try {
    const result = await runModelResponse(session.apiKey, session.messages);
    session.messages.push({ role: "assistant", content: result.full });
    process.stdout.write(result.decision === "no" ? "\n\n" : result.full + "\n\n");
  } catch (err) {
    console.error(`\n[error] ${err.message}\n`);
  }
}

async function chat() {
  const rl = readline.createInterface({ input: process.stdin, output: process.stdout, prompt: "> " });
  const nextLine = makeLineSource(rl);

  const session = {
    apiKey: undefined,
    apiKeySource: "none",
    // [0] is the user-configurable persona (see /system), [1] is the fixed
    // tool-use instructions — both are always present; /clear only drops
    // what comes after them.
    messages: [{ role: "system", content: DEFAULT_SYSTEM_PROMPT }, TOOLS_SYSTEM_MESSAGE],
  };

  session.apiKey = await ensureApiKey(session, nextLine);
  if (!session.apiKey) {
    console.log("No API key — exiting.");
    rl.close();
    process.exit(0);
  }

  console.log("Yolo Auto — type a message and press Enter. Type /help to see commands, /exit or Ctrl+C to quit.");
  console.log(`${DIM}Can read files/directories in the current folder when a question needs it — you'll see a "→" line when it does.${RESET}\n`);

  for (;;) {
    safePrompt(rl);
    const line = await nextLine();
    if (line === null) {
      break;
    }

    const trimmed = line.trim();
    if (!trimmed) {
      continue;
    }

    if (trimmed.startsWith("/")) {
      const shouldExit = await handleSlashCommand(trimmed, session, nextLine);
      if (shouldExit) {
        break;
      }
      continue;
    }

    if (!session.apiKey) {
      session.apiKey = await ensureApiKey(session, nextLine);
      if (!session.apiKey) {
        console.log("Still no API key — message not sent.\n");
        continue;
      }
    }

    session.messages.push({ role: "user", content: trimmed });
    await runAgenticTurn(session);
  }

  rl.close();
  console.log("\nBye.");
  process.exit(0);
}

async function main() {
  const args = process.argv.slice(2);
  if (args.includes("--help") || args.includes("-h")) {
    printHelp();
    return;
  }
  if (args.includes("--set-key")) {
    // Kept as a scriptable entry point that exits immediately after; the
    // in-session /set-key command is the normal way to do this now. This is
    // a standalone readline instance used once and closed, so a plain
    // rl.question() is fine here — nothing else is listening for "line".
    const rl = readline.createInterface({ input: process.stdin, output: process.stdout });
    const key = (await new Promise((resolve) => rl.question("Enter your Yolo-Auto API key: ", resolve))).trim();
    rl.close();
    if (!key) {
      console.log("No key entered — nothing saved.");
      return;
    }
    saveConfig({ ...loadConfig(), apiKey: key });
    console.log(`Saved to ${CONFIG_FILE}`);
    return;
  }
  await chat();
}

main();
