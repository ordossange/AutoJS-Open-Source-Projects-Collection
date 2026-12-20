# Hover Card

A preview card for a link or a name. Rest the pointer on the trigger (or focus it) and after a moment the card springs out of it like a speech bubble, with puffs, wedges and a hollow ニュッ. Move off both trigger and card and it shrinks back after a short delay.

## Use it

Needs `_pos.js`, `popover.js`, then `hover-card.js`.

```html
<sakuga-hover-card open-delay="500" close-delay="250">
  <a slot="trigger" href="/u/mika">@mika</a>
  …card content…
</sakuga-hover-card>
```

| attribute | what it sets | default |
|---|---|---|
| `open-delay` / `close-delay` | milliseconds | 500 / 250 |
| `side`, `align` | as the popover | bottom, center |

- It does not take focus; Escape closes it. Moving the pointer onto the card keeps it open.
- Mouse and keyboard focus only: a tap follows the link, as it should. Don't put anything essential in it.
