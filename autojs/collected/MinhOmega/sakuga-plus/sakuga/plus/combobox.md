# Combobox

A text box that filters a list as you type (accent-insensitive: "da nang" finds "Đà Nẵng"). Arrows move, Enter picks, Escape closes; the pick lands with a squash and ポチッ. With `creatable`, a "Create …" row adds what was typed (ニュッ) and fires `create`.

```html
<script src="/sakuga/sakuga.js"></script>
<script src="/sakuga/plus/fx-extra.js"></script>   <!-- optional: the newer words; falls back to the core six -->
<script src="/sakuga/plus/combobox.js"></script>
<sakuga-combobox name="brand" label="Brand" creatable><option value="apple">Apple</option></sakuga-combobox>
```

| attribute | what it does |
|---|---|
| `name` | sent with its form |
| `label, placeholder` | name / hint |
| `value` | initial value |
| `creatable` | offer to create what was typed |
| `strings` | JSON words, see below |
| `required, disabled` | form validation / off |

`options`: an array of strings or `{ value, label }`, or `async (query) => array` (called 220ms after typing stops; stale answers dropped). `value`, `selectedLabel`. Events: `change`, `input`, `create { value }`. Emptying the box and leaving clears the value; other text goes back to the chosen label. CSS: `--sk-combobox-width` (260px).

Form-associated controls behave like native ones: `<label for>` works, a disabled `<fieldset>` disables them, `form.reset()` restores the starting value, and with effects off (reduced motion) every state change still happens.

## Words (`strings`)

A JSON object in the `strings` attribute (or an object on the `strings` property) overrides any of these; `{x}` are filled in, missing keys keep the English default, and changing it relabels at once. `label` and `placeholder` attributes still win over the strings.

| key | default |
|---|---|
| `label` | Search (accessible name when there is no label) |
| `placeholder` | Search… |
| `loading` | Loading… |
| `empty` | Nothing found (also announced) |
| `create` | Create “{q}” ({q} is shown bold) |
| `results` | {n} results (announced after each search) |
| `required` | Please pick one. |

```html
<sakuga-combobox creatable strings='{"placeholder":"Tìm thành phố","create":"Tạo “{q}”","loading":"Đang tìm…","empty":"Không thấy","results":"{n} kết quả"}'></sakuga-combobox>
```
