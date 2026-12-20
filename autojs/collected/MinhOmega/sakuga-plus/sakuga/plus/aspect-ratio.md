# Aspect Ratio

Holds its content to a ratio; an image, video or iframe inside fills it. With `framed` it is a manga panel (ink border, round corners, lavender shadow). It does not move.

## Use it

```html
<script src="/sakuga/sakuga.js"></script>
<script src="/sakuga/plus/aspect-ratio.js"></script>
<sakuga-aspect-ratio ratio="16/9" framed><img src="item.jpg" alt=""></sakuga-aspect-ratio>
```

| attribute | what it sets | default |
|---|---|---|
| `ratio` | `16/9`, `4:3`, `1`… | 1 |
| `framed` | draw the panel frame | off |

- Uses CSS `aspect-ratio`. Part: `frame`.
