# Toaster

Stacked notifications, like Sonner. Each toast streaks in from the side as a smear and lands in dust. success lands with キラッ and glints off its icon; error with ガーン, shock lines and a small shake; info and plain ones with ズザッ in dotted letters. A promise toast spins until it settles, then turns into success or error with that beat. Three stay stacked (older ones peek out behind); hovering or focusing the stack fans them out on springs and pauses their timers. Swipe one sideways to throw it off. Leaving toasts shrink away.

## Use it

Needs `_pos.js` then `toaster.js`; icons come from `/sakuga/plus/icon.js` when loaded (plain ✓ ! i badges otherwise).

```html
<sakuga-toaster position="bottom-right"></sakuga-toaster>   <!-- optional: one is made in <body> if missing -->
```

```js
const id = SakugaToaster.show({ title: 'Haul posted!', description: 'Friends can vote now.', type: 'success',
  action: { label: 'Undo', onClick: (e) => … }, duration: 4 });
SakugaToaster.success('Saved'); SakugaToaster.error('Upload failed'); SakugaToaster.info('Heads up');
SakugaToaster.promise(fetch('/x'), { loading: 'Saving…', success: (r) => 'Saved', error: 'Failed' });
SakugaToaster.update(id, { title: '…' }); SakugaToaster.dismiss(id);
// the same methods are on the element: el.show(), el.update(), el.dismiss(), el.promise()
```

| attribute | what it sets | default |
|---|---|---|
| `position` | `bottom-right`, `bottom-left`, `bottom-center`, `top-right`, `top-left`, `top-center` | bottom-right |
| `duration` | default seconds on screen | 4 |
| `label` | the region's name | Notifications |

| `type` | icon | beat |
|---|---|---|
| `success` | approve | キラッ + glints |
| `error` | error (pink) | ガーン + shake + shock lines |
| `info` | info | ズザッ |
| `default` | none | ズザッ |
| `loading` | spinner (via `promise`) | none; never times out |

- The list is an `aria-live="polite"` region in the top layer, so toasts show over open dialogs. Each has a real Dismiss button.
- **CSS:** `--sk-toast-width` (356px); full width minus 16px gutters on phones.

## Limits

- While a modal dialog is open, toasts are visible but not clickable (the page outside the dialog is inert).
