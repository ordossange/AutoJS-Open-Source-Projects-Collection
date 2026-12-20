# Upload

A dropzone with a thumbnail grid. Dragging files over makes the zone breathe while focus lines close in; the drop lands with ズドン and dust along its floor (picked via the browse button: just wedges). Rejected files get a reason line and, if nothing was accepted, ガーン. Images preview client-side. Thumbnails reorder by dragging (pointer, so touch works) or Shift+arrows on a focused one; × or Delete removes. With an `uploader`, each thumbnail gets a thin bar and the batch rides one `<sakuga-progress>` under the grid (per-file sakuga-progress bars were tried: three storm clouds and three ゴゴゴ at once).

```html
<script src="/sakuga/sakuga.js"></script>
<script src="/sakuga/plus/fx-extra.js"></script>   <!-- optional: the newer words; falls back to the core six -->
<script src="/sakuga/plus/upload.js"></script>
<sakuga-upload name="photos" accept="image/*" max="6" max-size="5MB" label="Photos"></sakuga-upload>
```

| attribute | what it does |
|---|---|
| `name` | one form entry per file: the File, or the uploader's result |
| `accept` | like `<input type=file>` |
| `max` | most files |
| `max-size` | per file: bytes or `500KB`/`5MB` |
| `label` | accessible name |
| `required` | at least one file; also invalid while uploads run |
| `locale` | formats file sizes via Intl (12 kB, 2,5 MB); else the nearest `lang` |
| `strings` | JSON object overriding any of the words below (also a `strings` property) |
| `disabled` |  |

`uploader = async (file, onProgress) => result` (call `onProgress(0..1)`; a thrown error marks the item failed). `files` (File[] in order), `items` (`{ file, url, status, result }`), `add(files)`, `remove(i)`, `move(a, b)`, `clear()`. Events: `change`, `upload { file, result }`, `reject { file, reason: 'type'|'size'|'count' }`. CSS: `--sk-upload-width` (420px max).

Form-associated controls behave like native ones: `<label for>` works, a disabled `<fieldset>` disables them, `form.reset()` restores the starting value, and with effects off (reduced motion) every state change still happens.

## Words (`strings`)

Every visible and spoken word has a key; `{x}` are filled in. Unknown keys are ignored, missing ones keep the English default.

| key | default |
|---|---|
| `label` | Add files (used when there is no `label` attribute) |
| `zone` | {label}. Drop files here or press to browse (the zone's accessible name) |
| `drop`, `or`, `browse` | Drop files here / or / browse |
| `images`, `maxFiles`, `maxSize` | images / up to {n} files / {size} each (the hint line) |
| `type`, `size`, `count` | not an accepted type / over {size} / only {n} allowed (reject reasons) |
| `list`, `item`, `remove` | Files / {name}, {size}. Shift and arrows to move, Delete to remove / Remove {name} |
| `uploading`, `failed`, `failedSay` | Uploading (batch bar) / failed (badge) / {name} failed to upload |
| `added`, `removed`, `moved` | {n} file(s) added / {name} removed / {name} moved to {i} of {n} (announced) |
| `required`, `busy` | Add at least one file. / Wait for the uploads to finish. (validation) |

```html
<sakuga-upload label="Ảnh" strings='{"drop":"Thả ảnh vào đây","or":"hoặc","browse":"chọn tệp","remove":"Xoá {name}"}'></sakuga-upload>
```
