/**
 * UI automation script for AutoX.js / Auto.js (Android), not a unit test.
 *
 * Source plan: <path-to-plan.md>
 *
 * Run (see repo AGENTS.md):
 *   adb push ./scripts/<name>.js /sdcard/脚本/<name>.js
 *   adb shell am start -n org.autojs.autoxjs.v7/org.autojs.autojs.external.open.RunIntentActivity \
 *     -a android.intent.action.VIEW -d file:///sdcard/脚本/<name>.js -t application/x-javascript
 *
 * Notes:
 * - Do NOT paste secrets, passwords, or tokens in this file.
 * - Prefer stable selectors: id > desc > text > className + bounds.
 * - Re-dump UI XML after navigation; do not rely on stale selectors from memory.
 */

"use strict";
var H = require("./helper.js");

// auto.waitFor() or waitForPackage if your runtime provides it

function run() {
  H.ensureSingleInstance();
  H.backToDesktop();
  H.backToHomePage(); // 循环按返回直到进入应用首页
  // TODO: app.launchPackage("your.package.name");
  // sleep(2000);

  // --- Steps translated from the plan (one comment block per plan step) ---

  // Plan step: <paste plan step text or id>
  // const el = id("com.example:id/button").findOne(8000);
  // if (!el) {
  //   log("step failed: button not found");
  //   return;
  // }
  // el.click();

  log("done");
}

run();
