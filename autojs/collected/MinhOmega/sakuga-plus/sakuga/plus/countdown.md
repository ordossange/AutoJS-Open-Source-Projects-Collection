# Countdown

Time left in panels (days, hours, minutes, seconds). The last ten seconds beat: ドキドキ once, then every second the panels thump and seconds go pink. Zero bursts with バン and crystals and fires `sakuga:done`.

## Use it

```html
<script src="/sakuga/sakuga.js"></script>
<script src="/sakuga/plus/countdown.js"></script>
<sakuga-countdown to="2026-12-01T20:00:00+07:00" label="Poll closes in"></sakuga-countdown>
<sakuga-countdown seconds="90"></sakuga-countdown>
<sakuga-countdown to="…" units="ngày,giờ,phút,giây" done-label="Đã đóng bình chọn" label="Còn lại"></sakuga-countdown>
```

```js
el.start(15);    // 15 s from now
el.remaining;    // seconds left
el.addEventListener('sakuga:done', close);
```

| attribute | what it sets | default |
|---|---|---|
| `to` | a date string or ms timestamp | none |
| `seconds` | count down this many seconds from when it is set | none |
| `label` | timer's accessible name | Time left |
| `units` | the four panel captions, comma-separated: days,hours,minutes,seconds (blanks keep the default) | `days,hrs,min,sec` |
| `done-label` | text shown under the panels at zero (a `role=status`, so it is announced) | none |

- `role=timer`. Days and hours panels hide while they are zero.
- Runs on the real clock (`Date.now`), so it stays right after the tab sleeps.
