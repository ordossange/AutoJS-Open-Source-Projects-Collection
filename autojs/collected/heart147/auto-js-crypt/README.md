# Auto Crypt

[English](./README.md) | [简体中文](./README.zh-CN.md)

Auto Crypt is a Chrome MV3 extension for **local JavaScript reverse engineering and encryption-chain analysis**.

It observes key request-construction transformations (for example `json.stringify`, `crypto.subtle`, `CryptoJS`, `XHR/fetch/sendBeacon`) and summarizes them in a popup UI as readable traces, key/IV candidates, call chains, and algorithm fingerprints.

---

## Features

- Request-chain tracing: locate the first hop from plaintext to ciphertext
- Multi-hook collection: XHR / fetch / sendBeacon / JSON / URLSearchParams / TextEncoder / crypto-related APIs
- Dynamic analysis output:
  - Suspicious Fields
  - First-hop Candidates
  - Key/IV Candidates (dynamic + static JS scan fusion)
  - Call Chain
  - Algo Signatures
- Page JS scanning based on fetched network script bodies
- Collection modes: `passive` / `enhanced` / `freeze`
- Built-in AI Copilot (OpenAI-compatible API endpoint)

---

## Project Structure

```text
dist/
├─ manifest.json
└─ src/
   ├─ background/
   │  ├─ index.js
   │  └─ index.js.map
   ├─ content/
   │  ├─ index.js
   │  └─ index.js.map
   ├─ injected/
   │  ├─ index.js
   │  └─ index.js.map
   └─ sidepanel/
      ├─ index.html
      ├─ index.js
      └─ index.js.map
```

Module responsibilities:

- `background`: state store, analyzer, JS scan pipeline, debugger coordination
- `content`: page bridge, IPC batching, in-page hint overlays
- `injected`: core runtime hooks in page context
- `sidepanel`: popup UI (`action.default_popup`)

---

## Installation (Developer Mode)

1. Open Chrome: `chrome://extensions/`
2. Enable **Developer mode**
3. Click **Load unpacked**
4. Select this directory: `dist/`
5. Click the extension icon to open the Auto Crypt popup

---

## Quick Start

1. Open your target page
2. Open the Auto Crypt popup from the extension icon
3. Click **Start**
4. Trigger page actions that produce requests (login/submit/pagination/etc.)
5. Return to popup and inspect:
   - Traces / Events
   - Request detail
   - Suspicious fields, first-hop candidates, key/IV candidates, call chain
6. If you need a wider lookback window, switch mode to `enhanced` and click **Apply Mode**
7. Export selected trace as JSON / Markdown when needed

---

## AI Copilot (Optional)

Configure the AI section at the bottom of popup:

- API Base URL (OpenAI-compatible)
- API Key
- Model

The assistant uses the currently selected trace context to answer reverse-engineering questions.

> Note: enabling AI means part of your analysis context is sent to your configured remote API endpoint.

---

## Implementation Notes

- Manifest: MV3, `action.default_popup = src/sidepanel/index.html`
- Permissions: `storage`, `tabs`, `scripting`, `activeTab`, `debugger`
- Injected runtime: `src/injected/index.js` via `web_accessible_resources`
- Recent stability fix:
  - XHR recursion stack overflow (`Maximum call stack size exceeded`)
  - fixed with isolated time source (`nowTs()`) + XHR re-entrancy guards (open/send)

---

## Troubleshooting

### No traces are shown

- Make sure **Start** is enabled
- Refresh target page and trigger requests again
- Confirm requests are actually constructed in JS context

### JS scan hits are very low or zero

- Start collection first, then refresh and re-trigger resource loading
- Some targets use dynamic packing/obfuscation, so static rule hits may be limited

### Anti-debug pages trigger runtime errors

- Current version includes XHR anti-reentrancy + time-source isolation
- If errors persist, report: target URL, stack trace, and reproduction steps

---

## Development & Debugging

- After code changes, reload extension in `chrome://extensions/`
- Use:
  - Popup DevTools for `sidepanel/index.js`
  - Page DevTools for `content/injected`
  - Service Worker DevTools for `background`

---

## Roadmap

- [ ] Further reduce full UI re-renders (more incremental rendering)
- [ ] Finer scan dedup/cache strategy
- [ ] Stronger anti-anti-debug hardening
- [ ] Better trace filtering and search UX

---

## Disclaimer

This project is intended for **authorized local security research and reverse-engineering** only.

You are responsible for complying with applicable laws and authorization requirements in your environment.
