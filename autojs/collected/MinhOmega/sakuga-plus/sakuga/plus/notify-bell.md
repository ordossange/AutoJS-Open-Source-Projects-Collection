# Notify bell `<sakuga-notify-bell>`

A bell button with a count badge. When `count` goes up (or on `ring()`), the bell swings from its top on a loose spring, its clapper lags, shock lines jolt out, ビリビリ lands and the badge pops. Count back to 0: the badge shrinks away.

```html
<sakuga-notify-bell count="2"></sakuga-notify-bell>
```
```js
bell.count++;                       // rings
bell.addEventListener('click', openList);
```

| attribute | what it sets | default |
|---|---|---|
| `count` | unread number | 0 |
| `max` | above it shows "99+" | 99 |
| `label`, `new-label` | accessible name: "Thông báo, 3 mới" | Thông báo, mới |

Property: `count`. Method: `ring()`. Parts: `button`, `badge`. An ordinary `<button>`; the count is in its accessible name.
