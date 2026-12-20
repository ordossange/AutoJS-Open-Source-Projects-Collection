# Jalan 24/7 tanpa HP sendiri

**Yang perlu diluruskan dulu:** bot ini "nyentuh layar" — dia nggak bisa main cuma
modal username/password akun InterLink. Game-nya jalan di dalam app (canvas/WebView),
nggak ada API resmi buat main game, jadi yang dibutuhin selalu **sebuah Android** yang
layarnya bisa dikendalikan. Pertanyaannya cuma: Android-nya di mana.

Jadi jawabannya **Android lain** — emulator di PC, VPS, atau cloud phone. HP lo nggak
kesentuh, USB debugging di HP lo nggak perlu nyala. Login akun lo sekali di Android
itu, sesinya kesimpen di sana, bot yang mainin.

**Jangan pernah kirim username/password/OTP InterLink lo ke bot, ke gw, atau ke agent
mana pun.** Login dikerjain sendiri lewat layar (langkah 3 di bawah). Kalaupun nanti
lo pakai Muse, dia nggak butuh kredensial lo.

---

## 0. Pilih tempatnya

| Opsi | Biaya | Ribet | Catatan |
|---|---|---|---|
| A. Emulator di PC | gratis | rendah | paling gampang, tapi PC harus nyala |
| B. VPS + redroid (Android di Docker) | ~$5–10/bln | sedang | beneran 24/7, nggak ada device sama sekali |
| C. Cloud phone sewa | bayar per jam/bulan | paling rendah | buat kalau APK-nya rewel di emulator |

Mulai dari **A**. Kalau udah kebukti bisa main, baru pindah ke **B** biar 24/7.

---

## 1. Opsi A — emulator di PC

Pakai BlueStacks, LDPlayer, atau Android Studio AVD. Dua yang pertama paling gampang
buat app Indonesia (punya penerjemah ARM).

1. Install emulator, nyalain **ADB**-nya:
   - BlueStacks: Settings > Advanced > **Android Debug Bridge** → nyala. Port default `5555`.
   - LDPlayer: udah nyala default di `5555`.
   - AVD: otomatis kebaca sebagai `emulator-5554`.
2. Dari terminal di PC: `adb devices` → harus kelihatan device-nya.
   Kalau kosong: `adb connect 127.0.0.1:5555`.
3. Install app InterLink (`adb install interlink.apk` atau lewat Play Store di emulator),
   login sendiri, buka game-nya sampai layar main.
4. Jalanin bot, tunjuk device-nya:

   ```bash
   python3 bot.py --doctor   --serial 127.0.0.1:5555
   python3 bot.py --init     --serial 127.0.0.1:5555
   python3 bot.py --shot     --serial 127.0.0.1:5555
   python3 bot.py --shots 50 --serial 127.0.0.1:5555
   ```

   (Kalau cuma ada satu device, `--serial` boleh dilewat.)

Selesai. HP lo nggak dipakai sama sekali.

---

## 2. Opsi B — VPS + redroid (Android di Docker, 24/7)

Butuh VPS Linux **Ubuntu 22.04/24.04, minimal 4 GB RAM** (8 GB lebih aman), kernel
yang bisa load modul `binder`. File `docker-compose.yml` di repo ini udah nyiapin
kontainer Android 13 + port adb `5555` + data persisten di `./redroid-data`.

```bash
# di VPS
sudo apt update && sudo apt install -y docker.io docker-compose-v2 \
    linux-modules-extra-$(uname -r)
sudo modprobe binder_linux devices="binder,hwbinder,vndbinder"
echo binder_linux | sudo tee /etc/modules-load.d/redroid.conf

git clone https://github.com/iphone14mania-dot/interlink-autoplay
cd interlink-autoplay
sudo docker compose up -d

adb connect <IP-VPS>:5555
adb devices          # harus muncul <IP>:5555   device
```

Terus install app-nya dan login lewat layar:

```bash
adb install interlink.apk          # atau pakai Play Store kalau image-nya ada GApps
scrcpy --serial <IP-VPS>:5555      # layar Android-nya muncul di PC, lo login di situ
```

Habis login, buka game sampai layar main, tutup scrcpy, jalanin bot:

```bash
python3 bot.py --doctor --serial <IP-VPS>:5555
python3 bot.py --init   --serial <IP-VPS>:5555
python3 bot.py --shots 100 --serial <IP-VPS>:5555
```

### Aman-in dulu sebelum dipakai beneran

Port `5555` itu **adb tanpa password** — siapa pun yang bisa nembak port itu bisa
kontrol Android lo. Jangan pernah buka ke internet publik. Pakai SSH tunnel:

```bash
# di PC lo
ssh -L 5555:localhost:5555 user@IP-VPS
# di terminal lain, di PC lo juga
adb connect localhost:5555
```

Dan di `docker-compose.yml`, ganti `"5555:5555"` jadi `"127.0.0.1:5555:5555"` biar
nggak kebuka ke luar sama sekali.

### Kalau app-nya nggak mau jalan

Kemungkinan besar APK-nya cuma punya library **arm64**, sementara redroid di VPS
x86_64. Gejalanya: install sukses tapi langsung nutup / blank. Pilihan:

- ganti tag image ke varian ARM-translation yang tersedia di Docker Hub `redroid/redroid`,
- atau pakai VPS ARM (banyak yang lebih mahal), atau
- pindah ke opsi C.

### Biar jalan terus

```bash
tmux new -s bot
while true; do
  python3 bot.py --shots 100 --max-seconds 1800 --serial <IP-VPS>:5555 2>&1 | tee -a bot.log
  sleep 60
done
# detach: Ctrl+B lalu D    |    balik lagi: tmux attach -t bot
```

`--stop-on-static` bikin bot berhenti sendiri kalau layar diam (iklan/game over),
jadi loop di atas bisa langsung mulai lagi — tapi kalau game-nya emang udah selesai,
dia bakal muter terus tanpa hasil. Cek `bot.log` sesekali.

---

## 3. Opsi C — cloud phone sewa

Kalau nggak mau ngurus kernel/Docker, ada layanan "HP Android di cloud" yang kasih
device beneran + port ADB atau remote control: Genymotion (Cloud), AWS Device Farm,
BrowserStack App Automate. Semuanya berbayar per jam/bulan, dan semuanya bisa
disambung `adb connect <host>:<port>` — jadi `bot.py` tetap sama.

Yang perlu dicek waktu milih: (a) dapet akses adb atau cuma video streaming,
(b) device-nya persistent atau fresh tiap sesi (kalau fresh, login tiap kali = nggak
kepakai buat 24/7).

---

## Yang tetap perlu lo sendiri

1. **Login sekali** (dan OTP kalau ada) di Android itu — lewat scrcpy/emulator.
2. **Buka game sampai layar main** sebelum bot mulai.
3. **Kalibrasi sekali** (`--shot` + isi `config.json`), karena resolusi emulator beda
   sama HP lo.

Setelah tiga itu, bot bisa jalan tanpa lo sentuh — tapi Android-nya harus tetap nyala.

## Batasannya, jujur

- Bank/Play Integrity: app yang nolak emulator nggak bakal bisa login, titik. Kalau
  kena ini, opsinya cuma device fisik.
- Ini tetap otomatisasi akun lo sendiri — kalau InterLink punya aturan soal bot
  (kemungkinan besar iya), resikonya ban akun itu milik lo.
- Bot ini nggak "pintar": dia nebak arah tembakan. Skor rendah di awal itu normal,
  naikin lewat tuning di README.
