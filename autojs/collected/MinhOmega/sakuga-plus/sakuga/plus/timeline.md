# Timeline

A vertical list of events on an ink line with drawn nodes: done nodes are filled with a check, the current one is pink, the rest are hollow on a dashed line. The first time it is on screen the line draws down and nodes pop on in turn; the current one lands with wedges and a glint.

## Use it

```html
<script src="/sakuga/sakuga.js"></script>
<script src="/sakuga/plus/timeline.js"></script>
<sakuga-timeline>
  <div time="09:12" heading="Poll posted" state="done">Minh Anh asked…</div>
  <div time="Now" heading="Voting" state="current">42 votes so far.</div>
  <div time="21:12" heading="Poll closes">…</div>
</sakuga-timeline>
```

| attribute | what it sets | default |
|---|---|---|
| `time (child)` | small line above the heading | none |
| `heading (child)` | the event title | none |
| `state (child)` | `done`, `current` or none | none |

- Each child's content is slotted (stays yours). Renders `<ol>`; current has `aria-current=step`.
- Children are read once.
- Reduced motion: no pop-in.
- **Icons:** uses `/sakuga/plus/icon.js` glyphs when it is loaded before the element connects; otherwise its own drawn fallbacks.
