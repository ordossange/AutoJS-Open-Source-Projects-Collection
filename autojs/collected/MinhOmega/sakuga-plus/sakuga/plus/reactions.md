# Reactions `<sakuga-reactions>`

Emoji reaction bar with counts, one reaction per person. ☺+ opens a picker (click, mouse hover, or long-press a chip on touch). Picking pops the chip, hearts (😍 😭) or sparkles float off, チュッ lands. Picking yours again takes it back.

```html
<sakuga-reactions counts="12,3,7,0,21" value="🔥"></sakuga-reactions>
```
```js
el.addEventListener('react', (e) => save(e.detail.value));   // { value: '😍' | '', prev }
el.set({ counts: { '😍': 13 }, value: '😍' });                // or counts: [13, 3, 7, 0, 21]
```

| attribute | what it sets | default |
|---|---|---|
| `mode` | `icon`: Sakuga icons instead of emoji (needs `/sakuga/plus/icon.js`); the keys are then icon names | emoji |
| `emojis` | comma list (icon names in icon mode) | 😍,🤔,💸,😭,🔥 · icon: heart,fire,money,sad,sparkle |
| `labels` | names for screen readers, same order | Mê,Phân vân,Đắt quá,Khóc,Cháy · icon: Thích,Cháy,Đắt quá,Buồn,Đỉnh |
| `counts` | comma list, same order | 0s |
| `value` | your reaction | none |
| `label`, `add-label` | group name, picker button name | Cảm xúc, Thả cảm xúc |
| `disabled`, `pending` | | off |

Properties: `value`, `counts` ({emoji: n}), `pending`. Methods: `set({counts, value})`, `revert()`, `open()`, `close()`. Event: `react`. Parts: `bar`, `add`, `chip`, `picker`.

**Optimistic updates.** A click changes the state at once and fires the event. Set `el.pending = true` while your request runs (input is ignored, `aria-busy` is set), then call `el.set({...})` with the server values (clears pending) or `el.revert()` to put back what was there before the click (clears pending, a small wobble).

Keyboard: Enter/Space on ☺+ opens the picker on your reaction, ←/→/Home/End move, Enter picks, Escape closes and returns focus. Chips with 0 that aren't yours are hidden.

## Language

`strings='{"key": "…"}'` (JSON, read on first render) is merged over the Vietnamese defaults; an explicit `*-label` attribute still wins. Numbers, money and times use the nearest `[lang]` ancestor (else `<html lang>`, else `vi`). Keys: `group`, `add`, `labels`, `iconLabels` (comma lists).
