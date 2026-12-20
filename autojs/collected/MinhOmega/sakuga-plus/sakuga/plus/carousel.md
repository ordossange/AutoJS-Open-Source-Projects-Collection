# Carousel

One slide at a time, moved by swipe/drag, arrows, dots or arrow keys. The strip follows the hand, gives like rubber past either end and springs back with wobble marks; on release it springs to the nearest slide, leaning (skew) by its speed. A change lands サッ with speed lines.

## Use it

```html
<script src="/sakuga/sakuga.js"></script>
<script src="/sakuga/plus/carousel.js"></script>
<sakuga-carousel label="Photos">
  <img src="a.jpg" alt="Front">
  <img src="b.jpg" alt="Side">
</sakuga-carousel>
```

```js
el.addEventListener('change', (e) => e.detail.index);
el.index = 2;   // from code: no effects
```

| attribute | what it sets | default |
|---|---|---|
| `label` | the region's accessible name | Carousel |

- Every child is a slide (`role=group`, `aria-roledescription=slide`, `n of N`). Slides not showing are `inert`.
- **Keyboard:** focus the viewport, then Left/Right. Arrow buttons and dots are real buttons.
- **Parts:** `viewport`, `nav`.
- **Icons:** uses `/sakuga/plus/icon.js` glyphs when it is loaded before the element connects; otherwise its own drawn fallbacks.

## Limits

- Uses its own spring drag, not native `scroll-snap`, so the overscroll and lean can be on springs. One slide per view; no loop or autoplay.
