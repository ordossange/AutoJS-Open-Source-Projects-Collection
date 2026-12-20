# Pagination

Page numbers with Previous and Next, folding long runs into …. The current page is raised like a picked tab. Turning a page pops the new one up a size too big with ペラッ, a puff on the side it came from and wedges.

## Use it

```html
<script src="/sakuga/sakuga.js"></script>
<script src="/sakuga/plus/pagination.js"></script>
<sakuga-pagination total="12" page="1"></sakuga-pagination>
```

```js
el.addEventListener('change', (e) => load(e.detail.page));
el.page = 3;   // from code: no effects
```

| attribute | what it sets | default |
|---|---|---|
| `total` | number of pages | 1 |
| `page` | current page | 1 |
| `siblings` | pages shown either side of the current one | 1 |
| `label` | the nav's accessible name | Pagination |

- Buttons have `aria-label="Page n"`; the current one has `aria-current=page`. Focus stays on the button you used.
- In a container narrower than 460px, Prev/Next show only arrows (labels stay for screen readers).
- **Icons:** uses `/sakuga/plus/icon.js` glyphs when it is loaded before the element connects; otherwise its own drawn fallbacks.
