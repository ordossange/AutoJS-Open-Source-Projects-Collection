# Type (type.css)

Typography in the Sakuga look: italic 800 display headings, an ink-and-lavender rule under h2, a panel blockquote, pink diamond bullets, boxed inline code. Plain CSS, no motion.

## Use it

```html
<link rel="stylesheet" href="/sakuga/plus/type.css">
<article class="sk-type">
  <h1>Buy or Bye</h1><p class="sk-lead">Ask the crowd.</p>…
</article>
```

- `.sk-type` styles `h1–h4, p, blockquote, ul, ol, code, a, mark` inside it.
- Single classes: `.sk-h1`–`.sk-h4`, `.sk-lead`, `.sk-large`, `.sk-small`, `.sk-muted`, `.sk-quote`, `.sk-list`, `.sk-code`.
- Colours from `--sk-*` with fallbacks, so it works without `sakuga.js`.
