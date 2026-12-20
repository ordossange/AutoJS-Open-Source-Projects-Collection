"ui";
"use strict";
// ============================================================
// HUD calibration. Run this ON THE PHONE while Free Fire is open
// (lobby or in-match). A crosshair follows your finger across a
// full-screen overlay; lift your finger to record each point.
// Results are written to <BASE>/config.local.json and loaded
// automatically by main.js.
//
// Steps: joystick center → fire → jump → minimap center →
//        minimap edge → start button → exit button.
// Controls:
//   volume_down   redo previous step
//   volume_up     skip current step
// ============================================================

const cfg = require("../config.js");
const settings = require("../lib/settings.js");

auto.waitFor();
let captured = false;
try { captured = requestScreenCapture(false); } catch (e) {}
if (!captured) { toast("Screen capture permission denied"); exit(); }

const steps = [
  { key: "joyX",  keyY: "joyY",  name: "joystick center" },
  { key: "fireX", keyY: "fireY", name: "fire button" },
  { key: "jumpX", keyY: "jumpY", name: "jump button" },
  { key: "mapX",  keyY: "mapY",  name: "minimap center" },
  { key: null,    keyY: null,    name: "minimap edge — put crosshair on the right edge of the minimap circle", isEdge: true },
  { key: "startX",keyY: "startY",name: "start-match button (lobby)" },
  { key: "exitX", keyY: "exitY", name: "exit-to-lobby button (death screen)" },
  // Auto-start flow: the bot taps these in order every match.
  { lobbyStep: 0, name: "lobby step 1 — mode button (Solo / Duo / Squad)", delayMs: 2500 },
  { lobbyStep: 1, name: "lobby step 2 — start / ready button", delayMs: 5000 },
  { lobbyStep: 2, name: "lobby step 3 — confirm button (vol_up to skip if none)", delayMs: 5000 },
];

let idx = 0;
const saved = {};

const wnd = floaty.window(ui.layout(
  "frame",
  '<text id="hint" text="" textColor="#ffff00" textSize="14sp" bg="#90000000" padding="6"/>',
  '<text id="cross" text="＋" textColor="#ff0000" textSize="30sp"/>'
));
wnd.setSize(device.width, device.height);
wnd.setPosition(0, 0);

function setCross(x, y) {
  ui.run(function () {
    wnd.cross.setTranslationX(Math.round(x - 24));
    wnd.cross.setTranslationY(Math.round(y - 24));
  });
}
function showHint() {
  const st = steps[idx];
  ui.run(function () {
    wnd.hint.setText(
      "Step " + (idx + 1) + "/" + steps.length + ": " + st.name +
      "\nDrag crosshair, lift finger to save. vol_down=redo, vol_up=skip"
    );
  });
}

function record(x, y) {
  const W = device.width, H = device.height;
  const st = steps[idx];
  if (st.isEdge) {
    const cx = saved.mapX * W, cy = saved.mapY * H;
    cfg.layout.mapR = Math.sqrt((x - cx) * (x - cx) + (y - cy) * (y - cy)) / W;
    toast("map radius = " + cfg.layout.mapR.toFixed(3));
  } else if (st.lobbyStep !== undefined) {
    while (cfg.lobby.steps.length <= st.lobbyStep) cfg.lobby.steps.push({});
    cfg.lobby.steps[st.lobbyStep] = { x: x / W, y: y / H, delayMs: st.delayMs };
  } else {
    saved[st.key] = x / W;
    saved[st.keyY] = y / H;
    cfg.layout[st.key] = saved[st.key];
    cfg.layout[st.keyY] = saved[st.keyY];
  }
  idx++;
  if (idx >= steps.length) finish();
  else showHint();
}

function finish() {
  if (settings.save(cfg)) {
    toast("Saved calibration → " + cfg.BASE + "/config.local.json");
  } else {
    toast("Save failed — check storage permission");
  }
  wnd.close();
  exit();
}

wnd.setOnTouchListener(function (view, event) {
  const action = event.getAction();
  if (action === event.ACTION_DOWN || action === event.ACTION_MOVE) {
    setCross(event.getRawX(), event.getRawY());
  } else if (action === event.ACTION_UP) {
    record(event.getRawX(), event.getRawY());
  }
  return true;
});

events.observeKey();
try {
  events.setKeyInterceptionEnabled("volume_down", true);
  events.setKeyInterceptionEnabled("volume_up", true);
} catch (e) {}
events.onKeyDown("volume_down", function () {
  if (idx > 0) idx--;
  showHint();
});
events.onKeyDown("volume_up", function () {
  idx++;
  if (idx >= steps.length) finish();
  else showHint();
});

showHint();