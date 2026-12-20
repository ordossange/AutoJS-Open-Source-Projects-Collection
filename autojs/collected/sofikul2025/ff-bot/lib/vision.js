"use strict";
// ============================================================
// Vision: continuous screen capture + color/template helpers.
// One thread captures frames and publishes them to state.frame.
// A 3-slot ring buffer keeps readers safe from immediate recycle.
// ============================================================

const cfg = require("../config.js");
const state = require("../state.js");

let idx = 0;
const ring = [null, null, null];

function startCapture() {
  threads.start(function () {
    while (state.running) {
      let img = null;
      try { img = captureScreen(); } catch (e) { img = null; }
      if (img) {
        const old = ring[idx];
        if (old) { try { old.recycle(); } catch (e) {} }
        ring[idx] = img;
        state.frame = img;
        state.frameW = img.getWidth();
        state.frameH = img.getHeight();
        idx = (idx + 1) % 3;
      }
      sleep(Math.max(40, 1000 / Math.max(1, cfg.bot.fps)));
    }
  });
}

function channels(c) {
  return { r: (c >> 16) & 0xff, g: (c >> 8) & 0xff, b: c & 0xff, a: (c >> 24) & 0xff };
}

function px(img, x, y) {
  try { return images.pixel(img, Math.round(x), Math.round(y)); } catch (e) { return 0; }
}

function inRect(img, x, y) {
  return x >= 0 && y >= 0 && x < img.getWidth() && y < img.getHeight();
}

// --- color predicates (thresholds live in cfg.colors) ---
function isBright(c, min) {
  const t = channels(c);
  return t.r > min && t.g > min && t.b > min;
}
function isBlueish(c) {
  const t = channels(c);
  return t.b > t.r + cfg.colors.zoneDelta && t.b > t.g + cfg.colors.zoneDelta / 2
      && t.b > cfg.colors.zoneBlueFloor;
}
function isReddish(c) {
  const t = channels(c);
  return t.r > cfg.colors.redZoneR && t.g < cfg.colors.redZoneG && t.b < cfg.colors.redZoneB;
}
function isRedBar(c) {
  const t = channels(c);
  return t.r > cfg.colors.enemyR && t.g < cfg.colors.enemyG && t.b < cfg.colors.enemyB
      && (t.r - Math.max(t.g, t.b)) > cfg.colors.enemyMinDelta;
}

// Single-color search inside a rectangle. Returns Point|null.
function findColorRegion(img, color, x0, y0, x1, y1, threshold) {
  x0 = Math.max(0, Math.round(x0)); y0 = Math.max(0, Math.round(y0));
  x1 = Math.min(img.getWidth() - 1, Math.round(x1));
  y1 = Math.min(img.getHeight() - 1, Math.round(y1));
  if (x1 <= x0 || y1 <= y0) return null;
  try {
    return images.findColor(img, color, {
      region: [x0, y0, x1 - x0, y1 - y0],
      threshold: threshold || 8,
    });
  } catch (e) { return null; }
}

// Template match with a cache (reads each template file only once).
// opts: { region: [x,y,w,h], threshold: 0..1 similarity }
function findTemplate(img, path, opts) {
  let tpl = undefined;
  try {
    tpl = this.__tplCache && this.__tplCache[path];
  } catch (e) {}
  if (tpl === undefined) {
    try { tpl = images.read(path); } catch (e) { tpl = null; }
    if (!this.__tplCache) this.__tplCache = {};
    this.__tplCache[path] = tpl;
  }
  if (!tpl) return null;
  const options = { threshold: (opts && opts.threshold) || 0.8 };
  if (opts && opts.region) options.region = opts.region;
  try { return images.findImage(img, tpl, options); } catch (e) { return null; }
}

// Weighted centroid of pixels matching a predicate, sampled at `step`.
// Returns {x, y, n} or null if fewer than `minN` hits.
function scanCentroid(img, x0, y0, x1, y1, pred, step, minN) {
  let sx = 0, sy = 0, n = 0;
  step = Math.max(2, step || 4);
  for (let y = Math.max(0, y0); y <= y1; y += step) {
    for (let x = Math.max(0, x0); x <= x1; x += step) {
      if (pred(px(img, x, y))) { sx += x; sy += y; n++; }
    }
  }
  if (n < (minN || 2)) return null;
  return { x: sx / n, y: sy / n, n: n };
}

module.exports = {
  startCapture, channels, px, inRect,
  isBright, isBlueish, isReddish, isRedBar,
  findColorRegion, findTemplate, scanCentroid,
};