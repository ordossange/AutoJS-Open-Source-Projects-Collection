# Progress Ring

Circular progress with the percentage in the middle. The pink arc springs to each value; reaching the end bursts behind the ring, pops it, throws crystals and lands ドン!, then fires `sakuga:done` once.

## Use it

```html
<script src="/sakuga/sakuga.js"></script>
<script src="/sakuga/plus/progress-ring.js"></script>
<sakuga-progress-ring value="40" label="Votes needed"></sakuga-progress-ring>
```

```js
el.value = 75;
el.addEventListener('sakuga:done', () => …);
```

| attribute | what it sets | default |
|---|---|---|
| `value` | 0..max | 0 |
| `max` | the end | 100 |
| `size` | px | 112 |
| `label` | accessible name | Progress |

- `role=progressbar` with `aria-valuenow` in percent.
- Dropping below max re-arms the finish.
- **Part:** `ring`. Arc colour: `--sk-fill`.
