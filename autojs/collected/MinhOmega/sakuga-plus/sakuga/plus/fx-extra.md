# fx-extra

More sound-effect lettering and drawn effects for `window.SakugaFX`. Load it after `/sakuga/sakuga.js`:

```html
<script src="/sakuga/sakuga.js"></script>
<script src="/sakuga/plus/fx-extra.js"></script>
```

Everything lands on the core's front canvas, follows the core rules (two tones and a line, leaves by shrinking or thinning, timing on the shared clock), and does nothing under `prefers-reduced-motion`. Guard calls if the file may be missing: `fx.focus?.(x, y)`, `fx.WORDS.ban ? sfx('ban', …) : sfx('pon', …)`.

## Lettering

Once the file is loaded, `sfx(word, x, y, { size, rot, life, col, edge, dots })` works for every id below, same as the core six. You can also pass `...hollow()` or `...dotted()`. Every word sits in a 520-wide box like the core words, so `size` is the box width. Tall words (the two-row ones) are capped at 340 high and centred in that box. `SakugaFX.EXTRA_WORDS` lists the new ids.

| id | word | meaning | use it for |
|---|---|---|---|
| `ban` | バン！ | bang, reveal | a result or card revealed |
| `dododo` | ドドド | menace, approach | something big incoming, a countdown |
| `kira` | キラッ | sparkle | new, shiny, a highlight |
| `pika` | ピカッ | flash | a light turning on, an idea |
| `zawa` | ザワザワ | unease | a risky choice, a warning that is not an error |
| `baki` | バキッ | crack, break | deleting, breaking a streak |
| `doki` | ドキドキ | heartbeat | waiting on a vote, suspense |
| `shiin` | シーン | silence | empty states, no results |
| `gaan` | ガーン！ | shock | errors, failure, a "bye" verdict |
| `zudon` | ズドン | heavy drop | a heavy thing landing, a final decision |
| `pachi` | パチパチ | applause | success, a goal reached |
| `fuwa` | フワッ | float, open | a popover or sheet opening softly |
| `biri` | ビリビリ | electric | alerts, a live or hot item |
| `jaan` | ジャーン！ | ta-da | an unveiling or launch |
| `pochi` | ポチッ | press | selecting, a small button press |
| `sa` | サッ | quick slide | a drawer or tab sliding in |
| `gata` | ガタッ | jolt | someone jumping up, a sudden change |
| `hyuu` | ヒュー | whoosh | closing, something flying away |
| `nyu` | ニュッ | pop out | a tooltip or item popping out |
| `goro` | ゴロゴロ | roll | scrolling, loading, rolling dice |
| `pera` | ペラッ | page flip | pagination, a carousel turning |
| `chu` | チュッ | kiss | a like, a favourite |

The lettering is made from the katakana of **Dela Gothic One**, © 2020 The Dela Gothic Project Authors (github.com/syakuzen/DelaGothic), under the SIL Open Font License 1.1 (from github.com/google/fonts/tree/main/ofl/delagothicone; the license is in `tools/lettering/fonts/delagothicone-OFL.txt`). `tools/lettering/build.py` tilts, scales and drops each glyph, kerns the glyphs tight, slants the word, and wobbles the outline into a painted edge. The result is stored as path data, so the font is never loaded at runtime. To rebuild: `uv run --with fonttools --with skia-pathops python tools/lettering/build.py`.

## Effects

Points are page coordinates; use `at(el, fx, fy)` to get one on an element. Where an option list is shown, all options are optional.

| call | what it draws |
|---|---|
| `focus(x, y, { n = 56, r = 90, life = 0.5, w = 9 })` | 集中線: wedges that shoot in from past the screen edge toward the point, stop about `r` short of it, then thin away. A few of them are pink. `x` and `y` default to the centre of the viewport. |
| `shake(el \| null, amp = 8, life = 0.45)` | Knocks the element sideways on a stiff spring. It uses the CSS `translate` property, so it combines with a component's own `transform`. With `null` it shakes the page: every child of `body` that is not `position: fixed`, plus the effects canvas. It never touches `body` itself, because a transform there would re-anchor every fixed element. |
| `vein(x, y, { r = 14, life = 0.8, rot })` | 💢: four pink veins pop in on a spring, throb twice, then shrink. |
| `sweat(x, y, { n = 2, size = 7, life = 0.9, dir = 1 })` | Teardrops that bead up, slide down a small arc and shrink. `dir = -1` slides them to the left. |
| `hearts(x, y, { n = 5, size = 10, life = 1.1, spread = 30 })` | Hearts, pink and paper, that pop out, float up swaying, and shrink. |
| `sparkles(x, y, { n = 6, r = 40, size = 10, life = 0.6 })` | A cluster of the core `kira` glints that open one after another inside radius `r`. |
| `flash(x, y, { life = 0.16 })` | An impact frame: the viewport goes ink with a paper burst at the point, then an ink burst shrinks away. It lasts one or two tenths of a second, so use it on the single biggest hit only. Under reduced motion it draws nothing. |
| `confetti(x, y, { n = 30, speed = 460, life = 1.8, spread = 0.75, dir = -PI/2 })` | Paper slips, a quarter of them pink, thrown up in a fan. Each slip shows its light side or its shadow side as it flips, flutters down against drag, then shrinks away. |
| `zigzag(x, y, { x2, y2 } \| { ang, len = 120 }, { segs = 6, w = 20, life = 0.4 })` | A tapered two-tone lightning bolt from the point to (`x2`, `y2`), or along `ang` for `len`. It grows out, jumps to new kinks every few frames, then thins. |
| `emanata(el, opts)` or `emanata(x, y, { r, n = 7, life = 0.55, dir = -PI/2, fan = 2.4, len = 18 })` | Shock lines: a fan of short ink wedges around a head or element that jolt outward and thin away. Given an element, `r` defaults to half its size. |
| `stars(el, opts)` or `stars(x, y, { n = 3, r, size = 10, life = 1.4, speed = 1.6 })` | Dizzy stars orbiting a flat ellipse. Stars on the far side of the orbit are smaller and drawn behind; one star is pink. |
