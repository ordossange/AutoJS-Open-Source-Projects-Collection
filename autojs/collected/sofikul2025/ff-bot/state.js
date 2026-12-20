"use strict";
// ============================================================
// Shared runtime state. This module is a singleton: every other
// module requires it and reads/writes the same object, so it is
// the single source of truth across all bot threads.
// ============================================================

const state = {
  running: true,     // global kill switch (false = exit script)
  paused: false,     // pause everything except the capture loop
  inGame: false,     // are we inside a match right now
  phase: "idle",     // idle | lobby | plane | landing | play | dead
  phaseAt: 0,        // timestamp when the current phase started
  moveDir: null,     // joystick direction in radians (0 = screen up,
                     // clockwise), or null = don't move
  firing: false,     // set by the combat thread while it is shooting
  frame: null,       // latest captured frame (set by vision capture loop)
  frameW: 0,         // dimensions of the latest frame
  frameH: 0,
  lastStatus: "starting",
};

state.setPhase = function (p) {
  this.phase = p;
  this.phaseAt = Date.now();
};

module.exports = state;