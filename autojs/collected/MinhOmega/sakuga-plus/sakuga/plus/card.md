# Card

A panel with header, content and footer. Hover or focus inside lifts it up and left on a spring while its lavender shadow grows under it. With `pressable` it is one big button: press squashes it, release springs it back with wedges and a hollow ポチッ.

## Use it

```html
<script src="/sakuga/sakuga.js"></script>
<script src="/sakuga/plus/card.js"></script>
<sakuga-card heading="Air fryer, 5 L" description="Posted 2 h ago">
  Is it worth it?
  <sakuga-badge slot="footer">Hot</sakuga-badge>
</sakuga-card>
<sakuga-card pressable heading="Open the poll">…</sakuga-card>
```

```js
card.addEventListener('click', open);   // pressable cards also click on Enter/Space
```

| attribute | what it sets | default |
|---|---|---|
| `heading` | title in the header | none |
| `description` | line under the title | none |
| `pressable` | makes the whole card a `role=button`, focusable | off |

- **Slots:** `header` (replaces heading/description), default, `footer`.
- **Parts:** `card`, `header`, `content`, `footer`.

## Limits

- Do not put links or buttons inside a `pressable` card (nested interactive content).
