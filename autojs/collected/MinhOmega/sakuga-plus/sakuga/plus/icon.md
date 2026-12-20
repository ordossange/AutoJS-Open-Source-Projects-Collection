# sakuga-icon

98 icons in the Sakuga look: an ink line (`currentColor`) over a flat lavender second tone (`--sk-soft`). Plain, no animation unless `pop`.

```html
<script src="/sakuga/plus/icon.js"></script>
<sakuga-icon name="cart"></sakuga-icon>
<button><sakuga-icon name="yes" size="22" pop></sakuga-icon> Mua</button>
<sakuga-icon name="heart" accent label="Đã thích"></sakuga-icon>
```

| Attribute | |
|---|---|
| `name` | Icon name (list below). Unknown name renders nothing. |
| `size` | Pixels, default `20`. Looks right from 16 to 48. |
| `tone` | `duo` (default: line + lavender layer), `line` (line only), `solid` (filled silhouette). |
| `accent` | Pink (`--sk-acc`): the second tone in `duo`, the whole glyph in `line`/`solid`. Pink is for accents only. |
| `label` | Gives the icon `role="img"` and this `aria-label`. Without it the icon is `aria-hidden`. |
| `pop` | When the closest button / link / label / `[role=button|tab|switch]` (or the icon) is clicked, the icon squashes flat and springs back past full size. Runs on the SakugaFX clock; nothing under reduced motion or without `/sakuga/sakuga.js`. |

Colour comes from CSS: `color` for the line, `--sk-soft` for the second tone, `--sk-acc` for accent.
The SVG is light DOM, so the tag also works inside other components' shadow roots.

**Without the element** (string building, SSR): `window.SakugaIcons.svg(name, { size, tone, accent, label, cls })` returns the `<svg>` string;
`SakugaIcons.names` lists the names. Server code can `import { svg, names } from '…/public/sakuga/plus/icons-data.js'` (same data, ES module).

**Names**
votes/money: `yes no approve reject bye cart bag store tag deal percent wallet coins money piggy receipt gift chart`
social: `chat chat-dots send swap heart bookmark share copy link external bell user users flag eye eye-off image upload camera`
ui: `settings sliders search plus minus close check chevron-up chevron-down chevron-left chevron-right arrow-up arrow-down arrow-left arrow-right more more-v menu home trash edit filter sort login logout sun moon fire trending bolt clock hourglass calendar sparkle star trophy crown info warning error help`
categories: `phone laptop shirt couch beauty drop gamepad palette motorbike car coffee food plane luggage book graduation box`
moods: `happy neutral sad`

**Adding one:** add `ourName: 'phosphor-name'` (browse phosphoricons.com) to `MAP` in `tools/icons/build.mjs`, then
`npm pack @iconify-json/ph && tar xzf iconify-json-ph-*.tgz && node tools/icons/build.mjs package/icons.json`.

## Attribution
Icon artwork: [Phosphor Icons](https://phosphoricons.com) by Helena Zhang and Tobias Fried, MIT License, © 2023 Phosphor Icons.
Full text in `ICONS_LICENSE.txt`; keep it next to the files when you redistribute them. No visible credit is required in the app.
