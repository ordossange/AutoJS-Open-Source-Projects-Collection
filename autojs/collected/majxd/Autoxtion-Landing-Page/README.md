# AUTOXTION — Landing Page

Landing page for **AUTOXTION**, a Saudi studio building AI and extended-reality
safety training and assessment for the oil, gas, fuel-station and industrial sectors.

Arabic (RTL) is the primary locale. English is a complete second locale, not a fallback —
the language toggle swaps every string and flips document direction.

## Run it

```bash
open index.html
```

No build, no `npm install`, no framework. Open the file in a browser.

## Structure

| File | What it holds |
| --- | --- |
| `index.html` | The page — seven regions plus a contact dialog |
| `style.css` | Design tokens and every style rule |
| `main.js` | Both locales, sound, form, motion |
| `assets/` | Imagery, video, and the vector wordmark |
| `CLAUDE.md` | Project decisions and standing rules (in Arabic) — **read before editing** |

## Design

The palette is blue: `#0E1D28` ink, `#1E3342` headings, `#2AB5A2` for hover and focus only.
The Autoxtion design system's petrol green is print-only and must not appear on screen.
Elevation is a change of fill, never a shadow — there is no `box-shadow` on the page.

Type is IBM Plex Sans Arabic throughout, with IBM Plex Mono for numerals.
Latin runs inside Arabic text are isolated with `unicode-bidi: isolate`.
All layout uses logical properties, so one stylesheet serves both directions.

## Dependencies

From CDN, no package manager: [GSAP](https://gsap.com) ·
[Lenis](https://lenis.darkroom.engineering) ·
[SplitType](https://github.com/lukePeavey/SplitType) · [Lucide](https://lucide.dev).
Fonts come from Google Fonts.

The page survives without any of them: icons have inline fallbacks, scrolling falls back to
the browser's own, and a three-second safety net reveals anything the entrance animation
would otherwise leave hidden. `prefers-reduced-motion` is honoured throughout.

## Deploying

Static files. On Vercel: framework preset `Other`, no build command, no output directory.
`vercel.json` sets a one-year immutable cache on `/assets`.

## Open items

- `ENDPOINT` in `main.js` is `null` — the form validates input and simulates a round trip.
  Point it at a real receiver before launch, and add spam protection server-side.
- `assets/favicon.svg` is a placeholder.
- Fonts load from Google Fonts; self-host them for production.

---

Riyadh, Saudi Arabia · info@autoxtion.com
