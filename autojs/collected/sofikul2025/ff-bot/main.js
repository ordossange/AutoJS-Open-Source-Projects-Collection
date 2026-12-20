"ui";
"use strict";
// ============================================================
// FreeFire Bot — main entry.
// State machine: idle → lobby → plane → landing → play → dead.
// Threads: capture (vision), movement (input), combat.
// Controls:
//   volume_down        pause / resume
//   volume_up          toggle "in match" (manual override)
//   tap the overlay    stop the bot
// ============================================================

const cfg = require("./config.js");
const state = require("./state.js");
const vision = require("./lib/vision.js");
const input = require("./lib/input.js");
const minimap = require("./lib/minimap.js");
const loot = require("./lib/loot.js");
const combat = require("./lib/combat.js");
const settings = require("./lib/settings.js");

// ---------- permissions ----------
auto.waitFor();
let captured = false;
try { captured = requestScreenCapture(false); } catch (e) {}
if (!captured) {
  toast("Screen capture permission denied — grant it and re-run.");
  exit();
}

// ---------- local calibration (optional) ----------
try {
  files.ensureDir(cfg.BASE + "/templates");
  files.ensureDir(cfg.BASE + "/captures");
} catch (e) {}
if (settings.load(cfg)) toast("Calibration + settings loaded");
toast("BASE: " + cfg.BASE);

// ---------- boot sequence (launched at phone boot) ----------
function bootSequence() {
  if (!cfg.boot.autoStart) return;
  toast("Boot mode: waiting " + cfg.boot.graceDelaySec + "s…");
  sleep(cfg.boot.graceDelaySec * 1000);
  if (cfg.boot.launchGame) {
    toast("Boot mode: launching " + cfg.boot.gamePackage);
    try { app.launchPackage(cfg.boot.gamePackage); } catch (e) {
      toast("Could not launch game: " + e);
    }
    sleep(cfg.boot.gameWaitSec * 1000);
  }
  toast("Boot sequence done — starting bot");
}
bootSequence();

// ---------- key controls ----------
events.observeKey();
try {
  events.setKeyInterceptionEnabled("volume_down", true);
  events.setKeyInterceptionEnabled("volume_up", true);
} catch (e) {}

events.onKeyDown("volume_down", function () {
  state.paused = !state.paused;
  toast(state.paused ? "Paused" : "Resumed");
});
events.onKeyDown("volume_up", function () {
  state.inGame = !state.inGame;
  state.setPhase(state.inGame ? "play" : "idle");
  toast(state.inGame ? "Marked in-match" : "Marked out of match");
});

// ---------- floating status overlay ----------
const wnd = floaty.window(
  ui.layout(
    "vertical",
    '<text id="title" text="FreeFire Bot" textColor="#00e676" textSize="14sp" bg="#80000000" padding="6"/>',
    '<horizontal>' +
      '<text id="status" text="starting" textColor="#ffffff" textSize="12sp" bg="#80000000" padding="6" layout_weight="1"/>' +
      '<text id="gear" text="⚙" textColor="#00e676" textSize="16sp" bg="#80000000" padding="6"/>' +
    '</horizontal>'
  )
);
wnd.setPosition(40, 120);
wnd.setSize(240, -2);
wnd.status.click(function () {
  toast("Stopping bot…");
  state.running = false;
});
wnd.gear.click(function () {
  settings.openPanel(cfg);
});
function setStatus(s) {
  state.lastStatus = s;
  ui.run(function () { wnd.status.setText(s); });
}
state.setPhase("idle");

// ---------- threads ----------
input.startMovement();
vision.startCapture();
combat.start();

// ---------- helpers ----------
// Has the user captured a jump.png template? If yes, the bot can
// *detect* the plane and know the match actually started.
const hasJumpTemplate = (function () {
  try { return files.exists(cfg.BASE + "/templates/jump.png"); } catch (e) { return false; }
})();

const lobby = { stepIdx: 0, stepAt: 0, lastTapAt: 0 };
function lobbyReset() {
  lobby.stepIdx = 0;
  lobby.stepAt = Date.now();
  lobby.lastTapAt = Date.now();
}

