# Rating breakdown `<sakuga-rating-breakdown>`

The average (big number, the rating stars part-filled, total) and five bars from 5★ to 1★ with counts, in the `<sakuga-rating>` look. Plain at rest; `set()` springs the bars to new lengths one after another and rolls the average.

```html
<sakuga-rating-breakdown counts="120,40,10,3,2"></sakuga-rating-breakdown>
```
```js
el.set([121, 40, 10, 3, 2]);
```

| attribute | what it sets | default |
|---|---|---|
| `counts` | five numbers, 5★ first | 0s |
| `label` | list name | Phân bố đánh giá |
| `unit` | word after the total | đánh giá |

Properties: `counts`, `average`. Method: `set(counts)`. Part: `breakdown`. Bars are scaled to the largest count. Each row has screen-reader text "5 sao: 120".

## Language

`strings='{"key": "…"}'` (JSON, read on first render) is merged over the Vietnamese defaults; an explicit `*-label` attribute still wins. Numbers, money and times use the nearest `[lang]` ancestor (else `<html lang>`, else `vi`). Keys: `label`, `unit` (đánh giá), `row` ({s} sao: {n}).
