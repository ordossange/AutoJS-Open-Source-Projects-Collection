# Bookmark `<sakuga-bookmark>`

A ribbon icon button. Save: it flips over like a page and lands filled with ペラッ and two wedges at its tail. Unsave: flips back plain in a puff.

```html
<sakuga-bookmark></sakuga-bookmark>
```
```js
el.addEventListener('bookmark', (e) => save(e.detail.saved));
```

| attribute | what it sets | default |
|---|---|---|
| `saved` | pressed | off |
| `label` | accessible name + tooltip | Lưu |
| `disabled`, `pending` | | off |

Properties: `saved`, `pending`. Methods: `set({saved})`, `revert()`. Part: `button`.

**Optimistic updates.** A click changes the state at once and fires the event. Set `el.pending = true` while your request runs (input is ignored, `aria-busy` is set), then call `el.set({...})` with the server values (clears pending) or `el.revert()` to put back what was there before the click (clears pending, a small wobble).
