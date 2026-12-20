# Input group

One box around a field with addons before and after (`slot="prefix"`, `slot="suffix"`): a unit, a protocol, a button. The field inside loses its own border; a `<sakuga-input>` inside still throws its dust. The box gives a little when the field takes focus. It holds no value itself.

```html
<script src="/sakuga/sakuga.js"></script>
<script src="/sakuga/plus/fx-extra.js"></script>   <!-- optional: the newer words; falls back to the core six -->
<script src="/sakuga/plus/input-group.js"></script>
<sakuga-input-group><span slot="prefix">https://</span><input name="site" aria-label="Shop" placeholder="myshop"><span slot="suffix">.vn</span></sakuga-input-group>
```

| attribute | what it does |
|---|---|
| `slot=prefix` / `suffix` | addons |
| (default slot) | a native `<input>` or a sakuga control |

CSS: `--sk-group-width` (320px), `::part(group)`.

Not form-associated itself; the control inside is.
