"use strict";
// ============================================================
// Live settings: floating tuning panel + persistence.
//
// The panel mutates the shared cfg object directly, so combat,
// loot and minimap threads pick up changes on the next frame —
// that is what makes tuning "live". Changes are saved to
// config.local.json as DIFFS against the built-in defaults
// (only what you actually changed), keeping the file readable.
// ============================================================

const cfg = require("../config.js");

// Snapshot of the pristine defaults BEFORE any overrides are applied.
// Used for both "Reset defaults" and diff-based saving.
const DEFAULTS = JSON.parse(JSON.stringify(cfg));

// ---------- persistence ----------

function diff(cur, base) {
  const out = {};
  for (const k in base) {
    if (cur[k] !== base[k]) out[k] = cur[k];
  }
  for (const k in cur) {
    if (!(k in base) && cur[k] !== undefined) out[k] = cur[k];
  }
  return out;
}

// Applies layout, lobby and settings overrides from config.local.json.
// Returns true when a file was found and parsed.
function load(cfg) {
  let m = null;
  try { m = JSON.parse(files.read(cfg.BASE + "/config.local.json")); } catch (e) {}
  if (!m) return false;
  if (m.layout) Object.assign(cfg.layout, m.layout);
  if (m.lobby) {
    if (Array.isArray(m.lobby.steps) && m.lobby.steps.length) cfg.lobby.steps = m.lobby.steps;
    if (typeof m.lobby.enabled === "boolean") cfg.lobby.enabled = m.lobby.enabled;
  }
  if (m.settings) {
    if (m.settings.bot) Object.assign(cfg.bot, m.settings.bot);
    if (m.settings.colors) Object.assign(cfg.colors, m.settings.colors);
    if (m.settings.boot) Object.assign(cfg.boot, m.settings.boot);
  }
  return true;
}

// Writes layout + lobby + settings diffs. Also used by the
// calibration tool, so re-calibrating never wipes your tuning.
function save(cfg) {
  const out = {
    layout: cfg.layout,
    lobby: { steps: cfg.lobby.steps, enabled: cfg.lobby.enabled },
    settings: {
      bot: diff(cfg.bot, DEFAULTS.bot),
      colors: diff(cfg.colors, DEFAULTS.colors),
      boot: diff(cfg.boot, DEFAULTS.boot),
    },
  };
  try {
    files.ensureDir(cfg.BASE);
    files.write(cfg.BASE + "/config.local.json", JSON.stringify(out, null, 2));
    return true;
  } catch (e) {
    return false;
  }
}

// ---------- panel definitions ----------

const DETECTION = [
  { id: "lootBright", path: ["colors", "lootMinBright"], min: 150, max: 255, step: 1, label: "Loot glow brightness" },
  { id: "lootSpread", path: ["colors", "lootMaxSpread"], min: 10, max: 120, step: 1, label: "Loot color spread" },
  { id: "enemyDelta", path: ["colors", "enemyMinDelta"], min: 40, max: 200, step: 1, label: "Enemy red strength" },
  { id: "zoneFloor", path: ["colors", "zoneBlueFloor"], min: 40, max: 220, step: 1, label: "Zone blue floor" },
  { id: "zoneDelta", path: ["colors", "zoneDelta"], min: 5, max: 80, step: 1, label: "Zone blue margin" },
];

const BOT = [
  { id: "fps", path: ["bot", "fps"], min: 1, max: 10, step: 1, label: "Analyzed frames / sec" },
  { id: "scanStep", path: ["bot", "scanStep"], min: 2, max: 10, step: 1, label: "Scan pixel step" },
  { id: "sens", path: ["bot", "combatSens"], min: 0, max: 15, step: 1, label: "Aim sensitivity", scale: 0.01, fmt: function (v) { return v.toFixed(2); } },
  { id: "fireMs", path: ["bot", "fireHoldMs"], min: 100, max: 500, step: 20, label: "Fire hold (ms)" },
  { id: "jumpSec", path: ["bot", "jumpDelaySec"], min: 0, max: 60, step: 1, label: "Jump delay (s)" },
];

const BOOT = [
  { id: "bootGrace", path: ["boot", "graceDelaySec"], min: 0, max: 120, step: 5, label: "Boot grace delay (s)" },
  { id: "bootWait", path: ["boot", "gameWaitSec"], min: 5, max: 90, step: 5, label: "Wait after FF launch (s)" },
];

const TOGGLES = [
  { id: "loot", path: ["bot", "loot"], label: "Loot items" },
  { id: "combat", path: ["bot", "combat"], label: "Combat (auto-aim / fire)" },
  { id: "zone", path: ["bot", "moveToZone"], label: "Move to safe zone" },
  { id: "redzone", path: ["bot", "avoidRedZone"], label: "Avoid red zone" },
  { id: "glide", path: ["bot", "glideToCenter"], label: "Glide forward when landing" },
  { id: "autostart", path: ["lobby", "enabled"], label: "Auto-start matches" },
  { id: "boot", path: ["boot", "autoStart"], label: "Boot mode (wait → launch FF → play)" },
  { id: "launchGame", path: ["boot", "launchGame"], label: "Launch Free Fire on start" },
];

