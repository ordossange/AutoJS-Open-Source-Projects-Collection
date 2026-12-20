# Vote `<sakuga-vote>`

The Buy-or-Bye hero control: Thông qua / Từ chối. Thông qua: squash, one-frame invert, burst behind, focus lines, バン. Từ chối: slash, a paper cut line that thins away, falling crystals, バキッ, a small shake. Picking your current choice again takes the vote back (puff + シュッ).

```html
<script src="/sakuga/sakuga.js"></script><script src="/sakuga/plus/fx-extra.js"></script><script src="/sakuga/plus/vote.js"></script>
<sakuga-vote meter yes="41" no="23" value="0"></sakuga-vote>
```
```js
el.addEventListener('vote', async (e) => {            // e.detail = { value: 1 | -1 | 0, prev }
  el.pending = true;
  try { const r = await api(`/api/posts/${id}/vote`, { method: 'POST', body: { v: e.detail.value } }); el.set({ yes: r.yes, no: r.no, value: r.my_vote }); }
  catch { el.revert(); }
});
socketMsg => el.set({ yes, no });                      // live: meter + counts roll, no big effects
```

| attribute | what it sets | default |
|---|---|---|
| `yes`, `no` | counts | 0 |
| `value` | 1, -1 or 0 | 0 |
| `meter` | show the split bar with % and counts | off |
| `closed` | voting over: buttons off, "Đã hết giờ bình chọn" (`closed-label`) | off |
| `disabled` | buttons off (e.g. your own post) | off |
| `pending` | request in flight | off |
| `compact` | smaller buttons and a lighter beat for lists (burst + word, no focus lines or shake) | off |
| `yes-label`, `no-label`, `label` | button texts, group name | Thông qua, Từ chối, Bình chọn |
| `sfx` | the two impact words, "<yes> <no>" (names in `SakugaFX.WORDS`, e.g. `kira shiin`); an unknown name falls back | `ban baki` |

Properties: `value`, `counts` ({yes, no}), `pending`. Methods: `set({yes, no, value})`, `revert()`. Event: `vote`. Parts: `row`, `button`, `yes`, `no`, `meter`, `closed`.

**Optimistic updates.** A click changes the state at once and fires the event. Set `el.pending = true` while your request runs (input is ignored, `aria-busy` is set), then call `el.set({...})` with the server values (clears pending) or `el.revert()` to put back what was there before the click (clears pending, a small wobble).

- Real `<button aria-pressed>`s in a group; a polite live region says what happened. Works with effects off.
- The burst sits on a back canvas 160px around the control; the app's `html { overflow-x: clip }` keeps it from widening the page.
- Icons: when `/sakuga/plus/icon.js` is loaded first, the UI glyphs in this set (vote check/close, heart, bookmark, follow plus/check, share, copy, bell, comment kinds, Hữu ích, regret moods, the reaction picker face) come from `SakugaIcons`; without it they fall back to the built-in SVGs / emoji.

## Language

`strings='{"key": "…"}'` (JSON, read on first render) is merged over the Vietnamese defaults; an explicit `*-label` attribute still wins. Numbers, money and times use the nearest `[lang]` ancestor (else `<html lang>`, else `vi`). Keys: `yes`, `no`, `group`, `closed`, `tot` ({n} phiếu), `none`, `bar` ({p}% thông qua, {q}% từ chối), `picked` (Đã chọn {label}), `unvoted`, `failed`.
