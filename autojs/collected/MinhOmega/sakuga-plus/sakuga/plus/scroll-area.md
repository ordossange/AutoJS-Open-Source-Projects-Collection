# Scroll Area

A box that scrolls with a thin ink scrollbar. Plain while you scroll; hitting the top or bottom with speed bumps the content past the edge and springs it back, with wobble marks and ゴロゴロ.

## Use it

```html
<script src="/sakuga/sakuga.js"></script>
<script src="/sakuga/plus/scroll-area.js"></script>
<sakuga-scroll-area label="Recent votes" style="height:240px">…</sakuga-scroll-area>
```

| attribute | what it sets | default |
|---|---|---|
| `label` | the scroll region's accessible name | Scrollable content |
| `bare` | no border/background/padding | off |

- Native scrolling (wheel, touch, keyboard once focused — the viewport is `tabindex=0`).
- Set the height on the element (default 220px).
- **Parts:** `box`, `viewport`.

## Limits

- The bump is vertical only.
