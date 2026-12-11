# Catatan Minggu 12: REST API Spring Boot Dasar

## Yang saya kerjakan
Saya membangun struktur tiga lapis pada modul `api` (`AsetController`, `AsetService`, dan `AsetRepository`) yang menyediakan endpoint `/api/aset` untuk operasi `GET`, `POST`, dan `DELETE` dengan kode respons HTTP standar (`200 OK`, `201 Created`, `204 No Content`, dan `404 Not Found`).

## Keputusan desain
Pemisahan antara lapisan Controller (penanganan HTTP), Service (logika aplikasi), dan Repository (akses penyimpanan) menjaga prinsip Single Responsibility dan memudahkan integrasi ke database pada pertemuan berikutnya.

## Kendala
Menentukan format payload request untuk endpoint `POST /api/aset` agar dapat meneruskan parameter atribut dinamis ke `AsetFactory`.

## Penggunaan AI
- Alat yang dipakai: Gemini
- Bagian yang dibantu AI: Pembuatan kelas `AsetController`, `AsetService`, `AsetRepository`, dan catatan refleksi.
- Prompt utama: "berikan saya kodenya"
- Yang saya ubah atau tolak dari saran AI, dan alasannya: Tidak ada.
- Satu hal yang saya pahami lebih baik sekarang:
  Cara kerja Dependency Injection di Spring Boot melalui konstruktor antar lapisan Controller, Service, dan Repository.