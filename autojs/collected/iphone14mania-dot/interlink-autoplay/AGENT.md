# AGENT.md — runbook buat AI agent (Muse dll)

Bot ini nyentuh layar HP Android lewat `adb`. Cara ngejalaninnya beda tergantung
agent-nya bisa apa:

- **Mode A** — agent punya akses shell/terminal (Termux di HP, PC, VPS, atau host emulator).
  Ikuti bagian A. Ini yang paling gampang dan paling bisa diandelin.
- **Mode B** — agent cuma bisa lihat layar + tap/swipe (computer-use, tanpa shell).
  Ikuti bagian B: agent-nya sendiri yang jadi bot-nya, pakai spesifikasi gerakan di bawah.

---

## Ringkasan cepat (buat agent yang buru-buru)

```
1. python3 bot.py --doctor          -> exit 0 = siap. Selain itu, benerin dulu.
2. python3 bot.py --init            -> bikin config.json (kalau belum ada)
3. python3 bot.py --shot            -> screenshot, ukur bola & gawang, tulis ulang config.json
4. python3 bot.py --dry-run --shots 2   -> pastiin koordinatnya masuk akal
5. python3 bot.py --shots 20 --json     -> jalanin, baca log, evaluasi skor
```

Selesai = N tembakan tercapai, skor naik, atau user minta stop.

---

## A. Agent yang punya shell

### A1. Preflight

```bash
python3 bot.py --doctor
```

Exit code `0` = semua beres. `1` = ada yang gagal, cek daftar `[--]` yang muncul.
Yang wajib benar: `device`, `screen`, `screen-on`, `config`.

Kalau `device` gagal: `adb devices` harus nunjukin satu baris `xxxxx   device`.
`unauthorized` = harus ada yang nyentuh layar HP dan tap "Allow USB debugging"
(ini cuma bisa dilakukan manusia — kalau nggak ada yang bisa, lapor ke user).

### A2. Config

Belum ada `config.json`? Jalanin `python3 bot.py --init`. Angkanya cuma tebakan dari
resolusi layar, jadi hampir selalu perlu dibenerin di langkah A3.

### A3. Kalibrasi pakai mata agent (WAJIB kalau belum pernah jalan)

```bash
python3 bot.py --shot --json
```

Ambil field `path` dari event `shot_saved`, buka PNG-nya, lalu tentukan empat angka:

1. `ball` — titik tengah bola. Kalau game-nya belum mulai / bola belum kelihatan,
   jangan nebak: bilang ke user "buka game sampai layar main dulu".
2. `goal.left`, `goal.top` — pojok kiri-atas **mulut gawang** (di dalam mistar, bukan
   tiangnya).
3. `goal.right`, `goal.bottom` — pojok kanan-bawah mulut gawang.

Tulis ke `config.json` (format lengkap di README.md), lalu verifikasi:

```bash
python3 bot.py --dry-run --shots 2
```

Cek tiap baris hasilnya: titik asal harus persis di bola, titik tujuan harus di dalam
gawang. Kalau titik tujuan keluar layar, kotak `goal` kebalik — benerin dulu.

### A4. Jalanin

```bash
python3 bot.py --shots 20 --json
```

`--json` ngeluarin satu objek JSON per baris:

| `event` | artinya |
|---|---|
| `shot` | satu tembakan udah dikirim (`n`, `from`, `to`, `swipe_ms`) |
| `shot_saved` | hasil `--shot`: screenshot tersimpan (`path`, `width`, `height`) |
| `warning` | ada masalah (`message`) — biasanya layar diam / iklan / game over |
| `done` | selesai (`shots`, `seconds`) |

Selalu kasih batas: `--shots N` atau `--max-seconds S`. Jangan pernah jalanin tanpa
batas di sesi agent, karena loop-nya memang nggak berhenti sendiri.

### A5. Evaluasi + tuning (ini bagian yang bikin bot-nya beneran nyetak gol)

Tiap habis 20 tembakan, ambil screenshot dan baca skor di layar:

- **Skor naik** → lanjut, naikin `--shots`. Beres.
- **Skor nggak naik sama sekali** → lakukan berurutan, satu perubahan per percobaan:
  1. Naikin jeda: `--cycle 3.8` (kalau bola belum balik ke posisi awal, tembakannya kebuang).
  2. Coba lebih kenceng/pelan: `swipe_ms` 150 → 230 di `config.json`.
  3. Perbesar variasi: `cycle_jitter_s` 0.35 → 0.6, `jitter_px` 14 → 30.
  4. Baru setelah itu curigai koordinat: ulangi A3, mungkin kotaknya kegeser.