// Walks the calibrated lobby taps (mode → ready → confirm) until the
// plane is detected, retrying the last step if matchmaking stalls.
function lobbyTick(img, W, H) {
  // Match started → the plane's Jump button is on screen.
  if (hasJumpTemplate && vision.findTemplate(img, cfg.BASE + "/templates/jump.png", { threshold: 0.8 })) {
    setStatus("plane detected — waiting to jump");
    state.setPhase("plane");
    return;
  }

  const steps = cfg.lobby.steps;
  if (steps.length === 0) {
    // Legacy fallback: single start-button tap + blind wait.
    if (cfg.layout.startX > 0 && cfg.layout.startY > 0) {
      if (Date.now() - lobby.stepAt > 7000) {
        input.tapJittered(cfg.layout.startX * W, cfg.layout.startY * H);
        lobby.stepAt = Date.now();
        setStatus("lobby: tapping start");
      } else {
        setStatus("lobby: starting match");
      }
      if (Date.now() - state.phaseAt > cfg.lobby.fallbackWaitMs) {
        setStatus("plane");
        state.setPhase("plane");
      }
    } else {
      setStatus("lobby: nothing configured — volume_up to mark in-match");
    }
    return;
  }

  // Multi-step flow.
  if (lobby.stepIdx < steps.length) {
    const s = steps[lobby.stepIdx];
    if (Date.now() - lobby.stepAt >= s.delayMs) {
      input.tapJittered(s.x * W, s.y * H);
      lobby.stepAt = Date.now();
      lobby.lastTapAt = Date.now();
      lobby.stepIdx++;
      setStatus("lobby step " + lobby.stepIdx + "/" + steps.length);
    } else {
      const left = Math.max(0, Math.round((s.delayMs - (Date.now() - lobby.stepAt)) / 1000));
      setStatus("lobby — step " + (lobby.stepIdx + 1) + " in " + left + "s");
    }
    return;
  }

  // All steps tapped — waiting for the match to start.
  if (hasJumpTemplate) {
    if (Date.now() - lobby.lastTapAt > cfg.lobby.retryMs) {
      const s = steps[steps.length - 1];
      input.tapJittered(s.x * W, s.y * H);
      lobby.lastTapAt = Date.now();
      setStatus("matchmaking… retrying start");
    } else {
      setStatus("matchmaking…");
    }
  } else if (Date.now() - lobby.lastTapAt > cfg.lobby.fallbackWaitMs) {
    setStatus("plane");
    state.setPhase("plane");
  }
}

function handleDeath(img) {
  const tpl = vision.findTemplate(img, cfg.BASE + "/templates/death.png", { threshold: 0.8 });
  if (tpl) {
    setStatus("dead — exiting");
    state.setPhase("dead");
    return true;
  }
  return false;
}

// ---------- main loop ----------
setInterval(function () {
  if (!state.running) { exit(); return; }
  const img = state.frame;
  if (!img) return;
  input.setScreen(state.frameW, state.frameH);

  if (state.paused) { setStatus("paused"); return; }

  switch (state.phase) {
    case "idle": {
      state.moveDir = null;
      if (cfg.lobby.enabled && (cfg.lobby.steps.length > 0 || cfg.layout.startX > 0)) {
        lobbyReset();
        state.setPhase("lobby");
      } else {
        setStatus("idle — volume_up when match starts");
      }
      break;
    }

    case "lobby": {
      state.inGame = true;
      lobbyTick(img, state.frameW, state.frameH);
      break;
    }

    case "plane": {
      const elapsed = Date.now() - state.phaseAt;
      if (elapsed >= cfg.bot.jumpDelaySec * 1000) {
        input.tapJittered(cfg.layout.jumpX * state.frameW, cfg.layout.jumpY * state.frameH);
        setStatus("jumped — landing");
        state.setPhase("landing");
      } else {
        const left = Math.max(0, Math.round(cfg.bot.jumpDelaySec - elapsed / 1000));
        setStatus("plane — jumping in " + left + "s");
      }
      break;
    }

    case "landing": {
      state.moveDir = cfg.bot.glideToCenter ? 0 : null;
      const grounded = vision.findTemplate(img, cfg.BASE + "/templates/ground.png", { threshold: 0.8 });
      if (grounded || Date.now() - state.phaseAt > 15000) {
        state.moveDir = null;
        setStatus("play");
        state.setPhase("play");
      } else {
        setStatus("parachuting");
      }
      break;
    }

    case "play": {
      if (!state.inGame) { state.moveDir = null; state.setPhase("idle"); break; }
      if (handleDeath(img)) break;

      const mm = minimap.readMinimap(img);

      if (mm.redZone && cfg.bot.avoidRedZone) {
        state.moveDir = null;
        setStatus("red zone — holding");
        break;
      }

      // Loot first (combat thread overrides with firing when an enemy is near).
      let lootTarget = null;
      if (cfg.bot.loot) lootTarget = loot.findLoot(img);
      if (lootTarget && Date.now() - combat.combat.lastEnemyAt > 600) {
        state.moveDir = null;
        input.tapJittered(lootTarget.x, lootTarget.y);
        setStatus("looting");
        sleep(250 + Math.round(Math.random() * 200));
        break;
      }

      if (combat.combat.firing) {
        state.moveDir = null;
        setStatus("firing");
        break;
      }

      if (cfg.bot.mode === "auto" && cfg.bot.moveToZone) {
        state.moveDir = minimap.desiredMoveDir(mm);
        setStatus(mm.insideZone ? "roaming (inside zone)" : "moving to zone");
      } else {
        state.moveDir = null;
        setStatus("play (nav off)");
      }
      break;
    }

    case "dead": {
      state.moveDir = null;
      if (cfg.layout.exitX > 0 && cfg.layout.exitY > 0 && Date.now() - state.phaseAt > 3000) {
        input.tapJittered(cfg.layout.exitX * state.frameW, cfg.layout.exitY * state.frameH);
        setStatus("exiting to lobby");
        sleep(4000);
        state.inGame = false;
        state.setPhase("lobby");
      } else if (Date.now() - state.phaseAt > 60000) {
        setStatus("stopped — no exit coords configured");
        state.running = false;
      }
      break;
    }
  }
}, Math.max(60, 1000 / cfg.bot.fps));

// ---------- cleanup ----------
events.on("exit", function () {
  try { input.stopMovement(); } catch (e) {}
  try { settings.closePanel(); } catch (e) {}
  try { wnd.close(); } catch (e) {}
  toast("Bot exited");
});