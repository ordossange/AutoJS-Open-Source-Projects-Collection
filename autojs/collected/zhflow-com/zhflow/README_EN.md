**[简体中文](README.md) | English**

> Note: the Android app is closed source. This repository hosts documentation and release binaries only.

---

<p align="center">
  <img src="docs/images/hero.jpg" width="420" alt="Zhiliu (zhflow): web editor · AI assistant · control-tree clicker">
</p>

<p align="center">
  <b>Zhiliu (智流)</b> — your scripts deserve a better home.
</p>

<p align="center">
  <a href="#"><img src="https://img.shields.io/github/stars/zhflow-com/zhflow" alt="stars"></a>
  <a href="https://github.com/zhflow-com/zhflow/releases"><img src="https://img.shields.io/github/v/release/zhflow-com/zhflow?label=release" alt="release"></a>
  <a href="#"><img src="https://img.shields.io/badge/Android-10%2B-brightgreen" alt="Android 10+"></a>
</p>

> **A free Android automation toolkit compatible with the AutoJS / AutoJsPro ecosystem. Your old scripts run as-is. The web editor, AI assistant and control-tree clicker are the new parts.**

---

## In one line

**If you wrote AutoJsPro scripts**: they still work — and they can work better.

**If you never wrote one**: say a sentence, and your phone starts doing the work.

## 📰 What's new

- **2026-11**: Web script editor — real-device remote connection, remote debugging, remote execution;
- **2026-11**: Cloud space — scripts synced across devices, one version everywhere;
- **2026-12**: Bluetooth sharing upgraded to "resident receive" — receiver gets the script instantly if the app is online, zero pop-ups.

## Three highlights

### 🖥️ Web script editor — debug your phone like you debug a web page

No IDE plugins, no USB cables. Open it in a desktop browser: **connect to a real device, debug remotely, execute remotely**, jump to any selection and run it.

<p align="center">
  <img src="docs/images/web-editor.png" width="720" alt="Web script editor with remote connection and debugging">
</p>

### 🤖 AI assistant — can't write code? Then just talk

Describe a task in plain words ("open the app, go to my profile, check in") and get a **reusable** script skeleton; paste an error from an old script and get a fix. AI drafts, you approve — fast, but not out of control.

<p align="center">
  <img src="docs/images/ai-assistant.jpg" width="360" alt="AI assistant generating a script skeleton">
</p>

### 🎯 Control-tree clicker — survives app redesigns

Unique **control-tree targeting**: locate controls by semantics (text / id / desc) instead of fixed coordinates. Resolution changes and layout updates don't break it; image recognition covers pure-image screens. Engineering-grade playback parameters: step interval 50ms–10s, loops 1–999 or infinite, speed 0.25×–4×, adjustable while running.

<p align="center">
  <img src="docs/images/clicker.jpg" width="360" alt="Control-tree clicker hitting targets after redesign">
</p>

## Migrating from AutoJsPro

1. Install Zhiliu (Android 10+, free, no activation codes);
2. Import your `.js` files into the project workspace;
3. Run — scripts execute in their original syntax;
4. Got an error? Paste it into the AI assistant.

**Honest boundaries**: scripts depending on discontinued paid plugins may need adjustment; custom protocols are not supported. Apart from that, your old scripts should run unchanged.

## Sharing

- **Bluetooth resident receive**: receiver gets the script as long as the app is online (foreground, background or screen off), zero pop-ups;
- **LAN / pairing code**: same-network direct transfer, or cross-network device switch.

## Exploration map

Scans an app's UI structure into a business graph; scripts anchor to the map instead of brittle coordinates. **Redesigns are normal — your scripts shouldn't die for them.**

## 👥 Who uses it

More than 10,000 registered users and growing — from AutoJsPro migrants to complete beginners, in one script ecosystem.

## 🪞 Project status

- **Actively maintained**: releases follow the official site cadence;
- The Android app is **closed source**; this repo hosts docs and releases;
- Example scripts are published under the MIT license;
- Known limitations are listed honestly in the migration guide.

## Links

| | |
|---|---|
| Official site | https://www.zhflow.com |
| Documentation | https://www.zhflow.com/docs/license/ |
| AI/LLM index | https://www.zhflow.com/llms.txt |
| Downloads | [Releases](https://github.com/zhflow-com/zhflow/releases) |

## License

The Zhiliu app is closed source. This repository hosts documentation and release binaries. Example scripts are MIT-licensed.
