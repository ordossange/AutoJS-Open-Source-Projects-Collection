# Kbd

A keycap for a shortcut. Give it `key` and it goes down while that key is held anywhere on the page, springing back up on release.

## Use it

```html
<script src="/sakuga/sakuga.js"></script>
<script src="/sakuga/plus/kbd.js"></script>
Search <sakuga-kbd key="Meta">⌘</sakuga-kbd> <sakuga-kbd key="k">K</sakuga-kbd>
```

| attribute | what it sets | default |
|---|---|---|
| `key` | a `KeyboardEvent.key` to react to (case-insensitive) | none |

- A real `<kbd>` (part `key`).

## Limits

- Without `key` it is static.
