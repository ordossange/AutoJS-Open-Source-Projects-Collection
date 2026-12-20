# Copy `<sakuga-copy>`

Copy-to-clipboard button. Copied: squash, the clipboard icon swaps to a pink check on a spring, カチッ small, label "Đã chép" for 1.6 s. Failed: a wobble and "Không chép được". Falls back to select-and-copy where the Clipboard API is blocked.

```html
<sakuga-copy value="SALE50">Mã SALE50</sakuga-copy>
<sakuga-copy for="link-input" icon-only aria-label="Chép link"></sakuga-copy>
```

| attribute | what it sets | default |
|---|---|---|
| `value` | text to copy | – |
| `for` | id of an element (same root) whose value / text is copied, when no `value` | – |
| `icon-only` | square icon button, label kept for screen readers | off |
| `copied-label`, `failed-label` | | Đã chép, Không chép được |
| `disabled` | | off |

Slot: the label (default "Sao chép"). Method: `copy()`. Event: `copy` { value, ok }. Part: `button`.
