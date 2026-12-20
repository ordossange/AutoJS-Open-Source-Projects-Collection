# awesome-shizuku with stars

### Languages

English | [简体中文](/README_cn.md) | [繁體中文](/README_tw.md) | [Português (Brasil)](/README_pt-BR.md)

[![Awesome](https://cdn.jsdelivr.net/gh/sindresorhus/awesome@d7305f38d29fed78fa85652e3a63e154dd8e8829/media/badge.svg)](https://github.com/sindresorhus/awesome) ⭐ 546,753 | 🐛 102 | 📅 2026-09-02

Shizuku allows normal apps to use system APIs directly with elevated privileges using ADB on non-rooted devices. This list compiles a few apps that are known to make use of Shizuku's capabilities.

More details: <https://shizuku.rikka.app/>

Pull requests are welcome. See [Contributing](CONTRIBUTING.md) for hints. Closed-source apps are listed in a separate file. See [below](#closed-source-apps) for details.

> \[!NOTE]
> To stay up-to-date with this list, [you can check the daily changelogs](https://github.com/timschneeb/changelog-awesome-shizuku) ⭐ 109 | 🐛 0 | 📅 2026-12-03.

<table>
  <tr>
    <td>
      <h2>App Store for Shizuku apps</h2>   
      <p>
      This list is now available as an open-source app store for Android called ShizuStore.<br/>
        <a href="https://github.com/timschneeb/ShizuStore">Downloads and code source are available on GitHub.</a>
      </p>
      You can browse every Shizuku app by category, sort by recently added, GitHub star count, downloads or update date, and install or update APKs silently through Shizuku. 
      APKs are downloaded straight from the official developer via GitHub, GitLab, F-Droid, and other sources. Also available <a href="https://shizustore.com/apps">on the web</a>.
      <br><br>
      <a href="https://github.com/timschneeb/ShizuStore"><img src="https://raw.githubusercontent.com/Kunzisoft/Github-badge/main/get-it-on-github.png" width="240" alt="Get it on GitHub"></a>
    </td>
    <td align="right">
      <img src="https://raw.githubusercontent.com/timschneeb/ShizuStore/master/fastlane/metadata/android/en-US/images/phoneScreenshots/2.png" width="800" alt="Browse Shizuku apps by category">
    </td>
  </tr>
</table>

***

## Table of contents

* [Apps](#apps)
  * [Shizuku implementations](#shizuku-implementations)
  * [AI agents](#ai-agents)
  * [Android Auto](#android-auto)
  * [Android TV](#android-tv)
  * [Audio](#audio)
  * [Automation](#automation)
  * [Communication](#communication)
  * [Customization](#customization)
  * [Development utilities](#development-utilities)
  * [Device Owner (DPM)](#device-owner-dpm)
  * [Display management](#display-management)
  * [Entertainment](#entertainment)
  * [File management](#file-management)
  * [Games](#games)
  * [Input methods](#input-methods)
  * [Installer & app stores](#installer--app-stores)
  * [Miscellaneous](#miscellaneous)
  * [Network](#network)
  * [Patching](#patching)
  * [Power management](#power-management)
  * [Privacy](#privacy)
  * [Productivity](#productivity)
  * [Quick settings](#quick-settings)
  * [Software management](#software-management)
  * [Task manager](#task-manager)
  * [Terminals](#terminals)
  * [Vendor-specific](#vendor-specific)
    * [AYN](#ayn)
    * [Google Pixel](#google-pixel)
    * [Samsung OneUI](#samsung-oneui)
    * [MIUI](#miui)
    * [Nothing Phone](#nothing-phone)
    * [Other](#other)
  * [Closed-source apps](#closed-source-apps)
  * [Unlisted apps](#unlisted-apps)
* [Development libraries](#development-libraries)
  * [Core](#core)
  * [Filesystem](#filesystem)
  * [System](#system)
  * [Power](#power)
* [Miscellaneous content](#miscellaneous-content)
* [Rish shell](#rish-shell)
* [Annotations](#annotations)
* [License](#license)

***

## Apps

### Shizuku implementations

> \[!NOTE]
> The official Shizuku app by RikkaApps has not been updated in over a year and is currently broken on Android 17.
> Below, you can find forks of Shizuku with new features and fixes.
>
> You should uninstall your current Shizuku version before installing any of the replacements below, otherwise, you may run into installation conflicts.

* [Shizuku (thedjchi's fork)](https://github.com/thedjchi/Shizuku) ⭐ 7,201 | 🐛 99 | 🌐 Kotlin | 📅 2026-07-15 - Fork of Shizuku with autostart, TCP mode and stealth mode (maintenance currently paused) `Apache-2.0`
* [Shizuku Next](https://github.com/rushiranpise/Shizuku-Next) ⭐ 2,775 | 🐛 14 | 🌐 Kotlin | 📅 2026-12-03 - Maintained continuation of thedjchi's fork: automated pairing without typing, start method selection, watchdog, in-app shell terminal, app-ops/firewall manager and a Material 3 UI `Apache-2.0`
* [Stellar](https://github.com/roro2239/Stellar/blob/main/README_en.md) ⭐ 2,054 | 🐛 32 | 🌐 Kotlin | 📅 2026-10-18 - Another Shizuku implementation with autostart, TCP mode and a simple terminal (can run commands automatically on startup) `MPL-2.0`
* [ShizukuPlus](https://github.com/thejaustin/ShizukuPlus) ⭐ 1,972 | 🐛 69 | 🌐 Kotlin | 📅 2026-12-01 - Shizuku fork with an extended API surface for developers, autostart, TCP mode, Dhizuku and more `Apache-2.0`
* [shevery](https://github.com/HmnDev-Tech/shevery) ⭐ 1,833 | 🐛 6 | 🌐 Kotlin | 📅 2026-12-02 ✨ - Material 3 fork with autostart, TCP mode, Dhizuku, module support and a built-in terminal with AI integration `Apache-2.0`
* [Porter](https://github.com/d4rken-org/porter) ⭐ 370 | 🐛 7 | 🌐 Kotlin | 📅 2026-12-01 - Minimal, maintained Shizuku fork that gives apps ADB access with optional root, plus a compatibility companion for Shizuku-only apps `Apache-2.0`
* [Shizako](https://github.com/cr1437/Shizako) ⭐ 187 | 🐛 6 | 🌐 Kotlin | 📅 2026-12-02 - A catgirl-mascot edition of Shizuku, a drop-in replacement manager that official Shizuku-API apps connect to without modification (with similar features like shevery) `Apache-2.0`
* [Xhizuku](https://github.com/xeonleonreal/Xhizuku) ⭐ 50 | 🐛 0 | 🌐 Kotlin | 📅 2026-11-21 - Maintained Shizuku fork with Material 3 Expressive UI, ADB module runner, onboarding wizard, server monitor and built-in diagnostics `Apache-2.0`

### AI agents

* [Operit AI](https://github.com/AAswordman/Operit) ⭐ 9,998 | 🐛 222 | 🌐 Kotlin | 📅 2026-11-18 - The most powerful AI agent and AI chat software on Android. Can run commands using Shizuku `LGPL-3.0`
* [OpenMinis](https://github.com/OpenMinis/OpenMinis) ⭐ 6,432 | 🐛 249 | 🌐 Swift | 📅 2026-12-03 - AI-powered agent with Linux shell, browser automation, and system control via Shizuku `GPL-3.0`
* [roubao](https://github.com/Turbo1123/roubao/blob/main/README_EN.md) ⭐ 2,431 | 🐛 38 | 🌐 Swift | 📅 2026-11-09 - Open-source on-device AI phone automation assistant based on vision-language models that performs tasks via Shizuku system permissions, no PC needed. `MIT` [(Source code)](https://github.com/Turbo1123/roubao) ⭐ 2,431 | 🐛 38 | 🌐 Swift | 📅 2026-11-09
* [OmniBot](https://github.com/omnimind-ai/OmniBot) ⭐ 2,173 | 🐛 17 | 🌐 Dart | 📅 2026-11-29 - On-device AI agent with terminal, web browsing, device control, and system integration `GPL-3.0`
* [ClawGUI](https://github.com/ZJU-REAL/ClawGUI) ⭐ 1,379 | 🐛 5 | 🌐 Python | 📅 2026-06-03 - On-device GUI-agent runner deploying the full ClawGUI brain stack on one phone controlled via Shizuku. `Apache-2.0`
* [OpenDroid](https://github.com/JMAN730/opendroid) ⭐ 1,337 | 🐛 33 | 🌐 Kotlin | 📅 2026-11-25 - Open-source autonomous on-device AI agent that plans and executes multi-step tasks via screen automation `Apache-2.0`
* [Aether](https://github.com/Zhou-Shilin/Aether) ⭐ 796 | 🐛 12 | 🌐 Kotlin | 📅 2026-11-28 - Localized, extensible general-purpose AI agent for Android, iOS and macOS, with optional Shizuku and Termux integration for direct device control. `GPL-3.0`
* [Ruto-GLM](https://github.com/iamr0s/Ruto-GLM/blob/main/README_en.md) ⭐ 739 | 🐛 12 | 🌐 Kotlin | 📅 2026-01-11 - Automation and Multitasking Framework using AutoGLM. Can create virtual screens that agents can run apps on and use multi-window `Apache 2.0`
* [OpenCyvis](https://github.com/opencyvis/opencyvis-phone) ⭐ 425 | 🐛 6 | 🌐 Kotlin | 📅 2026-09-19 - Open-source AI phone that sees your screen and operates apps from natural language tasks, works in the background `Apache-2.0`
* [Zafiro](https://github.com/niki914/zafiro) ⭐ 409 | 🐛 32 | 🌐 Kotlin | 📅 2026-11-28 - Bring-your-own-key AI agent that reads the screen and controls the device through Shizuku, without root. `MIT`
* [Open-AutoGLM-Android](https://github.com/xinzezhu/Open-AutoGLM-Android/blob/main/README_EN.md) ⭐ 397 | 🐛 15 | 🌐 Kotlin | 📅 2026-07-21 - Automates actions on your device using the AutoGLM vision language model `GPL-3.0`
* [AndroidHarness](https://github.com/Sanuu7/AndroidHarness) ⭐ 297 | 🐛 18 | 🌐 Kotlin | 📅 2026-11-30 - On-device coding agent that routes privileged commands through a Shizuku shell UID, with a Termux-prefixed Linux toolchain as fallback. `MIT`
* [Hermes Agent](https://github.com/adybag14-cyber/hermes-agent) ⭐ 252 | 🐛 6 | 🌐 Python | 📅 2026-11-15 - Hermes Agent port for Android with a Shizuku privileged shell bridge for on-device actions. `MIT`
* [Agent-VScreen](https://github.com/kilolonion/agent-vscreen) ⭐ 215 | 🐛 7 | 🌐 Kotlin | 📅 2026-12-03 - Gives any AI agent, on the phone, a computer or the cloud, its own background virtual display to launch and drive apps over CLI, MCP or HTTP, with on-device OCR, a take-over floating window and per-agent permissions `MIT`
* [DeepSeek Harness for Android](https://github.com/guzhou079-arch/deepseek-harness-android) ⭐ 133 | 🐛 0 | 🌐 JavaScript | 📅 2026-11-29 - Packages the DeepSeek Harness agent runtime and 21 bundled skills into an APK with no Termux or root needed. Shizuku powers the privileged shell, app control and virtual-display automation; the app can also build and sign its own APK on-device. `MIT`
* [talon](https://github.com/thefalconry/talon) ⭐ 75 | 🐛 18 | 🌐 TypeScript | 📅 2026-12-03 - Multi-platform agentic AI harness for Telegram/Discord/Teams/terminal with a Flutter companion app; Shizuku enables silent self-updates and elevated access. `Apache-2.0`
* [Verdroid](https://github.com/chr243/Verdroid) ⭐ 45 | 🐛 0 | 🌐 C++ | 📅 2026-11-09 - On-device AI agent tuned for free OpenRouter/Kilo models, with Termux tools, Shizuku/rish shell access, accessibility control and ebook/PDF translation. `GPL-3.0`
* [Virtual Screen](https://github.com/lejw0925/android-virtual-screen/blob/main/README.en.md) ⭐ 43 | 🐛 1 | 🌐 Kotlin | 📅 2026-11-22 - Gives an AI agent its own Android display to launch and operate apps on while you keep using the main screen, with an on-phone MCP server, PiP progress and take-over control `PolyForm-Noncommercial-1.0.0`
* [AutoXiao'er](https://github.com/Joy-word/AutoXiaoer) ⭐ 37 | 🐛 0 | 🌐 Kotlin | 📅 2026-10-16 - On-device AI agent that visually operates Android apps, with scheduled, notification, and ClawBot task triggers. Supports both Shizuku and accessibility-based control. `MIT`
* [rish-mcp](https://github.com/turin-dev/rish-mcp) ⭐ 32 | 🐛 7 | 🌐 Go | 📅 2026-11-23 - Exposes an Android device's Shizuku shell to AIs as an MCP `run_shell` tool over an outbound WebSocket relay — run shell commands from Claude or any MCP client with no VPN, ADB, or sshd `MIT`

### Android Auto

* [Open Headunit](https://github.com/andreknieriem/open-headunit) ⭐ 3,610 | 🐛 62 | 🌐 Kotlin | 📅 2026-12-03 - Turn an Android tablet or phone into an Android Auto receiver with wired USB, native wireless and dongle support; optionally uses Shizuku to pause Wi-Fi scans during wireless connections. `AGPL-3.0`
  * [DiAuto](https://github.com/shihabal3amri/DiAuto) ⭐ 594 | 🐛 51 | 🌐 Kotlin | 📅 2026-11-23 - Fork of Open Headunit focused only on BYD cars `AGPL-3.0`
* [AARE](https://github.com/prototux/AARE) ⭐ 710 | 🐛 70 | 🌐 Kotlin | 📅 2026-11-30 - Open-source phone-side Android Auto reimplementation with navigation, media and messaging; Shizuku routes car audio without root `GPL-3.0`
* [UnknownAuto](https://github.com/GitMag/UnknownAuto) ⭐ 300 | 🐛 7 | 🌐 Java | 📅 2026-11-12 - Sideload and install Android Auto apps from unknown sources on-device, marking installs as Play-sourced via Shizuku `MIT`
* [Flywheel](https://github.com/Benjamin-Wiegand/Flywheel) ⭐ 95 | 🐛 6 | 🌐 Java | 📅 2026-10-03 - Free and open source alternative to Android Auto aimed at de-googled phones, compatible with existing headunits; Shizuku is used for app embedding and call-audio capture. `GPL-3.0`

### Android TV

* [flicky](https://apt.izzysoft.de/fdroid/index/apk/app.flicky) - An F-Droid client designed for Android TVs `GPL-3.0` [(Source code)](https://github.com/mlm-games/flicky) ⭐ 489 | 🐛 9 | 🌐 Kotlin | 📅 2026-11-28
* [fluffy](https://apt.izzysoft.de/fdroid/index/apk/app.fluffy) - An file manager and archive viewer designed for Android TVs `GPL-3.0` [(Source code)](https://github.com/mlm-games/fluffy) ⭐ 228 | 🐛 1 | 🌐 Kotlin | 📅 2026-12-02
* [RecentAppsTV](https://github.com/Qutaiba-Khader/RecentAppsTV) ⭐ 62 | 🐛 4 | 🌐 Kotlin | 📅 2026-11-09 - Recent Apps overlay for Android TV `Propietary`
* [Applingo](https://github.com/ernisn/Applingo) ⭐ 10 | 🐛 1 | 🌐 Kotlin | 📅 2026-11-16 - Set one or more languages for any app and keep settings if dropped by the system. Manage language settings in batch easily with modern UI and Android TV support `MIT`
* [TVPilot](https://github.com/mahmutaunal/TVPilot) ⭐ 10 | 🐛 0 | 🌐 Kotlin | 📅 2026-09-21 - Remote-first system control and app management for Android TV / Google TV, with optional Shizuku-powered advanced actions `Apache-2.0`

### Audio

* [RootlessJamesDSP](https://play.google.com/store/apps/details?id=me.timschneeberger.rootlessjamesdsp) - An implementation of the system-wide JamesDSP audio processing engine for non-rooted Android devices `GPL-3.0` [(Source code)](https://github.com/timschneeb/RootlessJamesDSP) ⭐ 1,757 | 🐛 151 | 🌐 C | 📅 2026-08-31
* [VolumeManager](https://github.com/yume-chan/VolumeManager) ⭐ 634 | 🐛 12 | 🌐 Kotlin | 📅 2026-11-23 - Control each app's volume independently `GPL-2.0`
* [MicUp](https://github.com/papergray/MicUp) ⭐ 227 | 🐛 13 | 🌐 Kotlin | 📅 2026-08-11 ✨ - Real-time microphone audio processing for Android `MIT`
* [Volume++](https://github.com/noel-digital-fan/volume_plus_plus) ⭐ 162 | 🐛 8 | 🌐 Kotlin | 📅 2026-10-21 ✨ - Custom volume panel with per-app audio mixing via Shizuku or root `MIT`
* [wecho](https://github.com/qumolangmo/wecho) ⭐ 138 | 🐛 1 | 🌐 Dart | 📅 2026-11-05 - An Android application for global audio effects processing `GPL-3.0`
* [allEQ](https://github.com/omixin/allEQ) ⭐ 82 | 🐛 0 | 🌐 Kotlin | 📅 2026-10-27 - Rootless 10-band system equalizer that hooks the output mix audio session through Shizuku. `GPL-3.0`
* [centuryplay](https://github.com/g8row/centuryplay) ⭐ 81 | 🐛 5 | 🌐 Kotlin | 📅 2026-11-10 - Streams Android system audio to AirPlay 1/2 speakers; optional Shizuku mode provides silent-phone capture via AudioPolicy loopback and removes capture prompts. `AGPL-3.0`
* [Mixer (1)](https://github.com/farizanjum/mixer-1) ⭐ 50 | 🐛 3 | 🌐 Kotlin | 📅 2025-12-31 - Per-app volume overlay intercepting hardware keys `Proprietary`
* [finevolume](https://github.com/broknhrt2562/finevolume) ⭐ 42 | 🐛 2 | 🌐 Kotlin | 📅 2026-09-29 - Pixel-style volume panel with 120-step precision plus per-app and per-stream volume control, using a Shizuku high-precision audio proxy. `Apache-2.0`
* [Spotify Ad Skipper](https://github.com/sihooney/spotify-ad-skipper) ⭐ 34 | 🐛 1 | 🌐 Kotlin | 📅 2026-07-26 - Watches Spotify notifications and auto-skips ads by restarting playback, using Shizuku to relaunch from background. `Proprietary`
* [android-realtime-voice-isolation](https://github.com/sk2andy/android-realtime-voice-isolation) ⭐ 30 | 🐛 0 | 🌐 Kotlin | 📅 2026-10-08 - On-device real-time voice isolation using Shizuku, GTCRN, and ONNX Runtime `MIT`
* [SplitAudio](https://github.com/monarchsofchaos004-gif/splitaudio) ⭐ 24 | 🐛 219 | 🌐 Kotlin | 📅 2026-11-28 - Keeps your music app on Bluetooth and routes every other app to the phone speaker (AudioPolicy UID mix through Shizuku, no root); videos in other apps no longer pause the music. Alpha, tested on Xiaomi 15 / HyperOS 3. `MIT`
* [Castix](https://github.com/elhizazi1/Castix) ⭐ 17 | 🐛 0 | 🌐 Kotlin | 📅 2026-11-28 - Manages background playback restrictions and adds an AMOLED black-screen clock, with Shizuku, Dhizuku, root, LSPosed or accessibility backends. `GPL-3.0`
* [Echora](https://github.com/ilbebino08/Echora) ⭐ 2 | 🐛 0 | 🌐 Kotlin | 📅 2026-11-25 - Android audio dashcam that uses Shizuku to keep a rolling audio buffer and export recent audio as WAV. Root mode recommended. `MIT`

### Automation

* [AutoJs6](https://github.com/SuperMonster003/AutoJs6) ⭐ 6,735 | 🐛 330 | 🌐 Kotlin | 📅 2026-11-03 - JavaScript-based automation tool `MPL-2.0`
* [vFlow](https://github.com/ChaoMixian/vFlow/blob/master/README_EN.md) ⭐ 1,341 | 🐛 45 | 🌐 Kotlin | 📅 2026-08-21 ✨ - Visual automation tool that combines tapping, recognition, branching, and system actions into approachable workflows `GPL-2.0`
* [PhoneProfilesPlus](https://github.com/henrichg/PhoneProfilesPlus) ⭐ 669 | 🐛 21 | 🌐 Java | 📅 2025-09-29 - Allows automatic or one-click configuration of your device for specific life situations `Apache-2.0`
* [Tasker Settings](https://github.com/joaomgcd/TaskerSettings) ⭐ 622 | 🐛 16 | 🌐 Kotlin | 📅 2025-11-25 - Helper app for Tasker `Propietary`
* [IMD](https://github.com/soul-99/SU_IMD) ⭐ 591 | 🐛 11 | 🌐 Python | 📅 2026-11-24 ✨ - Fork of Geto that hides developer options, ADB, accessibility services and Shizuku itself for restrictive apps like banking, then restores them `GPL-3.0`
* [AutoSlide](https://github.com/tianxing-ovo/AutoSlide/blob/master/README.en.md) ⭐ 119 | 🐛 14 | 🌐 Kotlin | 📅 2026-10-31 - Auto-slide tool that auto-plays short videos and flips reading pages, with floating controls `Apache-2.0` [(Source code)](https://github.com/tianxing-ovo/AutoSlide) ⭐ 119 | 🐛 14 | 🌐 Kotlin | 📅 2026-10-31
* [Argus](https://github.com/JackRushante/argus) ⭐ 50 | 🐛 1 | 🌐 Kotlin | 📅 2026-12-01 - Tasker-class Android automation where an LLM compiles natural-language rules into a deterministic engine, with an optional Shizuku shell gateway. `GPL-3.0`
* [Service-Keeper](https://github.com/sklndev/Service-Keeper) ⭐ 45 | 🐛 3 | 🌐 Dart | 📅 2026-09-24 - Watches background, accessibility and notification-listener services and auto-restarts ones the system kills. `GPL-3.0`
* [Latch](https://github.com/wized2/Latch) ⭐ 24 | 🐛 5 | 🌐 Kotlin | 📅 2026-11-21 - Privacy-first Tasker-style automation with local if/then rules, multi-action chains, optional Shizuku/root elevated actions, and no cloud. `MIT`
* [flowpilot](https://github.com/emi-ran/flowpilot) ⭐ 19 | 🐛 1 | 🌐 Kotlin | 📅 2026-11-25 - Privacy-first offline automation engine running privileged system actions such as mobile data, airplane mode and dark theme through Shizuku. `GPL-3.0`
* [Airplane Scheduler](https://f-droid.org/packages/io.github.probecat.airplanescheduler/) - Turns airplane mode on and off on a schedule so your phone goes quiet at night, with overnight ranges, optional Wi-Fi toggling `GPL-3.0` [(Source code)](https://github.com/probecat/airplane-scheduler-app) ⭐ 17 | 🐛 2 | 🌐 Kotlin | 📅 2026-11-26
* [Nothing\_Modes](https://github.com/Dvorinka/Nothing_Modes) ⭐ 12 | 🐛 3 | 🌐 Kotlin | 📅 2026-12-03 - Automation app for Nothing phones (modes, routines, Glyph) that also runs on other Android devices with optional Shizuku `GPL-3.0`

### Communication

* [ShizuCallRecorder](https://github.com/kitsumed/ShizuCallRecorder) ⭐ 2,244 | 🐛 23 | 🌐 Kotlin | 📅 2026-12-03 ✨ - ShizuCallRecorder empowers ADB through Shizuku to record phone calls on non-rooted device! `GPL-3.0`
* [TxtNet-Browser](https://github.com/lukeaschenbrenner/TxtNet-Browser) ⭐ 1,541 | 🐛 12 | 🌐 Java | 📅 2026-04-08 - An app that lets you browse the web over SMS `GPL-3.0`
* [CatShare](https://f-droid.org/packages/moe.reimu.catshare/) - Send and receive files over Bluetooth `MIT` [(Source code)](https://github.com/kmod-midori/CatShare) ⭐ 776 | 🐛 17 | 🌐 Kotlin | 📅 2026-09-17
* [revenge-manager](https://github.com/revenge-mod/revenge-manager) ⭐ 767 | 🐛 19 | 🌐 Kotlin | 📅 2026-10-25 - Discord modding tool. Another continuation of the abandoned Bunny-Manager project `OSL-3.0`
* [Aliucord-Manager](https://github.com/Aliucord/Manager) ⭐ 736 | 🐛 12 | 🌐 Kotlin | 📅 2026-10-31 - Discord modding tool `OSL-3.0`
* [ClipShare](https://clipshare.coclyun.top/) - Cross-platform clipboard sync for text, images, files and SMS; Shizuku keeps the Android clipboard listener running. `GPL-3.0` [(Source code)](https://github.com/aa2013/ClipShare/blob/master/README_EN.md) ⭐ 357 | 🐛 13 | 🌐 Dart | 📅 2026-12-03
* [GhostMode](https://github.com/Foxlape/GhostMode) ⭐ 269 | 🐛 3 | 🌐 Kotlin | 📅 2026-12-03 - Makes the phone appear unavailable for incoming calls while keeping LTE/5G data active `Apache-2.0`
* [Lemmy Redirect](https://apt.izzysoft.de/fdroid/index/apk/dev.zwander.lemmyredirect) - A simple app for automatically launching Lemmy links in your preferred Lemmy client. `MIT` [(Source code)](https://github.com/zacharee/MastodonRedirect) ⭐ 204 | 🐛 6 | 🌐 Kotlin | 📅 2026-11-30
* [Mastodon Redirect](https://apt.izzysoft.de/fdroid/index/apk/dev.zwander.mastodonredirect) - A simple app for automatically launching fediverse links in your preferred Mastodon client. `MIT` [(Source code)](https://github.com/zacharee/MastodonRedirect) ⭐ 204 | 🐛 6 | 🌐 Kotlin | 📅 2026-11-30
  * [Bluesky Redirect](https://apt.izzysoft.de/fdroid/index/apk/io.github.turtlepaw.blueskyredirect) - Mastodon Redirect fork for automatically launching Bluesky links in your preferred Bluesky client `MIT` [(Source code)](https://github.com/Turtlepaw/BlueskyRedirect) ⭐ 14 | 🐛 0 | 🌐 Kotlin | 📅 2026-10-24
* [KettuManager](https://github.com/C0C0B01/KettuManager) ⭐ 164 | 🐛 0 | 🌐 Kotlin | 📅 2026-11-07 - Discord modding tool. Continuation of the abandoned BunnyManager project `OSL-3.0`
* [Voice SIP Agent](https://github.com/sparkcyf/android-voice-sip-agent) ⭐ 56 | 🐛 4 | 🌐 Kotlin | 📅 2026-11-30 - Turns an Android phone into a cellular-to-SIP gateway: bridges incoming and outgoing calls and their audio to a SIP account or PBX through Shizuku, without root `GPL-2.0`
* [cally](https://github.com/LyoSU/cally) ⭐ 44 | 🐛 14 | 🌐 Kotlin | 📅 2026-11-09 - Call recorder for stock Pixel 6+ devices that captures both call directions via a Shizuku shell-UID audio service, without root or unlocked bootloader. `GPL-3.0`
* [KDE Connect (Shizuku)](https://github.com/Batestinha/kdeconnect-android-shizuku) ⭐ 21 | 🐛 1 | 🌐 Kotlin | 📅 2026-11-10 - Unofficial KDE Connect fork adding automatic background clipboard sync on Android 10+ via Shizuku and AIDL callbacks. `GPL-2.0`

### Customization

* [essentials](https://github.com/sameerasw/essentials) ⭐ 4,104 | 🐛 238 | 🌐 Kotlin | 📅 2026-12-02 ✨ - Essential tools, mods and workarounds for Pixels. Also compatible with other devices `MIT`
* [TapTap](https://github.com/KieronQuinn/TapTap) ⭐ 4,070 | 🐛 16 | 🌐 Kotlin | 📅 2024-10-26 ✨ - Port of the double tap on the back of the device feature from Android 12 to any Android 7.0+ device `GPL-3.0`
* [ShizuTools](https://github.com/legendsayantan/ShizuTools) ⭐ 2,710 | 🐛 33 | 🌐 Kotlin | 📅 2026-09-29 ✨ - Contains some easy-to-use tools to go beyond the level of control allowed by Android System `GPL-3.0`
* [ColorBlendr](https://github.com/Mahmud0808/ColorBlendr) ⭐ 2,670 | 🐛 1 | 🌐 Kotlin | 📅 2026-11-30 ✨ - An application to modify Material You colors of your device `GPL-3.0`
* [AmbientMusicMod](https://github.com/KieronQuinn/AmbientMusicMod) ⭐ 2,546 | 🐛 11 | 🌐 Kotlin | 📅 2024-09-07 - Port of Now Playing from Pixels to other Android devices `GPL-3.0`
* [LinkSheet](https://github.com/LinkSheet/LinkSheet) ⭐ 2,194 | 🐛 87 | 🌐 Kotlin | 📅 2026-11-29 - Restore the Android <12 Url-App-Link-Chooser with Material3 `Modified MPL-2.0`
* [System UI Tuner](https://github.com/zacharee/Tweaker) ⭐ 1,787 | 🐛 72 | 🌐 Kotlin | 📅 2026-12-03 - View and modify hidden settings on Android devices `MIT`
* [Smart Dock](https://f-droid.org/packages/cu.axel.smartdock/) - Transform your phone into a desktop environment with taskbar, recent apps, and start menu `GPL-3.0` [(Source code)](https://github.com/axel358/smartdock) ⭐ 1,500 | 🐛 44 | 🌐 Kotlin | 📅 2026-05-21
* [SwitchAI](https://github.com/WSTxda/SwitchAI) ⭐ 1,487 | 🐛 11 | 🌐 Kotlin | 📅 2026-10-17 - Select, start and manage preferred AI digital assistants with widgets and Quick Settings tiles; Shizuku enables voice input for specific assistants `GPL-3.0`
* [Taskbar](https://f-droid.org/packages/com.farmerbb.taskbar/) - Use a start menu to access apps. Shizuku can unlock additional features `Apache-2.0` [(Source code)](https://github.com/farmerbb/Taskbar) ⭐ 1,322 | 🐛 217 | 🌐 Java | 📅 2024-11-21
* [Language-Selector](https://github.com/VegaBobo/Language-Selector) ⭐ 806 | 🐛 7 | 🌐 Kotlin | 📅 2024-12-29 - Allows users to select individual app languages (Android 13+) `Apache-2.0`
* [Tarnhelm](https://f-droid.org/packages/cn.ac.lz233.tarnhelm/) ✨ - Clean up tracking from sharing links. Supports custom URL rewrite rules `GPL-3.0` [(Source code)](https://github.com/lz233/Tarnhelm) ⭐ 800 | 🐛 9 | 🌐 Kotlin | 📅 2026-08-13
* [Extendroid](https://github.com/legendsayantan/Extendroid) ⭐ 743 | 🐛 11 | 🌐 Kotlin | 📅 2026-09-29 ✨ - Adds desktop-like multi-window support on Android for smartphones. `GPL-3.0`
* [Google-Shortcuts-Launcher](https://github.com/WSTxda/Google-Shortcuts-Launcher) ⭐ 741 | 🐛 1 | 🌐 Kotlin | 📅 2026-11-13 - Launcher app-drawer shortcut hub for Google app features; Shizuku launches otherwise inaccessible Google components. `GPL-3.0`
* [CarrierVanityName](https://github.com/nullbytepl/CarrierVanityName) ⭐ 699 | 🐛 29 | 🌐 Kotlin | 📅 2024-02-10 - Carrier Vanity Name is a very simple app to change the carrier names on unrooted Android devices `GPL-3.0`
* [YoukiDEX](https://github.com/mrYouki/YoukiDex-Android-Desktop) ⚠️ Archived - A full desktop experience layer for Android `GPL-3.0`
* [Smart Island](https://github.com/agupta07505/SmartIsland) ⭐ 608 | 🐛 80 | 🌐 Kotlin | 📅 2026-11-27 - A lightweight Android overlay that turns notifications, calls, and media playback into a floating glanceable island `GPL-3.0`
* [Lockscreen Widgets](https://play.google.com/store/apps/details?id=tk.zwander.lockscreenwidgets) `IAP` 💰 - Display widgets on the lockscreen. Shizuku is only required on Android 13 and later `MIT` [(Source code)](https://github.com/zacharee/LockscreenWidgets/) ⭐ 597 | 🐛 6 | 🌐 Kotlin | 📅 2026-12-02
* [gama](https://github.com/palincat/gama) ⭐ 479 | 🐛 0 | 🌐 Kotlin | 📅 2026-11-25 - Can switch between OpenGL and Vulkan renderers by setting the `debug.hwui.renderer` system property `MIT`
* [Smart Edge](https://f-droid.org/en/packages/com.imi.smartedge.sidebar.panel/) - A highly customizable Android side panel inspired by OriginOS `MIT` [(Source code)](https://github.com/Imtiaz-Official/Smart-Edge) ⭐ 471 | 🐛 35 | 🌐 Kotlin | 📅 2026-11-19
* [HyperBridge](https://github.com/D4vidDf/HyperBridge) ⭐ 464 | 🐛 37 | 🌐 Kotlin | 📅 2026-12-01 - Brings the native HyperIsland experience to HyperOS by bridging notifications into the camera cutout UI with themes and widgets `Apache-2.0`
* [DroidOS](https://github.com/Katsuyamaki/DroidOS) ⭐ 437 | 🐛 12 | 🌐 Kotlin | 📅 2026-11-05 ✨ - Tiling window manager, Samsung DEX replacement, popup app launcher `Proprietary`
* [XGesture](https://github.com/qpst4/XGesture) ⭐ 405 | 🐛 5 | 🌐 Kotlin | 📅 2026-12-03 - All-in-one gesture and one-hand navigation suite with edge panels, floating cursor, offline OCR ball, app freezer and freeform windows via Shizuku. `AGPL-3.0`
* [Dragon-Launcher](https://f-droid.org/packages/org.elnix.dragonlauncher/) ✨ - Highly customizable, gestures based Android launcher focused on speed and efficiency `GPL-3.0` [(Source code)](https://github.com/Elnix90/Dragon-Launcher) ⭐ 357 | 🐛 20 | 🌐 Kotlin | 📅 2026-12-01
* [Adaptive-Theme](https://play.google.com/store/apps/details?id=dev.lexip.hecate) - Smart dark mode based on ambient light `GPL-3.0` [(Source code)](https://github.com/xLexip/Adaptive-Theme) ⭐ 339 | 🐛 7 | 🌐 Kotlin | 📅 2026-11-30
* [expressive-cutout](https://github.com/EvanKoe/expressive-cutout) ⭐ 297 | 🐛 30 | 🌐 Kotlin | 📅 2026-12-01 - Offline Dynamic Island following Material Expressive design with notifications, live tiles, and Material You colors `GPL-3.0`
* [O.status](https://github.com/CATCHINGL/O.status) ⭐ 267 | 🐛 31 | 🌐 Kotlin | 📅 2026-09-15 - Minimal status-bar indicator for Wi-Fi, cellular and battery that uses optional Shizuku integration to match system icon colors. `Proprietary`
* [Droidbubble](https://github.com/Velocity081/droidtools) ⭐ 236 | 🐛 28 | 🌐 Kotlin | 📅 2026-11-29 - Interactive Dynamic Island overlay around the camera cutout with media, notifications and charging indicators; Shizuku hides status-bar icons `MIT`
* [Capsulyric](https://github.com/FrancoGiudans/Capsulyric) ⭐ 228 | 🐛 5 | 🌐 Kotlin | 📅 2026-12-02 - Displays now-playing lyrics on the status bar and lock screen via Android Live Update and Xiaomi Super Island `GPL-3.0`
* [DuoFold-Android](https://github.com/jcx396905-gif/DuoFold-Android) ⭐ 213 | 🐛 5 | 🌐 Java | 📅 2026-10-24 - System-wide iPhone Duo-style fold illusion that reprojects the whole screen from device motion with OpenGL ES, powered by Shizuku. `MIT`
* [SmartspacerPlugins](https://github.com/KieronQuinn/SmartspacerPlugins) ⭐ 208 | 🐛 42 | 🌐 Kotlin | 📅 2026-06-13 - Plugins for Smartspacer `GPL-3.0`
* [WidgetsPro](https://github.com/preethamkmr3/WidgetsPro) ⭐ 172 | 🐛 1 | 🌐 Kotlin | 📅 2026-01-20 - CPU and battery widgets `Proprietary`
* [CustomAnimator](https://play.google.com/store/apps/details?id=com.arslan.customanimator) - Customize animation speeds on a more fine-grained level `GPL-3.0` [(Source code)](https://github.com/AhmetCanArslan/CustomAnimator) ⭐ 149 | 🐛 2 | 🌐 Kotlin | 📅 2026-12-02
* [DarQ-Reborn](https://github.com/Arora-Sir/DarQ-Reborn) ⭐ 148 | 🐛 6 | 🌐 Kotlin | 📅 2026-11-28 - Per-app selectable force dark option for Android 10 and above `Apache-2.0`
* [Jarngreipr](https://github.com/BrianJr03/Jarngreipr) ⭐ 121 | 🐛 20 | 🌐 Kotlin | 📅 2026-12-03 - Launcher for dual-screen gaming devices. Uses Shizuku to map on of the touch screens to controller inputs `MIT`
* [AutoDND](https://f-droid.org/packages/moe.dic1911.autodnd/) - A simple tool to toggle DND automatically when using specified apps `AGPL-3.0` [(Source code)](https://github.com/im030/android_AutoDND) ⭐ 106 | 🐛 1 | 🌐 Kotlin | 📅 2026-08-18
* [OmniPrompt](https://github.com/mrndstvndv/OmniPrompt) ⭐ 103 | 🐛 1 | 🌐 Kotlin | 📅 2026-11-25 - A keyboard-first Android command palette that unifies app/device search, and system utilities into an overlay `GPL-3.0`
* [ShizukuShortcuts](https://github.com/yshalsager/ShizukuShortcuts) ⭐ 91 | 🐛 2 | 🌐 Kotlin | 📅 2026-12-02 - Create launcher shortcuts for shell commands `GPL-3.0`
* [duo-open](https://github.com/marcoazeem/duo-open) ⭐ 90 | 🐛 12 | 🌐 Kotlin | 📅 2026-10-25 - System-wide iPhone-Duo frosted-glass fold effect for book-style foldables, driven by the real hinge angle as an accessibility overlay or live wallpaper, with optional Shizuku. `MIT`
* [SetEditPlus](https://github.com/kerneldroid/SetEditPlus) ⭐ 81 | 🐛 0 | 🌐 Kotlin | 📅 2026-11-30 ✨ - Editor for Android System/Secure/Global settings tables with Shizuku/Root modes, change tracking and boot persistence. `MIT`
* [MultiLocale](https://github.com/Nightdavisao/MultiLocale) ⭐ 76 | 🐛 2 | 🌐 Kotlin | 📅 2025-11-11 - A simple app that enables you to add additional (or "unsupported") languages to your device's locale settings, if the OEM (Xiaomi) doesn't let you `MIT`
* [android-perapp-language-selector](https://github.com/TakeruF/android-perapp-language-selector) ⭐ 56 | 🐛 0 | 🌐 Kotlin | 📅 2026-11-28 - Force per-app language settings on Android 13+ without root, even for apps without built-in language options `Apache-2.0`
* [sharemove](https://github.com/thejaustin/sharemove) ⭐ 53 | 🐛 3 | 🌐 Kotlin | 📅 2026-07-18 - Hides apps from Android's share, 'Open with' and APK-installer chooser sheets by suspending or disabling components via Shizuku or root. `GPL-3.0`
* [AutoRotate](https://github.com/eiyooooo/AutoRotate) ⭐ 52 | 🐛 2 | 🌐 Kotlin | 📅 2025-06-10 - Manage automatic rotation of different screens on Android phones `GPL-3.0`
* [Dawn-Desktop-Addons](https://github.com/Dawncraft/Dawn-Desktop-Addons) ⭐ 44 | 🐛 3 | 🌐 Java | 📅 2023-10-11 - Some Android app widgets and live wallpapers `GPL-3.0`
* [CleanBar](https://github.com/sachinmandawi/CleanBar) ⭐ 43 | 🐛 7 | 🌐 Kotlin | 📅 2026-10-17 - 1-tap status bar and system icon hider to hide clock, battery, and icons, no root required `MIT`
* [SuperShade](https://github.com/thejaustin/SuperShade) ⭐ 43 | 🐛 8 | 🌐 Kotlin | 📅 2026-12-03 - Notification shade replacement that drives brightness, status bar expansion and power actions through Shizuku shell commands. `Proprietary`
* [Lightspeed](https://github.com/SBFlabs/Lightspeed) ⭐ 35 | 🐛 0 | 🌐 Kotlin | 📅 2026-12-02 `IAP` 💰 - Offline gesture-driven workstation and control layer over OEM setups, using Shizuku for elevated navigation and seamless app switching. `Proprietary`
* [EdgeGesture](https://github.com/Evilgodxu/EdgeGesture) ⭐ 34 | 🐛 1 | 🌐 Kotlin | 📅 2026-12-01 - Edge-gesture app built on accessibility plus Shizuku: edge swipes, back-tap, floating music and task panels, freeform and app-kill actions. `AGPL-3.0`
* [GSplit](https://github.com/Salat39/GSplit) ⭐ 33 | 🐛 2 | 🌐 Kotlin | 📅 2026-11-07 ✨ - Split-screen and freeform multi-window presets with scheduling, boot autostart and overlays; an optional Shizuku ADB shell configures splits. `Proprietary`
* [Commander](https://github.com/astroboii47/Commander) ⭐ 31 | 🐛 0 | 🌐 Kotlin | 📅 2026-11-25 - Keyboard-first command bar and notification hub; uses Shizuku for recent-app switching and privileged shell controls. `MIT`
* [SysReadout-Launcher](https://github.com/AndSni/SysReadout-Launcher) ⭐ 30 | 🐛 0 | 🌐 Kotlin | 📅 2026-12-01 - Terminal-style launcher that turns the home screen into a live system monitor with pinned status rows, process/connection/DNS tables and an event log, reading system data through Shizuku. `GPL-3.0`
* [FreeformShell](https://github.com/bravoyush/FreeformShell) ⭐ 25 | 🐛 1 | 🌐 Kotlin | 📅 2026-08-03 - Experimental freeform window-manager helper adding title bars, resize borders and display scaling through Shizuku system APIs. `Apache-2.0`
* [LogCat Live Wallpaper](https://github.com/YasserNull/logcat-live-wallpaper) ⭐ 24 | 🐛 1 | 🌐 Kotlin | 📅 2026-10-07 - Live wallpaper that displays Logcat output on screen with customizable colors, fonts and scrolling; uses Shizuku or root for the full log. `GPL-3.0`
* [Majician](https://github.com/udmodz0/majician) ⭐ 23 | 🐛 1 | 🌐 Kotlin | 📅 2026-11-07 - Rootless Android system tweaks, device identity spoofer, battery state simulation, DPI controls, and global mock location `MIT`
* [BlackOut](https://github.com/xUmutKx/BlackOut) ⭐ 20 | 🐛 2 | 🌐 Kotlin | 📅 2026-10-13 - Turns grey dark-mode surfaces into true AMOLED black with per-app color rules and force-dark. Shizuku only enables force-dark; root and LSPosed are needed for full functionality `Proprietary`
* [Renoir](https://github.com/exaclast/renoir) ⭐ 16 | 🐛 3 | 🌐 Kotlin | 📅 2026-08-26 - Material You theme designer that applies custom overlays through a Shizuku shell command. `Proprietary`
* [DevBay-Launcher](https://github.com/Zoder-Studio/DevBay-Launcher) ⭐ 11 | 🐛 0 | 🌐 Kotlin | 📅 2026-08-11 - Developer-focused launcher with debug app sections, folders, gestures and Quick toggle chips for developer options, animations, fonts and wireless ADB via Shizuku. `GPL-3.0`
* [Applingo](https://github.com/ernisn/Applingo) ⭐ 10 | 🐛 1 | 🌐 Kotlin | 📅 2026-11-16 - Set one or more languages for any app and keep settings if dropped by the system. Manage language settings in batch easily with modern UI and Android TV support `MIT`

### Development utilities

* [LibChecker](https://github.com/LibChecker/LibChecker) ⭐ 7,390 | 🐛 17 | 🌐 Kotlin | 📅 2026-12-03 - An app to view libraries used in apps on your device. Uses Shizuku to determine the installation source of other apps. `Apache-2.0`
* [DSU-Sideloader](https://github.com/VegaBobo/DSU-Sideloader) ⭐ 2,398 | 🐛 130 | 🌐 Kotlin | 📅 2024-03-13 - A simple app made to help users easily install GSIs via DSU's Android feature. `Apache-2.0`
* [Android Code Studio](https://github.com/AndroidCSOfficial/android-code-studio) ⭐ 1,502 | 🐛 357 | 🌐 Java | 📅 2026-11-08 - On-device IDE for building Gradle-based Android projects; Shizuku enables silent installation of the built APK. `GPL-3.0`
* [ActivityManager](https://github.com/sdex/ActivityManager) ⭐ 1,431 | 🐛 15 | 🌐 Kotlin | 📅 2026-12-02 ✨ - Launch hidden and unexported activities directly without root `Apache-2.0`
* [LogFox](https://github.com/F0x1d/LogFox) ⭐ 1,404 | 🐛 29 | 🌐 Kotlin | 📅 2026-10-15 ✨ - Yet another logcat reader for Android `GPL-3.0`
* [Cosmic-IDE](https://github.com/Cosmic-Ide/Cosmic-IDE) ⭐ 766 | 🐛 7 | 🌐 Kotlin | 📅 2026-09-19 - IDE for JVM development. Uses Shizuku for an embedded shell `GPL-3.0`
* [wireless-adb-switch](https://github.com/Smooth-E/wireless-adb-switch) ⭐ 694 | 🐛 10 | 🌐 Kotlin | 📅 2026-09-30 - Widgets & quick settings tile to toggle wireless debugging (with KDE Connect integration) `GPL-3.0`
* [AndroidAccounts](https://github.com/iamr0s/AndroidAccounts) ⭐ 357 | 🐛 6 | 🌐 Kotlin | 📅 2023-07-19 - Dump package names of apps that have registered an account for a user. `Proprietary`
* [RootActivityLauncher](https://play.google.com/store/apps/details?id=tk.zwander.rootactivitylauncher) `Paid` 💰 - Launch/interact with (un)exported activities, services, and receivers. Supports Shizuku alongside root. `GPL-3.0` [(Source code)](https://github.com/zacharee/RootActivityLauncher) ⭐ 303 | 🐛 7 | 🌐 Kotlin | 📅 2025-09-29
* [FrameX-Android](https://github.com/MaheshSharan/FrameX-Android) ⭐ 234 | 🐛 12 | 🌐 Kotlin | 📅 2026-11-21 - Real-time performance overlay for Android `MIT`
* [80bee-app](https://github.com/Endda/80bee-app) ⭐ 128 | 🐛 4 | 🌐 Kotlin | 📅 2026-11-23 - Root-free on-device ADB/Fastboot toolbox: boot modes, DPI, DNS, debloater and sideload bypass via Shizuku, plus USB-OTG host mode. `GPL-3.0`
* [ActivityLauncherShizukuPlugin](https://github.com/ActivityLauncher/ActivityLauncherShizukuPlugin) ⭐ 92 | 🐛 8 | 🌐 Kotlin | 📅 2026-06-30 - A Shizuku-based plugin for [Activity Launcher](https://github.com/ActivityLauncher/ActivityLauncher) ⭐ 2,145 | 🐛 20 | 🌐 Kotlin | 📅 2026-11-25 that allows launching private (non-exported) activities. `GPL-3.0`
* [IntentX](https://github.com/wxxsfxyzm/IntentX) ⭐ 84 | 🐛 2 | 🌐 Kotlin | 📅 2026-12-01 - Explores installed apps and activities and crafts, tests and launches intents with normal, root or Shizuku access; saves intents as shortcuts. `GPL-3.0`
* [FPS-Meter-Android](https://github.com/rdevz-ph/FPS-Meter-Android) ⭐ 72 | 🐛 5 | 🌐 Kotlin | 📅 2026-11-25 - High-performance lightweight FPS monitoring overlay inspired by Samsung Perf Z for gaming and performance testing `MIT`
* [roamer](https://github.com/eigenlux-ai/roamer) ⭐ 65 | 🐛 0 | 🌐 Kotlin | 📅 2026-10-22 - Developer tool overriding SIM country ISO and carrier name via Shizuku, with optional per-app locale syncing. `MIT`
* [FPSViewer](https://github.com/binhmod/FPSViewer) ⭐ 64 | 🐛 3 | 🌐 Java | 📅 2026-05-21 - FPS viewer overlay with graph `Proprietary`
* [ADB Captain](https://github.com/eatenlamp/adbcaptain) ⭐ 62 | 🐛 2 | 🌐 Kotlin | 📅 2026-11-13 - ADB toolkit that runs shell commands, app management and log access through Shizuku, with no root required. `AGPL-3.0`
* [dualapp-mediastore-compatibility](https://github.com/kaedea/dualapp-mediastore-compatibility) ⭐ 57 | 🐛 0 | 🌐 Java | 📅 2025-07-15 - Fixes MediaStore & File IO compatibility issues between HostProfile App and WorkProfile/DualApp/MultiApp. `Proprietary`
* [debuggable-app-data-backup](https://github.com/timschneeb/debuggable-app-data-backup) ⭐ 47 | 🐛 3 | 🌐 Kotlin | 📅 2026-02-04 - Backup/restore private app data of debuggable apps using Shizuku `GPL-3.0`
* [ManageSensors](https://github.com/Carry-rrk/ManageSensors) ⭐ 47 | 🐛 2 | 🌐 Kotlin | 📅 2025-01-18 - Utilizes Shizuku to call AppOps APIs for fine-grained app permission control `MIT`
* [LogSleuth](https://github.com/shiaho777/LogSleuth) ⭐ 45 | 🐛 0 | 🌐 Kotlin | 📅 2026-12-01 - Powerful root-free logcat viewer and embeddable logging SDK with live streaming, search, filters, crash/ANR detection and session replay. `Apache-2.0`
* [get\_event](https://github.com/lalakii/get_event) ⭐ 42 | 🐛 0 | 🌐 Java | 📅 2026-08-10 - Read /dev/input/event\* `Proprietary`
* [DroidPerf](https://github.com/fortifying/DroidPerf) ⭐ 25 | 🐛 2 | 🌐 Kotlin | 📅 2026-10-06 - Real-time FPS and hardware telemetry overlay that measures true frame delivery from SurfaceFlinger; Shizuku is required for target FPS, frame times and shell-level app detection. `Proprietary`
* [DEVTools](https://github.com/MetxStudio/DEVTools) ⭐ 19 | 🐛 3 | 🌐 Java | 📅 2026-07-10 - All-in-one Android dev toolkit: terminals, sensor monitor, app/file managers plus a Shizuku shell helper. `MIT`
* [panda-ide](https://github.com/ferelking242/panda-ide) ⭐ 10 | 🐛 0 | 🌐 Dart | 📅 2026-10-02 - Mobile-first Flutter IDE with code editor, PTY terminal, Git and VS Code extensions; a Shizuku bridge provides ADB-level shell for on-device flutter run. `MIT`

### Device owner (DPM)

* [Dhizuku](https://github.com/iamr0s/Dhizuku) ⭐ 4,533 | 🐛 1 | 🌐 Kotlin | 📅 2026-12-01 - Shizuku-inspired app that allows sharing DeviceOwner permissions to third-party apps `GPL-3.0`
* [OwnDroid](https://github.com/BinTianqi/OwnDroid) ⭐ 1,517 | 🐛 12 | 🌐 Kotlin | 📅 2026-11-29 ✨ - Manage your device with Device owner privileges `GPL-3.0`
  * [MDPC](https://github.com/MrRare2/MDPC) ⭐ 142 | 🐛 1 | 🌐 Kotlin | 📅 2026-03-13 - Fork of OwnDroid with added features `GPL-3.0`
* [Webview Kiosk](https://github.com/nktnet1/webview-kiosk) ⭐ 326 | 🐛 3 | 🌐 Kotlin | 📅 2026-11-29 - Turns a device into a locked-down kiosk web page with URL filtering, MDM, MQTT and UnifiedPush support; Shizuku or Dhizuku can provision device owner. `AGPL-3.0`
* [harbor](https://f-droid.org/packages/com.monstera.harbor/) - Work-profile manager with optional Shizuku tools for automation `Apache-2.0` [(Source code)](https://github.com/Stem0794/harbor) ⭐ 78 | 🐛 6 | 🌐 Kotlin | 📅 2026-09-14
* [Déchaîner](https://github.com/warleysr/dechainer) ⭐ 59 | 🐛 0 | 🌐 Kotlin | 📅 2026-12-03 - Blocks adult content as Device Owner; Shizuku runs the dpm set-device-owner setup command. `Apache-2.0`

### Display management

* [Dextop](https://github.com/NarYuki/Dextop) ⭐ 1,270 | 🐛 26 | 🌐 Kotlin | 📅 2026-11-23 ✨ - Desktop environment using Samsung DeX or Shizuku with multitasking and custom resolution `GPL-3.0`
* [SecondScreen](https://play.google.com/store/apps/details?id=com.farmerbb.secondscreen.free) - Better screen mirroring for Android devices `Apache-2.0` [(Source code)](https://github.com/farmerbb/SecondScreen) ⭐ 533 | 🐛 61 | 🌐 Java | 📅 2024-09-14
* [magicdesk](https://github.com/mekhontsev/magicdesk) ⭐ 263 | 🐛 25 | 🌐 Java | 📅 2026-12-02 - Open-source Android 15+ workstation with native windows, external displays, desktops and Termux integration via Shizuku `GPL-3.0`
* [android-display-mirror](https://github.com/jqssun/android-display-mirror) ⭐ 254 | 🐛 24 | 🌐 C++ | 📅 2026-10-30 ✨ - Screen mirroring hub with support for sharing screen content over AirPlay, Moonlight/Sunshine, and DisplayLink `GPL-3.0`
* [android-display-extend](https://github.com/jqssun/android-display-extend) ⭐ 249 | 🐛 10 | 🌐 Java | 📅 2026-10-19 ✨ - Display manager for physical and virtual displays with a built-in virtual touchscreen. Great for use with `scrcpy --new-display` on a PC `GPL-3.0`
* [Grayscaler](https://github.com/C10udburst/Grayscaler) ⭐ 175 | 🐛 6 | 🌐 Kotlin | 📅 2025-02-18 - Keep your phone mostly monochrome, but allow apps like camera to be in color `GPL-3.0`
* [Fold\_Switcher](https://github.com/eiyooooo/Fold_Switcher) ⭐ 126 | 🐛 8 | 🌐 Kotlin | 📅 2025-06-10 - Switch between various display folding states on foldable devices `Apache-2.0`
* [Adaptive-Hz](https://github.com/mahmutaunal/Adaptive-Hz) ⭐ 111 | 🐛 10 | 🌐 Kotlin | 📅 2026-09-14 - Automatically switches display refresh rate between 60Hz and 120Hz based on user interaction. Designed for Samsung devices without true adaptive refresh `MIT`
* [deskcontrol](https://github.com/exiarepairii/deskcontrol) ⭐ 74 | 🐛 5 | 🌐 Kotlin | 📅 2026-09-20 - Turns your phone into a touchpad and keyboard for a single app running on a wired external display `GPL-3.0`
* [Tideo Auto Brightness](https://github.com/faded-penguin021/Tideo-Auto-Brightness) ⭐ 60 | 🐛 4 | 🌐 Kotlin | 📅 2026-12-02 - Glass-box adaptive-brightness replacement with explainable decisions and circadian support. `MIT`
* [BetterNightLight](https://github.com/paulsnuff/BetterNightLight) ⭐ 41 | 🐛 1 | 🌐 Kotlin | 📅 2026-09-30 - Grants advanced control over Android's native Night Light: scheduling, boost phases and precise colour temperature through Shizuku or root secure-settings access. `GPL-3.0`
* [akiHz](https://github.com/anlaki-py/akihz) ⭐ 39 | 🐛 0 | 🌐 Kotlin | 📅 2026-11-17 - Lightweight refresh rate switcher with Quick Settings tile, automatic rate detection, and floating FPS monitor `MIT`
* [XDesk](https://github.com/n2ray/xdesk) ⭐ 24 | 🐛 11 | 🌐 Java | 📅 2026-11-30 - Runs Android apps or a Linux desktop on an external, car or wireless display, with the phone as touchpad and keyboard; based on Termux:X11, no root required. `GPL-3.0`
* [PortalPad](https://github.com/Smart-Home-User/PortalPad) ⭐ 14 | 🐛 2 | 🌐 Kotlin | 📅 2026-07-30 - Turns your phone into a trackpad, air mouse, and remote for external displays like AR glasses, monitors, and TVs `MIT`
* [OneHZ](https://github.com/neveSZ/onehz) ⭐ 10 | 🐛 0 | 🌐 Kotlin | 📅 2026-12-01 - Refresh-rate controller for Samsung and Xiaomi/Redmi/POCO displays with reusable multi-tier profiles, per-app rules, per-profile video mode and AOD brightness through Shizuku; no root or accessibility service. `MIT`
* [GrayPause](https://f-droid.org/packages/com.lpw.graypause/) - Keeps your phone in grayscale and runs self-ending color breaks on a timer, with a Quick Settings tile, launcher shortcuts, countdown notifications and per-app color exceptions `GPL-3.0` [(Source code)](https://metaheavens.de/forgejo/metaheavens/graypause)

### Entertainment

* [Mihon](https://github.com/mihonapp/mihon) ⭐ 25,858 | 🐛 793 | 🌐 Kotlin | 📅 2026-12-03 - Manga reader using Shizuku plugin management. Independent successor of Tachiyomi. `Apache-2.0`
  * Mihon/Tachiyomi has several other active forks, including [TachiyomiSY](https://github.com/jobobby04/TachiyomiSY) ⭐ 4,228 | 🐛 313 | 🌐 Kotlin | 📅 2026-12-02 and [TachiyomiAZ](https://github.com/az4521/TachiyomiAZ) ⭐ 740 | 🐛 23 | 🌐 Kotlin | 📅 2026-11-27
* [Aniyomi](https://github.com/aniyomiorg/aniyomi) ⚠️ Archived - Tachiyomi fork with anime support and plugin management using Shizuku. `Apache-2.0`
* [hlbmerge\_flutter](https://github.com/molihuan/hlbmerge_flutter) ⭐ 467 | 🐛 7 | 🌐 Dart | 📅 2026-10-14 - Merge and export BiliBili cache files into MP4, supports mobile and computer client `Apache-2.0`
* [BiliDownOut](https://f-droid.org/packages/cn.a10miaomiao.bilidown/) - Export videos downloaded from the Android version of Bilibili `GPL-3.0` [(Source code)](https://github.com/10miaomiao/bili-down-out) ⭐ 394 | 🐛 15 | 🌐 Kotlin | 📅 2026-07-19
* [Hush](https://github.com/coldMEW/Hush) ⭐ 262 | 🐛 5 | 🌐 Java | 📅 2026-11-08 - Skips Spotify ad breaks by restarting Spotify in the background, with optional Spotify-only DNS filter; works via Wireless debugging or Shizuku `GPL-3.0`
* [Crosstune](https://github.com/astrovm/crosstune) ⭐ 12 | 🐛 131 | 🌐 Kotlin | 📅 2026-12-01 - Opens any music link in your preferred app with exact match, playlists and synced lyrics; one-tap setup via Shizuku `GPL-3.0`

### File management

* [MaterialFiles](https://github.com/zhanghai/MaterialFiles) ⭐ 9,614 | 🐛 633 | 🌐 Kotlin | 📅 2026-10-15 ✨ - Material Design file manager for Android `GPL-3.0`
* [SDMaid-SE](https://play.google.com/store/apps/details?id=eu.darken.sdmse) ✨ `IAP` 💰 - SD Maid 2/SE is Android's most thorough cleaning tool `GPL-3.0` [(Source code)](https://github.com/d4rken-org/sdmaid-se) ⭐ 8,354 | 🐛 25 | 🌐 Kotlin | 📅 2026-12-01
* [plain-app](https://github.com/plainhub/plain-app) ⭐ 7,332 | 🐛 73 | 🌐 Kotlin | 📅 2026-12-03 - Self-hosted web dashboard to manage files, media, contacts, SMS and calls from a browser, with Shizuku for privileged SMS deletion. `AGPL-3.0`
* [MP-Manager](https://github.com/AbdurazaaqMohammed/MP-Manager) ⭐ 767 | 🐛 18 | 🌐 Java | 📅 2026-12-03 ✨ - Dual-pane Material file manager focused on APKs as an open-source MT Manager alternative, with root and Shizuku privileged file management. `GPL-3.0`
  * [Hexora](https://github.com/ZENINXOP/Hexora) ⭐ 39 | 🐛 0 | 🌐 Java | 📅 2026-10-17 - MP-Manager fork with archive browsing, built-in editor and APK tools, plus Shizuku support for elevated access `GPL-3.0`
* [NFile](https://github.com/Senzme/NFile) ⭐ 457 | 🐛 61 | 🌐 Dart | 📅 2026-08-11 - File manager with Android folder access using Shizuku `GPL-3.0`
  * [ZenFile](https://github.com/l930203811/ZenFile) ⭐ 223 | 🐛 25 | 🌐 Dart | 📅 2026-11-30 - NFile fork with built-in remote file server support `GPL-3.0`
* [Voyager](https://github.com/AlanHuang99/Voyager) ⭐ 245 | 🐛 9 | 🌐 Kotlin | 📅 2026-12-03 - Material Design 3 file browser for local storage, SFTP, FTP, SMB and WebDAV with an optional Shizuku session `GPL-3.0`
* [fluffy](https://apt.izzysoft.de/fdroid/index/apk/app.fluffy) - An file manager and archive viewer with Android TV support. Supports full file access using Shizuku, if enabled in settings `GPL-3.0` [(Source code)](https://github.com/mlm-games/fluffy) ⭐ 228 | 🐛 1 | 🌐 Kotlin | 📅 2026-12-02
* [immich-cloud-media](https://github.com/Dreaming-Codes/immich-cloud-media) ⭐ 209 | 🐛 0 | 🌐 Kotlin | 📅 2026-10-23 - Cloud media provider that surfaces a self-hosted Immich library in Android's system photo picker, configured via Shizuku or ADB. `GPL-3.0`
* [twig](https://github.com/dev2ex/twig) ⭐ 201 | 🐛 15 | 🌐 Kotlin | 📅 2026-12-03 - Size-first dual-pane file manager (\~7MB) for local, archives, FTP/SFTP/SMB/WebDAV/S3/restic/Jellyfin `GPL-3.0`
* [Butler](https://github.com/d4rken-org/butler) ⭐ 166 | 🐛 7 | 🌐 Kotlin | 📅 2026-11-29 `IAP` 💰 - Fast, private file explorer for power users with tabs, trash bin, regex search, app manager, and root/Shizuku support `GPL-3.0`
* [RippleFiles](https://github.com/GokulSB/RippleFiles-FileManager) ⭐ 162 | 🐛 1 | 🌐 Kotlin | 📅 2026-11-17 - Expressive Material file manager with local and cloud storage plus Shizuku-gated Android/data access. `MIT`
* [XFiles](https://github.com/Local1stDotApp/XFiles) ⭐ 104 | 🐛 3 | 🌐 Kotlin | 📅 2026-12-01 - Offline file manager with root and Shizuku support for full filesystem access `GPL-3.0`
* [Buge-Files](https://bugestudio.website/files/) - Material 3 Expressive file manager that installs APKs through Shizuku in addition to storage browsing and management. `GPL-3.0` [(Source code)](https://github.com/BugeStudioTeam/Buge-Files) ⭐ 67 | 🐛 2 | 🌐 Kotlin | 📅 2026-12-02
* [Continuum Explorer (Memories)](https://github.com/johakovi/Continuum-Explorer-Memories) ⭐ 67 | 🐛 3 | 🌐 Kotlin | 📅 2026-12-02 - Desktop-class multimedia file manager for DeX, tablets and phones with media/PDF viewers, archives, network storage and game saves, using Shizuku for privileged file access. `GPL-3.0`
* [FileExplorer](https://github.com/SysAdminDoc/FileExplorer) ⭐ 64 | 🐛 6 | 🌐 Kotlin | 📅 2026-09-26 - File manager for local, root, archives, network shares, cloud, vaults and storage analysis `MIT`
* [sync-to-android-data](https://github.com/kamren-zirger/sync-to-android-data) ⭐ 56 | 🐛 3 | 🌐 Kotlin | 📅 2026-10-20 - Syncs files in and out of restricted Android/data folders when target apps open or close `MIT`
* [ROSE](https://github.com/NarayanChetri/ROSE) ⭐ 40 | 🐛 3 | 🌐 Kotlin | 📅 2026-11-28 - Modern file manager with Material 3 UI, archive support, recycle bin and Shizuku access to Android/data and Android/obb without root. `GPL-3.0`
* [UnscopeMyData](https://github.com/kiyiyip/UnscopeMyData) ⭐ 36 | 🐛 0 | 🌐 Kotlin | 📅 2026-09-03 - Moves app data in and out of scoped storage folders using Shizuku for elevated file access. `GPL-3.0`
* [KArchiver](https://github.com/sysrv64/KArchiver) ⭐ 29 | 🐛 0 | 🌐 Kotlin | 📅 2026-10-31 - Android file manager built around archives: browse storage, open and edit ZIP/TAR/7Z in place, search inside files and archives, with an optional Shizuku or root engine for restricted paths `GPL-3.0`
* [ZhuFiler](https://github.com/Artzhu86/ZhuFiler) ⭐ 28 | 🐛 0 | 🌐 Kotlin | 📅 2026-08-13 - Open-source Material You file manager with archive, editor, media playback, APK handling and Shizuku-backed privileged access. `MIT`
* [XArchiver](https://github.com/Xtra-Manager-Software/XArchiver) ⭐ 21 | 🐛 0 | 🌐 Kotlin | 📅 2026-11-13 - File manager with built-in archive support `MIT`
* [XClean](https://github.com/utopiafar/XClean) ⭐ 8 | 🐛 0 | 🌐 Dart | 📅 2026-09-13 - Rule-based cleaner with Normal, Shizuku and Root engines for clearing app junk. `Proprietary`

> \[!NOTE]
> [See here more file managers (closed-source)](pages/CLOSED_SOURCE.md#file-management)

### Games

* [MAA-Meow](https://github.com/Aliothmoon/MAA-Meow/blob/main/README_EN.md) ⭐ 1,967 | 🐛 25 | 🌐 Kotlin | 📅 2026-12-03 - Run MAA natively on Android for one-click Arknights daily tasks with foreground and background modes `AGPL-3.0`
* [translatefgo](https://github.com/rayshift/translatefgo) ⭐ 340 | 🐛 13 | 🌐 C# | 📅 2026-04-25 - Fate/Grand Order game translation project `MIT`
* [Ascent](https://github.com/4o3F/Ascent) ⭐ 239 | 🐛 0 | 🌐 Dart | 📅 2026-10-28 - A tool for retrieving gacha history links from Mihoyo games  `AGPL-3.0`
* [AimBuddy](https://github.com/1337Xcode/AimBuddy) ⭐ 102 | 🐛 2 | 🌐 C++ | 📅 2026-12-02 - On-device aim assistant for Android games: real-time screen capture, object detection and target-tracking overlays; optional assisted input through Shizuku injectInputEvent. `Proprietary`
* [BDroid\_X](https://github.com/Ark-Repoleved/BDroid_X) ⭐ 100 | 🐛 1 | 🌐 JavaScript | 📅 2026-12-01 - Browndust II Mod manager `MIT`
* [LOModInstaller](https://github.com/anyabot/LOModInstaller) ⭐ 84 | 🐛 1 | 🌐 Kotlin | 📅 2026-06-23 - Mod manager for the game 'Last Origin' `Proprietary`
* [linkura-localify](https://github.com/ChocoLZS/linkura-localify) ⭐ 68 | 🐛 9 | 🌐 C | 📅 2026-07-02 - Localization plugin for Link! Like! LoveLive! that translates game text via LLM `GPL-3.0`
* [pogoplusle](https://github.com/Mygod/pogoplusle) ⭐ 68 | 🐛 1 | 🌐 Kotlin | 📅 2026-12-02 - Skip the pairing dialog when connecting a Pokémon GO Plus `Apache-2.0`
* [stalker](https://github.com/onerdna/stalker) ⭐ 65 | 🐛 10 | 🌐 Dart | 📅 2026-11-29 - Save data viewer & editor for Shadow Fight 2 `GPL-3.0`
* [SwiftSense](https://github.com/itsmelissadev/SwiftSense) ⭐ 60 | 🐛 1 | 🌐 Kotlin | 📅 2026-10-15 - Gaming tuner that uses Shizuku to freeze background apps, disable packages and raise sensor sampling rates. `GPL-3.0`
* [Cinderbox-Companion](https://github.com/ObfuscatedVoid/Cinderbox-Companion) ⭐ 51 | 🐛 4 | 🌐 Kotlin | 📅 2026-10-11 - Companion app for Stardew Valley on Android with Steam Cloud save sync, game file download, and SMAPI mod management `MIT`
* [CloudSync-Mobile](https://github.com/StardewValleyMods/CloudSync-Mobile) ⭐ 32 | 🐛 0 | 🌐 TypeScript | 📅 2026-05-25 - An app that allows you to sync your Stardew Valley saves across multiple devices `GPL-3.0`
* [Nibnya](https://github.com/yinghuajimew/Nibnya) ⭐ 31 | 🐛 1 | 🌐 C | 📅 2026-12-02 - An Android NBT editor for Minecraft Bedrock, powered by Shizuku for /data access `AGPL-3.0`
* [WaffleBoost](https://github.com/WafflingNinja/waffleboost) ⭐ 25 | 🐛 0 | 🌐 Kotlin | 📅 2026-11-10 - Free, open-source ADB game booster: 27 tweaks over wireless debugging, reverted when you stop playing. Optional Shizuku fallback (not yet tested on device). `MIT`
* [lac-tool](https://github.com/aliernfrog/lac-tool) ⭐ 23 | 🐛 2 | 🌐 Kotlin | 📅 2026-12-01 - Manage maps, wallpapers, and screenshots for the game 'Los Angeles Crimes' `GPL-3.0`
* [pf-tool](https://github.com/aliernfrog/pf-tool) ⭐ 21 | 🐛 2 | 🌐 Kotlin | 📅 2026-11-28 - Easily import and share Polyfield maps `GPL-3.0`
* [Okkei Patcher](https://github.com/solrudev/OkkeiPatcher) ⭐ 11 | 🐛 0 | 🌐 Kotlin | 📅 2026-05-31 - Companion app for localizing the Android version of CHAOS;CHILD visual novel `GPL-3.0`
* [ShinGen](https://github.com/Shio2077/ShinGen#genshin-impact-auto-conversation-clicker-on-android) ⭐ 11 | 🐛 0 | 🌐 Java | 📅 2025-11-27 - Genshin Impact Auto-Conversation Clicker `MIT`
* [mt-en-applier](https://github.com/Aikiooo/mt-en-applier) ⭐ 10 | 🐛 0 | 🌐 Java | 📅 2026-11-30 - One-tap installer for the unofficial English patch of the Mushoku Tensei mobile game, copying files via Shizuku with no root or PC. `Proprietary`
* [ADOFAI-Key-Viewer-Mobile](https://github.com/QuyetGD-15/ADOFAI-Key-Viewer-Mobile) ⭐ 6 | 🐛 0 | 🌐 Kotlin | 📅 2026-12-01 - Overlay key visualizer for ADOFAI and rhythm games; reads hardware input events through Shizuku getevent for ultra-low-latency touch visualization, KPS tracking and click counting. `Proprietary`
* [SolarLanDroid](https://github.com/Team-SolarEngine/solarlandroid) ⭐ 5 | 🐛 0 | 🌐 Svelte | 📅 2026-12-01 - FNF mod launcher for Android based on Solar Launcher. Manage mods, GameBanana deeplinks, and Material You UI; uses Shizuku for file access on Android 11+. `MIT`
* [FramePulse](https://github.com/hinaaaq/FramePulse) ⭐ 3 | 🐛 0 | 🌐 Kotlin | 📅 2026-12-02 - Non-root real-time FPS monitor, floating HUD, and benchmark recorder using Shizuku. `MIT`

### Input methods

* [KeyMapper](https://play.google.com/store/apps/details?id=io.github.sds100.keymapper) ✨ - An Android app that changes what the buttons do on your devices! `GPL-3.0` [(Source code)](https://github.com/keymapperorg/KeyMapper) ⭐ 2,896 | 🐛 199 | 🌐 Kotlin | 📅 2026-11-27
* [BiBi Keyboard](https://github.com/BryceWG/BiBi-Keyboard/blob/main/README_EN.md) ⭐ 942 | 🐛 13 | 🌐 Kotlin | 📅 2026-11-22 - AI-powered voice input method keyboard; Shizuku or root keeps its floating-ball and volume-key background service alive. `Apache-2.0`
* [XtMapper](https://github.com/Xtr126/XtMapper) ⭐ 466 | 🐛 42 | 🌐 Kotlin | 📅 2026-12-02 - Keymapper for Android x86 `GPL-3.0`
* [pastiera](https://github.com/palsoftware/pastiera) ⭐ 226 | 🐛 7 | 🌐 Kotlin | 📅 2026-09-26 - Android keyboard specialized for Physical Keyboard Devices. Uses Shizuku for trackpad gestures `GPL-3.0`
* [keysync](https://github.com/aka-munan/keysync) ⭐ 170 | 🐛 11 | 🌐 Kotlin | 📅 2026-02-26 - Play games using mouse and keyboard on Android device; keymapper for games `Apache-2.0`
* [Steam Controller for Android](https://github.com/SonicDX12/SteamController-Android) ⭐ 110 | 🐛 5 | 🌐 Kotlin | 📅 2026-10-18 - Uses the Steam Controller 2026 as a real Android gamepad via Shizuku-backed Linux uinput; USB, dongle or BLE. `MIT`
* [C9](https://github.com/austinauyeung/C9) ⭐ 95 | 🐛 2 | 🌐 Kotlin | 📅 2026-08-31 - Efficient grid-based cursor provided alongside a traditional cursor. Shizuku is only required on Android 11. `Apache-2.0`
* [Joycon2Android](https://github.com/JoeGeC/joycon2android) ⭐ 93 | 🐛 11 | 🌐 Kotlin | 📅 2026-12-02 - Connects Nintendo Switch 2 Joy-Con controllers over BLE and exposes them as system-wide virtual gamepads via a Shizuku UHID relay. `GPL-3.0`
* [OpenMapper](https://github.com/kinou-p/android-open-mapper) ⭐ 44 | 🐛 5 | 🌐 Kotlin | 📅 2026-12-01 - Free open-source gamepad keymapper using Shizuku for touch injection with sub-millisecond latency; alternative to Mantis and Panda. `PolyForm-Noncommercial-1.0.0`
* [TitanPad](https://github.com/sztupy/TitanPad) ⭐ 28 | 🐛 9 | 🌐 Kotlin | 📅 2026-05-06 - Converts the Titan2's Physical Keyboard's capacitive input into mouse and scroll gestures. Uses Shizuku for reading the trackpad input and setting up virtual HID devices `Apache-2.0`
* [8bitdo-xbox-bridge](https://github.com/BoredNewCoder/8bitdo-xbox-bridge) ⭐ 6 | 🐛 1 | 🌐 Kotlin | 📅 2026-10-26 - Makes the 8BitDo Ultimate Wired Controller for Xbox work as a real system-wide gamepad on Android TV via the reverse-engineered GIP protocol and Shizuku uinput injection. `MIT`
* [GameShift](https://github.com/tientien17/GameShift) ⭐ 6 | 🐛 0 | 🌐 Kotlin | 📅 2026-07-27 - Auto-switches the default home launcher when a game controller connects and restores it on disconnect, using Shizuku without root. `Apache-2.0`
* [ButtonSilencer](https://github.com/EithonX/ButtonSilencer) ⭐ 2 | 🐛 1 | 🌐 Java | 📅 2026-12-01 - Blocks faulty headset and IEM remote buttons without disabling the phone's own buttons; Shizuku provides the privileged path for screen-off headset input protection. `MIT`

### Installer & app stores

* [GitHub-Store](https://f-droid.org/packages/zed.rainxch.githubstore/) - App store for GitHub releases with discovery function `Apache-2.0` [(Source code)](https://github.com/komi-store/komi-store) ⭐ 23,257 | 🐛 138 | 🌐 Kotlin | 📅 2026-12-01
* [Obtainium](https://github.com/ImranR98/Obtainium) ⭐ 22,216 | 🐛 398 | 🌐 Dart | 📅 2026-11-23 - Get Android App Updates Directly From the Source `GPL-3.0`
  * [ObtainX](https://f-droid.org/packages/dev.bikram.obtainx/) - Obtainium fork with Material 3 UI redesign `GPL-3.0` [(Source code)](https://github.com/bikram-agarwal/ObtainX) ⭐ 1,759 | 🐛 8 | 🌐 Dart | 📅 2026-11-30
  * [Discoverium](https://github.com/cygnusx-1-org/Discoverium) ⭐ 626 | 🐛 7 | 🌐 Dart | 📅 2026-11-26 - Obtainium fork for discovering and installing apps from source, with Shizuku, Dhizuku and Sui install backends. `GPL-3.0`
* [Droid-ify](https://f-droid.org/packages/com.looker.droidify/) - Material F-Droid client `GPL-3.0` [(Source code)](https://github.com/Droid-ify/client) ⭐ 7,847 | 🐛 211 | 🌐 Kotlin | 📅 2026-11-22
  * [Omnify](https://github.com/Victor-root/Omnify) ⭐ 123 | 🐛 5 | 🌐 Kotlin | 📅 2026-12-03 - Droid-ify fork that also installs apps from external sources, with a Shizuku installer and a Works with Shizuku discovery row. `GPL-3.0`
* [InstallerX-Revived](https://github.com/wxxsfxyzm/InstallerX-Revived) ⭐ 7,796 | 🐛 43 | 🌐 Kotlin | 📅 2026-12-03 ✨ - Modern and functional Android app installer replacement `GPL-3.0`
* [Neo-Store](https://f-droid.org/packages/com.machiav3lli.fdroid/) - An F-Droid client with modern UI and an arsenal of extra features `GPL-3.0` [(Source code)](https://github.com/NeoApplications/Neo-Store) ⭐ 5,791 | 🐛 126 | 🌐 Kotlin | 📅 2026-10-23
* [Orion Store](https://github.com/RookieEnough/Orion-Store) ⭐ 4,541 | 🐛 51 | 🌐 Kotlin | 📅 2026-12-02 - App store for modded apps `GPL-3.0`
* [SAI](https://f-droid.org/packages/com.aefyr.sai.fdroid/) - Android split APKs installer `GPL-3.0` [(Source code)](https://github.com/Aefyr/SAI) ⭐ 4,021 | 🐛 5 | 🌐 Java | 📅 2024-06-03
* [InstallWithOptions](https://github.com/zacharee/InstallWithOptions) ⭐ 3,509 | 🐛 20 | 🌐 Kotlin | 📅 2026-10-24 ✨ - Simple-ish app using Shizuku to install APKs on-device with advanced options `MIT`
* [universal-installer](https://github.com/pass-with-high-score/universal-installer) ⭐ 1,896 | 🐛 30 | 🌐 Kotlin | 📅 2026-11-30 - Install and manage APK packages with split APK support, silent install via Shizuku, and VirusTotal malware scanning `GPL-3.0`
* [instafel](https://github.com/mamiiblt/instafel) ⭐ 1,287 | 🐛 20 | 🌐 Java | 📅 2026-11-28 - Updater app for Instafel, an Instagram mod `MIT`
* [ffupdater](https://f-droid.org/packages/de.marmaro.krt.ffupdater/) - FFUpdater: Updater for privacy-friendly browser `GPL-3.0` [(Source code)](https://github.com/Tobi823/ffupdater) ⭐ 1,119 | 🐛 95 | 🌐 Kotlin | 📅 2026-06-27
* [Vyxel Apps](https://github.com/NikhilKain/vyxel-apps) ⭐ 1,018 | 🐛 1 | 🌐 Kotlin | 📅 2026-11-24 `IAP` 💰 - GitHub-backed app store with signature verification and silent installs through Shizuku. `AGPL-3.0`
* [Shizuku Package Installer](https://github.com/vvb2060/PackageInstaller) ⭐ 858 | 🐛 1 | 🌐 Java | 📅 2026-11-28 - A lightweight app installer replacement with split APK support `Apache-2.0`
* [ShizuStore](https://github.com/timschneeb/ShizuStore) ⭐ 784 | 🐛 6 | 🌐 Kotlin | 📅 2026-11-29 ✨ - App store for Shizuku apps. Based on this awesome-shizuku list and installs APKs straight from their upstream sources `GPL-3.0`
* [PI](https://github.com/SanmerApps/PI) ⭐ 710 | 🐛 0 | 🌐 Kotlin | 📅 2026-12-03 - Package installer that allows overwriting the package requester and executor `MIT`
* [KingInstaller](https://github.com/fcaronte/KingInstaller) ⭐ 690 | 🐛 0 | 🌐 Kotlin | 📅 2026-11-10 - APK installer that spoofs the Play Store installer identity to bypass app-visibility restrictions, installing via intents, Shizuku or root `GPL-3.0`
* [ShizuCoreFetch](https://github.com/elhizazi1/ShizuCoreFetch) ⭐ 575 | 🐛 4 | 🌐 Kotlin | 📅 2026-11-28 - Shizuku-powered app manager with silent installs, updates, and batch operations `GPL-3.0`
* [florid](https://github.com/Nandanrmenon/florid) ⭐ 529 | 🐛 52 | 🌐 Dart | 📅 2026-09-07 - Material3 F‑Droid Client `GPL-3.0`
* [BHub](https://github.com/B1ays/BHub) ⭐ 375 | 🐛 4 | 🌐 Kotlin | 📅 2025-10-01 - Download, install and share mods easily `Proprietary`
* [yuki](https://github.com/carlelieser/yuki) ⭐ 168 | 🐛 1 | 🌐 Kotlin | 📅 2026-10-12 - Catalog and storefront for open-source Shizuku apps, crawled from GitHub `MIT`
* [APKUpdater](https://github.com/DmitryN71/apkupdater) ⭐ 134 | 🐛 1 | 🌐 Kotlin | 📅 2026-12-02 - APKUpdater fork adding Shizuku-based silent installs next to its APKMirror, Aptoide, F-Droid and IzzyOnDroid sources. `GPL-3.0`
* [multistore](https://github.com/FedeFluork/multistore) ⭐ 63 | 🐛 10 | 🌐 Kotlin | 📅 2026-09-24 - Aggregates third-party app stores into one catalogue to search, compare, download, and update APKs `GPL-3.0`
* [LocalAndroidStore](https://github.com/SysAdminDoc/LocalAndroidStore) ⭐ 35 | 🐛 0 | 🌐 Kotlin | 📅 2026-09-14 - Private app catalog that installs signed GitHub and F-Droid releases, optionally through a Shizuku-owned install session. `MIT`
* [Shell Installer](https://github.com/MoshEZeeD/Sh311Installer) ⭐ 6 | 🐛 0 | 🌐 Java | 📅 2026-11-28 - Install APKs and split bundles with shell privileges via Shizuku, on-device Wireless ADB or root; installer-identity spoofing, security scan and ad neuter `GPL-3.0`
* [AuroraDroid](https://f-droid.org/packages/com.aurora.adroid/) - FOSS F-Droid client with silent installs via Shizuku/root and automatic updates `GPL-3.0` [(Source code)](https://gitlab.com/AuroraOSS/auroradroid)
* [AuroraStore](https://f-droid.org/packages/com.aurora.store/) - An open-source alternative to Google Play Store with privacy and modern design `GPL-3.0` [(Source code)](https://gitlab.com/AuroraOSS/AuroraStore)
* [IzzyOnDroid](https://gitlab.com/sunilpaulmathew/izzyondroid) - An unofficial client for IzzyOnDroid F-Droid Repository `GPL-3.0`
* [tern](https://gitlab.com/Munzzyy/tern) - Obtainium-style updater that verifies package name, signing certificate and publisher checksums before installing via Shizuku, Dhizuku, root or the system installer on phones, tablets and TV. `GPL-3.0`

### Miscellaneous

* [ghostlock-app](https://github.com/YuKongA/ghostlock-app) ⭐ 3,426 | 🐛 445 | 🌐 Kotlin | 📅 2026-12-03 - One-tap CVE-2026-43499 privilege-escalation app granting temporary uid 0 across many stock devices; Shizuku-required kernel profiles run through a shell Shizuku. `Apache-2.0`
* [kiosk-satellite](https://github.com/jxlarrea/kiosk-satellite) ⭐ 3,171 | 🐛 1 | 🌐 Dart | 📅 2026-12-03 - Home Assistant kiosk: voice satellite, synchronized music and photo screensaver, with Shizuku used for privileged APK updates and device bridging. `Proprietary`
* [overlay-translator](https://github.com/ciddwd/overlay-translator) ⭐ 1,477 | 🐛 4 | 🌐 Kotlin | 📅 2026-11-30 ✨ - Real-time on-screen translator for games, visual novels, and manga with on-device/cloud OCR and floating overlay `Apache-2.0`
* [NekokoLPA2](https://github.com/iebb/NekokoLPA2) ⭐ 525 | 🐛 7 | 🌐 Dart | 📅 2026-11-30 - Cross-platform eSIM/eUICC manager; on Android it asks Shizuku to open the shell-only QRTR socket for Telephony/TMAPI profile operations `MIT`
* [FluxLinux](https://github.com/zenithblue-oss/fluxlinux) ⭐ 349 | 🐛 32 | 🌐 Kotlin | 📅 2026-10-08 - Run full Linux desktops on Android with 12 distros, PRoot/Chroot, XFCE4, X11 and PulseAudio; Shizuku applies the phantom-process fix `GPL-3.0`
* [CaptureCap](https://github.com/yepgoryo/CaptureCap) ⭐ 202 | 🐛 2 | 🌐 Kotlin | 📅 2026-11-25 - Screen and audio recording and streaming app, no root required `MIT`
* [SimpleWear](https://play.google.com/store/apps/details?id=com.thewizrd.simplewear) - A simple app for controlling your Android devices from your WearOS watch `Apache-2.0` [(Source code)](https://github.com/SimpleAppProjects/SimpleWear) ⭐ 200 | 🐛 2 | 🌐 Kotlin | 📅 2026-08-30
* [Screen Recorder](https://github.com/muhammadhaseebiqbal-dev/Screen-Recorder) ⭐ 183 | 🐛 9 | 🌐 Kotlin | 📅 2026-11-27 - Screen recorder with internal audio capture routed through Shizuku. `MIT`
* [VineOS](https://github.com/Hexadecinull/VineOS) ⭐ 181 | 🐛 12 | 🌐 Kotlin | 📅 2026-11-30 - Android VM engine; Shizuku probes shell privileges for the no-root ADB and wireless debugging path. `GPL-3.0`
* [krude](https://github.com/KusStar/krude) ⭐ 170 | 🐛 0 | 🌐 Kotlin | 📅 2025-08-13 - All-in-one app and workflow launcher. Uses Shizuku for process killing and file management `MIT`
* [AppBooster](https://github.com/androidexpert35/AppBooster) ⭐ 134 | 🐛 10 | 🌐 Kotlin | 📅 2026-07-20 - GUI for Android's builtin `dex2oat` utility, allowing DEX code of installed apps to be re-optimized `Apache-2.0`
* [OnStop2FinishAndRemoveTask](https://github.com/takusan23/OnStop2FinishAndRemoveTask) ⭐ 105 | 🐛 2 | 🌐 Kotlin | 📅 2026-09-18 - Automatically close selected apps when you exit them to save power and memory `Apache-2.0`
* [PoC-Deployer-System](https://github.com/wqry085/PoC-Deployer-System) ⭐ 99 | 🐛 0 | 🌐 Java | 📅 2026-02-16 - Exploits CVE-2024-31317 for Zygote injection, integrating remote terminal and file transfer capabilities `MIT`
* [NotiFixer](https://github.com/dkajan19/NotiFixer) ⭐ 98 | 🐛 0 | 🌐 Kotlin | 📅 2026-08-06 - Android utility to make notifications persistent/undismissable using Shizuku `MIT`
* [KeiOS](https://github.com/hosizoraru/KeiOS) ⭐ 88 | 🐛 1 | 🌐 Kotlin | 📅 2026-10-27 - System utility console with a local MCP server, GitHub release tracking, privileged installs via Shizuku or root, and Blue Archive helper tools `Apache-2.0`
* [telegram-rc](https://github.com/telegram-sms/telegram-rc) ⭐ 71 | 🐛 0 | 🌐 Kotlin | 📅 2026-05-26 - Remote control your device via Telegram messages `BSD 3-Clause`
* [TinyKit](https://github.com/Order52/tinykit) ⭐ 61 | 🐛 1 | 🌐 Java | 📅 2026-11-26 - 39 KB toolbox of one-tap Shizuku tweaks: hide developer options, ad-blocking DNS, per-app camera/mic and background blocking, APK backup, cache cleaning, free hotspot and Shizuku start/stop. `MIT`
* [Device Watch](https://github.com/jrs8205/Device-Watch) ⭐ 52 | 🐛 0 | 🌐 Kotlin | 📅 2026-11-22 - Offline device monitor with widgets, per-app usage insights and a charging screensaver; optional Shizuku access reveals battery statistics, real CPU/GPU load and temperatures. `GPL-3.0`
* [abCheck](https://github.com/abanana84/abCheck) ⭐ 39 | 🐛 11 | 🌐 Kotlin | 📅 2026-11-01 - Device and system diagnostics with hardware info, tests, live monitors and battery tools; Shizuku unlocks additional read-only diagnostics `Apache-2.0`
* [Fern](https://github.com/wized2/Fern) ⭐ 36 | 🐛 10 | 🌐 Kotlin | 📅 2026-12-01 - Material 3 live system monitor for CPU, RAM, storage, battery, thermal and network; Shizuku/root Advanced mode for real per-app CPU/RAM, thermals and force-stop. `MIT`
* [silent-alarm](https://github.com/izumisagirii/silent-alarm) ⭐ 31 | 🐛 0 | 🌐 Kotlin | 📅 2026-10-05 - Earphone-first alarm clock that keeps alarms alive on aggressive OEM ROMs with a Shizuku or root watchdog that restarts the app. `AGPL-3.0`
* [HiddenAlarmRevealer](https://github.com/AhmetCanArslan/HiddenAlarmRevealer) ⭐ 27 | 🐛 0 | 🌐 Java | 📅 2026-04-04 - Find the reason why the alarm icon is active in the status bar `Proprietary`
* [IrisShot](https://github.com/raging-flames/IrisShot) ⭐ 14 | 🐛 0 | 🌐 Kotlin | 📅 2026-07-25 - Scrolling-screenshot tool for Android games that auto-scrolls and stitches long captures using MediaProjection or Shizuku-powered shell capture. `Proprietary`
* [Rainy Screenshot](https://github.com/CATMIAOZHI/RainyScreenShot/blob/main/README_EN.md) ⭐ 14 | 🐛 0 | 🌐 Kotlin | 📅 2026-10-09 - Silent screenshots and screen recording through a Shizuku or Porter privileged shell instead of MediaProjection. `Proprietary`
* [PhoneDiagnosticTool](https://github.com/ScoobyDouche/PhoneDiagnosticTool) ⭐ 10 | 🐛 0 | 🌐 Kotlin | 📅 2026-11-21 - On-device phone diagnostics for CPU, GPU, battery, RAM, storage, sensors and display, with optional Shizuku/root elevated readings. `MIT`
* [Mafza](https://github.com/yshalsager/Mafza) ⭐ 3 | 🐛 5 | 🌐 Kotlin | 📅 2026-11-27 - Emergency actions runner with one configurable profile, external emergency triggers, and a safe Dry Run mode `Proprietary`

### Network

* [sing-box](https://f-droid.org/packages/io.nekohasekai.sfa/) - Universal proxy platform. Uses Shizuku for per-app proxying `GPL-3.0` [(Source code)](https://github.com/SagerNet/sing-box) ⭐ 40,545 | 🐛 438 | 🌐 Go | 📅 2026-12-01
* [WG Tunnel](https://github.com/wgtunnel/android) ⭐ 3,417 | 🐛 109 | 🌐 Kotlin | 📅 2026-12-03 - A FOSS Android client for WireGuard and AmneziaWG with auto-tunneling. `MIT`
* [ShizuWall](https://github.com/AhmetCanArslan/ShizuWall) ⭐ 2,620 | 🐛 4 | 🌐 Kotlin | 📅 2026-12-02 ✨ - Open-source app firewall that doesn't depend on VPNs or root `GPL-3.0`
* [RKNHardering](https://github.com/xtclovver/RKNHardering) ⭐ 1,512 | 🐛 9 | 🌐 Kotlin | 📅 2026-07-26 - Detects VPN/proxy circumvention tooling on-device using community-verified checks, with privileged probes via Shizuku or Root. `AGPL-3.0`
* [Dolphy-App](https://github.com/unvoiddd/Dolphy-App) ⭐ 1,138 | 🐛 21 | 🌐 Kotlin | 📅 2026-11-07 - NFC, BLE, and IR multi-tool for wireless protocol research `GPL-3.0`
* [Traffic Light](https://play.google.com/store/apps/details?id=com.leekleak.trafficlight) - A persistent network speed tracker in your status bar `GPL-3.0` [(Source code)](https://github.com/leekleak/traffic-light) ⭐ 967 | 🐛 17 | 🌐 Kotlin | 📅 2026-12-02
* [ADNS](https://github.com/eyalm2000/adns) ⚠️ Archived - DNS-based ad blocker for Android `MIT`
* [delta](https://github.com/supershadoe/delta) ⭐ 600 | 🐛 19 | 🌐 Kotlin | 📅 2026-12-02 ✨ - Hotspot manager using Shizuku `BSD-3-Clause`
* [de1984](https://github.com/dorumrr/de1984) ⭐ 535 | 🐛 2 | 🌐 Kotlin | 📅 2026-11-18 - App firewall without using an VPN; can also manage packages `MIT`
* [NetworkSwitch](https://github.com/aunchagaonkar/NetworkSwitch) ⭐ 507 | 🐛 26 | 🌐 Kotlin | 📅 2026-09-27 - Android app for 4G/5G network mode switching `GPL-3.0`
* [Shizzi](https://github.com/carlelieser/shizzi) ⭐ 390 | 🐛 18 | 🌐 Kotlin | 📅 2026-11-25 - Rootless Wi-Fi tethering bypass via Shizuku `Proprietary`
* [wifi-password-manager](https://github.com/Khh-vu/wifi-password-manager) ⭐ 354 | 🐛 4 | 🌐 Kotlin | 📅 2026-11-23 - Simple app using Shizuku to manage & view saved Wi-Fi passwords `MIT`
* [Network Scanner](https://github.com/usamaiqb/network-scanner) ⭐ 294 | 🐛 7 | 🌐 Kotlin | 📅 2026-11-30 - Offline, privacy-focused scanner that discovers devices on your local network with hostnames, open ports and device types, using Shizuku or root to read the ARP table so MAC addresses and vendors show on Android 10+ `GPL-3.0`
* [WiFiList](https://play.google.com/store/apps/details?id=tk.zwander.wifilist) `Paid` 💰 - View your saved WiFi passwords on Android 11 and later without root `Proprietary` [(Source code)](https://github.com/zacharee/WiFiList) ⭐ 277 | 🐛 9 | 🌐 Kotlin | 📅 2025-01-18
* [FireWall Blocks](https://github.com/shynoiddev/FireWall-Blocks) ⭐ 246 | 🐛 11 | 🌐 Kotlin | 📅 2026-07-09 - Dual-mode firewall: blocks internet access using Shizuku or a standard local VPN interface or both. `MIT`
* [bunnylock](https://github.com/btsearch/bunnylock) ⭐ 210 | 🐛 0 | 🌐 Kotlin | 📅 2026-11-25 - Lock 2G/3G/4G/5G bands, RATs, frequencies and cells without root, picking the best backend available (Qualcomm, MediaTek, Pixel Tensor, Exynos, radio HAL) `GPL-3.0`
* [NetToggle](https://github.com/Dhangofa/NetToggle) ⭐ 92 | 🐛 3 | 🌐 Java | 📅 2026-10-13 - A lightweight Android Quick Settings tile to force 5G Only, 4G Only and preferred network modes using Root or Shizuku `GPL-3.0`
* [CellReader](https://play.google.com/store/apps/details?id=dev.zwander.cellreader) `Paid` 💰 - Can read cell tower info on Android `MIT` [(Source code)](https://github.com/zacharee/CellReader) ⭐ 91 | 🐛 0 | 🌐 Kotlin | 📅 2025-09-20
* [Hostman](https://github.com/LinZong/Hostman) ⭐ 59 | 🐛 0 | 🌐 Kotlin | 📅 2025-12-31 `Root` - Preview & edit the /etc/hosts file `MIT`
* [NetManager](https://github.com/DottoXD/NetManager) ⭐ 58 | 🐛 1 | 🌐 Dart | 📅 2026-12-01 - Material cell-network monitor for 4G/5G NR with tower map, drive tests and speed tests; a Shizuku shell bridge unlocks extra network data. `GPL-3.0`
* [EasySpot](https://github.com/EasySpotApp/EasySpot) ⭐ 57 | 🐛 1 | 🌐 Kotlin | 📅 2025-10-26 - An app that allows you to turn on your hotspot remotely via Bluetooth - think Apple Continuity, but for everyone `GPL-3.0`
* [NaiveproxyForAndroid](https://github.com/Dobiec/NaiveproxyForAndroid) ⭐ 49 | 🐛 2 | 🌐 Java | 📅 2024-10-30 - A simple application to run Naiveproxy on Android `MIT`
* [hikari-adblock](https://github.com/codegeasse1/hikari-adblock) ⭐ 45 | 🐛 3 | 🌐 Kotlin | 📅 2026-09-11 - No-root ad/tracker/malware blocker with local VPN DNS filter plus Shizuku iptables/nftables firewall modes `GPL-3.0`
* [Bluetooth Bouncer](https://github.com/harvzor/android-bluetooth-bouncer) ⭐ 18 | 🐛 3 | 🌐 Kotlin | 📅 2026-05-10 - Per-device Bluetooth auto-connect control that stays paired; policy enforced via Shizuku. `GPL-3.0`
* [hotspot\_channel\_setter](https://github.com/Lorax121/hotspot_channel_setter) ⭐ 12 | 🐛 0 | 🌐 Dart | 📅 2026-09-27 - Lists and applies the Wi-Fi hotspot SoftAP 2.4/5 GHz channel via Shizuku or root and persists the choice across reboots. `Proprietary`
* [EtherTether](https://github.com/oytuncagil/ethertether) ⭐ 10 | 🐛 4 | 🌐 Kotlin | 📅 2026-11-30 - Ethernet tethering with a fixed IPv4 address of your choice (for example for link-local devices) or normal DHCP, for any USB-C Ethernet adapter; profiles, Quick Settings tile, widget and automatic start on plug-in `Apache-2.0 OR GPL-3.0-or-later`
* [MaybeEdgeScanner](https://github.com/maybeknott/MaybeEdgeScanner) ⭐ 10 | 🐛 11 | 🌐 Java | 📅 2026-08-17 - Route-pairing network scanner probing TCP/TLS/HTTP targets, with optional Shizuku-assisted radio diagnostics. `AGPL-3.0`
* [Quintz](https://github.com/corgilittlelegs/Quintz) ⭐ 9 | 🐛 1 | 🌐 Kotlin | 📅 2026-10-08 - Rootless Wi-Fi band locker and BSSID steering tool that pins Android to 5/6 GHz via Shizuku, with AP telemetry and an RF direction finder. `MIT`
* [NetSwitcher](https://github.com/nd4y/netswitcher) ⭐ 8 | 🐛 1 | 🌐 Kotlin | 📅 2026-10-22 - Fast Wi-Fi, mobile-data and Ethernet switching via app, shortcut, widget or QS tile using Shizuku or root. `Proprietary`
* [nobita](https://github.com/duhow/nobita) ⭐ 5 | 🐛 0 | 🌐 Kotlin | 📅 2026-09-20 - Records Bluetooth HCI traffic into Wireshark-compatible PCAPNG files on-device using Shizuku. `Proprietary`
* [WiFi Portal](https://github.com/lovitus/wifiportal) ⭐ 5 | 🐛 0 | 🌐 Java | 📅 2026-05-03 - Applies captive-portal probe settings via Shizuku with backup, verify-before-write and regional presets. `Proprietary`
* [FindMyDevice](https://gitlab.com/fmd-foss/fmd-android) - Secure & open-source alternative to Google's FindMyDevice service. `GPL-3.0`

### Patching

* [Morphe](https://morphe.software/) - User-friendly YouTube patcher based on Universal-ReVanced-Manager `GPL-3.0` [(Source code)](https://github.com/MorpheApp/morphe-manager) ⭐ 11,128 | 🐛 9 | 🌐 Kotlin | 📅 2026-12-03
* [LSPatch](https://github.com/JingMatrix/LSPatch) ⭐ 4,494 | 🐛 15 | 🌐 Kotlin | 📅 2026-11-15 - A non-root Xposed framework extending from LSPosed `GPL-3.0`
* [NPatch](https://github.com/7723mod/NPatch) ⭐ 2,914 | 🐛 20 | 🌐 Kotlin | 📅 2026-12-01 ✨ - Rootless LSPosed-based Xposed framework that injects the Xposed API into target APKs `GPL-3.0`
* [Universal-ReVanced-Manager](https://github.com/Jman-Github/Universal-Patch-Manager) ⭐ 1,482 | 🐛 28 | 🌐 Kotlin | 📅 2026-12-03 - ReVanced patcher that has extra features the official manager doesn't have `GPL-3.0`

### Power management

* [NoMoreBackground](https://f-droid.org/packages/com.adilhanney.no_more_background/) ✨ - A fire-and-forget program to stop Android apps from running in the background `GPL-3.0` [(Source code)](https://github.com/adil192/no_more_background) ⭐ 399 | 🐛 13 | 🌐 Dart | 📅 2026-11-01
* [EnforceDoze](https://f-droid.org/packages/com.akylas.enforcedoze/) ✨ - Enable Doze mode immediately after screen off and turn off motion sensing to get best battery life `GPL-3.0` [(Source code)](https://github.com/Akylas/EnforceDoze) ⭐ 376 | 🐛 24 | 🌐 Java | 📅 2026-07-26
* [RebootNya](https://github.com/daisukiKaffuChino/RebootNya) ⭐ 303 | 🐛 6 | 🌐 Kotlin | 📅 2026-08-20 - Advanced reboot menu with Shizuku support `Apache-2.0`
* [ScreenOff](https://github.com/WuDi-ZhanShen/ScreenOff) ⭐ 271 | 🐛 13 | 🌐 Java | 📅 2025-01-14 - Turn off your Android's screen without entering standby/sleep mode `Proprietary`
* [BatStats](https://github.com/mlm-games/BatStats) ⭐ 247 | 🐛 3 | 🌐 Kotlin | 📅 2026-12-01 - Battery monitor with stats via Shizuku `GPL-3.0`
* [Battery-Monitor](https://github.com/tswistak/Battery-Monitor) ⭐ 132 | 🐛 41 | 🌐 Kotlin | 📅 2026-12-02 - Track and log battery capacity and parameters over time using Shizuku `GPL-3.0`
* [sleep-timer](https://github.com/Xitee1/sleep-timer) ⭐ 75 | 🐛 5 | 🌐 Kotlin | 📅 2026-11-29 - Sleep timer that can pause media, and turn off WIFI/Bluetooth/Display `GPL-3.0`
* [Amply](https://github.com/d4rken-org/amply) ⭐ 73 | 🐛 28 | 🌐 Kotlin | 📅 2026-12-01 - Easy control of charging limits. Temporarily allows one full charge, then automatically restores your protective charge limit `GPL-3.0`
* [zukulock](https://github.com/tiendnm/zukulock) ⭐ 53 | 🐛 0 | 🌐 Kotlin | 📅 2025-08-19 - Very lightweight app that locks the screen when launched. Helps reduce wear on the power button `MIT`
* [Stop](https://github.com/burakgon/stop) ⭐ 43 | 🐛 5 | 🌐 Kotlin | 📅 2026-10-26 - Background app blocker that force-stops selected apps after you leave them via Shizuku, with new-install prompts and Play-safe updates `GPL-3.0`
* [battery-stats-changer](https://github.com/superisuer/battery-stats-changer) ⭐ 28 | 🐛 0 | 🌐 Java | 📅 2025-12-28 - Open source app to visually change battery data via Shizuku `GPL-3.0`
* [volt](https://github.com/lebiggg/volt) ⭐ 22 | 🐛 3 | 🌐 Kotlin | 📅 2026-06-11 - Greenify successor: scored app hibernation with UnifiedPush wake-on-push via Shizuku `GPL-3.0`
* [USB PD Bypass](https://github.com/ONDER1E/usbpdbs) ⭐ 20 | 🐛 0 | 🌐 Kotlin | 📅 2026-04-12 - Toggles USB PD battery-bypass mode at charge thresholds via Shizuku with self-healing recovery. `Proprietary`
* [Battery](https://github.com/zhyang18/Battery/blob/main/README_EN.md) ⭐ 18 | 🐛 1 | 🌐 Kotlin | 📅 2026-11-27 - Battery health and hardware analysis; Shizuku provides the elevated shell for deep battery parameter reads. `MIT`
* [BatteryWatch](https://github.com/FoxSoftware-code/BatteryWatch) ⭐ 7 | 🐛 2 | 🌐 Kotlin | 📅 2026-12-02 - Shows what drains your battery from batterystats, monitors charging (rate, capacity, overheating) and applies reversible fixes; with Shizuku it restricts and force-stops apps directly. No internet permission. `MIT`
* [DozeTap](https://github.com/dhruvanbhalara/DozeTap) ⭐ 6 | 🐛 0 | 🌐 Kotlin | 📅 2026-10-25 - Screen timeout presets that grant WRITE\_SECURE\_SETTINGS in one tap through Shizuku. `Apache-2.0`
* [ShizuPulse](https://github.com/aianime0012-coder/shizupulse) ⭐ 6 | 🐛 1 | 🌐 Kotlin | 📅 2026-11-28 - Power and performance profile manager using Shizuku for battery saver, fixed performance mode, refresh rate, animation scales, cached-app freezer, and per-app game/standby controls. `GPL-3.0`
* [wakelogs](https://github.com/dernikiausd/wakelogs) ⭐ 4 | 🐛 1 | 🌐 Kotlin | 📅 2026-07-18 - Analyzes display wakeups, CPU activity, alarms and device rest with Shizuku-based system diagnostics. `GPL-3.0`
* [Batt](https://gitlab.com/narektor/batt) - A simple app that shows battery status information on Android 14 and later. `GPL-3.0`
* [PULSE // BATTERY](https://github.com/privshell/pulse-battery) - Overnight per-app alarm-wakeup report with verified one-tap standby restrict and revert, plus wake lock and alarm diagnostics, Doze controls and APK backup `MIT`

### Privacy

* [Amarok-Hider](https://apt.izzysoft.de/fdroid/index/apk/deltazero.amarok.foss) - Hide your private files and Android apps with just one click `Apache-2.0` [(Source code)](https://github.com/deltazefiro/Amarok-Hider) ⭐ 3,369 | 🐛 64 | 🌐 Java | 📅 2026-08-11
* [Monica](https://github.com/Monica-Pass/Monica) ⭐ 1,300 | 🐛 21 | 🌐 Kotlin | 📅 2026-12-03 - Local-first Bitwarden/KeePass password vault with TOTP; Shizuku keeps autofill protection running in the background. `GPL-3.0`
* [anubis](https://github.com/sogonov/anubis) ⭐ 1,252 | 🐛 57 | 🌐 Kotlin | 📅 2026-10-09 - App manager that freezes/unfreezes app groups based on VPN state via Shizuku pm disable, so frozen apps cannot detect or bypass the VPN. `MIT`
* [AppLock](https://github.com/aload0/AppLock) ⚠️ Archived ✨ - Lock sensitive apps with a PIN and optionally biometrics `MIT`
* [PrivacyFlip](https://f-droid.org/packages/io.github.dorumrr.privacyflip/) - Manage your device privacy based on lock/unlock state `MIT` [(Source code)](https://github.com/dorumrr/privacyflip) ⭐ 341 | 🐛 2 | 🌐 Kotlin | 📅 2026-11-19
* [AntiForensic-Tools](https://github.com/bakad3v/Android-AntiForensic-Tools) ⭐ 221 | 🐛 1 | 🌐 Kotlin | 📅 2026-11-25 - An application designed to silently protect user data from powerful adversaries `GPL-3.0`
* [AppOpsNext](https://github.com/1zumiii/AppOpsNext) ⭐ 199 | 🐛 2 | 🌐 Kotlin | 📅 2026-11-30 - Android 15+ AppOps manager with permission templates, batch changes, install history and diagnostics via Shizuku `GPL-3.0`
* [AvarionX-Android-Antivirus](https://github.com/phsycologicalFudge/AvarionX-Android-Antivirus) ⭐ 100 | 🐛 1 | 🌐 Dart | 📅 2026-11-07 - On-device antivirus with local malware/APK scanning, download monitoring and DNS filtering; Shizuku powers ransomware-style behaviour monitoring `MPL-2.0`
* [Privacify](https://github.com/robinsrk/privacify) ⭐ 81 | 🐛 2 | 🌐 Kotlin | 📅 2026-07-28 - Privacy control center: permission scanner, sensor-usage timeline and privacy score, with Root/Shizuku advanced hardware controls. `Apache-2.0`
* [RedirectGuard](https://github.com/rdevz-ph/RedirectGuard) ⭐ 28 | 🐛 0 | 🌐 Kotlin | 📅 2026-11-08 - Intercepts unwanted ad redirects and deep links to prompt before opening external apps, terminating redirected processes with Shizuku `Apache-2.0`
* [PhoneGuard](https://github.com/monarchsofchaos004-gif/phoneguard) ⭐ 2 | 🐛 0 | 🌐 Kotlin | 📅 2026-10-25 - Guards an elderly relative's phone against apps that take over the screen; with Shizuku it force-stops or disables the offender and revokes its overlay and accessibility access. Remote rescue via encrypted ntfy. Alpha. `MIT`

### Productivity

* [Curbox](https://f-droid.org/packages/neth.iecal.curbox/) ✨ - Tool to reduce screen addiction and view usage analytics `GPL-3.0` [(Source code)](https://github.com/curbox-app/curbox-android) ⭐ 1,629 | 🐛 33 | 🌐 Kotlin | 📅 2026-12-03
* [Sefirah](https://github.com/shrimqy/Sefirah-Android) ⭐ 1,018 | 🐛 43 | 🌐 Kotlin | 📅 2026-10-15 - Windows-Android integration for clipboard, notification, file, SMS and call sync; Shizuku enables clipboard on Android 10+. `GPL-3.0`
* [DetoxDroid](https://github.com/flxapps/DetoxDroid) ⭐ 576 | 🐛 45 | 🌐 Kotlin | 📅 2026-12-01 - Digital Detoxing: Use your phone rather than letting your phone use you `GPL-3.0`
* [Cresto](https://github.com/Nevodev/Cresto) ⭐ 361 | 🐛 11 | 🌐 Kotlin | 📅 2026-11-21 - To-do app with AI capture, calendar sync and reminders; its Quick Settings current-screen extraction captures the screen through Shizuku shell access. `Apache-2.0`
* [HyperCopy](https://github.com/1812z/HyperCopy) ⭐ 208 | 🐛 4 | 🌐 Kotlin | 📅 2026-08-05 - Clipboard-to-app jump tool watching copied links and opening them directly in the right app via Shizuku or LSPosed monitoring. `Proprietary`
* [input-leaf](https://github.com/anasvhora284/input-leaf) ⭐ 85 | 🐛 15 | 🌐 Kotlin | 📅 2026-11-30 - Android client for Input Leap/Deskflow: control your phone with your PC mouse and keyboard over LAN using Shizuku input injection, no root. `Apache-2.0`
* [ClipHistory](https://github.com/saroo98/cliphistory-android) ⭐ 34 | 🐛 1 | 🌐 Kotlin | 📅 2026-11-16 - ClipHistory seamlessly saves the text you copy, so you can find and copy it again later. Works with any keyboard, with one-tap copy from Quick Settings and a super clean, highly customizable design. Passwords auto-delete if you want, and screenshots are blocked. Encrypted, private and 100% offline. `MIT`
* [quickdash](https://github.com/Balajitechlabs/quickdash) ⭐ 33 | 🐛 0 | 🌐 Kotlin | 📅 2026-12-02 - Floating productivity dashboard with UPI/PayPal collection and chat shortcuts; a Shizuku bridge unlocks privileged system capabilities. `GPL-3.0`
* [Blink](https://github.com/character-flat/Blink) ⭐ 26 | 🐛 1 | 🌐 Kotlin | 📅 2026-10-19 - A persistent, highly customizable 20-20-20 rule eye-care timer that uses Shizuku to whitelist itself from Android's battery optimizations `GPL-3.0`

### Quick settings

* [PrivateDNSAndroid](https://github.com/karasevm/PrivateDNSAndroid) ⭐ 1,080 | 🐛 12 | 🌐 Kotlin | 📅 2026-10-29 - Quick settings tile to switch active private DNS server `MIT`
* [Quick-Tile Settings](https://f-droid.org/packages/com.rbn.qtsettings/) - QS tiles for toggling USB debugging and switching private DNS hosts `GPL-3.0` [(Source code)](https://github.com/RBN-Apps/Quick-Tile-Settings) ⭐ 474 | 🐛 16 | 🌐 Kotlin | 📅 2026-11-30
* [Better Internet Tiles](https://play.google.com/store/apps/details?id=be.casperverswijvelt.unifiedinternetqs) - Bring back Wi-Fi and mobile data tiles on Android 12 or higher + a better-unified internet tile `GPL-3.0` [(Source code)](https://github.com/CasperVerswijvelt/Better-Internet-Tiles) ⭐ 265 | 🐛 32 | 🌐 Kotlin | 📅 2025-05-12
* [DNS Toggle](https://f-droid.org/packages/com.ericlowry.dnstoggle/) - Quick Settings tile for Private DNS toggling and configuration, with optional advanced automation. `MIT` [(Source code)](https://github.com/ELowry/DNSToggle) ⭐ 179 | 🐛 5 | 🌐 Kotlin | 📅 2026-12-03
* [Private DNS Quick Setting](https://apt.izzysoft.de/fdroid/index/apk/com.flashsphere.privatednsqs) - QS tile for toggling the private DNS setting on or off `GPL-3.0` [(Source code)](https://github.com/flashsphere/private-dns-qs) ⭐ 158 | 🐛 1 | 🌐 Kotlin | 📅 2026-11-27
* [SensorsOff](https://github.com/LinerSRT/SensorsOff) ⭐ 110 | 🐛 2 | 🌐 Java | 📅 2023-09-17 - Enable/Disable device sensors via quick settings `Apache-2.0`
* [AlwaysOnDisplayToggle](https://f-droid.org/packages/org.alberto97.aodtoggle/) - An Android quick setting to toggle Always on Display `MIT` [(Source code)](https://github.com/Alberto97/AlwaysOnDisplayToggle) ⭐ 90 | 🐛 1 | 🌐 Kotlin | 📅 2026-10-03
* [DataSimTile](https://github.com/Mygod/DataSimTile) ⭐ 66 | 🐛 0 | 🌐 Java | 📅 2026-08-08 - Tile to switch the default mobile data SIM `Apache-2.0`
* [DisplayToggle](https://f-droid.org/packages/io.github.ulysseszh.displaytoggle/) - Provides quick settings tile and shortcuts to turn off the display without locking the screen or stopping foreground running apps `MIT` [(Source code)](https://github.com/UlyssesZh/DisplayToggle) ⭐ 23 | 🐛 2 | 🌐 Kotlin | 📅 2025-09-20
* [Tooler](https://github.com/jehan593/tooler) ⭐ 14 | 🐛 0 | 🌐 Kotlin | 📅 2026-12-02 - Quick Settings tiles for lock screen, private DNS, grayscale and charging, executed through Shizuku. `MIT`
* [ManualRotate](https://github.com/Verisonder/ManualRotate) ⭐ 7 | 🐛 0 | 🌐 Kotlin | 📅 2026-08-11 - Quick-settings tile switching portrait/landscape without rotating the phone; optional Shizuku override for apps that lock orientation. `GPL-3.0`

### Software management

* [Canta](https://play.google.com/store/apps/details?id=io.github.samolego.canta) ✨ - Uninstall any app without root `LGPL-3.0` [(Source code)](https://github.com/samolego/Canta) ⭐ 8,044 | 🐛 42 | 🌐 Kotlin | 📅 2026-12-02
* [Hail](https://f-droid.org/packages/com.aistra.hail/) ✨ - Freeze, hide, or disable any app. Create and organize app groups that can be frozen with one click. `GPL-3.0` [(Source code)](https://github.com/aistra0528/Hail) ⭐ 7,593 | 🐛 183 | 🌐 Kotlin | 📅 2026-11-26
* [Island](https://play.google.com/store/apps/details?id=com.oasisfeng.island) - Isolate and clone apps for privacy protection and parallel running `Apache-2.0` [(Source code)](https://github.com/oasisfeng/island) ⭐ 4,019 | 🐛 758 | 🌐 Java | 📅 2025-04-24
* [Blocker](https://github.com/lihenggui/blocker) ⭐ 2,534 | 🐛 14 | 🌐 Kotlin | 📅 2026-12-03 - Enable/disable Android components such as activities, services, receivers, and providers `Apache-2.0`
* [MMRL](https://github.com/MMRLApp/MMRL) ⭐ 2,290 | 🐛 11 | 🌐 Kotlin | 📅 2026-11-12 `Root` - Manage your Magisk module repository `GPL-3.0`
* [Inure App Manager](https://play.google.com/store/apps/details?id=app.simple.inure.play) `15-day trial` `IAP` 💰 - Android app manager for both rooted and non-rooted devices `GPL-3.0` [(Source code)](https://github.com/Hamza417/Inure) ⭐ 2,027 | 🐛 1 | 🌐 Kotlin | 📅 2026-12-02
* [UpgradeAll](https://f-droid.org/packages/net.xzos.upgradeall/) - Check updates for Android apps, Magisk modules and more! `GPL-3.0` [(Source code)](https://github.com/DUpdateSystem/UpgradeAll) ⭐ 1,362 | 🐛 35 | 🌐 Kotlin | 📅 2026-11-28
* [Package Manager](https://play.google.com/store/apps/details?id=com.smartpack.packagemanager) - A powerful app to manage both system and user apps `GPL-3.0` [(Source code)](https://github.com/SmartPack/PackageManager) ⭐ 884 | 🐛 77 | 🌐 Java | 📅 2026-11-29
* [Thor](https://play.google.com/store/apps/details?id=com.valhalla.thor) - App manager with freeze and install capabilities. `GPL-3.0` [(Source code)](https://github.com/trinadhthatakula/Thor) ⭐ 680 | 🐛 18 | 🌐 Kotlin | 📅 2026-12-02
* [Buge App Manager](https://github.com/BugeStudioTeam/Buge-App-Manager) ⭐ 373 | 🐛 1 | 🌐 Kotlin | 📅 2026-11-30 - An app manager focusing on permission management `GPL-3.0`
* [FreezeYou](https://f-droid.org/packages/cf.playhi.freezeyou/) - Improve your device's speed and battery life by freezing crappy software manually or semi-automatically `Apache-2.0` [(Source code)](https://github.com/FreezeYou/FreezeYou) ⭐ 276 | 🐛 35 | 🌐 Kotlin | 📅 2026-12-01
* [AppManagerNG](https://github.com/SysAdminDoc/AppManagerNG) ⭐ 225 | 🐛 72 | 🌐 Java | 📅 2026-11-22 - Fork of [AppManager](https://github.com/muntashirakon/appmanager) ⭐ 9,793 | 🐛 199 | 🌐 Java | 📅 2026-11-03 to inspect, debloat, back up, freeze and control Android apps; works with Shizuku, ADB, Dhizuku or root. `GPL-3.0`
* [Minimal Kernel Manager](https://github.com/zenithblue-oss/mkm) ⭐ 206 | 🐛 9 | 🌐 Kotlin | 📅 2026-11-18 - Kernel manager and system monitor with battery stats, apply-on-boot and hidden-app support via Shizuku or root. `GPL-3.0`
* [krude](https://github.com/KusStar/krude) ⭐ 170 | 🐛 0 | 🌐 Kotlin | 📅 2025-08-13 - All-in-one app and workflow launcher `MIT`
* [ADB Application Manager Pro](https://github.com/Bingblop/ADB-Root-Toolbox) ⭐ 166 | 🐛 2 | 🌐 JavaScript | 📅 2026-12-02 - All-in-one app and device manager for debloating, freezing, installing, backing up and tweaking hidden settings through Shizuku or ADB. `GPL-3.0`
* [AppVaultX](https://github.com/sunilpaulmathew/AppVaultX) ⭐ 165 | 🐛 11 | 🌐 Java | 📅 2026-11-06 - High-performance app manager powered by Shizuku `GPL-3.0`
* [DisabledLauncher](https://github.com/voruti/DisabledLauncher) ⭐ 145 | 🐛 13 | 🌐 Kotlin | 📅 2026-12-02 - Android app that disables unused apps while still allowing convenient access to them `MIT`
* [AppDualZuku](https://github.com/nathanatgit/AppDualZuku) ⭐ 44 | 🐛 3 | 🌐 Kotlin | 📅 2026-08-19 - Manages multiple app instances in isolated or shared workspaces (managed profiles) using Shizuku, with an optional root backend. `Proprietary`
* [Dexor](https://github.com/DeveshTone/Dexor) ⭐ 44 | 🐛 4 | 🌐 Kotlin | 📅 2026-09-07 - Ahead-of-time (AOT) bytecode compilation and dexopt runtime manager for Android applications `MIT`
* [CloneSpace](https://github.com/udmodz0/adb-cloner) ⭐ 41 | 🐛 3 | 🌐 Kotlin | 📅 2026-10-11 - App cloner and isolated multi-user workspace powered by Shizuku that runs extra copies of apps in separate profiles without duplicating APKs or needing a PC. `Apache-2.0`
* [DroidUtility](https://github.com/DroidUtility/DroidUtility) ⭐ 41 | 🐛 5 | 🌐 Kotlin | 📅 2026-12-02 - Non-root utility suite for debloating, system tweaks and privileged shell execution through Shizuku, aimed at mobile-only developers. `MIT`
* [CloneCat](https://github.com/AhmetCanArslan/CloneCat) ⭐ 37 | 🐛 1 | 🌐 Kotlin | 📅 2026-11-21 - Clone and manage apps across work profile, private space, dual apps, and secondary users with home screen shortcuts `GPL-3.0`
* [Appslim](https://github.com/Horizen5/Appslim/blob/master/docs/README_en.md) ⭐ 17 | 🐛 0 | 🌐 Kotlin | 📅 2026-11-02 - Android runtime analyzer profiling launch behavior, CPU/memory and Dex calls, then slimming apps through hooks, rules and Shizuku or root actions. `Proprietary`
* [Youki Users](https://github.com/mrYouki/Youki-Users) ⭐ 15 | 🐛 0 | 🌐 Kotlin | 📅 2026-10-04 ✨ - Standalone Android multi-user manager to create, switch and delete user profiles with custom photos. `GPL-3.0`
* [User-Hopper](https://github.com/dlawoals2713/User-Hopper) ⭐ 7 | 🐛 0 | 🌐 Java | 📅 2026-10-15 - Create, start, stop and delete guest and secondary users on devices where the maker disabled multi-user support `GPL-3.0`
* [Insular](https://f-droid.org/packages/com.oasisfeng.island.fdroid/) - Complete FLOSS fork of Island `Apache-2.0` [(Source code)](https://gitlab.com/secure-system/Insular)
* [VOID // APPS](https://github.com/privshell/void-apps) - Shizuku app manager: suspend, disable, debloat presets, permissions and AppOps, autostart, per-app network block, APK/XAPK installer and cleaner. Every change is read back from Android `MIT`

### Task manager

* [TaskManager](https://github.com/RohitKushvaha01/TaskManager) ⭐ 734 | 🐛 5 | 🌐 C++ | 📅 2026-12-01 ✨ - A Task Manager for Android. Killing processes requires root access. `Apache-2.0`
* [shappky](https://github.com/YasserNull/shappky) ⭐ 668 | 🐛 19 | 🌐 Kotlin | 📅 2026-10-19 ✨ - A simple app to boost performance by stopping background apps. `GPL-3.0`
  * [ReAppzuku](https://github.com/gree1d/ReAppzuku) ⭐ 238 | 🐛 0 | 🌐 Java | 📅 2026-09-20 - Fork of Appzuku to control and manage background applications `GPL-3.0`
  * [Appzuku](https://github.com/northmendo/Appzuku) ⭐ 218 | 🐛 1 | 🌐 Java | 📅 2026-03-29 - Fork of shappky with scheduled cleanup, background restriction, kill history and Shizuku/root support `GPL-3.0`
* [Running Services Monitor](https://play.google.com/store/apps/details?id=me.biplobsd.rsm) - Monitor running services on your Android device `MIT` [(Source code)](https://github.com/biplobsd/running_services_monitor) ⭐ 495 | 🐛 8 | 🌐 Dart | 📅 2026-07-12
* [Pensum](https://github.com/troikoss/Pensum) ⭐ 250 | 🐛 2 | 🌐 Kotlin | 📅 2026-03-30 ✨ - Windows-style Task Manager for Android `GPL-3.0`
* [memhogs](https://github.com/cicerothoma/memhogs-android) ⭐ 194 | 🐛 3 | 🌐 Kotlin | 📅 2026-10-25 - Which apps are eating your phone's memory. Per-app breakdown via Shizuku, helpers grouped under the app that owns them `MIT`
* [RvSystem Monitor](https://github.com/Rve27/RvSystem-Monitor) ⭐ 192 | 🐛 6 | 🌐 Kotlin | 📅 2026-12-03 - High-performance system monitor (Compose + Rust) with Shizuku-fed CPU and hardware insights `GPL-3.0`
* [KillMyApps](https://github.com/dedeadend/KillMyApps) ⭐ 138 | 🐛 1 | 🌐 Java | 📅 2026-11-21 - Background process killer to improve battery life and performance via Shizuku or root `GPL-3.0`
* [Recents](https://github.com/tymwitko/Recents) ⭐ 80 | 🐛 3 | 🌐 Kotlin | 📅 2026-11-28 - Launcher-agnostic replacement for the system Recents menu, with app-kill support via Shizuku `GPL-3.0`
* [Pulse](https://github.com/xUmutKx/Pulse) ⭐ 33 | 🐛 3 | 🌐 Kotlin | 📅 2026-12-03 - All-in-one toolbox built around a live task manager: CPU, memory, storage, network and temperature graphs, plus file explorer, silent installer, debloater, widgets and terminal `GPL-3.0`
* [ProcessLens](https://github.com/Dreamucxe/ProcessLens) ⭐ 26 | 🐛 3 | 🌐 Kotlin | 📅 2026-10-09 - Process observatory using Shizuku for ADB-level CPU, memory, thread, wake lock and per-app battery readings. `MIT`
* [Android Monitor (Preview)](https://github.com/TerminalDev-1/AndroidMonitor-Preview) ⭐ 21 | 🐛 1 | 🌐 Kotlin | 📅 2026-10-02 - Task-Manager-style system monitor with live CPU, GPU, RAM, network and thermal graphs; Shizuku unlocks real CPU usage, the process list and End task. `MIT`
* [MemorySnapshot](https://github.com/RyensX/MemorySnapshot/blob/master/docs/README_EN.md) ⭐ 11 | 🐛 0 | 🌐 Kotlin | 📅 2026-08-16 - On-device Android memory observer: per-app/process PSS tracking, snapshot save and compare, with data gathered via Shizuku or root. `Proprietary`

### Terminals

* [Haven](https://f-droid.org/packages/sh.haven.app/) - Terminal, SSH, VNC, RDP, SFTP & cloud storage client for Android `AGPL-3.0` [(Source code)](https://github.com/GlassHaven/Haven) ⭐ 1,541 | 🐛 36 | 🌐 Kotlin | 📅 2026-12-03
* [aShell](https://gitlab.com/sunilpaulmathew/ashell) - A local ADB shell for Shizuku-powered Android devices `GPL-3.0`
  * [aShell You](https://github.com/DP-Hridayan/aShellYou) ⭐ 2,707 | 🐛 34 | 🌐 Kotlin | 📅 2026-12-03 - Material You Redesign of aShell app. `GPL-3.0`

> \[!NOTE]
> Using [rish](pages/RISH.md), you can create a local ADB shell with any terminal emulator, such as Termux.

### Vendor-specific

#### AYN

* [thor-wayfinder](https://github.com/Thor-Wayfinder/thor-wayfinder) ⭐ 241 | 🐛 8 | 🌐 Kotlin | 📅 2026-11-30 - Moves apps between the two AYN Thor screens with back-button gestures `CC-BY-NC-ND-4.0`
* [Heimdall-AYN-Thor-Assistant](https://github.com/mastercook777/Heimdall-AYN-Thor-Assistant) ⭐ 112 | 🐛 2 | 🌐 Java | 📅 2026-11-16 - Lower-screen game assistant for the AYN Thor with profiles, macros, touch controls, maps and Shizuku-powered touch injection. `Apache-2.0`
* [ThorVolumeLink](https://github.com/pth2000/ThorVolumeLink) ⭐ 57 | 🐛 3 | 🌐 Java | 📅 2026-09-23 - Synchronized volume control for the dual displays of the AYN Thor `MIT`
* [thor-pathfinder](https://github.com/KaitonGxx/thor-pathfinder) ⭐ 32 | 🐛 4 | 🌐 Kotlin | 📅 2026-10-22 - AYN Thor dual-screen companion: swaps running apps between screens and maps button/combo shortcuts per game profile, using Shizuku to move windows to the other display. `GPL-3.0`
* [Thors-Lightning](https://github.com/HughesTechNZ/Thors-Lightning) ⭐ 4 | 🐛 0 | 🌐 Java | 📅 2026-08-28 - Controller-driven dual-screen brightness control for the AYN Thor, with optional Shizuku-privileged input recording. `MIT`
* [Thor SidePad](https://github.com/bentolanh/thor-sidepad) ⭐ 1 | 🐛 0 | 🌐 Kotlin | 📅 2026-09-22 - Turns the AYN Thor bottom screen into a virtual gamepad; Shizuku injects its presses as native controller input. `MIT`

#### Google Pixel

* [Smartspacer](https://github.com/KieronQuinn/Smartspacer) ⭐ 3,623 | 🐛 6 | 🌐 Kotlin | 📅 2026-11-06 - Customizable widget, can upgrade the built-in 'At a glance' widget on Pixel devices using Shizuku `GPL-3.0`
* [pixel-volte-patch](https://github.com/kyujin-cho/pixel-volte-patch/blob/main/README.en.md) ⭐ 3,143 | 🐛 23 | 🌐 Kotlin | 📅 2026-11-29 - Enable VoLTE on Pixel 6 & 7 with LG U+ `GPL-3.0`
* [carrier-ims-for-pixel](https://github.com/ryfineZ/carrier-ims-for-pixel) ⭐ 2,195 | 🐛 232 | 🌐 Kotlin | 📅 2026-10-17 - Maintained Pixel IMS toolkit: tune VoLTE/VoWiFi/VoNR, 5G display and carrier config via Shizuku `Apache-2.0`
* [TensorIMS](https://github.com/Pixel-Tailor-CN/TensorIMS) ⭐ 730 | 🐛 4 | 🌐 Kotlin | 📅 2026-12-03 - IMS configuration tool for Tensor Pixel devices; Shizuku applies VoLTE, VoWiFi, VT and VoNR toggles. `Apache-2.0`
* [Root-My-Pixel](https://github.com/alex193a/Root-My-Pixel) ⭐ 531 | 🐛 32 | 🌐 Kotlin | 📅 2026-09-13 - Root automation for Pixel devices via CVE-2026-43499 exploit `Proprietary`
* [hilight-studio](https://github.com/DhananjayBhosale/hilight-studio) ⭐ 393 | 🐛 18 | 🌐 Kotlin | 📅 2026-11-18 - Pixel 11 HiLight LED controller for custom notification and status light effects `MIT`
* [TurboIMS](https://github.com/Turbo1123/TurboIMS) ⭐ 385 | 🐛 6 | 🌐 Java | 📅 2025-10-17 - Enhanced IMS Configuration Tool for Google Pixel devices `Apache-2.0`
* [PixelCarrierSettings](https://github.com/iKirby/PixelCarrierSettings) ⭐ 223 | 🐛 0 | 🌐 Kotlin | 📅 2026-09-10 - Enable VoLTE for carriers in unsupported regions on Pixel devices `GPL-3.0`
* [Pixel-IMS-5G](https://github.com/barrylk/Pixel-IMS-5G) ⭐ 98 | 🐛 0 | 🌐 Kotlin | 📅 2026-11-13 - Enable 5G standalone (5G SA) and VoNR on Google Pixel devices `GPL-3.0`
* [Always On Display](https://f-droid.org/packages/org.alberto97.aodtoggle/) - Toggle Always on Display from the quick settings panel `MIT` [(Source code)](https://github.com/Alberto97/AlwaysOnDisplayToggle) ⭐ 90 | 🐛 1 | 🌐 Kotlin | 📅 2026-10-03
* [Pixel IMS (bkaganovich-stack's fork)](https://github.com/bkaganovich-stack/pixel-volte-patch/blob/main/README.en.md) ⭐ 21 | 🐛 3 | 🌐 Kotlin | 📅 2026-12-03 - pixel-volte-patch fork with full Android 17 support: enables VoLTE/VoWiFi via Shizuku, keeps VoLTE on across reboots and re-applies saved settings after updates and carrier config resets; JSON export/import and NSA 5G diagnostics `GPL-3.0`
* [Video Boost AO](https://github.com/AgusRomeroL/video-boost-ao) ⭐ 14 | 🐛 1 | 🌐 Kotlin | 📅 2026-11-27 - Keeps Video Boost enabled on Pixel Pro cameras, re-enabling it every time the camera opens. Shizuku grants WRITE\_SECURE\_SETTINGS for the on-demand mode `MIT`

#### Samsung OneUI

* [Root-My-Galaxy](https://github.com/BuSung-dev/Root-My-Galaxy) ⭐ 1,705 | 🐛 691 | 🌐 Kotlin | 📅 2026-09-03 ✨ - KSU installer for supported Samsung Galaxy firmware with CVE-2026-43499 `Apache-2.0`
* [SMTShell](https://github.com/BLuFeNiX/SMTShell) ⭐ 253 | 🐛 5 | 🌐 Java | 📅 2023-06-15 - Privilege escalation exploit [(CVE-2019-16253)](https://nvd.nist.gov/vuln/detail/cve-2019-16253) to system user access (UID 1000) on non-rooted devices running up to OneUI 5. Uses Shizuku for automation `LGPL-2.1`
* [duo-fold-live](https://github.com/joeconsorti/duo-fold-live) ⭐ 191 | 🐛 19 | 🌐 Java | 📅 2026-11-11 - Live hinge-driven iPhone-Duo fold animation for Galaxy Z Fold 8 with windowed glass, live cover previews and smooth display handoff, reading the true hinge angle via Shizuku. `MIT`
* [SBatteryTweaks](https://github.com/pascua28/SBatteryTweaks) ⭐ 163 | 🐛 2 | 🌐 Java | 📅 2026-09-10 - Enable or disable fast charging mode on Samsung devices when the battery temperature reaches a certain point  `Proprietary`
* [SamsungRegionOverride](https://github.com/RitelDevs/SamsungRegionOverride) ⭐ 150 | 🐛 13 | 🌐 Kotlin | 📅 2026-12-02 - Temporarily change the SIM region seen by Galaxy Store and other region-locked apps, no root, one-tap restore `MIT`
* [ShutterMute](https://github.com/ajebulon/ShutterMute) ⭐ 21 | 🐛 1 | 🌐 Kotlin | 📅 2026-03-05 - Disable the forced camera shutter sounds on Samsung devices that have their CSC set to certain countries with this restriction `Proprietary`
* [android-battery-health](https://github.com/willbilec/android-battery-health) ⭐ 20 | 🐛 0 | 🌐 Kotlin | 📅 2026-05-14 - Samsung battery health and cycle-count viewer with screen-reader-friendly layout via Shizuku. `Proprietary`
* [pearity](https://github.com/thejaustin/pearity) ⭐ 20 | 🐛 0 | 🌐 Kotlin | 📅 2026-10-18 - Matches Samsung One UI system settings to iOS defaults one toggle at a time (three-state Android/Custom/iOS), writing secure settings via Shizuku or root. `Proprietary`
* [4Zones](https://github.com/mr-biz-apps/4zones) ⭐ 14 | 🐛 0 | 🌐 Kotlin | 📅 2026-08-23 - Restores four-zone window tiling on Samsung DeX and Android desktop mode with tap-to-snap and keyboard shortcuts `Apache-2.0`
* [ZFold-Multi-DPI](https://github.com/balamurugan15/ZFold-Multi-DPI) ⭐ 10 | 🐛 1 | 🌐 Kotlin | 📅 2026-10-22 - Applies separate screen zoom and DPI presets for the cover and inner displays of Samsung Galaxy Z Fold devices `Proprietary`
* [galaxy-auto-brightness-offset](https://github.com/fullmetalsonic/galaxy-auto-brightness-offset) ⭐ 4 | 🐛 0 | 🌐 Kotlin | 📅 2026-08-27 - Samsung Galaxy adaptive-brightness offset for screens that feel too dark or too bright, including under privacy films: applies a fixed correction to the auto-brightness curve via Shizuku. `Proprietary`
* [Fonts](https://apt.izzysoft.de/fdroid/index/apk/com.je.fontsmanager.samsung) - One UI 8 rootless font installer `GPL-3.0` [(Source code)](https://codeberg.org/dryerlint/fontsmanager)

#### MIUI

* [HyperOS FCM Fix](https://github.com/dingwen07/hyperos-fcm-fix) ⭐ 207 | 🐛 3 | 🌐 Kotlin | 📅 2026-10-06 - Keeps Google Play services unrestricted on HyperOS so FCM push notifications arrive on time `GPL-3.0`
* [FxxkMIUIAd](https://github.com/qhy040404/FxxkMIUIAd) ⭐ 196 | 🐛 11 | 🌐 Kotlin | 📅 2026-12-02 - Turn off MIUI ads with minimal cost `Apache-2.0`
* [FiveGSwitcher](https://play.google.com/store/apps/details?id=com.ysy.switcherfiveg) `Paid` 💰 - 5G shortcut switch for HyperOS/MIUI `GPL-3.0` [(Source code)](https://github.com/ysy950803/FiveGSwitcher) ⭐ 150 | 🐛 4 | 🌐 Kotlin | 📅 2026-07-24
* [IslandRecorder](https://github.com/wxxsfxyzm/IslandRecorder) ⭐ 139 | 🐛 5 | 🌐 Kotlin | 📅 2026-12-02 - Xiaomi-focused screen recorder with Super Island controls `GPL-3.0`
* [HyperOSUnfcker](https://github.com/Enki013/hyperosunfcker) ⭐ 137 | 🐛 2 | 🌐 Kotlin | 📅 2026-11-10 - Unlocks hidden performance, display, memory, battery, and visual settings on HyperOS/MIUI devices `LGPL-3.0`
* [MixFlipTool](https://github.com/parallelcc/MixFlipTool) ⭐ 84 | 🐛 3 | 🌐 Kotlin | 📅 2024-10-24 - One-click configuration for Mix Flip's outer screen: Use any apps and restore system apps to default style `GPL-3.0`
* [HyperOS-MTZ-Studio](https://github.com/GloriousApps/HyperOS-MTZ-Studio/blob/main/readme_en.md) ⭐ 43 | 🐛 0 | 🌐 Kotlin | 📅 2026-11-24 - MTZ theme workspace for Xiaomi HyperOS; imports, composes, translates and applies themes, using Shizuku or Shevery for rootless theme application. `Proprietary`
* [HyperOS3ScrollSetter](https://github.com/BlizzardAn225/HyperOS3ScrollSetter) ⭐ 31 | 🐛 0 | 🌐 Java | 📅 2026-12-02 - Restores scrolling wallpapers and disables forced darkening on HyperOS 3/4, applying secure settings and restarts through Shizuku.newProcess or a root module. `GPL-3.0`
* [Aura](https://github.com/tgvdufuture/Aura) ⭐ 28 | 🐛 0 | 🌐 Kotlin | 📅 2026-11-26 - Custom RGB notification LED app for POCO X8 Pro with per-app, per-contact, and per-group colors and animations `MIT`
* [NavigationSwitcher](https://github.com/chiyuki0325/NavigationSwitcher) ⭐ 7 | 🐛 0 | 🌐 Kotlin | 📅 2024-08-10 - Enable 3-button navigation in rhythm games for MIUI / HyperOS  `Proprietary`
* [CodecTweaker](https://github.com/Halo0sama/CodecTweaker) ⭐ 3 | 🐛 0 | 🌐 Java | 📅 2026-10-07 - Bluetooth codec fix for Xiaomi HyperOS: restores each earphone's chosen codec and bitrate after A2DP reconnects using Shizuku plus accessibility UI automation. `GPL-3.0`

#### Nothing Phone

* [buttonoo](https://github.com/bractstudio/buttonoo) ⭐ 40 | 🐛 5 | 🌐 Dart | 📅 2026-08-11 - Remaps the Nothing Essential Key to any press pattern; Shizuku enables the privileged input route. `GPL-3.0`
* [GlyphBarty](https://github.com/Link2011-Act2/GlyphBarty) ⭐ 40 | 🐛 2 | 🌐 Kotlin | 📅 2026-12-03 - Customizable Glyph visualizer for Nothing Phone with music sync, Quick Settings toggle, and charging status display `MIT`
* [Recording-Light-Control](https://github.com/Farpathan/Recording-Light-Control) ⭐ 3 | 🐛 2 | 🌐 Kotlin | 📅 2026-01-10 - Recording Light Control gives precise control over the Nothing Phone (3)'s recording light `Proprietary`

#### Other

* [panel-assistant](https://github.com/panel-assistant/android) ⭐ 78 | 🐛 15 | 🌐 Kotlin | 📅 2026-11-30 - Home Assistant wall-panel dashboard with entity filtering, MQTT device controls and Shizuku/root-powered provisioning and verified installs. `Apache-2.0`
* [BooxUltimatum](https://github.com/huuunleashed/BooxUltimatum) ⭐ 30 | 🐛 1 | 🌐 Kotlin | 📅 2026-11-21 - Open-source suite for BOOX E Ink tablets: high-contrast home, sleep screens, instant pen ink, battery log and reversible tweaks, using Shizuku for privileged tweak tiers. `GPL-3.0`
* [flipx](https://github.com/jlgrimes/flipx) ⭐ 20 | 🐛 4 | 🌐 Kotlin | 📅 2026-05-27 - Routes the home button to different launchers based on Anbernic RG Rotate hinge state `Proprietary`
* [MindControl](https://github.com/Dinico414/MindControl) ⭐ 20 | 🐛 1 | 🌐 Kotlin | 📅 2026-10-24 - Hardware button remapper and AOD toolkit for the iKKO MindOne that monitors physical keys through Shizuku getevent, with a root fallback. `Proprietary`
* [Calibrate-SoC](https://github.com/mayusi/Calibrate-SoC) ⭐ 19 | 🐛 2 | 🌐 Kotlin | 📅 2026-12-03 - SoC tuner, monitor and benchmark suite for Android gaming handhelds with goal-seeking governor and live HUD. `Apache-2.0`
* [SuperBoox](https://github.com/rn-os/superboox) ⭐ 17 | 🐛 5 | 🌐 Kotlin | 📅 2026-11-19 - Supernote-style swipe-in quick access panel for ONYX BOOX e-ink tablets with pinned notes and books, quick controls, clipboard history `Proprietary`
* [RedTrigger](https://github.com/zampierilucas/RedTrigger) ⭐ 16 | 🐛 0 | 🌐 Kotlin | 📅 2026-06-21 - System-wide shoulder triggers for Nubia Red Magic phones `MIT`
* [Evolve\_Launcher\_v2](https://github.com/JarJarBlinkz/Evolve_Launcher_v2) ⭐ 13 | 🐛 0 | 🌐 Java | 📅 2026-10-03 - Customizable home launcher for Meta Quest headsets with app organization, playtime tracking and Shizuku-powered clear data/cache actions. `Proprietary`
* [InkPalm+](https://github.com/rn-os/inkpalm-plus) ⭐ 4 | 🐛 0 | 🌐 Kotlin | 📅 2026-11-17 - Side panel of recent apps plus per-app e-ink tuning, fonts and touch-button remapping for the Moaan InkPalm Plus; Shizuku covers whitelist and animation toggles `Apache-2.0`

### Closed-source apps

Closed-source apps have been moved into a separate sublist. [You can view them here.](pages/CLOSED_SOURCE.md)

> \[!NOTE]
> **Why are closed-source apps in a separate list?**
> Shizuku gives apps high-level ADB access. For security reasons, this main directory only includes open-source and source-available apps, as anyone can check their code to make sure they aren't doing anything shady and compile them on their own machine.
>
> Fully closed-source apps require blind trust, so they are kept in a separate list.
> Almost all closed-source apps have already open-source counterparts that implement the same (if not even more) features anyways.

### Unlisted apps

To keep the main list clean, all apps that have been deprecated or abandoned are stored on a separate page: [ARCHIVED.md](pages/ARCHIVED.md)

> \[!NOTE]
> I'm also using an automated crawler that searches for new projects, making use of Shizuku across GitHub and several F-Droid repos. You can view the [current auto-generated crawl report here](https://github.com/timschneeb/app-crawler/blob/master/SUMMARY.md) ⭐ 101 | 🐛 3 | 🌐 Python | 📅 2026-12-02.

***

## Development libraries

### Core

* [Shizuku-API](https://github.com/RikkaApps/Shizuku-API) ⭐ 2,875 | 🐛 7 | 🌐 Java | 📅 2026-11-19 - Developer documentation for Shizuku and Sui, including examples `Apache-2.0`
* [Shizuku-Plugin (Flutter)](https://github.com/santhosh-D-subramani/Shizuku-Plugin) ⭐ 44 | 🐛 1 | 🌐 HTML | 📅 2026-10-20 - Shizuku API bindings for Flutter apps `GPL-3.0`
* [Porter API](https://github.com/d4rken-org/porter-api) ⭐ 14 | 🐛 0 | 🌐 Kotlin | 📅 2026-11-26 - Android SDK for Porter, a maintained Shizuku fork, offering compatible Shizuku APIs with direct Porter support `MIT`
* [Shizuku-API-Flutter-Plugin](https://github.com/runoob-coder/shizuku-api-flutter-plugin) ⭐ 5 | 🐛 0 | 🌐 Dart | 📅 2026-11-12 - A Flutter plugin to interact with the Shizuku API. `MIT`

### Filesystem

* [Ackpine](https://github.com/solrudev/Ackpine) ⭐ 189 | 🐛 4 | 🌐 Kotlin | 📅 2026-11-13 - Android Coroutines-friendly Kotlin-first Package Installer extensions with Shizuku support `Apache-2.0`
* [nextgenfs](https://github.com/rayshift/nextgenfs) ⭐ 39 | 🐛 1 | 🌐 Java | 📅 2024-02-19 - Shizuku compatible android/data access from Xamarin - AIDL library `MIT`
* [LintFile](https://github.com/lumkit/LintFile) ⭐ 30 | 🐛 1 | 🌐 Kotlin | 📅 2024-07-23 - A file operation library with Shizuku, root, and regular filesystem backends `LGPL-2.1`

### System

* [droid-mcp](https://github.com/stixez/droid-mcp) ⭐ 72 | 🐛 1 | 🌐 Kotlin | 📅 2026-11-30 - Android SDK giving local LLM/AI apps structured on-device access to phone data, plus shell-level control via Shizuku `Apache-2.0`
* [Priv Kit](https://github.com/priv-kit/priv-kit) ⭐ 32 | 🐛 2 | 🌐 Kotlin | 📅 2026-11-30 - Lightweight privileged-runtime library for Root, ADB, or Shizuku-backed Binder access in your own app `Proprietary`
* [libterm](https://github.com/niki914/libterm) ⭐ 25 | 🐛 2 | 🌐 Kotlin | 📅 2026-07-19 - Kotlin-first Android terminal session library with User, Root, Shizuku, and SSH backends behind one API `Proprietary`

***

## Miscellaneous content

### Command-line utilities

* [AndroSH](https://github.com/ahmed-alnassif/AndroSH) ⭐ 292 | 🐛 0 | 🌐 Python | 📅 2026-10-08 - No-Root Multi-Distro Linux on Android via Shizuku/ADB - Run Arch, Fedora, Alpine, Debian, Ubuntu, Kali, Void, Manjaro, OpenSUSE & Chimera with full system integration, proot isolation & Termux:X11 GUI `GPL-3.0`
* [shizuku-termux](https://github.com/Order52/shizuku-termux) ⭐ 23 | 🐛 1 | 🌐 Java | 📅 2026-10-23 - Start Shizuku from Termux with one command, or one tap in a 17 KB companion app. Works without a PC via Wireless debugging, adb tcpip or root, including on phones without Wireless debugging such as Huawei/EMUI `MIT`

### Flows for [Automate](https://llamalab.com/automate/)

* [Better Shizuku Starter](https://llamalab.com/automate/community/flows/50863) - Check and automatically start Shizuku **13.6** on key events via wireless debugging with the *free* version of Automate. `MIT`
* [Shizuku Keeper](https://llamalab.com/automate/community/flows/51118) - Continuously run Shizuku **13.6** or **ADB** uninterrupted without root, Wi-Fi, or cables via USB debugging with Automate *Premium.* `MIT`
  * [Shizuku Keeper Lite](https://llamalab.com/automate/community/flows/51012) - Check Shizuku **13.6** at regular intervals and automatically restart it via wireless debugging with the *free* version of Automate. `MIT`

***

## Annotations

* ✨ - My personal recommendation: makes extensive use of Shizuku or is a unique/hidden gem
* `Paid` 💰 - Paid application
* `IAP` 💰 - Contains in-app purchases
* `Ads` - Contains ads
* `Proprietary` - Not licensed under a FOSS license. Applies to closed-source software or source-available projects.
* `n-day trial` - Payment required after `n` days
* `Root` - Requires Shizuku to run in Root mode

***

## License

This list is licensed under the [Creative Commons Attribution-ShareAlike 3.0 Unported](https://creativecommons.org/licenses/by-sa/3.0/deed.en) License.

***

> _Enhansomed by [enhansome](https://github.com/enhansome) on 2026-12-03._
