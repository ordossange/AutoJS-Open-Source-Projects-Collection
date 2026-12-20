# Input OTP

N boxes over one real `<input autocomplete="one-time-code">`, so typing, Backspace, paste and SMS autofill work as usual. Each character pops into its box; a paste fills them in a staggered run. When full, a burst goes off behind the row with ジャーン.

```html
<script src="/sakuga/sakuga.js"></script>
<script src="/sakuga/plus/fx-extra.js"></script>   <!-- optional: the newer words; falls back to the core six -->
<script src="/sakuga/plus/otp.js"></script>
<sakuga-otp name="code" length="6" group="3" label="Verification code"></sakuga-otp>
```

| attribute | what it does |
|---|---|
| `name` | sent with its form |
| `length` | boxes, 1 to 12 (6) |
| `group` | a dash every n boxes |
| `type` | `alphanumeric` allows A–Z (upper-cased); default digits |
| `label` | accessible name |
| `strings` | JSON words, see below |
| `required` | must be complete |

`value`. Events: `input`, `change` and `complete { value }` when every box is full. Typing always goes on the end.

Form-associated controls behave like native ones: `<label for>` works, a disabled `<fieldset>` disables them, `form.reset()` restores the starting value, and with effects off (reduced motion) every state change still happens.

## Words (`strings`)

A JSON object in the `strings` attribute (or an object on the `strings` property) overrides any of these; `{x}` are filled in, missing keys keep the English default, and changing it relabels at once. `label`/`placeholder` attributes still win.

| key | default |
|---|---|
| `label` | {n}-digit code |
| `required` | Enter all {n} characters. |

```html
<sakuga-otp strings='{"label":"Mã {n} số","required":"Nhập đủ {n} số."}'></sakuga-otp>
```
