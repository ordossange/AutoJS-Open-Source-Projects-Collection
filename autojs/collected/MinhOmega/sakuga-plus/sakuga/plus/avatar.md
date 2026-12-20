# Avatar

A round picture with an initials fallback and a status dot. A new status pops the dot with wedges. `<sakuga-avatar-group>` overlaps avatars, shows +N for the rest, fans out on hover, and pops in avatars added later.

## Use it

```html
<script src="/sakuga/sakuga.js"></script>
<script src="/sakuga/plus/avatar.js"></script>
<sakuga-avatar name="Minh Anh" src="/u/minh.jpg" status="online"></sakuga-avatar>
<sakuga-avatar-group max="4" label="Voters">
  <sakuga-avatar name="Minh Anh"></sakuga-avatar>
  <sakuga-avatar name="Bảo Trân"></sakuga-avatar>
</sakuga-avatar-group>
```

```js
el.setAttribute('status', 'busy');   // dot pops
group.append(newAvatar);             // pops in with a puff
```

| attribute | what it sets | default |
|---|---|---|
| `name` | initials and the accessible name | none |
| `src` | the picture; initials stay if it fails to load | none |
| `status` | `online`, `away`, `busy`, `offline` | none |
| `size` | diameter in px (or set `--size`) | 44 |
| `max (group)` | how many show before +N | 4 |
| `label (group)` | the group's accessible name | People |

- The avatar is `role=img` with `aria-label="name, status"`.
- **Parts:** `avatar`, `status`; group: `group`, `more`.

## Limits

- Status colours (pink online, lavender away, ink busy, white offline) are only a hint; the status is in the label.
