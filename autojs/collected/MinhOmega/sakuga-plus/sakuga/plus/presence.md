# Presence `<sakuga-presence>`

"N người đang xem" pill with a breathing live dot. A count change pops the number (up: two wedges; down: a dip). The dot is the only thing that moves at rest; it stops under reduced motion and goes grey at 0.

```html
<sakuga-presence count="7"></sakuga-presence>
```
```js
el.count = msg.n;
```

| attribute | what it sets | default |
|---|---|---|
| `count` | | 0 |
| `label` | template with `{n}` | {n} người đang xem |

Property: `count`. Part: `pill`. Not a live region on purpose (it would chatter).

## Language

`strings='{"key": "…"}'` (JSON, read on first render) is merged over the Vietnamese defaults; an explicit `*-label` attribute still wins. Numbers, money and times use the nearest `[lang]` ancestor (else `<html lang>`, else `vi`). Keys: `label` ({n} người đang xem).
