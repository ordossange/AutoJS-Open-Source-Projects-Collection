# Accordion

A stack of `<sakuga-collapsible>` rows in one card. Each row opens like a collapsible; with `type="single"` opening one springs the open one shut.

## Use it

```html
<script src="/sakuga/sakuga.js"></script>
<script src="/sakuga/plus/collapsible.js"></script>
<script src="/sakuga/plus/accordion.js"></script>
<sakuga-accordion type="single">
  <sakuga-collapsible label="What is it?" open>…</sakuga-collapsible>
  <sakuga-collapsible label="Who votes?">…</sakuga-collapsible>
</sakuga-accordion>
```

```js
el.addEventListener('toggle', (e) => console.log(e.target, e.detail.open));
el.value;   // indexes (or value attributes) of the open rows
```

| attribute | what it sets | default |
|---|---|---|
| `type` | `single` keeps one row open; `multiple` lets any number open | single |

- **Keyboard:** Up/Down move between row headers, Home/End jump to the ends; Enter/Space open.
- Give a row a `value` attribute to name it in `el.value`.
- **Icons:** uses `/sakuga/plus/icon.js` glyphs when it is loaded before the element connects; otherwise its own drawn fallbacks.

## Limits

- In single mode the open row can still be closed (no forced-open row).
