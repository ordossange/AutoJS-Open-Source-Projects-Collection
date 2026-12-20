# Comment `<sakuga-comment>`

One comment: avatar, name, kind badge, body (the element's text, shown with its line breaks), relative time, and for a priced comment the price, linked, set against the post's price with a pink "rẻ hơn X (−Y%)" badge when cheaper. "Hữu ích" toggles: squash, wedges, ポチッ small, the count pops.

```html
<sakuga-comment name="Thảo Vy" kind="deal" price="1590000" ref="1990000" url="https://shopee.vn/…" helpful="8" time="2026-11-26T10:00:00Z">
  Shopee Mall đang sale.
  <sakuga-comment slot="replies" name="Minh" kind="advice" time="…">Link chết rồi?</sakuga-comment>
</sakuga-comment>
```
```js
el.addEventListener('helpful', async (e) => {          // { helpful, count }
  el.pending = true;
  try { const r = await api(`/api/comments/${cid}/helpful`, { method: 'POST' }); el.set({ helpful: r.helpful, mine: r.mine_helpful }); } catch { el.revert(); }
});
```

| attribute | what it sets | default |
|---|---|---|
| `name`, `avatar` | author; no avatar → initial in a circle | Người giấu tên |
| `href` | author profile link on the name and avatar; only http(s) URLs or same-origin paths (`/u/linh`), anything else is ignored | – |
| `kind`, `kind-label` | advice / owned / deal / alt, or your own label | advice |
| `price`, `ref`, `currency` | comment price, post price (for the saving badge), currency | –, –, VND |
| `url` | link on the price (http(s) only; `rel="noopener nofollow ugc"`) | – |
| `time` | ISO date or epoch (s or ms) → "3 phút", "2 giờ", …; anything else shown as is | – |
| `price`, `url` (live) | changing either re-renders the price/link row (an edited comment) | – |
| `helpful`, `mine-helpful` | count, your toggle | 0, off |
| `own` | your own comment: toggle disabled (title `own-label`) | off |
| `bot` | author is a bot account: a small "BOT" chip after the name (part `bot`, title from `botTitle`) | off |
| `helpful-label`, `cheaper-label` | | Hữu ích, rẻ hơn |
| `pending`, `disabled` | | off |

CSS variables (for deep threads on phones): `--cm-av` avatar size (34px), `--cm-gap` avatar–text gap (10px), `--cm-indent` replies indent (12px).

Properties: `helpful`, `mineHelpful`, `pending`. Methods: `set({helpful, mine})`, `revert()`. Event: `helpful`. Slots: default (body), `replies`, `actions` (next to Hữu ích), `meta` (in the header after the time, e.g. an "đã sửa" button). Parts: `comment`, `name`, `bot`, `badge`, `body`, `save`, `helpful`.

**Optimistic updates.** A click changes the state at once and fires the event. Set `el.pending = true` while your request runs (input is ignored, `aria-busy` is set), then call `el.set({...})` with the server values (clears pending) or `el.revert()` to put back what was there before the click (clears pending, a small wobble).

Body comes from light DOM text, so set it with `textContent` (no HTML injection). Attributes other than counts/time/price/url are read once on first render; replace the element to change them.

## Language

`strings='{"key": "…"}'` (JSON, read on first render) is merged over the Vietnamese defaults; an explicit `*-label` attribute still wins. Numbers, money and times use the nearest `[lang]` ancestor (else `<html lang>`, else `vi`). Keys: `advice`, `owned`, `deal`, `alt` (kind labels), `anon` (Người giấu tên), `cheaper` (rẻ hơn), `helpful` (Hữu ích), `own` (Bình luận của bạn), `now` (vừa xong), `bot` (BOT), `botTitle` (Tài khoản bot (tự động)). Older times use `Intl.RelativeTimeFormat` ("3 giờ trước" / "3 hours ago").
