# Theme Switch

Light / dark / system. The round button flips between light and dark: the new theme opens out of the press point as a circle that grows over the page (View Transitions), the sun/moon spins over on a spring, and one beat lands on it (toward dark a pink crescent and a glint, toward light a ring of wedges and a glint, ピカッ on the hit). The ▾ opens a menu with Light / Dark / System. Without View Transitions, or with reduced motion, the theme changes at once with no effects.

## Use it

Needs `_pos.js`, `_menu.js`, `dropdown-menu.js` (the app's `auto.js` loads them via `sakugaLoad`), then `theme-switch.js`.

```html
<sakuga-theme-switch label="Dark mode" menu-label="Theme" light="Light" dark="Dark" system="System"></sakuga-theme-switch>
```

```js
el.addEventListener('change', (e) => e.detail);   // { theme: 'light' | 'dark' | 'system', resolved: 'light' | 'dark' } — user choices only
window.sakugaTheme.set('dark');                    // also .theme, .resolved
```

| attribute | what it sets | default |
|---|---|---|
| `label` | aria-label of the round toggle (it is `aria-pressed` = dark) | Dark mode |
| `menu-label` | aria-label of the ▾ button | Theme |
| `light`, `dark`, `system` | menu item text | Light, Dark, System |

Parts: `group` (the pill), `button` (toggle), `more` (▾). Reflects `resolved="light|dark"` on the host.

## What it stores and follows

- Choice goes to `localStorage.theme` **and** a `theme` cookie (1 year, `SameSite=Lax`), so the server can render `class="dark"`.
- Reads cookie → localStorage → `prefers-color-scheme`. While on `system` it follows the OS live. Other tabs follow via the `storage` event (no animation there).
- Sets `class="dark"` and `color-scheme` on `<html>`, every `meta[name=theme-color]` to the page colour, and swaps the effects palette `SakugaFX.P` (it mutates the object the core exposes; no core change needed). CSS colours come from the `--sk-*` vars; see `src/styles/theme.css` for the dark values.

## No flash: put this in `<head>` before any stylesheet

```html
<meta name="color-scheme" content="light dark">
<meta name="theme-color" content="#ffffff">
<script>(()=>{try{var d=document.documentElement,m=document.cookie.match(/(?:^|; )theme=(\w+)/),t=m?m[1]:localStorage.getItem('theme'),k=t=='dark'||(t!='light'&&matchMedia('(prefers-color-scheme: dark)').matches);d.classList.toggle('dark',k);d.style.colorScheme=k?'dark':'light';document.querySelector('meta[name=theme-color]').content=k?'#15132f':'#fff'}catch(e){}})()</script>
```

## Vars it reads

`--sk-ink`, `--sk-card`, `--sk-soft`, plus the menu's. Kit vars added for dark mode (all with the old light value as fallback): `--sk-line`, `--sk-chip`, `--sk-violet`, `--sk-acc-text`, `--sk-on-acc`, `--sk-glass`, `--sk-glass-solid`, `--sk-sheen`.
