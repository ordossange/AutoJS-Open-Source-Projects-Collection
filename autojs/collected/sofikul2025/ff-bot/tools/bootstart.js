"ui";
"use strict";
// ============================================================
// Boot auto-start setup — run once on the phone.
//
// Two things must happen for the bot to survive a reboot:
//   1. SOMETHING launches the script at boot. Auto.js / AutoX.js
//      has a built-in boot auto-start (long-press the project or
//      script → 更多 → 开机启动, or app 设置 → 开机启动). Packaged
//      APKs depend on the runtime/build; a boot launcher app
//      (Tasker / MacroDroid: "at Boot → open FreeFire Bot") works
//      as a fallback.
//   2. The BOT knows it is in boot mode: this helper enables the
//      boot sequence in config.local.json (wait a bit, launch
//      Free Fire, then play).
//
// This script also opens the Android battery/app settings so you
// can exempt the bot from background-kill restrictions (most OEM
// phones block auto-start by default — Xiaomi, Huawei, Oppo, …).
// ============================================================

const cfg = require("../config.js");
const settings = require("../lib/settings.js");

dialogs.alert(
  "Auto-start at boot",
  "This helper sets up the bot to survive a phone reboot:\n\n" +
  "1) Enables the bot's own boot sequence (wait → launch Free Fire → play).\n" +
  "2) Explains where to register the script so Android launches it at boot.\n" +
  "3) Opens battery / app settings so the phone doesn't kill the bot.\n\n" +
  "After setup, a reboot makes the bot launch Free Fire and start playing by itself."
);

// --- 1. enable the boot sequence in the bot's config ---
const ok = dialogs.confirm(
  "Enable boot mode?",
  "Save boot.autoStart = true and boot.launchGame = true to config.local.json?\n\n" +
  "Game package: " + cfg.boot.gamePackage +
  "\n(Free Fire MAX users should change gamePackage to com.dts.freefiremax in config.js.)"
);
if (ok) {
  cfg.boot.autoStart = true;
  cfg.boot.launchGame = true;
  if (settings.save(cfg)) toast("Boot mode enabled");
  else toast("Save failed — check storage permission");
} else {
  toast("Boot mode left disabled");
}

// --- 2. register the boot trigger ---
dialogs.alert(
  "Register the boot trigger",
  "The bot config is ready, but something must LAUNCH the script at boot:\n\n" +
  "A) AutoX.js / Auto.js editor:\n" +
  "   long-press the project or main.js → 更多 → 开机启动\n" +
  "   (or app 设置 → 开机自启动) and pick main.js.\n" +
  "   The app's boot receiver starts the script after reboot.\n\n" +
  "B) Packaged APK:\n" +
  "   boot support depends on the runtime/build. If the installed app has\n" +
  "   a boot / auto-start option, enable it. Otherwise use a boot launcher\n" +
  "   (Tasker or MacroDroid: trigger 'Device Boot' → action 'Open App' →\n" +
  "   FreeFire Bot).\n\n" +
  "Most phones block background start by default — the next steps help with that."
);

// --- 3. battery optimization (background-kill whitelist) ---
const wantBattery = dialogs.confirm(
  "Battery settings",
  "Open Android's battery-optimization list so you can exempt the bot app\n(and ideally Free Fire too) from being killed in the background?"
);
if (wantBattery) {
  try {
    app.startActivity({ action: "android.settings.IGNORE_BATTERY_OPTIMIZATION_SETTINGS" });
  } catch (e) {
    toast("Could not open battery settings");
  }
}

// --- 4. app settings (OEM auto-start toggle) ---
const wantApp = dialogs.confirm(
  "App settings",
  "Open this app's own settings page? Some phones (Xiaomi, Huawei, Oppo, …)\n" +
  "have an 'Auto-start' toggle there that must be ON for boot launch to work."
);
if (wantApp) {
  try {
    app.openAppSetting(context.getPackageName());
  } catch (e) {
    toast("Could not open app settings");
  }
}

toast("Boot setup finished — test with a reboot");