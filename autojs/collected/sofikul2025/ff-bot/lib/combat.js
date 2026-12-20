"use strict";
// ============================================================
// Combat. Runs in its own thread: every few frames it looks for
// enemies, nudges the camera toward them, and holds the fire
// button once the target is roughly centered.
//
// Enemy detection is two-layered:
//   1. Template match against templates/enemy_tag.png — a crop of
//      an enemy name tag / health bar you capture yourself
//      (strongly recommended, much more reliable).
//   2. Fallback: red health-bar pixels in a band above screen center.
//      The red out-of-zone overlay is filtered out first.
// ============================================================

const cfg = require("../config.js");
const state = require("../state.js");
const vision = require("./vision.js");
const input = require("./input.js");

const combat = { lastEnemyAt: 0, firing: false };

function scanBand(img) {
  const W = img.getWidth(), H = img.getHeight();
  const y0 = Math.round(H * 0.28), y1 = Math.round(H * 0.45);
  const step = Math.max(4, cfg.bot.scanStep);
  let sx = 0, sy = 0, n = 0;
  for (let y = y0; y <= y1; y += step) {
    for (let x = 0; x < W; x += step) {
      if (vision.isRedBar(vision.px(img, x, y))) { sx += x; sy += y; n++; }
    }
  }
  if (n < 3) return null;
  return { x: sx / n, y: sy / n, n: n };
}

function findEnemy(img) {
  const W = img.getWidth(), H = img.getHeight();
  const tpl = vision.findTemplate(img, cfg.BASE + "/templates/enemy_tag.png", {
    region: [0, Math.round(H * 0.25), W, Math.round(H * 0.35)],
    threshold: 0.75,
  });
  if (tpl) return { x: tpl.x + 30, y: tpl.y };
  return scanBand(img);
}

// True when the whole screen is tinted red (player is outside the
// safe zone). We skip combat then, so the red overlay is not read
// as a giant enemy.
function screenRedTinted(img) {
  const W = img.getWidth(), H = img.getHeight();
  const corners = [
    [W * 0.05, H * 0.08], [W * 0.95, H * 0.08],
    [W * 0.05, H * 0.92], [W * 0.95, H * 0.92],
  ];
  let hit = 0;
  for (let i = 0; i < corners.length; i++) {
    const t = vision.channels(vision.px(img, corners[i][0], corners[i][1]));
    if (t.r - Math.max(t.g, t.b) > 50) hit++;
  }
  return hit >= 3;
}

function start() {
  threads.start(function () {
    while (state.running) {
      if (!state.inGame || state.paused || state.phase !== "play" || !cfg.bot.combat) {
        combat.firing = false;
        sleep(150);
        continue;
      }
      const img = state.frame;
      if (!img) { sleep(60); continue; }
      if (screenRedTinted(img)) { combat.firing = false; sleep(200); continue; }

      const target = findEnemy(img);
      if (target) {
        combat.lastEnemyAt = Date.now();
        const W = img.getWidth(), H = img.getHeight();
        const dx = target.x - W / 2, dy = target.y - H / 2;
        if (Math.abs(dx) > 24 || Math.abs(dy) > 30) {
          combat.firing = false;
          input.aimSwipe(dx * cfg.bot.combatSens, dy * cfg.bot.combatSens);
          sleep(30);
        } else {
          combat.firing = true;
          input.fire();
          sleep(80 + Math.round(Math.random() * 120));
        }
      } else {
        combat.firing = false;
        sleep(60);
      }
    }
  });
}

module.exports = { start, findEnemy, combat };