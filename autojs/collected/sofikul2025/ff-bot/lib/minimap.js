"use strict";
// ============================================================
// Minimap analysis. Free Fire's minimap is north-up:
//   - the player is a small white arrow near the center,
//   - the safe zone is drawn in blue/white,
//   - the red zone is drawn in red.
// We sample pixels on rings around the minimap center and derive:
//   heading    → direction the player arrow points (camera facing)
//   zoneDir    → direction to the safe zone (null when inside it)
//   insideZone → true when blue surrounds the player on the ring
//   redZone    → true when red shading is visible
// Angles: 0 = screen up, increasing clockwise (screen y grows down).
// ============================================================

const cfg = require("../config.js");
const vision = require("./vision.js");

function angleOf(dx, dy) { return Math.atan2(dx, -dy); }
function normAngle(a) {
  while (a > Math.PI) a -= 2 * Math.PI;
  while (a < -Math.PI) a += 2 * Math.PI;
  return a;
}

function readMinimap(img) {
  const W = img.getWidth(), H = img.getHeight();
  const cx = cfg.layout.mapX * W, cy = cfg.layout.mapY * H;
  const R = Math.max(20, cfg.layout.mapR * W);
  const step = Math.max(3, Math.round(R / 30));

  // --- player heading: bright white pixels in the inner annulus ---
  let hsx = 0, hsy = 0, hn = 0;
  for (let a = 0; a < 2 * Math.PI; a += 0.12) {
    for (let r = R * 0.15; r <= R * 0.45; r += step) {
      const x = cx + r * Math.cos(a), y = cy + r * Math.sin(a);
      const t = vision.channels(vision.px(img, x, y));
      if (t.r > 235 && t.g > 235 && t.b > 235) { hsx += x; hsy += y; hn++; }
    }
  }
  const heading = hn >= 3 ? angleOf(hsx / hn - cx, hsy / hn - cy) : null;

  // --- zone: blue-ish pixels in the outer annulus, bucketed by angle ---
  const buckets = 24;
  const blueIn = new Array(buckets).fill(0);
  const blueTot = new Array(buckets).fill(0);
  for (let b = 0; b < buckets; b++) {
    const a0 = (b / buckets) * 2 * Math.PI;
    const a1 = ((b + 1) / buckets) * 2 * Math.PI;
    for (let r = R * 0.55; r <= R * 0.92; r += step) {
      for (let a = a0; a < a1; a += 0.05) {
        const x = cx + r * Math.cos(a), y = cy + r * Math.sin(a);
        blueTot[b]++;
        if (vision.isBlueish(vision.px(img, x, y))) blueIn[b]++;
      }
    }
  }
  let filled = 0;
  for (let b = 0; b < buckets; b++) {
    if (blueTot[b] > 0 && blueIn[b] / blueTot[b] > 0.35) filled++;
  }
  const insideZone = filled >= Math.ceil(buckets * 0.6);

  let zoneDir = null;
  if (!insideZone) {
    // Circular mean of the buckets weighted by blue coverage.
    let sx = 0, sy = 0, sw = 0;
    for (let b = 0; b < buckets; b++) {
      const wgt = blueTot[b] > 0 ? blueIn[b] / blueTot[b] : 0;
      if (wgt <= 0.15) continue;
      const a = (b + 0.5) * (2 * Math.PI / buckets);
      sx += Math.cos(a) * wgt;
      sy += Math.sin(a) * wgt;
      sw += wgt;
    }
    if (sw > 0.5) zoneDir = angleOf(sx, sy);
  }

  // --- red zone ---
  let redZone = false;
  outer:
  for (let a = 0; a < 2 * Math.PI; a += 0.25) {
    for (let r = R * 0.3; r <= R * 0.9; r += step * 2) {
      const x = cx + r * Math.cos(a), y = cy + r * Math.sin(a);
      if (vision.isReddish(vision.px(img, x, y))) { redZone = true; break outer; }
    }
  }

  return { heading, zoneDir, insideZone, redZone };
}

// Joystick direction to reach the zone: rotate the zone direction by
// the player's heading, since the joystick is relative to the camera.
function desiredMoveDir(mm) {
  if (!mm.zoneDir) return 0;                       // inside/unknown → go straight
  if (mm.heading === null) return mm.zoneDir;      // no heading → raw direction
  return normAngle(mm.zoneDir - mm.heading);
}

module.exports = { readMinimap, desiredMoveDir, normAngle, angleOf };