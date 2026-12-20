# Like `<sakuga-like>`

Heart button with a count. Like: heart squashes and springs up pink, hearts float off, wedges fan out, チュッ in hollow letters. Unlike: a small puff.

```html
<sakuga-like count="128"></sakuga-like>
```
```js
el.addEventListener('like', (e) => save(e.detail));   // { liked, count }
```

| attribute | what it sets | default |
|---|---|---|
| `liked` | pressed | off |
| `count` | number shown | 0 |
| `no-count` | hide the number | off |
| `label` | accessible name | Thích |
| `disabled`, `pending` | | off |

Properties: `liked`, `count`, `pending`. Methods: `set({liked, count})`, `revert()`. Part: `button`. A `<button aria-pressed>`.

**Optimistic updates.** A click changes the state at once and fires the event. Set `el.pending = true` while your request runs (input is ignored, `aria-busy` is set), then call `el.set({...})` with the server values (clears pending) or `el.revert()` to put back what was there before the click (clears pending, a small wobble).

## Language

`strings='{"key": "…"}'` (JSON, read on first render) is merged over the Vietnamese defaults; an explicit `*-label` attribute still wins. Numbers, money and times use the nearest `[lang]` ancestor (else `<html lang>`, else `vi`). Keys: `label` (Thích).
