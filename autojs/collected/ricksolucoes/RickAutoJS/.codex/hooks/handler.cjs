"use strict";
// Lifecycle metadata, allowlisted delegation parameters and coarse terminal hints only. No prompts, command text, tool messages, credentials or transcript content.
const fs = require("node:fs");
const path = require("node:path");
const crypto = require("node:crypto");
const events = new Set(["SessionStart","UserPromptSubmit","SubagentStart","SubagentStop","PreToolUse","PostToolUse","PermissionRequest","Stop","SessionEnd","Interrupt","PostModelRequest"]);
try {
  const input = JSON.parse(fs.readFileSync(0, "utf8"));
  if (!input || !events.has(input.hook_event_name) || typeof input.session_id !== "string") throw Error("Evento ou sessão inválida");
  const record = { hook_event_name: input.hook_event_name, recorded_at: new Date().toISOString() };
  for (const key of ["session_id","turn_id","agent_id","agent_type","tool_name","tool_use_id","permission_mode","model","status"]) {
    if (typeof input[key] === "string") record[key] = input[key];
  }
  // Observation only: these are submitted arguments, not proof of successful spawning.
  const spawnNames = new Set(["collaborationspawn_agent", "spawn_agent", "collaboration.spawn_agent"]);
  if (["PreToolUse", "PostToolUse"].includes(input.hook_event_name) && spawnNames.has(input.tool_name)) {
    const args = input.tool_input;
    const meta = {};
    record.delegation = meta;
    if (!args || typeof args !== "object" || Array.isArray(args)) {
      meta.input_status = "unavailable";
    } else {
      meta.input_status = "observed";
      const own = key => Object.prototype.hasOwnProperty.call(args, key);
      // Only enumerated values; never copy malformed/free-text arguments.
      if (!own("fork_turns")) meta.fork_turns_status = "omitted";
      else if (args.fork_turns === null) meta.fork_turns_status = "null";
      else if (typeof args.fork_turns === "string") {
        const value = args.fork_turns.trim().toLowerCase();
        if (value === "none" || value === "all") {
          meta.fork_turns = value;
          meta.fork_turns_status = "explicit";
        } else if (value === "") meta.fork_turns_status = "empty";
        else if (/^\+?0*[1-9][0-9]*$/.test(value)) meta.fork_turns_status = "legacy_positive_candidate";
        else meta.fork_turns_status = "invalid_or_redacted";
      } else meta.fork_turns_status = "invalid_or_redacted";
      if (own("fork_context")) {
        if (typeof args.fork_context === "boolean") meta.fork_context = args.fork_context;
        else meta.fork_context_status = "invalid_or_null";
      }
      // Task names are user/model supplied. Only exact local profile identifiers
      // are safe to retain here; arbitrary names may contain sensitive data.
      let roles;
      try {
        roles = new Set(fs.readdirSync(path.resolve(__dirname, "..", "agents"), {withFileTypes:true})
          .filter(entry => entry.isFile() && /^[a-z][a-z0-9_]*\.toml$/.test(entry.name))
          .map(entry => entry.name.slice(0, -5)));
      } catch { roles = new Set(); }
      for (const key of ["agent_type", "task_name"]) {
        if (!own(key)) meta[key + "_status"] = "omitted";
        else if (typeof args[key] === "string" && roles.has(args[key])) {
          meta[key] = args[key];
          meta[key + "_status"] = "observed";
        } else meta[key + "_status"] = "redacted_or_unknown";
      }
    }
  }
  // Bash is the canonical hook name for shell/exec_command, including Windows.
  // Lexical hints only: do not parse, execute, hash or persist command text.
  // No inferred permission, side effects, success or necessity from these hints.
  if (["PreToolUse", "PostToolUse", "PermissionRequest"].includes(input.hook_event_name) && input.tool_name === "Bash") {
    const args = input.tool_input;
    const meta = {};
    record.terminal = meta;
    if (!args || typeof args !== "object" || Array.isArray(args)) {
      meta.input_status = "unavailable";
    } else if (!Object.prototype.hasOwnProperty.call(args, "command")) {
      meta.input_status = "omitted";
    } else if (typeof args.command !== "string") {
      meta.input_status = "invalid_or_redacted";
    } else if (!args.command.trim()) {
      meta.input_status = "empty";
    } else {
      meta.input_status = "observed";
      const command = args.command.trim();
      // Fixed enums only; match a literal leading token, not arbitrary executable names.
      const leading = /^([a-z][a-z0-9_-]*(?:\.exe)?)(?=\s|$)/i.exec(command);
      const word = leading ? leading[1].toLowerCase().replace(/\.exe$/, "") : "";
      const families = [
        ["location", new Set(["pwd", "get-location", "cd", "set-location"])],
        ["list", new Set(["ls", "dir", "get-childitem", "find", "tree"])],
        ["read_or_search", new Set(["cat", "type", "get-content", "head", "tail", "sed", "grep", "rg", "select-string", "more", "less", "findstr", "test-path", "get-item"])],
        ["git", new Set(["git"])],
        ["runtime_or_script", new Set(["node", "python", "python3", "py", "deno", "bun", "ruby", "perl"])],
        ["package_or_build", new Set(["npm", "pnpm", "npx", "yarn", "cargo", "dotnet", "make", "tsc", "vitest", "pytest"])],
        ["shell_wrapper", new Set(["bash", "sh", "zsh", "pwsh", "powershell", "cmd"])],
        ["network_client", new Set(["curl", "wget", "invoke-webrequest", "invoke-restmethod"])],
        ["file_operation", new Set(["cp", "copy", "copy-item", "mv", "move-item", "rm", "remove-item", "mkdir", "new-item", "set-content", "add-content", "out-file", "touch", "del"])],
      ];
      meta.leading_family = families.find(([, names]) => names.has(word))?.[0] || "other_or_unparsed";
      if (meta.leading_family === "git") {
        const sub = /^git(?:\.exe)?\s+(status|rev-parse|diff|log|show|ls-files|branch|config)(?=\s|$)/i.exec(command);
        meta.git_hint = sub ? sub[1].toLowerCase() : "other_or_unparsed";
      }
      // Fixed public filenames/directory markers, never actual paths. May occur in quoted data.
      const hints = [
        ["project_instructions", /(?:^|[\s'"/\\])AGENTS\.md(?=$|[\s'";|&<>])/i],
        ["agent_profiles", /(?:^|[\s'"/\\])\.codex[/\\]agents(?=$|[\s'"/\\;|&<>])/i],
        ["skills", /(?:^|[\s'"/\\])(?:\.agents[/\\]skills|SKILL\.md)(?=$|[\s'"/\\;|&<>])/i],
        ["project_config", /(?:^|[\s'"/\\])\.codex[/\\](?:config\.toml|hooks\.json)(?=$|[\s'";|&<>])/i],
        ["plan", /(?:^|[\s'"/\\])PLANS\.md(?=$|[\s'";|&<>])/i],
        ["dependency_manifest", /(?:^|[\s'"/\\])(?:package\.json|pnpm-lock\.yaml|package-lock\.json|yarn\.lock|pnpm-workspace\.yaml)(?=$|[\s'";|&<>])/i],
        ["hook_events", /(?:^|[\s'"/\\])\.codex[/\\]hook-events(?=$|[\s'"/\\;|&<>])/i],
      ];
      meta.reference_hints = hints.filter(([, pattern]) => pattern.test(command)).map(([name]) => name);
      meta.compound_or_redirection_hint = /[;&|<>\r\n`]|\$\(/.test(command);
    }
  }
  // Copy only numeric, nonnegative token counters; never errors or model content.
  if (input.hook_event_name === "PostModelRequest" && input.token_usage && typeof input.token_usage === "object") {
    const usage = Object.fromEntries(Object.entries(input.token_usage).filter(([key,value]) => /^[a-z_]+$/i.test(key) && Number.isSafeInteger(value) && value >= 0));
    if (Object.keys(usage).length) record.token_usage = usage;
  }
  const dir = path.resolve(__dirname, "..", "hook-events");
  fs.mkdirSync(dir, { recursive: true, mode: 0o700 });
  if (fs.lstatSync(dir).isSymbolicLink() || !fs.statSync(dir).isDirectory()) throw Error("Diretório de eventos inválido");
  // Unique file per event avoids concurrent writes to the same file. Logs are not tamper-proof.
  fs.writeFileSync(path.join(dir, crypto.randomUUID() + ".json"), JSON.stringify(record) + "\n", { flag: "wx", mode: 0o600 });
  // Exit 0 with empty stdout: no override of native approval or tool behavior.
} catch (error) {
  process.stderr.write("Falha no registro do evento Codex.\n");
  process.exitCode = 1;
}
