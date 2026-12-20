# Modular Lampa Plugin Loader (GitHub Pages)

*Ukrainian guide: [README.uk.md](README.uk.md)*

A static, zero-cost, 24/7 **GitHub Pages** repository that serves as a single-URL modular plugin loader for **Lampa**. It automatically adapts to both legacy Smart TVs (such as Samsung Tizen 2.4 with strict ES5 and limited RAM) and modern devices (2020+ Smart TVs, Android TV, Google TV, desktops, and phones), prioritizing free plugins without mandatory registration and with Ukrainian audio/subtitle support.

---

## 1. Architecture & Entrypoints

```text
.
├── core/
│   └── loader.js          # Shared ES5 helper: base URL detection, ready bootstrap, deduplicated loader
├── modules/
│   ├── online.js          # Online video balancers (ES5, Ukrainian priority)
│   ├── ui-lite.js         # Lightweight card/info plugins safe for legacy TVs (ES5)
│   ├── ui-full.js         # Extended UI plugins for modern devices (includes ES6+ subtitles)
│   ├── tv.js              # Ukrainian TV channels provider (ES5)
│   └── torrents.js        # TorrServer companion plugins (ES5)
├── auto.js                # Smart entrypoint: routes legacy TVs to lite.js and modern devices to full.js
├── lite.js                # Legacy TV profile: performance defaults + online + ui-lite
├── full.js                # Modern profile: light defaults + online + ui-lite + ui-full + tv
├── torrents.js            # Stackable entrypoint: loads modules/torrents.js on top of any base profile
└── tests/
    └── verify.js          # Deterministic Node.js ES5, syntax, and VM routing test suite
```

### Which URL to Use in Lampa

| Entrypoint | Target Devices | Behavior |
|---|---|---|
| [`auto.js`](auto.js) | **Universal (recommended)** | Strict ES5 router that inspects `navigator.userAgent` and modern JS built-ins (`Promise`, `Array.prototype.flat`, `Object.fromEntries`, `String.prototype.replaceAll`) without `eval`, then loads `lite.js` or `full.js`. |
| [`lite.js`](lite.js) | **Legacy Smart TVs** (Samsung Tizen 2.4-4.x, old LG webOS, NetCast) | Applies one-time performance defaults (`language=uk`, animations/blur/glass off, `poster_size=w200`) and loads 5 lightweight ES5 plugins. |
| [`full.js`](full.js) | **Modern Smart TVs (2020+), Android TV, Google TV, PC, Mobile** | Applies one-time defaults (`language=uk`, `poster_size=w300`), keeps animations intact, and loads 11 plugins (online, badges, catalog, logos, subtitles, IMDb trailers, TV channels). |
| [`torrents.js`](torrents.js) | **Optional TorrServer add-on** (add as a second plugin URL) | Stacks cleanly on top of `auto.js`, `lite.js`, or `full.js`. Enables torrents tab, Jacred parser switcher, TorrServer `ffprobe` track inspector, and release sorting. |

---

## 2. Live-Verified Plugin Inventory

All plugins below were verified for `HTTP 200 OK` availability and ES5 compatibility with Samsung Tizen 2.4 WebKit:

