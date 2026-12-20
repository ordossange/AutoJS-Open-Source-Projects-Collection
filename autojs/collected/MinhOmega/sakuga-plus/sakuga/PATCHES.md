# Local patches to Sakuga VFX

`sakuga.js` (and the core copy inside `toggle.js`) is Sakuga VFX by Justin Finkelman (MIT, see `LICENSE.txt`, github.com/finktheartist/sakuga-vfx). Buy or Bye ships it with these changes. Each one is marked in the code with `buyorbye patch` / `Buy or Bye patch`.

| File | Change | Why |
|---|---|---|
| `sakuga.js` (api object) | `WORDS` is exported on `window.SakugaFX` | sakuga-plus (`plus/fx-extra.js`) registers more lettering |
| `sakuga.js`, `toggle.js` (`size()`) | effects canvas DPR is capped at 2 (upstream 2.5), with a total budget of 8 MP | the fixed full-viewport canvas was viewport × DPR: ~132 MB on an 8K screen at DPR 1 and ~530 MB at a 7680×4320 viewport at DPR 2; now ≤ ~32 MB. Phones (DPR 3) render effects at 2x (upstream 2.5x); a 4K screen (1920×1080 CSS at DPR 2) at ~1.96x; 5K (2560×1440 at DPR 2) at ~1.47x; 8K (3840×2160 at DPR 2) at ~0.98x. Checked by eye: phones and 4K look as crisp as before. At 8K, the edges are about one device pixel softer when zoomed in, which is hard to notice at normal viewing distance for effects that last under a second |

Copies of these files elsewhere (the public sakuga-plus repo, registry builds) should carry this note too.
