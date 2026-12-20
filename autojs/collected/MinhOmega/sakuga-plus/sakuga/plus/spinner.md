# Spinner

A drawn loading spinner: three smoke puffs roll round a dotted ring, swelling in turn, chased by a pink crescent. With `long` a wait that lasts that long gets ゴゴゴゴ once and the puffs churn harder.

## Use it

```html
<script src="/sakuga/sakuga.js"></script>
<script src="/sakuga/plus/spinner.js"></script>
<sakuga-spinner label="Counting votes" long="4"></sakuga-spinner>
```

| attribute | what it sets | default |
|---|---|---|
| `size` | px | 44 |
| `label` | what the status says | Loading |
| `long` | seconds before the long-wait beat (bare attribute = 4) | off |

- `role=status` with the label as text.
- The long-wait clock restarts when the element is re-attached.
- Reduced motion: turns at a third of the speed, no lettering.

## Limits

- It animates while on the page (it is a loading indicator); remove it when done.
