# Data Table

A table built from data: filter, sort, pages and row selection. A sort flips the arrow with カチッ, a page turn lands ペラッ, a filter that leaves nothing gets a quiet dotted シーン. Row checkboxes are `<sakuga-checkbox>`.

## Use it

```html
<script src="/sakuga/sakuga.js"></script>
<script src="/sakuga/plus/data-table.js"></script>
<sakuga-data-table selectable page-size="10" label="Polls"></sakuga-data-table>
```

```js
el.columns = [
  { key: 'item', label: 'Item' },
  { key: 'price', label: 'Price', align: 'right', format: (v) => v.toLocaleString('vi-VN') + '₫' },
  { key: 'verdict', label: 'Verdict', sortable: false },
];
el.rows = [{ item: 'Air fryer', price: 1890000, verdict: 'Buy' }];
el.addEventListener('select', (e) => e.detail.rows);
el.addEventListener('sort', (e) => e.detail);   // { key, direction }
el.selected;   // the selected row objects
```

| attribute | what it sets | default |
|---|---|---|
| `selectable` | adds a checkbox column and select-all | off |
| `page-size` | rows per page | 10 |
| `placeholder` | filter field placeholder | Filter… |
| `label` | the table caption (visually hidden) | Data |

- Needs `sakuga.js` (uses `sakuga-input` and `sakuga-checkbox`).
- Filter matches any column's formatted text. Sort uses raw values (numbers numerically).
- A column with `href: (value, row) => url` renders its cells as links (`javascript:` URLs are dropped).
- Wide tables scroll sideways inside the box; while more columns are off to the right, the box shows a lavender right edge. Right-aligned cells do not wrap.
- Selection is by row object and survives filtering, sorting and paging.
- **Icons:** uses `/sakuga/plus/icon.js` glyphs when it is loaded before the element connects; otherwise its own drawn fallbacks.

## Limits

- Select-all has no indeterminate state (sakuga-checkbox has none). Everything is client-side; fine for hundreds of rows, not tens of thousands.
