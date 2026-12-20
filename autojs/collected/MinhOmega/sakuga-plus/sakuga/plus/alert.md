# Alert

A callout for info, success, warning and danger. Plain at rest; the arrival is the beat: it drops in stretched tall and squashes onto its spot. Info gets wedges and a hollow ポン, success a burst behind the icon and バン, warning a zigzag and ビリビリ, danger a shake and ガーン. Dismiss shrinks it to nothing, closes the gap and removes it.

## Use it

```html
<script src="/sakuga/sakuga.js"></script>
<script src="/sakuga/plus/alert.js"></script>
<sakuga-alert variant="warning" heading="Almost closed" dismissible>Ten minutes left to vote.</sakuga-alert>
```

```js
el.addEventListener('close', () => …);   // fired just before it removes itself
el.show();    // play the arrival again
el.close();   // dismiss from code
```

| attribute | what it sets | default |
|---|---|---|
| `variant` | `info`, `success`, `warning` or `danger` | info |
| `heading` | the title (or `slot="title"`) | none |
| `dismissible` | shows the × button | off |
| `quiet` | skip the arrival the first time it is on screen | off |

- The arrival plays once, the first time 60% of it is on screen.
- `warning` and `danger` use `role=alert`, the others `role=status`.
- **Parts:** `box`, `icon`, `title`, `dismiss`.
- **Icons:** uses `/sakuga/plus/icon.js` glyphs when it is loaded before the element connects; otherwise its own drawn fallbacks.

## Limits

- Inserting an alert announces it; one that is in the HTML from the start is not announced (that is how live regions work).
