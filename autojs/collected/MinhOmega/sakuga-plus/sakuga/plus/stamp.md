# Stamp `<sakuga-stamp>`

The verdict stamp: MUA! (violet) or BYE! (pink), double outline, hard shadow, a slight tilt, and an optional regret badge (😍 Đáng tiền / 😐 Tạm / 😭 Hối hận). `slam()`: it drops in oversized, lands with a squash and ズドン, ink spatters from its edges and shrinks away, smoke rolls off the corners, the badge pops in after.

```html
<sakuga-stamp verdict="buy" regret="happy"></sakuga-stamp>      <!-- at rest: just there -->
```
```js
stamp.setAttribute('verdict', 'bye');   // a change after first render slams by itself
stamp.slam();                            // or replay it
stamp.setAttribute('regret', 'regret'); // later: the badge pops in with ニュッ
```

| attribute | what it sets | default |
|---|---|---|
| `verdict` | buy / bye | buy |
| `text` | custom stamp text | MUA! / BYE! |
| `regret` | happy / meh / regret | none |
| `regret-label` | custom badge text | per regret |
| `sfx` | the landing word (a `SakugaFX.WORDS` name, e.g. `jaan`) | `zudon` |
| `play` | slam once when first connected | off |

CSS: `--sk-stamp-size` (font size, 44px). Parts: `wrap`, `stamp`, `regret`. Method: `slam()`.

The stamp's text is real text. Under reduced motion it doesn't move; the state still changes. The slam scales the stamp up to 2.3×, so give it room or don't put it inside `overflow: hidden`.

## Language

`strings='{"key": "…"}'` (JSON, read on first render) is merged over the Vietnamese defaults; an explicit `*-label` attribute still wins. Numbers, money and times use the nearest `[lang]` ancestor (else `<html lang>`, else `vi`). Keys: `buy` (MUA!), `bye` (BYE!), `happy` (Đáng tiền), `meh` (Tạm), `regret` (Hối hận).
