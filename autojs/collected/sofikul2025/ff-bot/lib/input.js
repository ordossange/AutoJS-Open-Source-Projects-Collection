"use strict";
// ============================================================
// Input: taps, presses, camera swipes and the virtual joystick.
// A dedicated movement thread holds the joystick in whatever
// direction state.moveDir points, so the main loop never blocks.
// Small random jitter keeps the bot slightly less robotic.
// ============================================================

const cfg = require("../config.js");
const state = require("../state.js");

let W = 640, H = 360;
function setScreen(w, h) { if (w && h) { W = w; H = h; } }
const fx = (v) => Math.round(v * W);
const fy = (v) => Math.round(v * H);
function jit() { return Math.round((Math.random() - 0.5) * 8); }

function joyCenter() {
  return [fx(cfg.layout.joyX) + jit(), fy(cfg.layout.joyY) + jit()];
}
function joyPoint(rad) {
  const r = fx(cfg.layout.joyMaxR);
  const c = joyCenter();
  return [c[0] + Math.cos(rad) * r, c[1] + Math.sin(rad) * r];
}

function tap(x, y) { click(Math.round(x), Math.round(y)); }
function tapJittered(x, y) { click(Math.round(x) + jit(), Math.round(y) + jit()); }

function fire() {
  press(fx(cfg.layout.fireX) + jit(), fy(cfg.layout.fireY) + jit(), cfg.bot.fireHoldMs);
}

// Small camera swipe around the aim pivot. Returns false when the
// correction is too small to bother.
function aimSwipe(dx, dy) {
  const sx = Math.max(-60, Math.min(60, dx));
  const sy = Math.max(-40, Math.min(40, dy));
  if (Math.abs(sx) < 3 && Math.abs(sy) < 3) return false;
  const ax = fx(cfg.layout.aimX), ay = fy(cfg.layout.aimY);
  swipe(ax, ay, ax + sx, ay + sy, 25 + Math.round(Math.random() * 20));
  return true;
}

let moveThread = null;
function startMovement() {
  if (moveThread) return;
  moveThread = threads.start(function () {
    while (state.running) {
      const active = state.inGame
        && (state.phase === "plane" || state.phase === "landing" || state.phase === "play")
        && state.moveDir !== null
        && !state.paused
        && !state.firing;
      if (active) {
        const [x, y] = joyPoint(state.moveDir);
        press(x, y, 130 + Math.round(Math.random() * 30));
        sleep(30 + Math.round(Math.random() * 40));
      } else {
        sleep(120);
      }
    }
  });
}
function stopMovement() {
  if (moveThread) {
    try { moveThread.interrupt(); } catch (e) {}
    moveThread = null;
  }
}

module.exports = { setScreen, joyCenter, joyPoint, tap, tapJittered, fire, aimSwipe, startMovement, stopMovement };