# Share `<sakuga-share>`

Opens the native share sheet (`navigator.share`) where there is one; otherwise copies the link, and then: the button pops, glints open, キラッ lands, the label reads "Đã chép link!" for 1.8 s. A cancelled native share does nothing.

```html
<sakuga-share url="https://buyorbye.vn/p/abc" title="Mua tai nghe 2 triệu?">Chia sẻ</sakuga-share>
```

| attribute | what it sets | default |
|---|---|---|
| `url` | link to share | `location.href` |
| `title`, `text` | passed to the share sheet | none |
| `copy-only` | never use the share sheet | off |
| `copied-label`, `failed-label` | | Đã chép link!, Không chép được |
| `disabled` | | off |

Slot: the label (default "Chia sẻ"). Event: `share` { method: 'native' \| 'copy' \| 'failed', url }. Part: `button`. The result is also said in a polite live region.
