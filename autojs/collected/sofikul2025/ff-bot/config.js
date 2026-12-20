"use strict";
// ============================================================
// FreeFire Bot — configuration
// All layout coordinates are FRACTIONS of screen width/height,
// so the bot adapts to any device resolution. The on-phone
// calibration tool (tools/calibrate.js) writes your measured
// values to <BASE>/config.local.json, which overrides the
// defaults below automatically.
// ============================================================

// Where screenshots, templates and local calibration live on the phone.
// Resolved at runtime so the same code works in the AutoX.js editor AND
// in a packaged standalone APK (storage roots differ per device/Android
// version). Override by editing the return value below.
const BASE = (function () {
  try {
    const sd = files.getSdcardPath();
    if (sd) return sd + "/freefire-bot";
  } catch (e) {}
  return "/sdcard/freefire-bot";
})();

const cfg = {
  BASE: BASE,

  layout: {
    // Virtual joystick center (bottom-left area) and max stick deflection.
    joyX: 0.13, joyY: 0.83, joyMaxR: 0.10,
    // Fire button (bottom-right).
    fireX: 0.90, fireY: 0.87,
    // Jump button (plane / parachute phase, right side).
    jumpX: 0.80, jumpY: 0.72,
    // Minimap center (top-right corner) and radius.
    mapX: 0.925, mapY: 0.075, mapR: 0.075,
    // Pivot point used for camera (aim) swipes — right half of screen.
    aimX: 0.60, aimY: 0.50,
    // Lobby "start match" button. Leave 0,0 to start matches manually
    // (then press volume_up when the match begins).
    startX: 0, startY: 0,
    // "Exit to lobby" button on the death screen. Leave 0,0 to stop after death.
    exitX: 0, exitY: 0,
  },

  lobby: {
    // Auto-start matches from the main lobby.
    enabled: true,
    // Ordered taps to reach matchmaking, filled by tools/calibrate.js.
    // Each entry: { x, y (fractions), delayMs }. Typical flow:
    //   step 1 = mode button (Solo/Duo/Squad), step 2 = start/ready,
    //   step 3 = confirm if your lobby needs one.
    steps: [],
    // If templates/jump.png exists, the bot re-taps the last step when
    // the match hasn't started within this long (ms).
    retryMs: 90000,
    // Without jump.png: how long after the last lobby tap before the
    // bot assumes it is in the plane (ms).
    fallbackWaitMs: 15000,
  },

  boot: {
    // Boot sequence, used when the script is launched at phone boot
    // (registered via AutoX.js's built-in boot auto-start, or a boot
    // launcher). When enabled the bot: waits graceDelaySec, launches
    // Free Fire, waits gameWaitSec, then starts normally.
    autoStart: false,
    graceDelaySec: 20,
    launchGame: true,
    // Free Fire package. Free Fire = com.dts.freefireth,
    // Free Fire MAX = com.dts.freefiremax.
    gamePackage: "com.dts.freefireth",
    gameWaitSec: 25,
  },

  bot: {
    // "auto" = full play loop (loot + navigate + combat).
    // "assist" = combat/loot only, no zone navigation.
    mode: "auto",

    // Seconds after leaving the plane before tapping jump (0 = jump ASAP).
    jumpDelaySec: 8,
    // Hold the joystick forward while parachuting.
    glideToCenter: true,

    loot: true,
    combat: true,
    moveToZone: true,
    avoidRedZone: true,

    // Main loop pace (frames analyzed per second). Lower = slower but
    // more reliable detection; high values may lag on weak phones.
    fps: 5,
    // Pixel step for color scans. Lower = finer but slower.
    scanStep: 5,
    // Aim-correction swipe length multiplier (px per px of target offset).
    combatSens: 0.06,
    // How long each fire-button hold lasts (ms).
    fireHoldMs: 250,
  },

  colors: {
    // Loot glow: pixels brighter than this and with channel spread below
    // lootMaxSpread count as "white glow" (item beams on the ground).
    lootMinBright: 215,
    lootMaxSpread: 45,

    // Enemy health bar / name tag red.
    enemyR: 200, enemyG: 80, enemyB: 80,
    enemyMinDelta: 120,   // require red - max(g,b) above this

    // Red zone shading on the minimap.
    redZoneR: 170, redZoneG: 90, redZoneB: 90,

    // Safe-zone (blue) detection on the minimap.
    zoneBlueFloor: 90,    // blue channel must be above this
    zoneDelta: 20,        // blue must exceed red by this much
  },
};

module.exports = cfg;