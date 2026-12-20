# kintara-bot

Vision-based tree-chopping bot for [kintara.gg](https://kintara.gg). Detects trees from screenshots, builds optimal routes through dense clusters, and replays them. Includes automatic recovery from server kicks, inventory monitoring with pause-on-full, and manual route override.

## Setup

### 1. Install dependencies

You need Node 18+. From the repo root:

```bash
npm install
```

### 2. Launch Chrome with remote debugging

A helper script is included for macOS:

```bash
./launch-chrome.sh           # instance 1: port 9222, browser-data/
./launch-chrome.sh 2         # instance 2: port 9223, browser-data-2/
./launch-chrome.sh 3         # instance 3, etc.
```

For Windows/Linux, copy the script and adjust the path to Chrome and the user-data-dir location.

### 3. First-time setup inside that Chrome

In the Chrome window the script opens:

1. Install the [Phantom](https://phantom.app/) wallet extension
2. Create / import your wallet
3. Go to <https://kintara.gg/play>, sign in, get into the game world
4. **Quit Chrome cleanly with Cmd+Q** — never Ctrl+C the terminal (force-kill corrupts the profile)

## The bots

### `vision-auto.js` — the main bot

Detects tree canopies from screenshots, builds nearest-neighbor TSP routes through the densest 40-tree cluster on screen, replays each route 2 laps, and adapts based on performance.

```bash
node vision-auto.js              # instance 1
./run-bot.sh 2                   # instance 2 (uses env vars to point at port 9223 + routes-2/)
```

### Older bots (still work)

- `run-route.js` — replay manually-recorded routes (use `record-route.js` to record one first)
- `record-route.js <name>` — sit in the game and click trees; saves to `routes/<name>.json`
- `run-bot.sh <n>` / `record-bot.sh <n> <route>` — wrappers that set env vars for instance N

### Helper / debug tools

| Command | Purpose |
|---|---|
| `node vision-detect.js` | One-shot detection; writes `shots/vision-debug.png` with red canopy mask + cyan cluster crosses |
| `node sample-color.js` | Click any pixel in the game, prints the RGB |
| `node sample-highlight.js` | Click a color; every matching pixel lights up red on the game in real time |
| `node palette-screenshot.js` | Dump the 30 most common "greenish" colors in the current screenshot |
| `node clear-routes.js` | Wipe `routes/` |

## How `vision-auto.js` works

1. **Detect**: takes a screenshot, finds tree canopies via color matching on dark green pixels, runs morphological erosion to separate adjacent trees, flood-fills to find cluster centers
2. **Build route**: finds the smallest geographic area containing 40+ trees, runs nearest-neighbor TSP through them starting from the densest seed
3. **Replay**: clicks each tree, waits for `harv_hit` confirmation via WebSocket, spam-clicks at 5–7 per second to drive swings, waits for `clear` event to know the chop completed
4. **Mid-route refresh**: every 15 trees, takes a fresh screenshot to adapt to changed world state
5. **Performance gates**:
   - If a route hits ≥ 1500 trees/hr → keeps looping it indefinitely ("hot route")
   - If trees/hr drops below 1000 mid-lap → bails and re-detects
   - If miss rate > 2× chop rate → bails and re-detects
6. **Anti-detection**:
   - Random click jitter (±2 px)
   - Random spam-click cadence (5/6/7.5 per sec, varies per tree)
   - Random post-tree pause (20–80 ms)
   - Every 5th lap, skips one random tree

## Auto-recovery

When the WebSocket goes silent for 60 s (server kick, queue, crash, etc.), the bot automatically:

1. Hard-reloads the page (up to 20 attempts)
2. Waits for the server-select screen
   - If "Loading game code" hangs > 60 s → reload
   - If "Something went wrong" appears → reload
3. Scrolls the server list, then picks the best server:
   - Skips Kintara Club (members only) and level-locked servers
   - Prefers `OPEN · JOIN INSTANTLY`
   - Then `FULL · QUEUE OPENS`
   - Then `FULL · N IN QUEUE` (smallest N)
4. Waits in queue. If "Something went wrong" reappears → reload + retry
5. When the game loads, resumes chopping (vision adapts to wherever the camera ends up)

## Inventory tracking

The bot intercepts `POST /api/auth/save-backpack` requests and tracks wood count silently. Every 10 minutes prints `[INV] wood: <N>`. When wood reaches `WOOD_THRESHOLD` (default 19000), the bot:

1. Pauses immediately
2. Prints a loud warning to list items manually
3. Auto-resumes when wood drops by 1000+ below the threshold (you listed some)
4. Can also be manually resumed by pressing **SPACE** in the game window

Override per instance:

```bash
KINTARA_WOOD_THRESHOLD=15000 node vision-auto.js
```

## Manual route override

You can take over from the vision routing at any moment:

1. Click any tree in the game window
2. Bot pauses immediately: `[MANUAL] user click detected — bot paused, listening for more clicks…`
3. Keep clicking trees to build your custom route. Each tree-confirmed click logs `[MANUAL] tile[X,Y] (N/40)`
4. After **20 s without a new click**, the bot decides:
   - **≥ 40 trees clicked** → arms your route, resumes using it until next server recovery
   - **< 40 trees** → discards, resumes vision routing

## Multi-account / multi-instance

Each instance has its own Chrome profile and stats file. Use the wrappers:

```bash
# Terminal 1: alt account's Chrome
./launch-chrome.sh 2

# Terminal 2: alt account's bot
KINTARA_PORT=9223 KINTARA_STATS_FILE=./stats-2-vision.json node vision-auto.js
```

Bots are completely independent — no shared state, separate routes, separate stats.

## Tuning

Top of `vision-auto.js`. The defaults are well-tested but you can tweak:

| Constant | Default | Purpose |
|---|---|---|
| `TARGET_CLUSTER_SIZE` | `40` | Trees per route. Smaller = quicker laps, less consistent throughput |
| `LAPS_PER_RECORDING` | `2` | Replay each route this many times before evaluating |
| `KEEP_LOOPING_TPH` | `1500` | If a route beats this trees/hour, loop it forever |
| `BAIL_TPH` | `1000` | Below this trees/hour mid-lap, ditch the route |
| `BAIL_MISS_RATIO` | `2.0` | Bail if misses > this × chops |
| `REDETECT_EVERY_N_TREES` | `15` | Refresh tree positions mid-route this often |
| `SPAM_SPEED_MS` | `[200, 167, 133]` | Click intervals (random per tree) — 5/6/7.5 per sec |
| `IDLE_GIVEUP_MS` | `2000` | After char arrives, wait this long for chop to start before giving up |
| `WEAR_STALL_MS` | `2500` | If no swing-damage event for this long, the chop is stalled — move on |
| `RECOVERY_TRIGGER_MS` | `60000` | WS-silence threshold that triggers reload |
| `WOOD_THRESHOLD` | `19000` | Pause when wood exceeds this |

## Privacy / safety

- `browser-data/` (your wallet + Kintara session) is **gitignored** — never commit it
- `stats.json`, `stats-vision-auto.json`, etc. are gitignored
- The bot only sends Playwright-driven mouse clicks. It does not modify or inject anything into the game beyond UI inputs you'd make as a player

## Known gotchas

- **Ctrl+C in the Chrome terminal corrupts the profile**. Always Cmd+Q the Chrome window
- **Window resizes invalidate vision calibration** — color targets work across sizes, but click coords depend on viewport. Resize → relaunch the bot
- **Game lag**: vision detection adds CPU load to the same machine running Chrome. Smaller is better; the bot screenshots only once per route + every 15 trees
- **First chop after rejoin may walk far**: the bot's "nearest tree" picker uses last successful chop as the anchor. On a fresh join with no anchor, it picks closest to canvas center

## Repo layout

```
vision-auto.js          # main bot
vision-chop.js          # simpler vision chopper (predecessor)
vision-detect.js        # detection-only debug
sample-color.js
sample-highlight.js
palette-screenshot.js
run-route.js            # route-based bot
record-route.js
clear-routes.js
launch-chrome.sh        # launch Chrome (./launch-chrome.sh [n])
run-bot.sh              # launch run-route bot for instance n
record-bot.sh           # launch recorder for instance n
routes/                 # gitignored — your routes go here
shots/                  # gitignored — debug screenshots
browser-data/           # gitignored — Chrome profile
stats.json              # gitignored
```
