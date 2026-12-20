# Price tag `<sakuga-price-tag>`

A manga price tag hanging by a string through its hole. When the price changes it's knocked and swings on a loose spring and the number pops; for a deal (`old` above `price`) the old price is struck through in pink, a −X% badge lands and a glint opens. At rest it hangs at a slight tilt.

```html
<sakuga-price-tag price="1990000"></sakuga-price-tag>
<sakuga-price-tag price="1590000" old="1990000"></sakuga-price-tag>
```

| attribute | what it sets | default |
|---|---|---|
| `price` | current price | – (shows —) |
| `old` | previous price; shown struck when higher than price | – |
| `currency` | VND → 1.990.000₫; other ISO codes via Intl | VND |
| `old-label` | screen-reader word before the old price | Giá cũ |

Property: `price`. Part: `tag`. Attribute changes animate; the first render doesn't.

## Language

`strings='{"key": "…"}'` (JSON, read on first render) is merged over the Vietnamese defaults; an explicit `*-label` attribute still wins. Numbers, money and times use the nearest `[lang]` ancestor (else `<html lang>`, else `vi`). Keys: `old` (Giá cũ).
