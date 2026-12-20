# Chess Recorder

A free, local-first **chess.com game recorder with an AI coach**. It saves every game you play (live, while the page is open, and from the public chess.com API), keeps them in your browser, and lets you replay any game on an interactive board with annotations and a chat from **Claude or ChatGPT**, using either your own API key or your normal chat subscription. A bundled **Stockfish** engine runs locally in your browser for evaluation, move classification and mistake training. Chromium Manifest V3, plain JavaScript, no build step, no server.

[![Replay with AI annotations](docs/screenshots/replay.png)](docs/screenshots/replay.png)

## Features

### Recording & sync
- **Live capture** while a game page on chess.com is open: moves, players, board orientation (to know your colour) and result.
- **History sync** through the public chess.com API: last 3 months or the full archive; automatic re-sync once an hour when a username is set.
- API data wins for moves and result, live data fills the gaps (such as your colour), so nothing is lost.

### Library & export
- Games list with search by opponent, filters by result and source, expandable moves and PGN.
- Export all (or the filtered) games to **PGN**; export/import **JSON** for backups.
- English and Russian UI (auto, or switch in the popup).

### AI analysis
- One-click **structured analysis** of a game by Claude or ChatGPT: summary, opening, phases, annotated moves (brilliant ... blunder), better lines, key mistakes and training advice.
- Every answer is **validated with chess.js**: ply numbers are checked against the game, and suggested lines are cut at the first illegal move.
- The analysis comments **every move** (a short note for routine moves, a detailed one for the notable ones).
- **No-key mode:** copy a ready prompt (with the JSON schema) into claude.ai or chatgpt.com and paste the JSON reply back.

### Local engine (Stockfish)
- **Stockfish 19 (WASM, lite, single-threaded)** is bundled and runs in a Web Worker on your machine: nothing is sent anywhere, no key needed.
- **Engine analysis** button on the replay page (depth 10–20, default 14, progress bar): evaluates every position and classifies each move by the drop in the mover's winning chances (lichess thresholds: inaccuracy ≥ 10%, mistake ≥ 20%, blunder ≥ 30%, plus "missed mate"). The result is stored with the game and is not recomputed for the same depth unless you ask.
- **Evaluation bar** next to the board, a clickable **evaluation graph** with marks on mistakes, and an engine line in the move panel ("+1.3 → −2.1 (−34% win chance) · best: Nf3") with the engine's variation as clickable chips.
- **Engine hint** (off by default, so it does not spoil training): a live evaluation (~0.8 s) and a best-move arrow while you explore your own moves or variations.
- **AI + engine:** the engine table (evaluation, win-chance drop, best move per ply) is added to the AI analysis prompt and the chat context, and the model is told to rely on the numbers. **Check AI claims** compares every AI "best move" with the engine and marks it ✓ (within ~0.3 pawns of the engine's best) or ⚠ (with both evaluations).

### Time per move
- Reads `[%clk ...]` from the stored PGN and the increment from `TimeControl` (`600`, `180+2`): time spent per move, clock left, a small time label and bar in the move list, and a time graph.
- **Rushed critical moves** (less than max(3 s, 2% of the base time) on a mistake or blunder, by engine or AI) get an orange ⚡ badge. The time table also goes into the AI prompt and chat context. Games without clock data work as before.

### Training on your mistakes
- **🎯 Train on your mistakes** (link in the games list and the replay page) turns every mistake / blunder / missed win of yours into a puzzle: the position before your move, solution = the engine's best move (or the AI's best move if the game has no engine analysis).
- Click a move; any move within ~0.5 pawns of the engine's best is accepted too (checked live by the engine). Hint, show solution (animated line + the AI comment), next puzzle, "open the game at this move".
- Filters by game, mistake type and phase; random or newest-first order; simple spaced repetition (1, 3, 7, 21 days) with a **Review today** mode and session stats. Progress is stored in `chrome.storage.local` and included in the JSON export.

### My typical mistakes (statistics)
- **📊 My mistakes** (link in the games header) aggregates all your analyzed games for the username from the popup: inaccuracies / mistakes / blunders / missed wins per game (engine classification preferred, else AI), split by **phase**, by **rushed vs normal** moves, by **color** and **time class**, a **monthly trend** (games, win rate, average mistakes per game, average accuracy by the lichess per-move formula), **openings** (games, score, mistakes), **themes** and the **worst moments** (biggest win-chance drops, each opens the replay at that ply).
- Inline-SVG charts, light/dark aware; filters for period (30 / 90 days / all), time class and color. Without engine/AI analysis there is nothing to count: run the analysis (or enable automatic analysis).
- **Themes:** the AI analysis tags every notable move with `themes` (fork, pin, skewer, discovered attack, hanging piece, back rank, mate threat, king safety, time management ...). Games with only an engine analysis get a conservative heuristic tag (a piece left en prise, a missed mate); everything else stays untagged and is counted as "no theme".
- **lichess practice links:** each theme maps to `https://lichess.org/training/<theme>` (opens in a new tab). Buttons appear next to a move's themes in the annotation panel, on the stats theme bars, and in the AI recommendations whenever they mention a pattern (fork, pin, skewer, discovered attack, trapped piece, hanging piece, back rank, zwischenzug, overloading, deflection; Russian wording is detected too). Themes without a lichess category (overloading -> deflection, pawn structure, time management ...) link to a mixed set or the closest category.

