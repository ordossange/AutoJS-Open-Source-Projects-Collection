# Ticker

A number that rolls each digit to its new value on its own spring, spinning past the digits between and stretching with its speed. A big jump also throws speed lines and pops the number.

## Use it

```html
<script src="/sakuga/sakuga.js"></script>
<script src="/sakuga/plus/ticker.js"></script>
<sakuga-ticker value="1234" suffix=" votes"></sakuga-ticker>
```

```js
el.value = 1500;
```

| attribute | what it sets | default |
|---|---|---|
| `value` | the number | 0 |
| `locale` | for grouping | page lang |
| `decimals` | fixed decimals | 0 |
| `prefix / suffix` | text around it | none |
| `live` | announce changes (`aria-live=polite`) | off |

- The digits are `aria-hidden`; a visually hidden span holds the formatted value.
- A big jump is ≥ 100 and ≥ 25% of the old value. Font size: set `font-size` on the element.
