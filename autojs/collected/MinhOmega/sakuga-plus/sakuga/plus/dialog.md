# Dialog

A modal dialog. The panel springs up out of a flat squash while focus lines (集中線) shoot in at it, バン lands on its corner with wedges and two puffs roll off its feet. Dismissed (✕, Escape, backdrop) it shrinks away turning, with a puff and a hollow ヒュー.

## Use it

```html
<script src="/sakuga/sakuga.js"></script><script src="/sakuga/plus/fx-extra.js"></script>
<script src="/sakuga/plus/_pos.js"></script><script src="/sakuga/plus/dialog.js"></script>
<sakuga-dialog heading="Edit profile" description="Make changes here.">
  <sakuga-button slot="trigger" variant="secondary">Edit profile</sakuga-button>
  <sakuga-input label="Name"></sakuga-input>
  <sakuga-button slot="footer" variant="secondary" data-close="save">Save</sakuga-button>
</sakuga-dialog>
```

```js
el.show(); el.close('value'); el.open; el.returnValue;
el.addEventListener('close', (e) => e.detail.value);   // "save", "cancel" (Escape), "dismiss" (backdrop), "" (✕)
```

| attribute | what it sets | default |
|---|---|---|
| `heading` | the title (or `slot="title"`) | none |
| `description` | the line under it (or `slot="description"`); hidden when empty | none |
| `open` | open at the start / reflects state | off |
| `no-dismiss` | a backdrop click does not close it | off |

| slot | |
|---|---|
| `trigger` | clicking anything in it opens the dialog |
| (default) | the body |
| `footer` | buttons, right-aligned |

- **Events:** `open`, `close` (`detail.value`). Anything inside with `data-close="x"` closes it with value `x`.
- **Underneath it is a real `<dialog>` with `showModal()`:** page inert, Escape, `role="dialog"` named by the heading and described by the description. Tab wraps round inside. Focus starts on `[autofocus]` or the first control and goes back to whatever opened it.
- **It sits in the top layer,** so `z-index` and `overflow: hidden` ancestors don't matter; `_pos.js` lifts the effects canvas above it.
- **CSS:** `--sk-dialog-width` (440px); parts `backdrop`, `panel`, `title`, `description`, `body`, `footer`, `close`.

## Limits

- ヒュー only plays on a dismissal; a button that closes it has its own beat.
