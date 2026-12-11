# Catatan Minggu 14: Integrasi Terpadu dan Docker

## Yang saya kerjakan
Saya membuat `JdbcAsetRepository` dengan anotasi `@Profile("db")` dan `@Primary` untuk menyambungkan lapisan REST API ke PostgreSQL melalui `JdbcAsetDAO`, membuat multi-stage `Dockerfile`, serta memperbarui `docker-compose.yml` agar menjalankan layanan `db` dan `api` secara terintegrasi.

## Keputusan desain
Pemisahan profil Spring (`@Profile("db")`) dipilih agar pengujian otomatis tanpa database pada minggu-minggu sebelumnya tetap berjalan dengan `InMemoryAsetRepository`, sementara deployment Docker langsung menggunakan PostgreSQL.

## Kendala
Memastikan container `api` menunggu database PostgreSQL siap menerima koneksi menggunakan `healthcheck` dan `depends_on` di `docker-compose.yml`.

## Penggunaan AI
- Alat yang dipakai: Gemini
- Bagian yang dibantu AI: Pembuatan `JdbcAsetRepository`, `Dockerfile`, konfigurasi `docker-compose.yml`, dan catatan refleksi.
- Prompt utama: "lanjut ke minggu 13 dan 14"
- Yang saya ubah atau tolak dari saran AI, dan alasannya: Tidak ada.
- Satu hal yang saya pahami lebih baik sekarang:
  Bagaimana menyatukan modul domain/DAO (`core`) dengan modul web (`api`) dalam satu orkestrasi container Docker.