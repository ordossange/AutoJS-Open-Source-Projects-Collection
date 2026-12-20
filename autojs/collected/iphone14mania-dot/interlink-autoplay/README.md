# InterLink Autoplay — Football Game

Bot buat main "Football Game" (InterLink Labs) otomatis: tiap putaran dia swipe dari
bola ke titik acak di mulut gawang, dengan timing yang diacak juga biar bisa lolos di
sela duri yang muter.

Ada dua versi, pilih satu:

| File | Butuh | Cocok buat |
|---|---|---|
| `bot.py` | Python 3 + `adb` (+ PC/laptop, atau Termux di HP yang sama) | paling fleksibel, gampang diatur |
| `autox.js` | app AutoX.js di HP | tanpa PC sama sekali |

Mau dijalanin AI agent (Muse dll)? Kasih dia [AGENT.md](AGENT.md): isinya runbook
lengkap (cek siap, kalibrasi, evaluasi skor) plus prompt siap tempel.
Kata-kata yang siap lo kirim ke agent-nya ada di [PESAN-MUSE.md](PESAN-MUSE.md).

Mau bot-nya jalan **tanpa HP lo dan tanpa USB debugging**? Lihat [CLOUD.md](CLOUD.md):
emulator di PC, VPS + redroid (`docker-compose.yml` di repo ini), atau cloud phone sewa.
Yang perlu lo lakuin cuma login sekali di Android itu — kredensial nggak pernah dikasih
ke bot.

## 1. Versi ADB (`bot.py`)

Persiapan:

1. Di HP: Settings > About phone > tap "Build number" 7x, lalu Developer options >
   **USB debugging** nyala (plus **Install via USB** / **USB debugging (Security settings)**
   kalau ada, ini yang dipakai `input swipe`).
2. Sambungin HP ke PC, ketik `adb devices` — harus muncul `device`, bukan `unauthorized`.
3. Buka game-nya di HP sampai layar main (ada bola + gawang), biarin di depan.

Jalanin:

```bash
python3 bot.py --init     # bikin config.json dari resolusi layar HP
python3 bot.py            # mulai main
python3 bot.py --shots 30 # 30 tembakan lalu berhenti
python3 bot.py --dry-run  # lihat koordinatnya doang, nggak nyentuh layar
```

Ctrl+C buat berhenti. Nggak ada package yang perlu di-install selain Python 3.8+.

### Kalibrasi (kalau tembakannya meleset)

`--init` nebak posisi dari resolusi layar, jadi bisa meleset. Cara benerin:

```bash
python3 bot.py --shot     # nyimpen shot-YYYYmmdd-HHMMSS.png
```

Buka PNG itu, ukur posisi titik tengah bola dan 2 pojok kotak mulut gawang
(kiri-atas dan kanan-bawah), lalu isi `config.json`:

```json
{
  "ball": [540, 1720],
  "goal": { "left": 240, "right": 840, "top": 600, "bottom": 880 },
  "swipe_ms": 180,
  "cycle_s": 3.2,
  "cycle_jitter_s": 0.35,
  "jitter_px": 14,
  "static_limit": 5
}
```

Alternatif praktis buat dapet koordinat: di Developer options nyalain **Pointer location**,
terus sentuh bolanya — angka x,y-nya muncul di atas layar.

Arti angka yang biasanya perlu diutak-atik:

- `cycle_s` — jeda tiap tembakan. Kalau bot nembak sebelum bola balik ke posisi awal,
  tembakannya kebuang; naikin ke 3.6–4.0. Kalau kelamaan nunggu, turunin.
- `swipe_ms` — makin lama makin "kenceng" tendangannya. 150–250 biasanya pas.
- `jitter_px` / `cycle_jitter_s` — besarnya variasi. Nol semua = tembakan persis sama terus.
- `static_limit` — kalau layar diam 5 putaran, bot ngasih warning (iklan / game over /
  HP-nya nganggur). Tambah `--stop-on-static` biar langsung berhenti.

### Tanpa PC (Termux di HP yang sama)

1. Install Termux, lalu `pkg install python android-tools`.
2. Developer options > **Wireless debugging** nyala > "Pair device with pairing code".
3. `adb pair localhost:<port> <kode>`, terus `adb connect localhost:<port>`.
4. `python bot.py --init` lalu `python bot.py`.

Kalau langkah ini kelihatan ribet, pakai `autox.js` aja.

### Emulator (BlueStacks / LDPlayer)

Jalan di PC, tinggal `adb connect 127.0.0.1:5555` (BlueStacks) atau `:5555` di LDPlayer,
setelah itu sama persis.

## 2. Versi AutoX.js (`autox.js`)

1. Install app **AutoX.js** (atau Auto.js), kasih izin aksesibilitas, dan izin screenshot
   waktu diminta.
2. Buka game-nya sampai layar main, terus jalanin script ini dari AutoX.js.
3. Stop lewat tombol stop di notifikasi AutoX.js.

Kalau bidikannya meleset, ubah angka di bagian `CFG` (koordinat bola & kotak gawang).

## Catatan

- Bot ini butuh game-nya kelihatan di layar dan HP-nya nggak dipakai buat hal lain
  (swipe-nya ngambil alih layar).
- Otomatisasi begini biasanya melanggar aturan main game/InterLink. Permission-nya main
  di akun lo sendiri — pakai buat iseng aja, jangan buat ngejar hadiah/leaderboard.
