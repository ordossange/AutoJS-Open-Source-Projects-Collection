# Comment box `<sakuga-comment-box>`

The composer under a post. A kind picker (💬 Lời khuyên · 🧾 Đã dùng · 🏷️ Chỗ mua rẻ · 🔁 Món thay thế), an auto-growing textarea that kicks up a little dust per key, and for deal / alternative a link + price row that slides open. Send (button, Ctrl/⌘+Enter, or Enter in the link/price fields): squash, burst, バン.

```html
<sakuga-comment-box></sakuga-comment-box>
```
```js
box.addEventListener('submit', async (e) => {          // { kind, body, url|null, price|null }  (it set pending itself)
  try { const r = await api(`/api/posts/${id}/comments`, { method: 'POST', body: e.detail }); addComment(r.comment); box.reset(); }
  catch { box.pending = false; }                         // the text stays so they can retry
});
```

| attribute | what it sets | default |
|---|---|---|
| `kinds` | `id:label` comma list; advice/owned/deal/alt get the chat/receipt/deal/swap icon (emoji fallback without icon.js) | advice:Lời khuyên,owned:Đã dùng,deal:Chỗ mua rẻ,alt:Món thay thế |
| `extra-kinds` | kinds that show link + price | deal,alt |
| `kind` | starting kind | first |
| `placeholder` | one placeholder for every kind (else a hint per kind) | per kind |
| `maxlength` | | 2000 |
| `label`, `kind-label` | accessible names | Bình luận, Loại bình luận |
| `submit-label`, `pending-label`, `sent-label` | | Gửi, Đang gửi…, Đã gửi bình luận |
| `url-placeholder`, `price-placeholder`, `currency-symbol`, `url-error` | | Link (https://…), Giá, ₫, … |
| `pending`, `disabled` | | off |

Properties: `kind`, `value` ({kind, body, url, price}), `pending`. Methods: `reset()` (clears text, keeps kind, drops pending), `focus()`. Parts: `form`, `textarea`, `send`.

- `submit` is a bubbling, composed CustomEvent from the host (not a form submit). It sets `pending` itself; you clear it with `reset()` or `pending = false`.
- Send is disabled while the body is empty. A link must start with http(s):// (said in a live region, focus moves to it). Price keeps digits only and shows them grouped (1.690.000); `detail.price` is a number.
- Kind picker is a radio group: arrow keys move and pick.

## Language

`strings='{"key": "…"}'` (JSON, read on first render) is merged over the Vietnamese defaults; an explicit `*-label` attribute still wins. Numbers, money and times use the nearest `[lang]` ancestor (else `<html lang>`, else `vi`). Keys: `advice`, `owned`, `deal`, `alt` (kind labels), `hint_advice`, `hint_owned`, `hint_deal`, `hint_alt` (placeholders), `kinds`, `label`, `url`, `urlLabel`, `price`, `currency`, `submit`, `pending`, `sent`, `urlError`.
