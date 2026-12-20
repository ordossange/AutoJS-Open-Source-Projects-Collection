"ui";
"use strict";
// ============================================================
// Screenshot capture — run this while Free Fire is on screen,
// tap the floating "Capture" button to save a PNG to
// <BASE>/captures/. Use the phone's gallery to crop out the
// exact icon/button you want, then copy the crop into
// <BASE>/templates/ with the matching filename (see
// templates/README.txt for the list).
// ============================================================

const cfg = require("../config.js");

auto.waitFor();
let captured = false;
try { captured = requestScreenCapture(false); } catch (e) {}
if (!captured) { toast("Screen capture permission denied"); exit(); }

files.ensureDir(cfg.BASE + "/captures");
files.ensureDir(cfg.BASE + "/templates");

const wnd = floaty.window(ui.layout(
  "vertical",
  '<button id="btn" text="Capture" textSize="16sp" w="150"/>',
  '<text id="hint" text="tap to save screenshot" textColor="#ffffff" textSize="12sp" bg="#80000000" padding="4"/>'
));
wnd.setPosition(device.width - 180, 300);

wnd.btn.click(function () {
  const img = captureScreen();
  if (!img) { toast("capture failed"); return; }
  const path = cfg.BASE + "/captures/shot_" + Date.now() + ".png";
  images.save(img, path);
  img.recycle();
  toast("saved: " + path);
});