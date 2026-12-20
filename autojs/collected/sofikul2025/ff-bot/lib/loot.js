"use strict";
// ============================================================
// Loot detection. Items on the ground glow (bright, desaturated
// beams), so we scan the middle of the screen for clusters of
// bright white-ish pixels and return the densest cluster nearest
// the player's view. Works best on Low/Smooth graphics where the
// glow stands out against the terrain.
// ============================================================

const cfg = require("../config.js");
const vision = require("./vision.js");

function findLoot(img) {
  const W = img.getWidth(), H = img.getHeight();
  const x0 = Math.round(W * 0.30), x1 = Math.round(W * 0.70);
  const y0 = Math.round(H * 0.35), y1 = Math.round(H * 0.85);
  const step = Math.max(3, cfg.bot.scanStep);
  const cell = step * 8;
  const cols = Math.floor((x1 - x0) / cell) + 1;
  const rows = Math.floor((y1 - y0) / cell) + 1;
  const grid = new Array(cols * rows).fill(0);
  const minB = cfg.colors.lootMinBright;
  const maxSpread = cfg.colors.lootMaxSpread;

  for (let y = y0; y <= y1; y += step) {
    for (let x = x0; x <= x1; x += step) {
      const t = vision.channels(vision.px(img, x, y));
      if (t.r > minB && t.g > minB && t.b > minB) {
        const spread = Math.max(t.r, t.g, t.b) - Math.min(t.r, t.g, t.b);
        if (spread < maxSpread) {
          const gx = Math.min(cols - 1, Math.floor((x - x0) / cell));
          const gy = Math.min(rows - 1, Math.floor((y - y0) / cell));
          grid[gy * cols + gx]++;
        }
      }
    }
  }

  // Densest cell weighted toward the middle of the screen.
  let best = null, bestScore = -1;
  for (let gy = 0; gy < rows; gy++) {
    for (let gx = 0; gx < cols; gx++) {
      const n = grid[gy * cols + gx];
      if (n < 4) continue;
      const cx = x0 + (gx + 0.5) * cell;
      const cy = y0 + (gy + 0.5) * cell;
      const d = Math.abs(cx - W / 2) + Math.abs(cy - H * 0.55);
      const score = n - d * 0.05;
      if (score > bestScore) { bestScore = score; best = { x: cx, y: cy }; }
    }
  }
  return best;
}

module.exports = { findLoot };