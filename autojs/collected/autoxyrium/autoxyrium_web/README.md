# AutoXyrium website (Next.js 14, App Router)

Thuh Mukangamwi's site and AutoXyrium's headquarters. Static pages, Markdown content, no database.

## Run
```bash
npm install
npm run dev     # http://localhost:3000
npm run build && npm start
```

## Adding content (no code changes)
| To do this | Do this |
|---|---|
| Publish a journal article | Copy `content/journal/_TEMPLATE.md.txt` to `content/journal/your-slug.md`, edit, push |
| Add or update a project | Add/edit a file in `content/lab/` (frontmatter: title, order, tagline, status, statusLabel, summary, tech, features) |
| Change a project's status | Edit `status` and `statusLabel` in its file |
| Update the timeline | Edit `content/timeline.json` (`status`: done / now / next; add `"when"` only when the date is known) |
| Note | Keep `title`, `tagline` and `summary` in double quotes in the header; an unquoted colon breaks the build |
| Hide something | Set `draft: true` |
| Change emails or social links | Edit `lib/site.js` |

## Contact form
`POST /api/contact` validates input, blocks bots (honeypot, timing check, per-IP limit) and sends mail through Resend.
Set `RESEND_API_KEY` (and verify autoxyrium.com in Resend) in Vercel. See `.env.example`.
Without the key the form shows a clear message with the email address instead of failing silently.

## Analytics
Set `NEXT_PUBLIC_PLAUSIBLE_DOMAIN` to enable Plausible. Nothing loads otherwise.

## Performance
Server-rendered, no animation library, no WebGL, self-hosted fonts (next/font), optimised image via next/image. First-load JS is about 101 kB.
