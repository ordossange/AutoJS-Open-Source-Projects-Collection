# Auto Kuisioner SIAKAD

Script browser untuk membantu mengisi kuisioner/evaluasi mata kuliah di SIAKAD. Program ini menambahkan panel kontrol di halaman web, melakukan scan link kuisioner, membuka form satu per satu, mengisi pilihan jawaban dan kolom saran, lalu bisa menjalankan simulasi atau submit langsung sesuai pengaturan.

> Gunakan script ini secara bertanggung jawab. Pastikan penggunaan otomatisasi seperti ini sesuai aturan kampus atau sistem yang digunakan.

## Fitur

- Menambahkan panel kontrol langsung di halaman SIAKAD.
- Scan otomatis link kuisioner/evaluasi dari halaman daftar kuisioner.
- Mengisi radio button atau checkbox berdasarkan `value` jawaban tertentu.
- Bisa memilih jawaban berdasarkan teks label, misalnya `Sangat Setuju`.
- Mengisi kolom saran/komentar secara otomatis.
- Mendukung mode buka form lewat `popup`, `iframe`, `fetch`, atau `auto fallback`.
- Mode simulasi aktif secara default agar proses bisa dicek tanpa submit.
- Menyimpan konfigurasi terakhir di `localStorage` browser.
- Menampilkan progress dan log proses di panel.

## File

- `kuisioner-auto.js`: script utama yang dijalankan di browser.

## Persyaratan

- Browser modern seperti Chrome, Edge, atau Firefox.
- Sudah login ke SIAKAD.
- Berada di halaman daftar kuisioner/evaluasi mata kuliah.
- Jika memakai mode `popup`, izinkan popup untuk domain SIAKAD.

## Cara Menggunakan

1. Login ke SIAKAD.
2. Buka halaman daftar kuisioner/evaluasi mata kuliah.
3. Buka file `kuisioner-auto.js`, lalu salin seluruh isi file.
4. Di halaman SIAKAD, buka Developer Tools.
   - Chrome/Edge: tekan `Ctrl + Shift + J`.
   - Firefox: tekan `Ctrl + Shift + K`.
5. Paste isi script ke tab Console, lalu tekan `Enter`.
6. Panel `AUTO KUISIONER` akan muncul di kanan bawah halaman.
7. Klik `Scan Link` untuk mencari link kuisioner.
8. Jalankan `Proses Semua` dalam mode simulasi terlebih dahulu.
9. Jika hasil simulasi sudah sesuai, hilangkan centang `Mode simulasi, isi dan cek tanpa submit`.
10. Klik `Proses Semua` lagi untuk mengisi dan submit kuisioner.

## Pengaturan Panel

| Pengaturan | Fungsi | Default |
| --- | --- | --- |
| `Value Jawaban` | Nilai input yang akan dipilih. Biasanya nilai radio/checkbox pada form. | `4` |
| `Teks Jawaban` | Pola teks label jawaban yang dicari jika pilihan berdasarkan value belum cukup. | `Sangat Setuju` |
| `Delay Submit (ms)` | Jeda antar proses kuisioner. | `800` |
| `Saran / Komentar` | Teks yang akan dimasukkan ke kolom saran. | `Sangat Setuju` |
| `Selector Form` | CSS selector untuk menemukan form kuisioner. | `#form_kuis, form` |
| `Selector Saran` | CSS selector untuk menemukan kolom saran/komentar. | `#saran, textarea[name*=saran], textarea, input[name*=saran]` |
| `Pattern Link Kuisioner` | Pola untuk mendeteksi link kuisioner/evaluasi. | `kuis\|kuesioner\|kuisioner\|evaluasi` |
| `Pattern Link yang Dikecualikan` | Pola link yang tidak akan diproses. | `docs\\.google\\.com/forms` |
| `Mode Buka Form` | Cara script membuka halaman form. | `popup` |
| `Mode simulasi` | Jika aktif, script hanya mengisi dan mengecek tanpa submit. | Aktif |

## Mode Buka Form

- `popup`: membuka form di jendela popup. Mode ini biasanya paling akurat karena halaman benar-benar dimuat seperti biasa.
- `iframe`: membuka form di iframe tersembunyi. Cocok jika situs mengizinkan iframe.
- `fetch`: mengambil halaman form di background menggunakan `fetch`. Cepat, tetapi bisa gagal jika situs memblokir request tertentu.
- `auto fallback`: mencoba `fetch`, lalu fallback ke `popup` jika request ditolak.

## Tips Penggunaan

- Selalu mulai dengan mode simulasi untuk memastikan jumlah input yang terisi sudah masuk akal.
- Jika tidak ada link ditemukan, pastikan sedang berada di halaman daftar kuisioner dan ubah `Pattern Link Kuisioner` bila perlu.
- Jika muncul pesan popup diblokir, izinkan popup untuk domain SIAKAD lalu jalankan ulang proses.
- Jika form tidak ditemukan, sesuaikan `Selector Form` dengan struktur halaman SIAKAD yang digunakan.
- Jika jawaban tidak tercentang, cek `Value Jawaban` atau ubah `Teks Jawaban` sesuai label jawaban di halaman.

## Troubleshooting

### Panel tidak muncul

Pastikan script dipaste ke Console pada halaman SIAKAD, bukan pada halaman lain. Jika browser menolak paste di Console, ikuti instruksi keamanan yang ditampilkan browser.

### Link kuisioner tidak ditemukan

Klik `Scan Link` setelah berada di halaman daftar kuisioner. Jika tetap kosong, ubah `Pattern Link Kuisioner` agar sesuai dengan teks atau URL link pada SIAKAD.

### Submit gagal atau belum terkonfirmasi

Coba gunakan mode `popup`, pastikan sesi login masih aktif, dan cek apakah form memiliki validasi tambahan seperti token CSRF atau field wajib lain.

### Jawaban yang dipilih tidak sesuai

Gunakan mode simulasi, lalu sesuaikan `Value Jawaban` dan `Teks Jawaban`. Pada sebagian sistem, nilai `4` belum tentu berarti `Sangat Setuju`.

## Catatan

Script ini berjalan sepenuhnya di browser pengguna dan tidak membutuhkan instalasi package tambahan. Konfigurasi disimpan di `localStorage` dengan key `auto-kuis-config-v2`, sehingga pengaturan terakhir akan tetap tersimpan di browser yang sama.
