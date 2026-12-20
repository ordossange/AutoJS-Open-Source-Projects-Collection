# Behaviors and components

HTML Kit uses progressive enhancement. The JavaScript files in `references/` are example implementations that agents and producers may copy, adapt, or import.

## Copy

```html
<button class="kit-button" data-kit-copy="#query-output" type="button">Copy</button>
<pre id="query-output"><code>select * from measurements;</code></pre>
```

The copied value is chosen from an input or textarea `value`, then `data-kit-copy-value`, then `textContent`.

Optional attributes:

- `data-kit-copy-label`
- `data-kit-copy-success-label`
- `data-kit-copy-error-label`

The behavior emits `kit-copy` or `kit-copy-error` and exposes temporary `data-kit-copy-state`.

Reference: `references/copy.js`.

## Sortable table

```html
<table class="kit-table" data-kit-sortable>
  <thead>
    <tr>
      <th data-sort="string">Candidate</th>
      <th data-sort="number">Runtime</th>
    </tr>
  </thead>
  <tbody>...</tbody>
</table>
```

Supported types are `string`, `number`, `date`, `auto`, and `none`. Use `data-sort-value` when display text differs from the sortable value, `data-kit-no-sort` for pinned rows, and `data-sort-default="descending"` for an initial order.

The active header receives `aria-sort`. The behavior emits `kit-sort`.

Reference: `references/sortable-table.js`.

## Theme toggle

```html
<button
  class="kit-button"
  data-kit-theme-toggle
  data-kit-theme-storage="my-tool-theme"
  type="button"
>
  Use dark theme
</button>
```

The default target is `document.documentElement`. Use `data-kit-theme-target` for another selector. Storage is opt-in.

Optional attributes:

- `data-kit-theme-target`
- `data-kit-theme-storage`
- `data-kit-theme-label-dark`
- `data-kit-theme-label-light`
- `data-kit-theme-label`

The behavior maintains `aria-pressed` and emits `kit-theme-change`.

Reference: `references/theme-toggle.js`.

## Tabs

Use a light-DOM custom element only when multiple views occupy the same conceptual space:

```html
<phk-tabs>
  <div class="kit-tabs" role="tablist">
    <button role="tab" aria-controls="first" aria-selected="true" type="button">First</button>
    <button role="tab" aria-controls="second" type="button">Second</button>
  </div>
  <section id="first">...</section>
  <section id="second">...</section>
</phk-tabs>
```

The reference implementation establishes tab/panel relationships, manages selection and `tabindex`, hides inactive panels, supports ArrowLeft, ArrowRight, Home, and End, and emits `kit-tab-change`.

Reference: `references/tabs.js`.

## Trying the references

Load all standard behaviors:

```html
<script type="module" src="./references/auto.js"></script>
```

Or select one:

```html
<script type="module">
  import { enhanceCopy } from "./references/copy.js";
  enhanceCopy(document);
</script>
```

`references/kit.js` collects the standard exports without automatically scanning the document. `references/auto.js` registers tabs and enhances the documented data attributes for examples and small pages.

These files are intentionally ordinary browser modules. They are not generated artifacts or a stable package surface.
