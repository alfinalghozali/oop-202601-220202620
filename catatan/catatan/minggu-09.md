# Catatan Minggu 09: Exception Handling dan Siklus Hidup Peminjaman

## Yang saya kerjakan
Saya mengimplementasikan hierarki domain exception turunan `AsetPinjamException` (`PeminjamanBentrokException`, `KuotaHabisException`, dan `StatusTidakSahException`), menambahkan validasi prakondisi pada metode `JadwalPeminjaman.ajukan()`, serta menerapkan aturan perpindahan status siklus hidup pada `Peminjaman.ubahStatus()`.

## Keputusan desain
Semua custom exception dibuat sebagai unchecked exception (turunan `RuntimeException`) agar alur pemanggilan metode tetap bersih dan hanya ditangkap pada lapisan yang relevan. Validasi bentrok dan kuota dilakukan sebelum objek ditambahkan ke daftar utama.

## Kendala
Memastikan seluruh kombinasi perpindahan status peminjaman (`DIAJUKAN`, `DISETUJUI`, `DIPINJAM`, `DIKEMBALIKAN`, `DITOLAK`, `DIBATALKAN`) sesuai dengan aturan bisnis yang berlaku.

## Penggunaan AI
- Alat yang dipakai: Gemini
- Bagian yang dibantu AI: Implementasi logika `ajukan()` pada `JadwalPeminjaman`, `ubahStatus()` pada `Peminjaman`, dan draf catatan refleksi.
- Prompt utama: "untuk mingu Minggu 9 & 10 apa ada yang harus diganti"
- Yang saya ubah atau tolak dari saran AI, dan alasannya: Tidak ada.
- Satu hal yang saya pahami lebih baik sekarang:
  Pentingnya memvalidasi prakondisi sebelum mengubah state objek (fail-fast) menggunakan domain exception yang spesifik.
  