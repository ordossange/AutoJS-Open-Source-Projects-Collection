# Stockfish (vendored)

- **What:** Stockfish 19 chess engine compiled to WebAssembly, "lite, single-threaded" build
  (`stockfish-19-lite-single.js` + `stockfish-19-lite-single.wasm`, about 1.9 MB with the small NNUE net).
- **Source:** npm package [`stockfish`](https://www.npmjs.com/package/stockfish) 19.0.1, i.e. [nmrugg/stockfish.js](https://github.com/nmrugg/stockfish.js)
  (Chess.com, LLC), based on [Stockfish](https://github.com/official-stockfish/Stockfish) by T. Romstad, M. Costalba, J. Kiiski, G. Linscott and contributors.
  Files are copied unmodified from the package's `bin/` folder.
- **License:** GPL-3.0, full text in `COPYING.txt` (same as the repository's `LICENSE`).
- **How it is used:** `extension/lib/engine.js` starts the `.js` file as a dedicated Web Worker and talks UCI to it.
  The `.wasm` must stay next to the `.js` file. The single-threaded build needs no `SharedArrayBuffer`, no COOP/COEP headers;
  the manifest only adds `'wasm-unsafe-eval'` to the extension-page CSP.
- **Updating:** `npm pack stockfish`, extract, copy the matching `stockfish-<ver>-lite-single.{js,wasm}` here, and update `WORKER_PATH` in `extension/lib/engine.js`.
