# sakuga-tabbar

A glass bottom bar for phones, tablets and foldables. The notch in its top edge follows the active tab: the old icon drops back into the row and squashes, the notch and a white disc slide over on one spring (the notch widens and goes shallow with speed, the disc stretches), and the new icon rises into the disc. The centre FAB is always a raised circle. Pressing it squashes it, then fires a burst and ドン.

```html
<script src="/sakuga/sakuga.js"></script>
<script src="/sakuga/plus/icon.js"></script>          <!-- only for data-icon; or put an <svg> in each link yourself -->
<script src="/sakuga/plus/fx-extra.js"></script>      <!-- optional: ポチッ on landing -->
<script src="/sakuga/plus/tabbar.js"></script>
<sakuga-tabbar role="navigation" aria-label="Điều hướng">
  <a href="/" data-icon="home" aria-current="page">Bảng tin</a>
  <a href="/?sort=split" data-icon="fire">Nóng</a>
  <a href="/new" data-icon="plus" data-fab>Đăng</a>
  <a href="/?sort=done" data-icon="trophy">Đã chốt</a>
  <a href="/me" data-icon="user">Tôi</a>
</sakuga-tabbar>
```

**Children** are real `<a>`s, slotted rather than copied, so focus, Enter, middle-click and the accessibility tree are the browser's own. If a link already contains an `<svg>` (for example from server-rendered icons), that icon is the one that moves. Otherwise `data-icon` builds one with `SakugaIcons.svg`. `data-fab` marks the centre action.

| Attribute | |
|---|---|
| `active` | Index or `href` of the selected tab, applied with no effects. Without it, the link with `aria-current="page"` is selected. No match means none is selected and the bar has no notch. |
| `inline` | Lays the bar out in the page flow instead of fixed to the bottom. It also turns off hide-on-scroll and the desktop hiding (used for demos). |
| `aria-label` / `label` | The landmark name. The element sets `role="navigation"` when the page has not set it. |

| Property / event | |
|---|---|
| `active` | Get or set the selected index (quiet). |
| `change` | `{ detail: { index, href } }`, fired when a tab is tapped. It can be cancelled: `preventDefault()` stops the navigation, and the landing beat then plays in place (SPA use, demos). |

**When it navigates.** A plain tap moves the selection at once, then follows the link when the notch lands, at most 180 ms later. Modified clicks (Ctrl, ⌘, Shift, middle button, `target=_blank`) and taps on the current tab are left to the browser. The next page plays the landing (the notch gulps, the disc squashes, a puff on each side, ticks and ポチッ) when the last page set the flag in `sessionStorage` less than 5 s ago. With reduced motion, the link is followed immediately and nothing animates. When the page comes back from the bfcache, the server's selection is restored.

**Where the notch rests.** It sits under the active tab. The FAB is not in a notch: it sits on the rim as a raised primary circle. When the FAB's own page is active (for example `/new`), the notch moves under the FAB and the FAB drops into it.

**Layout.** It is fixed at the bottom, 12px in from each side and `10px + env(safe-area-inset-bottom)` up, 62px tall, at most 520px wide and centred. It is shown at ≤1024px and hidden above that, where the header nav takes over. At ≤330px (folded cover screens, about 280px), the side insets become 6px and the labels 10px. On a dual-screen device with `horizontal-viewport-segments: 2`, it sits inside the right segment (`env(viewport-segment-left 1 0)`). With `vertical-viewport-segments: 2`, it stays at the bottom, which is already inside the bottom segment. Scrolling down more than 24px hides it, and scrolling up shows it, on a spring. It is always shown within 80px of the top and whenever focus is inside it. Give the page about `112px + env(safe-area-inset-bottom)` of bottom padding.

**Before the script loads.** Style `sakuga-tabbar:not(:defined)` with the same box: fixed position, 62px tall, flex row, links laid out as below. Then the labels do not move when it upgrades. `src/layouts/Base.astro` has a copy you can follow.

**Look.** The fill is `rgb(255 255 255 / .6)` with `backdrop-filter: blur(14px) saturate(1.7)`, clipped to the notched outline. On top of that sit a flat white reflection band, two slanted manga glints and a white specular line just inside the top edge. The outline is a 2.5px `--sk-ink` line, and a hard `--sk-soft` shadow sits outside the shape. The disc is `--sk-card`, the FAB is `--sk-pri`, and the active icon's second tone turns `--sk-acc`. CSS var `--tb-bw` sets the line width. Parts: `glass`, `row`.

**Cost.** It is off the shared clock while nothing moves, so an idle page with the bar runs no animation frames.