### Annotated PGN export
- **⬇ PGN with analysis** on the replay page (download and copy) and per game / **Export all with analysis** on the games page. The file has the usual headers plus `[Annotator "Chess Recorder"]`, NAG symbols (`$1` !, `$2` ?, `$3` !!, `$4` ??, `$6` ?!), comments with the AI text (Markdown stripped, braces escaped), `[%eval 1.23]` / `[%eval #3]`, the original `[%clk ...]`, a summary comment before move 1 and variations `( ... )` built from the AI's best line and the engine PV with correct move numbers.
- It loads in chess.js, in the bundled PGN parser and in lichess: **Study -> Add chapter -> Import PGN** shows the comments, evals and variations.

### Automatic analysis after a game
- In **AI settings** on the games page: on/off, only losses, only rated, time classes, mode (**engine only** or **engine + AI**), max games per day (default 5).
- The trigger is a finished live game (the extension waits ~45 s, then re-fetches that month's archive so the game has `[%clk]`) or a newly synced finished game. A persistent queue in `chrome.storage.local` (`autoQueue`) runs one game at a time, survives service-worker restarts, skips games that are already analyzed and de-duplicates by game id.
- The service worker cannot host the Stockfish Web Worker, so a hidden **offscreen document** (reason `WORKERS`) runs the engine and the AI request, and the result is validated with chess.js like a manual analysis.
- When a game is done you get a **notification** ("Analysis ready: vs X"); clicking it opens the replay. The toolbar icon shows a badge with the number of fresh analyses until you open the games page.

### Batch analysis (Anthropic, -50%)
- On the games page, tick games (or **Select last N without analysis**) and press **Batch analysis (Batch API, -50%)**; a confirmation shows the model and a rough token estimate. Only with the Anthropic provider.
- The extension sends one `POST /v1/messages/batches` with the same prompt, schema and settings as a normal structured analysis (no streaming, no fallbacks), remembers the batch in `chrome.storage.local` (`batches`) and polls it every 5 minutes (`chrome.alarms`). When it has ended, the JSONL results are matched by `custom_id` (any order), validated with chess.js in the offscreen document and saved as analyses marked `via: batch`. Refusals, truncated answers, errors, expired and canceled requests are reported per game. A notification tells you when it is done; the batch list shows status, progress and a **Cancel** button.

### Interactive replay & chat
- Board with coordinates, last-move highlight, arrows from the analysis, a decluttered move list (one main mark per move: the AI's if present, else the engine's; a tiny colored dot where the engine disagrees; small grey time label, underline time bar, ⚡ only on rushed mistakes; a **⋯** menu toggles time / engine marks / explanation dots and is remembered), "mistakes only" filter, autoplay, keyboard navigation.
- **Clickable move references:** every move mentioned in the AI text (summary, comments, chat replies, old free-text analyses) such as `12...Nxe4!`, a run like `41...Rg6+ 42.Kxh7 Ng5+`, or "on move 7" is a link. A move from the game jumps to that position; a move that was not played opens as a variation (dashed underline), checked with chess.js.
- **Explanation for every move:** the panel under the move list gathers the move's comment, the key-mistake / good-move note, the phase comment and the sentences from the summary and chat that mention it. Moves with an explanation get a dot in the move list; a move without one has an **Ask AI about this move** button.
- Play your own moves on the board to explore; the position and your line are sent to the chat as context.
- **Chat per game** with Claude or ChatGPT (switch provider in the panel). Replies can contain clickable variations and board arrows. Chats are stored with the game.
- **No-key chat:** copy the question with position context, ask in the web chat, paste the reply back; it appears in the chat like an API reply.
- Responsive layout: board always in view on desktop, tabs on narrow screens.

## Screenshots

| | |
|---|---|
| ![Popup](docs/screenshots/popup.png) | ![Games list](docs/screenshots/games.png) |
| **Popup:** username, sync, language. | **Games:** search, filters, export, expandable rows. |
| ![Variation mode](docs/screenshots/variation.png) | ![Chat](docs/screenshots/chat.png) |
| **Variation mode:** step through a suggested line on the board. | **Chat:** questions about the position, answers with variations and arrows. |
| ![Mobile](docs/screenshots/replay-mobile.png) | ![Dark theme](docs/screenshots/replay-dark.png) |
| **Phone layout** with Moves / Analysis / Chat tabs. | **Dark theme** follows the system setting. |
| ![Engine](docs/screenshots/engine.png) | ![Training](docs/screenshots/train.png) |
| **Engine:** evaluation bar and graph, engine line, time per move, AI check. | **Training:** puzzles from your own mistakes. |
| ![Statistics](docs/screenshots/stats.png) | |
| **Statistics:** themes, phases, time, trend, openings, worst moments. | |

All screenshots use made-up demo data (`you_demo`, `opponent_demo`, ...).

## Install

1. Open `chrome://extensions` (or `brave://extensions`, `edge://extensions`) and enable **Developer mode**.
2. Click **Load unpacked** and select the `extension/` folder of this repository.
3. Pin the extension icon if you like.

## Quick start

1. Open the popup, enter your chess.com username and press **Sync**.
2. Click **Open all games**, then **🧠 AI review** (full label: *Interactive AI review*) on any game (or just play on chess.com with the page open: it is recorded automatically).
3. To get annotations, set up an AI provider (next section), then press **Make a structured analysis**. Without a key, use **Copy prompt for JSON** and paste the answer back.
4. Click moves, arrows and variation chips; ask the chat about the position on the board.
5. Press **Analyze with engine** on the replay page (no key needed), then try **🎯 Train on your mistakes**.

## AI setup

AI features are optional. Settings live in **AI settings** at the top of the games page: provider, keys, model names (editable) and the system prompt.

| Provider | Get a key | Default model |
|---|---|---|
| Claude (Anthropic) | [platform.claude.com](https://platform.claude.com): add credit under **Billing**, then create a key under **API Keys** | `claude-opus-5-5` |
| ChatGPT (OpenAI) | [platform.openai.com/api-keys](https://platform.openai.com/api-keys) | `gpt-5` |

- **Set a spending limit** with the provider and use a dedicated key for this extension.
- **Cost:** you pay per token. As a rough guide, a full structured analysis with Claude Opus 5.5 costs a few US cents; chat questions are cheaper because the game context is cached (prompt caching with Claude). Cheaper models cost less and are usually fine for chat.
- **Free path, no key:** with a claude.ai or chatgpt.com subscription use **Copy prompt for JSON** / **Open in Claude.ai / ChatGPT** for analysis, and **Copy question with context** + **Add reply to chat** for the chat. Your subscription's usage limits apply.
- Provider can be switched right in the replay page (analysis block and chat panel). A chat keeps the provider it was started with.

## How it works

- **Engine:** `lib/engine.js` starts the vendored Stockfish as a dedicated Web Worker and speaks UCI to it (queue, abort, scores normalised to White's point of view, win% by the lichess formula). The manifest CSP only adds `'wasm-unsafe-eval'`; the single-threaded build needs no cross-origin isolation.

- **Capture:** a content script reads moves, players and result from the open chess.com page; a background service worker stores them in `chrome.storage.local` and syncs the public archive API (`api.chess.com`). Records are merged by game id.
- **Structured output:** analysis and chat replies are requested as JSON with a strict JSON Schema (Anthropic `output_config.format`, OpenAI `response_format: json_schema` with `strict`), streamed over SSE.
- **Validation:** replies are checked with the bundled chess.js: ply numbers are verified against the game, best moves and lines must be legal and are truncated at the first illegal move, chat variations are replayed from their start FEN.
- **Chat context:** the first message carries the game (PGN, players, analysis); every following message adds a short block with the ply, side to move, FEN of the board and your exploration line.
- **Prompt caching:** with Claude, the large game context is marked for caching, so follow-up questions are cheaper and faster.

## Permissions

| Permission | Why |
|---|---|
| `storage`, `unlimitedStorage` | games, analyses, chats, settings, queues stay in `chrome.storage.local` |
| `alarms` | hourly sync, the auto-analysis queue after the wait, polling of batches every 5 minutes |
| `offscreen` | a hidden document that runs the Stockfish Web Worker and chess.js validation for background analysis (a service worker cannot) |
| `notifications` | "analysis ready" / "batch finished" notices; a click opens the replay |
| host `www.chess.com`, `api.chess.com` | live capture and the public game archive |
| host `api.anthropic.com`, `api.openai.com` | only if you use AI (and the Batch API for Anthropic) |

## Privacy

Everything stays in your browser; the engine runs locally. The extension talks only to chess.com and, if you use AI, to the provider you chose (`api.anthropic.com` or `api.openai.com`), sending the game and your questions. API keys are stored in `chrome.storage.local` **unencrypted** and are never included in exports; use a dedicated key with a spending limit. There is no analytics and no server of ours.

## Project structure

```
chess-recorder/
├── extension/               load this folder as an unpacked extension
│   ├── manifest.json
│   ├── background/          service worker: storage, sync, alarms, auto-analysis queue, batches, notifications
│   ├── content/             live capture on chess.com
│   ├── pages/
│   │   ├── popup/           popup
│   │   ├── games/           games list, export/import, AI settings
│   │   ├── replay/          board, annotations, chat, engine UI
│   │   ├── train/           training on your mistakes
│   │   ├── stats/           "My typical mistakes" statistics page
│   │   ├── offscreen/       hidden document: engine + validation for background jobs
│   │   └── shared/          common styles, shared board module (board.js)
│   ├── lib/
│   │   ├── pgn.js           PGN parsing, record merging, chess.com API
│   │   ├── analysis.js      prompts, schemas, Anthropic/OpenAI requests, SSE, Markdown
│   │   ├── moverefs.js      finds move references in text, resolves them to game plies / variations
│   │   ├── annotations.js   answer parsing, schema check, chess.js validation
│   │   ├── chat.js          chat prompts, context, manual (no-key) flow
│   │   ├── engine.js        UCI wrapper over the Stockfish worker, win%, game analysis
│   │   ├── engineeval.js    move classification, engine table for prompts, AI claim check
│   │   ├── clock.js         [%clk] parsing, time per move, rushed-move detection
│   │   ├── puzzles.js       puzzles from mistakes, answer check, spaced repetition
│   │   ├── stats.js         aggregation for the statistics page (accuracy, phases, trend, openings)
│   │   ├── themes.js        theme vocabulary, lichess links, keyword detection, heuristic tagger
│   │   ├── pgnexport.js     annotated PGN (NAG, comments, evals, clocks, variations)
│   │   ├── auto.js          auto-analysis conditions, persistent queue, daily cap
│   │   ├── batch.js         Message Batches request builder and JSONL result parser
│   │   └── i18n.js          en/ru strings
│   ├── vendor/chess.js      chess.js 1.4.0 (ESM) + license
│   ├── vendor/stockfish/    Stockfish 19 lite single-threaded WASM + GPL-3.0 text
│   ├── _locales/{en,ru}/    UI strings
│   └── icons/
├── LICENSE                  GPL-3.0
├── tests/                   Node tests
├── scripts/make_icons.py    icon generator
└── docs/screenshots/        README images
```

## Development

No build step: edit files and reload the extension.

```sh
node tests/run.js              # unit tests (incl. UCI parsing, classification, clocks, puzzles, stats, themes, PGN export, auto queue, batch), OpenAI strict-schema check, i18n check
python3 scripts/make_icons.py  # regenerate extension icons
```

## Limitations

- The AI's own evaluations and variations are approximate (only move legality is verified); run the engine analysis to get reliable numbers. The bundled Stockfish is the *lite* build (small NNUE net, single thread): weaker and slower than desktop Stockfish, and evaluations at depth 10–14 can be noisy. Analysis uses your CPU (a whole game at depth 14 takes from a few seconds to a minute).
- Engine puzzles accept alternatives by a live evaluation, so very close alternatives may occasionally be judged differently than by a deeper engine. Puzzles from AI-only analysis need an exact match with the AI's move.
- Automatic analysis runs only while the browser is open; the offscreen document runs the engine on your CPU. If the chess.com API has not published a just-finished game, the analysis is retried a few times and then runs on the live record (without clock data).
- Batches finish within 24 h at most (usually much faster); their results are collected when the browser is open. lichess has no "overloading" puzzle theme, so it links to "deflection".
- Time per move needs `[%clk]` data (chess.com API games have it; live-only recordings do not). The first move of each side is measured from the base time.
- Live capture relies on the markup of chess.com pages and may break when they change. Synced API data is always more reliable.
- Unusual variants (e.g. Chess960) may not replay completely.
- A deleted game can come back at the next sync.
- Not affiliated with or endorsed by chess.com, Anthropic or OpenAI. All trademarks belong to their respective owners.

## License

**GPL-3.0** (see [LICENSE](LICENSE)), because the extension bundles Stockfish, which is GPL-3.0 licensed. If you redistribute the extension, you must keep it under the GPL and provide the source.

## Third-party

Bundled in `extension/vendor/`, loaded locally with no CDN:

- [Stockfish](https://github.com/official-stockfish/Stockfish) 19 via [stockfish.js](https://github.com/nmrugg/stockfish.js) 19.0.1 (GPL-3.0), lite single-threaded WASM build, about 1.9 MB. License text in `extension/vendor/stockfish/COPYING.txt`.
- [chess.js](https://github.com/jhlywa/chess.js) (BSD-2-Clause), with its license.

The vendored Stockfish raises the extension size from under 0.5 MB to about 2.4 MB.

---

[Русская версия](README.ru.md)
