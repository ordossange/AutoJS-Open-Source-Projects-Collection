# Tags

A tag input. Enter or comma adds the tag as a chip that pops out with ポン; Backspace in the empty box removes the last chip, which shrinks away; each chip has a × button. Pasting `a, b, c` adds three. Duplicates (case-insensitive) shake the existing chip instead.

```html
<script src="/sakuga/sakuga.js"></script>
<script src="/sakuga/plus/fx-extra.js"></script>   <!-- optional: the newer words; falls back to the core six -->
<script src="/sakuga/plus/tags.js"></script>
<sakuga-tags name="tags" label="Tags" value="vintage,denim" max="8"></sakuga-tags>
```

| attribute | what it does |
|---|---|
| `name` | one form entry per tag |
| `value` | comma list to start with |
| `max` | most tags |
| `add-on-blur` | commit leftover text when leaving |
| `label, placeholder` |  |
| `strings` | JSON words, see below |
| `required, disabled` |  |

`value`: array of strings (set an array or a comma list). Events: `change`. CSS: `--sk-tags-width` (320px), `::part(chip)`.

Form-associated controls behave like native ones: `<label for>` works, a disabled `<fieldset>` disables them, `form.reset()` restores the starting value, and with effects off (reduced motion) every state change still happens.

## Words (`strings`)

A JSON object in the `strings` attribute (or an object on the `strings` property) overrides any of these; `{x}` are filled in, missing keys keep the English default, and changing it relabels at once. `label`/`placeholder` attributes still win.

| key | default |
|---|---|
| `label` | Add a tag |
| `placeholder` | Add a tag… |
| `remove` | Remove {tag} |
| `added` | Added {tag} (announced) |
| `removed` | Removed {tag} (announced) |
| `required` | Add at least one tag. |

```html
<sakuga-tags strings='{"placeholder":"Thêm thẻ…","remove":"Xoá {tag}"}'></sakuga-tags>
```
