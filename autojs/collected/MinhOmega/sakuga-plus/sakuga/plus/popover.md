# Popover

A panel that springs out of its trigger like a speech bubble, its tail pointing at the trigger, turning as it grows, with puffs either side, wedges at the corner and a hollow フワッ. It shrinks back into the trigger when it closes.

## Use it

Needs `_pos.js` then `popover.js`.

```html
<sakuga-popover side="bottom" align="center" label="Price alert">
  <sakuga-button slot="trigger" variant="secondary">Price alert</sakuga-button>
  …content…
</sakuga-popover>
```

```js
el.show(); el.hide(); el.open;   // events: open, close
```

| attribute | what it sets | default |
|---|---|---|
| `side` | `bottom`, `top`, `left`, `right`; flips when there is no room | bottom |
| `align` | `start`, `center`, `end` | center |
| `label` | the panel's accessible name | Popover |
| `open` | open / reflects state | off |

- **Click the trigger** to toggle. Focus moves into the panel (`[autofocus]`, the first control, or the panel). **Escape** closes and refocuses the trigger; a **click outside** or **tabbing out** closes it.
- The trigger gets `aria-expanded` and `aria-haspopup="dialog"`; the panel is `role="dialog"`. Lives in the top layer and follows the trigger while you scroll.
- **CSS:** `--sk-pop-width` (max 300px); part `panel`.

## Limits

- If the trigger is a custom element (e.g. `<sakuga-button>`), the `aria-expanded` sits on its host, not its inner button.
