# AM Activator

Alight Motion Premium activator (magic link) — web version.

## Endpoints

| Method | Path | Body | Keterangan |
|--------|------|------|------------|
| POST | `/api/send-link` | `{ email }` | Kirim magic link |
| POST | `/api/activate` | `{ email, magicLink }` | Login + claim premium |
| POST | `/api/auto` | `{}` | Full auto (temp mail → premium) |
| POST | `/api/refresh` | `{ refreshToken, claim? }` | Refresh token (+ optional re-claim) |

## Deploy (Vercel)

```bash
npm i -g vercel
vercel
```

Atau push ke GitHub lalu import di vercel.com.

## Local

```bash
vercel dev
```

Buka http://localhost:3000

## Struktur

```
am-activator/
├── api/
│   ├── send-link.js
│   ├── activate.js
│   ├── auto.js
│   └── refresh.js
├── lib/
│   ├── alight.js      # core reverse (Firebase + verifyPurchase)
│   └── mailtm.js      # temp mail helper
├── public/
│   └── index.html     # frontend
├── package.json
└── vercel.json
```
