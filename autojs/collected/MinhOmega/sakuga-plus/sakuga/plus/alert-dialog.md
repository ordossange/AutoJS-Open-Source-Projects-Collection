# Alert Dialog

A dialog that has to be answered. Opens like the dialog (squash, focus lines, バン). `variant="destructive"` opens with a jolt instead: the panel is knocked sideways and rattles, bolts crackle off both sides, shock lines jump over it and ガーン drops on its corner. Confirm squashes the button, throws wedges and lands ポチッ as the panel shrinks.

## Use it

Needs `_pos.js`, `dialog.js`, then `alert-dialog.js`.

```html
<sakuga-alert-dialog heading="Delete this post?" description="This can't be undone." confirm="Delete" variant="destructive">
  <sakuga-button slot="trigger" variant="secondary">Delete</sakuga-button>
</sakuga-alert-dialog>
```

```js
el.addEventListener('confirm', doIt); el.addEventListener('cancel', …);   // then close with detail.value
```

| attribute | what it sets | default |
|---|---|---|
| `heading`, `description` | as the dialog | none |
| `confirm` / `cancel` | button labels | Continue / Cancel |
| `variant` | `destructive`: pink confirm button and the jolt | none |

- `role="alertdialog"`. No backdrop dismiss; Escape cancels. **Focus starts on Cancel.**
- Everything else (slots, `open`, `show()`, parts) is the dialog's; extra parts `cancel`, `confirm`.