function getVal(cfg, path) {
  return path.reduce(function (o, k) { return o ? o[k] : undefined; }, cfg);
}
function setVal(cfg, path, v) {
  const last = path[path.length - 1];
  const o = path.slice(0, -1).reduce(function (acc, k) { return acc[k]; }, cfg);
  o[last] = v;
}

// ---------- floating panel ----------

let panel = null;

function openPanel(cfg) {
  if (panel) return; // only one panel at a time

  const xml =
    '<vertical bg="#e6141c22">' +
      '<text text="FreeFire Bot — Live Settings" textColor="#00e676" textSize="15sp" bg="#90000000" padding="8"/>' +
      '<text text="Changes apply instantly · saved to config.local.json" textColor="#8b949e" textSize="11sp" bg="#90000000" padding="4 8"/>' +
      '<scroll w="*" h="0" layout_weight="1">' +
        '<vertical id="content" padding="6">' +
        '</vertical>' +
      '</scroll>' +
      '<horizontal padding="6">' +
        '<button id="btn_reset" text="Reset defaults" textSize="13sp" w="0" layout_weight="1"/>' +
        '<button id="btn_close" text="Close" textSize="13sp" w="0" layout_weight="1"/>' +
      '</horizontal>' +
    '</vertical>';

  panel = floaty.window(ui.layout(xml));
  const W = device.width, H = device.height;
  panel.setSize(Math.round(W * 0.94), Math.round(H * 0.85));
  panel.setPosition(Math.round(W * 0.03), Math.round(H * 0.06));

  function V(id) { return panel[id]; }

  function fmtInt(v) { return String(Math.round(v)); }

  function header(t) {
    ui.inflate('<text text="' + t + '" textColor="#4fc3f7" textSize="13sp" bold="true" margin="2 8"/>', V("content"));
  }

  function slider(s) {
    const cur = getVal(cfg, s.path);
    const fmt = s.fmt || fmtInt;
    const prog = Math.round((cur - s.min) / s.step);
    const maxProg = Math.round((s.max - s.min) / s.step);
    const rowXml =
      '<vertical margin="2 4">' +
        '<horizontal>' +
          '<text id="lbl_' + s.id + '" text="' + s.label + '" textColor="#e6edf3" textSize="13sp" layout_weight="1"/>' +
          '<text id="val_' + s.id + '" text="' + fmt(cur) + '" textColor="#00e676" textSize="13sp"/>' +
        '</horizontal>' +
        '<seekbar id="sb_' + s.id + '" max="' + maxProg + '" progress="' + prog + '" w="*"/>' +
      '</vertical>';
    ui.inflate(rowXml, V("content"));
    V("sb_" + s.id).setOnSeekBarChangeListener({
      onProgressChanged: function (sb, p, fromUser) {
        const v = s.min + p * s.step;
        setVal(cfg, s.path, v);
        V("val_" + s.id).setText(fmt(v));
      },
      onStartTrackingTouch: function () {},
      onStopTrackingTouch: function () { save(cfg); },
    });
  }

  function toggle(t) {
    const cur = getVal(cfg, t.path);
    const rowXml =
      '<checkbox id="cb_' + t.id + '" text="' + t.label + '" checked="' + (cur ? "true" : "false") +
      '" textColor="#e6edf3" textSize="13sp" w="*" margin="2 2"/>';
    ui.inflate(rowXml, V("content"));
    V("cb_" + t.id).setOnCheckedChangeListener(function (v, checked) {
      setVal(cfg, t.path, checked);
      save(cfg);
    });
  }

  header("DETECTION");
  DETECTION.forEach(function (s) { slider(s); });
  header("BOT");
  BOT.forEach(function (s) { slider(s); });
  header("BOOT");
  BOOT.forEach(function (s) { slider(s); });
  header("TOGGLES");
  TOGGLES.forEach(function (t) { toggle(t); });

  V("btn_reset").click(function () {
    Object.assign(cfg.bot, JSON.parse(JSON.stringify(DEFAULTS.bot)));
    Object.assign(cfg.colors, JSON.parse(JSON.stringify(DEFAULTS.colors)));
    Object.assign(cfg.boot, JSON.parse(JSON.stringify(DEFAULTS.boot)));
    cfg.lobby.enabled = DEFAULTS.lobby.enabled;
    DETECTION.concat(BOT, BOOT).forEach(function (s) {
      const v = getVal(cfg, s.path);
      V("sb_" + s.id).setProgress(Math.round((v - s.min) / s.step));
      V("val_" + s.id).setText((s.fmt || fmtInt)(v));
    });
    TOGGLES.forEach(function (t) {
      V("cb_" + t.id).setChecked(getVal(cfg, t.path));
    });
    save(cfg);
    toast("Defaults restored");
  });

  V("btn_close").click(function () { closePanel(); });
}

function closePanel() {
  if (panel) {
    try { panel.close(); } catch (e) {}
    panel = null;
  }
}

module.exports = { load, save, openPanel, closePanel };