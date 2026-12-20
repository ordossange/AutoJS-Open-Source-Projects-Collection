# Table

Dresses an ordinary `<table>` put inside it, and makes headers sort. A sort flips the header arrow on a spring, slides each row to its new place on its own spring, and lands カチッ with wedges.

## Use it

```html
<script src="/sakuga/sakuga.js"></script>
<script src="/sakuga/plus/table.js"></script>
<sakuga-table sortable>
  <table>
    <caption>Polls</caption>
    <thead><tr><th>Item</th><th>Votes</th><th data-nosort>Verdict</th></tr></thead>
    <tbody><tr><td>Air fryer</td><td data-value="42">42</td><td>Buy</td></tr></tbody>
  </table>
</sakuga-table>
```

```js
el.addEventListener('sort', (e) => e.detail);   // { column, direction }
el.sort(1, -1);   // sort column 1 descending
```

| attribute | what it sets | default |
|---|---|---|
| `sortable` | every header sorts (except `th[data-nosort]`) | only `th[data-sort]` |

- The table stays in your light DOM; the look comes from one small page stylesheet scoped to `sakuga-table`.
- Headers get a real `<button>` and `aria-sort`.
- Sorting compares numbers when both cells look numeric, else text (natural order). Put `data-value` on a cell to sort by something else.
- **Icons:** uses `/sakuga/plus/icon.js` glyphs when it is loaded before the element connects; otherwise its own drawn fallbacks.

## Limits

- Numbers with `.` as thousands separator (1.890.000) need `data-value`.
