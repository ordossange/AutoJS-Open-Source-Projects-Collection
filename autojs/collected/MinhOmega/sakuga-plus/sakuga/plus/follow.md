# Follow `<sakuga-follow>`

"Theo dõi" → "Đang theo dõi". Follow: squash, fill, a check, ジャーン and a glint at the corner. Unfollow: a puff, no word.

```html
<sakuga-follow></sakuga-follow>
```
```js
el.addEventListener('follow', (e) => save(e.detail.following));
```

| attribute | what it sets | default |
|---|---|---|
| `following` | pressed | off |
| `label`, `label-on` | the two texts | Theo dõi, Đang theo dõi |
| `disabled`, `pending` | | off |

Properties: `following`, `pending`. Methods: `set({following})`, `revert()`. Part: `button`.

**Optimistic updates.** A click changes the state at once and fires the event. Set `el.pending = true` while your request runs (input is ignored, `aria-busy` is set), then call `el.set({...})` with the server values (clears pending) or `el.revert()` to put back what was there before the click (clears pending, a small wobble).
