# Price

A money field for any ISO 4217 currency. Separators, decimal places and the symbol (and which side it sits) come from `Intl.NumberFormat` for the locale and currency, so `1.250.000 ₫` in vi, `$1,250.50` for SGD in en-SG, `¥88.5` for CNY in zh-CN. Thousand separators go in as you type and the caret stays after the same digit. Each key throws dust; growing past another thousand glints on the new separator. The currency button cycles with サッ. Amounts are not converted, only re-formatted (switching to a currency with no decimals, like VND, rounds).

```html
<script src="/sakuga/sakuga.js"></script>
<script src="/sakuga/plus/fx-extra.js"></script>   <!-- optional: the newer words; falls back to the core six -->
<script src="/sakuga/plus/price.js"></script>
<sakuga-price name="price" currency="SGD" currencies="SGD VND USD CNY" locale="en-SG" value="1250" label="Asking price"></sakuga-price>
```

| attribute | what it does |
|---|---|
| `name` | form gets `name=<amount>` and `name_currency=<code>` |
| `value` | plain amount, always with `.` for decimals (`1250000`, `12.5`) |
| `locale` | BCP 47 locale for the formatting; else the nearest `lang`, else vi-VN |
| `currency` | starting code (first of `currencies`) |
| `currencies` | ISO codes to cycle (VND USD); codes Intl does not know are left out; one code hides the button |
| `label-currency` | the currency button's accessible name, `{code}` filled in; same as the `currency` string |
| `strings` | JSON words, see below |
| `label, placeholder` |  |
| `required, disabled` |  |

`value` (plain string), `valueAsNumber`, `currency`. Events: `input`, `change`. The formatters are on the class for tests: `customElements.get('sakuga-price').fmt(raw, code, locale)` / `.unfmt(text, code, locale)` / `.spec(code, locale)` (`{ sep, dot, places, sym, after }` or null). CSS: `--sk-price-width` (260px).

Form-associated controls behave like native ones: `<label for>` works, a disabled `<fieldset>` disables them, `form.reset()` restores the starting value, and with effects off (reduced motion) every state change still happens.

## Words (`strings`)

A JSON object in the `strings` attribute (or an object on the `strings` property) overrides any of these; `{x}` are filled in, missing keys keep the English default, and changing it relabels at once. `label`/`placeholder` attributes still win.

| key | default |
|---|---|
| `label` | Price |
| `currency` | Currency {code}, press to change |
| `required` | Please enter an amount. |

```html
<sakuga-price locale="zh-CN" currency="CNY" strings='{"currency":"货币 {code}，点击切换","required":"请输入金额。"}'></sakuga-price>
```