- **Muncul `warning` layar diam** → game selesai / iklan / popup. Screenshot, lihat,
  tutup popup-nya (tombol back atau X di pojok), lalu jalanin lagi.

### A6. Stop

Berhenti kalau: `done` keluar, user minta stop, muncul dialog beli/iklan yang nggak
bisa ditutup, atau 3 putaran tuning berturut-turut tetap 0 gol (lapor ke user, jangan
diakalin sendiri).

---

## B. Agent tanpa shell (cuma lihat layar + tap/swipe)

Agent-nya sendiri yang nyentuh layar. Semua angka di bawah dalam **fraksi layar**
(0..1), bukan pixel, biar aman beda resolusi. Ukur dari screenshot yang agent lihat:

- `ball` = titik tengah bola → pecahan (x / lebar, y / tinggi)
- `goal` = kotak mulut gawang → (kiri, atas) dan (kanan, bawah) dalam pecahan

Nilai default kalau layarnya persis kayak game ini:

| item | x | y |
|---|---|---|
| bola | 0.50 | 0.80 |
| gawang kiri-atas | 0.22 | 0.28 |
| gawang kanan-bawah | 0.78 | 0.42 |

### Spesifikasi satu tembakan

1. Geser (swipe/drag) dari titik tengah bola ke titik di dalam kotak gawang.
2. Durasi geser **150–250 ms** (jangan tap, jangan pelan-pelan — kebanyakan game
   ngebuang input yang kelamaan).
3. Titik tujuan, pakai urutan ini biar nyebar rata (koordinat dalam kotak gawang,
   `fx`/`fy` 0..1):

   ```
   (0.12, 0.15)  (0.88, 0.15)  (0.50, 0.10)
   (0.30, 0.15)  (0.70, 0.15)  (0.15, 0.85)
   (0.85, 0.85)  (0.12, 0.15)  (0.88, 0.15)
   ```

   Rumus: `x = goal.kiri + (goal.kanan - goal.kiri) * fx`, `y = goal.atas + (goal.bawah - goal.atas) * fy`.
   Tambahin acakan kecil ±1.5% lebar layar tiap tembakan — tembakan yang persis sama
   terus gampang diantisipasi game.
4. Tunggu **3.2 detik ± 0.35** sebelum tembakan berikutnya.
5. Ulangi. Tiap 20 tembakan, cek skor:
   - naik → lanjut;
   - nggak naik → ulangi dengan jeda 3.8 s;
   - masih nggak naik → ukur ulang titik bola & kotak gawang dari screenshot terbaru.

### Yang harus dipegang agent

- Jangan pernah pencet tombol beli, iklan, "double reward", atau apapun yang muncul
  di tengah layar. Kalau ada popup: tekan back / tap X di pojoknya.
- Kalau game balik ke menu atau ada iklan video: tunggu selesai (biasanya 15–30 s),
  tutup, balik ke layar main. Jangan mulai swipe sebelum bola kelihatan.
- Berhenti kalau user minta, atau kalau 3 kali pengukuran ulang tetap 0 gol.

---

## C. Prompt siap tempel buat agent

Versi panjangnya (plus cara baca balasan agent) ada di [PESAN-MUSE.md](PESAN-MUSE.md).

```
Kamu jalanin bot auto-play "Football Game" di InterLink. Baca AGENT.md di repo
InterLink Autoplay, pakai bagian yang sesuai dengan kemampuanmu:
- kalau kamu punya shell: Mode A (bot.py lewat adb), mulai dari `python3 bot.py --doctor`.
- kalau kamu cuma bisa lihat layar dan swipe: Mode B, ikuti spesifikasi gerakan di sana.

Aturan: selalu pakai batas (--shots 20). Tiap 20 tembakan cek skor di layar dan
lapor hasilnya (berapa gol). Jangan pernah tap iklan/tombol beli. Kalau ada yang
harus diputusin (misal adb unauthorized, game-nya nggak kebuka), tanya aku, jangan
nebak.

Laporan akhir yang aku mau: berapa tembakan, berapa gol, setting yang dipakai,
dan kalau 0 gol, apa yang sudah dicoba.
```

---

## Exit code `bot.py`

| code | arti |
|---|---|
| 0 | sukses / doctor bilang siap |
| 1 | `--doctor` nemu masalah fatal (device, layar mati, config) |
| 2 | adb error pas lagi jalan (HP keburu dicabut / layar mati) |
