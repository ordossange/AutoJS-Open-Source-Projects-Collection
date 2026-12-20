# Empty

The nothing-here state: a drawn tumbleweed on a strip of ground, a title, a line and an action slot. The first time it is on screen the tumbleweed rolls in, bouncing lower each time with dust where it lands, rocks to a stop, and a dotted シーン hangs over it.

## Use it

```html
<script src="/sakuga/sakuga.js"></script>
<script src="/sakuga/plus/empty.js"></script>
<sakuga-empty heading="No polls yet" description="When friends ask you, their polls land here.">
  <sakuga-button variant="secondary">Ask the crowd</sakuga-button>
</sakuga-empty>
```

```js
el.roll();   // roll it in again
```

| attribute | what it sets | default |
|---|---|---|
| `heading` | title | Nothing here yet |
| `description` | line under it | none |

- **Slot:** default (actions). **Parts:** `empty`, `title`, `description`.
- Reduced motion: it never rolls.
