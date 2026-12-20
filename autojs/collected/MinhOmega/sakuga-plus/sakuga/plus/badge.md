# Badge

A small label, optionally with a count. When the count changes it squashes, springs up a size too big, and a hollow ポン lands by its corner with two wedges (and a puff when it went up).

## Use it

```html
<script src="/sakuga/sakuga.js"></script>
<script src="/sakuga/plus/badge.js"></script>
<sakuga-badge variant="accent" count="3">Votes</sakuga-badge>
<sakuga-badge count="120" max="99"></sakuga-badge>   <!-- shows 99+ -->
```

```js
el.count = el.count + 1;   // pops
el.pop();                  // play the pop yourself
```

| attribute | what it sets | default |
|---|---|---|
| `variant` | `default`, `secondary`, `outline`, `accent`, `ink` | default |
| `count` | a number shown after the label | none |
| `max` | above this it shows `max+` | 99 |

- **Part:** `badge`.
- Setting the same count again does nothing.

## Limits

- No dismiss button; it is a label, not a chip.
