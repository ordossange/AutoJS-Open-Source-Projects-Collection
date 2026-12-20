# Pesan buat Muse

Copy-paste blok di bawah ini ke Muse. Lampirin juga 4 file dari folder ini:
`bot.py`, `autox.js`, `README.md`, `AGENT.md`.

Yang **nggak bisa** dikerjain Muse (harus lo, di HP): nyalain Developer options + USB
debugging, dan tap "Allow USB debugging" waktu dialog-nya muncul.

---

## Versi lengkap (rekomendasi)

```
Halo Muse. Gw mau lo jalanin bot auto-play buat game "Football Game" di app InterLink:
game penalty kick, bola di bawah layar, gawang di atas, ada duri/kiper yang muter.
Gw lampirin 4 file: bot.py (versi ADB, Python stdlib doang), autox.js (versi on-device
kalau nggak ada PC), README.md (cara pakai + kalibrasi), AGENT.md (runbook lo — baca ini dulu).

LANGKAH 0 — sebelum ngapa-ngapain, jawab 4 hal ini dulu, gw perlu tau lo bisa apa:
1. Lo bisa jalanin perintah shell (bash/powershell) di mesin yang tersambung ke HP
   Android lewat adb? Sebutin: OS-nya apa, versi Python, dan output `adb version`.
2. Ada HP Android yang bisa disambung ke mesin itu (USB atau wireless debugging)?
   Kalau ada: merk/tipe HP dan versi Android-nya.
3. Output `adb devices` persisnya apa? (kosong / unauthorized / ada satu baris device)
4. Kalau lo sama sekali nggak punya shell dan cuma bisa lihat layar + tap/swipe,
   jawab "MODE B" dan sebutin lo jalan di device apa.

LANGKAH 1 — kalau shell + adb beres, ikutin AGENT.md bagian A, urutannya:
- python3 bot.py --doctor            (harus exit 0; kalau exit 1, lapor apa yang gagal)
- python3 bot.py --init              (kalau config.json belum ada)
- python3 bot.py --shot --json       (buka PNG-nya, ukur titik tengah bola + pojok
                                      kiri-atas & kanan-bawah mulut gawang, tulis config.json)
- python3 bot.py --dry-run --shots 2 (pastiin titik tujuan ada di dalam gawang)
- python3 bot.py --shots 20 --json   (jalanin)
Tiap 20 tembakan: screenshot, baca skor di layar, catat berapa gol.

LANGKAH 2 — kalau Lo di MODE B (nggak ada shell), ikutin AGENT.md bagian B: lo sendiri
yang swipe. Semua koordinat pakai fraksi layar (0..1), bukan pixel.

ATURAN:
- Selalu pakai batas: --shots N atau --max-seconds S. Jangan pernah loop tanpa batas.
- Jangan pernah tap iklan, tombol beli, "double reward", atau popup apapun di tengah
  layar. Kalau ada popup, tutup pakai tombol back atau X di pojoknya.
- Jangan ubah setelan HP selain yang ada di README (USB debugging / wireless debugging).
- Kalau ada yang harus diputusin — HP unauthorized, game nggak kebuka, adb nggak ada,
  atau 3 kali tuning tetap 0 gol — BERHENTI dan tanya gw. Jangan nebak, jangan akalin.

LAPORAN yang gw mau tiap selesai:
- Langkah mana yang jalan, mana yang gagal. Tempel output mentahnya, jangan diringkes.
- Berapa tembakan, berapa gol.
- Isi config.json akhir + flag yang lo pakai.
- Kalau 0 gol: apa aja yang udah dicoba, dan screenshot layar mainnya.
```

## Versi pendek (kalau Muse udah punya akses ke folder ini)

```
Baca AGENT.md di repo InterLink Autoplay, terus jalanin bot auto-play "Football Game"
(InterLink) sesuai kemampuan lo: ada shell + adb → Mode A (bot.py), cuma bisa lihat
layar + swipe → Mode B. Mulai dari `python3 bot.py --doctor`, kalibrasi pakai
`--shot`, jalanin `python3 bot.py --shots 20 --json`. Selalu pakai batas --shots,
jangan tap iklan/tombol beli, dan kalau ada yang ambigu berhenti + tanya gw.
Lapor: tembakan, gol, setting akhir, dan kalau gagal — output mentahnya.
```

---

## Cara baca balasan Muse

| Muse jawab | artinya buat lo |
|---|---|
| Punya shell + `adb devices` ada isinya | jalur terbaik. Suruh lanjut Langkah 1. |
| `adb devices` kosong | HP belum kesambung / USB debugging mati. Nyalain dulu, colok lagi. |
| `adb devices` bilang `unauthorized` | ada dialog di HP, tap **Allow**. Ini cuma bisa lo. |
| "MODE B" | Muse jalanin sendiri pakai swipe. Pastiin layar main game-nya kebuka di device yang dia kontrol. |
| Nggak punya HP Android sama sekali | mentok. Bot ini butuh Android (atau emulator Android di PC). |

Kalau Muse bilang "nggak bisa" — tanya satu hal ini: **"lo jalan di device apa dan bisa
jalanin perintah shell nggak?"** Jawaban itu nentuin mau lanjut ke Mode A, Mode B,
atau emang nggak mungkin.

## Yang gw (Claude) butuh kalau mau dibenerin

Balikin ke chat ini: output `--doctor`, isi `config.json`, dan 1 screenshot layar main
game-nya. Dari tiga itu gw bisa benerin koordinat/cv-nya tanpa nebak.
