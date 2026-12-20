# Breadcrumb

The path to the current page, built from the links inside it; the last item is the current page. With `max` the middle folds into a … button; opening it springs the hidden crumbs in one after another with a puff.

## Use it

```html
<script src="/sakuga/sakuga.js"></script>
<script src="/sakuga/plus/breadcrumb.js"></script>
<sakuga-breadcrumb max="3">
  <a href="/">Home</a><a href="/polls">Polls</a><a href="/polls/kitchen">Kitchen</a><span>Air fryer</span>
</sakuga-breadcrumb>
```

| attribute | what it sets | default |
|---|---|---|
| `max` | fold when there are more items than this (2 or more) | no folding |
| `label` | the nav's accessible name | Breadcrumb |

- Renders `<nav><ol>` with `aria-current=page` on the last item.
- Children are read once (like `<sakuga-tabs>` reads its options).
- **Icons:** uses `/sakuga/plus/icon.js` glyphs when it is loaded before the element connects; otherwise its own drawn fallbacks.

## Limits

- Rebuild it (replace the element) when the path changes.
