# Skeleton

A placeholder while content loads. No shimmer: a calm two-tone block (light tone over the lavender shadow tone, like every drawn shape in the set) whose shadow edge slowly breathes. Reduced motion holds it still.

## Use it

```html
<script src="/sakuga/sakuga.js"></script>
<script src="/sakuga/plus/skeleton.js"></script>
<sakuga-skeleton shape="circle" height="48"></sakuga-skeleton>
<sakuga-skeleton shape="text" lines="3"></sakuga-skeleton>
<sakuga-skeleton height="120"></sakuga-skeleton>
```

| attribute | what it sets | default |
|---|---|---|
| `shape` | `block`, `circle` or `text` | block |
| `lines` | how many bars | 1 |
| `width / height` | px number or any CSS length (or `--w`/`--h`) | 100% / 16px |

- It sets `aria-hidden=true` on itself; put `aria-busy=true` on the region that is loading.

## Limits

- Attributes are read once.
