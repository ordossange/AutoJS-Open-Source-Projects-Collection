# Collapsible

A header button that opens a panel. The panel drops open on a spring, the content rides down a beat behind, the chevron spins past half a turn and settles, and a hollow フワッ floats off it. Closing springs shut quietly.

## Use it

```html
<script src="/sakuga/sakuga.js"></script>
<script src="/sakuga/plus/collapsible.js"></script>
<sakuga-collapsible label="Why friends said Bye">
  <ul>…</ul>
</sakuga-collapsible>
```

```js
el.addEventListener('toggle', (e) => e.detail.open);
el.open = true;        // from code: no effects
el.toggle();           // as if clicked
```

| attribute | what it sets | default |
|---|---|---|
| `label` | the header text (or use `slot="label"`) | Details |
| `open` | open at the start; reflects the state | off |

- **Events:** `toggle` (bubbles), `detail.open`.
- **Slots:** default (the panel), `label`.
- **Parts:** `box`, `trigger`, `panel`, `chevron`.
- A real `<button aria-expanded aria-controls>`; the panel is a `role=region` and is `hidden` while closed.
- **Icons:** uses `/sakuga/plus/icon.js` glyphs when it is loaded before the element connects; otherwise its own drawn fallbacks.

## Limits

- The open height is measured when it opens; content that grows while open is fine (height goes back to auto once it lands).