| Plugin URL | Module | Syntax | Purpose |
|---|---|---|---|
| `https://uakino.ofreshofresh.workers.dev/uakino.js` | `online` | ES5 | UAKino: dedicated Ukrainian online balancer (replaces discontinued BanderaOnline). |
| `https://films.aartzz.pp.ua/l` | `online` | ES5 | UAFilms: Ukrainian online balancer (replaces discontinued BanderaOnline). |
| `https://nb557.github.io/plugins/online_mod.js` | `online` | ES5 | Online_Mod: multi-balancer fallback (`HDRezka`, `Collaps`, `Alloha`, `Kodik`, `Filmix`, `Lumex`, `Vibix`). |
| `https://lampame.github.io/main/n.js` | `ui-lite` | ES5 | Nightingale: displays a Ukrainian audio availability badge on cards. |
| `https://nb557.github.io/plugins/rating.js` | `ui-lite` | ES5 | IMDb and TMDB ratings on cards. |
| `https://mastermagic98.github.io/l_plugins/se.js` | `ui-lite` | ES5 | Series airing status and episode count. |
| `https://mastermagic98.github.io/l_plugins/cat_ua.js` | `ui-lite` | ES5 | Ukrainian content catalog section. |
| `https://mastermagic98.github.io/l_plugins/logo_title.js` | `ui-lite` | ES5 | Graphical movie logos instead of plain text titles. |
| `https://mastermagic98.github.io/l_plugins/hide_menu.js` | `ui-lite` | ES5 | Sidebar menu visibility toggles (all items visible by default). |
| `https://mastermagic98.github.io/l_plugins/subtitles.js` | `ui-full` | **ES6+ only** | OpenSubtitles v3 with Ukrainian subtitle priority. Isolated to `ui-full` so it never breaks Tizen 2.4. |
| `https://lampame.github.io/main/timdb.js` | `ui-full` | ES5 | Trending IMDb trailers row. |
| `https://lampame.github.io/main/cw.js` | `ui-full` | ES5 | CommunityWatches curated collections. |
| `https://lampame.github.io/main/ttv.js` | `tv` | ES5 | TryzubTV Ukrainian TV channels. |
| `https://nb557.github.io/plugins/etor.js` | `torrents` | ES5 | Unlocks the torrents section over HTTPS. |
| `https://lampame.github.io/main/pubtorr.js` | `torrents` | ES5 | Public Jacred torrent parser switcher. |
| `https://lampame.github.io/main/tstracks.js` | `torrents` | ES5 | TorrServer `ffprobe` audio/video track inspector prior to playback. |
| `https://darknotevil.github.io/lampa-plugins-collection/torrents.js` | `torrents` | ES5 | Improved torrent list sorting, quality badges, and filters. |

Optional pre-tested plugins remain commented out inside `modules/ui-lite.js`, `modules/ui-full.js`, and `modules/torrents.js`.

---

## 3. Publishing on GitHub Pages

1. Create a **Public** repository on GitHub (on GitHub Free, GitHub Pages requires a `Public` repository; never commit passwords, tokens, or private server IPs).
2. Push this repository to the `main` branch.
3. Open **Settings -> Pages**:
   - **Source:** `Deploy from a branch`
   - **Branch:** `main`, folder `/ (root)` -> **Save**.
4. Wait 1-2 minutes and confirm the scripts load in a browser:
   - `https://<owner>.github.io/<repo>/auto.js`
   - `https://<owner>.github.io/<repo>/torrents.js`
5. In Lampa on your TV, go to **Settings -> Extensions -> Add plugin** and enter `https://<owner>.github.io/<repo>/auto.js` (and optionally `.../torrents.js` as a second entry if using TorrServer).

---

## 4. Managing Plugins from the GitHub Web UI

To add, enable, or disable a plugin without local tools:

1. Open the target module file in `modules/` (for example, `modules/online.js` or `modules/ui-full.js`).
2. Click **Edit this file** on GitHub.
3. Edit the `var plugins = [ ... ];` array:
   - Place a comma `,` between every two active entries, with no trailing comma after the last active entry.
   - Keep `modules/online.js`, `modules/ui-lite.js`, `modules/tv.js`, and `modules/torrents.js` strictly ES5-compatible for legacy TVs.
4. Click **Commit changes**, wait 1-2 minutes for GitHub Pages to republish, and restart Lampa.

---

## 5. Local Verification

Run the zero-dependency Node.js verification suite before committing changes:

```bash
npm test
```

The test suite verifies JavaScript syntax, strict ES5 compliance across all repository scripts, zero emojis, base URL resolution (including `document.currentScript === null`), device routing, one-time storage defaults, stackable `torrents.js` loading, and idempotent re-execution guards.

---

## 6. Codec Reference for Samsung UE43KU6000 (2016, Tizen 2.4)

- **Recommended video:** `1080p`, `4K SDR`, or `4K HDR10` encoded in `H.264 (AVC)` or `HEVC (H.265)`.
- **Recommended audio:** `AC3`, `EAC3 (Dolby Digital Plus)`, `AAC`, `MP3`.
- **Avoid:** `Dolby Vision (DV)` (purple/green tint), `AV1` (unsupported), `DTS` / `TrueHD` (video plays without sound).
