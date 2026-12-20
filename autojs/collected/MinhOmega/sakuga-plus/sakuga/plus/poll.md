# Poll `<sakuga-poll>`

A multi-option poll from `<option>`s. Vote: your row squashes, bars fill one after another on springs, then the leader gets wedges, confetti and ジャーン. Results (bars, %, ★ on the leader) show after you vote, or always with `results` / `closed`. Clicking your option again takes the vote back.

```html
<sakuga-poll question="Màu nào?">
  <option value="black" data-votes="14">Đen nhám</option>
  <option value="white" data-votes="9">Trắng sứ</option>
</sakuga-poll>
```
```js
el.addEventListener('vote', (e) => save(e.detail.value));   // { value: 'black' | '', prev }
el.set({ counts: { black: 15, white: 9 } });                // or counts: [15, 9]
```

| attribute | what it sets | default |
|---|---|---|
| `question` | heading + group name | – |
| `label` | group name when no question | Thăm dò |
| `value` | your option | none |
| `results` | show results before voting | off |
| `closed` | no more voting; results shown, "· đã đóng" | off |
| `disabled`, `pending` | | off |

Properties: `value`, `counts`, `pending`. Methods: `set({counts, value})`, `revert()`. Event: `vote`. Parts: `question`, `option`, `total`.

**Optimistic updates.** A click changes the state at once and fires the event. Set `el.pending = true` while your request runs (input is ignored, `aria-busy` is set), then call `el.set({...})` with the server values (clears pending) or `el.revert()` to put back what was there before the click (clears pending, a small wobble).

Options are `<button aria-pressed>`s whose accessible name includes % and votes once results show.

## Language

`strings='{"key": "…"}'` (JSON, read on first render) is merged over the Vietnamese defaults; an explicit `*-label` attribute still wins. Numbers, money and times use the nearest `[lang]` ancestor (else `<html lang>`, else `vi`). Keys: `group`, `votes` ({n} phiếu), `closed`, `picked` (Đã chọn {label}), `unvoted`.
