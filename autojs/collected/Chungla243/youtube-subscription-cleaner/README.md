# YouTube Subscription Cleaner 🧹

A lightweight, zero-dependency suite of browser console scripts designed to mass unsubscribe or selectively purge YouTube subscriptions directly within your browser.

Works on **Safari, Chrome, Edge, Brave, and Firefox** without installing third-party browser extensions or granting third-party OAuth permissions.

---

## ⚡ Highlights

- **Zero Dependencies**: Pure vanilla JavaScript running in Developer Tools Console.
- **Account Safety**: Cleans subscription ties only. **Will never touch your uploaded videos, analytics, or channel data**.
- **Modern Web Architecture Ready**: Specifically designed to handle Polymer, Web Components, and hidden shadow nodes without stale reference exceptions.
- **Safari `isTrusted` Compliant**: Bypasses synthetic event blocking via sequential state verification.
- **Rate-Limit Safe**: Built-in 600ms–900ms throttles to prevent HTTP 429 penalties.

---

## 🚀 Quick Start

1. Open your desktop browser and navigate to your [YouTube Subscriptions Feed](https://www.youtube.com/feed/channels).
2. Open the Developer Tools Console:
   - **macOS**: `Cmd + Option + I` (In Safari, make sure *Develop Menu* is enabled in *Settings > Advanced*).
   - **Windows/Linux**: `F12` or `Ctrl + Shift + I`.
3. Select the **Console** tab.
4. Copy and paste your desired script from the [`scripts/`](scripts/) folder or quick snippets below, then hit `Enter`.

---

## 🛠️ Modes of Operation

### 1. Full-Auto Mode (`scripts/full-auto.js`)
*Best for: Complete account reset or mass decluttering.*
- Uses an asynchronous state-machine loop.
- Automatically handles the two-step dialog confirmation (`Unsubscribe` -> `Confirm`).
- Dynamically scrolls down to fetch and process subsequent batches when visible items are cleared.
- **To Stop**: Press `Cmd + R` / `F5` to reload, or run `clearInterval(window.unsubTimer);`.

### 2. Targeted Filter Mode (`scripts/filter-purge.js`)
*Best for: Keeping favorite creators while wiping the rest.*
- **`WHITELIST`**: Preserves channels matching specified keywords and purges everything else (preserved channels receive green visual markers).
- **`BLACKLIST`**: Only removes channels matching specified keywords.
- Case-insensitive substring matching.

### 3. Cruise Control Mode (`scripts/cruise-control.js`)
*Best for: Selective, manual human-in-the-loop review.*
- Iterates through channels with a **1.5-second buffer period** highlighted in yellow.
- **`Space`**: Pause / Resume processing at any time.
- **`S` key**: Mark channel as **Kept** (green border) and immediately move forward.
- Auto-unsubscribes and proceeds if no keys are pressed during the buffer period.

---

## ⚙️ Performance & Troubleshooting

- **CPU / Fan Activity**: Parsing hundreds of live Web Components will cause brief spikes in browser process rendering. For accounts with >600 channels, refreshing the tab (`Cmd + R`) every 150–200 removals is recommended to purge browser DOM memory.
- **Focus Requirement (Cruise Mode)**: After running the script, click once anywhere on the active web page to ensure keypresses register with the DOM window.

---

## 📄 License

Distributed under the [MIT License](LICENSE).