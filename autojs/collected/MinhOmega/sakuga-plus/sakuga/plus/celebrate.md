# Celebrate `<sakuga-celebrate>` / `SakugaCelebrate.fire`

For the big moments: post published, decision made. Focus lines rush in, a burst, confetti, smoke at the sides, two glints, and one word: ジャーン (publish, small) or バン (decision). Nothing on the page changes; it only decorates, and does nothing under reduced motion.

```js
SakugaCelebrate.fire(el, 'publish');                     // any element
SakugaCelebrate.fire(stamp, 'decision', { word: false }); // when something else already says a word (e.g. the stamp's ズドン)
```
```html
<sakuga-celebrate kind="publish"> …content… </sakuga-celebrate>   <!-- el.fire() / el.fire('decision') -->
```

Kinds: `publish`, `decision`, `small` (smaller burst and confetti). The element is `display: block`, renders its children, and fires `celebrate` { kind } when fired.
